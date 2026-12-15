package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class XPBenchiCan extends BaseCan {
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_CAR_DOOR_CMD = 34;
    public static final byte CAN_CAR_FRONT_RADAR_INFO_CMD = 5;
    public static final byte CAN_CAR_REAR_RADAR_INFO_CMD = 4;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 38;
    public static final byte CAN_KEY_CMD = 1;
    public static final byte CAN_WHEEL_TRACK_INFO_CMD = 36;
    protected static final String TAG = "XPBenchiCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray;
    private Handler mHandler;
    protected SysInforModule mModel;
    private String mStrTelNum;
    private VWClickEvent mVWClickEvt;
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public XPBenchiCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.mVWClickEvt = new VWClickEvent();
        this.iRadarArray = new int[9];
        this.mStrTelNum = "";
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    XPBenchiCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4099) {
                    XPBenchiCan.this.showCarAirWnd();
                    return;
                }
                if (i == XPBenchiCan.WHAT_SEND_CAN_MAIL_VOL_EVT) {
                    XPBenchiCan.this.SendPhoneInfo();
                    XPBenchiCan.this.mHandler.removeMessages(XPBenchiCan.WHAT_SEND_CAN_MAIL_VOL_EVT);
                    XPBenchiCan.this.mHandler.sendEmptyMessageDelayed(XPBenchiCan.WHAT_SEND_CAN_MAIL_VOL_EVT, 2000L);
                } else {
                    if (i == 4146) {
                        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                        intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                        XPBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        XPBenchiCan.this.mHandler.removeMessages(4146);
                        return;
                    }
                    if (i == XPBenchiCan.WHAT_SEND_CAN_SYS_TIME_EVT && XPBenchiCan.this.bFirstPowerOn) {
                        XPBenchiCan.this.bFirstPowerOn = false;
                        XPBenchiCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    }
                }
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_BT_STATUS_EVT, 1000L);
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
        Log.i(TAG, "***XPBenchiCan****");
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
        SendCmdLstToCanbus(new byte[]{-127, 1, 0});
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void processCmd(byte[] byData) {
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(byData));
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_benchi_lz);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnHuafen, R.id.btnNormalMode, R.id.btnRearLock, R.id.btnAirRest};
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
                if (XPBenchiCan.this.mBtnDelLongClick != null) {
                    XPBenchiCan.this.mBtnDelLongClick.exitThread();
                    XPBenchiCan.this.mBtnDelLongClick = null;
                }
                XPBenchiCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                XPBenchiCan.this.mBtnDelLongClick.setView(v, this, this);
                XPBenchiCan.this.mBtnDelLongClick.start();
                XPBenchiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (XPBenchiCan.this.mBtnDelLongClick != null) {
                return XPBenchiCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[3] = 1;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAirRest /* -1609955055 */:
                    bArr[3] = 25;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[3] = 23;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[3] = 3;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[3] = 24;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[3] = 5;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    XPBenchiCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    XPBenchiCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[3] = 32;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[3] = 1;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[3] = 6;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-58, 2, -84, 1};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[3] = 40;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[3] = 39;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[3] = 36;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[3] = 35;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[3] = 38;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[3] = 37;
                    XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
            return false;
        }
    }

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null || iMode != 1) {
            return;
        }
        try {
            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 9, 1, -1, 0, 0, 0, 0, 0, 0, 0};
            byte radioBand = (byte) mApp.getEvtService().getRadioBand();
            if (radioBand <= 2) {
                bArr[4] = (byte) (bArr[4] | 16);
                bArr[4] = (byte) (bArr[4] | (radioBand + 1));
            } else {
                bArr[4] = (byte) (bArr[4] | 32);
                bArr[4] = (byte) (bArr[4] | (radioBand - 2));
            }
            bArr[5] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
            bArr[6] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
            bArr[7] = (byte) mApp.getEvtService().getRadioNum();
            boolean zIsMuteOn = mApp.getEvtService().IsMuteOn();
            Log.i(TAG, "SendRadioInfo: " + zIsMuteOn);
            if (zIsMuteOn) {
                bArr[8] = (byte) (bArr[8] | 8);
            } else {
                bArr[8] = (byte) (bArr[8] | 0);
            }
            if (this.mBTConnectState >= 3) {
                bArr[8] = (byte) (bArr[8] | 4);
            } else {
                bArr[8] = (byte) (bArr[8] | 0);
            }
            SendCmdLstToCanbus(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
            return;
        }
        if (iMode == 1) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 1});
            return;
        }
        if (iMode == 10) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 4});
            return;
        }
        if (iMode == 11) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 4});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 9});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 9});
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 10});
        } else {
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 1, 7});
        }
    }

    public void SendVolInfo() {
        byte mainVolval;
        boolean zIsMuteOn;
        byte[] bArr = {-124, 2, 1, 0};
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                mainVolval = 0;
                zIsMuteOn = false;
            } else {
                mainVolval = mApp.getEvtService().getMainVolval();
                try {
                    zIsMuteOn = mApp.getEvtService().IsMuteOn();
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                    zIsMuteOn = false;
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            mainVolval = 0;
        }
        if (zIsMuteOn) {
            bArr[3] = 0;
        } else {
            bArr[3] = mainVolval;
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

    public void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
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
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                if (XPBenchiCan.this.mCarType == 92 || XPBenchiCan.this.mCarType == 93) {
                    return;
                }
                XPBenchiCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                Log.i(XPBenchiCan.TAG, "****VALID_MODE_INFOR_CHANGE****");
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = XPBenchiCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = XPBenchiCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        boolean zIsMuteOn = BaseCan.mApp.getEvtService().IsMuteOn();
                        if (validMode == 7) {
                            byte[] bArr = {EventUtils.CMD_DISC_AUTO_IN, 9, 9, -1, -1, -1, -1, -1, 2, -1, -1};
                            if (zIsMuteOn) {
                                bArr[8] = (byte) (bArr[8] | 8);
                            } else {
                                bArr[8] = (byte) (bArr[8] | 0);
                            }
                            if (XPBenchiCan.this.mBTConnectState >= 3) {
                                bArr[8] = (byte) (bArr[8] | 4);
                            } else {
                                bArr[8] = (byte) (bArr[8] | 0);
                            }
                            XPBenchiCan.this.SendCmdLstToCanbus(bArr);
                            return;
                        }
                        byte[] bArr2 = {EventUtils.CMD_DISC_AUTO_IN, 9, 4, -1, -1, 0, 0, -1, 0, 0, 0};
                        int i = validCurTrack & 255;
                        bArr2[5] = (byte) (i << 8);
                        bArr2[6] = (byte) i;
                        bArr2[9] = (byte) (minFromPosition & 255);
                        bArr2[10] = (byte) (secFromPosition & 255);
                        if (zIsMuteOn) {
                            bArr2[8] = (byte) (bArr2[8] | 8);
                        } else {
                            bArr2[8] = (byte) (bArr2[8] | 0);
                        }
                        if (XPBenchiCan.this.mBTConnectState >= 3) {
                            bArr2[8] = (byte) (bArr2[8] | 4);
                        } else {
                            bArr2[8] = (byte) (bArr2[8] | 0);
                        }
                        XPBenchiCan.this.SendCmdLstToCanbus(bArr2);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                XPBenchiCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode2 = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(XPBenchiCan.TAG, "****iValidMode**** == " + validMode2);
                    XPBenchiCan.this.SendModeInfo(validMode2);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                XPBenchiCan.this.mBaseHandler.removeMessages(4097);
                XPBenchiCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(XPBenchiCan.TAG, "onReceive WHAT_SHOW_WND");
                XPBenchiCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                XPBenchiCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                XPBenchiCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                XPBenchiCan.this.mHandler.sendEmptyMessage(4102);
                SendBTDataToCan();
            } else if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String stringExtra = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                Log.i(XPBenchiCan.TAG, "ConTract num 0 = " + stringExtra);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                Log.i(XPBenchiCan.TAG, "ConTract num = " + stringExtra);
                XPBenchiCan.this.mStrTelNum = stringExtra;
                SendBTDataToCan();
            }
        }

        public void SendBTDataToCan() {
            if (XPBenchiCan.this.mCarType == 92 || XPBenchiCan.this.mCarType == 93) {
                return;
            }
            Log.i(XPBenchiCan.TAG, "ConTract num mStrTelNum len = " + XPBenchiCan.this.mStrTelNum.length());
            byte[] bArr = new byte[XPBenchiCan.this.mStrTelNum.length() + 4];
            bArr[0] = EventUtils.CMD_SYS_RTC_TIME;
            bArr[1] = (byte) (XPBenchiCan.this.mStrTelNum.length() + 2);
            if (XPBenchiCan.this.mBTConnectState >= 4) {
                bArr[2] = (byte) (bArr[2] | 16);
            } else {
                bArr[2] = (byte) (bArr[2] | 0);
            }
            bArr[2] = (byte) (bArr[2] | XPBenchiCan.this.mStrTelNum.length());
            byte[] bytes = null;
            try {
                bytes = XPBenchiCan.this.mStrTelNum.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            if (bytes != null) {
                Log.i(XPBenchiCan.TAG, "ConTract num data len = " + bytes.length);
                ArrayCopyUtil.arraycopy(bytes, 0, bArr, 3, XPBenchiCan.this.mStrTelNum.length());
                XPBenchiCan.this.SendCmdLstToCanbus(bArr);
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XPBenchiCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.XPBenchiCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XPBenchiCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XPBenchiCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(XPBenchiCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[1];
                            if (b == 1) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 38) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 4) {
                                OnHandleCanBackRadarInfoCmd(bydata);
                                return;
                            }
                            if (b == 5) {
                                OnHandleCanFrontRadarInfoCmd(bydata);
                            } else if (b == 33) {
                                OnHandlerCarAirInfoCmd(bydata);
                            } else {
                                if (b != 34) {
                                    return;
                                }
                                OnHandleCanBasicStatusCmd(bydata);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(XPBenchiCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                XPBenchiCan.m_stBackRadarInfo[0] = (byte) XPBenchiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                XPBenchiCan.m_stBackRadarInfo[1] = (byte) XPBenchiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                XPBenchiCan.m_stBackRadarInfo[2] = (byte) XPBenchiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                XPBenchiCan.m_stBackRadarInfo[3] = (byte) XPBenchiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, XPBenchiCan.m_stHeadRadarInfo[0], XPBenchiCan.m_stHeadRadarInfo[1], XPBenchiCan.m_stHeadRadarInfo[2], XPBenchiCan.m_stHeadRadarInfo[3], XPBenchiCan.m_stBackRadarInfo[0], XPBenchiCan.m_stBackRadarInfo[1], XPBenchiCan.m_stBackRadarInfo[2], XPBenchiCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XPBenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(XPBenchiCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 7) {
                                XPBenchiCan.m_stHeadRadarInfo[0] = (byte) XPBenchiCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 7) {
                                XPBenchiCan.m_stHeadRadarInfo[1] = (byte) XPBenchiCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 7) {
                                XPBenchiCan.m_stHeadRadarInfo[2] = (byte) XPBenchiCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 7) {
                                XPBenchiCan.m_stHeadRadarInfo[3] = (byte) XPBenchiCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, XPBenchiCan.m_stHeadRadarInfo[0], XPBenchiCan.m_stHeadRadarInfo[1], XPBenchiCan.m_stHeadRadarInfo[2], XPBenchiCan.m_stHeadRadarInfo[3], XPBenchiCan.m_stBackRadarInfo[0], XPBenchiCan.m_stBackRadarInfo[1], XPBenchiCan.m_stBackRadarInfo[2], XPBenchiCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XPBenchiCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandlerCarAirInfoCmd(byte[] bydata) {
                            if (bydata.length < 8) {
                                return;
                            }
                            boolean z = true;
                            if ((bydata[3] & 128) > 0) {
                                XPBenchiCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XPBenchiCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XPBenchiCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XPBenchiCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XPBenchiCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XPBenchiCan.this.mCarAirState.bDualOn = false;
                            } else {
                                XPBenchiCan.this.mCarAirState.bDualOn = true;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XPBenchiCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XPBenchiCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XPBenchiCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XPBenchiCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XPBenchiCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XPBenchiCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            XPBenchiCan.this.mCarAirState.byMaxFunStrengthStall = 9;
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            if ((bydata[7] & 128) > 0) {
                                XPBenchiCan.this.mCarAirState.bRest = true;
                            } else {
                                XPBenchiCan.this.mCarAirState.bRest = false;
                            }
                            switchAirTemp(i, i2, 0, 0);
                            if (Arrays.equals(bydata, XPBenchiCan.mAirDataold)) {
                                z = false;
                            } else {
                                ArrayCopyUtil.arraycopy(bydata, 0, XPBenchiCan.mAirDataold, 0, 8);
                            }
                            Log.i(XPBenchiCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                XPBenchiCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, XPBenchiCan.this.mCarAirState);
                                XPBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(XPBenchiCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (leftTemp == 0) {
                                string = XPBenchiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 255) {
                                string = XPBenchiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp <= 29 || leftTemp >= 65) ? "" : (leftTemp * 0.5f) + "°C";
                            }
                            if (!XPBenchiCan.this.tempEndWithF(string)) {
                                string = EventUtils.LoadTempText(XPBenchiCan.this.mContext, string, XPBenchiCan.this.mbTmpUnitC);
                            }
                            if (!XPBenchiCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            XPBenchiCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(XPBenchiCan.TAG, "switchAirTemp: " + XPBenchiCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + XPBenchiCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = XPBenchiCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 255) {
                                string2 = XPBenchiCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp <= 29 || rightTemp >= 65) ? "" : (rightTemp * 0.5f) + "°C";
                            }
                            if (!XPBenchiCan.this.tempEndWithF(string2)) {
                                string2 = EventUtils.LoadTempText(XPBenchiCan.this.mContext, string2, XPBenchiCan.this.mbTmpUnitC);
                            }
                            XPBenchiCan.this.mCarAirState.m_byRighTemp = XPBenchiCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(XPBenchiCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            XPBenchiCan.this.iCarSpeed = ((lpCmdData[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (lpCmdData[4] & 255);
                            byte[] bArr = {(byte) XPBenchiCan.this.iCarSpeed, lpCmdData[5], lpCmdData[6]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XPBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                            BaseCan.receive_can_key_time = 0;
                            if (bydata[3] != 0) {
                                BaseCan.iCanCar_button = bydata[3] & 255;
                                Log.i(XPBenchiCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                BaseCan.receive_can_key_time = 0;
                                if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    if (BaseCan.iCanCar_button <= 255) {
                                        if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 18;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 19;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 80) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 81) {
                                            BaseCan.g_byKeyVal = 22;
                                        }
                                        BaseCan.iCanCar_button = 0;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(XPBenchiCan.TAG, "Can key Num WT== " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                XPBenchiCan.this.sendBroadcastCanKeyExtra(XPBenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(XPBenchiCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 1) > 0) {
                                XPBenchiCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XPBenchiCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XPBenchiCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XPBenchiCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XPBenchiCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XPBenchiCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XPBenchiCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XPBenchiCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (XPBenchiCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (XPBenchiCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (XPBenchiCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (XPBenchiCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (XPBenchiCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                XPBenchiCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(XPBenchiCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCan.m_iWheelTrackData & 255;
                            if (BaseCan.m_iWheelTrackData >= 128) {
                                iBIT_ON = (int) ((BaseCan.m_iWheelTrackData - 128) / 1.3f);
                            } else {
                                iBIT_ON = BaseCan.BIT_ON((int) (i / 1.3f), 7);
                            }
                            BaseCan.sendBroadcastCanDataExtra(XPBenchiCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        if (tempView != null) {
            tempView.setText(this.mCarAirState.m_byLeftTemp);
        }
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView2 != null) {
            tempView2.setText(this.mCarAirState.m_byRighTemp);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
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
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnAirRest, this.mCarAirState.bRest);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        int i = this.mCarAirState.byLeftAQSLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.byLeftAQSLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText(i + "");
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.byRightAQSLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.byRightAQSLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 == 0) {
            if (textView2 != null) {
                textView2.setText("");
            }
        } else if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
            textView2.setText("" + i2);
        }
    }

    public void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        horizonSeekBar.setMax(9);
        if (level >= 10) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }
}
