package com.szchoiceway.canbus.Keleos;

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
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.FengTian.stOutSideInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class KeleosCan extends BaseCan {
    public static final byte CAN_408_CAR_STATUS_CMD = 56;
    public static final byte CAN_AIR_INFO_CMD = 33;
    public static final byte CAN_BACK_RADAR_INFO_CMD = 30;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_SPEED_INFO_CMD = 22;
    public static final byte CAN_CROWN_CAR_BODY_INFOR_CMD = 65;
    public static final byte CAN_CUR_TRIP_INFO_CMD = 34;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 29;
    public static final byte CAN_HIS_TRIP_INFO_CMD = 35;
    public static final byte CAN_HYBRID_INDICATE_CMD = 31;
    public static final byte CAN_KELEO_VERSION_CMD = 127;
    public static final byte CAN_KELE_BASIC_INFO_CMD = 40;
    public static final byte CAN_KELE_CARPAD_CMD = -127;
    public static final byte CAN_KELE_RIGHT_RADAR_CMD = 51;
    public static final byte CAN_KELE_SET_CMD = 113;
    public static final byte CAN_KELE_SOS_CMD = -111;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_MCU_KEY_CMD = 114;
    public static final byte CAN_PAST_FIFTEEN_TRIP_INFO_CMD = 39;
    public static final byte CAN_PWR_AMP_INFO_CMD = 49;
    public static final byte CAN_PWR_AMP_SYS_INFO_CMD = 50;
    public static final byte CAN_SEAT_HOT_CMD = 53;
    public static final byte CAN_TPMS_INFO_CMD = 37;
    public static final byte CAN_TURN_LIGHT_INFO_CMD = 82;
    public static final byte CAN_VEHICLE_CONTROL_SET_CMD = 38;
    public static final byte CAN_VEHICLE_ENGINE_SPEED_CMD = 80;
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 41;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    private static final String TAG = "KeleosCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_CAR_CONSOLE_EVT = 4151;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_KILL_CAN_BT_WND = 66100;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REFRESH_AIR_UI = 4133;
    private static final int WHAT_SEND_ARM_SYS_TIME_EVT = 4148;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAR_TO_CAN_EVT = 4153;
    private static final int WHAT_SHOW_WND = 4099;
    public int[] iRadarArray;
    private boolean isTalk;
    private BnrCamryClickEvent mBnrCamryEvt;
    private CrownClickEvent mCrownClickEvt;
    private Handler mHandler;
    protected SysInforModule mModel;
    private int mRequestNum;
    private VWClickEvent mVWClickEvt;
    private byte[] oldByte;
    public static com.szchoiceway.canbus.FengTian.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FengTian.stBasicInfo();
    public static stOutSideInfo m_stOutSideInfo = new stOutSideInfo();
    private static byte[] mAirDataold = new byte[9];
    private static boolean bIncoming = false;
    private static boolean bIntalking = false;
    private static String strPoneNum = "";

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    static /* synthetic */ int access$3808(KeleosCan keleosCan) {
        int i = keleosCan.mRequestNum;
        keleosCan.mRequestNum = i + 1;
        return i;
    }

    public KeleosCan(Context context) {
        super(context);
        this.mVWClickEvt = new VWClickEvent();
        this.mCrownClickEvt = new CrownClickEvent();
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mBnrCamryEvt = new BnrCamryClickEvent();
        this.oldByte = null;
        this.isTalk = false;
        this.mRequestNum = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.KeleosCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    removeMessages(508);
                    Message messageObtainMessage = obtainMessage();
                    if (messageObtainMessage.arg2 == 1) {
                        KeleosCan.this.sendBuickCarKey(msg.arg1, (byte) 2);
                    } else {
                        KeleosCan.this.sendBuickAirkey(msg.arg1, (byte) 2);
                    }
                    messageObtainMessage.what = 508;
                    messageObtainMessage.arg1 = msg.arg1;
                    messageObtainMessage.arg2 = msg.arg2;
                    sendMessageDelayed(messageObtainMessage, 200L);
                    return;
                }
                if (i == 4096) {
                    if (KeleosCan.this.mCarType == 172 || KeleosCan.this.mCarType == 173) {
                        KeleosCan.this.OnRefreshCanAirInfo();
                        return;
                    } else {
                        if (KeleosCan.this.mAirSupplierID == 1) {
                            KeleosCan.this.OnRefreshCanAirInfo();
                            return;
                        }
                        KeleosCan.this.refreshCamryAirInfor((byte[]) msg.obj);
                        KeleosCan.this.OnRefreshCanAirInfo();
                        return;
                    }
                }
                if (i == 4099) {
                    KeleosCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4101) {
                    View view = KeleosCan.this.mCarAirView;
                    return;
                }
                if (i != 4153) {
                    switch (i) {
                        case 4146:
                            if (KeleosCan.this.mAirSupplierID != 5) {
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                KeleosCan.this.sendQToCan((byte) 48, (byte) 0);
                                KeleosCan.this.mHandler.removeMessages(4146);
                            }
                            break;
                        case KeleosCan.WHAT_SEND_CAN_SYS_TIME_EVT /* 4147 */:
                            if (KeleosCan.this.mRequestNum < 3) {
                                KeleosCan.access$3808(KeleosCan.this);
                                KeleosCan.this.sendQToCan((byte) 33, (byte) 0);
                                KeleosCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                            }
                            KeleosCan.this.mHandler.removeMessages(KeleosCan.WHAT_SEND_CAN_SYS_TIME_EVT);
                            KeleosCan.this.mHandler.sendEmptyMessageDelayed(KeleosCan.WHAT_SEND_CAN_SYS_TIME_EVT, 2000L);
                            if (KeleosCan.this.mAirSupplierID == 1) {
                                byte[] bArr = {-30, 1, 0};
                                if (KeleosCan.this.mCarType == 102) {
                                    bArr[2] = 3;
                                } else if (KeleosCan.this.mCarType == 101) {
                                    bArr[2] = 2;
                                }
                                KeleosCan.this.SendCmdLstToCanbus(bArr);
                            }
                            if (KeleosCan.this.bFirstPowerOn) {
                                KeleosCan.this.bFirstPowerOn = false;
                                if (KeleosCan.this.mAirSupplierID == 1) {
                                    KeleosCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                                    byte[] bArr2 = {-30, 1, 0};
                                    if (KeleosCan.this.mCarType == 102) {
                                        bArr2[2] = 3;
                                    } else if (KeleosCan.this.mCarType == 101) {
                                        bArr2[2] = 2;
                                    }
                                    KeleosCan.this.SendCmdLstToCanbus(bArr2);
                                }
                                KeleosCan.this.sendQToCan((byte) 48, (byte) 0);
                                if (KeleosCan.this.mCustomerType != 20) {
                                    KeleosCan.this.sendQToCan((byte) 33, (byte) 0);
                                }
                                KeleosCan.this.SendCmdLstToCanbus(new byte[]{-112, 2, 127, 0});
                            }
                            break;
                        case KeleosCan.WHAT_SEND_ARM_SYS_TIME_EVT /* 4148 */:
                            KeleosCan.this.mHandler.removeMessages(KeleosCan.WHAT_SEND_ARM_SYS_TIME_EVT);
                            KeleosCan.this.mHandler.sendEmptyMessageDelayed(KeleosCan.WHAT_SEND_ARM_SYS_TIME_EVT, 1000L);
                            KeleosCan.this.sendSysRTCTimerToRWRX5Can();
                            break;
                    }
                    return;
                }
                byte[] bArr3 = {-119, 2, 0, 0};
                if (KeleosCan.this.mLogoType == 172) {
                    if (KeleosCan.this.mCarYear < 2) {
                        bArr3[2] = 0;
                    } else {
                        bArr3[2] = 1;
                    }
                } else if (KeleosCan.this.mLogoType == 173) {
                    if (KeleosCan.this.mCarYear < 2) {
                        bArr3[2] = 2;
                    } else {
                        bArr3[2] = 3;
                    }
                } else if (KeleosCan.this.mCarYear < 2) {
                    bArr3[2] = 6;
                } else {
                    bArr3[2] = 7;
                }
                KeleosCan.this.SendCmdLstToCanbus(bArr3);
                KeleosCan.this.mHandler.removeMessages(4153);
                KeleosCan.this.mHandler.sendEmptyMessageDelayed(4153, 5000L);
            }
        };
        if (this.mCarType == 172 || this.mCarType == 173 || this.mCarType == 102 || this.mCarType == 101) {
            int[] iArr = this.iRadarArray;
            iArr[0] = 0;
            iArr[1] = 110;
            iArr[2] = 80;
            iArr[3] = 50;
            iArr[4] = 30;
        } else {
            int[] iArr2 = this.iRadarArray;
            iArr2[0] = 0;
            iArr2[1] = 30;
            iArr2[2] = 60;
            iArr2[3] = 90;
            iArr2[4] = 110;
        }
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 2500L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(4153, 3000L);
        Log.i(TAG, "***KeleosCan****");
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

    private void initCarAirWnd() {
        if (this.mCarType == 172 || this.mCarType == 173) {
            if (this.mLogoType == 171) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_koleos_lo_lo_2);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_keleo);
            }
        } else if (this.mCarType == 102 || this.mCarType == 101) {
            if (this.mCarType == 101) {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_haima_low);
            } else {
                this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
            }
        } else if (this.mCarType == 43) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_with_seathot);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_air_camry_low);
        }
        initView();
    }

    private void initView() {
        ImageButton imageButton;
        Log.i(TAG, "initView");
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnFanMid, R.id.btnFanDown, R.id.btnPower, R.id.btnFWndDefrost, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnFWndMaxDefrost, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnHuafen, R.id.btnRearLock, R.id.btnFWndWiperHeat, R.id.btnNanoe, R.id.btnESP, R.id.btnAutoStartStop, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnECOMode, R.id.btnSnowMode, R.id.btnSoftKeleos, R.id.btnFastKeleos, R.id.btnAutoInoutKeleos};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        if ((this.mCarType == 101 || this.mCarType == 102) && (imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnFWndMaxDefrost)) != null) {
            imageButton.setImageResource(R.drawable.svg_wnd_front_n);
        }
        if (this.mCarType == 172 || this.mCarType == 173) {
            for (int i = 0; i < 28; i++) {
                View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.mCrownClickEvt);
                }
            }
            for (int i2 = 0; i2 < 6; i2++) {
                View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnTouchListener(this.mCrownClickEvt);
                }
            }
        } else {
            for (int i3 = 0; i3 < 28; i3++) {
                View viewFindViewById3 = this.mCarAirView.findViewById(iArr[i3]);
                if (viewFindViewById3 != null) {
                    if (this.mAirSupplierID == 1) {
                        viewFindViewById3.setOnClickListener(this.mBnrCamryEvt);
                    } else {
                        viewFindViewById3.setOnClickListener(this.mVWClickEvt);
                    }
                }
            }
            for (int i4 = 0; i4 < 6; i4++) {
                View viewFindViewById4 = this.mCarAirView.findViewById(iArr2[i4]);
                if (viewFindViewById4 != null) {
                    if (this.mAirSupplierID == 1) {
                        viewFindViewById4.setOnClickListener(this.mBnrCamryEvt);
                    } else {
                        viewFindViewById4.setOnTouchListener(this.mVWClickEvt);
                    }
                }
            }
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
            viewFindViewById5.setOnTouchListener(this);
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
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

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (KeleosCan.this.mBtnDelLongClick != null) {
                    KeleosCan.this.mBtnDelLongClick.exitThread();
                    KeleosCan.this.mBtnDelLongClick = null;
                }
                KeleosCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                KeleosCan.this.mBtnDelLongClick.setView(v, this, this);
                KeleosCan.this.mBtnDelLongClick.start();
                KeleosCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (KeleosCan.this.mBtnDelLongClick != null) {
                return KeleosCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(KeleosCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    KeleosCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    KeleosCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    KeleosCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    KeleosCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    KeleosCan.this.sendVWAirKey(8);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (KeleosCan.this.mCarType == 44) {
                        KeleosCan.this.sendVWAirKey(17);
                    } else {
                        KeleosCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    if (KeleosCan.this.mAirSupplierID == 5 || KeleosCan.this.mCarType == 103 || KeleosCan.this.mCarType == 104) {
                        KeleosCan.this.sendVWAirKey(38);
                    } else if (KeleosCan.this.mCarType == 21 || KeleosCan.this.mCarType == 23 || KeleosCan.this.mCarType == 84 || KeleosCan.this.mCarType == 85) {
                        KeleosCan.this.sendVWAirKey(3);
                    } else {
                        KeleosCan.this.sendVWAirKey(3);
                    }
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    KeleosCan.this.sendVWAirKey(20);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    if (KeleosCan.this.mCarType == 44) {
                        KeleosCan.this.sendVWAirKey(17);
                    } else {
                        KeleosCan.this.sendVWAirKey(36);
                    }
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    if (KeleosCan.this.mCarType == 44) {
                        KeleosCan.this.sendVWAirKey(17);
                    } else {
                        KeleosCan.this.sendVWAirKey(17);
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    KeleosCan.this.sendVWAirKey(21);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    KeleosCan.this.sendVWAirKey(15);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    KeleosCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    KeleosCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    KeleosCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    KeleosCan.this.sendVWAirKey(17);
                    break;
                case R.id.btnManIconSub /* -1609954712 */:
                    KeleosCan.this.sendVWAirKey(42);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    if (KeleosCan.this.mCarType == 1600 || KeleosCan.this.mCarType == 1610) {
                        if (!KeleosCan.this.mCarAirState.bAirOn) {
                            KeleosCan.this.sendVWAirKey(20);
                        } else {
                            KeleosCan.this.sendVWAirKey(1);
                        }
                    } else {
                        KeleosCan.this.sendVWAirKey(1);
                    }
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    KeleosCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    KeleosCan.this.sendVWAirKey(37);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (KeleosCan.this.mCarType == 8300 || KeleosCan.this.mCarType == 8400 || KeleosCan.this.mCarType == 84 || KeleosCan.this.mCarType == 85) {
                        KeleosCan.this.sendVWAirKey(9);
                    } else {
                        KeleosCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (KeleosCan.this.mCarType == 8300 || KeleosCan.this.mCarType == 8400 || KeleosCan.this.mCarType == 84 || KeleosCan.this.mCarType == 85) {
                        KeleosCan.this.sendVWAirKey(10);
                    } else {
                        KeleosCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    KeleosCan.this.sendVWAirKey(14);
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    KeleosCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    KeleosCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    KeleosCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    KeleosCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (KeleosCan.this.mCarType == 8300 || KeleosCan.this.mCarType == 8400 || KeleosCan.this.mCarType == 84 || KeleosCan.this.mCarType == 85) {
                        KeleosCan.this.sendVWAirKey(9);
                    } else {
                        KeleosCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (KeleosCan.this.mCarType == 8300 || KeleosCan.this.mCarType == 8400 || KeleosCan.this.mCarType == 84 || KeleosCan.this.mCarType == 85) {
                        KeleosCan.this.sendVWAirKey(10);
                    } else {
                        KeleosCan.this.sendVWAirKey(12);
                    }
                    break;
            }
            return false;
        }
    }

    class BnrCamryClickEvent implements View.OnClickListener, View.OnTouchListener {
        BnrCamryClickEvent() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:23:0x003e  */
        /* JADX WARN: Code duplicated, block: B:25:0x0049  */
        /* JADX WARN: Code duplicated, block: B:26:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x0070  */
        /* JADX WARN: Code duplicated, block: B:30:0x007b  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int i;
            int i2 = 3;
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    i2 = 10;
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage.what = 508;
                            messageObtainMessage.arg1 = i2;
                            messageObtainMessage.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    i2 = 9;
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage2 = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage2.what = 508;
                            messageObtainMessage2.arg1 = i2;
                            messageObtainMessage2.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage2, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage3 = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage3.what = 508;
                            messageObtainMessage3.arg1 = i2;
                            messageObtainMessage3.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage3, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    i2 = 2;
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage4 = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage4.what = 508;
                            messageObtainMessage4.arg1 = i2;
                            messageObtainMessage4.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage4, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (KeleosCan.this.mCarType != 17 && KeleosCan.this.mCarType != 71) {
                        i = 5;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage5 = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage5.what = 508;
                            messageObtainMessage5.arg1 = i2;
                            messageObtainMessage5.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage5, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (KeleosCan.this.mCarType == 17 || KeleosCan.this.mCarType == 71) {
                        i2 = 2;
                    } else {
                        i = 4;
                        i2 = i;
                    }
                    if (event.getAction() == 0) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 1);
                            Message messageObtainMessage6 = KeleosCan.this.mHandler.obtainMessage();
                            messageObtainMessage6.what = 508;
                            messageObtainMessage6.arg1 = i2;
                            messageObtainMessage6.arg2 = 2;
                            KeleosCan.this.mHandler.sendMessageDelayed(messageObtainMessage6, 400L);
                        }
                    } else if (event.getAction() == 1) {
                        KeleosCan.this.mHandler.removeMessages(508);
                        if (i2 > 0) {
                            KeleosCan.this.sendBuickAirkey(i2, (byte) 0);
                        }
                    }
                    break;
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    KeleosCan.this.sendBuickAirkey(23, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(23, (byte) 0);
                    break;
                case R.id.btnAQS /* -1609955061 */:
                    KeleosCan.this.sendBuickAirkey(27, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(27, (byte) 0);
                    break;
                case R.id.btnAQSInout /* -1609955060 */:
                    KeleosCan.this.sendBuickAirkey(25, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    KeleosCan.this.sendBuickAirkey(21, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    KeleosCan.this.sendBuickAirkey(25, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(25, (byte) 0);
                    break;
                case R.id.btnDownMid /* -1609954847 */:
                    KeleosCan.this.sendBuickAirkey(33, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(33, (byte) 0);
                    break;
                case R.id.btnDownUp /* -1609954846 */:
                    KeleosCan.this.sendBuickAirkey(32, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    KeleosCan.this.sendBuickAirkey(16, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(16, (byte) 0);
                    break;
                case R.id.btnECO /* -1609954841 */:
                    KeleosCan.this.sendBuickAirkey(28, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(28, (byte) 0);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    KeleosCan.this.sendBuickAirkey(18, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(18, (byte) 0);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    KeleosCan.this.sendBuickAirkey(19, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    KeleosCan.this.sendBuickAirkey(10, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(10, (byte) 0);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    KeleosCan.this.sendBuickAirkey(8, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(8, (byte) 0);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    KeleosCan.this.sendBuickAirkey(7, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(7, (byte) 0);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    KeleosCan.this.sendBuickAirkey(9, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(9, (byte) 0);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    KeleosCan.this.sendBuickAirkey(32, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(32, (byte) 0);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    KeleosCan.this.sendBuickAirkey(3, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    KeleosCan.this.sendBuickAirkey(2, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(2, (byte) 0);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    KeleosCan.this.sendBuickAirkey(11, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(11, (byte) 0);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (KeleosCan.this.mAirSupplierID == 1) {
                        KeleosCan.this.sendBuickAirkey(36, (byte) 1);
                        KeleosCan.this.sendBuickAirkey(36, (byte) 0);
                    } else {
                        KeleosCan.this.sendBuickAirkey(7, (byte) 1);
                        KeleosCan.this.sendBuickAirkey(7, (byte) 0);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    KeleosCan.this.sendBuickAirkey(1, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    KeleosCan.this.sendBuickAirkey(20, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(20, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    KeleosCan.this.sendBuickAirkey(42, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(42, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    KeleosCan.this.sendBuickAirkey(5, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(5, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    KeleosCan.this.sendBuickAirkey(4, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(4, (byte) 0);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    KeleosCan.this.sendBuickAirkey(13, (byte) 1);
                    KeleosCan.this.sendBuickAirkey(13, (byte) 0);
                    break;
            }
        }
    }

    class CrownClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        CrownClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (KeleosCan.this.mBtnDelLongClick != null) {
                    KeleosCan.this.mBtnDelLongClick.exitThread();
                    KeleosCan.this.mBtnDelLongClick = null;
                }
                KeleosCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                KeleosCan.this.mBtnDelLongClick.setView(v, this, this);
                KeleosCan.this.mBtnDelLongClick.start();
                KeleosCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (KeleosCan.this.mBtnDelLongClick != null) {
                return KeleosCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(KeleosCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            byte[] bArr = {-107, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    bArr[2] = 17;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 17;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    bArr[2] = 18;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 18;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    bArr[2] = 20;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 20;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    Log.i(KeleosCan.TAG, "onClick: auto" + EventUtils.bytesToHexString(bArr));
                    break;
                case R.id.btnAutoInoutKeleos /* -1609955030 */:
                    bArr[2] = 67;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 67;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnAutoStartStop /* -1609955024 */:
                    bArr[2] = 56;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 56;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    bArr[2] = 19;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 19;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    bArr[2] = 23;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 23;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnECOMode /* -1609954840 */:
                    bArr[2] = 66;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 66;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnESP /* -1609954839 */:
                    bArr[2] = 55;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 55;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    if (KeleosCan.this.mCarType == 172 || KeleosCan.this.mCarType == 173) {
                        bArr[2] = 27;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 27;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 21;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 21;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    bArr[2] = 21;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 21;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFWndWiperHeat /* -1609954822 */:
                    bArr[2] = 53;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 53;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 29;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    bArr[2] = 26;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 26;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    bArr[2] = 24;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 24;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 28;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    KeleosCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnFastKeleos /* -1609954812 */:
                    bArr[2] = 66;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 66;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnHuafen /* -1609954775 */:
                    bArr[2] = 54;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 54;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 31;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 30;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    bArr[2] = 49;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 49;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    bArr[2] = 48;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 48;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    bArr[2] = 1;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 1;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnManIconSub /* -1609954712 */:
                    KeleosCan.this.sendVWAirKey(42);
                    break;
                case R.id.btnNanoe /* -1609954692 */:
                    bArr[2] = 57;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 57;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnNormalMode /* -1609954645 */:
                    bArr[2] = 65;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 65;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    bArr[2] = 9;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 9;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    bArr[2] = 22;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 22;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (KeleosCan.this.mLogoType == 171) {
                        bArr[2] = 31;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 31;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 33;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 33;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (KeleosCan.this.mLogoType == 171) {
                        bArr[2] = 30;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 30;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    } else {
                        bArr[2] = 32;
                        bArr[3] = 1;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                        bArr[2] = 32;
                        bArr[3] = 0;
                        KeleosCan.this.SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    bArr[2] = 51;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 51;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    bArr[2] = 50;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 50;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnSnowMode /* -1609954428 */:
                    bArr[2] = 67;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 67;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnSoftKeleos /* -1609954427 */:
                    bArr[2] = 64;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 64;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnSportMode /* -1609954424 */:
                    bArr[2] = 64;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 64;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    break;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            byte[] bArr = {-107, 2, 0, 0};
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    bArr[2] = 29;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 29;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnFanSub /* -1609954813 */:
                    bArr[2] = 28;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 28;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    bArr[2] = 31;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 31;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    bArr[2] = 30;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 30;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    bArr[2] = 33;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 33;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                case R.id.btnRightAirSub /* -1609954485 */:
                    bArr[2] = 32;
                    bArr[3] = 1;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    bArr[2] = 32;
                    bArr[3] = 0;
                    KeleosCan.this.SendCmdLstToCanbus(bArr);
                    return false;
                default:
                    return false;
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
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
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
            if (mApp != null && mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[8];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 6);
                    mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendModeInfo(int iMode) {
        byte[] bArr = {-64, 31, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (iMode != 1) {
            if (iMode == 40) {
                bArr[2] = 7;
            } else if (iMode == 6 || iMode == 7) {
                bArr[2] = 5;
            } else if (iMode == 10 || iMode == 11) {
                bArr[2] = 8;
            } else {
                bArr[2] = 0;
            }
        }
        SendCmdLstToCanbus(bArr);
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

    public void SendKeleosRadioInfo(int iMode) {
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
            this.oldByte = bArr;
            SendCmdLstToCanbus(bArr);
            Log.i(TAG, "SendKeleosRadioInfo: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == 40 || iMode == 10 || iMode == 11 || iMode == 6 || iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-64, 8, 7, 48, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 6) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        } else if (iMode == 7) {
            SendCmdLstToCanbus(new byte[]{-61, 6, 0, 0, 0, 0, 0, 0});
        }
    }

    public void SendVolInfo(int iMainVol) {
        byte[] bArr = {-60, 1, 0};
        bArr[2] = (byte) iMainVol;
        SendCmdLstToCanbus(bArr);
    }

    public void SendPhoneInfo(int iBtStatus) {
        byte[] bArr = {-59, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) iBtStatus;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(EventUtils.MCU_408_INFO0);
        intentFilter.addAction(EventUtils.MCU_408_INFO1);
        intentFilter.addAction(EventUtils.MCU_408_INFO2);
        intentFilter.addAction(EventUtils.MCU_408_CAR_STATUS);
        intentFilter.addAction(EventUtils.MCU_408_CRUISE_SPEED);
        intentFilter.addAction(EventUtils.MCU_408_MEM_SPEED);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.HBCP_EVT_CONTACT_NUM);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    void sendVWAirKey(int key) {
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.VW_KEY_DATA, key);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        /* JADX WARN: Type inference failed for: r4v30 */
        /* JADX WARN: Type inference failed for: r4v31, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r4v35 */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z;
            ?? r4;
            String action = intent.getAction();
            byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
            if (action.equals(EventUtils.MCU_408_INFO1)) {
                Log.i(KeleosCan.TAG, "onReceive MCU_408_INFO1 = " + EventUtils.bytesToHexString(byteArrayExtra));
                if ((byteArrayExtra[2] & 255) == 255 && (byteArrayExtra[3] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo1Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo1Hundredkilometers = ((byteArrayExtra[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[3] & 255);
                }
                if ((byteArrayExtra[4] & 255) == 255 && (byteArrayExtra[5] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo1AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo1AverageSpeed = (((byteArrayExtra[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[5] & 255)) * 1;
                }
                if ((byteArrayExtra[6] & 255) == 255 && (byteArrayExtra[7] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo1Accumulatedmileage = (((byteArrayExtra[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[7] & 255)) * 1;
                }
                Log.i(KeleosCan.TAG, "m_stBasicInfo.iTripInfo1AverageSpeed = " + KeleosCan.m_stBasicInfo.iTripInfo1AverageSpeed);
                Log.i(KeleosCan.TAG, "m_stBasicInfo.iTripInfo1Accumulatedmileage = " + KeleosCan.m_stBasicInfo.iTripInfo1Accumulatedmileage);
                Log.i(KeleosCan.TAG, "m_stBasicInfo.iTripInfo1Hundredkilometers = " + KeleosCan.m_stBasicInfo.iTripInfo1Hundredkilometers);
                if (BaseCan.mApp != null) {
                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_INFO2)) {
                Log.i(KeleosCan.TAG, "onReceive MCU_408_INFO2 = " + EventUtils.bytesToHexString(byteArrayExtra));
                if ((byteArrayExtra[2] & 255) == 255 && (byteArrayExtra[3] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo2Hundredkilometers = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo2Hundredkilometers = ((byteArrayExtra[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[3] & 255);
                }
                if ((byteArrayExtra[4] & 255) == 255 && (byteArrayExtra[5] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo2AverageSpeed = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo2AverageSpeed = ((byteArrayExtra[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[5] & 255);
                }
                if ((byteArrayExtra[6] & 255) == 255 && (byteArrayExtra[7] & 255) == 255) {
                    KeleosCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = SupportMenu.USER_MASK;
                } else {
                    KeleosCan.m_stBasicInfo.iTripInfo2Accumulatedmileage = ((byteArrayExtra[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteArrayExtra[7] & 255);
                }
                if (BaseCan.mApp != null) {
                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_CAR_STATUS)) {
                if ((byteArrayExtra[3] & 128) > 0) {
                    KeleosCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                    z = false;
                } else {
                    z = false;
                    KeleosCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                }
                if ((byteArrayExtra[4] & 8) > 0) {
                    KeleosCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                } else {
                    KeleosCan.m_stBasicInfo.bBackRadarSwitchOn = z;
                }
                KeleosCan.m_stBasicInfo.byMoodlightingValue = (byte) (((byteArrayExtra[4] & 255) >> 5) & 7);
                KeleosCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((byteArrayExtra[5] & 255) >> 6) & 3);
                KeleosCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((byteArrayExtra[5] & 255) >> 4) & 3);
                if ((byteArrayExtra[5] & 8) > 0) {
                    KeleosCan.m_stBasicInfo.bDaytimerunninglights = true;
                } else {
                    KeleosCan.m_stBasicInfo.bDaytimerunninglights = false;
                }
                KeleosCan.m_stBasicInfo.bySndSetType = (byte) (((byteArrayExtra[5] & 255) >> 1) & 3);
                if ((byteArrayExtra[6] & 128) > 0) {
                    KeleosCan.m_stBasicInfo.bBlindSpotDetection = true;
                    r4 = 0;
                } else {
                    r4 = 0;
                    KeleosCan.m_stBasicInfo.bBlindSpotDetection = false;
                }
                if ((byteArrayExtra[6] & 64) > 0) {
                    KeleosCan.m_stBasicInfo.bEngineFunOn = true;
                } else {
                    KeleosCan.m_stBasicInfo.bEngineFunOn = r4;
                }
                if ((byteArrayExtra[6] & 32) > 0) {
                    KeleosCan.m_stBasicInfo.bWelcomeFunOn = true;
                } else {
                    KeleosCan.m_stBasicInfo.bWelcomeFunOn = r4;
                }
                if ((byteArrayExtra[6] & 8) > 0) {
                    KeleosCan.m_stBasicInfo.bCarDoorOpen = true;
                } else {
                    KeleosCan.m_stBasicInfo.bCarDoorOpen = r4;
                }
                KeleosCan.m_stBasicInfo.byLanSet = (byte) ((byteArrayExtra[6] >> r4) & 15);
                KeleosCan.m_stBasicInfo.byFuelUnitSet = (byte) (((byteArrayExtra[7] & 255) >> 6) & 3);
                if (BaseCan.mApp != null) {
                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_CRUISE_SPEED)) {
                KeleosCan.m_stBasicInfo.byCruiseSpeed1 = byteArrayExtra[2];
                KeleosCan.m_stBasicInfo.byCruiseSpeed2 = byteArrayExtra[3];
                KeleosCan.m_stBasicInfo.byCruiseSpeed3 = byteArrayExtra[4];
                KeleosCan.m_stBasicInfo.byCruiseSpeed4 = byteArrayExtra[5];
                KeleosCan.m_stBasicInfo.byCruiseSpeed5 = byteArrayExtra[6];
                KeleosCan.m_stBasicInfo.byCruiseSpeed6 = byteArrayExtra[7];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed1 = byteArrayExtra[8];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed2 = byteArrayExtra[9];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed3 = byteArrayExtra[10];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed4 = byteArrayExtra[11];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed5 = byteArrayExtra[12];
                KeleosCan.m_stBasicInfo.byCruiseLimitSpeed6 = byteArrayExtra[13];
                if (BaseCan.mApp != null) {
                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_408_MEM_SPEED)) {
                if ((byteArrayExtra[2] & 128) > 0) {
                    KeleosCan.m_stBasicInfo.bMemSpeedOn = true;
                } else {
                    KeleosCan.m_stBasicInfo.bMemSpeedOn = false;
                }
                KeleosCan.m_stBasicInfo.byCurMemSpeedSel = (byte) (((byteArrayExtra[2] & 255) >> 2) & 31);
                if ((byteArrayExtra[2] & 2) > 0) {
                    KeleosCan.m_stBasicInfo.bRequestShowMemSpeedFlag = true;
                } else {
                    KeleosCan.m_stBasicInfo.bRequestShowMemSpeedFlag = false;
                }
                KeleosCan.m_stBasicInfo.byMemSpeed1 = byteArrayExtra[3];
                KeleosCan.m_stBasicInfo.byMemSpeed2 = byteArrayExtra[4];
                KeleosCan.m_stBasicInfo.byMemSpeed3 = byteArrayExtra[5];
                KeleosCan.m_stBasicInfo.byMemSpeed4 = byteArrayExtra[6];
                KeleosCan.m_stBasicInfo.byMemSpeed5 = byteArrayExtra[7];
                if (BaseCan.mApp != null) {
                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                KeleosCan.this.mBaseHandler.removeMessages(4097);
                KeleosCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(KeleosCan.TAG, "onReceive WHAT_SHOW_WND");
                KeleosCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                KeleosCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                    try {
                        if (BaseCan.mApp.getEvtService().getValidMode() == 6 || BaseCan.mApp.getEvtService().GetBTStatus() >= 3) {
                            int length = KeleosCan.strPoneNum.length() + 5;
                            byte[] bArr = new byte[length];
                            bArr[0] = -64;
                            bArr[1] = (byte) (length - 2);
                            bArr[2] = 5;
                            if (BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                bArr[3] = 1;
                                boolean unused = KeleosCan.bIncoming = true;
                                KeleosCan.this.isTalk = true;
                            } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 4) {
                                bArr[3] = 3;
                                boolean unused2 = KeleosCan.bIncoming = false;
                                KeleosCan.this.isTalk = true;
                            } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                if (KeleosCan.bIncoming) {
                                    bArr[3] = 2;
                                } else {
                                    bArr[3] = 4;
                                }
                                boolean unused3 = KeleosCan.bIntalking = true;
                                KeleosCan.this.isTalk = true;
                            } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 3) {
                                bArr[3] = 0;
                                KeleosCan.this.isTalk = false;
                                Log.i(KeleosCan.TAG, "HBCP_STATUS_HSHF_CONNECTED: ");
                            }
                            bArr[4] = 1;
                            ArrayCopyUtil.arraycopy(KeleosCan.ChartoASCII(KeleosCan.strPoneNum), 0, bArr, 5, KeleosCan.strPoneNum.length());
                            KeleosCan.this.SendCmdLstToCanbus(bArr);
                            if (bArr[3] == 0) {
                                KeleosCan keleosCan = KeleosCan.this;
                                keleosCan.SendCmdLstToCanbus(keleosCan.oldByte);
                                Log.i(KeleosCan.TAG, "onReceive:oldByte " + EventUtils.bytesToHexString(KeleosCan.this.oldByte));
                            }
                            Log.i(KeleosCan.TAG, "onReceivestrPoneNum: " + EventUtils.bytesToHexString(bArr));
                            KeleosCan.this.mHandler.removeMessages(KeleosCan.WHAT_KILL_CAN_BT_WND);
                            KeleosCan.this.mHandler.sendEmptyMessageDelayed(KeleosCan.WHAT_KILL_CAN_BT_WND, 1000L);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                KeleosCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    KeleosCan.this.SendModeInfo(BaseCan.mApp.getEvtService().getValidMode());
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                if (KeleosCan.this.mCarType == 173 || KeleosCan.this.mCarType == 172) {
                    KeleosCan.this.SendKeleosRadioInfo(1);
                    return;
                }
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
                        int secFromPosition = KeleosCan.this.getSecFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        int minFromPosition = KeleosCan.this.getMinFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        BaseCan.mApp.getEvtService().getValidCurFolder();
                        BaseCan.mApp.getEvtService().getValidCurTime();
                        BaseCan.mApp.getEvtService().getValidTotTime();
                        int hourFromPosition = KeleosCan.this.getHourFromPosition(BaseCan.mApp.getEvtService().getValidCurTime());
                        byte[] bArr2 = {-64, 8, 8, 0, 0, 0, 0, 0, 0, 0};
                        bArr2[3] = (byte) (validTotTrack / 256);
                        bArr2[4] = (byte) (validTotTrack % 256);
                        bArr2[5] = (byte) (validCurTrack / 256);
                        bArr2[6] = (byte) (validCurTrack % 256);
                        bArr2[7] = (byte) hourFromPosition;
                        bArr2[8] = (byte) minFromPosition;
                        bArr2[9] = (byte) secFromPosition;
                        if (KeleosCan.this.isTalk) {
                            return;
                        }
                        KeleosCan.this.oldByte = bArr2;
                        KeleosCan.this.SendCmdLstToCanbus(bArr2);
                        return;
                    }
                    return;
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (action.equals(EventUtils.HBCP_EVT_CONTACT_NUM)) {
                String unused4 = KeleosCan.strPoneNum = intent.getStringExtra(EventUtils.INTENT_EXTRA_STR_KEYNAME);
            } else if (action.equals(EventUtils.CAN_CAR_CONSOLE_EVT)) {
                Log.i(KeleosCan.TAG, EventUtils.CAN_CAR_CONSOLE_EVT);
                KeleosCan.this.mHandler.removeMessages(KeleosCan.WHAT_CAN_CAR_CONSOLE_EVT);
                KeleosCan.this.mHandler.sendEmptyMessage(KeleosCan.WHAT_CAN_CAR_CONSOLE_EVT);
            }
        }
    }

    public static byte[] ChartoASCII(String s) {
        char[] charArray = s.toCharArray();
        byte[] bArr = new byte[s.length()];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.KeleosCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    KeleosCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.KeleosCan.1.1
                        public void OnHandleCanKeleLeftRadarCmd(byte[] bydata) {
                        }

                        public void OnHandleCanKeleRightRadarCmd(byte[] bydata) {
                        }

                        public void OnHandleKeleoUpgradeCmd(byte[] bydata) {
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                KeleosCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(KeleosCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == -127) {
                                OnHandleCanKeleoCarPadCmd(bydata);
                                return;
                            }
                            if (b == -111) {
                                OnHandleCanSOSCmd(bydata);
                                return;
                            }
                            if (b == 22) {
                                OnHandleCanCarSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanSeatHotCmd(bydata);
                                return;
                            }
                            if (b == 65) {
                                if (KeleosCan.this.mCarType == 173 || KeleosCan.this.mCarType == 172) {
                                    OnHandleKeleCanCarbodyInforCmd(bydata);
                                    return;
                                } else {
                                    OnHandleCanCrownCarbodyInforCmd(bydata);
                                    return;
                                }
                            }
                            if (b == 80) {
                                OnHandleCanCarEngineSpeedCmd(bydata);
                                return;
                            }
                            if (b == 82) {
                                OnHandleCanTurnLightCmd(bydata);
                                return;
                            }
                            if (b == 113) {
                                OnHandleCanKeleoSetCmd(bydata);
                                return;
                            }
                            if (b != 127) {
                                switch (b) {
                                    case 29:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 30:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 31:
                                        OnHandleCanHybridIndicateCmd(bydata);
                                        break;
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanAirCmd(bydata);
                                        break;
                                    case 34:
                                        if (KeleosCan.this.mCarType == 172 || KeleosCan.this.mCarType == 173 || KeleosCan.this.mCarType == 102 || KeleosCan.this.mCarType == 101) {
                                            OnHandleCanBackRadarInfoCmd(bydata);
                                        } else {
                                            OnHandleCanCurrentTripInfoCmd(bydata);
                                        }
                                        break;
                                    case 35:
                                        if (KeleosCan.this.mCarType == 173 || KeleosCan.this.mCarType == 102 || KeleosCan.this.mCarType == 101) {
                                            OnHandleCanFrontRadarInfoCmd(bydata);
                                        } else {
                                            OnHandleCanHistoryTripInfoCmd(bydata);
                                        }
                                        break;
                                    case 36:
                                        if (KeleosCan.this.mCarType != 172 && KeleosCan.this.mCarType != 173) {
                                            OnHandleCanBasicStatusCmd(bydata);
                                            break;
                                        }
                                        break;
                                    case 37:
                                        OnHandleCanTpmsInfoCmd(bydata);
                                        break;
                                    case 38:
                                        if (KeleosCan.this.mCarType == 334) {
                                            OnHandleCanRWRX5VehicleControlSetCmd(bydata);
                                        } else {
                                            OnHandleCanVehicleControlSetCmd(bydata);
                                        }
                                        break;
                                    case 39:
                                        OnHandleCanPastFifteenHistoryTripInfoCmd(bydata);
                                        break;
                                    case 40:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    case 41:
                                        OnHandleCanWheelTrackCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 48:
                                                if (KeleosCan.this.mCarType == 172 || KeleosCan.this.mCarType == 173 || KeleosCan.this.mCarType == 102 || KeleosCan.this.mCarType == 101) {
                                                    OnHandleKeleCanWheelTrackCmd(bydata);
                                                } else {
                                                    OnHandleCanVersionCmd(bydata);
                                                }
                                                break;
                                            case 49:
                                                OnHandleCanPwrAMPInfoCmd(bydata);
                                                break;
                                            case 50:
                                                if (KeleosCan.this.mCarType == 173) {
                                                    OnHandleCanKeleLeftRadarCmd(bydata);
                                                } else {
                                                    OnHandleCanPwrAMPSysInfoCmd(bydata);
                                                }
                                                break;
                                            case 51:
                                                OnHandleCanKeleRightRadarCmd(bydata);
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleKeleoVersionCmd(bydata);
                        }

                        public void OnHandleKeleoVersionCmd(byte[] bydata) {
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

                        public void OnHandleCanKeleoCarPadCmd(byte[] bydata) {
                            Intent intent = new Intent(EventUtils.MCU_KELEO_CAR_PAD_INFO);
                            intent.putExtra(EventUtils.KELEO_CAR_PAD, bydata);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeleoSetCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanKeleoSetCmd: " + EventUtils.bytesToHexString(bydata));
                            Intent intent = new Intent(EventUtils.MCU_KELEO_CAR_SET_INFO);
                            intent.putExtra(EventUtils.KELEO_CAR_SET, bydata);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleKeleCanCarbodyInforCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleKeleCanCarbodyInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] == 1) {
                                if (KeleosCan.this.bYouTai) {
                                    if ((bydata[4] & 2) > 0) {
                                        KeleosCan.m_stBasicInfo.bDoorFLeftOn = true;
                                    } else {
                                        KeleosCan.m_stBasicInfo.bDoorFLeftOn = false;
                                    }
                                    if ((bydata[4] & 1) > 0) {
                                        KeleosCan.m_stBasicInfo.bDoorFRightOn = true;
                                    } else {
                                        KeleosCan.m_stBasicInfo.bDoorFRightOn = false;
                                    }
                                } else {
                                    if ((bydata[4] & 2) > 0) {
                                        KeleosCan.m_stBasicInfo.bDoorFRightOn = true;
                                    } else {
                                        KeleosCan.m_stBasicInfo.bDoorFRightOn = false;
                                    }
                                    if ((bydata[4] & 1) > 0) {
                                        KeleosCan.m_stBasicInfo.bDoorFLeftOn = true;
                                    } else {
                                        KeleosCan.m_stBasicInfo.bDoorFLeftOn = false;
                                    }
                                }
                                if ((bydata[4] & 8) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorRRightOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorRRightOn = false;
                                }
                                if ((bydata[4] & 4) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorRLeftOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorRLeftOn = false;
                                }
                                if ((bydata[4] & 16) > 0) {
                                    KeleosCan.m_stBasicInfo.bBCMCoverOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bBCMCoverOn = false;
                                }
                                if ((bydata[4] & 32) > 0) {
                                    KeleosCan.m_stBasicInfo.bFrontCoverOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bFrontCoverOn = false;
                                }
                                if (KeleosCan.m_stBasicInfo.bDoorFLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                                }
                                if (KeleosCan.m_stBasicInfo.bDoorFRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                                }
                                if (KeleosCan.m_stBasicInfo.bDoorRLeftOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                                }
                                if (KeleosCan.m_stBasicInfo.bDoorRRightOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                                }
                                if (KeleosCan.m_stBasicInfo.bBCMCoverOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                                }
                                if (KeleosCan.m_stBasicInfo.bFrontCoverOn) {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                                } else {
                                    BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                                }
                                if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                    BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                    KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                }
                                byte b = bydata[5];
                                byte b2 = bydata[5];
                                if ((bydata[6] & 1) > 0) {
                                    Intent intent2 = new Intent(EventUtils.CAN_BASIC_EVT);
                                    intent2.putExtra(EventUtils.CAR_BASIC_DATA, 0);
                                    KeleosCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                                } else {
                                    Intent intent3 = new Intent(EventUtils.CAN_BASIC_EVT);
                                    intent3.putExtra(EventUtils.CAR_BASIC_DATA, 16);
                                    KeleosCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                                }
                                byte b3 = bydata[7];
                                byte b4 = bydata[7];
                                byte b5 = bydata[7];
                                byte b6 = bydata[8];
                                byte b7 = bydata[8];
                                if ((bydata[8] & 32) > 0) {
                                    Intent intent4 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent4.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 128);
                                    KeleosCan.this.mContext.sendBroadcastAsUser(intent4, UserHandle.ALL);
                                } else {
                                    Intent intent5 = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                                    intent5.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
                                    KeleosCan.this.mContext.sendBroadcastAsUser(intent5, UserHandle.ALL);
                                }
                                byte b8 = bydata[8];
                                byte b9 = bydata[8];
                                byte b10 = bydata[8];
                                byte b11 = bydata[8];
                                byte b12 = bydata[8];
                            }
                            if (bydata[3] == 2) {
                                KeleosCan.this.iCarSpeed = (int) (((double) (((bydata[15] & 255) * 256) + (bydata[16] & 255))) * 0.01d);
                            }
                            if (bydata[3] == 3) {
                                KeleosCan.this.byEngineSpeedH = bydata[4];
                                KeleosCan.this.byEngineSpeedL = bydata[5];
                            }
                            byte[] bArr = {(byte) KeleosCan.this.iCarSpeed, KeleosCan.this.byEngineSpeedH, KeleosCan.this.byEngineSpeedL};
                            Intent intent6 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent6.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent6, UserHandle.ALL);
                        }

                        public void OnHandleCanSOSCmd(byte[] bydata) {
                            if (bydata[3] == 1) {
                                try {
                                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                        return;
                                    }
                                    BaseCan.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), false);
                                    Log.i(KeleosCan.TAG, "--->>> 进入SOS");
                                    return;
                                } catch (Exception e) {
                                    Log.e(KeleosCan.TAG, "startConnectService error " + e.toString());
                                    return;
                                }
                            }
                            if (bydata[3] == 0) {
                                try {
                                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                        return;
                                    }
                                    BaseCan.mApp.getEvtService().sendMode(BaseCan.mApp.getEvtService().getValidMode(), false);
                                    Log.i(KeleosCan.TAG, "--->>> 退出SOS");
                                } catch (Exception e2) {
                                    Log.e(KeleosCan.TAG, "startConnectService error " + e2.toString());
                                }
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                if (bydata[3] != 0) {
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                    BaseCan.receive_can_key_time = 0;
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(KeleosCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
                                    BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                }
                                if (KeleosCan.this.mCustomerType != 20) {
                                    BaseCan.receive_can_key_time = 0;
                                    if (BaseCan.iCAN_RECE_BUTTON_FLAG == 1) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        if (BaseCan.iCanCar_button <= 255) {
                                            if (BaseCan.iCanCar_button == 3 || BaseCan.iCanCar_button == 4) {
                                                if (BaseCan.iCanCar_button == 3) {
                                                    BaseCan.g_byKeyVal = 3;
                                                } else if (BaseCan.iCanCar_button == 4) {
                                                    BaseCan.g_byKeyVal = 2;
                                                }
                                            } else {
                                                BaseCan.iCAN_RECE_BUTTON_FLAG = 1;
                                            }
                                        }
                                    }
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
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 9) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                        BaseCan.g_byKeyVal = 22;
                                                    } else if (BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 23;
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            try {
                                                if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() != 6 && BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 22;
                                                    }
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 116;
                                        } else if (BaseCan.iCanCar_button == 19) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 20) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 21) {
                                            BaseCan.g_byKeyVal = 9;
                                        } else if (BaseCan.iCanCar_button == 22) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 23) {
                                            BaseCan.g_byKeyVal = 17;
                                        }
                                        if (KeleosCan.this.mCustomerType == 20) {
                                            if (BaseCan.iCanCar_button == 3) {
                                                BaseCan.g_byKeyVal = 3;
                                            } else if (BaseCan.iCanCar_button == 4) {
                                                BaseCan.g_byKeyVal = 2;
                                            }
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
                                } else if (BaseCan.iCanCar_button == 7) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 17;
                                    }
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
                                } else if (BaseCan.iCanCar_button == 22) {
                                    if (BaseCan.receive_can_key_time == 3) {
                                        BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                        BaseCan.g_byKeyVal = 6;
                                    }
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(KeleosCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                KeleosCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if (KeleosCan.this.bYouTai) {
                                if ((bydata[3] & 128) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                            } else {
                                if ((bydata[3] & 128) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorFRightOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorFRightOn = false;
                                }
                                if ((bydata[3] & 64) > 0) {
                                    KeleosCan.m_stBasicInfo.bDoorFLeftOn = true;
                                } else {
                                    KeleosCan.m_stBasicInfo.bDoorFLeftOn = false;
                                }
                            }
                            if ((bydata[3] & 32) > 0) {
                                KeleosCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                KeleosCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                KeleosCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (KeleosCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (KeleosCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (KeleosCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (KeleosCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (KeleosCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (KeleosCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if (BaseCan.mbyDoorDataOld != BaseCan.mbyDoorData) {
                                BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                                Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                                intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                                KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            Intent intent2 = new Intent("OutSideTemp");
                            intent2.putExtra("outside", bydata);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            int i = (bydata[4] & 255) - 40;
                            Intent intent3 = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                            intent3.putExtra("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA", i);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent3, UserHandle.ALL);
                        }

                        public void OnHandleKeleCanWheelTrackCmd(byte[] bydata) {
                            boolean z = (bydata[3] & 128) <= 0;
                            BaseCan.m_iWheelTrackData = (bydata[4] & 255) | (((bydata[3] & 127) << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData;
                            int iBIT_ON = BaseCan.m_iWheelTrackData / 138;
                            if (z) {
                                iBIT_ON = BaseCan.BIT_ON(iBIT_ON, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 2047;
                            if ((BaseCan.m_iWheelTrackData & 2048) > 0) {
                                iBIT_ON = (4095 - BaseCan.m_iWheelTrackData) / 10;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(i / 10, 7);
                            }
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                            }
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stBackRadarInfo[0] = (byte) KeleosCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stBackRadarInfo[1] = (byte) KeleosCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stBackRadarInfo[2] = (byte) KeleosCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stBackRadarInfo[3] = (byte) KeleosCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = new byte[9];
                            if (KeleosCan.this.mCarType == 172 || KeleosCan.this.mCarType == 173) {
                                bArr[0] = 1;
                                bArr[1] = 0;
                                bArr[2] = 0;
                                bArr[3] = 0;
                                bArr[4] = 0;
                                bArr[5] = BaseCan.m_stBackRadarInfo[0];
                                bArr[6] = BaseCan.m_stBackRadarInfo[1];
                                bArr[7] = BaseCan.m_stBackRadarInfo[2];
                                bArr[8] = BaseCan.m_stBackRadarInfo[3];
                            } else {
                                if ((bydata[7] & 128) > 0) {
                                    KeleosCan.m_stBasicInfo.bRadarShowOn = 1;
                                } else {
                                    KeleosCan.m_stBasicInfo.bRadarShowOn = 0;
                                }
                                if ((bydata[7] & 64) > 0) {
                                    KeleosCan.m_stBasicInfo.bRadarDistanceFar = 1;
                                } else {
                                    KeleosCan.m_stBasicInfo.bRadarDistanceFar = 0;
                                }
                                KeleosCan.m_stBasicInfo.byRadarVolVal = bydata[7] & 7;
                                bArr[0] = 1;
                                bArr[1] = BaseCan.m_stHeadRadarInfo[0];
                                bArr[2] = BaseCan.m_stHeadRadarInfo[1];
                                bArr[3] = BaseCan.m_stHeadRadarInfo[2];
                                bArr[4] = BaseCan.m_stHeadRadarInfo[3];
                                bArr[5] = BaseCan.m_stBackRadarInfo[0];
                                bArr[6] = BaseCan.m_stBackRadarInfo[1];
                                bArr[7] = BaseCan.m_stBackRadarInfo[2];
                                bArr[8] = BaseCan.m_stBackRadarInfo[3];
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                    Log.i(KeleosCan.TAG, "OnHandleCanBackRadarInfoCmd: mbyData" + EventUtils.bytesToHexString(bArr));
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            if (bydata[3] >= 0 && bydata[3] <= 4) {
                                BaseCan.m_stHeadRadarInfo[0] = (byte) KeleosCan.this.iRadarArray[bydata[3]];
                            }
                            if (bydata[4] >= 0 && bydata[4] <= 4) {
                                BaseCan.m_stHeadRadarInfo[1] = (byte) KeleosCan.this.iRadarArray[bydata[4]];
                            }
                            if (bydata[5] >= 0 && bydata[5] <= 4) {
                                BaseCan.m_stHeadRadarInfo[2] = (byte) KeleosCan.this.iRadarArray[bydata[5]];
                            }
                            if (bydata[6] >= 0 && bydata[6] <= 4) {
                                BaseCan.m_stHeadRadarInfo[3] = (byte) KeleosCan.this.iRadarArray[bydata[6]];
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3]};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(BaseCan.mApp.getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanAirCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "******OnHandleCanAirCmd*****: " + EventUtils.bytesToHexString(bydata));
                            boolean z = false;
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.this.mCarAirState.bAirOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bAirOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                KeleosCan.this.mCarAirState.bAcOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bAcOn = false;
                            }
                            if (KeleosCan.this.mCustomerType != 20) {
                                int i = (bydata[3] & 48) >> 4;
                                if (i != 0 && i == 1) {
                                    KeleosCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    KeleosCan.this.mCarAirState.bOutCircleOn = false;
                                }
                            } else if ((bydata[3] & 32) > 0) {
                                KeleosCan.this.mCarAirState.bOutCircleOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bOutCircleOn = false;
                            }
                            if (KeleosCan.this.mAirSupplierID == 1 && (KeleosCan.this.mCarType == 102 || KeleosCan.this.mCarType == 101)) {
                                if ((bydata[3] & 16) > 0) {
                                    KeleosCan.this.mCarAirState.bOutCircleOn = true;
                                } else {
                                    KeleosCan.this.mCarAirState.bOutCircleOn = false;
                                }
                            }
                            if ((bydata[3] & 16) > 0) {
                                KeleosCan.this.mCarAirState.bBigAutoOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bBigAutoOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                KeleosCan.this.mCarAirState.bSmallAutoOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bSmallAutoOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                KeleosCan.this.mCarAirState.bDualOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bDualOn = false;
                            }
                            if ((bydata[3] & 2) > 0) {
                                KeleosCan.this.mCarAirState.bRearOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bRearOn = false;
                            }
                            if ((bydata[3] & 1) > 0) {
                                KeleosCan.this.mCarAirState.bMaxFrontOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bMaxFrontOn = false;
                            }
                            if ((bydata[4] & 1) > 0) {
                                KeleosCan.this.mCarAirState.bFunDirectHead = true;
                            } else {
                                KeleosCan.this.mCarAirState.bFunDirectHead = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                KeleosCan.this.mCarAirState.bFunDirectLevel = true;
                            } else {
                                KeleosCan.this.mCarAirState.bFunDirectLevel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                KeleosCan.this.mCarAirState.bFunDirectFoot = true;
                            } else {
                                KeleosCan.this.mCarAirState.bFunDirectFoot = false;
                            }
                            KeleosCan.this.mCarAirState.byMaxFunStrengthStall = 8;
                            KeleosCan.this.mCarAirState.byFunStrength = bydata[5] & 15;
                            if (KeleosCan.this.mCarAirState.byFunStrength > 0) {
                                KeleosCan.this.mCarAirState.bAirOn = true;
                            } else {
                                KeleosCan.this.mCarAirState.bAirOn = false;
                            }
                            setCarAirTemp(bydata[6] & 255, bydata[7] & 255);
                            int i2 = (bydata[8] & 192) >> 6;
                            if (i2 == 0) {
                                KeleosCan.this.mCarAirState.bAjustAirSoft = true;
                                KeleosCan.this.mCarAirState.bAjustAirFast = false;
                            } else if (i2 == 2) {
                                KeleosCan.this.mCarAirState.bAjustAirSoft = false;
                                KeleosCan.this.mCarAirState.bAjustAirFast = true;
                            } else {
                                KeleosCan.this.mCarAirState.bAjustAirSoft = false;
                                KeleosCan.this.mCarAirState.bAjustAirFast = false;
                            }
                            if ((bydata[8] & 32) > 0) {
                                KeleosCan.this.mCarAirState.bAjustAirAutoInOut = true;
                            } else {
                                KeleosCan.this.mCarAirState.bAjustAirAutoInOut = false;
                            }
                            if (!KeleosCan.this.mCarAirState.bAirOn) {
                                KeleosCan.this.mCarAirState.m_byRighTemp = "";
                                KeleosCan.this.mCarAirState.m_byLeftTemp = "";
                            }
                            ArrayCopyUtil.arraycopy(bydata, 0, KeleosCan.this.mCarAirState.mAirData, 0, 9);
                            boolean z2 = false;
                            for (int i3 = 0; i3 < 8; i3++) {
                                if (bydata[i3] != KeleosCan.mAirDataold[i3]) {
                                    z2 = true;
                                }
                                KeleosCan.mAirDataold[i3] = bydata[i3];
                            }
                            if (BaseCan.bFirstRecAir) {
                                BaseCan.bFirstRecAir = false;
                            } else {
                                z = z2;
                            }
                            Log.i(KeleosCan.TAG, "******brefreshUI*****: " + z);
                            KeleosCan.this.mHandler.sendEmptyMessage(4096);
                            Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                            intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, KeleosCan.this.mCarAirState);
                            if (BaseCan.mApp != null) {
                                BaseCan.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:11:0x0049  */
                        public void setCarAirTemp(int iLeft, int iRight) {
                            String strLoadTempText;
                            String string = "";
                            if (iLeft == 0) {
                                strLoadTempText = "";
                            } else if (iLeft == 254) {
                                strLoadTempText = KeleosCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (iLeft == 255) {
                                strLoadTempText = KeleosCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (iLeft < 1 || iLeft > 254) {
                                strLoadTempText = "";
                            } else {
                                strLoadTempText = (((double) iLeft) * 0.5d) + "°C";
                            }
                            if (BaseCan.mApp != null) {
                                strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), strLoadTempText, KeleosCan.this.mbTmpUnitC);
                            }
                            KeleosCan.this.mCarAirState.m_byLeftTemp = strLoadTempText;
                            if (iRight != 0) {
                                if (iRight == 254) {
                                    string = KeleosCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (iRight == 255) {
                                    string = KeleosCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (iRight >= 1 && iRight <= 254) {
                                    string = (((double) iRight) * 0.5d) + "°C";
                                }
                            }
                            String strLoadTempText2 = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), string, KeleosCan.this.mbTmpUnitC);
                            if (KeleosCan.this.mLogoType != 171) {
                                strLoadTempText = strLoadTempText2;
                            }
                            KeleosCan.this.mCarAirState.m_byRighTemp = strLoadTempText;
                        }

                        public void OnHandleCanTurnLightCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanTurnLightCmd: " + EventUtils.bytesToHexString(bydata));
                            Log.i(KeleosCan.TAG, "TurnLight Type: " + ((int) bydata[3]));
                            if ((bydata[3] & 128) > 0) {
                                Log.i(KeleosCan.TAG, "TurnLight Right On: ");
                            } else {
                                Log.i(KeleosCan.TAG, "TurnLight Right Off: ");
                            }
                            Intent intent = new Intent(EventUtils.CAR_RIGHT_SIGH_EVT);
                            intent.putExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, (int) bydata[3]);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] lpCmdData) {
                            Log.i(KeleosCan.TAG, "OnHandleCanCarSpeedInfoCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            KeleosCan keleosCan = KeleosCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = KeleosCan.m_stBasicInfo;
                            int i = (((lpCmdData[4] & 255) * 256) + (lpCmdData[3] & 255)) / 16;
                            stbasicinfo.iSpeedVal = i;
                            keleosCan.iCarSpeed = i;
                            byte[] bArr = {(byte) KeleosCan.this.iCarSpeed, KeleosCan.this.byEngineSpeedH, KeleosCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanCarEngineSpeedCmd: " + EventUtils.bytesToHexString(bydata));
                            KeleosCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            KeleosCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) KeleosCan.this.iCarSpeed, bydata[4], bydata[3]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanTripInfoCmd(byte[] bydata) {
                            if (bydata[2] < 7) {
                                return;
                            }
                            KeleosCan.m_stBasicInfo.m_iAverageSpeed = ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[4] & 255);
                            KeleosCan.m_stBasicInfo.m_iElapsedTime = ((bydata[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[6] & 255);
                            KeleosCan.m_stBasicInfo.m_iCrusingRange = ((bydata[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[8] & 255);
                            KeleosCan.m_stBasicInfo.m_byUnitType = bydata[9];
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCurrentTripInfoCmd(byte[] bydata) {
                            KeleosCan.m_stBasicInfo.m_byInstantFuelUnit = bydata[3];
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            KeleosCan.m_stBasicInfo.m_iInstantfuel = (bydata[5] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHistoryTripInfoCmd(byte[] bydata) {
                            KeleosCan.m_stBasicInfo.m_byHistoryFuelUnit = bydata[3];
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[0] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[1] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[2] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[3] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[4] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            KeleosCan.m_stBasicInfo.m_iHistoryFuelarray[5] = (bydata[15] & 255) | ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPastFifteenHistoryTripInfoCmd(byte[] bydata) {
                            KeleosCan.m_stBasicInfo.m_byMinFuelUnit = bydata[3];
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[1] = ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[2] = ((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[7] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[3] = ((bydata[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[9] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[4] = ((bydata[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[11] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[5] = ((bydata[12] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[13] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[6] = ((bydata[14] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[15] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[7] = ((bydata[16] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[17] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[8] = ((bydata[18] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[19] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[9] = ((bydata[20] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[21] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[10] = ((bydata[22] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[23] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[11] = ((bydata[24] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[25] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[12] = ((bydata[26] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[27] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[13] = ((bydata[28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[29] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[14] = ((bydata[30] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[31] & 255);
                            KeleosCan.m_stBasicInfo.m_iMinFuelarray[15] = (bydata[33] & 255) | ((bydata[32] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanTpmsInfoCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.m_bHaveTPMS = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.m_bHaveTPMS = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                KeleosCan.m_stBasicInfo.m_bTPMSShowStyle = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.m_bTPMSShowStyle = 0;
                            }
                            if ((bydata[3] & 32) > 0) {
                                KeleosCan.m_stBasicInfo.m_bSpareHaveTPMS = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.m_bSpareHaveTPMS = 0;
                            }
                            KeleosCan.m_stBasicInfo.m_byTPMSUnit = 3 & bydata[3];
                            KeleosCan.m_stBasicInfo.m_byFLTmpsData = bydata[4] & 255;
                            KeleosCan.m_stBasicInfo.m_byFRTmpsData = bydata[5] & 255;
                            KeleosCan.m_stBasicInfo.m_byRLTmpsData = bydata[6] & 255;
                            KeleosCan.m_stBasicInfo.m_byRRTmpsData = bydata[7] & 255;
                            KeleosCan.m_stBasicInfo.m_bySpareTmpsData = bydata[8] & 255;
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanVehicleControlSetCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanVehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bDatimeRunninglights = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bDatimeRunninglights = 0;
                            }
                            KeleosCan.m_stBasicInfo.byHeadLampsOnSensitivity = (bydata[3] & 112) >> 4;
                            KeleosCan.m_stBasicInfo.bySetCarlightofftime = (bydata[3] & 12) >> 2;
                            KeleosCan.m_stBasicInfo.byHeadlampsAutotimer = bydata[3] & 3;
                            if ((bydata[4] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bAutoLockbySpeed = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bAutoLockbySpeed = 0;
                            }
                            if ((bydata[4] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bAutoLockbyshiftFromP = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bAutoLockbyshiftFromP = 0;
                            }
                            if ((bydata[4] & 32) > 0) {
                                KeleosCan.m_stBasicInfo.bAutoLockbyshiftToP = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bAutoLockbyshiftToP = 0;
                            }
                            if ((bydata[4] & 16) > 0) {
                                KeleosCan.m_stBasicInfo.bRemotepressUnlock = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bRemotepressUnlock = 0;
                            }
                            KeleosCan.m_stBasicInfo.byLockUnlockFeekBackTone = bydata[4] & 7;
                            if ((bydata[5] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bKeyPressUnlock = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bKeyPressUnlock = 0;
                            }
                            if ((bydata[5] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bDriverDoorUnLock = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bDriverDoorUnLock = 0;
                            }
                            if ((bydata[5] & 32) > 0) {
                                KeleosCan.m_stBasicInfo.bZhiNengDoorLock = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bZhiNengDoorLock = 0;
                            }
                            if ((bydata[5] & 16) > 0) {
                                KeleosCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bZhiNengLockOnKeyRun = 0;
                            }
                            if ((bydata[5] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bLockUnlockFeekBackByLights = 0;
                            }
                            if ((bydata[6] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bAcAutoShift = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bAcAutoShift = 0;
                            }
                            if ((bydata[6] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bIntOutAUTOshift = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.bIntOutAUTOshift = 0;
                            }
                            KeleosCan.m_stBasicInfo.byAutoRelockTimer = bydata[6] & 3;
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanHybridIndicateCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanHybridIndicateCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bHyBridOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bHyBridOn = false;
                            }
                            KeleosCan.m_stBasicInfo.byFunbattery = (byte) (bydata[3] & 7);
                            if ((bydata[4] & 1) > 0) {
                                KeleosCan.m_stBasicInfo.bDevicebattery = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bDevicebattery = false;
                            }
                            if ((bydata[4] & 2) > 0) {
                                KeleosCan.m_stBasicInfo.bDevicewheel = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bDevicewheel = false;
                            }
                            if ((bydata[4] & 4) > 0) {
                                KeleosCan.m_stBasicInfo.bEnginemotor = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bEnginemotor = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bEnginewheels = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bEnginewheels = false;
                            }
                            if ((bydata[4] & 16) > 0) {
                                KeleosCan.m_stBasicInfo.bBatterymotor = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bBatterymotor = false;
                            }
                            Log.i(KeleosCan.TAG, "bEnginewheels: " + KeleosCan.m_stBasicInfo.bEnginewheels);
                            Log.i(KeleosCan.TAG, "bEnginemotor: " + KeleosCan.m_stBasicInfo.bEnginemotor);
                            Log.i(KeleosCan.TAG, "bDevicewheel: " + KeleosCan.m_stBasicInfo.bDevicewheel);
                            Log.i(KeleosCan.TAG, "bDevicebattery: " + KeleosCan.m_stBasicInfo.bDevicebattery);
                            Log.i(KeleosCan.TAG, "byFunbattery: " + ((int) KeleosCan.m_stBasicInfo.byFunbattery));
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPInfoCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanPwrAMPInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            KeleosCan.m_stBasicInfo.iFADVol = (bydata[3] & 240) >> 4;
                            KeleosCan.m_stBasicInfo.iBALVol = bydata[3] & 15;
                            KeleosCan.m_stBasicInfo.iBassVol = (bydata[4] & 240) >> 4;
                            KeleosCan.m_stBasicInfo.iTrebleVol = bydata[4] & 15;
                            KeleosCan.m_stBasicInfo.iMiddleVol = (bydata[5] & 240) >> 4;
                            KeleosCan.m_stBasicInfo.byASLVal = bydata[5] & 15;
                            Log.i(KeleosCan.TAG, "byASLVal: " + KeleosCan.m_stBasicInfo.byASLVal);
                            Log.i(KeleosCan.TAG, "bydata[5]: " + ((int) bydata[5]));
                            KeleosCan.m_stBasicInfo.iMainVol = bydata[6];
                            KeleosCan.m_stBasicInfo.byLoopbacksoundVal = bydata[7];
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanPwrAMPSysInfoCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanPwrAMPSysInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 1) > 0) {
                                KeleosCan.m_stBasicInfo.byOriginalAMPNode = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byOriginalAMPNode = 0;
                            }
                            if ((bydata[3] & 2) > 0) {
                                KeleosCan.m_stBasicInfo.byBackseatNode = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byBackseatNode = 0;
                            }
                            if ((bydata[3] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.byAMPPwrOnoff = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byAMPPwrOnoff = 0;
                            }
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.byMuteOn = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byMuteOn = 0;
                            }
                            if ((bydata[3] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.byCarFullSwitch = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byCarFullSwitch = 0;
                            }
                            if ((bydata[3] & 4) > 0) {
                                KeleosCan.m_stBasicInfo.byCarFullCamaraNode = 1;
                            } else {
                                KeleosCan.m_stBasicInfo.byCarFullCamaraNode = 0;
                            }
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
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

                        public void OnHandleCanSeatHotCmd(byte[] bydata) {
                            KeleosCan.this.mCarAirState.bLeftSeatHotLevel = bydata[3];
                            KeleosCan.this.mCarAirState.bRightSeatHotLevel = bydata[4];
                            KeleosCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanRWRX5VehicleControlSetCmd(byte[] bydata) {
                            Log.i(KeleosCan.TAG, "OnHandleCanRWRX5VehicleControlSetCmd: " + EventUtils.bytesToHexString(bydata));
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bFollowGohome = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bFollowGohome = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bSearchCarIndi = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bSearchCarIndi = false;
                            }
                            if ((bydata[4] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bRemoteUnlockMode = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bRemoteUnlockMode = false;
                            }
                            if ((bydata[4] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bSmartUnlockNear = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bSmartUnlockNear = false;
                            }
                            KeleosCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCan408CarStatusCmd(byte[] bydata) {
                            if ((bydata[3] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bAutomatic_wiper_after_backing_out = false;
                            }
                            if ((bydata[4] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bBackRadarSwitchOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bBackRadarSwitchOn = false;
                            }
                            KeleosCan.m_stBasicInfo.byMoodlightingValue = (byte) (((bydata[4] & 255) >> 5) & 7);
                            KeleosCan.m_stBasicInfo.byIgohomelightingValue = (byte) (((bydata[5] & 255) >> 6) & 3);
                            Log.i(KeleosCan.TAG, "m_stBasicInfo.byIgohomelightingValue: " + ((int) KeleosCan.m_stBasicInfo.byIgohomelightingValue));
                            KeleosCan.m_stBasicInfo.byWelcomelightingValue = (byte) (((bydata[5] & 255) >> 4) & 3);
                            if ((bydata[5] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bDaytimerunninglights = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bDaytimerunninglights = false;
                            }
                            KeleosCan.m_stBasicInfo.bySndSetType = (byte) (((bydata[5] & 255) >> 1) & 3);
                            Log.i(KeleosCan.TAG, "m_stBasicInfo.bySndSetType: " + ((int) KeleosCan.m_stBasicInfo.bySndSetType));
                            if ((bydata[6] & 128) > 0) {
                                KeleosCan.m_stBasicInfo.bBlindSpotDetection = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bBlindSpotDetection = false;
                            }
                            if ((bydata[6] & 64) > 0) {
                                KeleosCan.m_stBasicInfo.bEngineFunOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bEngineFunOn = false;
                            }
                            if ((bydata[6] & 32) > 0) {
                                KeleosCan.m_stBasicInfo.bWelcomeFunOn = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bWelcomeFunOn = false;
                            }
                            if ((bydata[6] & 8) > 0) {
                                KeleosCan.m_stBasicInfo.bCarDoorOpen = true;
                            } else {
                                KeleosCan.m_stBasicInfo.bCarDoorOpen = false;
                            }
                            KeleosCan.m_stBasicInfo.byLanSet = (byte) ((bydata[6] >> 0) & 15);
                            KeleosCan.m_stBasicInfo.byFuelUnitSet = (byte) (((bydata[7] & 255) >> 6) & 3);
                            if (BaseCan.mApp != null) {
                                BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", (String) null, 0);
                            }
                        }

                        public void OnHandleCanCrownCarbodyInforCmd(byte[] bydata) {
                            byte b = bydata[3];
                            if (b != 2) {
                                if (b != 3) {
                                    return;
                                }
                                KeleosCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                                KeleosCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                                byte[] bArr = {(byte) KeleosCan.this.iCarSpeed, KeleosCan.this.byEngineSpeedH, KeleosCan.this.byEngineSpeedL};
                                Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                                intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                                KeleosCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                                return;
                            }
                            KeleosCan keleosCan = KeleosCan.this;
                            com.szchoiceway.canbus.FengTian.stBasicInfo stbasicinfo = KeleosCan.m_stBasicInfo;
                            int i = (((bydata[15] & 255) * 256) + (bydata[16] & 255)) / 100;
                            stbasicinfo.iSpeedVal = i;
                            keleosCan.iCarSpeed = i;
                            byte[] bArr2 = {(byte) KeleosCan.this.iCarSpeed, KeleosCan.this.byEngineSpeedH, KeleosCan.this.byEngineSpeedL};
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr2);
                            KeleosCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void sendSysRTCTimerToRWRX5Can() {
        byte[] bArr = {-58, 5, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        bArr[2] = (byte) (i <= 2000 ? 0 : i - 2000);
        bArr[3] = (byte) (i2 + 1);
        bArr[4] = (byte) i3;
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static com.szchoiceway.canbus.FengTian.stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bydata) {
        String string;
        String string2;
        boolean z;
        if (bydata == null) {
            return;
        }
        Log.i(TAG, "refreshCamryAirInfor: " + EventUtils.bytesToHexString(bydata));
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
        if (this.mCarType == 8300 || this.mCarType == 8400 || this.mCarType == 84 || this.mCarType == 85) {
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
        if (i5 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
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
        int i7 = bydata[3] & 3;
        this.mCarAirState.bLeftSeatHotLevel = i7;
        byte b = bydata[3];
        this.mCarAirState.bRightSeatHotLevel = i7;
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
        if (this.mAirSupplierID == 5) {
            if ((bydata[3] & 4) > 0) {
                this.mCarAirState.bRearLock = true;
            } else {
                this.mCarAirState.bRearLock = false;
            }
        } else if ((bydata[5] & 8) > 0) {
            this.mCarAirState.bRearLock = true;
        } else {
            this.mCarAirState.bRearLock = false;
        }
        if (this.mAirSupplierID == 5) {
            if ((bydata[4] & 4) > 0) {
                z = true;
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
                z = true;
            }
        } else if (this.mCarType == 78 || this.mCarType == 79 || this.mCarType == 53 || this.mCarType == 54) {
            if ((bydata[4] & 4) > 0) {
                z = true;
                this.mCarAirState.bDualOn = true;
            } else {
                z = true;
                this.mCarAirState.bDualOn = false;
            }
        } else if (this.mCarType == 21 || this.mCarType == 23 || this.mCarType == 103 || this.mCarType == 104 || this.mCarType == 101 || this.mCarType == 102) {
            if ((bydata[4] & 4) > 0) {
                z = true;
                this.mCarAirState.bDualOn = true;
            } else {
                this.mCarAirState.bDualOn = false;
                z = true;
            }
        } else if ((bydata[4] & 4) > 0) {
            z = true;
            this.mCarAirState.bDualOn = true;
        } else {
            this.mCarAirState.bDualOn = false;
            z = true;
        }
        if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bAcMax = z;
        } else {
            this.mCarAirState.bAcMax = false;
        }
        if (this.mAirSupplierID != 5) {
            if ((bydata[5] & 4) > 0) {
                this.mCarAirState.bHuaFenOn = z;
            } else {
                this.mCarAirState.bHuaFenOn = false;
            }
        } else if ((bydata[4] & 16) > 0) {
            this.mCarAirState.bHuaFenOn = z;
        } else {
            this.mCarAirState.bHuaFenOn = false;
        }
        if (this.mAirSupplierID == 5 || this.mCarType == 103 || this.mCarType == 104) {
            if ((bydata[4] & 128) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if (this.mCarType == 21 || this.mCarType == 23 || this.mCarType == 84 || this.mCarType == 85) {
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        } else if ((bydata[4] & 32) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if (this.mCarType == 44 && this.mAirSupplierID != 5) {
            if ((bydata[4] & 32) > 0) {
                this.mCarAirState.bMaxFrontOn = true;
            } else {
                this.mCarAirState.bMaxFrontOn = false;
            }
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        Log.i(TAG, "GetstCarAirStruct.chkCarInnerLoop: " + (bydata[4] & 8));
        if (this.mAirSupplierID == 5) {
            if ((bydata[4] & 8) > 0) {
                this.mCarAirState.bOutCircleOn = true;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        } else {
            int i8 = bydata[5] & 3;
            if (i8 == 1) {
                this.mCarAirState.bOutCircleOn = true;
            } else if (i8 != 2 && i8 == 3) {
                this.mCarAirState.bOutCircleOn = false;
            } else {
                this.mCarAirState.bOutCircleOn = false;
            }
        }
        int i9 = (bydata[6] & 240) >> 4;
        if (i9 == 0) {
            this.mCarAirState.bFunDirectLevel_Right = false;
            this.mCarAirState.bFunDirectFoot_Right = false;
        } else if (i9 == 1) {
            this.mCarAirState.bFunDirectLevel_Right = true;
            this.mCarAirState.bFunDirectFoot_Right = false;
        } else if (i9 == 2) {
            this.mCarAirState.bFunDirectLevel_Right = true;
            this.mCarAirState.bFunDirectFoot_Right = true;
        } else if (i9 == 3) {
            this.mCarAirState.bFunDirectLevel_Right = false;
            this.mCarAirState.bFunDirectFoot_Right = true;
        } else {
            this.mCarAirState.bFunDirectLevel_Right = false;
            this.mCarAirState.bFunDirectFoot_Right = false;
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        if (mApp != null) {
            mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void OnRefreshCanAirInfo() {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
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
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnHuafen, this.mCarAirState.bHuaFenOn);
        Log.i(TAG, "mCarAirState.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        String str2 = this.mCarAirState.m_byRighTemp;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (tempView != null) {
            tempView.setText(str);
        }
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        setAirBtnColor(R.id.btnLeftSeatHot, this.mCarAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        setAirBtnColor(R.id.btnRightSeatHot, this.mCarAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnNanoe, this.mCarAirState.bNanoeOn);
        setAirBtnColor(R.id.btnSoftKeleos, this.mCarAirState.bAjustAirSoft);
        setAirBtnColor(R.id.btnFastKeleos, this.mCarAirState.bAjustAirFast);
        setAirBtnColor(R.id.btnAutoInoutKeleos, this.mCarAirState.bAjustAirAutoInOut);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    private void setAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i = 7;
            if (this.mCarType == 172 || this.mCarType == 173) {
                horizonSeekBar.setMax(8);
            } else {
                if (this.mAirSupplierID == 1 && (this.mCarType == 102 || this.mCarType == 101)) {
                    horizonSeekBar.setMax(8);
                }
                if (level >= i + 1) {
                    horizonSeekBar.setDrawText("A");
                } else {
                    horizonSeekBar.setDrawText("" + level);
                }
                horizonSeekBar.setProgress(level);
            }
            i = 8;
            if (level >= i + 1) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + level);
            }
            horizonSeekBar.setProgress(level);
        }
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

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        return languageEnv != null && languageEnv.trim().equals("zh-CN");
    }

    public void OnStartActivity() {
        EventUtils.startActivityIfNotRuning(this.mContext, "com.szchoiceway.canbus", EventUtils.KOLEOS_HI_CONSOLE_CLASS_NAME);
    }
}
