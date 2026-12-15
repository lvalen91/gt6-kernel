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
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TdPajeroCan extends BaseCan {
    private static final byte OULANDE_CAN_AIR_INFO = 40;
    private static final byte OULANDE_CAN_BASIC_INFO = 36;
    private static final byte OULANDE_CAN_FUEL_INFO = 112;
    private static final byte OULANDE_CAN_GONGFANG = 23;
    private static final byte OULANDE_CAN_KEY = 32;
    private static final byte OULANDE_CAN_ROATE_SPEED_INFO = 80;
    private static final byte OULANDE_CAN_SPEED_INFO = 22;
    private static final byte OULANDE_CAN_VERSION = 48;
    private static final byte OULANDE_CAN_WHEEL_TRACK_INFO = 41;
    protected static final String TAG = "TdPajeroCan";
    private static final int WHAT_AIR_DATA = 4096;
    private static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_OPEN_AMP_EVT = 4149;
    private static final int WHAT_SEND_CAN_SYS_TIME_EVT = 4147;
    private static final int WHAT_SHOW_WND = 4099;
    public int iHostBtnKey;
    public int iOusideTempOld;
    public int[] iRadarArray;
    private Handler mHandler;
    protected SysInforModule mModel;
    private TangDuPaJieLuoClickEvent mTangDuPaJieLuoClickEvt;
    public View mlytHighLanderRearAir;
    private static byte[] mAirDataold = new byte[12];
    private static byte[] mAirData = new byte[9];
    private static byte[] mAirDataold_wc = new byte[9];
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static long mCurTick = 0;

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public TdPajeroCan(Context context) {
        super(context);
        this.mModel = new SysInforModule();
        this.iRadarArray = new int[5];
        this.mlytHighLanderRearAir = null;
        this.mTangDuPaJieLuoClickEvt = new TangDuPaJieLuoClickEvent();
        this.iOusideTempOld = -1;
        this.iHostBtnKey = 0;
        this.mHandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.TdPajeroCan.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4096) {
                    TdPajeroCan.this.OnRefreshCanAirInfo();
                    return;
                }
                if (i == 4097) {
                    Log.i(TdPajeroCan.TAG, "WHAT_AUTO_EXIT");
                    TdPajeroCan.this.hideCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    TdPajeroCan.this.showCarAirWnd();
                    return;
                }
                if (i == TdPajeroCan.WHAT_OPEN_AMP_EVT) {
                    TdPajeroCan.this.SendCmdLstToCanbus(new byte[]{-124, 2, 9, 1});
                    TdPajeroCan.this.mHandler.removeMessages(TdPajeroCan.WHAT_OPEN_AMP_EVT);
                    TdPajeroCan.this.mHandler.sendEmptyMessageDelayed(TdPajeroCan.WHAT_OPEN_AMP_EVT, 10000L);
                    return;
                }
                if (i == 4146) {
                    Log.i(TdPajeroCan.TAG, "mbyDoorData WHAT_CAN_DOOR_EVT: " + ((int) BaseCan.mbyDoorData));
                    Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                    intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                    TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                    return;
                }
                if (i == TdPajeroCan.WHAT_SEND_CAN_SYS_TIME_EVT && TdPajeroCan.this.bFirstPowerOn) {
                    TdPajeroCan.this.bFirstPowerOn = false;
                    TdPajeroCan.this.SendCmdLstToCanbus(new byte[]{-127, 1, 1});
                    TdPajeroCan.this.sendQToCan((byte) 40, (byte) 0);
                    TdPajeroCan.this.sendQToCan((byte) 22, (byte) 0);
                    TdPajeroCan.this.sendQToCan((byte) 80, (byte) 0);
                    TdPajeroCan.this.sendQToCan((byte) 48, (byte) 0);
                    TdPajeroCan.this.sendQToCan((byte) 36, (byte) 0);
                }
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
        this.mHandler.sendEmptyMessageDelayed(WHAT_OPEN_AMP_EVT, 1000L);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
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
        this.mCarAirView = setCarAirWnd(R.layout.activity_air_pajero_td);
        initView();
    }

    private void initView() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnExitRearAir, R.id.btnAuto, R.id.btnAC, R.id.btnACMax, R.id.btnCarInnerLoop, R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnManIcon, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatHot, R.id.btnRightSeatCold, R.id.btnRearAir, R.id.btnSportMode, R.id.btnNormalMode, R.id.btnECO, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRearLock};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 24; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mTangDuPaJieLuoClickEvt);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.mTangDuPaJieLuoClickEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
    }

    class TangDuPaJieLuoClickEvent implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }

        TangDuPaJieLuoClickEvent() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) v;
                checkBox.setChecked(!checkBox.isChecked());
            }
            switch (v.getId()) {
                case R.id.btnAC /* -1609955064 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(23, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(23, (byte) 0);
                    break;
                case R.id.btnAuto /* -1609955031 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(21, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(21, (byte) 0);
                    break;
                case R.id.btnCarInnerLoop /* -1609954992 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(25, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(25, (byte) 0);
                    break;
                case R.id.btnDual /* -1609954843 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(16, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(16, (byte) 0);
                    break;
                case R.id.btnExitRearAir /* -1609954830 */:
                case R.id.btnRearAir /* -1609954537 */:
                    if (TdPajeroCan.this.mlytHighLanderRearAir != null) {
                        if (TdPajeroCan.this.mlytHighLanderRearAir.getVisibility() == 8) {
                            TdPajeroCan.this.WgtSetShowHide(R.id.btnRearAir, false);
                            TdPajeroCan.this.WgtSetShowHide(R.id.layFrontFanShow, false);
                            TdPajeroCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, false);
                            TdPajeroCan.this.mlytHighLanderRearAir.setVisibility(0);
                        } else {
                            TdPajeroCan.this.WgtSetShowHide(R.id.btnRearAir, true);
                            TdPajeroCan.this.WgtSetShowHide(R.id.layFrontFanShow, true);
                            TdPajeroCan.this.WgtSetShowHide(R.id.tvFrontSeatControl, true);
                            TdPajeroCan.this.mlytHighLanderRearAir.setVisibility(8);
                        }
                    }
                    break;
                case R.id.btnFWndMaxDefrost /* -1609954823 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(19, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(19, (byte) 0);
                    break;
                case R.id.btnFanAdd /* -1609954818 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(10, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(10, (byte) 0);
                    TdPajeroCan.this.setRotateAnimStart(R.id.btnFanAdd);
                    break;
                case R.id.btnFanSub /* -1609954813 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(9, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(9, (byte) 0);
                    TdPajeroCan.this.setRotateAnimStart(R.id.btnFanSub);
                    break;
                case R.id.btnLeftAirAdd /* -1609954741 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(3, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(3, (byte) 0);
                    break;
                case R.id.btnLeftAirSub /* -1609954740 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(2, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(2, (byte) 0);
                    break;
                case R.id.btnModeAdd /* -1609954698 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(8, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(8, (byte) 0);
                    break;
                case R.id.btnModeSub /* -1609954697 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(7, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(7, (byte) 0);
                    break;
                case R.id.btnPower /* -1609954624 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(1, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(1, (byte) 0);
                    break;
                case R.id.btnRWnd /* -1609954545 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(20, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(20, (byte) 0);
                    break;
                case R.id.btnRearLock /* -1609954522 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(42, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(42, (byte) 0);
                    break;
                case R.id.btnRightAirAdd /* -1609954486 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(5, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(5, (byte) 0);
                    break;
                case R.id.btnRightAirSub /* -1609954485 */:
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(4, (byte) 1);
                    TdPajeroCan.this.sendTangDuPaJieLuoAirKey(4, (byte) 0);
                    break;
            }
        }
    }

    void sendTangDuPaJieLuoAirKey(int key, byte keyState) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCarAmpVol(boolean bVolAdd) {
        byte[] bArr = {-124, 2, 8, 10};
        int i = m_stBasicInfo.bVOL;
        int i2 = 45;
        if (bVolAdd) {
            int i3 = i + 1;
            if (i3 <= 45) {
                i2 = i3;
            }
        } else {
            i2 = i - 1;
            if (i2 < 0) {
                i2 = 0;
            }
        }
        bArr[3] = (byte) i2;
        SendCmdLstToCanbus(bArr);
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
        intentFilter.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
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
                TdPajeroCan.this.mHandler.removeMessages(4097);
                TdPajeroCan.this.mHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                Log.i(TdPajeroCan.TAG, "onReceive WHAT_SHOW_WND");
                TdPajeroCan.this.mHandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT) || action.equals("com.szchoiceway.eventservice.navmode")) {
                TdPajeroCan.this.updateCarAirWnd();
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                TdPajeroCan.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                TdPajeroCan.this.mHandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
                int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
                byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
                Log.i(TdPajeroCan.TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
                if ((byteExtra == 1 || byteExtra == 2) && SystemClock.elapsedRealtime() - TdPajeroCan.mCurTick > 200) {
                    long unused = TdPajeroCan.mCurTick = SystemClock.elapsedRealtime();
                    if (intExtra == 2) {
                        TdPajeroCan.this.iHostBtnKey = 1;
                    } else if (intExtra == 3) {
                        TdPajeroCan.this.iHostBtnKey = 2;
                    }
                    if (byteExtra == 1) {
                        if (TdPajeroCan.this.iHostBtnKey == 1) {
                            TdPajeroCan.this.sendCarAmpVol(true);
                            return;
                        } else {
                            if (TdPajeroCan.this.iHostBtnKey == 2) {
                                TdPajeroCan.this.sendCarAmpVol(false);
                                return;
                            }
                            return;
                        }
                    }
                    if (byteExtra == 2) {
                        if (TdPajeroCan.this.iHostBtnKey == 1) {
                            TdPajeroCan.this.sendCarAmpVol(true);
                        } else if (TdPajeroCan.this.iHostBtnKey == 2) {
                            TdPajeroCan.this.sendCarAmpVol(false);
                        }
                    }
                }
            }
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.SanLing.TdPajeroCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    TdPajeroCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.TdPajeroCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                TdPajeroCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(TdPajeroCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            byte b = bydata[1];
                            if (b == 22) {
                                OnHandleCanSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 23) {
                                OnHandleCanAMPInfoCmd(bydata);
                                return;
                            }
                            if (b == 32) {
                                OnHandleCanKeyCmd(bydata);
                                return;
                            }
                            if (b == 36) {
                                OnHandleCanBasicStatusCmd(bydata);
                                return;
                            }
                            if (b == 48) {
                                OnHandleCanVersionCmd(bydata);
                                return;
                            }
                            if (b == 80) {
                                OnHandleCanRoateSpeedInfoCmd(bydata);
                                return;
                            }
                            if (b == 112) {
                                OnHandleCanFuelInfoCmd(bydata);
                            } else if (b == 40) {
                                OnHandleCanCarAirInfoCmd(bydata);
                            } else {
                                if (b != 41) {
                                    return;
                                }
                                OnHandleCanWheelTrackCmd(bydata);
                            }
                        }

                        public void OnHandleCanWheelTrackCmd(byte[] bydata) {
                            int iBIT_ON;
                            Log.i(TdPajeroCan.TAG, "OnHandleCanWheelTrackCmd:bydata " + EventUtils.bytesToHexString(bydata));
                            BaseCan.m_iWheelTrackData = bydata[3] & 255;
                            int i = BaseCan.m_iWheelTrackData;
                            if ((BaseCan.m_iWheelTrackData & 128) > 0) {
                                iBIT_ON = (255 - BaseCan.m_iWheelTrackData) / 2;
                            } else {
                                iBIT_ON = BaseCan.BIT_ON(BaseCan.m_iWheelTrackData / 2, 7);
                            }
                            if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                                return;
                            }
                            try {
                                if (BaseCan.mApp.getEvtService().IsBackCarConneted()) {
                                    BaseCan.sendBroadcastCanDataExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
                                }
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }

                        public void OnHandleCanFuelInfoCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanFuelInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            int i = ((bydata[4] & 255) * 256) + (bydata[3] & 255);
                            if (i == 0 || i == 65535) {
                                TdPajeroCan.m_stBasicInfo.strInstantaneousFuelConsumption = "--";
                            } else {
                                TdPajeroCan.m_stBasicInfo.strInstantaneousFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf(i * 0.1f)) + " KM/L";
                            }
                            int i2 = ((bydata[6] & 255) * 256) + (bydata[5] & 255);
                            if (i2 == 0 || i2 == 65535) {
                                TdPajeroCan.m_stBasicInfo.strAverageFuelConsumption = "--";
                            } else {
                                TdPajeroCan.m_stBasicInfo.strAverageFuelConsumption = String.format(Locale.US, "%.1f", Float.valueOf(i2 * 0.1f)) + " KM/L";
                            }
                            int i3 = ((bydata[8] & 255) * 256) + (bydata[7] & 255);
                            if (i3 == 0 || i3 == 65535) {
                                TdPajeroCan.m_stBasicInfo.strContinuousMileage = "--";
                            } else {
                                TdPajeroCan.m_stBasicInfo.strContinuousMileage = i3 + " KM";
                            }
                            TdPajeroCan.m_stBasicInfo.strDrivenDistance = (((bydata[10] & 255) * 256) + (bydata[9] & 255)) + " KM";
                            TdPajeroCan.m_stBasicInfo.strAverageSpeed = (bydata[11] & 255) + " KM/H";
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                        }

                        public void OnHandleCanCarAirInfoCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanCarAirInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TdPajeroCan.this.mCarAirState.bAirOn = (bydata[3] & 128) > 0;
                            TdPajeroCan.this.mCarAirState.bAcOn = (bydata[3] & 64) > 0;
                            TdPajeroCan.this.mCarAirState.bOutCircleOn = (bydata[3] & 32) > 0;
                            TdPajeroCan.this.mCarAirState.bSmallAutoOn = (bydata[3] & 8) > 0;
                            TdPajeroCan.this.mCarAirState.bDualOn = (bydata[3] & 4) > 0;
                            TdPajeroCan.this.mCarAirState.bMaxFrontOn = (bydata[3] & 2) > 0;
                            TdPajeroCan.this.mCarAirState.bFunDirectHead = (bydata[4] & 128) > 0;
                            TdPajeroCan.this.mCarAirState.bFunDirectLevel = (bydata[4] & 64) > 0;
                            TdPajeroCan.this.mCarAirState.bFunDirectFoot = (bydata[4] & 32) > 0;
                            TdPajeroCan.this.mCarAirState.byFunStrength = bydata[4] & 15;
                            TdPajeroCan.this.mCarAirState.bRearOn = (bydata[7] & 64) > 0;
                            TdPajeroCan.this.mCarAirState.bRearLock = (bydata[7] & 4) > 0;
                            TdPajeroCan.this.mCarAirState.m_byTempUnit = bydata[7] & 1;
                            int i = bydata[8] & 255;
                            if (TdPajeroCan.this.iOusideTempOld != i) {
                                TdPajeroCan.this.iOusideTempOld = i;
                                String strLoadTempText = EventUtils.LoadTempText(BaseCan.mApp.getApplicationContext(), i < 181 ? ((i * 0.5f) - 40.0f) + "℃" : "--", TdPajeroCan.this.mbTmpUnitC);
                                Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                                intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                                TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                            }
                            switchAirTemp(bydata[5] & 255, bydata[6] & 255, 0, 0);
                            boolean z = false;
                            for (int i2 = 0; i2 < 8; i2++) {
                                if (TdPajeroCan.mAirDataold[i2] != bydata[i2]) {
                                    z = true;
                                }
                                TdPajeroCan.mAirDataold[i2] = bydata[i2];
                            }
                            Log.i(TdPajeroCan.TAG, "OnHandleCanAirCmd: " + z);
                            if (z) {
                                TdPajeroCan.this.mHandler.sendEmptyMessage(4096);
                                Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                                intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, TdPajeroCan.this.mCarAirState);
                                TdPajeroCan.this.mContext.sendBroadcastAsUser(intent2, UserHandle.ALL);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:22:0x00dd  */
                        /* JADX WARN: Code duplicated, block: B:48:0x01d6  */
                        public void switchAirTemp(int leftTemp, int rightTemp, int rearLeftTemp, int rearRightTemp) {
                            String string;
                            String string2;
                            Log.i(TdPajeroCan.TAG, "switchAirTemp:leftTemp " + leftTemp + " rightTemp  " + rightTemp + " rearLeftTemp  " + rearLeftTemp);
                            if (TdPajeroCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (leftTemp == 0) {
                                    string = TdPajeroCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (leftTemp == 31) {
                                    string = TdPajeroCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (leftTemp > 0 && leftTemp < 31) {
                                    string = ((leftTemp * 0.5f) + 17.5f) + "℃";
                                } else if (leftTemp <= 32 || leftTemp >= 39) {
                                    string = "";
                                } else {
                                    string = (((double) (leftTemp - 3)) * 0.5d) + "℃";
                                }
                            } else if (leftTemp == 0) {
                                string = TdPajeroCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (leftTemp == 31) {
                                string = TdPajeroCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (leftTemp > 0 && leftTemp < 31) {
                                string = (leftTemp + 64) + "°F";
                            } else if (leftTemp <= 32 || leftTemp >= 39) {
                                string = "";
                            } else {
                                string = (leftTemp + 26) + "°F";
                            }
                            if (!TdPajeroCan.this.mCarAirState.bAirOn) {
                                string = "";
                            }
                            TdPajeroCan.this.mCarAirState.m_byLeftTemp = string;
                            Log.i(TdPajeroCan.TAG, "switchAirTemp: " + TdPajeroCan.this.mCarAirState.m_byLeftTemp + "mCarAirState.bAirOn  " + TdPajeroCan.this.mCarAirState.bAirOn);
                            if (TdPajeroCan.this.mCarAirState.m_byTempUnit == 0) {
                                if (rightTemp == 0) {
                                    string2 = TdPajeroCan.this.mContext.getString(R.string.lbl_lo);
                                } else if (rightTemp == 31) {
                                    string2 = TdPajeroCan.this.mContext.getString(R.string.lbl_hi);
                                } else if (rightTemp > 0 && rightTemp < 31) {
                                    string2 = ((rightTemp * 0.5f) + 17.5f) + "℃";
                                } else if (rightTemp <= 32 || rightTemp >= 39) {
                                    string2 = "";
                                } else {
                                    string2 = (((double) (rightTemp - 3)) * 0.5d) + "℃";
                                }
                            } else if (rightTemp == 0) {
                                string2 = TdPajeroCan.this.mContext.getString(R.string.lbl_lo);
                            } else if (rightTemp == 31) {
                                string2 = TdPajeroCan.this.mContext.getString(R.string.lbl_hi);
                            } else if (rightTemp > 0 && rightTemp < 31) {
                                string2 = (rightTemp + 64) + "°F";
                            } else if (rightTemp <= 32 || rightTemp >= 39) {
                                string2 = "";
                            } else {
                                string2 = (rightTemp + 26) + "°F";
                            }
                            TdPajeroCan.this.mCarAirState.m_byRighTemp = TdPajeroCan.this.mCarAirState.bAirOn ? string2 : "";
                        }

                        public void OnHandleCanAMPInfoCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanTPMSInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 16) {
                                return;
                            }
                            TdPajeroCan.m_stBasicInfo.bFAD = bydata[3] & 255;
                            TdPajeroCan.m_stBasicInfo.bBAL = bydata[4] & 255;
                            TdPajeroCan.m_stBasicInfo.bEQUALIZER = bydata[5] & 255;
                            TdPajeroCan.m_stBasicInfo.bBASS = bydata[6] & 255;
                            TdPajeroCan.m_stBasicInfo.bTRE = bydata[7] & 255;
                            TdPajeroCan.m_stBasicInfo.bMID = bydata[8] & 255;
                            TdPajeroCan.m_stBasicInfo.bPUNCH = bydata[9] & 255;
                            TdPajeroCan.m_stBasicInfo.bVOL = bydata[10] & 255;
                            TdPajeroCan.m_stBasicInfo.bSurroundType = bydata[11] & 255;
                            TdPajeroCan.m_stBasicInfo.bListeningPosition = bydata[12] & 255;
                            TdPajeroCan.m_stBasicInfo.bPrimidiaHD = bydata[13] & 255;
                            TdPajeroCan.m_stBasicInfo.bSCV = bydata[14] & 255;
                            TdPajeroCan.m_stBasicInfo.bDolbyVolume = bydata[15] & 255;
                            if ((bydata[16] & 1) > 0) {
                                TdPajeroCan.m_stBasicInfo.bAMPState = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bAMPState = true;
                            }
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                            int i = TdPajeroCan.m_stBasicInfo.bVOL;
                            Intent intent = new Intent(EventUtils.CAR_MAIN_VOL_EVT);
                            intent.putExtra(EventUtils.CAR_MAIN_VOL_EVT_TRA, i);
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanSpeedInfoCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TdPajeroCan.this.iCarSpeed = (((bydata[4] & 255) * 256) + (bydata[3] & 255)) / 100;
                            byte[] bArr = {(byte) TdPajeroCan.this.iCarSpeed, TdPajeroCan.this.byEngineSpeedH, TdPajeroCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanRoateSpeedInfoCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanRoateSpeedInfoCmd: " + EventUtils.bytesToHexString(bydata));
                            TdPajeroCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            TdPajeroCan.this.byEngineSpeedL = (byte) (bydata[3] & 255);
                            byte[] bArr = {(byte) TdPajeroCan.this.iCarSpeed, TdPajeroCan.this.byEngineSpeedH, TdPajeroCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanBasicStatusCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "OnHandleCanBasicStatusCmd: " + EventUtils.bytesToHexString(bydata));
                            BaseCan.mbyDoorData = (byte) (bydata[3] & 241);
                            if ((bydata[3] & 128) > 0) {
                                TdPajeroCan.m_stBasicInfo.bDoorFRightOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bDoorFRightOn = false;
                            }
                            if ((bydata[3] & 64) > 0) {
                                TdPajeroCan.m_stBasicInfo.bDoorFLeftOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bDoorFLeftOn = false;
                            }
                            if ((bydata[3] & 32) > 0) {
                                TdPajeroCan.m_stBasicInfo.bDoorRRightOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bDoorRRightOn = false;
                            }
                            if ((bydata[3] & 16) > 0) {
                                TdPajeroCan.m_stBasicInfo.bDoorRLeftOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bDoorRLeftOn = false;
                            }
                            if ((bydata[3] & 8) > 0) {
                                TdPajeroCan.m_stBasicInfo.bBCMCoverOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bBCMCoverOn = false;
                            }
                            if ((bydata[3] & 4) > 0) {
                                TdPajeroCan.m_stBasicInfo.bFrontCoverOn = true;
                            } else {
                                TdPajeroCan.m_stBasicInfo.bFrontCoverOn = false;
                            }
                            if (TdPajeroCan.m_stBasicInfo.bDoorFLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 7) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 7) & 255);
                            }
                            if (TdPajeroCan.m_stBasicInfo.bDoorFRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 6) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 6) & 255);
                            }
                            if (TdPajeroCan.m_stBasicInfo.bDoorRLeftOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 5) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 5) & 255);
                            }
                            if (TdPajeroCan.m_stBasicInfo.bDoorRRightOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 4) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 4) & 255);
                            }
                            if (TdPajeroCan.m_stBasicInfo.bBCMCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 3) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 3) & 255);
                            }
                            if (TdPajeroCan.m_stBasicInfo.bFrontCoverOn) {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_ON(BaseCan.mbyDoorData, 2) & 255);
                            } else {
                                BaseCan.mbyDoorData = (byte) (BaseCan.BIT_OFF(BaseCan.mbyDoorData, 2) & 255);
                            }
                            if ((bydata[3] & 1) <= 0 || BaseCan.mbyDoorDataOld == BaseCan.mbyDoorData) {
                                return;
                            }
                            BaseCan.mbyDoorDataOld = BaseCan.mbyDoorData;
                            Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
                            intent.putExtra(EventUtils.CAR_DOOR_DATA, BaseCan.mbyDoorData);
                            Log.i(TdPajeroCan.TAG, "OnHandleCanBasicStatusCmd: " + ((int) BaseCan.mbyDoorData));
                            TdPajeroCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanKeyCmd(byte[] bydata) {
                            Log.i(TdPajeroCan.TAG, "***OnHandleCanKeyCmd***: " + EventUtils.bytesToHexString(bydata));
                            if (bydata[4] == 1) {
                                BaseCan.iCAN_RECE_BUTTON_FLAG = 0;
                                BaseCan.receive_can_key_time = 0;
                                if (bydata[3] != 0) {
                                    BaseCan.iCanCar_button = bydata[3] & 255;
                                    Log.i(TdPajeroCan.TAG, "iCanCar_button == " + BaseCan.iCanCar_button);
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
                                } else {
                                    BaseCan.g_byKeyVal = 0;
                                }
                            }
                            if (BaseCan.iCAN_RECE_BUTTON_FLAG != 0 || BaseCan.g_byKeyVal == 0) {
                                return;
                            }
                            Log.i(TdPajeroCan.TAG, "Can key Num == " + BaseCan.g_byKeyVal);
                            if (BaseCan.mApp != null) {
                                TdPajeroCan.this.sendBroadcastCanKeyExtra(BaseCan.mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", BaseCan.g_byKeyVal);
                            }
                            BaseCan.g_byKeyVal = 0;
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

    public boolean tempEndWithF(String strTemp) {
        return !TextUtils.isEmpty(strTemp) && (strTemp.endsWith("F") || strTemp.endsWith("f") || strTemp.endsWith("Ｆ") || strTemp.endsWith("ｆ") || strTemp.endsWith("℉"));
    }

    private void setAirFanLevel8(int level) {
        HorizonSeekBar horizonSeekBar;
        if (this.mCarAirView == null || (horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbAirLevel)) == null) {
            return;
        }
        horizonSeekBar.setMax(8);
        if (level >= 9) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + level);
        }
        horizonSeekBar.setProgress(level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCanAirInfo() {
        boolean z;
        String strLoadTempText = this.mCarAirState.m_byLeftTemp;
        String strLoadTempText2 = this.mCarAirState.m_byRighTemp;
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        if (!tempEndWithF(this.mCarAirState.m_byLeftTemp)) {
            strLoadTempText = EventUtils.LoadTempText(this.mContext, this.mCarAirState.m_byLeftTemp, this.mbTmpUnitC);
        }
        if (tempView != null) {
            tempView.setText(strLoadTempText);
        }
        if (!tempEndWithF(this.mCarAirState.m_byRighTemp)) {
            strLoadTempText2 = EventUtils.LoadTempText(this.mContext, this.mCarAirState.m_byRighTemp, this.mbTmpUnitC);
        }
        if (tempView2 != null) {
            tempView2.setText(strLoadTempText2);
        }
        setAirFanLevel8(this.mCarAirState.byFunStrength);
        this.mCarAirState.byMaxFunStrengthStall = 8;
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
