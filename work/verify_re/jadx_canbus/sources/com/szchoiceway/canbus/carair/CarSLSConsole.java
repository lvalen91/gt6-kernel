package com.szchoiceway.canbus.carair;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.Base.BaseCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class CarSLSConsole extends BaseCan {
    public static final String ACTION_SLS_GREETING = "com.szchoiceway.eventcenter.EventUtils.ACTION_SLS_GREETING";
    public static final String CAN_SLS_DATA = "CAN_SLS_DATA";
    public static final String CAN_SLS_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SLS_DATA_EVT";
    private static final String TAG = "CarSLSConsole";
    private static final int WHAT_BT_STATE = 4102;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    private static final int WHAT_CONNECT_SRV = 4103;
    private static final int WHAT_REFRESH_AMP = 4104;
    private static final int WHAT_REFRESH_USER_SET = 4105;
    private static final int WHAT_SHOW_WND = 4099;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    public byte SLS_AM1;
    public byte SLS_AM2;
    public byte SLS_BT;
    public byte SLS_CD;
    public byte SLS_FM1;
    public byte SLS_FM2;
    public byte SLS_FM3;
    public byte SLS_MOVIE;
    public byte SLS_MUSIC;
    public byte SLS_OTHER;
    private byte[] mAmpData;
    private Button mBtnSoundEffect;
    private Button mBtnUserSet;
    private View mCurPageView;
    private int mCurPageViewRes;
    private boolean mDoorAutoUnlockOnOff;
    private boolean mLockedAllDoorOnOff;
    private AirSrvModule mModule;
    private boolean mNotKeyUnlockOnOff;
    private boolean mOutsideLightDelayOnOff;
    private boolean mRemoteStartOnOff;
    private TextView mTvCurVol;
    private byte[] mUserData;
    private boolean mUserSetOnOff;
    private byte[] mWelGreetingData;
    private Handler mhandler;
    private RelativeLayout mlytParent;

    private void initView() {
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnClickListener
    public void onClick(View v) {
    }

    public CarSLSConsole(Context context) {
        super(context);
        this.mModule = new AirSrvModule();
        this.mCurPageView = null;
        this.mCurPageViewRes = 0;
        this.mlytParent = null;
        this.mAmpData = new byte[8];
        this.mUserData = new byte[8];
        this.mWelGreetingData = new byte[16];
        this.mTvCurVol = null;
        this.mDoorAutoUnlockOnOff = false;
        this.mNotKeyUnlockOnOff = false;
        this.mLockedAllDoorOnOff = false;
        this.mOutsideLightDelayOnOff = false;
        this.mRemoteStartOnOff = false;
        this.mUserSetOnOff = false;
        this.mBtnSoundEffect = null;
        this.mBtnUserSet = null;
        this.SLS_AM1 = (byte) 0;
        this.SLS_AM2 = (byte) 1;
        this.SLS_FM1 = (byte) 2;
        this.SLS_FM2 = (byte) 3;
        this.SLS_FM3 = (byte) 4;
        this.SLS_CD = (byte) 5;
        this.SLS_MUSIC = (byte) 6;
        this.SLS_MOVIE = (byte) 7;
        this.SLS_BT = (byte) 8;
        this.SLS_OTHER = (byte) 9;
        this.mhandler = new Handler() { // from class: com.szchoiceway.canbus.carair.CarSLSConsole.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == CarSLSConsole.WHAT_REFRESH_AMP) {
                    CarSLSConsole.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                } else {
                    if (i != CarSLSConsole.WHAT_REFRESH_USER_SET) {
                        return;
                    }
                    CarSLSConsole.this.mContext.sendBroadcastAsUser(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"), UserHandle.ALL);
                }
            }
        };
        initCarConsole();
        registerReceiver();
        this.mhandler.sendEmptyMessageDelayed(4103, 1000L);
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.unregisterReceiver();
        }
        this.mhandler.removeCallbacksAndMessages(null);
        Log.i(TAG, "onDestroy");
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void setAccSleepStatus(int iStatus) {
        Log.i(TAG, "setAccSleepStatus = " + iStatus);
        if (iStatus == 1) {
            this.bFirstPowerOn = true;
            bFirstRecAir = true;
            this.mhandler.removeMessages(4103);
            this.mhandler.sendEmptyMessageDelayed(4103, 3000L);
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
            initCarConsole();
        }
    }

    @Override // com.szchoiceway.canbus.Base.BaseCan, android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        v.getId();
        return false;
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

    private void initCarConsole() {
        initView();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.CAN_SLS_DATA_EVT");
        intentFilter.addAction(EventUtils.SHOW_CAR_AIR_EVT);
        intentFilter.addAction(EventUtils.WND_IN_TOP_EVENT);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_STATUS);
        intentFilter.addAction(EventUtils.HBCP_EVT_HSHF_GET_STATUS);
        intentFilter.addAction(ACTION_SLS_GREETING);
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT");
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        intentFilter.addAction(EventUtils.BROADCAST_VALID_MODE_EVT);
        intentFilter.addAction(EventUtils.CAN_CAR_CONSOLE_EVT);
        this.mContext.registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModule);
    }

    class AirSrvModule extends BroadcastReceiver {
        AirSrvModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.CAN_SLS_DATA_EVT")) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("CAN_SLS_DATA");
                if (byteArrayExtra == null || byteArrayExtra.length <= 2) {
                    return;
                }
                switch (byteArrayExtra[0] & 255) {
                    case 43:
                        ArrayCopyUtil.arraycopy(byteArrayExtra, 2, CarSLSConsole.m_stBasicInfo.mAmpData, 0, Math.min(CarSLSConsole.m_stBasicInfo.mAmpData.length, byteArrayExtra.length - 2));
                        CarSLSConsole.this.mhandler.removeMessages(CarSLSConsole.WHAT_REFRESH_AMP);
                        CarSLSConsole.this.mhandler.sendEmptyMessage(CarSLSConsole.WHAT_REFRESH_AMP);
                        break;
                    case 44:
                        ArrayCopyUtil.arraycopy(byteArrayExtra, 2, CarSLSConsole.m_stBasicInfo.mUserData, 0, Math.min(CarSLSConsole.m_stBasicInfo.mUserData.length, byteArrayExtra.length - 2));
                        CarSLSConsole.this.mhandler.removeMessages(CarSLSConsole.WHAT_REFRESH_USER_SET);
                        CarSLSConsole.this.mhandler.sendEmptyMessage(CarSLSConsole.WHAT_REFRESH_USER_SET);
                        break;
                    case 45:
                        ArrayCopyUtil.arraycopy(byteArrayExtra, 2, CarSLSConsole.m_stBasicInfo.mWelGreetingData, 0, Math.min(CarSLSConsole.m_stBasicInfo.mWelGreetingData.length, byteArrayExtra.length));
                        break;
                }
                return;
            }
            if (action.equals(EventUtils.MCU_CAR_AIR_CLICK)) {
                CarSLSConsole.this.mBaseHandler.removeMessages(4097);
                CarSLSConsole.this.mBaseHandler.sendEmptyMessageDelayed(4097, 12000L);
                return;
            }
            if (action.equals(EventUtils.SHOW_CAR_AIR_EVT)) {
                CarSLSConsole.this.mhandler.sendEmptyMessage(4099);
                return;
            }
            if (action.equals(EventUtils.WND_IN_TOP_EVENT)) {
                return;
            }
            if (action.equals(EventUtils.HBCP_EVT_HSHF_STATUS) || action.equals(EventUtils.HBCP_EVT_HSHF_GET_STATUS)) {
                CarSLSConsole.this.mBTConnectState = intent.getIntExtra("com.szchoiceway.btsuite.DATA_INT", 0);
                CarSLSConsole.this.mhandler.sendEmptyMessage(4102);
                return;
            }
            if (action.equals(CarSLSConsole.ACTION_SLS_GREETING)) {
                CarSLSConsole.this.mhandler.sendEmptyMessageDelayed(4099, 1000L);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT")) {
                CarSLSConsole.this.SendRadioInfo(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
                return;
            }
            if (action.equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                return;
            }
            if (action.equals(EventUtils.BROADCAST_VALID_MODE_EVT)) {
                try {
                    if (BaseCan.mApp == null || BaseCan.mApp.getEvtService() == null) {
                        return;
                    }
                    int validMode = BaseCan.mApp.getEvtService().getValidMode();
                    Log.i(CarSLSConsole.TAG, "****iValidMode**** == " + validMode);
                    CarSLSConsole.this.SendMediaInfo(validMode);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            action.equals(EventUtils.CAN_CAR_CONSOLE_EVT);
        }
    }

    public void sendAmplifierKey(int key) {
        Log.i(TAG, "sendAmplifierKey:" + key);
        byte[] bArr = new byte[7];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -128;
        bArr[3] = 2;
        bArr[4] = (byte) (key & 255);
        bArr[5] = 0;
        bArr[6] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5]);
        sendCanbusData(bArr);
    }

    public void sendUserSpecKey(int key) {
        Log.i(TAG, "sendUserSpecKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -127;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void sendUserGreetings(byte[] byDataGreetings) {
        byte[] bArr = new byte[17];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = EventUtils.CMD_DISC_AUTO_IN;
        bArr[3] = 16;
        byte b = (byte) (bArr[2] + bArr[3]);
        for (int i = 0; i <= 15; i++) {
            if (byDataGreetings.length - 1 >= i) {
                int i2 = i + 4;
                bArr[i2] = byDataGreetings[i];
                b = (byte) (b + bArr[i2]);
            }
        }
        bArr[16] = b;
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

    public void SendRadioInfo(int iMode) {
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                byte[] bArr = new byte[9];
                bArr[0] = -1;
                bArr[1] = 85;
                bArr[2] = -108;
                bArr[3] = 4;
                byte[] bArr2 = {4, 5, 6, 1, 2};
                int radioNum = mApp.getEvtService().getRadioNum();
                if (radioNum < 0) {
                    radioNum = 0;
                }
                if (radioNum >= 5) {
                    radioNum = 4;
                }
                bArr[4] = bArr2[radioNum];
                bArr[5] = (byte) ((mApp.getEvtService().getRadioNum() + 1) & 255);
                bArr[6] = (byte) ((mApp.getEvtService().getRadioFreq() >> 8) & 255);
                bArr[7] = (byte) (mApp.getEvtService().getRadioFreq() & 255);
                bArr[8] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7]);
                sendCanbusData(bArr);
                sendCurSourceState(new byte[]{this.SLS_FM1, this.SLS_FM2, this.SLS_FM3, this.SLS_AM1, this.SLS_AM2}[radioNum]);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendMediaInfo(int iMode) {
        if (iMode == EventUtils.eSrcMode.SRC_BT.getIntValue()) {
            sendCurSourceState(this.SLS_BT);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
            sendCurSourceState(this.SLS_BT);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_PHONELINK.getIntValue()) {
            sendCurSourceState(this.SLS_BT);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_CMMB.getIntValue() || iMode == EventUtils.eSrcMode.SRC_TV.getIntValue()) {
            sendCurSourceState(this.SLS_OTHER);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
            sendCurSourceState(this.SLS_MOVIE);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
            sendCurSourceState(this.SLS_MUSIC);
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
            sendCurSourceState(this.SLS_OTHER);
        } else if (iMode == EventUtils.eSrcMode.SRC_DVD.getIntValue()) {
            sendCurSourceState(this.SLS_CD);
        } else {
            sendCurSourceState(this.SLS_OTHER);
        }
    }

    public void sendCurSourceState(byte source) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -110;
        bArr[3] = 1;
        bArr[4] = source;
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public static stBasicInfo GetstBasicInfo() {
        return m_stBasicInfo;
    }
}
