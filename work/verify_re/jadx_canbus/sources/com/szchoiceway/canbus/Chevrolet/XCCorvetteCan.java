package com.szchoiceway.canbus.Chevrolet;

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
import android.widget.ImageButton;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCanNew;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ChUIUtil;
import java.util.List;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class XCCorvetteCan extends BaseCanNew {
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_AMPLFIER_INFO = 65;
    public static final byte CAN_BACKCAR_SET_CMD = 117;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AMP_INFO_CMD = -109;
    public static final byte CAN_CAR_ATMOSPHERE_SET_INFO_CMD = 124;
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
    public static final byte CAN_SEAT_WINDOW_INFO_CMD = 37;
    public static final byte CAN_SET_INFO_KEY_CMD = 50;
    public static final byte CAN_TPMS_INFO_CMD = 112;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    public static final byte CAN_XP_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_XP_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_XP_WHEEL_KEY_CMD = 47;
    protected static final String TAG = "XCCorvetteCan";
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_HIDE_SRC_WND = 6546;
    private static final int WHAT_REQUEST_CYT_VERSION_EVT = 4150;
    private static final int WHAT_RZC_ATMOSPHERE_EVT = 4152;
    private static final int WHAT_SEND_CAN_BT_STATUS_EVT = 4148;
    private static final int WHAT_SEND_CAN_MAIL_VOL_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_SOS_INFO_EVT = 6281;
    private static final int WHAT_SHOW_SRC_WND = 6545;
    private static final int WHAT_WARNING_CHECK_ACTIVITY = 6544;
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
    private ImageButton mbtnFWndDefrost;
    private ImageButton mbtnFanDown;
    private ImageButton mbtnFanMid;
    private int miValidMode;
    private String songTitle;
    private String strOtherInfor;
    private String strOutsideTmpBK;
    private WindowManager.LayoutParams wmCarSrcParams;
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold = new byte[12];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static com.szchoiceway.canbus.Maserati.stBasicInfo m1_stBasicInfo = new com.szchoiceway.canbus.Maserati.stBasicInfo();

    public XCCorvetteCan(Context context) {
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
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.XCCorvetteCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    XCCorvetteCan.this.refreshAirUI();
                    return;
                }
                if (i == XCCorvetteCan.WHAT_REQUEST_CYT_VERSION_EVT) {
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                    XCCorvetteCan.this.mHandler.sendEmptyMessageDelayed(XCCorvetteCan.WHAT_REQUEST_CYT_VERSION_EVT, 10000L);
                    return;
                }
                if (i == 4152) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        return;
                    }
                    XCCorvetteCan.this.OnHandleCanAtmosphereInfoCmd(bArr);
                    return;
                }
                if (i == XCCorvetteCan.WHAT_SHOW_SOS_INFO_EVT) {
                    byte[] bArr2 = (byte[]) msg.obj;
                    if (XCCorvetteCan.this.mDialog != null) {
                        XCCorvetteCan.this.mDialog.getWindow().setType(2005);
                        XCCorvetteCan.this.mDialog.setCanceledOnTouchOutside(false);
                        XCCorvetteCan.this.mDialog.setTitle(XCCorvetteCan.this.mContext.getString(R.string.lbl_sos_call));
                        int i2 = bArr2[3] & 255;
                        boolean z = i2 == 1;
                        try {
                            if (i2 != 1) {
                                if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                    BaseCanNew.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
                                }
                            } else if (BaseCanNew.mApp != null && BaseCanNew.mApp.getEvtService() != null && BaseCanNew.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                                BaseCanNew.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), XCCorvetteCan.this.mModeCallback);
                                BaseCanNew.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                            }
                        } catch (Exception unused) {
                        }
                        if (z) {
                            XCCorvetteCan.this.mDialog.show();
                            return;
                        } else {
                            XCCorvetteCan.this.mDialog.hide();
                            return;
                        }
                    }
                    return;
                }
                if (i == 4146) {
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                    XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i != XCCorvetteCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    switch (i) {
                        case XCCorvetteCan.WHAT_WARNING_CHECK_ACTIVITY /* 6544 */:
                            XCCorvetteCan.this.checkTopActivtySrcChange();
                            break;
                        case XCCorvetteCan.WHAT_SHOW_SRC_WND /* 6545 */:
                            XCCorvetteCan.this.showCarSrcWnd();
                            break;
                        case XCCorvetteCan.WHAT_HIDE_SRC_WND /* 6546 */:
                            XCCorvetteCan.this.hideCarSrcWnd();
                            break;
                    }
                    return;
                }
                XCCorvetteCan.this.mHandler.removeMessages(XCCorvetteCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                XCCorvetteCan.this.mHandler.sendEmptyMessageDelayed(XCCorvetteCan.WHAT_SEND_CAN_SYS_TIME_EVT, 5000L);
                if (XCCorvetteCan.this.bFirstPowerOn) {
                    XCCorvetteCan.this.bFirstPowerOn = false;
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 33});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 115});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 116});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 117});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 118});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, 122});
                    XCCorvetteCan.this.SendCmdLstToCanbus(new byte[]{-112, 1, -109});
                }
                byte[] bArr3 = {-30, 1, 0};
                if (XCCorvetteCan.this.mCarType == 341) {
                    if (XCCorvetteCan.this.mCarYear == 1) {
                        bArr3[2] = 33;
                    } else if (XCCorvetteCan.this.mCarYear == 0) {
                        bArr3[2] = 32;
                    }
                } else if (XCCorvetteCan.this.mCarType == 340 && XCCorvetteCan.this.mCarYear == 1) {
                    bArr3[2] = 34;
                }
                Log.i(XCCorvetteCan.TAG, "handleMessage: ==" + ((int) bArr3[2]));
                XCCorvetteCan.this.SendCmdLstToCanbus(bArr3);
            }
        };
        this.mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Chevrolet.XCCorvetteCan.3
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
        return this.mCarType == 340 ? R.layout.activity_air_corvette_xc : R.layout.activity_air_mclaren_xc;
    }

    @Override // com.szchoiceway.canbus.Base.BaseCanNew
    public void initView() {
        super.initView();
        this.mbtnFWndDefrost = (ImageButton) findViewById(R.id.btnFWndDefrost);
        this.mbtnFanMid = (ImageButton) findViewById(R.id.btnFanMid);
        this.mbtnFanDown = (ImageButton) findViewById(R.id.btnFanDown);
        if (this.mCarType == 341) {
            ImageButton imageButton = this.mbtnFWndDefrost;
            if (imageButton != null) {
                imageButton.setEnabled(false);
            }
            ImageButton imageButton2 = this.mbtnFanMid;
            if (imageButton2 != null) {
                imageButton2.setEnabled(false);
            }
            ImageButton imageButton3 = this.mbtnFanDown;
            if (imageButton3 != null) {
                imageButton3.setEnabled(false);
            }
        }
    }

    private void registerReceiverCan() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_START);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_END);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RZC_ATMOSPHERE_INFO");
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
            byte[] byteArrayExtra;
            String action = intent.getAction();
            if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(XCCorvetteCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                XCCorvetteCan.this.mHandler.removeMessages(XCCorvetteCan.WHAT_CAN_CAR_CONSOLE_EVT);
                XCCorvetteCan.this.mHandler.sendEmptyMessage(XCCorvetteCan.WHAT_CAN_CAR_CONSOLE_EVT);
                return;
            }
            if (action.equals(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT)) {
                XCCorvetteCan.this.mX = intent.getIntExtra("xx", 0);
                XCCorvetteCan.this.mY = intent.getIntExtra("yy", 0);
                XCCorvetteCan.this.mScreenWidth = intent.getIntExtra("Width", 0);
                XCCorvetteCan.this.mScreenHeight = intent.getIntExtra("Height", 0);
                XCCorvetteCan.this.downUpState = intent.getIntExtra("State", 0);
                Log.i(XCCorvetteCan.TAG, "mX = " + XCCorvetteCan.this.mX + ", mY = " + XCCorvetteCan.this.mY);
                if (XCCorvetteCan.this.mCarType == 340) {
                    XCCorvetteCan xCCorvetteCan = XCCorvetteCan.this;
                    xCCorvetteCan.mXpos = (int) (((((double) xCCorvetteCan.mX) * 1.0d) / ((double) XCCorvetteCan.this.mScreenWidth)) * 800.0d);
                    XCCorvetteCan xCCorvetteCan2 = XCCorvetteCan.this;
                    xCCorvetteCan2.mYpos = (int) (((((double) xCCorvetteCan2.mY) * 1.0d) / ((double) XCCorvetteCan.this.mScreenHeight)) * 480.0d);
                } else if (XCCorvetteCan.this.mCarType == 341) {
                    XCCorvetteCan xCCorvetteCan3 = XCCorvetteCan.this;
                    xCCorvetteCan3.mXpos = (int) (((((double) xCCorvetteCan3.mX) * 1.0d) / ((double) XCCorvetteCan.this.mScreenWidth)) * 400.0d);
                    XCCorvetteCan xCCorvetteCan4 = XCCorvetteCan.this;
                    xCCorvetteCan4.mYpos = (int) (((((double) xCCorvetteCan4.mY) * 1.0d) / ((double) XCCorvetteCan.this.mScreenHeight)) * 240.0d);
                }
                XCCorvetteCan xCCorvetteCan5 = XCCorvetteCan.this;
                xCCorvetteCan5.sendTouchPos(xCCorvetteCan5.mXpos, XCCorvetteCan.this.mYpos, XCCorvetteCan.this.downUpState);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(XCCorvetteCan.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if (XCCorvetteCan.this.mCarType == 340 || XCCorvetteCan.this.mCarType == 341) {
                    if (byteExtra != 1 && byteExtra != 2) {
                        if (byteExtra == 0) {
                            XCCorvetteCan.this.iHostBtnKey = 0;
                            XCCorvetteCan xCCorvetteCan6 = XCCorvetteCan.this;
                            xCCorvetteCan6.sendC7key(xCCorvetteCan6.iHostBtnKey);
                            return;
                        }
                        return;
                    }
                    if (intExtra == 2) {
                        XCCorvetteCan.this.iHostBtnKey = 1;
                    } else if (intExtra == 3) {
                        XCCorvetteCan.this.iHostBtnKey = 2;
                    } else if (intExtra != 4 && intExtra == 1) {
                        XCCorvetteCan.this.iHostBtnKey = 8;
                    }
                    if (byteExtra == 1) {
                        XCCorvetteCan xCCorvetteCan7 = XCCorvetteCan.this;
                        xCCorvetteCan7.sendC7key(xCCorvetteCan7.iHostBtnKey);
                        return;
                    } else {
                        if (byteExtra == 2) {
                            XCCorvetteCan xCCorvetteCan8 = XCCorvetteCan.this;
                            xCCorvetteCan8.sendC7key(xCCorvetteCan8.iHostBtnKey);
                            return;
                        }
                        return;
                    }
                }
                if (byteExtra != 1 && byteExtra != 2) {
                    if (byteExtra == 0) {
                        XCCorvetteCan xCCorvetteCan9 = XCCorvetteCan.this;
                        xCCorvetteCan9.sendQX60Soucekey(xCCorvetteCan9.iHostBtnKey, (byte) 0);
                        XCCorvetteCan.this.iHostBtnKey = 0;
                        return;
                    }
                    return;
                }
                if (intExtra == 2) {
                    XCCorvetteCan.this.iHostBtnKey = 23;
                } else if (intExtra == 3) {
                    XCCorvetteCan.this.iHostBtnKey = 24;
                } else if (intExtra != 4 && intExtra == 1) {
                    XCCorvetteCan.this.iHostBtnKey = 25;
                }
                if (byteExtra == 1) {
                    XCCorvetteCan xCCorvetteCan10 = XCCorvetteCan.this;
                    xCCorvetteCan10.sendQX60Soucekey(xCCorvetteCan10.iHostBtnKey, (byte) 1);
                    return;
                } else {
                    if (byteExtra == 2) {
                        XCCorvetteCan xCCorvetteCan11 = XCCorvetteCan.this;
                        xCCorvetteCan11.sendQX60Soucekey(xCCorvetteCan11.iHostBtnKey, (byte) 2);
                        return;
                    }
                    return;
                }
            }
            if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(EventUtils.SYSTEM_DIALOG_REASON_KEY);
                if ((EventUtils.SYSTEM_DIALOG_REASON_HOME_KEY.equals(stringExtra) || EventUtils.SYSTEM_DIALOG_REASON_RECENT_APPS.equals(stringExtra)) && XCCorvetteCan.this.mIsCarAirShow) {
                    XCCorvetteCan.this.mBaseHandler.removeMessages(4097);
                    XCCorvetteCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                    return;
                }
                return;
            }
            if (!action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RZC_ATMOSPHERE_INFO") || (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA)) == null) {
                return;
            }
            Log.i(XCCorvetteCan.TAG, "onReceive MCU_CAR_RZC_ATMOSPHERE_INFO :" + EventUtils.bytesToHexString(byteArrayExtra));
            XCCorvetteCan.this.mHandler.sendMessage(XCCorvetteCan.this.mHandler.obtainMessage(4152, byteArrayExtra));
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
        if (this.mCarType == 340 || this.mCarType == 341) {
            return;
        }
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
        Log.i(TAG, "startProcessCmdThread: 111");
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chevrolet.XCCorvetteCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    XCCorvetteCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.XCCorvetteCan.1.1
                        private boolean mRGear = false;

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                XCCorvetteCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            Log.i(XCCorvetteCan.TAG, "handleMessage1: " + EventUtils.bytesToHexString(bArr));
                            XCCorvetteCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(XCCorvetteCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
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
                                    case 37:
                                        OnHandleCanSeatWindowCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                OnHandleCanVersionCmd(bydata);
                                                break;
                                            case 49:
                                                if (XCCorvetteCan.this.mCarType == 348 || XCCorvetteCan.this.mCarType == 347) {
                                                    OnHandleCanDriveModeLightCmd(bydata);
                                                } else {
                                                    OnHandleCanCommandKeyCmd(bydata);
                                                }
                                                break;
                                            case 50:
                                                OnHandleCanSetInfoKeyCmd(bydata);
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
                                        break;
                                }
                                return;
                            }
                            OnHandleAmplifierCmd(bydata);
                        }

                        public void OnHandleCarModeSetInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCarModeSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCCorvetteCan.m_stBasicInfo.iDrivingModeStatus = (bydata[3] >> 5) & 7;
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bActiveLaneControlSystemALC = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bActiveLaneControlSystemALC = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bSmartKeySystem = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bSmartKeySystem = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iEngineGearbox = bydata[3] & 7;
                            XCCorvetteCan.m_stBasicInfo.iSteeringForce = (bydata[4] >> 5) & 7;
                            XCCorvetteCan.m_stBasicInfo.iSteeringResponse = (bydata[4] >> 2) & 7;
                            if ((bydata[4] & 2) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bActiveLaneControlSystem = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bActiveLaneControlSystem = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bActiveTrackingSystem = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bActiveTrackingSystem = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleBackCarSetCmd(byte[] bydata) {
                            int i;
                            Log.i(XCCorvetteCan.TAG, "OnHandleBackCarSetCmd: " + EventUtils.bytesToHexString(bydata));
                            XCCorvetteCan.m_stBasicInfo.iCameraLens = (bydata[3] & 96) >> 5;
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bBuzzer = true;
                                i = 1;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bBuzzer = false;
                                i = 0;
                            }
                            if (XCCorvetteCan.this.iBeepOld != i) {
                                XCCorvetteCan.this.iBeepOld = i;
                                Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                                intent.putExtra(EventUtils.CAR_RADAR_BEEP_EVT_TRA, i & 255);
                                XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLateralAngleRadarSaid = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLateralAngleRadarSaid = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bCarMqtx = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bCarMqtx = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDefaultFrontCamera = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDefaultFrontCamera = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDynamicCarLine = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDynamicCarLine = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iAngleRadarSensitivity = bydata[4] & 255;
                            XCCorvetteCan.m_stBasicInfo.iCentralRadarSensitivity = bydata[5] & 255;
                            XCCorvetteCan.m_stBasicInfo.iWarningSoundVolume = bydata[6] & 255;
                            if ((bydata[7] & 64) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bAutomaticDisplayAuxiliaryParkingRadar = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bAutomaticDisplayAuxiliaryParkingRadar = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bHighlightVerticalBoundary = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bHighlightVerticalBoundary = false;
                            }
                            if ((bydata[7] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bVoiceGuidanceParkingGuide = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bVoiceGuidanceParkingGuide = false;
                            }
                            if ((bydata[7] & 8) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bEstimatedDrivingRouteDisplay = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bEstimatedDrivingRouteDisplay = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bMOD = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bMOD = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bRadar = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bRadar = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bFrontAuxiliaryParkingRadaOnly = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bFrontAuxiliaryParkingRadaOnly = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.ifirstShow = bydata[8] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCarAvmInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCarAvmInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            EventUtils.sendBroadcast(XCCorvetteCan.this.mContext, EventUtils.ZXW_CAN_XBS_INF_360_EVT, bydata);
                            int i = (bydata[4] & 32) > 0 ? 1 : 0;
                            Intent intent = new Intent(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
                            intent.putExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, i & 255);
                            XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleSOSInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleSOSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            Message messageObtainMessage = XCCorvetteCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = XCCorvetteCan.WHAT_SHOW_SOS_INFO_EVT;
                            messageObtainMessage.obj = bydata;
                            XCCorvetteCan.this.mHandler.sendMessage(messageObtainMessage);
                        }

                        public void OnHandleCarSetInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCarSetInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            XCCorvetteCan.m_stBasicInfo.bWiperSpeedSensing = (bydata[3] & 64) > 0;
                            XCCorvetteCan.m_stBasicInfo.bRearSeatScreenDisplay = (bydata[3] & 32) > 0;
                            XCCorvetteCan.m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff = (bydata[3] & 16) > 0;
                            XCCorvetteCan.m_stBasicInfo.bSteeringWheelLiftWhenGettingOff = (bydata[3] & 8) > 0;
                            XCCorvetteCan.m_stBasicInfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked = (bydata[3] & 4) > 0;
                            XCCorvetteCan.m_stBasicInfo.bSelectiveUnlock = (bydata[3] & 2) > 0;
                            XCCorvetteCan.m_stBasicInfo.bSmartKeyUnlockFunction = (bydata[3] & 1) > 0;
                            XCCorvetteCan.m_stBasicInfo.bAutomaticLampSensitivityAdjustment = bydata[4] & 7;
                            XCCorvetteCan.m_stBasicInfo.bAutomaticLightingTimeSetting = (bydata[4] >> 3) & 7;
                            XCCorvetteCan.m_stBasicInfo.bCurrentDrivingMode = (bydata[4] >> 6) & 3;
                            if (bydata.length > 6) {
                                XCCorvetteCan.m_stBasicInfo.iKeylessRmoteRespone_Horn = bydata[5] & 3;
                                XCCorvetteCan.m_stBasicInfo.iKeylessRmoteRespone_Light = (bydata[5] >> 2) & 3;
                                XCCorvetteCan.m_stBasicInfo.iIntelligentKeyLockResponse_Sound = 3 & (bydata[5] >> 4);
                                XCCorvetteCan.m_stBasicInfo.bIntelligentKeyUnlockResponse_BeepSound = (bydata[5] & 64) > 0;
                                XCCorvetteCan.m_stBasicInfo.iAutoRelockTime = bydata[6] & 7;
                                if ((bydata[6] & 8) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bRemoteDoorOpenCloseResponse = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bRemoteDoorOpenCloseResponse = false;
                                }
                                if ((bydata[6] & 16) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bPowerSavingMode = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bPowerSavingMode = false;
                                }
                                XCCorvetteCan.m_stBasicInfo.iAutomaticLock = (bydata[6] >> 5) & 7;
                            }
                            if (bydata.length > 7) {
                                XCCorvetteCan.m_stBasicInfo.iAutoUnlock = (bydata[7] >> 5) & 7;
                                if ((bydata[7] & 16) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bChangeLane = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bChangeLane = false;
                                }
                                if ((bydata[7] & 8) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bHeadlightFlashAnswer = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bHeadlightFlashAnswer = false;
                                }
                                if ((bydata[7] & 4) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bWipeOffRaindrops = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bWipeOffRaindrops = false;
                                }
                                if ((bydata[7] & 2) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bInstrumentLanguage = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bInstrumentLanguage = false;
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            XCCorvetteCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCarAMPInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 11) {
                                return;
                            }
                            XCCorvetteCan.m_stBasicInfo.bVOLUME = bydata[3] & 255;
                            if ((bydata[4] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bBASS = (bydata[4] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bBASS = bydata[4] & 255;
                            }
                            if ((bydata[5] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bTREBLE = (bydata[5] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bTREBLE = bydata[5] & 255;
                            }
                            if ((bydata[6] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bBAL = (bydata[6] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bBAL = bydata[6] & 255;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bFAD = (bydata[7] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bFAD = bydata[7] & 255;
                            }
                            XCCorvetteCan.m_stBasicInfo.bSpeedCompensatedVolume = bydata[8] & 255;
                            XCCorvetteCan.m_stBasicInfo.bBOSECenterpoint = (bydata[9] & 1) > 0;
                            if ((bydata[10] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bSurroundVolume = (bydata[10] & 255) + InputDeviceCompat.SOURCE_ANY;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bSurroundVolume = bydata[10] & 255;
                            }
                            XCCorvetteCan.m_stBasicInfo.bDriverSeatSoundField = (bydata[11] & 1) > 0;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCarSetOnOffCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCarSetOnOffCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bGongfangHide = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bGongfangHide = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bCarSetHide = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bCarSetHide = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bCameraSetHide = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bCameraSetHide = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bRearSeatHide = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bRearSeatHide = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandInstantFuelConsumptionCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandInstantFuelConsumptionCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 5) {
                                return;
                            }
                            int i = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[3] & 255);
                            if (i == 0 || i == 65535) {
                                XCCorvetteCan.m_stBasicInfo.sInstantaneousFuel = "----";
                            } else {
                                XCCorvetteCan.m_stBasicInfo.sInstantaneousFuel = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f));
                            }
                            if ((bydata[5] & 1) > 0) {
                                StringBuilder sb = new StringBuilder();
                                stBasicInfo stbasicinfo = XCCorvetteCan.m_stBasicInfo;
                                stbasicinfo.sInstantaneousFuel = sb.append(stbasicinfo.sInstantaneousFuel).append(" L/100km").toString();
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                stBasicInfo stbasicinfo2 = XCCorvetteCan.m_stBasicInfo;
                                stbasicinfo2.sInstantaneousFuel = sb2.append(stbasicinfo2.sInstantaneousFuel).append(" L/H").toString();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanTPMSInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 12) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[1] = 3;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[1] = 1;
                            }
                            if ((bydata[3] & 128) == 0 && (bydata[3] & 8) == 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[1] = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[0] = 3;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[0] = 1;
                            }
                            if ((bydata[3] & 64) == 0 && (bydata[3] & 4) == 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[0] = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[3] = 3;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[3] = 1;
                            }
                            if ((bydata[3] & 32) == 0 && (bydata[3] & 2) == 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[3] = 0;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[2] = 3;
                            }
                            if ((bydata[3] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[2] = 1;
                            }
                            if ((bydata[3] & 16) == 0 && (bydata[3] & 1) == 0) {
                                XCCorvetteCan.m_stBasicInfo.byTireStatus[2] = 0;
                            }
                            XCCorvetteCan.m_stBasicInfo.iTirePressure[1] = (bydata[4] & 255) + ((bydata[5] & 255) * 256);
                            XCCorvetteCan.m_stBasicInfo.iTirePressure[0] = (bydata[6] & 255) + ((bydata[7] & 255) * 256);
                            XCCorvetteCan.m_stBasicInfo.iTirePressure[3] = (bydata[8] & 255) + ((bydata[9] & 255) * 256);
                            XCCorvetteCan.m_stBasicInfo.iTirePressure[2] = (bydata[10] & 255) + ((bydata[11] & 255) * 256);
                            if ((bydata[12] & 128) == 0) {
                                XCCorvetteCan.m_stBasicInfo.iTirePressure[1] = 65535;
                            }
                            if ((bydata[12] & 64) == 0) {
                                XCCorvetteCan.m_stBasicInfo.iTirePressure[0] = 65535;
                            }
                            if ((bydata[12] & 32) == 0) {
                                XCCorvetteCan.m_stBasicInfo.iTirePressure[3] = 65535;
                            }
                            if ((bydata[12] & 16) == 0) {
                                XCCorvetteCan.m_stBasicInfo.iTirePressure[2] = 65535;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 9) {
                                return;
                            }
                            XCCorvetteCan.m_stBasicInfo.iTotalDistance = (bydata[7] & 255) + ((bydata[8] & 255) * 256) + ((bydata[9] & 255) * 65536);
                            XCCorvetteCan.m_stBasicInfo.iMileagemay = (bydata[3] & 255) + ((bydata[4] & 255) * 256);
                            XCCorvetteCan.m_stBasicInfo.iAveragefuelconsumption = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanXPFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata.length < 6) {
                                return;
                            }
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[0] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[1] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[2] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stHeadRadarInfo[3] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XCCorvetteCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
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
                                BaseCanNew.m_stBackRadarInfo[0] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[1] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[2] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCanNew.m_stBackRadarInfo[3] = (byte) XCCorvetteCan.this.iRadarArray2[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCanNew.m_stHeadRadarInfo[0], BaseCanNew.m_stHeadRadarInfo[1], BaseCanNew.m_stHeadRadarInfo[2], BaseCanNew.m_stHeadRadarInfo[3], BaseCanNew.m_stBackRadarInfo[0], BaseCanNew.m_stBackRadarInfo[1], BaseCanNew.m_stBackRadarInfo[2], BaseCanNew.m_stBackRadarInfo[3]};
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCanNew.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(XCCorvetteCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanXPWheelKeyCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanXPWheelKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 3) {
                                return;
                            }
                            int i = bydata[3] & 255;
                            switch (i) {
                                case 1:
                                    XCCorvetteCan.this.songTitle = "AM";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCanNew.mApp != null) {
                                            XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 31);
                                        }
                                    }
                                    break;
                                case 2:
                                case 3:
                                case 9:
                                    XCCorvetteCan.this.songTitle = "FM";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.RADIO_PACKAGE_NAME, ChUIUtil.RADIO_CLASS_NAME);
                                        if (BaseCanNew.mApp != null) {
                                            XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 30);
                                        }
                                    }
                                    break;
                                case 4:
                                    XCCorvetteCan.this.songTitle = "CD";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_TOYOTA_ALPHA_HI);
                                    }
                                    break;
                                case 5:
                                case 6:
                                case 10:
                                    XCCorvetteCan.this.songTitle = "USB";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 242);
                                    }
                                    break;
                                case 7:
                                    XCCorvetteCan.this.songTitle = "A2DP";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), ChUIUtil.BTMUSIC_MODE_PACKAGE_NAME, ChUIUtil.BTMUSIC_MODE_CLASS_NAME);
                                    }
                                    break;
                                case 8:
                                    XCCorvetteCan.this.songTitle = "AUX";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 105);
                                    }
                                    break;
                                case 11:
                                case 12:
                                case 13:
                                case 15:
                                default:
                                    XCCorvetteCan.this.songTitle = "OFF";
                                    break;
                                case 14:
                                    XCCorvetteCan.this.songTitle = "TV";
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i) {
                                        EventUtils.startActivityIfNotRuning(BaseCanNew.mApp.getApplicationContext(), "com.szchoiceway.navigation", "com.szchoiceway.navigation.TVActivity");
                                    }
                                    break;
                                case 16:
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", EventUtils.CARTYPE_2016EXLORER_LO);
                                    }
                                    break;
                                case 17:
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                                    }
                                    break;
                                case 18:
                                    if (XCCorvetteCan.this.m_iPlayOldMode != i && BaseCanNew.mApp != null) {
                                        XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                                    }
                                    break;
                            }
                            XCCorvetteCan.this.strOtherInfor = "";
                        }

                        public void OnHandleCanPanelKeyCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanPanelKeyCmd: " + EventUtils.bytesToHexString(bydata));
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
                                            BaseCanNew.g_byKeyVal = 1;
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
                                            XCCorvetteCan.this.mBaseHandler.sendEmptyMessage(4099);
                                            BaseCanNew.g_byKeyVal = 0;
                                        } else if (BaseCanNew.iCanCar_button == 72) {
                                            BaseCanNew.g_byKeyVal = 20;
                                        } else if (BaseCanNew.iCanCar_button == 80 || BaseCanNew.iCanCar_button == 81) {
                                            BaseCanNew.g_byKeyVal = 9;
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
                                XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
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
                                        XCCorvetteCan.this.SendAvmMode(1);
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
                                XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCommandKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCanNew.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCanNew.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCanNew.iCanCar_button = bydata[3] & 255;
                                    Log.i(XCCorvetteCan.TAG, "iCanCar_button == " + BaseCanNew.iCanCar_button);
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
                            Log.i(XCCorvetteCan.TAG, "Can key Num == " + BaseCanNew.g_byKeyVal);
                            if (BaseCanNew.mApp != null) {
                                XCCorvetteCan.this.sendBroadcastCanKeyExtra(BaseCanNew.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCanNew.g_byKeyVal);
                            }
                            BaseCanNew.g_byKeyVal = 0;
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            String str;
                            String strLoadTempText;
                            boolean z;
                            Log.i(XCCorvetteCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            if ((bydata[3] & 128) > 0) {
                                XCCorvetteCan.this.mCarAirState.bAirOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCCorvetteCan.this.mCarAirState.bAcOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bAcOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCCorvetteCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.this.mCarAirState.bRearOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCCorvetteCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCCorvetteCan.this.mCarAirState.bDualOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                XCCorvetteCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if (XCCorvetteCan.this.mCarType == 348) {
                                if ((bydata[3] & 1) > 0) {
                                    XCCorvetteCan.this.mCarAirState.bAcMax = true;
                                } else {
                                    XCCorvetteCan.this.mCarAirState.bAcMax = false;
                                }
                            } else if ((bydata[3] & 1) > 0) {
                                XCCorvetteCan.this.mCarAirState.bAutoLOOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bAutoLOOn = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                XCCorvetteCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                XCCorvetteCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 32) > 0) {
                                XCCorvetteCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            XCCorvetteCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            if (XCCorvetteCan.this.mCarType == 340) {
                                XCCorvetteCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            } else if (XCCorvetteCan.this.mCarType == 348 || XCCorvetteCan.this.mCarType == 347) {
                                XCCorvetteCan.this.mCarAirState.byMaxFunStrengthStall = 7;
                            } else {
                                XCCorvetteCan.this.mCarAirState.byMaxFunStrengthStall = 12;
                            }
                            XCCorvetteCan.this.mCarAirState.m_byTempUnit = (bydata[7] >> 6) & 1;
                            int i = bydata[5] & 255;
                            byte b = bydata[6];
                            switchAirTemp(i, (XCCorvetteCan.this.mCarType == 348 || XCCorvetteCan.this.mCarType == 347) ? i : bydata[6] & 255, bydata[9] & 31, 0);
                            if ((bydata[7] & 16) > 0) {
                                XCCorvetteCan.this.mCarAirState.bFrontHotOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bFrontHotOn = false;
                            }
                            if ((bydata[7] & 4) > 0) {
                                XCCorvetteCan.this.mCarAirState.bAcMax = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bAcMax = false;
                            }
                            if ((bydata[7] & 128) > 0) {
                                XCCorvetteCan.this.mCarAirState.bRearAirOn = true;
                                XCCorvetteCan.this.mCarAirState.bRearLock = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bRearAirOn = false;
                                XCCorvetteCan.this.mCarAirState.bRearLock = false;
                            }
                            if ((bydata[7] & 32) > 0) {
                                XCCorvetteCan.this.mCarAirState.bRearAutoOn = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bRearAutoOn = false;
                            }
                            if ((bydata[7] & 2) > 0) {
                                XCCorvetteCan.this.mCarAirState.bRearFunDirectLevel = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bRearFunDirectLevel = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                XCCorvetteCan.this.mCarAirState.bRearFunDirectFoot = true;
                            } else {
                                XCCorvetteCan.this.mCarAirState.bRearFunDirectFoot = false;
                            }
                            int i2 = bydata[8] & 255;
                            if ((bydata[8] & 128) > 0) {
                                str = (i2 + InputDeviceCompat.SOURCE_ANY) + "℃";
                            } else {
                                str = i2 + "℃";
                            }
                            if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 1) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, false);
                            } else {
                                strLoadTempText = EventUtils.LoadTempText(BaseCanNew.mApp, str, XCCorvetteCan.this.mbTmpUnitC);
                            }
                            if (i2 == 255) {
                                strLoadTempText = "";
                            }
                            if (!XCCorvetteCan.this.strOutsideTmpBK.equals(strLoadTempText)) {
                                XCCorvetteCan.this.strOutsideTmpBK = strLoadTempText;
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            XCCorvetteCan.this.mCarAirState.byRearFunStrength = (bydata[9] & 224) >> 5;
                            XCCorvetteCan.this.mCarAirState.bRearMaxFanLevel = 5;
                            if ((bydata[9] & 255) == 255) {
                                XCCorvetteCan.this.bRearShow = false;
                            } else {
                                XCCorvetteCan.this.bRearShow = true;
                            }
                            if (bydata.length > 11) {
                                XCCorvetteCan.this.mCarAirState.bLeftSeatHotLevel = (bydata[10] >> 4) & 15;
                                XCCorvetteCan.this.mCarAirState.bRightSeatHotLevel = bydata[10] & 15;
                                XCCorvetteCan.this.mCarAirState.byLeftColdLevel = (bydata[11] >> 2) & 3;
                                XCCorvetteCan.this.mCarAirState.byRightColdLevel = bydata[11] & 3;
                                if (XCCorvetteCan.this.mCarType == 348) {
                                    if (((bydata[13] >> 3) & 1) > 0) {
                                        XCCorvetteCan.this.mCarAirState.bVentilateOn = true;
                                    } else {
                                        XCCorvetteCan.this.mCarAirState.bVentilateOn = false;
                                    }
                                    if (((bydata[13] >> 2) & 1) > 0) {
                                        XCCorvetteCan.this.mCarAirState.bParkAutoInCircleOn = true;
                                    } else {
                                        XCCorvetteCan.this.mCarAirState.bParkAutoInCircleOn = false;
                                    }
                                    if (((bydata[13] >> 1) & 1) > 0) {
                                        XCCorvetteCan.this.mCarAirState.bECOOn = true;
                                    } else {
                                        XCCorvetteCan.this.mCarAirState.bECOOn = false;
                                    }
                                    if ((bydata[13] & 1) > 0) {
                                        XCCorvetteCan.this.mCarAirState.bBluetoothCallAutoReduceWindSpeedOn = true;
                                    } else {
                                        XCCorvetteCan.this.mCarAirState.bBluetoothCallAutoReduceWindSpeedOn = false;
                                    }
                                }
                            }
                            if (bydata.length > 11) {
                                z = false;
                                for (int i3 = 0; i3 < 12; i3++) {
                                    if (bydata[i3] != XCCorvetteCan.mAirDataold[i3]) {
                                        z = true;
                                    }
                                    XCCorvetteCan.mAirDataold[i3] = bydata[i3];
                                }
                            } else {
                                z = false;
                                for (int i4 = 0; i4 < 10; i4++) {
                                    if (bydata[i4] != XCCorvetteCan.mAirDataold[i4]) {
                                        z = true;
                                    }
                                    XCCorvetteCan.mAirDataold[i4] = bydata[i4];
                                }
                            }
                            if (z || BaseCanNew.bFirstRecAir) {
                                BaseCanNew.bFirstRecAir = false;
                                XCCorvetteCan.this.mHandler.sendEmptyMessage(4096);
                            }
                            if (XCCorvetteCan.this.mCarType == 348) {
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            }
                        }

                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String str;
                            String string;
                            String string2;
                            String string3;
                            Log.i(XCCorvetteCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (leftTemp == 0) {
                                str = "";
                                string = XCCorvetteCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 127) {
                                str = "";
                                string = XCCorvetteCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 1) {
                                string = leftTemp + "°F";
                                str = "";
                            } else if (leftTemp < 31 || leftTemp > 64) {
                                str = "";
                                string = str;
                            } else {
                                str = "";
                                string = (((double) leftTemp) * 0.5d) + "°C";
                            }
                            if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 0) {
                                string = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string, XCCorvetteCan.this.mbTmpUnitC);
                            }
                            if (!XCCorvetteCan.this.mCarAirState.bAirOn) {
                                string = str;
                            }
                            XCCorvetteCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(XCCorvetteCan.TAG, "switchAirTemp: " + XCCorvetteCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + XCCorvetteCan.this.mCarAirState.bAirOn);
                            if (rightTemp == 0) {
                                string2 = XCCorvetteCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 127) {
                                string2 = XCCorvetteCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 1) {
                                string2 = rightTemp + "°F";
                            } else {
                                string2 = (rightTemp < 31 || rightTemp > 64) ? str : (((double) rightTemp) * 0.5d) + "°C";
                            }
                            if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 0) {
                                string2 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string2, XCCorvetteCan.this.mbTmpUnitC);
                            }
                            if (!XCCorvetteCan.this.mCarAirState.bAirOn) {
                                string2 = str;
                            }
                            XCCorvetteCan.this.mCarAirState.m_byRighTemp = string2;
                            if (rearLeftTemp == 0) {
                                string3 = XCCorvetteCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rearLeftTemp == 31) {
                                string3 = XCCorvetteCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 1) {
                                string3 = rearLeftTemp + "°F";
                            } else {
                                string3 = (rearLeftTemp < 1 || rearLeftTemp > 29) ? str : ((((double) (rearLeftTemp - 1)) * 0.5d) + 18.0d) + "°C";
                            }
                            if (XCCorvetteCan.this.mCarAirState.m_byTempUnit == 0) {
                                string3 = EventUtils.LoadTempText(BaseCanNew.mApp.getApplicationContext(), string3, XCCorvetteCan.this.mbTmpUnitC);
                            }
                            XCCorvetteCan.this.mCarAirState.m_byRearLeftTemp = !XCCorvetteCan.this.mCarAirState.bRearAirOn ? str : string3;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            BaseCanNew.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 7) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 7) & 255);
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 6) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 6) & 255);
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 5) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 5) & 255);
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 4) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 4) & 255);
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 3) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 3) & 255);
                            }
                            if (XCCorvetteCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_ON(BaseCanNew.mbyDoorData, 2) & 255);
                            } else {
                                BaseCanNew.mbyDoorData = (byte) (BaseCanNew.BIT_OFF(BaseCanNew.mbyDoorData, 2) & 255);
                            }
                            if (BaseCanNew.mbyDoorDataOld != BaseCanNew.mbyDoorData) {
                                BaseCanNew.mbyDoorDataOld = BaseCanNew.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCanNew.mbyDoorData);
                                XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (XCCorvetteCan.this.mCarType == 340 && XCCorvetteCan.this.mCarYear == 1) {
                                boolean recordBoolean = XCCorvetteCan.this.mProvider.getRecordBoolean(SysProviderOpt.SET_SHOW_FRONT_BUTTON_KEY, false);
                                int i = bydata[3] & 3;
                                if (i == 1) {
                                    this.mRGear = true;
                                }
                                if (i == 3 && recordBoolean && this.mRGear) {
                                    this.mRGear = false;
                                    Log.i(XCCorvetteCan.TAG, "OnHandleCanBasicStatusCmd startCamActivityRuning CAM_MODE_PACKAGE_NAME: ");
                                    EventUtils.startCamActivityRuning(XCCorvetteCan.this.mContext, "com.szchoiceway.navigation", EventUtils.CAM_MODE_CLASS_NAME, 1);
                                }
                            }
                        }

                        public void OnHandleCanSeatWindowCmd(byte[] bydata) {
                            if ((bydata[7] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bTrunkOn = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bTrunkOn = false;
                            }
                            if ((bydata[13] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLockAutoCloseWindow = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLockAutoCloseWindow = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iDoorLockAutoCloses = (bydata[13] >> 3) & 3;
                            if (((bydata[13] >> 2) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLongPressKeyControlWindow = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLongPressKeyControlWindow = false;
                            }
                            if (((bydata[13] >> 1) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLongPressMicrosControlWindow = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLongPressMicrosControlWindow = false;
                            }
                            if ((bydata[13] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bRainyAutoClosWindow = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bRainyAutoClosWindow = false;
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanDriveModeLightCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanDriveModeLightCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bAutomaticLight = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bAutomaticLight = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bRearFogLight = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bRearFogLight = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDippedLights = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDippedLights = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bPositionLights = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bPositionLights = false;
                            }
                            if (((bydata[3] >> 3) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bDRLSwitch = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bDRLSwitch = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iHeadlampHeight = bydata[3] & 7;
                            XCCorvetteCan.m_stBasicInfo.bDrivingMode = (bydata[4] >> 4) & 15;
                            if (((bydata[4] >> 3) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bAHB = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bAHB = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.bFrontCollisionWarningSet = (bydata[4] >> 1) & 3;
                            if (((bydata[5] >> 2) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bAutoParking = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bAutoParking = false;
                            }
                            if (((bydata[5] >> 1) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bRSA = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bRSA = false;
                            }
                            if ((bydata[5] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLTA = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLTA = false;
                            }
                            if (((bydata[6] >> 4) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bPCSAutoEmergencyBraking = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bPCSAutoEmergencyBraking = false;
                            }
                            if (((bydata[6] >> 3) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bLDAEmergencyLaneAssistance = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bLDAEmergencyLaneAssistance = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iPCSPredictiveCollisionSystemSensitivity = (bydata[6] >> 1) & 3;
                            if ((bydata[6] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bPCSPredictiveCollisionWarning = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bPCSPredictiveCollisionWarning = false;
                            }
                            if (((bydata[7] >> 1) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bTRCTractionControl = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bTRCTractionControl = false;
                            }
                            if ((bydata[7] & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bVSCVehicleStabilityControl = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bVSCVehicleStabilityControl = false;
                            }
                            XCCorvetteCan.m_stBasicInfo.iLaneDepartureAssistMode = (bydata[8] >> 4) & 3;
                            XCCorvetteCan.m_stBasicInfo.iLaneDepartureSensitivity = (bydata[8] >> 2) & 3;
                            XCCorvetteCan.m_stBasicInfo.iLaneDepartureAssist = bydata[8] & 3;
                            if (XCCorvetteCan.this.mCarType == 347) {
                                if (((bydata[9] >> 7) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bFollowMeHome = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bFollowMeHome = false;
                                }
                                XCCorvetteCan.m_stBasicInfo.iCarSearchIndicationMode = (bydata[9] >> 6) & 1;
                                XCCorvetteCan.m_stBasicInfo.iCarSearchDurationSetting = (bydata[9] >> 3) & 7;
                                XCCorvetteCan.m_stBasicInfo.iDelayInTurningOffLightsDuringLockUp = bydata[9] & 7;
                            } else {
                                if (((bydata[9] >> 6) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bDoorDomeLight = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bDoorDomeLight = false;
                                }
                                XCCorvetteCan.m_stBasicInfo.iLeavingLightingDelay = (bydata[9] >> 3) & 7;
                                XCCorvetteCan.m_stBasicInfo.iHomeLightingDelay = bydata[9] & 7;
                                if (((bydata[10] >> 7) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bVehicleApproachWarnSystem = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bVehicleApproachWarnSystem = false;
                                }
                            }
                            if (XCCorvetteCan.this.mCarType == 347) {
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            }
                            XCCorvetteCan.m_stBasicInfo.iDashboardLightness = bydata[11] & 15;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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
                            BaseCanNew.sendBroadcastCanDataExtra(XCCorvetteCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                        }

                        public void OnHandleCanEngineSpeedCmd(byte[] bydata) {
                            XCCorvetteCan.this.iCarSpeed = bydata[3] & 255;
                            XCCorvetteCan.this.byEngineSpeedH = (byte) (bydata[5] & 255);
                            XCCorvetteCan.this.byEngineSpeedL = (byte) (bydata[4] & 255);
                            byte[] bArr = {(byte) XCCorvetteCan.this.iCarSpeed, bydata[5], bydata[4]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanVersionCmd(byte[] bydata) {
                            String str = new String(bydata, 3, bydata.length - 4);
                            Log.i(XCCorvetteCan.TAG, "strCanVer: " + str);
                            if (BaseCanNew.mApp == null || BaseCanNew.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                BaseCanNew.mApp.getEvtService().SetCanVer(str);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanSetInfoKeyCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanSetInfoKeyCmd:" + EventUtils.bytesToHexString(bydata));
                            if (((bydata[3] >> 2) & 1) > 0) {
                                XCCorvetteCan.m_stBasicInfo.bPowerSteering = true;
                            } else {
                                XCCorvetteCan.m_stBasicInfo.bPowerSteering = false;
                            }
                            if (XCCorvetteCan.this.mCarType == 347) {
                                XCCorvetteCan.m_stBasicInfo.bDrivingMode = (bydata[3] >> 7) & 1;
                                XCCorvetteCan.m_stBasicInfo.iCarStartMode = (bydata[3] >> 5) & 3;
                                if (((bydata[3] >> 4) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bTractionMode = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bTractionMode = false;
                                }
                                if (((bydata[3] >> 3) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bSinglePedalMode = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bSinglePedalMode = false;
                                }
                                XCCorvetteCan.m_stBasicInfo.iParkingMode = (bydata[3] >> 2) & 1;
                            }
                            XCCorvetteCan.m_stBasicInfo.iEnergyRecoveryIntensity = bydata[3] & 3;
                            XCCorvetteCan.m_stBasicInfo.iSpeedReminder = bydata[4] & 31;
                            if (XCCorvetteCan.this.mCarType == 347) {
                                if (((bydata[5] >> 3) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bPedestrianAlertTone = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bPedestrianAlertTone = false;
                                }
                                if (((bydata[5] >> 1) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bAutoParking = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bAutoParking = false;
                                }
                                if ((bydata[5] & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bElectronicHandbrakeSwitch = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bElectronicHandbrakeSwitch = false;
                                }
                                if ((bydata[6] & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bAutoLockDurDriving = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bAutoLockDurDriving = false;
                                }
                                if (((bydata[7] >> 4) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bChargingState = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bChargingState = false;
                                }
                                if (((bydata[7] >> 3) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bChargingGun = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bChargingGun = false;
                                }
                            } else {
                                XCCorvetteCan.m_stBasicInfo.iIntermittentSpeedOfWiper = (bydata[5] >> 6) & 3;
                                XCCorvetteCan.m_stBasicInfo.iAutoSensitivityOfWiper = 3 & (bydata[5] >> 4);
                                XCCorvetteCan.m_stBasicInfo.iWiperSpeed = (bydata[5] >> 1) & 7;
                                if ((bydata[5] & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bWiperMaintenance = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bWiperMaintenance = false;
                                }
                                if (((bydata[6] >> 7) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bExteriorRearviewMirror = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bExteriorRearviewMirror = false;
                                }
                                if (((bydata[6] >> 6) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bCentralLocking = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bCentralLocking = false;
                                }
                                if (((bydata[6] >> 5) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bWindowLock = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bWindowLock = false;
                                }
                                if (((bydata[6] >> 4) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bAutoLockDurDriving = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bAutoLockDurDriving = false;
                                }
                                if (((bydata[7] >> 5) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bChargingGunAntiTheftSet = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bChargingGunAntiTheftSet = false;
                                }
                                if (((bydata[7] >> 4) & 1) > 0) {
                                    XCCorvetteCan.m_stBasicInfo.bPowerBatteryInsulation = true;
                                } else {
                                    XCCorvetteCan.m_stBasicInfo.bPowerBatteryInsulation = false;
                                }
                                XCCorvetteCan.m_stBasicInfo.iMileagemay = ((bydata[9] & 255) << 8) + (bydata[10] & 255);
                            }
                            XCCorvetteCan.m_stBasicInfo.bBattery = bydata[8] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarSourceInfoCmd(byte[] bydata) {
                            Log.i(XCCorvetteCan.TAG, "OnHandleCanCarSourceInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 255) == 1 || (bydata[3] & 255) == 2 || (bydata[3] & 255) == 3) {
                                EventUtils.startActivityIfNotRuning(XCCorvetteCan.this.mContext, "com.android.atslcarconsole", "com.android.atslcarconsole.MainActivity");
                            } else if ((bydata[3] & 255) != 4 && (bydata[3] & 255) != 5) {
                                byte b = bydata[3];
                            }
                            XCCorvetteCan.this.mHandler.removeMessages(XCCorvetteCan.WHAT_SHOW_SRC_WND);
                            XCCorvetteCan.this.mHandler.removeMessages(XCCorvetteCan.WHAT_HIDE_SRC_WND);
                            if ((bydata[3] & 255) == 0) {
                                XCCorvetteCan.this.mHandler.sendEmptyMessageDelayed(XCCorvetteCan.WHAT_SHOW_SRC_WND, 0L);
                            } else {
                                XCCorvetteCan.this.mHandler.sendEmptyMessageDelayed(XCCorvetteCan.WHAT_HIDE_SRC_WND, 0L);
                            }
                        }

                        public void OnHandleAmplifierCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, bydata[3] & 255);
                            XCCorvetteCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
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

    public void OnHandleCanAtmosphereInfoCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanAtmosphereInfoCmd: " + EventUtils.bytesToHexString(bydata));
        int i = bydata[2] & 255;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 143) {
                        String str = new String(bydata, 3, bydata.length - 4);
                        Log.i(TAG, "OnHandleCanAtmosphereInfoCmd: strVer = " + str);
                        m1_stBasicInfo.iEdition = str;
                    }
                } else {
                    if (bydata.length < 7) {
                        return;
                    }
                    m1_stBasicInfo.iSoundSensorSensitivity = 7 & (bydata[3] >> 4);
                    m1_stBasicInfo.iMode2Color = bydata[4] & 255;
                    if (m1_stBasicInfo.iMode2Color == 2) {
                        m1_stBasicInfo.iBreatheMode = bydata[5] & 255;
                    } else if (m1_stBasicInfo.iMode2Color == 3) {
                        m1_stBasicInfo.iBurstMode = bydata[5] & 255;
                    } else {
                        m1_stBasicInfo.iCometTailMode = bydata[5] & 255;
                    }
                    m1_stBasicInfo.iSpeed = bydata[6] & 255;
                }
            } else if (bydata.length < 10) {
                return;
            } else {
                m1_stBasicInfo.iColorLevel = bydata[4] & 255;
            }
        } else {
            if (bydata.length < 6) {
                return;
            }
            m1_stBasicInfo.bLightPower = ((bydata[3] >> 6) & 3) == 1;
            m1_stBasicInfo.iLightPower = (bydata[3] >> 6) & 3;
            m1_stBasicInfo.iBrightness = bydata[4] & 255;
        }
        EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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
                            sendBuickAirkey(39, (byte) 1);
                            sendBuickAirkey(39, (byte) 0);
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
                            if (this.mCarType != 341) {
                                sendBuickAirkey(81, (byte) 1);
                                sendBuickAirkey(81, (byte) 0);
                                break;
                            }
                            break;
                        case 23:
                            if (this.mCarType != 341) {
                                sendBuickAirkey(82, (byte) 1);
                                sendBuickAirkey(82, (byte) 0);
                                break;
                            }
                            break;
                        case 24:
                            if (this.mCarType != 341) {
                                sendBuickAirkey(83, (byte) 1);
                                sendBuickAirkey(83, (byte) 0);
                                break;
                            }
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

    public static com.szchoiceway.canbus.Maserati.stBasicInfo GetstBasicInfo1() {
        return m1_stBasicInfo;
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

    public void sendC7key(int key) {
        byte[] bArr = new byte[5];
        bArr[0] = 46;
        bArr[1] = -81;
        bArr[2] = 1;
        bArr[3] = (byte) key;
        bArr[4] = (byte) (((bArr[1] + bArr[2]) + bArr[3]) ^ 255);
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            byte[] bArr2 = new byte[7];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 5);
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

    private void showRearAir() {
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
