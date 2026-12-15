package com.szchoiceway.canbus.RiChan;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import java.util.List;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class XCRichanCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AMPLFIER_INFO = 65;
    public static final byte CAN_BACKCAR_SET_CMD = 117;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AMP_INFO_CMD = -109;
    public static final byte CAN_CAR_AVM_INFO_CMD = 118;
    public static final byte CAN_CAR_DRIVE_MODE_SET_INFO_CMD = 122;
    public static final byte CAN_CAR_SET_CMD = 116;
    public static final byte CAN_CAR_SET_ONOFF_CMD = 115;
    public static final byte CAN_CAR_SOS_INFO_CMD = -111;
    public static final byte CAN_CAR_SOURCE_INFO_CMD = 64;
    public static final byte CAN_CAR_SPEED_INFO_CMD1 = 106;
    public static final byte CAN_CAR_TYPE_INFO_CMD = 96;
    public static final byte CAN_COMMAND_KEY_CMD = 49;
    public static final byte CAN_ENGINE_SPEED_CMD = 40;
    public static final byte CAN_FUEL_CONSUMPTION_CMD = 113;
    public static final byte CAN_INSTANT_FUEL_CONSUMPTION_CMD = 114;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_PANEL_KEY_CMD = 16;
    public static final byte CAN_TPMS_INFO_CMD = 112;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XP_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_XP_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_XP_WHEEL_KEY_CMD = 47;
    protected static final String TAG = "XCRichanCan";
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_HIDE_SRC_WND = 6546;
    private static final int WHAT_REQUEST_CYT_VERSION_EVT = 4150;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_SOS_INFO_EVT = 6281;
    private static final int WHAT_SHOW_SRC_WND = 6545;
    private static final int WHAT_WARNING_CHECK_ACTIVITY = 6544;
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean bRearShow;
    private boolean bRearShowOld;
    AlertDialog.Builder builder;
    private byte byMuteData;
    private int downUpState;
    private int iBeepOld;
    public int iHostBtnKey;
    public int[] iRadarArray2;
    public int iRightSignOld;
    private boolean mAutoStateChange;
    private int mBTStateOld;
    private View mCarSrcView;
    private boolean mChangeAirButtonOrder;
    AlertDialog mDialog;
    private Handler mHandler;
    private boolean mIsCarSrcShow;
    private ICallbackfn.Stub mModeCallback;
    protected SysInforModule mModelCan;
    private boolean mMuteState;
    private String mPhoneNum;
    private String mPhoneNumOld;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mTudaCarType;
    private int mX;
    private int mXpos;
    private int mY;
    private int mYpos;
    private int m_iPlayOldMode;
    private int miValidMode;
    private String songTitle;
    private String strOtherInfor;
    private String strOutsideTmpBK;
    private WindowManager.LayoutParams wmCarSrcParams;

    public XCRichanCan(Context context) {
        super(context);
        this.iRightSignOld = 0;
        this.strOutsideTmpBK = "";
        this.wmCarSrcParams = new WindowManager.LayoutParams();
        this.mCarSrcView = null;
        this.mIsCarSrcShow = false;
        this.mModelCan = new SysInforModule();
        this.byMuteData = (byte) 0;
        this.mMuteState = false;
        this.miValidMode = 0;
        this.iRadarArray2 = new int[]{EventUtils.CARTYPE_K5_HI, 110, 90, 60, 30};
        this.m_iPlayOldMode = -1;
        this.songTitle = "";
        this.strOtherInfor = "";
        this.mChangeAirButtonOrder = false;
        this.mAutoStateChange = false;
        this.mTudaCarType = 0;
        this.builder = null;
        this.mDialog = null;
        this.mPhoneNum = "";
        this.mPhoneNumOld = "";
        this.mBTStateOld = -1;
        this.bRearShow = false;
        this.bRearShowOld = false;
        this.iBeepOld = -1;
        this.iHostBtnKey = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mXpos = 0;
        this.mYpos = 0;
        this.downUpState = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCRichanCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    XCRichanCan.this.refreshAirUI();
                    return;
                }
                if (i == XCRichanCan.WHAT_REQUEST_CYT_VERSION_EVT) {
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                    XCRichanCan.this.mHandler.sendEmptyMessageDelayed(XCRichanCan.WHAT_REQUEST_CYT_VERSION_EVT, 10000L);
                    return;
                }
                if (i == XCRichanCan.WHAT_SHOW_SOS_INFO_EVT) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (XCRichanCan.this.mDialog != null) {
                        XCRichanCan.this.mDialog.getWindow().setType(2005);
                        XCRichanCan.this.mDialog.setCanceledOnTouchOutside(false);
                        XCRichanCan.this.mDialog.setTitle(XCRichanCan.this.mContext.getString(R.string.lbl_sos_call));
                        int i2 = bArr[3] & 255;
                        boolean z = i2 == 1;
                        try {
                            if (i2 != 1) {
                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                    BaseCanNew.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
                                }
                            } else if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                BaseCanNew.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), XCRichanCan.this.mModeCallback);
                                BaseCanNew.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                            }
                        } catch (Exception unused) {
                        }
                        if (z) {
                            XCRichanCan.this.mDialog.show();
                            return;
                        } else {
                            XCRichanCan.this.mDialog.hide();
                            return;
                        }
                    }
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i != XCRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    switch (i) {
                        case XCRichanCan.WHAT_WARNING_CHECK_ACTIVITY /* 6544 */:
                            XCRichanCan.this.checkTopActivtySrcChange();
                            break;
                        case XCRichanCan.WHAT_SHOW_SRC_WND /* 6545 */:
                            XCRichanCan.this.showCarSrcWnd();
                            break;
                        case XCRichanCan.WHAT_HIDE_SRC_WND /* 6546 */:
                            XCRichanCan.this.hideCarSrcWnd();
                            break;
                    }
                    return;
                }
                XCRichanCan.this.mHandler.removeMessages(XCRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                XCRichanCan.this.mHandler.sendEmptyMessageDelayed(XCRichanCan.WHAT_SEND_CAN_SYS_TIME_EVT, 5000L);
                if (XCRichanCan.this.bFirstPowerOn) {
                    XCRichanCan.this.bFirstPowerOn = false;
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 33});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 115});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 116});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 117});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 118});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 122});
                    XCRichanCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, -109});
                }
                byte[] bArr2 = {-30, 1, 0};
                if (XCRichanCan.this.mCarType == 271) {
                    if (XCRichanCan.this.mCarYear == 1) {
                        bArr2[2] = 2;
                    } else {
                        bArr2[2] = 3;
                    }
                } else if (XCRichanCan.this.mCarType == 39 || XCRichanCan.this.mCarType == 38) {
                    if (XCRichanCan.this.mCarYear == 1) {
                        bArr2[2] = 2;
                    } else {
                        bArr2[2] = 1;
                    }
                } else if (XCRichanCan.this.mLogoType == 30) {
                    bArr2[2] = 5;
                } else if (XCRichanCan.this.mLogoType == 31) {
                    bArr2[2] = 6;
                } else if (XCRichanCan.this.mLogoType == 265) {
                    bArr2[2] = 1;
                } else if (XCRichanCan.this.mLogoType == 41) {
                    bArr2[2] = 4;
                } else if (XCRichanCan.this.mLogoType == 35 || XCRichanCan.this.mLogoType == 34 || XCRichanCan.this.mLogoType == 33) {
                    bArr2[2] = 10;
                }
                XCRichanCan.this.SendCmdLstToCanbus(bArr2);
            }
        };
        this.mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.RiChan.XCRichanCan.3
            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public boolean checkIsActive() throws RemoteException {
                return false;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            }
        };
        startProcessCmdThread();
        initCarSrcWnd();
        registerReceiverCan();
        AlertDialog.Builder builder = new AlertDialog.Builder(mApp);
        this.builder = builder;
        if (builder != null) {
            this.mDialog = builder.create();
        }
        this.mHandler.sendEmptyMessageDelayed(4146, 3000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 3500L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_CYT_VERSION_EVT, 2000L);
        Log.i(TAG, "***XCRichanCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiverCan();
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
        if (this.mCarType == 271 || this.mCarType == 39) {
            return R.layout.activity_air_qx60_hi_xc;
        }
        int i = this.mCarType;
        return R.layout.activity_air_qx60_hi_xc;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
    }

    private void registerReceiverCan() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        if (getContext() != null) {
            getContext().registerReceiver(this.mModelCan, intentFilter);
        }
    }

    private void unregisterReceiverCan() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModelCan);
        }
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

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendVolInfoToCan() {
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

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(XCRichanCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                XCRichanCan.this.mHandler.removeMessages(XCRichanCan.WHAT_CAN_CAR_CONSOLE_EVT);
                XCRichanCan.this.mHandler.sendEmptyMessage(XCRichanCan.WHAT_CAN_CAR_CONSOLE_EVT);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                XCRichanCan.this.mX = intent.getIntExtra("xx", 0);
                XCRichanCan.this.mY = intent.getIntExtra("yy", 0);
                XCRichanCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                XCRichanCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                XCRichanCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(XCRichanCan.TAG, "mX = " + XCRichanCan.this.mX + ", mY = " + XCRichanCan.this.mY);
                XCRichanCan xCRichanCan = XCRichanCan.this;
                xCRichanCan.mXpos = (int) (((((double) xCRichanCan.mX) * 1.0d) / ((double) XCRichanCan.this.mScreenWidth)) * 800.0d);
                XCRichanCan xCRichanCan2 = XCRichanCan.this;
                xCRichanCan2.mYpos = (int) (((((double) xCRichanCan2.mY) * 1.0d) / ((double) XCRichanCan.this.mScreenHeight)) * 480.0d);
                XCRichanCan xCRichanCan3 = XCRichanCan.this;
                xCRichanCan3.sendTouchPos(xCRichanCan3.mXpos, XCRichanCan.this.mYpos, XCRichanCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(XCRichanCan.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if (byteExtra != 1 && byteExtra != 2) {
                    if (byteExtra == 0) {
                        XCRichanCan xCRichanCan4 = XCRichanCan.this;
                        xCRichanCan4.sendQX60Soucekey(xCRichanCan4.iHostBtnKey, (byte) 0);
                        XCRichanCan.this.iHostBtnKey = 0;
                        return;
                    }
                    return;
                }
                if (intExtra == 2) {
                    XCRichanCan.this.iHostBtnKey = 23;
                } else if (intExtra == 3) {
                    XCRichanCan.this.iHostBtnKey = 24;
                } else if (intExtra != 4 && intExtra == 1) {
                    XCRichanCan.this.iHostBtnKey = 25;
                }
                if (byteExtra == 1) {
                    XCRichanCan xCRichanCan5 = XCRichanCan.this;
                    xCRichanCan5.sendQX60Soucekey(xCRichanCan5.iHostBtnKey, (byte) 1);
                } else if (byteExtra == 2) {
                    XCRichanCan xCRichanCan6 = XCRichanCan.this;
                    xCRichanCan6.sendQX60Soucekey(xCRichanCan6.iHostBtnKey, (byte) 2);
                }
            }
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void sendModeInfoToCan() {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            this.miValidMode = mApp.getEvtService().getValidMode();
            Log.i(TAG, "****iValidMode**** == " + this.miValidMode);
            if ((this.mCarType == 38 || this.mCarType == 39) && this.miValidMode == EventUtils.eSrcMode.SRC_ATSL_AIRCONSOLE.getIntValue()) {
                bFirstRecAir = true;
                SendCmdLstToCanbus(new byte[]{-112, 1, 33});
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTStateEvent() {
        if (this.mBTConnectOldState != this.mBTConnectState) {
            this.mBTConnectOldState = this.mBTConnectState;
            SendPhoneInfo();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleBTPhoneNumEvent(String phoneNum) {
        Log.i(TAG, "handleBTPhoneNumEvent phoneNum = " + phoneNum);
        this.mPhoneNum = phoneNum;
        SendPhoneInfo();
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void handleMCUButtonKeyEvent(int iKey, int ikeyState) {
        Log.i(TAG, "iKey ikeyState = " + iKey + " | " + ikeyState);
        if (ikeyState != 1 && ikeyState != 2) {
            if (ikeyState == 0) {
                sendQX60Soucekey(this.iHostBtnKey, (byte) 0);
                this.iHostBtnKey = 0;
                return;
            }
            return;
        }
        if (iKey == 2) {
            this.iHostBtnKey = 23;
        } else if (iKey == 3) {
            this.iHostBtnKey = 24;
        } else if (iKey != 4 && iKey == 1) {
            this.iHostBtnKey = 25;
        }
        if (ikeyState == 1) {
            sendQX60Soucekey(this.iHostBtnKey, (byte) 1);
        } else if (ikeyState == 2) {
            sendQX60Soucekey(this.iHostBtnKey, (byte) 2);
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.XCRichanCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XCRichanCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.XCRichanCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XCRichanCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            XCRichanCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XCRichanCan.TAG, "processCmd error: " + e.toString());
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
                            if (b == 16) {
                                OnHandleCanPanelKeyCmd(bydata);
                                return;
                            }
                            if (b == 122) {
                                OnHandleCarModeSetInfoCmd(bydata);
                                return;
                            }
                            if (b == 40) {
                                OnHandleCanEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 49) {
                                OnHandleCanCommandKeyCmd(bydata);
                                return;
                            }
                            if (b == 64) {
                                OnHandleCanCarSourceInfoCmd(bydata);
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
                                                OnHandleCarSetOnOffCmd(bydata);
                                                break;
                                            case 116:
                                                OnHandleCarSetInfoCmd(bydata);
                                                break;
                                            case 117:
                                                OnHandleBackCarSetCmd(bydata);
                                                break;
                                            case 118:
                                                OnHandleCarAvmInfoCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleAmplifierCmd(bydata);
                        }

                        public void OnHandleCarModeSetInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCarModeSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCRichanCan.m_stBasicInfo.iDrivingModeStatus = (bydata[3] >> 5) & 7;
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.bActiveLaneControlSystemALC = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bActiveLaneControlSystemALC = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanCan.m_stBasicInfo.bSmartKeySystem = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bSmartKeySystem = false;
                            }
                            XCRichanCan.m_stBasicInfo.iEngineGearbox = bydata[3] & 7;
                            XCRichanCan.m_stBasicInfo.iSteeringForce = (bydata[4] >> 5) & 7;
                            XCRichanCan.m_stBasicInfo.iSteeringResponse = (bydata[4] >> 2) & 7;
                            if ((bydata[4] & 2) > 0) {
                                XCRichanCan.m_stBasicInfo.bActiveLaneControlSystem = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bActiveLaneControlSystem = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                XCRichanCan.m_stBasicInfo.bActiveTrackingSystem = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bActiveTrackingSystem = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleBackCarSetCmd(byte[] bydata) {
                            int i;
                            Log.i(XCRichanCan.TAG, "OnHandleBackCarSetCmd: " + EventUtils.bytesToHexString(bydata));
                            XCRichanCan.m_stBasicInfo.iCameraLens = (bydata[3] & 96) >> 5;
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.bBuzzer = true;
                                i = 1;
                            } else {
                                XCRichanCan.m_stBasicInfo.bBuzzer = false;
                                i = 0;
                            }
                            if (XCRichanCan.this.iBeepOld != i) {
                                XCRichanCan.this.iBeepOld = i;
                                Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                                intent.putExtra(EventUtils.CAR_RADAR_BEEP_EVT_TRA, i & 255);
                                XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanCan.m_stBasicInfo.bLateralAngleRadarSaid = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bLateralAngleRadarSaid = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCRichanCan.m_stBasicInfo.bCarMqtx = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bCarMqtx = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCRichanCan.m_stBasicInfo.bDefaultFrontCamera = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDefaultFrontCamera = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XCRichanCan.m_stBasicInfo.bDynamicCarLine = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDynamicCarLine = false;
                            }
                            XCRichanCan.m_stBasicInfo.iAngleRadarSensitivity = bydata[4] & 255;
                            XCRichanCan.m_stBasicInfo.iCentralRadarSensitivity = bydata[5] & 255;
                            XCRichanCan.m_stBasicInfo.iWarningSoundVolume = bydata[6] & 255;
                            if ((bydata[7] & 64) > 0) {
                                XCRichanCan.m_stBasicInfo.bAutomaticDisplayAuxiliaryParkingRadar = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bAutomaticDisplayAuxiliaryParkingRadar = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                XCRichanCan.m_stBasicInfo.bHighlightVerticalBoundary = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bHighlightVerticalBoundary = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.bVoiceGuidanceParkingGuide = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bVoiceGuidanceParkingGuide = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                XCRichanCan.m_stBasicInfo.bEstimatedDrivingRouteDisplay = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bEstimatedDrivingRouteDisplay = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                XCRichanCan.m_stBasicInfo.bMOD = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bMOD = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                XCRichanCan.m_stBasicInfo.bRadar = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bRadar = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                XCRichanCan.m_stBasicInfo.bFrontAuxiliaryParkingRadaOnly = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bFrontAuxiliaryParkingRadaOnly = false;
                            }
                            XCRichanCan.m_stBasicInfo.ifirstShow = bydata[8] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCarAvmInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCarAvmInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            EventUtils.sendBroadcast(XCRichanCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
                            int i = (bydata[4] & 32) > 0 ? 1 : 0;
                            Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                            intent.putExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, i & 255);
                            XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleSOSInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleSOSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Message messageObtainMessage = XCRichanCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = XCRichanCan.WHAT_SHOW_SOS_INFO_EVT;
                            messageObtainMessage.obj = bydata;
                            XCRichanCan.this.mHandler.sendMessage(messageObtainMessage);
                        }

                        public void OnHandleCarSetInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCRichanCan.m_stBasicInfo.bWiperSpeedSensing = (bydata[3] & 64) > 0;
                            XCRichanCan.m_stBasicInfo.bRearSeatScreenDisplay = (bydata[3] & 32) > 0;
                            XCRichanCan.m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff = (bydata[3] & 16) > 0;
                            XCRichanCan.m_stBasicInfo.bSteeringWheelLiftWhenGettingOff = (bydata[3] & 8) > 0;
                            XCRichanCan.m_stBasicInfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked = (bydata[3] & 4) > 0;
                            XCRichanCan.m_stBasicInfo.bSelectiveUnlock = (bydata[3] & 2) > 0;
                            XCRichanCan.m_stBasicInfo.bSmartKeyUnlockFunction = (bydata[3] & 1) > 0;
                            XCRichanCan.m_stBasicInfo.bAutomaticLampSensitivityAdjustment = bydata[4] & 7;
                            XCRichanCan.m_stBasicInfo.bAutomaticLightingTimeSetting = (bydata[4] >> 3) & 7;
                            XCRichanCan.m_stBasicInfo.bCurrentDrivingMode = (bydata[4] >> 6) & 3;
                            if (bydata.length > 6) {
                                XCRichanCan.m_stBasicInfo.iKeylessRmoteRespone_Horn = bydata[5] & 3;
                                XCRichanCan.m_stBasicInfo.iKeylessRmoteRespone_Light = (bydata[5] >> 2) & 3;
                                XCRichanCan.m_stBasicInfo.iIntelligentKeyLockResponse_Sound = 3 & (bydata[5] >> 4);
                                XCRichanCan.m_stBasicInfo.bIntelligentKeyUnlockResponse_BeepSound = (bydata[5] & 64) > 0;
                                XCRichanCan.m_stBasicInfo.iAutoRelockTime = bydata[6] & 7;
                                if ((bydata[6] & 8) > 0) {
                                    XCRichanCan.m_stBasicInfo.bRemoteDoorOpenCloseResponse = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bRemoteDoorOpenCloseResponse = false;
                                }
                                if ((bydata[6] & 16) > 0) {
                                    XCRichanCan.m_stBasicInfo.bPowerSavingMode = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bPowerSavingMode = false;
                                }
                                XCRichanCan.m_stBasicInfo.iAutomaticLock = (bydata[6] >> 5) & 7;
                            }
                            if (bydata.length > 7) {
                                XCRichanCan.m_stBasicInfo.iAutoUnlock = (bydata[7] >> 5) & 7;
                                if ((bydata[7] & 16) > 0) {
                                    XCRichanCan.m_stBasicInfo.bChangeLane = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bChangeLane = false;
                                }
                                if ((bydata[7] & 8) > 0) {
                                    XCRichanCan.m_stBasicInfo.bHeadlightFlashAnswer = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bHeadlightFlashAnswer = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    XCRichanCan.m_stBasicInfo.bWipeOffRaindrops = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bWipeOffRaindrops = false;
                                }
                                if ((bydata[7] & 2) > 0) {
                                    XCRichanCan.m_stBasicInfo.bInstrumentLanguage = true;
                                } else {
                                    XCRichanCan.m_stBasicInfo.bInstrumentLanguage = false;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            XCRichanCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            XCRichanCan.m_stBasicInfo.bVOLUME = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bBASS = (bydata[4] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanCan.m_stBasicInfo.bBASS = bydata[4] & 255;
                            }
                            if ((bydata[5] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bTREBLE = (bydata[5] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanCan.m_stBasicInfo.bTREBLE = bydata[5] & 255;
                            }
                            if ((bydata[6] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bBAL = (bydata[6] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanCan.m_stBasicInfo.bBAL = bydata[6] & 255;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bFAD = (bydata[7] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanCan.m_stBasicInfo.bFAD = bydata[7] & 255;
                            }
                            XCRichanCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[8] & 255;
                            XCRichanCan.m_stBasicInfo.bBOSECenterpoint = (bydata[9] & 1) > 0;
                            if ((bydata[10] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bSurroundVolume = (bydata[10] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCRichanCan.m_stBasicInfo.bSurroundVolume = bydata[10] & 255;
                            }
                            XCRichanCan.m_stBasicInfo.bDriverSeatSoundField = (bydata[11] & 1) > 0;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCarSetOnOffCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCarSetOnOffCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bGongfangHide = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bGongfangHide = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanCan.m_stBasicInfo.bCarSetHide = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bCarSetHide = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCRichanCan.m_stBasicInfo.bCameraSetHide = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bCameraSetHide = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.bRearSeatHide = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bRearSeatHide = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            int i = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            if (i == 0 || i == 65535) {
                                XCRichanCan.m_stBasicInfo.sInstantaneousFuel = "----";
                            } else {
                                XCRichanCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
                            }
                            if ((bydata[5] & 1) > 0) {
                                StringBuilder sb = new StringBuilder();
                                stBasicInfo stbasicinfo = XCRichanCan.m_stBasicInfo;
                                stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" L/100km").toString();
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                stBasicInfo stbasicinfo2 = XCRichanCan.m_stBasicInfo;
                                stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" L/H").toString();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTPMSInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[1] = 3;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[1] = 1;
                            }
                            if ((bydata[3] & 128) == 0 && (bydata[3] & 8) == 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[1] = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[0] = 3;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[0] = 1;
                            }
                            if ((bydata[3] & 64) == 0 && (bydata[3] & 4) == 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[0] = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[3] = 3;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[3] = 1;
                            }
                            if ((bydata[3] & 32) == 0 && (bydata[3] & 2) == 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[3] = 0;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[2] = 3;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[2] = 1;
                            }
                            if ((bydata[3] & 16) == 0 && (bydata[3] & 1) == 0) {
                                XCRichanCan.m_stBasicInfo.byTireStatus[2] = 0;
                            }
                            XCRichanCan.m_stBasicInfo.iTirePressure[1] = (bydata[4] & 255) + ((bydata[5] & 255) * 256);
                            XCRichanCan.m_stBasicInfo.iTirePressure[0] = (bydata[6] & 255) + ((bydata[7] & 255) * 256);
                            XCRichanCan.m_stBasicInfo.iTirePressure[3] = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
                            XCRichanCan.m_stBasicInfo.iTirePressure[2] = (bydata[10] & 255) + ((bydata[11] & 255) * 256);
                            if ((bydata[12] & 128) == 0) {
                                XCRichanCan.m_stBasicInfo.iTirePressure[1] = 65535;
                            }
                            if ((bydata[12] & 64) == 0) {
                                XCRichanCan.m_stBasicInfo.iTirePressure[0] = 65535;
                            }
                            if ((bydata[12] & 32) == 0) {
                                XCRichanCan.m_stBasicInfo.iTirePressure[3] = 65535;
                            }
                            if ((bydata[12] & 16) == 0) {
                                XCRichanCan.m_stBasicInfo.iTirePressure[2] = 65535;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            XCRichanCan.m_stBasicInfo.iTotalDistance = (bydata[7] & 255) + ((bydata[8] & 255) * 256) + ((bydata[9] & 255) * 65536);
                            XCRichanCan.m_stBasicInfo.iMileagemay = (bydata[3] & 255) + ((bydata[4] & 255) * 256);
                            XCRichanCan.m_stBasicInfo.iAveragefuelconsumption = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) XCRichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) XCRichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) XCRichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) XCRichanCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XCRichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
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
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) XCRichanCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) XCRichanCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) XCRichanCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) XCRichanCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XCRichanCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanXPWheelKeyCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanXPWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 1:
                                    XCRichanCan.this.songTitle = "AM";
                                    if (XCRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCanNew.mApp != null) {
                                            XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                    XCRichanCan.this.songTitle = "FM";
                                    if (XCRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCanNew.mApp != null) {
                                            XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 4:
                                    XCRichanCan.this.songTitle = "CD";
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 5:
                                case 6:
                                case 10:
                                    XCRichanCan.this.songTitle = "USB";
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 7:
                                    XCRichanCan.this.songTitle = "A2DP";
                                    if (XCRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 8:
                                    XCRichanCan.this.songTitle = "AUX";
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 11:
                                case 12:
                                case 13:
                                case 15:
                                default:
                                    XCRichanCan.this.songTitle = "OFF";
                                    break;
                                case 14:
                                    XCRichanCan.this.songTitle = "TV";
                                    if (XCRichanCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                case 16:
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_2016EXLORER_LO);
                                    }
                                    break;
                                case 17:
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                    }
                                    break;
                                case 18:
                                    if (XCRichanCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                    }
                                    break;
                            }
                            XCRichanCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanPanelKeyCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanPanelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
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
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 6) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 7) {
                                            BaseCanNew.g_byKeyVal = 6;
                                        } else if (BaseCanNew.iCanCar_button == 8) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 9) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 10) {
                                            BaseCanNew.g_byKeyVal = 242;
                                        } else if (BaseCanNew.iCanCar_button == 11) {
                                            BaseCanNew.g_byKeyVal = 105;
                                        } else if (BaseCanNew.iCanCar_button == 12) {
                                            BaseCanNew.g_byKeyVal = 14;
                                        } else if (BaseCanNew.iCanCar_button == 13 || BaseCanNew.iCanCar_button == 14) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 15) {
                                            BaseCanNew.g_byKeyVal = 85;
                                        } else if (BaseCanNew.iCanCar_button == 16) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_LEXUS_GX_14;
                                        } else if (BaseCanNew.iCanCar_button == 17 || BaseCanNew.iCanCar_button == 75) {
                                            BaseCanNew.g_byKeyVal = 55;
                                        } else if (BaseCanNew.iCanCar_button == 18 || BaseCanNew.iCanCar_button == 20) {
                                            BaseCanNew.g_byKeyVal = 3;
                                        } else if (BaseCanNew.iCanCar_button == 19 || BaseCanNew.iCanCar_button == 21) {
                                            BaseCanNew.g_byKeyVal = 2;
                                        } else if (BaseCanNew.iCanCar_button == 26) {
                                            BaseCanNew.g_byKeyVal = 23;
                                        } else if (BaseCanNew.iCanCar_button == 27) {
                                            BaseCanNew.g_byKeyVal = 16;
                                        } else if (BaseCanNew.iCanCar_button == 28) {
                                            BaseCanNew.g_byKeyVal = 102;
                                        } else if (BaseCanNew.iCanCar_button == 29) {
                                            BaseCanNew.g_byKeyVal = 51;
                                        } else if (BaseCanNew.iCanCar_button == 49) {
                                            BaseCanNew.g_byKeyVal = 37;
                                        } else if (BaseCanNew.iCanCar_button == 50) {
                                            BaseCanNew.g_byKeyVal = 38;
                                        } else if (BaseCanNew.iCanCar_button == 51) {
                                            BaseCanNew.g_byKeyVal = 39;
                                        } else if (BaseCanNew.iCanCar_button == 52) {
                                            BaseCanNew.g_byKeyVal = 40;
                                        } else if (BaseCanNew.iCanCar_button == 53) {
                                            BaseCanNew.g_byKeyVal = 41;
                                        } else if (BaseCanNew.iCanCar_button == 54) {
                                            BaseCanNew.g_byKeyVal = 42;
                                        } else if (BaseCanNew.iCanCar_button == 63) {
                                            BaseCanNew.g_byKeyVal = 116;
                                        } else if (BaseCanNew.iCanCar_button == 66 || BaseCanNew.iCanCar_button == 67) {
                                            BaseCanNew.g_byKeyVal = EventUtils.CARTYPE_LEXUS_GX_14;
                                        } else if (BaseCanNew.iCanCar_button == 68 || BaseCanNew.iCanCar_button == 69 || BaseCanNew.iCanCar_button == 73 || BaseCanNew.iCanCar_button == 74 || BaseCanNew.iCanCar_button == 76 || BaseCanNew.iCanCar_button == 77 || BaseCanNew.iCanCar_button == 78 || BaseCanNew.iCanCar_button == 79) {
                                            BaseCanNew.g_byKeyVal = 9;
                                        } else if (BaseCanNew.iCanCar_button == 70) {
                                            XCRichanCan.this.mHandler.sendEmptyMessage(4099);
                                            BaseCanNew.g_byKeyVal = 0;
                                        } else if (BaseCanNew.iCanCar_button == 72) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 80) {
                                            BaseCanNew.g_byKeyVal = 12;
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
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (bydata[3] == 5 || bydata[3] == 6) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                if (bydata[3] == 6) {
                                    try {
                                        if (BaseCanNew.mApp.getEvtService().getValidMode() == 1) {
                                            BaseCanNew.g_byKeyVal = 7;
                                        } else {
                                            BaseCanNew.g_byKeyVal = 2;
                                        }
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                } else if (bydata[3] == 5) {
                                    try {
                                        if (BaseCanNew.mApp.getEvtService().getValidMode() == 1) {
                                            BaseCanNew.g_byKeyVal = 8;
                                        } else {
                                            BaseCanNew.g_byKeyVal = 3;
                                        }
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                BaseCanNew.iCanCar_button = 0;
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCanNew.mApp != null) {
                                XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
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
                                        } else if (BaseCanNew.iCanCar_button == 23) {
                                            BaseCanNew.g_byKeyVal = 17;
                                        } else if (BaseCanNew.iCanCar_button == 24) {
                                            BaseCanNew.g_byKeyVal = 116;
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
                                } else if (BaseCanNew.iCanCar_button == 7 || BaseCanNew.iCanCar_button == 9 || BaseCanNew.iCanCar_button == 10 || BaseCanNew.iCanCar_button == 21 || BaseCanNew.iCanCar_button == 22) {
                                    if (BaseCanNew.receive_can_key_time == 5) {
                                        BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                        XCRichanCan.this.SendAvmMode(1);
                                        BaseCanNew.g_byKeyVal = 0;
                                    }
                                } else {
                                    BaseCanNew.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCanNew.iCAN_RECE_BUTTON_FLAG != 0 || BaseCanNew.g_byKeyVal == 0) {
                                return;
                            }
                            if (BaseCanNew.mApp != null) {
                                XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XCRichanCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                            Log.i(XCRichanCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XCRichanCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String strLoadTempText;
                            boolean z;
                            Log.i(XCRichanCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XCRichanCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCRichanCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCRichanCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCRichanCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XCRichanCan.this.mCarAirState.bAQSInCircle = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bAQSInCircle = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XCRichanCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XCRichanCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XCRichanCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XCRichanCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            XCRichanCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, bydata[9] & 31, 0);
                            if ((bydata[7] & 16) > 0) {
                                XCRichanCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                XCRichanCan.this.mCarAirState.bAcMax = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XCRichanCan.this.mCarAirState.bRearAirOn = true;
                                XCRichanCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bRearAirOn = false;
                                XCRichanCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                XCRichanCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                XCRichanCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                XCRichanCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                XCRichanCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            int i = bydata[8] & 255;
                            if ((bydata[8] & 128) > 0) {
                                str = (i + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i + "℃";
                            }
                            if (XCRichanCan.this.mCarAirState.m_byTempUnit == 1) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, false);
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, XCRichanCan.this.mbTmpUnitC);
                            }
                            if (i == 255) {
                                strLoadTempText = "";
                            }
                            if (!XCRichanCan.this.strOutsideTmpBK.equals(strLoadTempText)) {
                                XCRichanCan.this.strOutsideTmpBK = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            XCRichanCan.this.mCarAirState.byRearFunStrength = (bydata[9] & 224) >> 5;
                            XCRichanCan.this.mCarAirState.bRearMaxFanLevel = 5;
                            if ((bydata[9] & 255) == 255) {
                                XCRichanCan.this.bRearShow = false;
                            } else {
                                XCRichanCan.this.bRearShow = true;
                            }
                            XCRichanCan.this.showRearAir();
                            if (bydata.length > 11) {
                                XCRichanCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[10] >> 4) & 15;
                                XCRichanCan.this.mCarAirState.bRightSeatHotLevel = bydata[10] & 15;
                                XCRichanCan.this.mCarAirState.byLeftColdLevel = (bydata[11] >> 2) & 3;
                                XCRichanCan.this.mCarAirState.byRightColdLevel = 3 & bydata[11];
                            }
                            if (bydata.length > 11) {
                                z = false;
                                for (int i2 = 0; i2 < 12; i2++) {
                                    if (bydata[i2] != XCRichanCan.mAirDataold[i2]) {
                                        z = true;
                                    }
                                    XCRichanCan.mAirDataold[i2] = bydata[i2];
                                }
                            } else {
                                z = false;
                                for (int i3 = 0; i3 < 10; i3++) {
                                    if (bydata[i3] != XCRichanCan.mAirDataold[i3]) {
                                        z = true;
                                    }
                                    XCRichanCan.mAirDataold[i3] = bydata[i3];
                                }
                            }
                            if (z || BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                XCRichanCan.this.mHandler.sendEmptyMessage(4096);
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String str;
                            String string;
                            String string2;
                            String string3;
                            Log.i(XCRichanCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (leftTemp == 0) {
                                str = "";
                                string = XCRichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 127) {
                                str = "";
                                string = XCRichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCRichanCan.this.mCarAirState.m_byTempUnit == 1) {
                                string = leftTemp + "°F";
                                str = "";
                            } else if (leftTemp < 31 || leftTemp > 64) {
                                str = "";
                                string = str;
                            } else {
                                str = "";
                                string = (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (!XCRichanCan.this.mCarAirState.bAirOn) {
                                string = str;
                            }
                            XCRichanCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(XCRichanCan.TAG, "switchAirTemp: " + XCRichanCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + XCRichanCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = XCRichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 127) {
                                string2 = XCRichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCRichanCan.this.mCarAirState.m_byTempUnit == 1) {
                                string2 = rightTemp + "°F";
                            } else {
                                string2 = (rightTemp < 31 || rightTemp > 64) ? str : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (!XCRichanCan.this.mCarAirState.bAirOn) {
                                string2 = str;
                            }
                            XCRichanCan.this.mCarAirState.m_byRighTemp = string2;
                            if (rearLeftTemp == 0) {
                                string3 = XCRichanCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rearLeftTemp == 31) {
                                string3 = XCRichanCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCRichanCan.this.mCarAirState.m_byTempUnit == 1) {
                                string3 = rearLeftTemp + "°F";
                            } else {
                                string3 = (rearLeftTemp < 1 || rearLeftTemp > 29) ? str : ((((double) (rearLeftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                            }
                            XCRichanCan.this.mCarAirState.m_byRearLeftTemp = !XCRichanCan.this.mCarAirState.bRearAirOn ? str : string3;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            int i = 128;
                            if ((bydata[3] & 128) > 0) {
                                XCRichanCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCRichanCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCRichanCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCRichanCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCRichanCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XCRichanCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if (XCRichanCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XCRichanCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XCRichanCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XCRichanCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XCRichanCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[4] & 1) > 0 || (bydata[4] & 2) > 0) {
                                Log.i(XCRichanCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(XCRichanCan.TAG, "TurnLight Right Off: ");
                                i = 0;
                            }
                            if (XCRichanCan.this.iRightSignOld != i) {
                                XCRichanCan.this.iRightSignOld = i;
                                Intent intent2 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                intent2.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, i);
                                XCRichanCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCanNew.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCanNew.m_iWheelTrackData & 32767;
                            if ((BaseCanNew.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BaseCanNew.BIT_ON(i / 14, 7);
                            } else {
                                iBIT_ON = i / 14;
                            }
                            BaseCanNew.sendBroadcastCanDataExtra(XCRichanCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            XCRichanCan.this.iCarSpeed = bydata[3] & 255;
                            XCRichanCan.this.byEngineSpeedH = (byte) (bydata[5] & 255);
                            XCRichanCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) XCRichanCan.this.iCarSpeed, bydata[5], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCRichanCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanCarSourceInfoCmd(byte[] bydata) {
                            Log.i(XCRichanCan.TAG, "OnHandleCanCarSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1 || (bydata[3] & 255) == 2 || (bydata[3] & 255) == 3) {
                                EventUtils.startActivityIfNotRuning(XCRichanCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            } else if ((bydata[3] & 255) != 4 && (bydata[3] & 255) != 5) {
                                byte b = bydata[3];
                            }
                            XCRichanCan.this.mHandler.removeMessages(XCRichanCan.WHAT_SHOW_SRC_WND);
                            XCRichanCan.this.mHandler.removeMessages(XCRichanCan.WHAT_HIDE_SRC_WND);
                            if ((bydata[3] & 255) == 0) {
                                XCRichanCan.this.mHandler.sendEmptyMessageDelayed(XCRichanCan.WHAT_SHOW_SRC_WND, 0L);
                            } else {
                                XCRichanCan.this.mHandler.sendEmptyMessageDelayed(XCRichanCan.WHAT_HIDE_SRC_WND, 0L);
                            }
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, bydata[3] & 255);
                            XCRichanCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAvmMode(int iAvmMode) {
        byte[] bArr = {-58, 2, 2, 1};
        bArr[3] = (byte) iAvmMode;
        SendCmdLstToCanbus(bArr);
        Log.i(TAG, "SendAvmMode == " + iAvmMode);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void initCarSrcWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) getContext().getSystemService("window");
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
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) getContext().getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        this.mHandler.sendEmptyMessageDelayed(WHAT_WARNING_CHECK_ACTIVITY, 600L);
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
        this.mHandler.sendEmptyMessageAtTime(WHAT_WARNING_CHECK_ACTIVITY, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCarSrcWnd() {
        if (this.mIsCarSrcShow) {
            this.mHandler.removeMessages(WHAT_WARNING_CHECK_ACTIVITY);
            if (this.wm != null && this.mCarSrcView != null) {
                this.wm.removeView(this.mCarSrcView);
            }
            this.mIsCarSrcShow = false;
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void btnClickEvent(int key) {
        if (key == 10) {
            sendBuickAirkey(16, (byte) 1);
            sendBuickAirkey(16, (byte) 0);
            return;
        }
        if (key == 12) {
            sendBuickAirkey(25, (byte) 1);
            sendBuickAirkey(25, (byte) 0);
            return;
        }
        if (key != 49) {
            switch (key) {
                case 0:
                    sendBuickAirkey(1, (byte) 1);
                    sendBuickAirkey(1, (byte) 0);
                    break;
                case 1:
                    sendBuickAirkey(10, (byte) 1);
                    sendBuickAirkey(10, (byte) 0);
                    break;
                case 2:
                    sendBuickAirkey(9, (byte) 1);
                    sendBuickAirkey(9, (byte) 0);
                    break;
                case 3:
                    sendBuickAirkey(3, (byte) 1);
                    sendBuickAirkey(3, (byte) 0);
                    break;
                case 4:
                    sendBuickAirkey(2, (byte) 1);
                    sendBuickAirkey(2, (byte) 0);
                    break;
                case 5:
                    sendBuickAirkey(5, (byte) 1);
                    sendBuickAirkey(5, (byte) 0);
                    break;
                case 6:
                    sendBuickAirkey(4, (byte) 1);
                    sendBuickAirkey(4, (byte) 0);
                    break;
                case 7:
                    sendBuickAirkey(21, (byte) 1);
                    sendBuickAirkey(21, (byte) 0);
                    break;
                case 8:
                    sendBuickAirkey(23, (byte) 1);
                    sendBuickAirkey(23, (byte) 0);
                    break;
                default:
                    switch (key) {
                        case 15:
                            sendBuickAirkey(18, (byte) 1);
                            sendBuickAirkey(18, (byte) 0);
                            break;
                        case 16:
                            sendBuickAirkey(20, (byte) 1);
                            sendBuickAirkey(20, (byte) 0);
                            break;
                        case 17:
                            sendBuickAirkey(64, (byte) 1);
                            sendBuickAirkey(64, (byte) 0);
                            break;
                        case 18:
                            sendBuickAirkey(11, (byte) 1);
                            sendBuickAirkey(11, (byte) 0);
                            break;
                        case 19:
                            sendBuickAirkey(65, (byte) 1);
                            sendBuickAirkey(65, (byte) 0);
                            break;
                        case 20:
                            sendBuickAirkey(13, (byte) 1);
                            sendBuickAirkey(13, (byte) 0);
                            break;
                        case 21:
                            sendBuickAirkey(36, (byte) 1);
                            sendBuickAirkey(36, (byte) 0);
                            break;
                        case 22:
                            sendBuickAirkey(18, (byte) 1);
                            sendBuickAirkey(18, (byte) 0);
                            break;
                        case 23:
                            sendBuickAirkey(7, (byte) 1);
                            sendBuickAirkey(7, (byte) 0);
                            break;
                        case 24:
                            sendBuickAirkey(8, (byte) 1);
                            sendBuickAirkey(8, (byte) 0);
                            break;
                        default:
                            switch (key) {
                                case 28:
                                    sendBuickAirkey(49, (byte) 1);
                                    sendBuickAirkey(49, (byte) 0);
                                    break;
                                case 29:
                                    sendBuickAirkey(48, (byte) 1);
                                    sendBuickAirkey(48, (byte) 0);
                                    break;
                                case 30:
                                    sendBuickAirkey(51, (byte) 1);
                                    sendBuickAirkey(51, (byte) 0);
                                    break;
                                case 31:
                                    sendBuickAirkey(50, (byte) 1);
                                    sendBuickAirkey(50, (byte) 0);
                                    break;
                                default:
                                    switch (key) {
                                        case 100:
                                            sendBuickAirkey(56, (byte) 1);
                                            sendBuickAirkey(56, (byte) 0);
                                            break;
                                        case 101:
                                            sendBuickAirkey(52, (byte) 1);
                                            sendBuickAirkey(52, (byte) 0);
                                            break;
                                        case 102:
                                            sendBuickAirkey(53, (byte) 1);
                                            sendBuickAirkey(53, (byte) 0);
                                            break;
                                        case 103:
                                            sendBuickAirkey(55, (byte) 1);
                                            sendBuickAirkey(55, (byte) 0);
                                            break;
                                        case 104:
                                            sendBuickAirkey(57, (byte) 1);
                                            sendBuickAirkey(57, (byte) 0);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        sendBuickAirkey(56, (byte) 1);
        sendBuickAirkey(56, (byte) 0);
    }

    void sendBuickAirkey(int key, byte keyState) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -24;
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
            mApp.setOutputData(bArr2);
            Log.i(TAG, "sendBuickAirkey: " + EventUtils.bytesToHexString(bArr2));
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
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉") || strTemp.endsWith("°F"));
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    public void sendTouchPos(int x, int y, int downUpState) {
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD;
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
        bArr[1] = -95;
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

    public void OnStartActivity() {
        if (this.mCarType == 39 || this.mCarType == 38) {
            EventUtils.startActivityIfNotRuning(getContext(), "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
        } else {
            SendCmdLstToCanbus(new byte[]{-112, 1, 115});
            EventUtils.startActivityIfNotRuning(getContext(), "com.szchoiceway.canbus", EventUtils.TULE_FULE_INFO_CLASS_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRearAir() {
        boolean z = this.bRearShowOld;
        boolean z2 = this.bRearShow;
        if (z != z2) {
            this.bRearShowOld = z2;
            if (z2) {
                WgtSetShowHide(R.id.btnRearAir, true);
                WgtSetShowHide(R.id.layFrontFanShow, true);
                WgtSetShowHide(R.id.tvFrontSeatControl, true);
                WgtSetShowHide(R.id.lytHighLanderRearAir, false);
                return;
            }
            WgtSetShowHide(R.id.btnRearAir, false);
            WgtSetShowHide(R.id.layFrontFanShow, false);
            WgtSetShowHide(R.id.tvFrontSeatControl, false);
            WgtSetShowHide(R.id.lytHighLanderRearAir, true);
        }
    }
}
