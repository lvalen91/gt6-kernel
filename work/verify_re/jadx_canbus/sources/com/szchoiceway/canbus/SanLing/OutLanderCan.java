package com.szchoiceway.canbus.SanLing;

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
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class OutLanderCan extends BaseCan {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_FRONT_RADAR_CMD = 35;
    public static final byte CAN_REAR_RADAR_CMD = 34;
    public static final byte CAN_WHEEL_INFO_CMD = 41;
    public static final byte CYT_CAM_RADAR_INFO_CMD = 3;
    public static final byte CYT_OULANDE_CAN_DOOR = 65;
    private static final byte CYT_OULANDE_CAN_WHEEL = 38;
    private static final int CYT_XFY_AIR_INFOR = 85;
    private static final byte OULANDE_CAN_BASIC_INFO = 36;
    private static final byte OULANDE_CAN_GONGFANG = 23;
    private static final byte OULANDE_CAN_KEY = 32;
    private static final byte OULANDE_CAN_SPEED_INFO = 22;
    private static final byte OULANDE_CAN_VERSION = 48;
    private static final byte OULANDE_CAR_SET_INFO = 64;
    protected static final String TAG = "OutLanderCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray;
    private Handler mHandler;
    protected SysInforModule mModel;
    private VWClickEvent mVWClickEvt;
    public View mlytHighLanderRearAir;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold_wc = new byte[9];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static PowerEntity powerEntity = new PowerEntity();
    private static boolean mVWAirkeyState = true;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public static PowerEntity getpowerEntity() {
        return powerEntity;
    }

    public OutLanderCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mlytHighLanderRearAir = null;
        this.mVWClickEvt = new VWClickEvent();
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.OutLanderCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    if (OutLanderCan.this.mAirSupplierID == 12) {
                        OutLanderCan.this.refreshOuLanDeXPAirInfor();
                        return;
                    }
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        OutLanderCan.this.refreshOuLanDeXPAirInfor();
                        return;
                    } else {
                        OutLanderCan.this.refreshOuLanDeAirInfor(bArr);
                        OutLanderCan.this.refreshOuLanDeXPAirInfor();
                        return;
                    }
                }
                if (i == 4097) {
                    Log.i(OutLanderCan.TAG, "WHAT_AUTO_EXIT");
                    OutLanderCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    OutLanderCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Log.i(OutLanderCan.TAG, "mbyDoorData WHAT_CAN_DOOR_EVT: " + ((int) BaseCan.mbyDoorData));
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    OutLanderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i != OutLanderCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                if (OutLanderCan.this.bFirstPowerOn) {
                    OutLanderCan.this.bFirstPowerOn = false;
                    OutLanderCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    OutLanderCan.this.sendQToCan((byte) 48, (byte) 0);
                    OutLanderCan.this.sendQToCan((byte) 23, (byte) 0);
                    OutLanderCan.this.sendQToCan((byte) 36, (byte) 0);
                    OutLanderCan.this.sendQToCan((byte) 33, (byte) 0);
                }
                OutLanderCan.this.sendVWAirKey(7);
                OutLanderCan.this.mHandler.removeMessages(OutLanderCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                OutLanderCan.this.mHandler.sendEmptyMessageDelayed(OutLanderCan.WHAT_SEND_CAN_SYS_TIME_EVT, 5000L);
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        int[] iArr = this.iRadarArray;
        iArr[0] = 160;
        iArr[1] = 2;
        iArr[2] = 30;
        iArr[3] = 60;
        iArr[4] = 110;
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        if (this.mAirSupplierID == 12) {
            this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        }
        Log.i(TAG, "***TDRichanCan****");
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
        try {
            if (this.mProcessHandler != null) {
                this.mProcessHandler.sendMessage(this.mProcessHandler.obtainMessage(0, byData));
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
        if (this.mAirSupplierID == 12) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_sanling_xp);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_sanling_oulande_cyt);
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnECO, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 22; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mVWClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (OutLanderCan.this.mBtnDelLongClick != null) {
                    OutLanderCan.this.mBtnDelLongClick.exitThread();
                    OutLanderCan.this.mBtnDelLongClick = null;
                }
                OutLanderCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                OutLanderCan.this.mBtnDelLongClick.setView(v, this, this);
                OutLanderCan.this.mBtnDelLongClick.start();
                OutLanderCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (OutLanderCan.this.mBtnDelLongClick != null) {
                return OutLanderCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    OutLanderCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    OutLanderCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    OutLanderCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    OutLanderCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    OutLanderCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (OutLanderCan.this.mlytHighLanderRearAir != null) {
                        if (OutLanderCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            OutLanderCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            OutLanderCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            OutLanderCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            OutLanderCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            OutLanderCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            OutLanderCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            OutLanderCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            OutLanderCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    OutLanderCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    OutLanderCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    OutLanderCan.this.sendVWAirKey(20);
                    OutLanderCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    OutLanderCan.this.sendVWAirKey(36);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    OutLanderCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    OutLanderCan.this.sendVWAirKey(21);
                    OutLanderCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    OutLanderCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (OutLanderCan.this.mLogoType == 198 || OutLanderCan.this.mLogoType == 199 || OutLanderCan.this.mCarType == 264) {
                        if (OutLanderCan.this.bYouTai) {
                            OutLanderCan.this.sendVWAirKey(11);
                        } else {
                            OutLanderCan.this.sendVWAirKey(9);
                        }
                    } else {
                        OutLanderCan.this.sendVWAirKey(9);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if ((OutLanderCan.this.mLogoType == 198 || OutLanderCan.this.mLogoType == 199 || OutLanderCan.this.mCarType == 264) && OutLanderCan.this.bYouTai) {
                        OutLanderCan.this.sendVWAirKey(12);
                    } else {
                        OutLanderCan.this.sendVWAirKey(10);
                    }
                    OutLanderCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    OutLanderCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    OutLanderCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    OutLanderCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    OutLanderCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLeftAirAdd /* -1609954526 */:
                    OutLanderCan.this.sendVWAirKey(43);
                    break;
                case R.id.btnRearLeftAirSub /* -1609954525 */:
                    OutLanderCan.this.sendVWAirKey(44);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    OutLanderCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (OutLanderCan.this.mLogoType == 198 || OutLanderCan.this.mLogoType == 199 || OutLanderCan.this.mCarType == 264) {
                        if (OutLanderCan.this.bYouTai) {
                            OutLanderCan.this.sendVWAirKey(9);
                        } else {
                            OutLanderCan.this.sendVWAirKey(11);
                        }
                    } else {
                        OutLanderCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (OutLanderCan.this.mLogoType == 198 || OutLanderCan.this.mLogoType == 199 || OutLanderCan.this.mCarType == 264) {
                        if (OutLanderCan.this.bYouTai) {
                            OutLanderCan.this.sendVWAirKey(10);
                        } else {
                            OutLanderCan.this.sendVWAirKey(12);
                        }
                    } else {
                        OutLanderCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    OutLanderCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    OutLanderCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    OutLanderCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    OutLanderCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    OutLanderCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    OutLanderCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    OutLanderCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        if (this.mAirSupplierID == 4 || this.mAirSupplierID == 6 || this.mAirSupplierID == 7 || this.mAirSupplierID == 12) {
            sendCytAirKey(key);
            return;
        }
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

    public void sendCytAirKey(int key) {
        byte[] bArr = new byte[7];
        bArr[0] = 51;
        bArr[1] = 5;
        bArr[2] = (byte) (key & 255);
        bArr[3] = (byte) (mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[4] = 0;
        bArr[5] = 1;
        if (this.mCarType == 143 || this.mCarType == 144 || this.mCarType == 145 || this.mCarType == 146 || this.mCarType == 264) {
            if (this.mCarType == 143 || this.mCarType == 145) {
                bArr[5] = 1;
            } else {
                bArr[5] = 2;
            }
        }
        bArr[6] = -86;
        mVWAirkeyState = !mVWAirkeyState;
        SendAirCmdLstToCanbus(bArr);
        SystemClock.sleep(5L);
        SendAirCmdLstToCanbus(bArr);
        SystemClock.sleep(5L);
        SendAirCmdLstToCanbus(bArr);
    }

    public void SendAirCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        int i = 0;
        bArr[0] = 46;
        int i2 = 0;
        while (i2 < czData.length) {
            int i3 = i2 + 1;
            bArr[i3] = czData[i2];
            i2 = i3;
        }
        byte b = 0;
        for (int i4 = 1; i4 < czData.length + 1; i4++) {
            b = (byte) (b + bArr[i4]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        byte[] bArr2 = new byte[length + 1];
        bArr2[0] = 48;
        while (i < length) {
            int i5 = i + 1;
            bArr2[i5] = bArr[i];
            i = i5;
        }
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            Log.i(TAG, "SendAirCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan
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
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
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

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                OutLanderCan.this.mHandler.removeMessages(4097);
                OutLanderCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(OutLanderCan.TAG, "onReceive WHAT_SHOW_WND");
                OutLanderCan.this.mHandler.sendEmptyMessage(4099);
            } else if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                OutLanderCan.this.updateCarAirWnd();
            } else if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                OutLanderCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                OutLanderCan.this.mHandler.sendEmptyMessage(4102);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.SanLing.OutLanderCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    OutLanderCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.OutLanderCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                OutLanderCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(OutLanderCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 3) {
                                OnHandleCanRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackXPCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 85) {
                                OnHandleCYTCarAirInfo(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 23) {
                                onHandleCANPOWERAMPLIFIERSTATECMD(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanCarSetInfoCmd(bydata);
                                return;
                            }
                            if (b != 65) {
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
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                }
                                return;
                            }
                            OnHandleCanCarbodyInforCmd(bydata);
                        }

                        public void OnHandleCanCarSetInfoCmd(byte[] bydata) {
                            Log.i(OutLanderCan.TAG, "OnHandleCanCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            OutLanderCan.m_stBasicInfo.iTurnSignalAnswerback = (bydata[3] & 224) >> 5;
                            OutLanderCan.m_stBasicInfo.iReUnlockTimeAfterLocking = (bydata[3] & 12) >> 2;
                            OutLanderCan.m_stBasicInfo.iWindshieldWipersIntermittentOperation = (bydata[4] & 192) >> 6;
                            OutLanderCan.m_stBasicInfo.iWipersLinkedToWasher = (bydata[4] & 32) >> 5;
                            OutLanderCan.m_stBasicInfo.iAutomaticWasherLever = (bydata[4] & 16) >> 4;
                            OutLanderCan.m_stBasicInfo.iRearWiperIntermittentInterval = (bydata[4] & 12) >> 2;
                            OutLanderCan.m_stBasicInfo.iRearWiperReverse = (bydata[4] & 2) >> 1;
                            OutLanderCan.m_stBasicInfo.iHeadlightAutoOff = (bydata[5] & 128) >> 7;
                            OutLanderCan.m_stBasicInfo.iAutoLightTiming = (bydata[5] & 112) >> 4;
                            OutLanderCan.m_stBasicInfo.iHeadlightTimeoutExitingVehicle = (bydata[5] & 14) >> 1;
                            OutLanderCan.m_stBasicInfo.iExteriorLightsRemoteUnlock = (bydata[6] & 192) >> 6;
                            OutLanderCan.m_stBasicInfo.iInteriorLightTimeout = (bydata[6] & 48) >> 4;
                            OutLanderCan.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed = bydata[6] & 7;
                            OutLanderCan.m_stBasicInfo.iSignalOperationConditions = (bydata[7] & 128) >> 7;
                            OutLanderCan.m_stBasicInfo.iOneTouchLeverGiving3Flashes = (bydata[7] & 64) >> 6;
                            OutLanderCan.m_stBasicInfo.iOperatingTimeLeverTrigger3Flashes = (bydata[7] & 32) >> 5;
                            OutLanderCan.m_stBasicInfo.iTimingAutoRelock = (bydata[7] & 24) >> 3;
                            OutLanderCan.m_stBasicInfo.iDoorsBeUnlocked = (bydata[7] & 4) >> 2;
                            OutLanderCan.m_stBasicInfo.iAutomaticDoorUnlock = 3 & bydata[7];
                            OutLanderCan.m_stBasicInfo.iRecirculationAutomaticControl = (bydata[8] & 128) >> 7;
                            OutLanderCan.m_stBasicInfo.iAircConditionerAutomaticControl = (bydata[8] & 64) >> 6;
                            OutLanderCan.m_stBasicInfo.iFootWindshieldAirflowRatio = (bydata[8] & 48) >> 4;
                            OutLanderCan.m_stBasicInfo.iFaceFootAirflowRatio = (bydata[8] & 12) >> 2;
                            OutLanderCan.m_stBasicInfo.iAutomaticRearDefrostAtEngineStart = (bydata[8] & 2) >> 1;
                            OutLanderCan.m_stBasicInfo.iAutoFoldWingMirrors = (bydata[9] & 192) >> 6;
                            OutLanderCan.m_stBasicInfo.iAccessoryPowerTimeoutIgnitionSwitchACCOnly = (bydata[9] & 48) >> 4;
                            OutLanderCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanRadarInfoCmd(byte[] bydata) {
                            Log.i(OutLanderCan.TAG, "OnHandleCanRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) OutLanderCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) OutLanderCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) OutLanderCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) OutLanderCan.this.iRadarArray[bydata[6]];
                            }
                            if (bydata[7] >= 0 && bydata[7] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) OutLanderCan.this.iRadarArray[bydata[7]];
                            }
                            if (bydata[8] >= 0 && bydata[8] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) OutLanderCan.this.iRadarArray[bydata[8]];
                            }
                            if (bydata[9] >= 0 && bydata[9] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) OutLanderCan.this.iRadarArray[bydata[9]];
                            }
                            if (bydata[10] >= 0 && bydata[10] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) OutLanderCan.this.iRadarArray[bydata[10]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(OutLanderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarbodyInforCmd(byte[] bydata) {
                            OutLanderCan.this.byEngineSpeedH = (byte) (bydata[3] & 255);
                            OutLanderCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            OutLanderCan.this.iCarSpeed = ((bydata[5] & 255) * 256) + (bydata[6] & 255);
                            byte[] bArr = {(byte) OutLanderCan.this.iCarSpeed, OutLanderCan.this.byEngineSpeedH, OutLanderCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            OutLanderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanWheelTrackXPCmd(byte[] bydata) {
                            int iBIT_ON;
                            if (OutLanderCan.this.mAirSupplierID == 4 || OutLanderCan.this.mAirSupplierID == 12) {
                                BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                                int i = BaseCan.m_iWheelTrackData & 2047;
                                if ((BaseCan.m_iWheelTrackData & 2048) > 0) {
                                    iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 35, 7);
                                } else {
                                    iBIT_ON = i / 35;
                                }
                                if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                    return;
                                }
                                try {
                                    if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                        BaseCan.sendBroadcastCanDataExtra(OutLanderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                    }
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(OutLanderCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            if (OutLanderCan.this.mAirSupplierID != 7) {
                                return;
                            }
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if ((BaseCan.m_iWheelTrackData & 2048) > 0) {
                                Log.i(OutLanderCan.TAG, "right ===badao  " + i);
                                iBIT_ON = i / 10;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 10, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(OutLanderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        private void onHandleCANPOWERAMPLIFIERSTATECMD(byte[] bydata) {
                            Log.i(OutLanderCan.TAG, "onHandle_CAN_POWER_AMPLIFIER_STATE_CMD_sanling: " + EventUtils.bytesToHexString(bydata));
                            OutLanderCan.powerEntity.currentFAD = (bydata[3] & 255) - 11;
                            Log.e(OutLanderCan.TAG, OutLanderCan.powerEntity.currentFAD + "------------------");
                            OutLanderCan.powerEntity.currentBAL = (bydata[4] & 255) - 11;
                            OutLanderCan.powerEntity.equalizer = bydata[5] & 255;
                            OutLanderCan.powerEntity.currentBASS = (bydata[6] & 255) - 7;
                            OutLanderCan.powerEntity.currentTRE = (bydata[7] & 255) - 7;
                            OutLanderCan.powerEntity.currentMTD = (bydata[8] & 255) - 7;
                            OutLanderCan.powerEntity.currentPUNCH = (bydata[9] & 255) - 5;
                            OutLanderCan.powerEntity.vol = bydata[10] & 255;
                            OutLanderCan.powerEntity.currentSurrondType = bydata[11] & 255;
                            OutLanderCan.powerEntity.currentListenPosition = bydata[12] & 255;
                            OutLanderCan.powerEntity.currentPrimidiaHD = bydata[13] & 255;
                            OutLanderCan.powerEntity.currentSCV = bydata[14] & 255;
                            OutLanderCan.powerEntity.currentDolbyVolume = bydata[15] & 255;
                            OutLanderCan.powerEntity.powerState = bydata[16] & 1;
                            OutLanderCan.this.mContext.sendBroadcastAsUser(new Intent("com.szchoiceway.canbus.test.PowerEntity"), UserHandle.ALL);
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            if (OutLanderCan.this.mAirSupplierID != 12) {
                                return;
                            }
                            OutLanderCan.this.iCarSpeed = (((bydata[4] & 255) * 256) + (bydata[3] & 255)) / 100;
                            byte[] bArr = {(byte) OutLanderCan.this.iCarSpeed, OutLanderCan.this.byEngineSpeedH, OutLanderCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            OutLanderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(OutLanderCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(OutLanderCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                            } else if (bydata[4] == 0) {
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 1) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 2) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 3) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 4) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 8) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                    }
                                }
                            } else if (bydata[4] == 2) {
                                BaseCan.receive_can_key_time++;
                                if (BaseCan.iCanCar_button == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 18;
                                } else if (BaseCan.iCanCar_button == 2) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.g_byKeyVal = 19;
                                } else if (BaseCan.iCanCar_button == 3) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 7;
                                    }
                                } else if (BaseCan.iCanCar_button == 4) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 8;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(OutLanderCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                OutLanderCan.this.sendBroadcastCanKeyExtra(OutLanderCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            if (OutLanderCan.this.mAirSupplierID != 12) {
                                return;
                            }
                            Log.i(OutLanderCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = true;
                            boolean z2 = false;
                            if ((bydata[3] & 128) > 0) {
                                OutLanderCan.this.mCarAirState.bAirOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                OutLanderCan.this.mCarAirState.bAcOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                OutLanderCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                OutLanderCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                OutLanderCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                OutLanderCan.this.mCarAirState.bDualOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                OutLanderCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                OutLanderCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                OutLanderCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                OutLanderCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                OutLanderCan.this.mCarAirState.bRequestShowAirInfo = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bRequestShowAirInfo = false;
                            }
                            OutLanderCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if ((bydata[7] & 64) > 0) {
                                OutLanderCan.this.mCarAirState.bRearOn = true;
                            } else {
                                OutLanderCan.this.mCarAirState.bRearOn = false;
                            }
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            if (Arrays.equals(OutLanderCan.mAirDataold, bydata)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, OutLanderCan.mAirDataold, 0, 8);
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                                OutLanderCan.this.mHandler.sendEmptyMessage(4096);
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                OutLanderCan.this.mHandler.sendEmptyMessage(4096);
                                OutLanderCan.this.mHandler.sendEmptyMessage(4099);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, OutLanderCan.this.mCarAirState);
                                OutLanderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            if (leftTemp == 0) {
                                string = OutLanderCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 255) {
                                string = OutLanderCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 0 || leftTemp >= 254) ? "" : (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (!OutLanderCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            OutLanderCan.this.mCarAirState.m_byLeftTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, OutLanderCan.this.mbTmpUnitC);
                            if (rightTemp == 0) {
                                string2 = OutLanderCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 255) {
                                string2 = OutLanderCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 0 || rightTemp >= 254) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (!OutLanderCan.this.mCarAirState.bAirOn) {
                                string2 = "";
                            }
                            OutLanderCan.this.mCarAirState.m_byRighTemp = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string2, OutLanderCan.this.mbTmpUnitC);
                            OutLanderCan.this.mCarAirState.m_byRearLeftTemp = "";
                            OutLanderCan.this.mCarAirState.m_byRearRighTemp = "";
                        }

                        public void OnHandleCanRearRadarInfoCmd(byte[] bydata) {
                            if (OutLanderCan.this.mAirSupplierID != 12) {
                                return;
                            }
                            for (int i = 3; i < 7; i++) {
                                byte b = bydata[i];
                                if (b < 4 && b >= 0) {
                                    BaseCan.m_stBackRadarInfo[i - 3] = (byte) OutLanderCan.this.iRadarArray[b];
                                } else {
                                    BaseCan.m_stBackRadarInfo[i - 3] = (byte) OutLanderCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(OutLanderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (OutLanderCan.this.mAirSupplierID != 12) {
                                return;
                            }
                            for (int i = 3; i < 7; i++) {
                                byte b = bydata[i];
                                if (b < 4 && b >= 0) {
                                    BaseCan.m_stHeadRadarInfo[i - 3] = (byte) OutLanderCan.this.iRadarArray[b];
                                } else {
                                    BaseCan.m_stHeadRadarInfo[i - 3] = (byte) OutLanderCan.this.iRadarArray[0];
                                }
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(OutLanderCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 252);
                            if ((bydata[3] & 128) > 0) {
                                OutLanderCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                OutLanderCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                OutLanderCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                OutLanderCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                OutLanderCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                OutLanderCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                OutLanderCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (OutLanderCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (OutLanderCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (OutLanderCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (OutLanderCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (OutLanderCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (OutLanderCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            Log.i(OutLanderCan.TAG, "mbyDoorData: " + ((int) BaseCan.mbyDoorData));
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                OutLanderCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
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

                        public void OnHandleCYTCarAirInfo(byte[] bydata) {
                            boolean z = false;
                            if (bydata[2] == 9) {
                                ArrayCopyUtil.arraycopy(bydata, 3, OutLanderCan.mAirData, 0, 9);
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 3, OutLanderCan.mAirData, 0, 8);
                            }
                            if (!Arrays.equals(OutLanderCan.mAirData, OutLanderCan.mAirDataold_wc)) {
                                ArrayCopyUtil.arraycopy(OutLanderCan.mAirData, 0, OutLanderCan.mAirDataold_wc, 0, OutLanderCan.mAirData.length);
                                z = true;
                            }
                            if (z) {
                                OutLanderCan.this.mHandler.sendMessage(OutLanderCan.this.mHandler.obtainMessage(4096, OutLanderCan.mAirData));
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshOuLanDeAirInfor(byte[] bydata) {
        String string;
        String string2;
        Log.i(TAG, "refreshOuLanDeAirInfor: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null) {
            return;
        }
        int i = bydata[0] & 255;
        if ((this.mLogoType == 198 || this.mLogoType == 199 || this.mCarType == 264) && this.bYouTai) {
            i = bydata[1] & 255;
        }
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
        if ((this.mLogoType == 198 || this.mLogoType == 199 || this.mCarType == 264) && this.bYouTai) {
            i3 = bydata[0] & 255;
        }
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
        this.mCarAirState.byFunStrength = i5;
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        int i6 = 255 & ((bydata[2] & 240) >> 4);
        if (!this.mCarAirState.bAirOn) {
            i6 = 0;
        }
        switch (i6) {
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
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcOn = false;
        }
        if ((bydata[5] & 8) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bRearLock = false;
        }
        if ((bydata[4] & 4) > 0) {
            this.mCarAirState.bDualOn = false;
        } else {
            this.mCarAirState.bDualOn = true;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bDualOn = false;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = true;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bAcMax = false;
        }
        if ((bydata[5] & 4) > 0) {
            this.mCarAirState.bHuaFenOn = true;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bHuaFenOn = false;
        }
        if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.bRearOn = false;
        }
        Log.i(TAG, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[4] & 8));
        int i7 = bydata[5] & 3;
        if (i7 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i7 != 2 && i7 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        byte b = bydata[6];
        if (!this.mCarAirState.bAirOn) {
            this.mCarAirState.m_byRighTemp = "";
            this.mCarAirState.m_byLeftTemp = "";
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void setVWAirFanLvl(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        if (this.mAirSupplierID == 12) {
            horizonSeekBar.setMax(8);
        }
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshOuLanDeXPAirInfor() {
        boolean z;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        boolean z2 = true;
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z = true;
        }
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
        } else {
            z2 = z;
        }
        if (z2) {
            setAirWindModeAnimStart(0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
    }
}
