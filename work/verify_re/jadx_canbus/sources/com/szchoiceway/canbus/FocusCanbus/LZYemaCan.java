package com.szchoiceway.canbus.FocusCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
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
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class LZYemaCan extends BaseCan {
    public static final byte CAN_BACK_RADAR_INFO_CMD = 34;
    public static final byte CAN_BASIC_INFO_CMD = 36;
    public static final byte CAN_CAR_AIR_INFO_CMD = 33;
    public static final byte CAN_FRONT_RADAR_INFO_CMD = 35;
    public static final byte CAN_KEY_CMD = 32;
    public static final byte CAN_LANGUAGE_INFO_CMD = 39;
    public static final byte CAN_SPEED_INFO_CMD = 41;
    public static final byte CAN_SYNCV3_MEDIA_PLAYTIME_INFO_CMD = 82;
    public static final byte CAN_SYNCV3_MENU_INFO_CMD = 80;
    public static final byte CAN_SYNCV3_MENU_ITEM_INFO_CMD = 81;
    public static final byte CAN_SYNCV3_PHONE_CALLTIME_INFO_CMD = 83;
    public static final byte CAN_SYNC_AUDIO_SWITCH_REQUEST_CMD = 121;
    public static final byte CAN_SYNC_CONTROL_RADIO_INFO_CMD = 86;
    public static final byte CAN_SYNC_SRT_DOWN_CMD = 113;
    public static final byte CAN_SYNC_SRT_UP_CMD = 112;
    public static final byte CAN_SYNC_STATUS_CMD = 120;
    public static final byte CAN_SYNC_STR_SOFT_CMD = 114;
    public static final byte CAN_VERSION_INFO_CMD = 48;
    public static final byte CAN_WHEEL_TRACK_CMD = 53;
    private static final int EVENT_SEND_KEEPDOWN = 508;
    protected static final String TAG = "LZYemaCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTOMATIC_PARKING = 4104;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CAN_AIR_EVT = 4134;
    private static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CAN_RADAR_EVT = 4136;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CHECK_CALL_PLAY_EVT = 4149;
    private static final int WHAT_HIDE_AIR_WND = 4132;
    private static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_HIDE_RADAR_WND = 4135;
    private static final int WHAT_LOCAL_CHANGED = 4101;
    private static final int WHAT_REQUEST_VERSION_EVT = 4162;
    private static final int WHAT_REQUEST_XP_ENGINE_SPEED_EVT = 4232;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SEND_CAN_WHEEL_CHECK_EVT = 4148;
    private static final int WHAT_SHOW_WND = 4099;
    private int FWDColor;
    private int FWDlighteness;
    private int iManIconMode;
    public int[] iRadarArray3;
    private int iSpeedUnit;
    private byte[] mAutoMatpicParkingByte;
    private Handler mHandler;
    protected CanBusModule mModel;
    private int mRadioBndNum;
    private int mRadioMaxFreq;
    private int mRadioMinFreq;
    private int mRadioStepFreq;
    private boolean mVWAirkeyState;
    private VWClickEvent mVWClickEvt;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public static stFocusSetInfo m_stCarSetStatus = new stFocusSetInfo();
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public LZYemaCan(Context context) {
        super(context);
        this.mModel = new CanBusModule();
        this.mVWClickEvt = new VWClickEvent();
        this.mAutoMatpicParkingByte = null;
        this.mRadioBndNum = 0;
        this.mRadioMaxFreq = 0;
        this.mRadioMinFreq = 0;
        this.mRadioStepFreq = 0;
        this.iRadarArray3 = new int[9];
        this.FWDlighteness = 0;
        this.FWDColor = 0;
        this.iSpeedUnit = 0;
        this.iManIconMode = 0;
        this.mVWAirkeyState = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.LZYemaCan.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null) {
                        LZYemaCan.this.refreshCamryAirInfor();
                        return;
                    } else {
                        LZYemaCan.this.refreshCamryAirInfor(bArr);
                        LZYemaCan.this.refreshCamryAirInfor();
                        return;
                    }
                }
                if (i == 4099) {
                    LZYemaCan.this.showCarAirWnd();
                    return;
                }
                int i2 = 7;
                if (i == 4101) {
                    Locale locale = Locale.getDefault();
                    String language = locale.getLanguage();
                    String lowerCase = locale.getCountry().toLowerCase();
                    Log.i(LZYemaCan.TAG, "onReceive: ACTION_LOCALE_CHANGED == " + language + " | country ==  " + lowerCase);
                    if ("zh".equals(language)) {
                        i2 = 27;
                    } else if ("us".equals(lowerCase)) {
                        i2 = 3;
                    } else if ("de".equals(language)) {
                        i2 = 4;
                    } else if ("it".equals(lowerCase)) {
                        i2 = 5;
                    } else if ("fr".equals(language)) {
                        if ("fr".equals(lowerCase)) {
                            i2 = 6;
                        }
                    } else if ("es".equals(language)) {
                        i2 = "es".equals(lowerCase) ? 8 : 9;
                    } else if ("tr".equals(language)) {
                        i2 = 10;
                    } else if ("ru".equals(language)) {
                        i2 = 11;
                    } else if ("nl".equals(language)) {
                        i2 = 12;
                    } else if ("pl".equals(language)) {
                        i2 = 14;
                    } else if ("se".equals(language)) {
                        i2 = 18;
                    } else {
                        i2 = "pt".equals(language) ? 22 : 2;
                    }
                    LZYemaCan.this.sendLangugeKey(EventUtils.CARTYPE_LKSS, i2);
                    return;
                }
                if (i == LZYemaCan.WHAT_AUTOMATIC_PARKING) {
                    if (LZYemaCan.this.mAutoMatpicParkingByte != null) {
                        Intent intent = new Intent(EventUtils.CAR_AUTOMATIC_PARKING);
                        intent.putExtra(EventUtils.CAR_AUTOMATIC_PARKING_INFO, LZYemaCan.this.mAutoMatpicParkingByte);
                        LZYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_AUTOMATIC_PARKING);
                        if (LZYemaCan.this.mAutoMatpicParkingByte[4] < 2 || (LZYemaCan.this.mAutoMatpicParkingByte[3] & 1) == 0) {
                            return;
                        }
                        LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_AUTOMATIC_PARKING, 1000L);
                        return;
                    }
                    return;
                }
                if (i == LZYemaCan.WHAT_HIDE_AIR_WND) {
                    Log.i(LZYemaCan.TAG, "Hide Air Wnd");
                    return;
                }
                if (i == LZYemaCan.WHAT_CAN_AIR_EVT) {
                    if ((LZYemaCan.this.mCarAirState.mAirData[4] & 16) > 0) {
                        LZYemaCan.this.mCarAirState.bRequestShowAirInfo = true;
                        return;
                    } else {
                        LZYemaCan.this.mCarAirState.bRequestShowAirInfo = false;
                        LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_HIDE_AIR_WND, 10L);
                        return;
                    }
                }
                if (i == LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT) {
                    LZYemaCan.m_stSyncInfo.bDeviceInPlaying = false;
                    LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT);
                    LZYemaCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                    return;
                }
                if (i == LZYemaCan.WHAT_REQUEST_VERSION_EVT) {
                    LZYemaCan.this.sendVWAirKey(7);
                    LZYemaCan.this.sendQToCan((byte) 48, (byte) 1);
                    LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_REQUEST_VERSION_EVT);
                    LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_REQUEST_VERSION_EVT, 10000L);
                    return;
                }
                if (i == LZYemaCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT) {
                    LZYemaCan.this.sendQToCan((byte) 41, (byte) 2);
                    LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT);
                    LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_REQUEST_XP_ENGINE_SPEED_EVT, 800L);
                    return;
                }
                if (i == 4146) {
                    Intent intent2 = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent2.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    LZYemaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                    LZYemaCan.this.mHandler.removeMessages(4146);
                    return;
                }
                if (i != LZYemaCan.WHAT_SEND_CAN_SYS_TIME_EVT) {
                    return;
                }
                LZYemaCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                if (!LZYemaCan.this.mbTmpUnitC) {
                    LZYemaCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -96, 1});
                } else {
                    LZYemaCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -96, 0});
                }
                LZYemaCan.this.LoadCanSndSet();
                byte[] bArr2 = {-58, 2, 0, 0};
                bArr2[2] = -79;
                bArr2[3] = (byte) LZYemaCan.this.FWDlighteness;
                LZYemaCan.this.SendCmdLstToCanbus(bArr2);
                bArr2[2] = -78;
                bArr2[3] = (byte) LZYemaCan.this.FWDColor;
                LZYemaCan.this.SendCmdLstToCanbus(bArr2);
                LZYemaCan.this.sendQToCan((byte) 33, (byte) 1);
            }
        };
        initCarAirWnd();
        registerReceiver();
        startProcessCmdThread();
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_SYS_TIME_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_SEND_CAN_WHEEL_CHECK_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_XP_ENGINE_SPEED_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(WHAT_REQUEST_VERSION_EVT, 2000L);
        int[] iArr = this.iRadarArray3;
        iArr[0] = 160;
        iArr[1] = 20;
        iArr[2] = 40;
        iArr[3] = 60;
        iArr[4] = 80;
        iArr[5] = 110;
        iArr[6] = 140;
        iArr[7] = 140;
        iArr[8] = 140;
        Log.i(TAG, "***LZYemaCan****");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        unregisterReceiver();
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
        if (this.mCarType == 46 || this.mLogoType == 163) {
            this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_hi);
        } else {
            this.mCarAirView = setCarAirWnd(R.layout.activity_yema_air_low);
        }
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        int[] iArr = {R.id.btnManIcon, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnWheelHot};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub};
        for (int i = 0; i < 17; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mVWClickEvt);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mVWClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnWheelHot);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        View viewFindViewById4 = this.mCarAirView.findViewById(R.id.vwSpaceEnd);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
        }
        View viewFindViewById5 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
            viewFindViewById5.setOnTouchListener(this);
        }
    }

    class VWClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        VWClickEvent() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 0) {
                if (LZYemaCan.this.mBtnDelLongClick != null) {
                    LZYemaCan.this.mBtnDelLongClick.exitThread();
                    LZYemaCan.this.mBtnDelLongClick = null;
                }
                LZYemaCan.this.mBtnDelLongClick = new EventUtils.LongClickThread();
                LZYemaCan.this.mBtnDelLongClick.setView(v, this, this);
                LZYemaCan.this.mBtnDelLongClick.start();
                LZYemaCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
                return false;
            }
            if (LZYemaCan.this.mBtnDelLongClick != null) {
                return LZYemaCan.this.mBtnDelLongClick.dispatchTouchEvent(event);
            }
            return false;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Log.i(LZYemaCan.TAG, "v.getId()=" + v.getId());
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    LZYemaCan.this.sendVWAirKey(16);
                    break;
                case R.id.btnACMax /* -1609955063 */:
                    LZYemaCan.this.sendVWAirKey(39);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    LZYemaCan.this.sendVWAirKey(2);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    LZYemaCan.this.sendVWAirKey(35);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    if (LZYemaCan.this.mCarType != 45) {
                        LZYemaCan.this.sendVWAirKey(8);
                        break;
                    }
                    break;
                case R.id.btnFWndDefrost /* -1609954827 */:
                    LZYemaCan.this.sendVWAirKey(3);
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    LZYemaCan.this.sendVWAirKey(38);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    LZYemaCan.this.sendVWAirKey(20);
                    LZYemaCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanDown /* -1609954817 */:
                    LZYemaCan.this.sendVWAirKey(31);
                    break;
                case R.id.btnFanMid /* -1609954815 */:
                    LZYemaCan.this.sendVWAirKey(29);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    LZYemaCan.this.sendVWAirKey(21);
                    LZYemaCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    LZYemaCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    LZYemaCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnLeftSeatCold /* -1609954731 */:
                    LZYemaCan.this.sendVWAirKey(45);
                    break;
                case R.id.btnLeftSeatHot /* -1609954730 */:
                    LZYemaCan.this.sendVWAirKey(13);
                    break;
                case R.id.btnManIcon /* -1609954713 */:
                    if (LZYemaCan.this.iManIconMode == 1) {
                        LZYemaCan.this.iManIconMode = 2;
                        LZYemaCan.this.sendVWAirKey(31);
                    } else if (LZYemaCan.this.iManIconMode == 2) {
                        LZYemaCan.this.iManIconMode = 0;
                        LZYemaCan.this.sendVWAirKey(3);
                    } else {
                        LZYemaCan.this.iManIconMode = 1;
                        LZYemaCan.this.sendVWAirKey(29);
                    }
                    break;
                case R.id.btnPower /* -1609954624 */:
                    LZYemaCan.this.sendVWAirKey(1);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    LZYemaCan.this.sendVWAirKey(4);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    if (LZYemaCan.this.mCarType == 45) {
                        LZYemaCan.this.sendVWAirKey(9);
                    } else {
                        LZYemaCan.this.sendVWAirKey(11);
                    }
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    if (LZYemaCan.this.mCarType == 45) {
                        LZYemaCan.this.sendVWAirKey(10);
                    } else {
                        LZYemaCan.this.sendVWAirKey(12);
                    }
                    break;
                case R.id.btnRightSeatCold /* -1609954470 */:
                    LZYemaCan.this.sendVWAirKey(46);
                    break;
                case R.id.btnRightSeatHot /* -1609954469 */:
                    LZYemaCan.this.sendVWAirKey(14);
                    break;
                case R.id.btnWheelHot /* -1609954376 */:
                    LZYemaCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 41});
                    SystemClock.sleep(10L);
                    LZYemaCan.this.SendCmdLstToCanbus(new byte[]{-58, 2, -84, 0});
                    break;
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            switch (v.getId()) {
                case R.id.btnFanAdd /* -1609954818 */:
                    LZYemaCan.this.sendVWAirKey(20);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    LZYemaCan.this.sendVWAirKey(21);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    LZYemaCan.this.sendVWAirKey(9);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    LZYemaCan.this.sendVWAirKey(10);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    LZYemaCan.this.sendVWAirKey(11);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    LZYemaCan.this.sendVWAirKey(12);
                    break;
            }
            return false;
        }
    }

    void sendVWAirKey(int key) {
        Log.i(TAG, "sendVWAirKey == " + key);
        sendYemaAirKey(key);
    }

    public void sendYemaAirKey(int key) {
        byte[] bArr = new byte[8];
        bArr[0] = 48;
        bArr[1] = 51;
        bArr[2] = 5;
        bArr[3] = (byte) (key & 255);
        bArr[4] = (byte) (this.mVWAirkeyState ? 34 : EventUtils.CARTYPE_XIANDAI_IX45_HI);
        bArr[5] = 0;
        if (this.mCarType == 46) {
            if (this.bYouTai) {
                bArr[6] = 19;
            } else {
                bArr[6] = 18;
            }
        } else if (this.bYouTai) {
            bArr[6] = 20;
        } else {
            bArr[6] = 17;
        }
        bArr[7] = -86;
        this.mVWAirkeyState = !this.mVWAirkeyState;
        try {
            if (mApp != null && mApp.getEvtService() != null) {
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
                SystemClock.sleep(50L);
                mApp.getEvtService().sendCanbusData(bArr);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "sendYemaAirKey: " + EventUtils.bytesToHexString(bArr));
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intentFilter.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(EventUtils.MCU_CAR_CANBUS_AIR_INFO);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class CanBusModule extends BroadcastReceiver {
        public CanBusModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(LZYemaCan.TAG, "onReceive WHAT_SHOW_WND");
                LZYemaCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT") || action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                LZYemaCan.this.mHandler.sendEmptyMessage(4101);
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_CANBUS_AIR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    LZYemaCan.this.mHandler.sendMessage(LZYemaCan.this.mHandler.obtainMessage(4096, byteArrayExtra));
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                LZYemaCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                LZYemaCan.this.mHandler.sendEmptyMessage(4102);
            }
        }
    }

    void sendLangugeKey(int key, int key1) {
        byte[] bArr = {-58, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) key1;
        SendCmdLstToCanbus(bArr);
    }

    public void sendSysRTCTimerToCan() {
        byte[] bArr = {-119, 2, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = (byte) calendar.get(11);
        bArr[3] = (byte) calendar.get(12);
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendSysRTCTimerToCan ******");
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public static stSyncInfo GetstSyncInfo() {
        return m_stSyncInfo;
    }

    public static stSyncV3MenuInfo GetstSyncV3MenuInfo() {
        return m_stSyncV3MenuInfo;
    }

    public static stSyncV3MenuItemInfo GetstSyncV3MenuItemInfo() {
        return m_stSyncV3MenuItemInfo;
    }

    public static stSyncV3MediaPlayTimeInfo GetstSyncV3MediaPlayTimeInfo() {
        return m_stSyncV3MediaPlayTimeInfo;
    }

    public static stSyncV3PhoneCallInfo GetstSyncV3PhoneCallInfo() {
        return m_stSyncV3PhoneCallInfo;
    }

    public static stBasicInfo GetstBasicInfoInfo() {
        return m_stBasicInfo;
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.LZYemaCan.2
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    LZYemaCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.LZYemaCan.2.1
                        public int BIT_OFF(int val, int pos) {
                            return val & (~(1 << pos));
                        }

                        public int BIT_ON(int val, int pos) {
                            return val | (1 << pos);
                        }

                        public int read_bit(int Data, int pos) {
                            int i = 1 << pos;
                            return (Data & i) == i ? 1 : 0;
                        }

                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                LZYemaCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            LZYemaCan.this.SendAck();
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(LZYemaCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 39) {
                                OnHandleCanLanguageInfoCmd(bydata);
                                return;
                            }
                            if (b == 41) {
                                OnHandleCanCarEngineSpeedInfoXPCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 53) {
                                OnHandleCanWheelTrackCmd(bydata);
                                return;
                            }
                            if (b == 86) {
                                OnHandleCanSyncControlRadioInfoCmd(bydata);
                                return;
                            }
                            if (b == 120) {
                                OnHandleCanSyncStatus(bydata);
                                return;
                            }
                            if (b != 121) {
                                switch (b) {
                                    case 32:
                                        OnHandleCanKeyCmd(bydata);
                                        break;
                                    case 33:
                                        OnHandleCanCarAirInfoCmd(bydata);
                                        break;
                                    case 34:
                                        OnHandleCanBackRadarInfoCmd(bydata);
                                        break;
                                    case 35:
                                        OnHandleCanFrontRadarInfoCmd(bydata);
                                        break;
                                    case 36:
                                        OnHandleCanBasicStatusCmd(bydata);
                                        break;
                                    default:
                                        switch (b) {
                                            case 80:
                                                OnHandleCanSync_V3MenuInfo(bydata);
                                                break;
                                            case 81:
                                                OnHandleCanSync_V3MenuItemInfo(bydata);
                                                break;
                                            case 82:
                                                OnHandleCanSync_V3CurrMediaPlayTimeInfo(bydata);
                                                break;
                                            case 83:
                                                OnHandleCanSync_V3CurrPhoneCallTimeInfo(bydata);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 112:
                                                        OnHandleCanSyncSrtUp(bydata);
                                                        break;
                                                    case 113:
                                                        OnHandleCanSyncSrtDown(bydata);
                                                        break;
                                                    case 114:
                                                        OnHandleCanSyncStrShort(bydata);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                return;
                            }
                            OnHandleCanAutoParkingassistSysStatus(bydata);
                        }

                        public void OnHandleCanLanguageInfoCmd(byte[] bydata) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanLanguageInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            LZYemaCan.m_stBasicInfo.bLanguage = bydata[3] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanCarEngineSpeedInfoXPCmd(byte[] bydata) {
                            String str;
                            if (bydata == null) {
                                return;
                            }
                            if (bydata[3] == 1) {
                                int i = bydata[6] & 255;
                                if ((i & 128) > 0) {
                                    str = (i - 255) + "℃";
                                } else {
                                    str = i + "℃";
                                }
                                String strLoadTempText = EventUtils.LoadTempText(LZYemaCan.this.mContext, str, LZYemaCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                LZYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            if (bydata[3] != 2 || bydata.length < 11) {
                                return;
                            }
                            LZYemaCan.this.iSpeedUnit = bydata[4] & 1;
                            LZYemaCan.this.iCarSpeed = (((bydata[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bydata[5] & 255)) / 100;
                            LZYemaCan.this.byEngineSpeedH = (byte) (bydata[8] & 255);
                            LZYemaCan.this.byEngineSpeedL = (byte) (bydata[7] & 255);
                            if (LZYemaCan.this.iSpeedUnit == 1) {
                                LZYemaCan.this.iCarSpeed = (int) (((double) LZYemaCan.this.iCarSpeed) / 0.62d);
                            }
                            byte[] bArr = {(byte) LZYemaCan.this.iCarSpeed, LZYemaCan.this.byEngineSpeedH, LZYemaCan.this.byEngineSpeedL};
                            Intent intent2 = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent2.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            LZYemaCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                        }

                        public void OnHandleCanSyncControlRadioInfoCmd(byte[] bydata) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanSyncControlRadioInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            byte b = bydata[3];
                            if (b != 32) {
                                if (b == 34) {
                                    int i = bydata[4] & 255;
                                    if (BaseCan.mApp.getEvtService() != null) {
                                        try {
                                            BaseCan.mApp.getEvtService().sendRadioKey(i);
                                            return;
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (b != 35) {
                                    return;
                                }
                                int i2 = bydata[4] & 255;
                                if (BaseCan.mApp.getEvtService() != null) {
                                    try {
                                        BaseCan.mApp.getEvtService().sendRadioKey(i2);
                                        return;
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                        return;
                                    }
                                }
                                return;
                            }
                            LZYemaCan.this.mRadioBndNum = bydata[4] & 255;
                            int i3 = (bydata[5] & 255) + ((bydata[6] & 255) * 256);
                            if (BaseCan.mApp.getEvtService() != null) {
                                try {
                                    int i4 = LZYemaCan.this.mRadioBndNum;
                                    boolean z = true;
                                    if (i4 == 0) {
                                        BaseCan.mApp.getEvtService().sendRadioKey(27);
                                    } else if (i4 == 1) {
                                        BaseCan.mApp.getEvtService().sendRadioKey(28);
                                    } else {
                                        BaseCan.mApp.getEvtService().sendRadioKey(29);
                                    }
                                    IEventService evtService = BaseCan.mApp.getEvtService();
                                    int iIsValidUserFreq = LZYemaCan.this.isValidUserFreq(i3);
                                    if (LZYemaCan.this.mRadioBndNum >= 2) {
                                        z = false;
                                    }
                                    evtService.sendUserFreq(iIsValidUserFreq, z);
                                } catch (RemoteException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(LZYemaCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                        } else if (BaseCan.iCanCar_button == 5) {
                                            BaseCan.g_byKeyVal = 23;
                                        } else if (BaseCan.iCanCar_button == 6) {
                                            BaseCan.g_byKeyVal = 17;
                                        } else if (BaseCan.iCanCar_button == 7) {
                                            BaseCan.g_byKeyVal = 16;
                                        } else if (BaseCan.iCanCar_button == 10) {
                                            BaseCan.g_byKeyVal = 22;
                                        } else if (BaseCan.iCanCar_button == 11) {
                                            if (!LZYemaCan.this.isLunarSetting()) {
                                                BaseCan.g_byKeyVal = 21;
                                            } else {
                                                BaseCan.g_byKeyVal = 116;
                                            }
                                        } else if (BaseCan.iCanCar_button == 14) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 15) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 16) {
                                            BaseCan.g_byKeyVal = 3;
                                        } else if (BaseCan.iCanCar_button == 17) {
                                            BaseCan.g_byKeyVal = 2;
                                        } else if (BaseCan.iCanCar_button == 18) {
                                            BaseCan.g_byKeyVal = 6;
                                        } else if (BaseCan.iCanCar_button == 82) {
                                            if (BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                                try {
                                                    if (BaseCan.mApp.getEvtService().GetBTStatus() == 5) {
                                                        BaseCan.g_byKeyVal = 23;
                                                    } else {
                                                        BaseCan.g_byKeyVal = 3;
                                                    }
                                                } catch (RemoteException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        } else if (BaseCan.iCanCar_button == 83 && BaseCan.mApp != null && BaseCan.mApp.getEvtService() != null) {
                                            try {
                                                if (BaseCan.mApp.getEvtService().GetBTStatus() == 5 || BaseCan.mApp.getEvtService().GetBTStatus() == 4 || BaseCan.mApp.getEvtService().GetBTStatus() == 6) {
                                                    BaseCan.g_byKeyVal = 22;
                                                } else {
                                                    BaseCan.g_byKeyVal = 2;
                                                }
                                            } catch (RemoteException e2) {
                                                e2.printStackTrace();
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
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(LZYemaCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            LZYemaCan.this.sendBroadcastCanKeyExtra(LZYemaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            BaseCan.g_byKeyVal = 0;
                        }

                        public void OnHandleCanCarAirInfoCmd(byte[] bydata) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanCarAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 10) {
                                return;
                            }
                            if ((bydata[7] & 2) > 0) {
                                LZYemaCan.this.mCarAirState.bWheelHeat = true;
                            } else {
                                LZYemaCan.this.mCarAirState.bWheelHeat = false;
                            }
                            LZYemaCan.this.mHandler.sendEmptyMessage(4096);
                        }

                        public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanBackRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCan.m_stBackRadarInfo[i - 3] = (byte) LZYemaCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3], 0, 0, 0, 0, 0, 0, 0, 0};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZYemaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanFrontRadarInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = 3;
                            while (true) {
                                char c = 6;
                                if (i >= 7) {
                                    break;
                                }
                                if (bydata[i] > 1 && bydata[i] < 8) {
                                    c = 2;
                                } else if (bydata[i] > 7 && bydata[i] < 14) {
                                    c = 3;
                                } else if (bydata[i] > 13 && bydata[i] < 20) {
                                    c = 4;
                                } else if (bydata[i] > 19 && bydata[i] < 26) {
                                    c = 5;
                                } else if (bydata[i] <= 25 || bydata[i] > 31) {
                                    c = bydata[i] == 1 ? (char) 1 : (char) 0;
                                }
                                BaseCan.m_stHeadRadarInfo[i - 3] = (byte) LZYemaCan.this.iRadarArray3[c];
                                i++;
                            }
                            byte[] bArr = {1, BaseCan.m_stHeadRadarInfo[0], BaseCan.m_stHeadRadarInfo[1], BaseCan.m_stHeadRadarInfo[2], BaseCan.m_stHeadRadarInfo[3], BaseCan.m_stBackRadarInfo[0], BaseCan.m_stBackRadarInfo[1], BaseCan.m_stBackRadarInfo[2], BaseCan.m_stBackRadarInfo[3], 0, 0, 0, 0, 0, 0, 0, 0};
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    EventUtils.sendBroadcastRadar(LZYemaCan.this.mContext, EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(LZYemaCan.TAG, "OnHandleCanWheelTrackCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = (bydata[3] & 255) | ((bydata[4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                            int i = BaseCan.m_iWheelTrackData & 32767;
                            if ((BaseCan.m_iWheelTrackData & 32768) > 0) {
                                iBIT_ON = BIT_ON((SupportMenu.USER_MASK - BaseCan.m_iWheelTrackData) / 121, 7);
                                Log.i(LZYemaCan.TAG, "==== iTrackTmp ==right=  " + iBIT_ON);
                            } else {
                                iBIT_ON = i / 121;
                                Log.i(LZYemaCan.TAG, "==== iTrackTmp left===  " + iBIT_ON);
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    sendBroadcastCanDataExtra(LZYemaCan.this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
                            if (context == null) {
                                return;
                            }
                            Intent intent = new Intent(action);
                            intent.putExtra(extra, iExtraData);
                            context.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] lpCmdData) {
                            BaseCan.mbyDoorData = (byte) (lpCmdData[3] & 252);
                            Log.i(LZYemaCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(lpCmdData));
                            Log.i(LZYemaCan.TAG, "OnHandleCanBasicStatusCmd: " + LZYemaCan.this.bYouTai);
                            if ((lpCmdData[3] & 128) > 0) {
                                LZYemaCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((lpCmdData[3] & 64) > 0) {
                                LZYemaCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((lpCmdData[3] & 32) > 0) {
                                LZYemaCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((lpCmdData[3] & 16) > 0) {
                                LZYemaCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((lpCmdData[3] & 8) > 0) {
                                LZYemaCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((lpCmdData[3] & 4) > 0) {
                                LZYemaCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (LZYemaCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (LZYemaCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (LZYemaCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (LZYemaCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (LZYemaCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (LZYemaCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if ((lpCmdData[4] & 1) > 0) {
                                LZYemaCan.m_stBasicInfo.bDaoDang = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bDaoDang = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                LZYemaCan.m_stBasicInfo.bCarKeyOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bCarKeyOn = false;
                            }
                            if ((lpCmdData[4] & 4) > 0) {
                                LZYemaCan.m_stBasicInfo.bLightInfoOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bLightInfoOn = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                LZYemaCan.m_stBasicInfo.bHandbrakeOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bHandbrakeOn = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                LZYemaCan.m_stBasicInfo.bPassengerairbagOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bPassengerairbagOn = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                LZYemaCan.m_stBasicInfo.bKeyVolOFF = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bKeyVolOFF = false;
                            }
                            if ((lpCmdData[4] & 128) > 0) {
                                LZYemaCan.m_stBasicInfo.bKeyMuteOn = true;
                            } else {
                                LZYemaCan.m_stBasicInfo.bKeyMuteOn = false;
                            }
                            if (lpCmdData.length > 6) {
                                if ((lpCmdData[5] & 128) > 0) {
                                    LZYemaCan.m_stBasicInfo.byMileageUnit = (byte) 1;
                                } else {
                                    LZYemaCan.m_stBasicInfo.byMileageUnit = (byte) 0;
                                }
                                if ((lpCmdData[6] & 128) > 0) {
                                    LZYemaCan.m_stBasicInfo.bLightAutoAjust = true;
                                } else {
                                    LZYemaCan.m_stBasicInfo.bLightAutoAjust = false;
                                }
                                if ((lpCmdData[8] & 64) > 0) {
                                    LZYemaCan.m_stBasicInfo.bReversingVideo = true;
                                } else {
                                    LZYemaCan.m_stBasicInfo.bReversingVideo = false;
                                }
                                if ((lpCmdData[8] & 32) > 0) {
                                    LZYemaCan.m_stBasicInfo.bEnhancedParkingAide = true;
                                } else {
                                    LZYemaCan.m_stBasicInfo.bEnhancedParkingAide = false;
                                }
                            }
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            LZYemaCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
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

                        public void OnHandleCanSync_V3MenuInfo(byte[] lpCmdData) {
                            LZYemaCan.m_stSyncV3MenuInfo.byCurrMenuType = lpCmdData[3] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byCurrItemIdxofMenu = lpCmdData[4] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byPercentofMenuItem = lpCmdData[5] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byCurrDialogType = lpCmdData[6] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byCurrItemIdxofDialog = lpCmdData[7] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu = lpCmdData[8] & 255;
                            LZYemaCan.m_stSyncV3MenuInfo.byMenuBarPercent = lpCmdData[9] & 255;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSync_V3MenuItemInfo(byte[] lpCmdData) {
                            LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum = lpCmdData[3] & 255;
                            LZYemaCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx = lpCmdData[5] & 255;
                            LZYemaCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx = lpCmdData[6] & 255;
                            int i = lpCmdData[2] - 4;
                            byte[] bArr = new byte[i];
                            ArrayCopyUtil.arraycopy(lpCmdData, 7, bArr, 0, i);
                            Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.byLineNum = " + LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum);
                            Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.byCurrLineATT = " + (lpCmdData[4] & 255));
                            if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum >= 1 && LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum <= 5) {
                                if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum == 1) {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[0] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[1] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[2] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[3] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[4] = "";
                                }
                                LZYemaCan.m_stSyncV3MenuItemInfo.byCurrLineATT0[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = lpCmdData[4] & 255;
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] = " + (LZYemaCan.m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] & 255));
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byRightIconType0[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 1] = new String(bArr, 0, i, "unicode");
                                    Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuInfo: " + LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 1]);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            } else if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum >= 6 && LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum <= 10) {
                                if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum == 6) {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[0] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[1] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[2] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[3] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[4] = "";
                                }
                                LZYemaCan.m_stSyncV3MenuItemInfo.byCurrLineATT1[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = lpCmdData[4] & 255;
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byLeftIconType1[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byRightIconType1[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 6] = new String(bArr, 0, i, "unicode");
                                    Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogInfo: " + LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 6]);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            } else if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum >= 11 && LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum <= 14) {
                                if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum == 11) {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[0] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[1] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[2] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[3] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[4] = "";
                                }
                                LZYemaCan.m_stSyncV3MenuItemInfo.byCurrLineATT2[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = lpCmdData[4] & 255;
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byLeftIconType2[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byRightIconType2[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 11] = new String(bArr, 0, i, "unicode");
                                    Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo: " + LZYemaCan.m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 11]);
                                } catch (UnsupportedEncodingException e3) {
                                    e3.printStackTrace();
                                }
                            } else if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum >= 15 && LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum <= 18) {
                                if (LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum == 15) {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[0] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[1] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[2] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[3] = "";
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[4] = "";
                                }
                                LZYemaCan.m_stSyncV3MenuItemInfo.byCurrLineATT3[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = lpCmdData[4] & 255;
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byLeftIconType3[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineLeftIconIdx & 255);
                                LZYemaCan.m_stSyncV3MenuItemInfo.m_byRightIconType3[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = (byte) (LZYemaCan.m_stSyncV3MenuItemInfo.byLineRightIconIdx & 255);
                                try {
                                    LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 15] = new String(bArr, 0, i, "unicode");
                                    Log.i(LZYemaCan.TAG, "m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo: " + LZYemaCan.m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[LZYemaCan.m_stSyncV3MenuItemInfo.byLineNum - 15]);
                                } catch (UnsupportedEncodingException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSync_V3CurrMediaPlayTimeInfo(byte[] lpCmdData) {
                            LZYemaCan.m_stSyncInfo.bInCallTime = false;
                            LZYemaCan.m_stSyncV3MediaPlayTimeInfo.byCurrHour = lpCmdData[3] & 255;
                            LZYemaCan.m_stSyncV3MediaPlayTimeInfo.byMin = lpCmdData[4] & 255;
                            LZYemaCan.m_stSyncV3MediaPlayTimeInfo.bySec = lpCmdData[5] & 255;
                            LZYemaCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (LZYemaCan.this.mHandler != null) {
                                LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT);
                                LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSync_V3CurrPhoneCallTimeInfo(byte[] lpCmdData) {
                            LZYemaCan.m_stSyncInfo.bInCallTime = true;
                            LZYemaCan.m_stSyncV3PhoneCallInfo.byMin = lpCmdData[4] & 255;
                            LZYemaCan.m_stSyncV3PhoneCallInfo.bySec = lpCmdData[5] & 255;
                            LZYemaCan.m_stSyncInfo.bDeviceInPlaying = true;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            if (LZYemaCan.this.mHandler != null) {
                                LZYemaCan.this.mHandler.removeMessages(LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT);
                                LZYemaCan.this.mHandler.sendEmptyMessageDelayed(LZYemaCan.WHAT_CHECK_CALL_PLAY_EVT, 2000L);
                            }
                        }

                        public void OnHandleCanSyncSrtUp(byte[] lpCmdData) {
                            Log.i(LZYemaCan.TAG, "OnHandleCanSyncSrtUp: " + EventUtils.bytesToHexString(lpCmdData));
                            try {
                                LZYemaCan.m_stSyncInfo.wcSyncSrtUpStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(LZYemaCan.TAG, "m_stSyncInfo.wcSyncSrtUpStr: " + LZYemaCan.m_stSyncInfo.wcSyncSrtUpStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncSrtDown(byte[] lpCmdData) {
                            try {
                                LZYemaCan.m_stSyncInfo.wcSyncSrtDownStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(LZYemaCan.TAG, "m_stSyncInfo.wcSyncSrtDownStr: " + LZYemaCan.m_stSyncInfo.wcSyncSrtDownStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncStrShort(byte[] lpCmdData) {
                            try {
                                LZYemaCan.m_stSyncInfo.wcSyncSrtShortStr = new String(lpCmdData, 3, lpCmdData[2], "GB2312");
                                Log.i(LZYemaCan.TAG, "m_stSyncInfo.wcSyncSrtShortStr: " + LZYemaCan.m_stSyncInfo.wcSyncSrtShortStr);
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                        }

                        public void OnHandleCanSyncStatus(byte[] lpCmdData) {
                            if ((lpCmdData[4] & 1) > 0) {
                                LZYemaCan.m_stSyncInfo.bSyncModuleExist = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bSyncModuleExist = false;
                            }
                            if ((lpCmdData[4] & 2) > 0) {
                                LZYemaCan.m_stSyncInfo.bBTConneted = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bBTConneted = false;
                            }
                            if ((lpCmdData[4] & 8) > 0) {
                                LZYemaCan.m_stSyncInfo.bShowShortMessage = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bShowShortMessage = false;
                            }
                            if ((lpCmdData[4] & 16) > 0) {
                                LZYemaCan.m_stSyncInfo.bSyncVoiceWorking = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bSyncVoiceWorking = false;
                            }
                            if ((lpCmdData[4] & 32) > 0) {
                                LZYemaCan.m_stSyncInfo.bBTCalling = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bBTCalling = false;
                            }
                            if ((lpCmdData[4] & 64) > 0) {
                                LZYemaCan.m_stSyncInfo.bSyncMediaCanUse = true;
                            } else {
                                LZYemaCan.m_stSyncInfo.bSyncMediaCanUse = false;
                            }
                            LZYemaCan.m_stSyncInfo.byPhoneSignalLevel = lpCmdData[5] & 15;
                            LZYemaCan.m_stSyncInfo.byPhoneBatteryLevel = (lpCmdData[5] & 240) >> 4;
                            EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                            LZYemaCan.m_stSyncInfo.bSYNCState = lpCmdData[3] & 15;
                            if (LZYemaCan.m_stSyncInfo.bSYNCState == 0) {
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", new byte[]{-103}));
                            }
                        }

                        public void OnHandleCanAutoParkingassistSysStatus(byte[] lpCmdData) {
                            LZYemaCan.m_stSyncInfo.bAudioState = lpCmdData[3] & 15;
                            if (lpCmdData[3] == 1 || lpCmdData[3] == 3 || lpCmdData[3] == 4) {
                                LZYemaCan.m_stSyncInfo.bIsInitiativeCheckIn = true;
                                EventUtils.startCanbusActivityPage(LZYemaCan.this.mContext, "FOCUS_SYNC");
                            } else if (((lpCmdData[3] == 2 || lpCmdData[3] == 5) && LZYemaCan.m_stSyncInfo.bSYNCState <= 1) || lpCmdData[3] == 0) {
                                EventBus.getDefault().post(MessageWrap.getInstance("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT", new byte[]{-103}));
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

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor(byte[] bydata) {
        String string;
        String string2;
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
        Log.i("startAirVoiceStepCtrl", "leftAirData = " + i);
        Log.i("startAirVoiceStepCtrl", "rightAirData = " + i3);
        if (this.mCarType == 45) {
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
        if (i5 >= 0 && i5 <= 7) {
            this.mCarAirState.byFunStrength = i5;
        }
        if (i5 == 0) {
            this.mCarAirState.m_byLeftTemp = "";
            this.mCarAirState.m_byRighTemp = "";
        }
        if (i5 > 0) {
            this.mCarAirState.bAirOn = true;
        } else {
            this.mCarAirState.bAirOn = false;
        }
        switch (255 & ((bydata[2] & 240) >> 4)) {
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
        this.mCarAirState.byLeftAQSLevel = bydata[3] & 3;
        this.mCarAirState.byRightAQSLevel = (bydata[3] >> 4) & 3;
        this.mCarAirState.byLeftColdLevel = (bydata[3] >> 2) & 3;
        this.mCarAirState.byRightColdLevel = (bydata[3] >> 6) & 3;
        if ((bydata[4] & 1) > 0) {
            this.mCarAirState.bSmallAutoOn = true;
        } else {
            this.mCarAirState.bSmallAutoOn = false;
        }
        if ((bydata[4] & 2) > 0) {
            this.mCarAirState.bAcOn = true;
        } else {
            this.mCarAirState.bAcOn = false;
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
        if ((bydata[4] & 128) > 0) {
            this.mCarAirState.bMaxFrontOn = true;
        } else {
            this.mCarAirState.bMaxFrontOn = false;
        }
        if ((bydata[4] & 64) > 0) {
            this.mCarAirState.bRearOn = true;
        } else {
            this.mCarAirState.bRearOn = false;
        }
        int i6 = bydata[5] & 3;
        if (i6 == 1) {
            this.mCarAirState.bOutCircleOn = true;
        } else if (i6 != 2 && i6 == 3) {
            this.mCarAirState.bOutCircleOn = false;
        } else {
            this.mCarAirState.bOutCircleOn = false;
        }
        if (this.mCarType == 45) {
            if ((bydata[5] & 32) > 0) {
                iCAN_RECE_BUTTON_FLAG = 1;
                receive_can_key_time++;
                g_byKeyVal = 16;
                if (receive_can_key_time == 4) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                    g_byKeyVal = 17;
                }
                if (iCAN_RECE_BUTTON_FLAG == 0 && g_byKeyVal != 0) {
                    Log.i(TAG, "Yema Can key Num == " + g_byKeyVal);
                    if (mApp != null) {
                        sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                    }
                    g_byKeyVal = 0;
                }
            } else {
                receive_can_key_time = 0;
                if (iCAN_RECE_BUTTON_FLAG == 1) {
                    iCAN_RECE_BUTTON_FLAG = 0;
                }
                if (iCAN_RECE_BUTTON_FLAG == 0 && g_byKeyVal != 0) {
                    Log.i(TAG, "Yema Can key Num release == " + g_byKeyVal);
                    if (mApp != null) {
                        sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
                    }
                    g_byKeyVal = 0;
                }
            }
        }
        Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCamryAirInfor() {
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
        setVWAirFanLvl(this.mCarAirState.byFunStrength);
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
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
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText(i2 + "");
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        setAirBtnColor(R.id.btnLeftSeatCold, this.mCarAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        setAirBtnColor(R.id.btnRightSeatCold, this.mCarAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnACMax, this.mCarAirState.bAcMax);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearLock);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnRearRearLock, this.mCarAirState.bRearRearLock);
        setAirBtnColor(R.id.btnWheelHot, this.mCarAirState.bWheelHeat);
    }

    private void setVWAirFanLvl(int level) {
        if (this.mCarAirView == null) {
            return;
        }
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel);
        Log.i(TAG, "setVWAirFanLvl: ");
        if (horizonSeekBar == null) {
            return;
        }
        if (level < 0) {
            level = 0;
        }
        if (level > 8) {
            level = 8;
        }
        horizonSeekBar.setProgress(level);
        if (level >= 8 || this.mCarAirState.bSmallAutoOn) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
    }

    int isValidUserFreq(int radioNum) {
        getCurrRadioFreq(this.mProvider.getRecordInteger(SysProviderOpt.KEY_RADIO_ZONE_SETTINGS, 0));
        int i = this.mRadioMinFreq;
        if (radioNum < i) {
            return i;
        }
        int i2 = this.mRadioMaxFreq;
        if (radioNum > i2) {
            return i2;
        }
        int i3 = this.mRadioStepFreq;
        return i + (((radioNum - i) / i3) * i3);
    }

    void getCurrRadioFreq(int radioZoneType) {
        boolean z = this.mRadioBndNum < 2;
        if (radioZoneType == 0) {
            if (z) {
                this.mRadioMaxFreq = 10800;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 5;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType == 1) {
            if (z) {
                this.mRadioMaxFreq = 10790;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 520;
                this.mRadioStepFreq = 10;
                return;
            }
        }
        if (radioZoneType == 2) {
            if (z) {
                this.mRadioMaxFreq = 10800;
                this.mRadioMinFreq = 8750;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_BYD_S6_HI;
                this.mRadioMinFreq = 530;
                this.mRadioStepFreq = 10;
                return;
            }
        }
        if (radioZoneType == 3) {
            if (z) {
                this.mRadioMaxFreq = 7400;
                this.mRadioMinFreq = EventUtils.CARTYPE_Leiding;
                this.mRadioStepFreq = 3;
                return;
            } else {
                this.mRadioMaxFreq = EventUtils.CARTYPE_Beiqi_S50_LO;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType == 4) {
            if (z) {
                this.mRadioMaxFreq = 9000;
                this.mRadioMinFreq = EventUtils.CARTYPE_SR7_LO;
                this.mRadioStepFreq = 10;
                return;
            } else {
                this.mRadioMaxFreq = 1629;
                this.mRadioMinFreq = 522;
                this.mRadioStepFreq = 9;
                return;
            }
        }
        if (radioZoneType != 5) {
            return;
        }
        if (z) {
            this.mRadioMaxFreq = 10800;
            this.mRadioMinFreq = 8750;
            this.mRadioStepFreq = 10;
        } else {
            this.mRadioMaxFreq = EventUtils.CARTYPE_BYD_S6_HI;
            this.mRadioMinFreq = 530;
            this.mRadioStepFreq = 9;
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

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.FWDlighteness = this.mProvider.getRecordInteger("FWDlighteness", 0);
            this.FWDColor = this.mProvider.getRecordInteger("FWDColor", 1);
        }
    }
}
