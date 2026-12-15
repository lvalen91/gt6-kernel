package com.szchoiceway.canbus.RiChan;

import android.app.AlertDialog;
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
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class TDRichanCan extends BaseCan {
    public static final byte CAN_360_LOOK_AROUND_CMD = 115;
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AMP_INFO_CMD = -109;
    public static final byte CAN_CAR_SET_CMD = 116;
    public static final byte CAN_CAR_SOS_INFO_CMD = -111;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CAR_TYPE_INFO_CMD = 96;
    public static final byte CAN_ENGINE_SPEED_CMD1 = 104;
    public static final byte CAN_FUEL_CONSUMPTION_CMD = 113;
    public static final byte CAN_INSTANT_FUEL_CONSUMPTION_CMD = 114;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MSG_REAR_DISPLAY_INFO_CMD = 118;
    public static final byte CAN_TPMS_INFO_CMD = 112;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XP_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_XP_CONSOLE_INFO_CMD = -48;
    public static final byte CAN_XP_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_XP_WHEEL_KEY_CMD = 47;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "TDRichanCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REQUEST_CYT_VERSION_EVT = 4150;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_SOS_INFO_EVT = 6281;
    private static final int WHAT_SHOW_WND = 4099;
    AlertDialog.Builder builder;
    public int[] iRadarArray2;
    private int mBTStateOld;
    private BnrRichanClickEvent mBnrRichanEvt;
    AlertDialog mDialog;
    private Handler mHandler;
    private ICallbackfn.Stub mModeCallback;
    protected SysInforModule mModel;
    private String mPhoneNum;
    private String mPhoneNumOld;
    private int m_iPlayOldMode;
    private int miValidMode;
    public int requestNum;
    private String songTitle;
    private String strOtherInfor;
    private static byte[] m_stBackRadarInfo = {-96, -96, -96, -96};
    private static byte[] m_stHeadRadarInfo = {-96, -96, -96, -96};
    private static byte[] mAirDataold = new byte[8];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public TDRichanCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.miValidMode = 0;
        this.mBnrRichanEvt = new BnrRichanClickEvent();
        this.iRadarArray2 = new int[]{EventUtils.CARTYPE_K5_HI, 110, 90, 60, 30};
        this.m_iPlayOldMode = -1;
        this.songTitle = "";
        this.strOtherInfor = "";
        this.builder = null;
        this.mDialog = null;
        this.mPhoneNum = "";
        this.mPhoneNumOld = "";
        this.mBTStateOld = -1;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.TDRichanCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        TDRichanCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        TDRichanCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4099) {
                    TDRichanCan.this.showCarAirWnd();
                    return;
                }
                if (i == TDRichanCan.WHAT_SHOW_SOS_INFO_EVT) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (TDRichanCan.this.mDialog != null) {
                        TDRichanCan.this.mDialog.getWindow().setType(2005);
                        TDRichanCan.this.mDialog.setCanceledOnTouchOutside(false);
                        TDRichanCan.this.mDialog.setTitle(TDRichanCan.this.mContext.getString(R.string.lbl_sos_call));
                        int i2 = bArr[3] & 255;
                        boolean z = i2 == 1;
                        try {
                            if (i2 != 1) {
                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                    BaseCan.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
                                }
                            } else if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                BaseCan.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), TDRichanCan.this.mModeCallback);
                                BaseCan.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                            }
                        } catch (Exception unused) {
                        }
                        if (z) {
                            TDRichanCan.this.mDialog.show();
                            return;
                        } else {
                            TDRichanCan.this.mDialog.hide();
                            return;
                        }
                    }
                    return;
                }
                if (i == 4096) {
                    TDRichanCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    TDRichanCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    TDRichanCan.this.mHandler.removeMessages(4146);
                    TDRichanCan.this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
                    return;
                }
                if (i != TDRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                try {
                    if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null && BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                        TDRichanCan.this.sendQToCan((byte) 41, (byte) 0);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                TDRichanCan.this.mHandler.removeMessages(TDRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                TDRichanCan.this.mHandler.sendEmptyMessageDelayed(TDRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
                if (TDRichanCan.this.bFirstPowerOn) {
                    TDRichanCan.this.bFirstPowerOn = false;
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-119, 1, 3});
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_CAR_Gauges, 1, 3});
                    int recordInteger = TDRichanCan.this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
                    byte[] bArr2 = {-30, 1, 0};
                    if (TDRichanCan.this.mCarType == 271) {
                        if (recordInteger == 1) {
                            bArr2[2] = 2;
                        } else if (recordInteger == 2) {
                            bArr2[2] = 4;
                        } else {
                            bArr2[2] = 1;
                        }
                    } else if (TDRichanCan.this.mCarType == 276 || TDRichanCan.this.mCarType == 41) {
                        bArr2[2] = 3;
                    }
                    TDRichanCan.this.SendCmdLstToCanbus(bArr2);
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 33});
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 118});
                }
            }
        };
        this.requestNum = 0;
        this.mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.RiChan.TDRichanCan.3
            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public boolean checkIsActive() throws RemoteException {
                return false;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        AlertDialog.Builder builder = new AlertDialog.Builder(mApp);
        this.builder = builder;
        if (builder != null) {
            this.mDialog = builder.create();
        }
        this.mHandler.sendEmptyMessageDelayed(4146, 3000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3500L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_CYT_VERSION_EVT, 2000L);
        Log.i(TAG, "***TDRichanCan****");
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

    public void SendModeInfo(int iMode) {
        SendMediaInfo(iMode);
        SendRadioInfo(iMode);
    }

    public void SendRadioInfo(int iMode) {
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 10) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 11) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 8, 19, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 5, 64, 0, 0, 0, 0, 0, 0});
            return;
        }
        if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 11, 48, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 9) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 3, 34, 0, 0, 0, 0, 0, 0});
        } else {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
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
            bArr[2] = (byte) BIT_OFF(mainVolval, 7);
        } else {
            bArr[2] = (byte) (mainVolval | 128);
        }
        SendCmdLstToCanbus(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    public void SendPhoneInfo() {
        int i;
        byte[] bArr = {-59, 1, 0};
        if (mApp == null || mApp.getEvtService() == null) {
            i = 0;
        } else {
            try {
                i = mApp.getEvtService().GetBTStatus() == 4 ? 1 : 0;
                try {
                    if (mApp.getEvtService().GetBTStatus() == 5 || mApp.getEvtService().GetBTStatus() == 6) {
                        i = 1;
                    } else if (mApp.getEvtService().GetBTStatus() == 3) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                } catch (RemoteException e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (RemoteException e2) {
                e = e2;
                i = 0;
            }
        }
        if (i == 1) {
            byte[] bArrStringToUnicode0 = stringToUnicode0(this.mPhoneNum);
            int length = bArrStringToUnicode0.length + 4;
            byte[] bArr2 = new byte[length];
            bArr2[0] = -59;
            bArr2[1] = (byte) (length - 2);
            bArr2[3] = 17;
            ArrayCopyUtil.arraycopy(bArrStringToUnicode0, 0, bArr2, 4, bArrStringToUnicode0.length);
            bArr = bArr2;
        }
        bArr[2] = (byte) i;
        if (i == this.mBTStateOld && this.mPhoneNum.equals(this.mPhoneNumOld)) {
            return;
        }
        this.mBTStateOld = i;
        this.mPhoneNumOld = this.mPhoneNum;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.MCU_MSG_MAIL_VOL);
        intentFilter.addAction(EventUtils.MCU_MSG_MUTE_STATE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_CAN_ALL_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_AIR_INFO);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction("com.szchoiceway.eventservice.navmode");
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        /* JADX WARN: Code duplicated, block: B:33:0x013b  */
        /* JADX WARN: Code duplicated, block: B:34:0x013c  */
        /* JADX WARN: Code duplicated, block: B:40:0x0151 A[Catch: RemoteException -> 0x0198, TryCatch #1 {RemoteException -> 0x0198, blocks: (B:7:0x0021, B:9:0x0025, B:11:0x002d, B:14:0x003f, B:20:0x00cd, B:23:0x00db, B:25:0x00e1, B:26:0x00e5, B:31:0x0109, B:35:0x013d, B:37:0x0143, B:39:0x0149, B:43:0x0172, B:40:0x0151, B:42:0x0157, B:27:0x00e7, B:29:0x00ed), top: B:92:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0157 A[Catch: RemoteException -> 0x0198, TryCatch #1 {RemoteException -> 0x0198, blocks: (B:7:0x0021, B:9:0x0025, B:11:0x002d, B:14:0x003f, B:20:0x00cd, B:23:0x00db, B:25:0x00e1, B:26:0x00e5, B:31:0x0109, B:35:0x013d, B:37:0x0143, B:39:0x0149, B:43:0x0172, B:40:0x0151, B:42:0x0157, B:27:0x00e7, B:29:0x00ed), top: B:92:0x0021 }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            int length;
            String validModeAblumAllInfor;
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                TDRichanCan.this.SendRadioInfo(1);
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    if (validMode == 11 || validMode == 10) {
                        int validCurTrack = BaseCan.mApp.getEvtService().getValidCurTrack() + 1;
                        int validTotTrack = BaseCan.mApp.getEvtService().getValidTotTrack();
                        int secFromPosition = TDRichanCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = TDRichanCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr = {-64, 8, 8, 19, 0, 0, 0, 0, 0, 0};
                        bArr[4] = (byte) (validCurTrack & 255);
                        bArr[5] = (byte) ((validCurTrack >> 8) & 255);
                        bArr[6] = (byte) (validTotTrack & 255);
                        bArr[7] = (byte) ((validTotTrack >> 8) & 255);
                        bArr[8] = (byte) minFromPosition;
                        bArr[9] = (byte) secFromPosition;
                        TDRichanCan.this.SendCmdLstToCanbus(bArr);
                        String validModeTitleAllInfor = BaseCan.mApp.getEvtService().getValidModeTitleAllInfor();
                        if (validMode == 7) {
                            validModeTitleAllInfor = "BTMusic";
                        }
                        String str = "";
                        if (validModeTitleAllInfor == null) {
                            validModeTitleAllInfor = "";
                        }
                        int length2 = validModeTitleAllInfor.length();
                        String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
                        int length3 = 14;
                        if (length2 > 0 && validModeTitleAllInfor.length() <= 14) {
                            length = validModeTitleAllInfor.length();
                        } else {
                            if (validModeTitleAllInfor.length() > 14) {
                                validModeTitleAllInfor = validModeTitleAllInfor.substring(0, 12) + "..";
                                length = validModeTitleAllInfor.length();
                            } else {
                                validModeTitleAllInfor = EnvironmentCompat.MEDIA_UNKNOWN;
                                i = 14;
                            }
                            byte[] bArr2 = new byte[i + 3];
                            bArr2[0] = 112;
                            bArr2[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                            bArr2[2] = 17;
                            ArrayCopyUtil.arraycopy(TDRichanCan.stringToUnicode0(validModeTitleAllInfor), 0, bArr2, 3, validModeTitleAllInfor.length() * 2);
                            TDRichanCan.this.SendCmdLstToCanbus(bArr2);
                            validModeAblumAllInfor = BaseCan.mApp.getEvtService().getValidModeAblumAllInfor();
                            if (validModeAblumAllInfor == null) {
                                str = validModeAblumAllInfor;
                            }
                            if (str.length() <= 0 && str.length() <= 14) {
                                length3 = str.length() * 2;
                                str2 = str;
                            } else if (str.length() > 14) {
                                str2 = str.substring(0, 12) + "..";
                                length3 = str2.length() * 2;
                            }
                            byte[] bArr3 = new byte[length3 + 3];
                            bArr3[0] = 113;
                            bArr3[1] = (byte) ((str2.length() * 2) + 1);
                            bArr3[2] = 17;
                            ArrayCopyUtil.arraycopy(TDRichanCan.stringToUnicode0(str2), 0, bArr3, 3, str2.length() * 2);
                            TDRichanCan.this.SendCmdLstToCanbus(bArr3);
                            return;
                        }
                        i = length * 2;
                        byte[] bArr4 = new byte[i + 3];
                        bArr4[0] = 112;
                        bArr4[1] = (byte) ((validModeTitleAllInfor.length() * 2) + 1);
                        bArr4[2] = 17;
                        ArrayCopyUtil.arraycopy(TDRichanCan.stringToUnicode0(validModeTitleAllInfor), 0, bArr4, 3, validModeTitleAllInfor.length() * 2);
                        TDRichanCan.this.SendCmdLstToCanbus(bArr4);
                        validModeAblumAllInfor = BaseCan.mApp.getEvtService().getValidModeAblumAllInfor();
                        if (validModeAblumAllInfor == null) {
                            str = validModeAblumAllInfor;
                        }
                        if (str.length() <= 0) {
                            if (str.length() > 14) {
                                str2 = str.substring(0, 12) + "..";
                                length3 = str2.length() * 2;
                            }
                        } else if (str.length() > 14) {
                            str2 = str.substring(0, 12) + "..";
                            length3 = str2.length() * 2;
                        }
                        byte[] bArr5 = new byte[length3 + 3];
                        bArr5[0] = 113;
                        bArr5[1] = (byte) ((str2.length() * 2) + 1);
                        bArr5[2] = 17;
                        ArrayCopyUtil.arraycopy(TDRichanCan.stringToUnicode0(str2), 0, bArr5, 3, str2.length() * 2);
                        TDRichanCan.this.SendCmdLstToCanbus(bArr5);
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_MSG_MAIL_VOL)) {
                TDRichanCan.this.SendVolInfo();
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    TDRichanCan.this.miValidMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(TDRichanCan.TAG, "****iValidMode**** == " + TDRichanCan.this.miValidMode);
                    TDRichanCan tDRichanCan = TDRichanCan.this;
                    tDRichanCan.SendModeInfo(tDRichanCan.miValidMode);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    TDRichanCan.this.mHandler.sendMessage(TDRichanCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                TDRichanCan.this.mHandler.removeMessages(4097);
                TDRichanCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TDRichanCan.TAG, "onReceive WHAT_SHOW_WND");
                TDRichanCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                TDRichanCan.this.updateCarAirWnd();
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                TDRichanCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TDRichanCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TDRichanCan.this.mHandler.sendEmptyMessage(4102);
                TDRichanCan.this.SendPhoneInfo();
            } else if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                TDRichanCan.this.mPhoneNum = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
                TDRichanCan.this.SendPhoneInfo();
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.TDRichanCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TDRichanCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.TDRichanCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TDRichanCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            TDRichanCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TDRichanCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -111) {
                                OnHandleSOSInfoCmd(bydata);
                                return;
                            }
                            if (b == -109) {
                                OnHandleCarAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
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
                            if (b == 118) {
                                OnHandleMsgRearDisplayInfoCmd(bydata);
                                return;
                            }
                            if (b == 47) {
                                OnHandleCanXPWheelKeyCmd(bydata);
                                return;
                            }
                            if (b != 48) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanXPBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanXPFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 112:
                                                OnHandleCanTPMSInfoCmd(bydata);
                                                break;
                                            case 113:
                                                OnHandleCanFuelInfoCmd(bydata);
                                                break;
                                            case 114:
                                                OnHandInstantFuelConsumptionCmd(bydata);
                                                break;
                                            case 115:
                                                OnHand360LookAroundCmd(bydata);
                                                break;
                                            case 116:
                                                OnHandleCarSetInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanVersionCmd(bydata);
                        }

                        public void OnHandleSOSInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleSOSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Message messageObtainMessage = TDRichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = TDRichanCan.WHAT_SHOW_SOS_INFO_EVT;
                            messageObtainMessage.obj = bydata;
                            TDRichanCan.this.mHandler.sendMessage(messageObtainMessage);
                        }

                        public void OnHandleCarSetInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TDRichanCan.m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff = (bydata[3] & 16) > 0;
                            TDRichanCan.m_stBasicInfo.bSteeringWheelLiftWhenGettingOff = (bydata[3] & 8) > 0;
                            TDRichanCan.m_stBasicInfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked = (bydata[3] & 4) > 0;
                            TDRichanCan.m_stBasicInfo.bSelectiveUnlock = (bydata[3] & 2) > 0;
                            TDRichanCan.m_stBasicInfo.bSmartKeyUnlockFunction = (bydata[3] & 1) > 0;
                            TDRichanCan.m_stBasicInfo.bAutomaticLampSensitivityAdjustment = bydata[4] & 7;
                            TDRichanCan.m_stBasicInfo.bAutomaticLightingTimeSetting = (bydata[4] >> 3) & 7;
                            TDRichanCan.m_stBasicInfo.bCurrentDrivingMode = (bydata[4] >> 6) & 3;
                            if (bydata.length > 7) {
                                TDRichanCan.m_stBasicInfo.iKeylessRmoteRespone_Horn = bydata[5] & 3;
                                TDRichanCan.m_stBasicInfo.iKeylessRmoteRespone_Light = (bydata[5] >> 2) & 3;
                                TDRichanCan.m_stBasicInfo.iIntelligentKeyLockResponse_Sound = 3 & (bydata[5] >> 4);
                                TDRichanCan.m_stBasicInfo.bIntelligentKeyUnlockResponse_BeepSound = (bydata[5] & 64) > 0;
                                TDRichanCan.m_stBasicInfo.iAutoRelockTime = bydata[6] & 7;
                                if ((bydata[6] & 8) > 0) {
                                    TDRichanCan.m_stBasicInfo.bSpeedSensingWiperInterval = true;
                                } else {
                                    TDRichanCan.m_stBasicInfo.bSpeedSensingWiperInterval = false;
                                }
                            }
                            if (bydata.length > 8) {
                                if ((bydata[7] & 1) > 0) {
                                    TDRichanCan.m_stBasicInfo.bParkingSensorDisplay = true;
                                } else {
                                    TDRichanCan.m_stBasicInfo.bParkingSensorDisplay = false;
                                }
                                TDRichanCan.m_stBasicInfo.iCentreSensorSensitivity = (bydata[7] >> 1) & 7;
                                TDRichanCan.m_stBasicInfo.iCornerSensorSensitivity = (bydata[7] >> 4) & 7;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            TDRichanCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleMsgRearDisplayInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleMsgRearDisplayInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 4) {
                                return;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TDRichanCan.m_stBasicInfo.bLeftheadrestshow = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bLeftheadrestshow = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDRichanCan.m_stBasicInfo.bRightheadrestdisplay = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bRightheadrestdisplay = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            TDRichanCan.m_stBasicInfo.bVOLUME = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bBASS = (bydata[4] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                TDRichanCan.m_stBasicInfo.bBASS = bydata[4] & 255;
                            }
                            if ((bydata[5] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bTREBLE = (bydata[5] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                TDRichanCan.m_stBasicInfo.bTREBLE = bydata[5] & 255;
                            }
                            if ((bydata[6] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bBAL = (bydata[6] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                TDRichanCan.m_stBasicInfo.bBAL = bydata[6] & 255;
                            }
                            if ((bydata[7] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bFAD = (bydata[7] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                TDRichanCan.m_stBasicInfo.bFAD = bydata[7] & 255;
                            }
                            TDRichanCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[8] & 255;
                            TDRichanCan.m_stBasicInfo.bBOSECenterpoint = (bydata[9] & 1) > 0;
                            if ((bydata[10] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bSurroundVolume = (bydata[10] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                TDRichanCan.m_stBasicInfo.bSurroundVolume = bydata[10] & 255;
                            }
                            TDRichanCan.m_stBasicInfo.bDriverSeatSoundField = (bydata[11] & 1) > 0;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHand360LookAroundCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHand360LookAroundCmd: " + EventUtils.bytesToHexString(bydata));
                            TDRichanCan.m_stBasicInfo.bActivate360 = (bydata[3] & 128) > 0;
                            TDRichanCan.m_stBasicInfo.bForbid360 = (bydata[3] & 64) > 0;
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_TULE_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA, bydata);
                            TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            int i = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            if (i == 0 || i == 65535) {
                                TDRichanCan.m_stBasicInfo.sInstantaneousFuel = "----";
                            } else {
                                TDRichanCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
                            }
                            if ((bydata[5] & 1) > 0) {
                                StringBuilder sb = new StringBuilder();
                                stBasicInfo stbasicinfo = TDRichanCan.m_stBasicInfo;
                                stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" L/100km").toString();
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                stBasicInfo stbasicinfo2 = TDRichanCan.m_stBasicInfo;
                                stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" L/H").toString();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTPMSInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[0] = 3;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[0] = 1;
                            }
                            if ((bydata[3] & 128) == 0 && (bydata[3] & 8) == 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[0] = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[1] = 3;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[1] = 1;
                            }
                            if ((bydata[3] & 64) == 0 && (bydata[3] & 4) == 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[1] = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[2] = 3;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[2] = 1;
                            }
                            if ((bydata[3] & 32) == 0 && (bydata[3] & 2) == 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[2] = 0;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[3] = 3;
                            }
                            if ((bydata[3] & 1) > 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[3] = 1;
                            }
                            if ((bydata[3] & 16) == 0 && (bydata[3] & 1) == 0) {
                                TDRichanCan.m_stBasicInfo.byTireStatus[3] = 0;
                            }
                            TDRichanCan.m_stBasicInfo.iTirePressure[0] = (bydata[4] & 255) + ((bydata[5] & 255) * 256);
                            TDRichanCan.m_stBasicInfo.iTirePressure[1] = (bydata[6] & 255) + ((bydata[7] & 255) * 256);
                            TDRichanCan.m_stBasicInfo.iTirePressure[2] = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
                            TDRichanCan.m_stBasicInfo.iTirePressure[3] = (bydata[10] & 255) + ((bydata[11] & 255) * 256);
                            if ((bydata[12] & 128) == 0) {
                                TDRichanCan.m_stBasicInfo.iTirePressure[0] = 65535;
                            }
                            if ((bydata[12] & 64) == 0) {
                                TDRichanCan.m_stBasicInfo.iTirePressure[1] = 65535;
                            }
                            if ((bydata[12] & 32) == 0) {
                                TDRichanCan.m_stBasicInfo.iTirePressure[2] = 65535;
                            }
                            if ((bydata[12] & 16) == 0) {
                                TDRichanCan.m_stBasicInfo.iTirePressure[3] = 65535;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            TDRichanCan.m_stBasicInfo.iTotalDistance = (bydata[7] & 255) + ((bydata[8] & 255) * 256) + ((bydata[9] & 255) * 65536);
                            TDRichanCan.m_stBasicInfo.iMileagemay = (bydata[3] & 255) + ((bydata[4] & 255) * 256);
                            TDRichanCan.m_stBasicInfo.iAveragefuelconsumption = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPConsoleCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCanXPConsoleCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b != 1) {
                                if (b == 2) {
                                    if ((bydata[4] & 255) == 1) {
                                        TDRichanCan.m_stBasicInfo.bDISPState = true;
                                    } else {
                                        TDRichanCan.m_stBasicInfo.bDISPState = false;
                                    }
                                }
                            } else if ((bydata[4] & 255) == 1) {
                                TDRichanCan.m_stBasicInfo.bTimeSetOk = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bTimeSetOk = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                TDRichanCan.m_stHeadRadarInfo[0] = (byte) TDRichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                TDRichanCan.m_stHeadRadarInfo[1] = (byte) TDRichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                TDRichanCan.m_stHeadRadarInfo[2] = (byte) TDRichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                TDRichanCan.m_stHeadRadarInfo[3] = (byte) TDRichanCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, TDRichanCan.m_stHeadRadarInfo[0], TDRichanCan.m_stHeadRadarInfo[1], TDRichanCan.m_stHeadRadarInfo[2], TDRichanCan.m_stHeadRadarInfo[3], TDRichanCan.m_stBackRadarInfo[0], TDRichanCan.m_stBackRadarInfo[1], TDRichanCan.m_stBackRadarInfo[2], TDRichanCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDRichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanXPBackRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                TDRichanCan.m_stBackRadarInfo[0] = (byte) TDRichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                TDRichanCan.m_stBackRadarInfo[1] = (byte) TDRichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                TDRichanCan.m_stBackRadarInfo[2] = (byte) TDRichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                TDRichanCan.m_stBackRadarInfo[3] = (byte) TDRichanCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, TDRichanCan.m_stHeadRadarInfo[0], TDRichanCan.m_stHeadRadarInfo[1], TDRichanCan.m_stHeadRadarInfo[2], TDRichanCan.m_stHeadRadarInfo[3], TDRichanCan.m_stBackRadarInfo[0], TDRichanCan.m_stBackRadarInfo[1], TDRichanCan.m_stBackRadarInfo[2], TDRichanCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(TDRichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanXPWheelKeyCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCanXPWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 1:
                                    TDRichanCan.this.songTitle = "AM";
                                    if (TDRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCan.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCan.mApp != null) {
                                            TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                    TDRichanCan.this.songTitle = "FM";
                                    if (TDRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCan.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCan.mApp != null) {
                                            TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 4:
                                    TDRichanCan.this.songTitle = "CD";
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 5:
                                case 6:
                                case 10:
                                    TDRichanCan.this.songTitle = "USB";
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 7:
                                    TDRichanCan.this.songTitle = "A2DP";
                                    if (TDRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCan.mApp.getApplicationContext(), ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 8:
                                    TDRichanCan.this.songTitle = "AUX";
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 11:
                                case 12:
                                case 13:
                                case 15:
                                default:
                                    TDRichanCan.this.songTitle = "OFF";
                                    break;
                                case 14:
                                    TDRichanCan.this.songTitle = "TV";
                                    if (TDRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCan.mApp.getApplicationContext(), "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                case 16:
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_2016EXLORER_LO);
                                    }
                                    break;
                                case 17:
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                    }
                                    break;
                                case 18:
                                    if (TDRichanCan.this.m_iPlayOldMode != i && BaseCan.mApp != null) {
                                        TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                    }
                                    break;
                            }
                            TDRichanCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(TDRichanCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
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
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 135) {
                                            BaseCan.g_byKeyVal = 1;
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
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCan.mApp != null) {
                                TDRichanCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String strLoadTempText;
                            Log.i(TDRichanCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                TDRichanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDRichanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDRichanCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDRichanCan.this.mCarAirState.bRearOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDRichanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TDRichanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                TDRichanCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                TDRichanCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                TDRichanCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                TDRichanCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            TDRichanCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            int i = bydata[5] & 255;
                            int i2 = bydata[6] & 255;
                            if (TDRichanCan.this.bYouTai) {
                                i = bydata[6] & 255;
                                i2 = bydata[5] & 255;
                            }
                            switchAirTemp(i, i2, 0, 0);
                            if ((bydata[7] & 16) > 0) {
                                TDRichanCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                TDRichanCan.this.mCarAirState.bAcMax = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                TDRichanCan.this.mCarAirState.bRearLock = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                TDRichanCan.this.mCarAirState.bRUpWnd = true;
                            } else {
                                TDRichanCan.this.mCarAirState.bRUpWnd = false;
                            }
                            TDRichanCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            int i3 = bydata[8] & 255;
                            if ((bydata[8] & 128) > 0) {
                                str = (i3 + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i3 + "℃";
                            }
                            if (TDRichanCan.this.mCarAirState.m_byTempUnit == 1) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp, str, false);
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp, str, TDRichanCan.this.mbTmpUnitC);
                            }
                            Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                            TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            boolean z = false;
                            for (int i4 = 0; i4 < 8; i4++) {
                                if (bydata[i4] != TDRichanCan.mAirDataold[i4]) {
                                    z = true;
                                }
                                TDRichanCan.mAirDataold[i4] = bydata[i4];
                            }
                            if (z) {
                                TDRichanCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TDRichanCan.this.mCarAirState);
                                TDRichanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(TDRichanCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (leftTemp == 0) {
                                string = TDRichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 127) {
                                string = TDRichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string = (leftTemp < 31 || leftTemp > 64) ? "" : (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (!TDRichanCan.this.tempEndWithF(string)) {
                                string = EventUtils.LoadTempText(TDRichanCan.this.mContext, string, TDRichanCan.this.mbTmpUnitC);
                            }
                            if (!TDRichanCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TDRichanCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(TDRichanCan.TAG, "switchAirTemp: " + TDRichanCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + TDRichanCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = TDRichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 127) {
                                string2 = TDRichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else {
                                string2 = (rightTemp < 31 || rightTemp > 64) ? "" : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (!TDRichanCan.this.tempEndWithF(string2)) {
                                string2 = EventUtils.LoadTempText(TDRichanCan.this.mContext, string2, TDRichanCan.this.mbTmpUnitC);
                            }
                            TDRichanCan.this.mCarAirState.m_byRighTemp = TDRichanCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                TDRichanCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TDRichanCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TDRichanCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TDRichanCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TDRichanCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TDRichanCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (TDRichanCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (TDRichanCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (TDRichanCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (TDRichanCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (TDRichanCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCan.BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO, 7);
                            } else {
                                iBIT_ON = i / EventUtils.CARTYPE_MAITENG2017_MANUAL_LO;
                            }
                            BaseCan.sendBroadcastCanDataExtra(TDRichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            TDRichanCan.this.iCarSpeed = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            byte[] bArr = {(byte) TDRichanCan.this.iCarSpeed, TDRichanCan.this.byEngineSpeedH, TDRichanCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            byte b = bydata[4];
                            byte b2 = bydata[3];
                            TDRichanCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TDRichanCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TDRichanCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TDRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(TDRichanCan.TAG, "strCanVer: " + str);
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCan.mApp.getEvtService().SetCanVer(str);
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

    public void SendAvmMode(int iAvmMode) {
        byte[] bArr = {-58, 2, 2, 1};
        bArr[3] = (byte) iAvmMode;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-58, 4, 1, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[3] = (byte) calendar.get(11);
        bArr[4] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void initCarAirWnd() {
        if (this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41) {
            if (this.mLogoType == 179) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_tule_hi);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
            }
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.infinite_esq_activity_air_main);
        }
        initQijunView();
    }

    private void initQijunView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnECO, R.id.btnRearLock, R.id.btnRUpWnd};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 23; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mBnrRichanEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mBnrRichanEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class BnrRichanClickEvent implements View.OnClickListener, View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        BnrRichanClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TDRichanCan.this.sendBuickAirkey(23, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    TDRichanCan.this.sendBuickAirkey(25, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TDRichanCan.this.sendBuickAirkey(21, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TDRichanCan.this.sendBuickAirkey(25, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    TDRichanCan.this.sendBuickAirkey(33, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    TDRichanCan.this.sendBuickAirkey(32, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TDRichanCan.this.sendBuickAirkey(16, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-28, 2, 33, 0});
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    TDRichanCan.this.sendBuickAirkey(18, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TDRichanCan.this.sendBuickAirkey(18, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TDRichanCan.this.sendBuickAirkey(10, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(10, (byte) 0);
                    TDRichanCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    TDRichanCan.this.sendBuickAirkey(8, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    TDRichanCan.this.sendBuickAirkey(7, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TDRichanCan.this.sendBuickAirkey(9, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(9, (byte) 0);
                    TDRichanCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (TDRichanCan.this.bYouTai) {
                        TDRichanCan.this.sendBuickAirkey(5, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(5, (byte) 0);
                    } else {
                        TDRichanCan.this.sendBuickAirkey(3, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(3, (byte) 0);
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    if (TDRichanCan.this.bYouTai) {
                        TDRichanCan.this.sendBuickAirkey(4, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(4, (byte) 0);
                    } else {
                        TDRichanCan.this.sendBuickAirkey(2, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(2, (byte) 0);
                    }
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    TDRichanCan.this.sendBuickAirkey(11, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    TDRichanCan.this.sendBuickAirkey(36, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(36, (byte) 0);
                    break;
                case R.id.btnNormalMode /* -1609954645 */:
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-28, 2, 34, 0});
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TDRichanCan.this.sendBuickAirkey(1, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRUpWnd /* -1609954546 */:
                    TDRichanCan.this.sendBuickAirkey(41, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(41, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TDRichanCan.this.sendBuickAirkey(20, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    TDRichanCan.this.sendBuickAirkey(40, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(40, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (TDRichanCan.this.bYouTai) {
                        TDRichanCan.this.sendBuickAirkey(3, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(3, (byte) 0);
                    } else {
                        TDRichanCan.this.sendBuickAirkey(5, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(5, (byte) 0);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (TDRichanCan.this.bYouTai) {
                        TDRichanCan.this.sendBuickAirkey(2, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(2, (byte) 0);
                    } else {
                        TDRichanCan.this.sendBuickAirkey(4, (byte) 1);
                        TDRichanCan.this.sendBuickAirkey(4, (byte) 0);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    TDRichanCan.this.sendBuickAirkey(13, (byte) 1);
                    TDRichanCan.this.sendBuickAirkey(13, (byte) 0);
                    break;
                case R.id.btnSportMode /* -1609954424 */:
                    TDRichanCan.this.SendCmdLstToCanbus(new byte[]{-28, 2, 35, 0});
                    break;
            }
        }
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
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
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
            byte[] bArr2 = new byte[8];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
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
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRUpWnd, this.mCarAirState.bRUpWnd);
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i = m_stBasicInfo.bCurrentDrivingMode;
        if (i == 1) {
            setAirBtnColor(R.id.btnECO, true);
            setAirBtnColor(R.id.btnSportMode, false);
            setAirBtnColor(R.id.btnNormalMode, false);
        } else if (i == 2) {
            setAirBtnColor(R.id.btnECO, false);
            setAirBtnColor(R.id.btnSportMode, false);
            setAirBtnColor(R.id.btnNormalMode, true);
        } else if (i == 3) {
            setAirBtnColor(R.id.btnECO, false);
            setAirBtnColor(R.id.btnSportMode, true);
            setAirBtnColor(R.id.btnNormalMode, false);
        } else {
            setAirBtnColor(R.id.btnECO, false);
            setAirBtnColor(R.id.btnSportMode, false);
            setAirBtnColor(R.id.btnNormalMode, false);
        }
    }

    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            if (level >= 9) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }
}
