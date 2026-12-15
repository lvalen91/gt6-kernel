package com.szchoiceway.canbus.DaZhong;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.CanParase.PlugInRadar;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightTextView;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class DasAutoCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACKLIGHT_INFO_CMD = 20;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_BODY_CONV_CONSUMERS_WARNING_INFO_CMD = 98;
    public static final byte CAN_BODY_REPORTS_WARNING_INFO_CMD = 97;
    public static final byte CAN_BODY_WARNING_INFO_CMD = 96;
    public static final byte CAN_CAR_BODY_STATUS_INFO_CMD = 64;
    private static final byte CAN_DASAUTO_ASSIST_INFO = 72;
    private static final byte CAN_DASAUTO_LIGHT_INFO = 104;
    private static final byte CAN_DASAUTO_MEALUGEANDMAINTAIN_INFO = -61;
    private static final byte CAN_DASAUTO_PARKMEALEGEWARNING_INFO = 113;
    private static final byte CAN_DASAUTO_ROUNDSPEED_INFO = 25;
    private static final byte CAN_DASAUTO_TYRES_INFO = 70;
    private static final byte CAN_DASAUTO_UNIT_INFO = -63;
    private static final byte CAN_DASAUTO_WINANDCONSOLE_INFO = 100;
    public static final byte CAN_DRIVING_DATA_INFO_CMD = 80;
    public static final byte CAN_ENGINE_SPEED_CMD = 81;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_GOLF7_CANBUSVER_INFO = -16;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LIGHT_INFO_CMD = 112;
    public static final byte CAN_OUSIDE_TEMP_CMD = 39;
    public static final byte CAN_RADAR_INFO_CMD = 37;
    public static final byte CAN_SERVICE_INFO_CMD = 99;
    public static final byte CAN_SPEED_INFO_CMD = 22;
    public static final byte CAN_TIMER_INFO_CMD = 38;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    private static final int DT_DAS_AUTO_CAN_AIR_INFO = 49;
    private static final int DT_DAS_AUTO_CAR_INFOR = 17;
    private static final int DT_DAS_AUTO_ENGINE_SPEED = 25;
    private static final int DT_DAS_AUTO_RADAR_INFOR = 65;
    public static final int HANDLER_DELAY_CLOSED_RADAR_EVENT = 4153;
    public static final int HANDLER_RADAR_DATA = 4152;
    protected static final String TAG = "DasAutoCan";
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
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SET_EVT = 4164;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    private byte[] airData;
    private boolean bRightSighOn;
    ByteBuffer bufArray;
    public int[] iRadarArray;
    byte keyData;
    private long mCurTick;
    private CYTVWClickEvent mCytVWClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private byte[] mPhoneNum;
    public byte[] mPhoneNumData;
    public PlugInRadar mPlugInRadar;
    protected Handler mProcessHandler;
    private byte[] mSpeakTimer;
    private VWClickEvent mVWClickEvt;
    public int m_byLeftTemp;
    public int m_byRighTemp;
    protected boolean mbExitRecThread;
    public byte[] myTimerData;
    private static DasAutoEntity mDasAutoEntity = new DasAutoEntity();
    public static stGolf7DrivingDataInfo m_stDrivingDataInfo = new stGolf7DrivingDataInfo();
    public static stServiceInfo m_stServiceInfo = new stServiceInfo();
    public static stGolf7TimerInfo m_Golf7TimerInfo = new stGolf7TimerInfo();
    public static stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo = new stGolf7CarBodyStatusInfo();
    private static byte[] mAirDataold = new byte[15];
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
    private static boolean bGolf7Enable = false;
    private static final byte CAN_DASAUTO_DATE_INFO = -53;
    public static byte[] byCmdLst = {CAN_DASAUTO_DATE_INFO, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public static DasAutoEntity getmDasAutoEntity() {
        return mDasAutoEntity;
    }

    public DasAutoCan(Context context) {
        super(context);
        this.airData = null;
        this.mModel = new SysInforModule();
        this.bufArray = ByteBuffer.wrap(new byte[512]);
        this.mProcessHandler = null;
        this.mbExitRecThread = false;
        this.iRadarArray = new int[11];
        this.mCytVWClickEvt = new CYTVWClickEvent();
        this.mVWClickEvt = new VWClickEvent();
        this.bRightSighOn = false;
        this.myTimerData = null;
        this.mPhoneNumData = null;
        this.mPlugInRadar = null;
        this.m_byLeftTemp = 0;
        this.m_byRighTemp = 0;
        this.mPhoneNum = null;
        this.mSpeakTimer = null;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    if (DasAutoCan.bGolf7Enable) {
                        DasAutoCan.this.refreshVWAirInfor();
                        return;
                    }
                    return;
                }
                if (i == 4097) {
                    Log.i(DasAutoCan.TAG, "WHAT_AUTO_EXIT");
                    DasAutoCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    DasAutoCan.this.showCarAirWnd();
                    return;
                }
                if (i == DasAutoCan.WHAT_SEND_CAN_SET_EVT) {
                    DasAutoCan.this.mHandler.removeMessages(DasAutoCan.WHAT_SEND_CAN_SET_EVT);
                    DasAutoCan.this.mHandler.sendEmptyMessageDelayed(DasAutoCan.WHAT_SEND_CAN_SET_EVT, 3000L);
                    if (DasAutoCan.this.mCarType == 142 || DasAutoCan.this.mCarType == 141) {
                        DasAutoCan.sendVWCanData(new byte[]{106, 5, 1, 0});
                        return;
                    }
                    return;
                }
                if (i == 4152) {
                    Log.i(DasAutoCan.TAG, "HANDLER_RADAR_DATA");
                    try {
                        if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && !BaseCan.mApp.getEvtService().IsBackCarConneted() && DasAutoCan.this.mPlugInRadar != null) {
                            DasAutoCan.this.mPlugInRadar.setRadarData((byte[]) msg.obj);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    removeMessages(4153);
                    sendEmptyMessageDelayed(4153, 5000L);
                    return;
                }
                if (i != 4153) {
                    switch (i) {
                        case 4146:
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            DasAutoCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            DasAutoCan.this.mHandler.removeMessages(4146);
                            break;
                        case DasAutoCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            try {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    DasAutoCan.this.sendQToCan((byte) 41);
                                }
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                            DasAutoCan.sendVWCanData(new byte[]{106, 5, 1, 25});
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                            DasAutoCan.sendVWCanData(new byte[]{106, 5, 1, 65});
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e4) {
                                e4.printStackTrace();
                            }
                            DasAutoCan.sendVWCanData(new byte[]{106, 5, 1, 104});
                            DasAutoCan.this.mHandler.removeMessages(DasAutoCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            DasAutoCan.this.mHandler.sendEmptyMessageDelayed(DasAutoCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                            if (DasAutoCan.this.bFirstPowerOn) {
                                DasAutoCan.this.bFirstPowerOn = false;
                                DasAutoCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                DasAutoCan.this.sendVWAirKey(7);
                                DasAutoCan.this.sendQToCan((byte) 22);
                                DasAutoCan.this.sendQToCan((byte) 34);
                                DasAutoCan.this.sendQToCan((byte) 35);
                                DasAutoCan.this.sendQToCan((byte) 65);
                                DasAutoCan.this.sendQToCan((byte) 39);
                                DasAutoCan.this.sendQToCan((byte) 48);
                                DasAutoCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                                DasAutoCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                                DasAutoCan.sendVWCanData(new byte[]{106, 5, 1, 49});
                                DasAutoCan.sendVWCanData(new byte[]{109, 15, (byte) DasAutoCan.this.mProvider.getRecordInteger(SysProviderOpt.SYS_TURUI_LIGHT_KEY, 0)});
                            }
                            break;
                        case DasAutoCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            DasAutoCan.this.mHandler.removeMessages(DasAutoCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            DasAutoCan.this.mHandler.sendEmptyMessageDelayed(DasAutoCan.WHAT_SEND_ARM_SYS_TIME_EVT, 10000L);
                            DasAutoCan.this.sendSysRTCTimerToCan();
                            break;
                    }
                    return;
                }
                removeMessages(4153);
                if (DasAutoCan.this.mPlugInRadar != null) {
                    DasAutoCan.this.mPlugInRadar.hideRadarWnd();
                }
                Log.i(DasAutoCan.TAG, " HANDLER_DELAY_CLOSED_RADAR_EVENT");
            }
        };
        this.keyData = (byte) 0;
        this.mCurTick = 0L;
        if (this.mAirSupplierID == 9) {
            bGolf7Enable = true;
        }
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        if (this.mCarType == 142 || this.mCarType == 141) {
            this.mPlugInRadar = new PlugInRadar(this.mContext);
        }
        int[] iArr = this.iRadarArray;
        iArr[0] = 16;
        iArr[1] = 16;
        iArr[2] = 30;
        iArr[3] = 40;
        iArr[4] = 50;
        iArr[5] = 60;
        iArr[6] = 90;
        iArr[7] = 110;
        iArr[8] = 160;
        Log.i(TAG, "****DasAutoCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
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

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(byData));
        if (this.mAirSupplierID == 9) {
            return;
        }
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(0, byData));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        if (newConfig.screenHeightDp != this.mConfiguration.screenHeightDp || newConfig.screenWidthDp != this.mConfiguration.screenWidthDp) {
            Log.d(TAG, "onConfigurationChanged" + newConfig);
        }
        if (!this.mConfiguration.equals(newConfig)) {
            this.mConfiguration = new Configuration(newConfig);
        }
        Log.d(TAG, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            this.bAccAnimStatus = true;
            hideCarAirWnd();
            initCarAirWnd();
            this.mHandler.sendEmptyMessage(4096);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            return false;
        }
        if (event.getAction() == 0) {
            if (this.mBtnDelLongClick != null) {
                this.mBtnDelLongClick.exitThread();
                this.mBtnDelLongClick = null;
            }
            this.mBtnDelLongClick = new EventUtils.LongClickThread();
            this.mBtnDelLongClick.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        if (this.mBtnDelLongClick != null) {
            return this.mBtnDelLongClick.dispatchTouchEvent(event);
        }
        return false;
    }

    private void initCarAirWnd() {
        if (bGolf7Enable) {
            this.mCarAirView = setCarAirWnd(R.layout.dasauto_activity_air_main_low);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_golf7_with_seathot_hi);
        }
        Log.i(TAG, "mCarType === " + this.mCarType);
        initView();
    }

    public void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.BtnAirStrength, R.id.btnRearLock, R.id.btnAQS, R.id.btnFWndWiperHeat, R.id.btnWheelHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 23; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (bGolf7Enable) {
                    viewFindViewById.setOnClickListener(this.mCytVWClickEvt);
                } else {
                    viewFindViewById.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                if (bGolf7Enable) {
                    viewFindViewById2.setOnClickListener(this.mCytVWClickEvt);
                } else {
                    viewFindViewById2.setOnClickListener(this.mVWClickEvt);
                }
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        if (this.mAirSupplierID == 9) {
            intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        }
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.ACTION_MCU_CMD_EVENT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws RemoteException {
            byte mainVolval;
            String action = intent.getAction();
            boolean zIsMuteOn = false;
            int i = 0;
            zIsMuteOn = false;
            if (action.equals(EventUtils.MCU_MSG_CAN_ALL_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                Log.i(DasAutoCan.TAG, "bydata***: " + EventUtils.bytesToHexString(byteArrayExtra));
                DasAutoCan.this.bufArray.put(byteArrayExtra, 1, byteArrayExtra.length - 2);
                DasAutoCan.this.bufArray.flip();
                if (DasAutoCan.this.mAirSupplierID == 9) {
                    byte b = -1;
                    int iPosition = 0;
                    Object[] objArr = false;
                    Object[] objArr2 = false;
                    int iPosition2 = 0;
                    while (DasAutoCan.this.bufArray.hasRemaining()) {
                        byte b2 = DasAutoCan.this.bufArray.get();
                        int i2 = b2 & 255;
                        if (i2 == DasAutoCan.HEAD_CHAR0) {
                            if (objArr != true && objArr2 != true) {
                                objArr = true;
                                objArr2 = false;
                            } else if (objArr != true && objArr2 != true) {
                                objArr = false;
                            } else if (objArr2 != true && iPosition2 + 1 == DasAutoCan.this.bufArray.position()) {
                                b = b2;
                            } else if (b < 0 && DasAutoCan.this.bufArray.position() == iPosition2 + b + 3) {
                                iPosition = DasAutoCan.this.bufArray.position();
                                int iLimit = DasAutoCan.this.bufArray.limit();
                                DasAutoCan.this.bufArray.position(iPosition2);
                                DasAutoCan.this.bufArray.limit(iPosition);
                                int iRemaining = DasAutoCan.this.bufArray.remaining();
                                byte[] bArr = new byte[iRemaining];
                                DasAutoCan.this.bufArray.get(bArr, 0, iRemaining);
                                parseCmdEvt(bArr);
                                DasAutoCan.this.bufArray.position(iPosition);
                                DasAutoCan.this.bufArray.limit(iLimit);
                                b = -1;
                                iPosition2 = iPosition;
                                objArr = false;
                                objArr2 = false;
                            }
                        } else if (i2 == DasAutoCan.HEAD_CHAR1 && objArr == true && objArr2 != true) {
                            iPosition2 = DasAutoCan.this.bufArray.position();
                            objArr2 = true;
                        } else {
                            if (objArr != true) {
                            }
                            if (objArr2 != true) {
                            }
                            if (b < 0) {
                            }
                        }
                    }
                    i = iPosition;
                }
                DasAutoCan.this.bufArray.position(i);
                DasAutoCan.this.bufArray.compact();
                DasAutoCan.this.mbExitRecThread = true;
                if (DasAutoCan.this.bufArray.remaining() < 256) {
                    DasAutoCan.this.bufArray.clear();
                    return;
                }
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                Log.i(DasAutoCan.TAG, "****ZXW_RADIO_INFO_EVT****");
                DasAutoCan.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    DasAutoCan.SendModeInfo(BaseCan.mApp.getEvtService().getValidMode());
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                if (BaseCan.mApp != null) {
                    try {
                        if (BaseCan.mApp.getEvtService() != null) {
                            int validMode = BaseCan.mApp.getEvtService().getValidMode();
                            if (validMode == 10 || validMode == 11) {
                                int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                                BaseCan.mApp.getEvtService().getValidTotTrack();
                                DasAutoCan.sendVWModeState(13, String.format("T-%02d-%02d:%02d", Integer.valueOf(validCurTrack), Integer.valueOf(DasAutoCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime())), Integer.valueOf(DasAutoCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime()))));
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                Log.i(DasAutoCan.TAG, "MCU_MSG_MAIL_VOL MCU_MSG_MAIL_VOL");
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        mainVolval = 0;
                    } else {
                        mainVolval = BaseCan.mApp.getEvtService().getMainVolval();
                        try {
                            zIsMuteOn = BaseCan.mApp.getEvtService().IsMuteOn();
                        } catch (RemoteException e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                } catch (RemoteException e4) {
                    e = e4;
                    mainVolval = 0;
                }
                if (!DasAutoCan.bGolf7Enable) {
                    byte[] bArr2 = {-60, 1, 0};
                    if (zIsMuteOn) {
                        bArr2[2] = (byte) BaseCan.BIT_ON(mainVolval, 7);
                    } else {
                        bArr2[2] = mainVolval;
                    }
                    DasAutoCan.this.SendCmdLstToCanbus(bArr2);
                    return;
                }
                if (!zIsMuteOn) {
                    String str = " VOLUME: " + ((int) mainVolval);
                }
                DasAutoCan.this.sendVolState(zIsMuteOn, mainVolval);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(DasAutoCan.TAG, "****iValidMode**** == " + validMode2);
                    DasAutoCan.SendModeInfo(validMode2);
                    try {
                        Thread.sleep(200L);
                        return;
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                        return;
                    }
                } catch (RemoteException e6) {
                    e6.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS)) {
                intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                int intExtra = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                DasAutoCan.this.myTimerData = null;
                DasAutoCan.this.mPhoneNum = null;
                DasAutoCan.this.mSpeakTimer = null;
                DasAutoCan.this.sendBTState(null, null);
                if (intExtra >= 0 && intExtra <= 6) {
                    DasAutoCan.this.sendGolf7BTConnectedInfor((intExtra & 255) >= 3);
                }
                DasAutoCan.this.mBTConnectState = intExtra;
                return;
            }
            if (action.equals(EventUtils.ACTION_MCU_CMD_EVENT)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.MCU_CMD_DATA);
                if (byteArrayExtra2 == null || byteArrayExtra2.length <= 0) {
                    return;
                }
                if (byteArrayExtra2[0] == 60) {
                    String str2 = new String(byteArrayExtra2, 1, byteArrayExtra2.length - 2);
                    Log.i(DasAutoCan.TAG, "strPhoneNum = " + str2);
                    if (str2.length() > 0) {
                        DasAutoCan.this.mPhoneNumData = new byte[str2.length()];
                        ArrayCopyUtil.arraycopy(byteArrayExtra2, 1, DasAutoCan.this.mPhoneNumData, 0, str2.length());
                    }
                }
                if (byteArrayExtra2[0] == 61) {
                    DasAutoCan.this.myTimerData = new byte[3];
                    ArrayCopyUtil.arraycopy(byteArrayExtra2, 0, DasAutoCan.this.myTimerData, 0, 3);
                }
                DasAutoCan dasAutoCan = DasAutoCan.this;
                dasAutoCan.sendBTState(dasAutoCan.mPhoneNumData, DasAutoCan.this.myTimerData);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                DasAutoCan.this.mBaseHandler.removeMessages(4097);
                DasAutoCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            } else if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(DasAutoCan.TAG, "onReceive WHAT_SHOW_WND");
                DasAutoCan.this.mHandler.sendEmptyMessage(4099);
            }
        }

        public boolean checkSum(byte[] byData) {
            if (byData != null && byData.length >= 2) {
                if (DasAutoCan.this.mAirSupplierID == 9) {
                    byte b = 0;
                    for (int i = 0; i < byData.length - 1; i++) {
                        b = (byte) (b + byData[i]);
                    }
                    if (((byte) ((b - 1) & 255)) == byData[byData.length - 1]) {
                        return true;
                    }
                } else {
                    byte b2 = 0;
                    for (int i2 = 1; i2 < byData.length - 1; i2++) {
                        b2 = (byte) (b2 + byData[i2]);
                    }
                    if (((byte) (b2 ^ 255)) == byData[byData.length - 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void parseCmdEvt(byte[] bybuf) {
            if (!checkSum(bybuf)) {
                Log.i(DasAutoCan.TAG, "check sum =error:: " + EventUtils.bytesToHexString(bybuf));
                return;
            }
            try {
                if (DasAutoCan.this.mProcessHandler != null) {
                    DasAutoCan.this.mProcessHandler.sendMessage(DasAutoCan.this.mProcessHandler.obtainMessage(bybuf[1], bybuf));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public static void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {-124, 5, 1, 0, 0, 0, 0};
            boolean radioSteroIconState = mApp.getEvtService().getRadioSteroIconState();
            bArr[3] = 0;
            if (radioSteroIconState) {
                bArr[3] = (byte) BIT_ON(bArr[3], 0);
            }
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                sendVWModeState(radioBand + 1, String.format("CH%d %02d.%02d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq() / 100), Integer.valueOf(mApp.getEvtService().getRadioFreq() % 100)));
            } else {
                sendVWModeState(radioBand + 1, String.format("CH%d %d", Integer.valueOf(mApp.getEvtService().getRadioNum() + 1), Integer.valueOf(mApp.getEvtService().getRadioFreq())));
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendGolf7StatusInfor1(int mode, String strInfor) {
        if (bGolf7Enable) {
            if (mode == 1) {
                strInfor = "FM1 " + strInfor;
            } else if (mode == 2) {
                strInfor = "FM2 " + strInfor;
            } else if (mode == 3) {
                strInfor = "FM3 " + strInfor;
            } else if (mode == 4) {
                strInfor = "AM1 " + strInfor;
            } else if (mode == 5) {
                strInfor = "AM2 " + strInfor;
            } else if (mode != 35) {
                switch (mode) {
                    case 10:
                        if (!strInfor.equals("BLUETOOTH") && !strInfor.equals("BT MUSIC")) {
                            strInfor.equals("PHONE LINK");
                        }
                        strInfor = "PHONE " + strInfor;
                        break;
                    case 11:
                        strInfor = "IPod " + strInfor;
                        break;
                    case 12:
                        strInfor = "AUX " + strInfor;
                        break;
                    case 13:
                        if (!strInfor.equals("MUSIC")) {
                            strInfor.equals("MOVIE");
                        }
                        break;
                    case 14:
                        strInfor = strInfor + " SDCard";
                        break;
                }
            } else {
                strInfor = "A2DP " + strInfor;
            }
            byte[] bArr = new byte[27];
            bArr[0] = -111;
            bArr[1] = 0;
            bArr[2] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            for (int i = 0; i <= 23; i++) {
                if (bytes != null && bytes.length > i) {
                    bArr[i + 3] = bytes[i];
                } else {
                    bArr[i + 3] = 32;
                }
            }
            bArr[26] = 0;
            sendVWCanData(bArr);
        }
    }

    public void sendGolf7StatusInfor2(String strInfor) {
        byte[] bytes;
        byte[] bArr = new byte[26];
        bArr[0] = -110;
        bArr[1] = 0;
        try {
            bytes = strInfor.getBytes("UTF-8");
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

    public void sendGolf7StatusInfor3(String strInfor) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[26];
            bArr[0] = -109;
            bArr[1] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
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
    }

    public void sendGolf7StatusInfor4(String strInfor) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[26];
            bArr[0] = -108;
            bArr[1] = 0;
            byte[] bytes = null;
            try {
                bytes = strInfor.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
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
    }

    public void sendGolf7BTConnectedInfor(boolean connected) {
        if (bGolf7Enable) {
            byte[] bArr = new byte[11];
            bArr[0] = -26;
            if (connected) {
                bArr[1] = 64;
                bArr[3] = 5;
                bArr[4] = 5;
            }
            sendVWCanData(bArr);
        }
    }

    public void sendBTState(byte[] byPhoneNum, byte[] byTimer) {
        if (!bGolf7Enable || mApp == null || mApp.getEvtService() == null) {
            return;
        }
        if (byPhoneNum != null) {
            this.mPhoneNum = (byte[]) byPhoneNum.clone();
        }
        if (byTimer != null) {
            this.mSpeakTimer = (byte[]) byTimer.clone();
        }
        try {
            String string = "";
            if (bGolf7Enable && mApp.getEvtService().GetBTStatus() <= 3) {
                sendGolf7PhoneInfor1("");
                sendGolf7PhoneInfor2(null);
                return;
            }
            if (mApp.getEvtService().GetBTStatus() >= 4) {
                byte[] bArr = this.mSpeakTimer;
                if (bArr == null) {
                    int iGetBTStatus = mApp.getEvtService().GetBTStatus();
                    if (iGetBTStatus == 4) {
                        string = this.mContext.getString(R.string.lbl_outgoing);
                    } else if (iGetBTStatus == 5) {
                        string = this.mContext.getString(R.string.lbl_incoming);
                    } else if (iGetBTStatus == 6) {
                        string = this.mContext.getString(R.string.lbl_speaking);
                    }
                } else if (bArr.length >= 2) {
                    string = String.format("%02d:%02d", Byte.valueOf(bArr[1]), Byte.valueOf(this.mSpeakTimer[2]));
                }
                sendGolf7PhoneInfor1(string);
            }
            byte[] bArr2 = this.mPhoneNum;
            if (bArr2 != null) {
                sendGolf7PhoneInfor2(bArr2);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void clearPhoneNumTimer() {
        this.mPhoneNum = null;
        this.mSpeakTimer = null;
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

    public void sendSysRTCTimerToCan() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        calendar.get(13);
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        byte[] bArr = byCmdLst;
        bArr[2] = (byte) i;
        bArr[3] = (byte) i2;
        bArr[7] = (byte) ((i3 - 2000) + EventUtils.CARTYPE_FORD_RANGER_LO);
        bArr[8] = (byte) (i4 + 1);
        bArr[9] = (byte) i5;
        bArr[10] = bArr[10];
        sendVWCanData(bArr);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2" + EventUtils.bytesToHexString(bArr));
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    DasAutoCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCan.2.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                DasAutoCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            if (DasAutoCan.this.mAirSupplierID == 9 && bArr.length > 2) {
                                Log.i(DasAutoCan.TAG, "SendAck");
                                DasAutoCan.this.SendHiworldAck(bArr[1]);
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(DasAutoCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(DasAutoCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            switch (bydata[1]) {
                                case -63:
                                    DasAutoCan.mDasAutoEntity.units = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case -61:
                                    DasAutoCan.mDasAutoEntity.mealugeAndMaintain = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case -53:
                                    DasAutoCan.mDasAutoEntity.dataAndTime = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case -16:
                                    OnHandleCanSswtVersionCmd(bydata);
                                    break;
                                case 17:
                                    DasAutoCan.this.onDasAutoCarInfor(bydata);
                                    break;
                                case 25:
                                    DasAutoCan.this.onDasAutoEngineSpeed(bydata);
                                    DasAutoCan.mDasAutoEntity.machineRoundSpeed = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case 48:
                                    OnHandleCanVersionCmd(bydata);
                                    break;
                                case 49:
                                    OnHandleDasAutoCanAirCmd(bydata);
                                    break;
                                case 65:
                                    DasAutoCan.this.onDasAutoRadarInforEvt1(bydata);
                                    break;
                                case 70:
                                    Log.i(DasAutoCan.TAG, "processCmd: CAN_DASAUTO_TYRES_INFO" + EventUtils.bytesToHexString(bydata));
                                    DasAutoCan.mDasAutoEntity.tyres = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case 72:
                                    DasAutoCan.mDasAutoEntity.assists = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case 100:
                                    DasAutoCan.mDasAutoEntity.winAndConsole = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case 104:
                                    Log.i(DasAutoCan.TAG, "processCmd: " + EventUtils.bytesToHexString(bydata));
                                    DasAutoCan.mDasAutoEntity.lights = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.this.mProvider.updateRecord(SysProviderOpt.SYS_TURUI_LIGHT_KEY, "" + ((int) bydata[6]));
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                                case 113:
                                    DasAutoCan.mDasAutoEntity.mealugeWainings = bydata;
                                    DasAutoCan.mDasAutoEntity.parseData();
                                    DasAutoCan.notifyToRefreshConsole();
                                    break;
                            }
                        }

                        public void OnHandleCanSswtVersionCmd(byte[] bydata) {
                            Log.i(DasAutoCan.TAG, "OnHandleCanSswtVersionCmd: " + EventUtils.bytesToHexString(bydata));
                            String str = new String(bydata, 3, bydata.length - 4);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleDasAutoCanAirCmd(byte[] bydata) {
                            Log.i(DasAutoCan.TAG, "******OnHandleDasAutoCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            DasAutoCan.this.airData = bydata;
                            int i = bydata[6] & 255;
                            boolean z = true;
                            if (i == 0) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = true;
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                DasAutoCan.this.mCarAirState.bFunDirectFoot = false;
                                DasAutoCan.this.mCarAirState.bFunDirectLevel = false;
                                DasAutoCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if (i == 1) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = true;
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                DasAutoCan.this.mCarAirState.bFunDirectFoot = false;
                                DasAutoCan.this.mCarAirState.bFunDirectLevel = false;
                                DasAutoCan.this.mCarAirState.bFunDirectHead = false;
                            } else if (i == 3) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                DasAutoCan.this.mCarAirState.bFunDirectFoot = true;
                                DasAutoCan.this.mCarAirState.bFunDirectLevel = false;
                                DasAutoCan.this.mCarAirState.bFunDirectHead = false;
                            } else if (i == 5) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                DasAutoCan.this.mCarAirState.bFunDirectFoot = true;
                                DasAutoCan.this.mCarAirState.bFunDirectLevel = true;
                                DasAutoCan.this.mCarAirState.bFunDirectHead = false;
                            } else if (i == 6) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                DasAutoCan.this.mCarAirState.bFunDirectFoot = false;
                                DasAutoCan.this.mCarAirState.bFunDirectLevel = true;
                                DasAutoCan.this.mCarAirState.bFunDirectHead = false;
                            } else {
                                switch (i) {
                                    case 11:
                                        DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                        DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectFoot = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectLevel = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 12:
                                        DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                        DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectFoot = true;
                                        DasAutoCan.this.mCarAirState.bFunDirectLevel = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 13:
                                        DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                        DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectFoot = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectLevel = true;
                                        DasAutoCan.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                    case 14:
                                        DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                                        DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                                        DasAutoCan.this.mCarAirState.bFunDirectFoot = true;
                                        DasAutoCan.this.mCarAirState.bFunDirectLevel = true;
                                        DasAutoCan.this.mCarAirState.bFunDirectHead = true;
                                        break;
                                }
                            }
                            DasAutoCan.this.mCarAirState.bOutCircleOn = (bydata[3] & 8) > 0;
                            DasAutoCan.this.mCarAirState.bWheelHeat = (bydata[3] & 128) > 0;
                            DasAutoCan.this.mCarAirState.bFrontHotOn = (bydata[3] & 64) > 0;
                            int i2 = bydata[7] & 255;
                            DasAutoCan.this.mCarAirState.byFunStrength = i2;
                            if (i2 > 0) {
                                DasAutoCan.this.mCarAirState.bAirOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bAirOn = false;
                            }
                            DasAutoCan.this.mCarAirState.iAutoMode = bydata[2] & 3;
                            if ((bydata[2] & 3) > 0) {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            DasAutoCan.this.m_byLeftTemp = bydata[8] & 255;
                            DasAutoCan.this.m_byRighTemp = bydata[9] & 255;
                            DasAutoCan.this.mCarAirState.bAirOn = (bydata[7] & 255) > 0;
                            setAirTemp(DasAutoCan.this.m_byLeftTemp, DasAutoCan.this.m_byRighTemp);
                            if ((bydata[3] & 4) > 0) {
                                DasAutoCan.this.mCarAirState.bRearLock = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bRearLock = false;
                            }
                            int i3 = bydata[3] & 3;
                            DasAutoCan.this.mCarAirState.bLeftSeatHotLevel = i3;
                            byte b = bydata[3];
                            DasAutoCan.this.mCarAirState.bRightSeatHotLevel = i3;
                            DasAutoCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
                            DasAutoCan.this.mCarAirState.byLeftColdLevel = (bydata[3] >> 6) & 3;
                            if ((bydata[4] & 2) > 0) {
                                DasAutoCan.this.mCarAirState.bAcOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                DasAutoCan.this.mCarAirState.bDualOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                DasAutoCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                DasAutoCan.this.mCarAirState.bAcMax = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                DasAutoCan.this.mCarAirState.bRearOn = true;
                            } else {
                                DasAutoCan.this.mCarAirState.bRearOn = false;
                            }
                            DasAutoCan.this.mCarAirState.bDualHide = true;
                            if (Arrays.equals(bydata, DasAutoCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, DasAutoCan.mAirDataold, 0, 15);
                            }
                            if (z) {
                                DasAutoCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, DasAutoCan.this.mCarAirState);
                                DasAutoCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void setAirTemp(int leftTemp, int rightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 0) {
                                string = DasAutoCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 31) {
                                string = DasAutoCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (DasAutoCan.this.mCarType != 141 && DasAutoCan.this.mCarType != 142) {
                                string = (((double) (leftTemp * 0.5f)) + 17.5d) + "°C";
                            } else if (leftTemp == 254) {
                                string = BaseCan.mApp.getString(R.string.lbl_lo);
                            } else {
                                string = leftTemp == 255 ? BaseCan.mApp.getString(R.string.lbl_hi) : (leftTemp * 0.5f) + "°C";
                            }
                            if (!DasAutoCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            DasAutoCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(DasAutoCan.this.mContext, string, DasAutoCan.this.mbTmpUnitC);
                            if (rightTemp == 0) {
                                string2 = DasAutoCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 31) {
                                string2 = DasAutoCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (DasAutoCan.this.mCarType != 141 && DasAutoCan.this.mCarType != 142) {
                                string2 = (((double) (rightTemp * 0.5f)) + 17.5d) + "°C";
                            } else if (rightTemp == 254) {
                                string2 = DasAutoCan.this.mContext.getString(R.string.lbl_lo);
                            } else {
                                string2 = rightTemp == 255 ? DasAutoCan.this.mContext.getString(R.string.lbl_hi) : (rightTemp * 0.5f) + "°C";
                            }
                            DasAutoCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(DasAutoCan.this.mContext, DasAutoCan.this.mCarAirState.bAirOn ? string2 : "", DasAutoCan.this.mbTmpUnitC);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(DasAutoCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanTimerInfoCmd(byte[] bydata) {
                            stGolf7TimerInfo stgolf7timerinfo = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iYear = (bydata[3] & 255) + 2000;
                            stGolf7TimerInfo stgolf7timerinfo2 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iMon = bydata[4] & 255;
                            stGolf7TimerInfo stgolf7timerinfo3 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iDay = bydata[5] & 255;
                            stGolf7TimerInfo stgolf7timerinfo4 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.i24HourMode = bydata[6] & 128;
                            stGolf7TimerInfo stgolf7timerinfo5 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iHour = bydata[6] & 127;
                            stGolf7TimerInfo stgolf7timerinfo6 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iMin = bydata[7] & 255;
                            stGolf7TimerInfo stgolf7timerinfo7 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iSec = bydata[8] & 255;
                            stGolf7TimerInfo stgolf7timerinfo8 = DasAutoCan.m_Golf7TimerInfo;
                            stGolf7TimerInfo.iFormat = bydata[9] & 127;
                            DasAutoCan.notifyToRefreshConsole();
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:80:0x01c4  */
    public void onDasAutoCarInfor(byte[] byData) {
        char c;
        int iBIT_ON;
        Log.i(TAG, "onDasAutoCarInfor: " + EventUtils.bytesToHexString(byData));
        if (!bGolf7Enable || byData.length < 11) {
            return;
        }
        this.iCarSpeed = byData[3] & 255;
        byte[] bArr = {(byte) this.iCarSpeed, this.byEngineSpeedH, this.byEngineSpeedL};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        if ((byData[4] & 255) != 0) {
            this.keyData = byData[4];
        }
        if (this.keyData == byData[4]) {
            switch (byData[4]) {
                case 1:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 18;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 2:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 19;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 3:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 17;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 4:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 116;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 5:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        try {
                            if (mApp.getEvtService().GetBTStatus() <= 3 || mApp.getEvtService().GetBTStatus() <= 5) {
                                g_byKeyVal = 23;
                            } else {
                                g_byKeyVal = 22;
                            }
                            if (mApp != null) {
                                sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 6:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 200) {
                        g_byKeyVal = 22;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 7:
                default:
                    c = 4;
                    break;
                case 8:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 3;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 9:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 2;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
                case 10:
                    if (SystemClock.elapsedRealtime() - this.mCurTick > 400) {
                        g_byKeyVal = 9;
                        if (mApp != null) {
                            sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                        }
                        this.mCurTick = SystemClock.elapsedRealtime();
                    }
                    c = 4;
                    break;
            }
        } else {
            c = 4;
        }
        if ((byData[c] & 255) == 0) {
            this.keyData = (byte) 0;
        }
        int i = ((byData[8] & 255) << 8) | (byData[9] & 255 & SupportMenu.USER_MASK);
        if (i - 480 > 0) {
            iBIT_ON = BIT_ON((SupportMenu.USER_MASK - i) / 12, 7);
            Log.i(TAG, "iTrackTmp left : " + iBIT_ON);
        } else {
            iBIT_ON = i / 12;
            Log.i(TAG, "iTrackTmp right : " + iBIT_ON);
        }
        try {
            if (mApp != null && mApp.getEvtService() != null && mApp.getEvtService().IsBackCarConneted()) {
                sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        byte[] bArr2 = new byte[5];
        bArr2[4] = byData[11];
        onGolf7DoorInfor(bArr2);
    }

    private void onGolf7DoorInfor(byte[] byData) {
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
    public void onDasAutoEngineSpeed(byte[] byData) {
        Log.e(TAG, "---------onDasAutoEngineSpeed-----------");
        if (byData.length < 11) {
            return;
        }
        this.byEngineSpeedH = (byte) (byData[10] & 255);
        this.byEngineSpeedL = (byte) (byData[11] & 255);
        byte[] bArr = {(byte) this.iCarSpeed, byData[10], byData[11]};
        Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public void onDasAutoRadarInforEvt1(byte[] byData) {
        boolean z;
        Log.i(TAG, "onDasAutoRadarInforEvt1: " + EventUtils.bytesToHexString(byData));
        for (int i = 0; i < 4; i++) {
            int i2 = i + 2;
            if ((byData[i2] & 255) == 0) {
                m_stBackRadarInfo[i] = (byte) this.iRadarArray[8];
            } else {
                int i3 = (byData[i2] & 255) / 23;
                if (i3 >= 0 && i3 <= 7) {
                    m_stBackRadarInfo[i] = (byte) this.iRadarArray[i3];
                } else {
                    m_stBackRadarInfo[i] = (byte) this.iRadarArray[8];
                }
            }
        }
        for (int i4 = 0; i4 < 4; i4++) {
            int i5 = i4 + 6;
            if ((byData[i5] & 255) == 0) {
                m_stHeadRadarInfo[i4] = (byte) this.iRadarArray[8];
            } else {
                int i6 = (byData[i5] & 255) / 23;
                if (i6 >= 0 && i6 <= 7) {
                    m_stHeadRadarInfo[i4] = (byte) this.iRadarArray[i6];
                } else {
                    m_stHeadRadarInfo[i4] = (byte) this.iRadarArray[8];
                }
            }
        }
        boolean z2 = true;
        byte[] bArr = {1, m_stHeadRadarInfo[0], m_stHeadRadarInfo[1], m_stHeadRadarInfo[2], m_stHeadRadarInfo[3], m_stBackRadarInfo[0], m_stBackRadarInfo[1], m_stBackRadarInfo[2], m_stBackRadarInfo[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        if (this.mCarType == 142 || this.mCarType == 141) {
            if (m_stBackRadarInfoOld == null) {
                m_stBackRadarInfoOld = new byte[m_stBackRadarInfo.length];
            } else {
                if (!Arrays.equals(m_stBackRadarInfo, m_stBackRadarInfoOld)) {
                    if (m_stBackRadarInfo.length != m_stBackRadarInfoOld.length) {
                        m_stBackRadarInfoOld = new byte[m_stBackRadarInfo.length];
                    }
                    ArrayCopyUtil.arraycopy(m_stBackRadarInfo, 0, m_stBackRadarInfoOld, 0, m_stBackRadarInfo.length);
                    z = true;
                }
                if (m_stHeadRadarInfoOld == null) {
                    m_stHeadRadarInfoOld = new byte[m_stHeadRadarInfo.length];
                } else {
                    if (!Arrays.equals(m_stHeadRadarInfo, m_stHeadRadarInfoOld)) {
                        if (m_stHeadRadarInfo.length != m_stHeadRadarInfoOld.length) {
                            m_stHeadRadarInfoOld = new byte[m_stHeadRadarInfo.length];
                        }
                        ArrayCopyUtil.arraycopy(m_stHeadRadarInfo, 0, m_stHeadRadarInfoOld, 0, m_stHeadRadarInfo.length);
                    }
                    if (z2) {
                        EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                        SetRadarData(bArr);
                        Log.i(TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                        return;
                    }
                    return;
                }
                z2 = z;
                if (z2) {
                    EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                    SetRadarData(bArr);
                    Log.i(TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                    return;
                }
                return;
            }
            z = false;
            if (m_stHeadRadarInfoOld == null) {
                m_stHeadRadarInfoOld = new byte[m_stHeadRadarInfo.length];
            } else {
                if (!Arrays.equals(m_stHeadRadarInfo, m_stHeadRadarInfoOld)) {
                    if (m_stHeadRadarInfo.length != m_stHeadRadarInfoOld.length) {
                        m_stHeadRadarInfoOld = new byte[m_stHeadRadarInfo.length];
                    }
                    ArrayCopyUtil.arraycopy(m_stHeadRadarInfo, 0, m_stHeadRadarInfoOld, 0, m_stHeadRadarInfo.length);
                }
                if (z2) {
                    EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                    SetRadarData(bArr);
                    Log.i(TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                    return;
                }
                return;
            }
            z2 = z;
            if (z2) {
                EventUtils.sendBroadcastRadar(this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                SetRadarData(bArr);
                Log.i(TAG, "MCU_CAR_CAN_RADAR_INFO: " + EventUtils.bytesToHexString(bArr));
                return;
            }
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

    public void SetRadarData(byte[] byData) {
        if (this.mCarType == 142 || this.mCarType == 141) {
            this.mHandler.sendMessage(this.mHandler.obtainMessage(4152, byData));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVWAirInfor() {
        boolean z;
        DayNightTextView dayNightTextView;
        Log.i(TAG, "refreshVWAirInfor == ");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnAQS, this.mCarAirState.bAQSCircle);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFWndWiperHeat, this.mCarAirState.bFrontHotOn);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z2 = true;
        }
        boolean z3 = z2;
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
            z3 = true;
        }
        if (z3) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        TempView tempView3 = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView3 != null) {
            tempView3.setText(str3);
        }
        setAirBtnColor(R.id.btnRearAuto, this.mCarAirState.bRearAutoOn);
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        if ((this.mCarType == 141 || this.mCarType == 142) && (dayNightTextView = (DayNightTextView) this.mCarAirView.findViewById(R.id.tv_auto_level)) != null) {
            dayNightTextView.setSelect(this.mCarAirState.bSmallAutoOn);
            if (this.mCarAirState.bSmallAutoOn) {
                dayNightTextView.setText("" + (this.mCarAirState.iAutoMode + 1));
            }
        }
    }

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (level >= 8) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (DasAutoCan.this.mBtnDelLongClick != null) {
                    DasAutoCan.this.mBtnDelLongClick.exitThread();
                    DasAutoCan.this.mBtnDelLongClick = null;
                }
                DasAutoCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                DasAutoCan.this.mBtnDelLongClick.setView(v, this, this);
                DasAutoCan.this.mBtnDelLongClick.start();
                DasAutoCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (DasAutoCan.this.mBtnDelLongClick != null) {
                return DasAutoCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-32, 2, 0, 0};
            switch (v.getId()) {
                case R.id.BtnAirStrength /* -1609957365 */:
                    if (DasAutoCan.this.mCarAirState.iAirStrength == 0) {
                        bArr[2] = 51;
                        bArr[3] = 0;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 51;
                        bArr[3] = 1;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    } else if (DasAutoCan.this.mCarAirState.iAirStrength == 1) {
                        bArr[2] = 52;
                        bArr[3] = 0;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 52;
                        bArr[3] = 1;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 50;
                        bArr[3] = 0;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 50;
                        bArr[3] = 1;
                        DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 23;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 24;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 24;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    bArr[2] = 49;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 49;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 21;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 25;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 25;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 16;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 16;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    bArr[2] = 55;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 55;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 19;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 10;
                    bArr[3] = 10;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 10;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    DasAutoCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 57;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 57;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 56;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 56;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 9;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 9;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    DasAutoCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 3;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 3;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 2;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 2;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 11;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 11;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 1;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 20;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanAdd /* -1609954531 */:
                    bArr[2] = 41;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 41;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearFanSub /* -1609954528 */:
                    bArr[2] = 40;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 40;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    bArr[2] = 39;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 39;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    bArr[2] = 38;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 38;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRearRearLock /* -1609954514 */:
                    bArr[2] = 42;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 42;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 5;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 5;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 4;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 4;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 13;
                    bArr[3] = 0;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 13;
                    bArr[3] = 1;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 6;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 7;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 12;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 13;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 14;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 15;
                    DasAutoCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    class CYTVWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CYTVWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (DasAutoCan.this.mBtnDelLongClick != null) {
                    DasAutoCan.this.mBtnDelLongClick.exitThread();
                    DasAutoCan.this.mBtnDelLongClick = null;
                }
                DasAutoCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                DasAutoCan.this.mBtnDelLongClick.setView(v, this, this);
                DasAutoCan.this.mBtnDelLongClick.start();
                DasAutoCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (DasAutoCan.this.mBtnDelLongClick != null) {
                return DasAutoCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.e(DasAutoCan.TAG, ":CheckBox " + view.getId());
            switch (view.getId()) {
                case R.id.btnAuto /* -1609955031 */:
                    byte[] bArr = new byte[3];
                    bArr[0] = 58;
                    bArr[1] = 2;
                    bArr[2] = (byte) (!DasAutoCan.this.mCarAirState.bSmallAutoOn ? 2 : 0);
                    if (DasAutoCan.this.mCarAirState.iAutoMode == 0) {
                        bArr[2] = 1;
                    } else if (DasAutoCan.this.mCarAirState.iAutoMode == 1) {
                        bArr[2] = 2;
                    } else {
                        bArr[2] = 0;
                    }
                    DasAutoCan.sendVWCanData(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    Log.i(DasAutoCan.TAG, "****btnCarInnerLoop*****");
                    DasAutoCan.sendVWCanData(new byte[]{58, 1, (byte) (!DasAutoCan.this.mCarAirState.bOutCircleOn ? 1 : 0)});
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 4, DasAutoCan.this.mCarAirState.bFunDirectLevel ? (byte) 1 : (byte) 0});
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 3, DasAutoCan.this.mCarAirState.bFunDirectHead ? (byte) 1 : (byte) 0});
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 3, (byte) (!DasAutoCan.this.mCarAirState.bFunDirectHead ? 1 : 0)});
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 11, (byte) (!DasAutoCan.this.mCarAirState.bFrontHotOn ? 1 : 0)});
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    if (DasAutoCan.this.mCarAirState.byFunStrength < 7) {
                        DasAutoCan.this.mCarAirState.byFunStrength++;
                    }
                    DasAutoCan.sendVWCanData(new byte[]{58, 7, (byte) DasAutoCan.this.mCarAirState.byFunStrength});
                    DasAutoCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 5, (byte) (!DasAutoCan.this.mCarAirState.bFunDirectFoot ? 1 : 0)});
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 4, (byte) (!DasAutoCan.this.mCarAirState.bFunDirectLevel ? 1 : 0)});
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    if (DasAutoCan.this.mCarAirState.byFunStrength > 0) {
                        DasAutoCan.this.mCarAirState.byFunStrength--;
                    }
                    byte[] bArr2 = {58, 7, (byte) DasAutoCan.this.mCarAirState.byFunStrength};
                    Log.i(DasAutoCan.TAG, "btnFanSub sendToCan: ");
                    DasAutoCan.sendVWCanData(bArr2);
                    DasAutoCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (DasAutoCan.this.m_byLeftTemp >= 34 && DasAutoCan.this.m_byLeftTemp <= 62) {
                        DasAutoCan.this.m_byLeftTemp++;
                    } else {
                        DasAutoCan.this.m_byLeftTemp = 34;
                    }
                    if (DasAutoCan.this.m_byLeftTemp > 62) {
                        DasAutoCan.this.m_byLeftTemp = 255;
                    }
                    DasAutoCan.sendVWCanData(new byte[]{58, 8, (byte) DasAutoCan.this.m_byLeftTemp});
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (DasAutoCan.this.m_byLeftTemp >= 34 && DasAutoCan.this.m_byLeftTemp <= 62) {
                        DasAutoCan.this.m_byLeftTemp--;
                    } else {
                        DasAutoCan.this.m_byLeftTemp = 62;
                    }
                    if (DasAutoCan.this.m_byLeftTemp < 34) {
                        DasAutoCan.this.m_byLeftTemp = EventUtils.CARTYPE_TITAN;
                    }
                    DasAutoCan.sendVWCanData(new byte[]{58, 8, (byte) DasAutoCan.this.m_byLeftTemp});
                    break;
                case R.id.btnPower /* -1609954624 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 7, (byte) (!DasAutoCan.this.mCarAirState.bAirOn ? 1 : 0)});
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (DasAutoCan.this.m_byRighTemp >= 34 && DasAutoCan.this.m_byRighTemp <= 62) {
                        DasAutoCan.this.m_byRighTemp++;
                    } else {
                        DasAutoCan.this.m_byRighTemp = 34;
                    }
                    if (DasAutoCan.this.m_byRighTemp > 62) {
                        DasAutoCan.this.m_byRighTemp = 255;
                    }
                    DasAutoCan.sendVWCanData(new byte[]{58, 9, (byte) DasAutoCan.this.m_byRighTemp});
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (DasAutoCan.this.m_byRighTemp >= 34 && DasAutoCan.this.m_byRighTemp <= 62) {
                        DasAutoCan.this.m_byRighTemp--;
                    } else {
                        DasAutoCan.this.m_byRighTemp = 62;
                    }
                    if (DasAutoCan.this.m_byRighTemp < 34) {
                        DasAutoCan.this.m_byRighTemp = EventUtils.CARTYPE_TITAN;
                    }
                    DasAutoCan.sendVWCanData(new byte[]{58, 9, (byte) DasAutoCan.this.m_byRighTemp});
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    DasAutoCan.sendVWCanData(new byte[]{58, 10, (byte) (!DasAutoCan.this.mCarAirState.bWheelHeat ? 1 : 0)});
                    break;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    if (DasAutoCan.this.mCarAirState.byFunStrength < 7) {
                        DasAutoCan.this.mCarAirState.byFunStrength++;
                    }
                    byte[] bArr = {58, 7, (byte) DasAutoCan.this.mCarAirState.byFunStrength};
                    Log.i(DasAutoCan.TAG, "btnFanSub sendToCan: ");
                    DasAutoCan.sendVWCanData(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    if (DasAutoCan.this.mCarAirState.byFunStrength > 0) {
                        DasAutoCan.this.mCarAirState.byFunStrength--;
                    }
                    byte[] bArr2 = {58, 7, (byte) DasAutoCan.this.mCarAirState.byFunStrength};
                    Log.i(DasAutoCan.TAG, "btnFanSub sendToCan: ");
                    DasAutoCan.sendVWCanData(bArr2);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    DasAutoCan.this.sendVWAirKey(9);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    DasAutoCan.this.sendVWAirKey(10);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    DasAutoCan.this.sendVWAirKey(11);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    DasAutoCan.this.sendVWAirKey(12);
                    return false;
                default:
                    return false;
            }
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void SendModeInfo(int iMode) {
        if (iMode == 6) {
            sendVWModeState(10, "Phone");
        } else if (iMode == 7) {
            sendVWModeState(10, "A2DP");
        } else {
            if (iMode != 40) {
                return;
            }
            sendVWModeState(12, "AUX");
        }
    }

    public static void sendVWModeState(int mode, String strModeInfor) {
        char[] charArray;
        int length;
        byte[] bArr = new byte[14];
        bArr[0] = -31;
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

    public void sendVolState(boolean muteState, int vol) {
        sendVWDisplay2(muteState ? "    MUTE    " : " VOLUME: " + vol);
    }

    public void sendVWDisplay2(String strDisp2) {
        char[] charArray;
        int length;
        byte[] bArr = new byte[14];
        bArr[0] = -29;
        bArr[1] = 0;
        if (strDisp2 == null || strDisp2.length() <= 0) {
            charArray = null;
            length = 0;
        } else {
            charArray = strDisp2.toCharArray();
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

    public static void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) HEAD_CHAR0;
        bArr[1] = (byte) HEAD_CHAR1;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        Log.e(TAG, "--------sendVWCanData---------" + EventUtils.bytesToHexString(bArr));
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

    public static void notifyToRefreshConsole() {
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
    }
}
