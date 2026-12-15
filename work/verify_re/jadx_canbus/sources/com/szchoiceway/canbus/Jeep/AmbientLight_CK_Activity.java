package com.szchoiceway.canbus.Jeep;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class AmbientLight_CK_Activity extends Activity implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener, SeekBar.OnSeekBarChangeListener {
    private static String TAG = "AmbientLight_CK_Activity";
    public static final int WHAT_REFRESH_UI1 = 4097;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    SeekBar mBlueSeekBar;
    SeekBar mGreenSeekBar;
    SeekBar mRedSeekBar;
    private boolean mInitVar = false;
    private CanApp mApp = null;
    private SysProviderOpt mProvider = null;
    private consoleModule mModule = new consoleModule();
    private int mCarType = 0;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;
    private int mR_Progress = 0;
    private int mG_Progress = 0;
    private int mB_Progress = 0;
    private EventUtils.LongClickThread mBtnDelLongClick = null;
    private RelativeLayout mLytPagae1 = null;
    private RelativeLayout mLytPagae2 = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.AmbientLight_CK_Activity.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4097) {
                return;
            }
            AmbientLight_CK_Activity.this.getCarAmbInofo((byte[]) msg.obj);
            AmbientLight_CK_Activity.this.OnRefreshSetInofo();
        }
    };

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCarType = 0;
        this.mCarType = this.mApp.getCanCarType();
        this.mLogoType = this.mApp.getLogoType();
        this.mCustomerType = this.mApp.getmCustomerType();
        this.mAirSupplierID = this.mApp.getAirSupplierID();
        setContentView(R.layout.activity_fenweideng_cheku_main);
        this.mInitVar = true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.AmbientLight_CK_Activity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(AmbientLight_CK_Activity.TAG, "Thread run");
                    AmbientLight_CK_Activity.this.registerReceiver();
                    if (AmbientLight_CK_Activity.this.mAirSupplierID == 25 && (AmbientLight_CK_Activity.this.mLogoType == 137 || AmbientLight_CK_Activity.this.mLogoType == 138 || AmbientLight_CK_Activity.this.mLogoType == 136 || AmbientLight_CK_Activity.this.mCarType == 254)) {
                        AmbientLight_CK_Activity.this.SendCmdLstToCanbus(new byte[]{-112, 2, 95, 0});
                    } else {
                        AmbientLight_CK_Activity.this.SendCmdLstToCanbus(new byte[]{-112, 1, 95});
                    }
                    AmbientLight_CK_Activity.this.initView();
                    AmbientLight_CK_Activity.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        finish();
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Log.i(TAG, "onDestroy");
        unregisterReceiver();
        this.mhandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initView() {
        int[] iArr = {R.id.LED_Red, R.id.LED_Yellow, R.id.LED_Blue, R.id.LED_LtBlue, R.id.LED_Org, R.id.LED_LtGreen, R.id.LED_Green, R.id.LED_White};
        for (int i = 0; i < 8; i++) {
            View viewFindViewById = findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.rdbCarSpeed, R.id.rdbRelatedSpeed, R.id.rdbThrottle, R.id.rdbRadar, R.id.rdb7ColorGradient, R.id.rdb7ColorJump, R.id.rdb3ColorGradient, R.id.rdb3ColorJump, R.id.rdbBlue, R.id.rdbRed, R.id.rdbGreen, R.id.rdbYellow, R.id.rdbOrange, R.id.rdbPink, R.id.rdbPurple, R.id.rdbSkyBlue, R.id.rdbDarkGreen, R.id.rdbWhite};
        for (int i2 = 0; i2 < 18; i2++) {
            View viewFindViewById2 = findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        int[] iArr3 = {R.id.LED_RedUp, R.id.LED_RedDown, R.id.LED_BlueUp, R.id.LED_BlueDown, R.id.LED_GreenUp, R.id.LED_GreenDown};
        for (int i3 = 0; i3 < 6; i3++) {
            View viewFindViewById3 = findViewById(iArr3[i3]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnTouchListener(this);
            }
        }
        SeekBar seekBar = (SeekBar) findViewById(R.id.RedSeekBar);
        this.mRedSeekBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
        }
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.GreenSeekBar);
        this.mGreenSeekBar = seekBar2;
        if (seekBar2 != null) {
            seekBar2.setOnSeekBarChangeListener(this);
        }
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.BlueSeekBar);
        this.mBlueSeekBar = seekBar3;
        if (seekBar3 != null) {
            seekBar3.setOnSeekBarChangeListener(this);
        }
        this.mLytPagae1 = (RelativeLayout) findViewById(R.id.LytPagae1);
        this.mLytPagae2 = (RelativeLayout) findViewById(R.id.LytPagae2);
    }

    public void setSeekBar() {
        SeekBar seekBar = this.mRedSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(this.mR_Progress);
        }
        SeekBar seekBar2 = this.mGreenSeekBar;
        if (seekBar2 != null) {
            seekBar2.setProgress(this.mG_Progress);
        }
        SeekBar seekBar3 = this.mBlueSeekBar;
        if (seekBar3 != null) {
            seekBar3.setProgress(this.mB_Progress);
        }
    }

    public void SendDvdIR(int r, int g, int b, int iAuto) {
        byte[] bArr = {73, 19, (byte) r, (byte) g, (byte) b, (byte) iAuto};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void SendCmdtoCan(int iCmd, int iValue) {
        Log.i(TAG, "SendCmdtoCan iCmd = " + iCmd + ", iValue = " + iValue);
        byte[] bArr = {-33, 2, 1, 1};
        bArr[2] = (byte) iCmd;
        bArr[3] = (byte) iValue;
        SendCmdLstToCanbus(bArr);
    }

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
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.LED_BlueDown /* -1609956074 */:
                int i = m_stBasicInfo.iBValue;
                if (i > 0) {
                    i--;
                }
                SendCmdtoCan(12, i);
                break;
            case R.id.LED_BlueUp /* -1609956073 */:
                int i2 = m_stBasicInfo.iBValue;
                if (i2 < 31) {
                    i2++;
                }
                SendCmdtoCan(12, i2);
                break;
            case R.id.LED_GreenDown /* -1609956071 */:
                int i3 = m_stBasicInfo.iGValue;
                if (i3 > 0) {
                    i3--;
                }
                SendCmdtoCan(11, i3);
                break;
            case R.id.LED_GreenUp /* -1609956070 */:
                int i4 = m_stBasicInfo.iGValue;
                if (i4 < 31) {
                    i4++;
                }
                SendCmdtoCan(11, i4);
                break;
            case R.id.LED_RedDown /* -1609956063 */:
                int i5 = m_stBasicInfo.iRValue;
                if (i5 > 0) {
                    i5--;
                }
                SendCmdtoCan(10, i5);
                break;
            case R.id.LED_RedUp /* -1609956062 */:
                int i6 = m_stBasicInfo.iRValue;
                if (i6 < 31) {
                    i6++;
                }
                SendCmdtoCan(10, i6);
                break;
            case R.id.rdb3ColorGradient /* -1609953245 */:
                SendCmdtoCan(7, !m_stBasicInfo.bAuto3ColorGradient ? 1 : 0);
                break;
            case R.id.rdb3ColorJump /* -1609953244 */:
                SendCmdtoCan(8, !m_stBasicInfo.bAuto3ColorJump ? 1 : 0);
                break;
            case R.id.rdb7ColorGradient /* -1609953243 */:
                SendCmdtoCan(5, !m_stBasicInfo.bAuto7ColorGradient ? 1 : 0);
                break;
            case R.id.rdb7ColorJump /* -1609953242 */:
                SendCmdtoCan(6, !m_stBasicInfo.bAuto7ColorJump ? 1 : 0);
                break;
            case R.id.rdbBlue /* -1609953213 */:
                SendCmdtoCan(9, 1);
                break;
            case R.id.rdbCarSpeed /* -1609953209 */:
                SendCmdtoCan(1, !m_stBasicInfo.bLightSpeed ? 1 : 0);
                break;
            case R.id.rdbDarkGreen /* -1609953202 */:
                SendCmdtoCan(9, 9);
                break;
            case R.id.rdbGreen /* -1609953183 */:
                SendCmdtoCan(9, 3);
                break;
            case R.id.rdbOrange /* -1609953137 */:
                SendCmdtoCan(9, 5);
                break;
            case R.id.rdbPink /* -1609953133 */:
                SendCmdtoCan(9, 6);
                break;
            case R.id.rdbPurple /* -1609953122 */:
                SendCmdtoCan(9, 7);
                break;
            case R.id.rdbRadar /* -1609953121 */:
                SendCmdtoCan(4, !m_stBasicInfo.bLightRadar ? 1 : 0);
                break;
            case R.id.rdbRed /* -1609953120 */:
                SendCmdtoCan(9, 2);
                break;
            case R.id.rdbRelatedSpeed /* -1609953119 */:
                SendCmdtoCan(2, !m_stBasicInfo.bLightRotateSpeed ? 1 : 0);
                break;
            case R.id.rdbSkyBlue /* -1609953109 */:
                SendCmdtoCan(9, 8);
                break;
            case R.id.rdbThrottle /* -1609953086 */:
                SendCmdtoCan(3, !m_stBasicInfo.bLightAccelerator ? 1 : 0);
                break;
            case R.id.rdbWhite /* -1609953056 */:
                SendCmdtoCan(9, 10);
                break;
            case R.id.rdbYellow /* -1609953054 */:
                SendCmdtoCan(9, 4);
                break;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        switch (v.getId()) {
            case R.id.LED_BlueDown /* -1609956074 */:
                int i = m_stBasicInfo.iBValue;
                if (i > 0) {
                    i--;
                }
                SendCmdtoCan(12, i);
                break;
            case R.id.LED_BlueUp /* -1609956073 */:
                int i2 = m_stBasicInfo.iBValue;
                if (i2 < 31) {
                    i2++;
                }
                SendCmdtoCan(12, i2);
                break;
            case R.id.LED_GreenDown /* -1609956071 */:
                int i3 = m_stBasicInfo.iGValue;
                if (i3 > 0) {
                    i3--;
                }
                SendCmdtoCan(11, i3);
                break;
            case R.id.LED_GreenUp /* -1609956070 */:
                int i4 = m_stBasicInfo.iGValue;
                if (i4 < 31) {
                    i4++;
                }
                SendCmdtoCan(11, i4);
                break;
            case R.id.LED_RedDown /* -1609956063 */:
                int i5 = m_stBasicInfo.iRValue;
                if (i5 > 0) {
                    i5--;
                }
                SendCmdtoCan(10, i5);
                break;
            case R.id.LED_RedUp /* -1609956062 */:
                int i6 = m_stBasicInfo.iRValue;
                if (i6 < 31) {
                    i6++;
                }
                SendCmdtoCan(10, i6);
                break;
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return true;
        }
        EventUtils.LongClickThread longClickThread3 = this.mBtnDelLongClick;
        if (longClickThread3 != null) {
            return longClickThread3.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser) {
            int id = seekBar.getId();
            if (id == R.id.BlueSeekBar) {
                SendCmdtoCan(12, progress);
            } else if (id == R.id.GreenSeekBar) {
                SendCmdtoCan(11, progress);
            } else {
                if (id != R.id.RedSeekBar) {
                    return;
                }
                SendCmdtoCan(10, progress);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        Log.i(TAG, "onStopTrackingTouch progress = " + progress);
        int id = seekBar.getId();
        if (id == R.id.BlueSeekBar) {
            SendCmdtoCan(12, progress);
        } else if (id == R.id.GreenSeekBar) {
            SendCmdtoCan(11, progress);
        } else {
            if (id != R.id.RedSeekBar) {
                return;
            }
            SendCmdtoCan(10, progress);
        }
    }

    public void getCarAmbInofo(byte[] byData) {
        Log.i(TAG, "getCarAmbInofo: " + EventUtils.bytesToHexString(byData));
        if (byData.length < 7) {
            return;
        }
        if ((byData[3] & 128) > 0) {
            m_stBasicInfo.bLightSpeed = true;
        } else {
            m_stBasicInfo.bLightSpeed = false;
        }
        if ((byData[3] & 64) > 0) {
            m_stBasicInfo.bLightRotateSpeed = true;
        } else {
            m_stBasicInfo.bLightRotateSpeed = false;
        }
        if ((byData[3] & 32) > 0) {
            m_stBasicInfo.bLightAccelerator = true;
        } else {
            m_stBasicInfo.bLightAccelerator = false;
        }
        if ((byData[3] & 16) > 0) {
            m_stBasicInfo.bLightRadar = true;
        } else {
            m_stBasicInfo.bLightRadar = false;
        }
        if ((byData[3] & 8) > 0) {
            m_stBasicInfo.bAuto7ColorGradient = true;
        } else {
            m_stBasicInfo.bAuto7ColorGradient = false;
        }
        if ((byData[3] & 4) > 0) {
            m_stBasicInfo.bAuto7ColorJump = true;
        } else {
            m_stBasicInfo.bAuto7ColorJump = false;
        }
        if ((byData[3] & 2) > 0) {
            m_stBasicInfo.bAuto3ColorGradient = true;
        } else {
            m_stBasicInfo.bAuto3ColorGradient = false;
        }
        if ((byData[3] & 1) > 0) {
            m_stBasicInfo.bAuto3ColorJump = true;
        } else {
            m_stBasicInfo.bAuto3ColorJump = false;
        }
        m_stBasicInfo.iFixedColorSet = byData[4] & 255;
        m_stBasicInfo.iRValue = byData[5] & 255;
        m_stBasicInfo.iGValue = byData[6] & 255;
        m_stBasicInfo.iBValue = byData[7] & 255;
    }

    public void OnRefreshSetInofo() {
        RadioButton radioButton = (RadioButton) findViewById(R.id.rdbCarSpeed);
        if (radioButton != null) {
            radioButton.setChecked(m_stBasicInfo.bLightSpeed);
        }
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rdbRelatedSpeed);
        if (radioButton2 != null) {
            radioButton2.setChecked(m_stBasicInfo.bLightRotateSpeed);
        }
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.rdbThrottle);
        if (radioButton3 != null) {
            radioButton3.setChecked(m_stBasicInfo.bLightAccelerator);
        }
        RadioButton radioButton4 = (RadioButton) findViewById(R.id.rdbRadar);
        if (radioButton4 != null) {
            radioButton4.setChecked(m_stBasicInfo.bLightRadar);
        }
        RadioButton radioButton5 = (RadioButton) findViewById(R.id.rdb7ColorGradient);
        if (radioButton5 != null) {
            radioButton5.setChecked(m_stBasicInfo.bAuto7ColorGradient);
        }
        RadioButton radioButton6 = (RadioButton) findViewById(R.id.rdb7ColorJump);
        if (radioButton6 != null) {
            radioButton6.setChecked(m_stBasicInfo.bAuto7ColorJump);
        }
        RadioButton radioButton7 = (RadioButton) findViewById(R.id.rdb3ColorGradient);
        if (radioButton7 != null) {
            radioButton7.setChecked(m_stBasicInfo.bAuto3ColorGradient);
        }
        RadioButton radioButton8 = (RadioButton) findViewById(R.id.rdb3ColorJump);
        if (radioButton8 != null) {
            radioButton8.setChecked(m_stBasicInfo.bAuto3ColorJump);
        }
        RadioButton radioButton9 = (RadioButton) findViewById(R.id.rdbBlue);
        if (radioButton9 != null) {
            radioButton9.setChecked(m_stBasicInfo.iFixedColorSet == 1);
        }
        RadioButton radioButton10 = (RadioButton) findViewById(R.id.rdbRed);
        if (radioButton10 != null) {
            radioButton10.setChecked(m_stBasicInfo.iFixedColorSet == 2);
        }
        RadioButton radioButton11 = (RadioButton) findViewById(R.id.rdbGreen);
        if (radioButton11 != null) {
            radioButton11.setChecked(m_stBasicInfo.iFixedColorSet == 3);
        }
        RadioButton radioButton12 = (RadioButton) findViewById(R.id.rdbYellow);
        if (radioButton12 != null) {
            radioButton12.setChecked(m_stBasicInfo.iFixedColorSet == 4);
        }
        RadioButton radioButton13 = (RadioButton) findViewById(R.id.rdbOrange);
        if (radioButton13 != null) {
            radioButton13.setChecked(m_stBasicInfo.iFixedColorSet == 5);
        }
        RadioButton radioButton14 = (RadioButton) findViewById(R.id.rdbPink);
        if (radioButton14 != null) {
            radioButton14.setChecked(m_stBasicInfo.iFixedColorSet == 6);
        }
        RadioButton radioButton15 = (RadioButton) findViewById(R.id.rdbPurple);
        if (radioButton15 != null) {
            radioButton15.setChecked(m_stBasicInfo.iFixedColorSet == 7);
        }
        RadioButton radioButton16 = (RadioButton) findViewById(R.id.rdbSkyBlue);
        if (radioButton16 != null) {
            radioButton16.setChecked(m_stBasicInfo.iFixedColorSet == 8);
        }
        RadioButton radioButton17 = (RadioButton) findViewById(R.id.rdbDarkGreen);
        if (radioButton17 != null) {
            radioButton17.setChecked(m_stBasicInfo.iFixedColorSet == 9);
        }
        RadioButton radioButton18 = (RadioButton) findViewById(R.id.rdbWhite);
        if (radioButton18 != null) {
            radioButton18.setChecked(m_stBasicInfo.iFixedColorSet == 10);
        }
        int i = m_stBasicInfo.iRValue;
        int i2 = m_stBasicInfo.iGValue;
        int i3 = m_stBasicInfo.iBValue;
        SeekBar seekBar = this.mRedSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(i);
        }
        SeekBar seekBar2 = this.mGreenSeekBar;
        if (seekBar2 != null) {
            seekBar2.setProgress(i2);
        }
        SeekBar seekBar3 = this.mBlueSeekBar;
        if (seekBar3 != null) {
            seekBar3.setProgress(i3);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT");
        registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                AmbientLight_CK_Activity.this.mhandler.sendMessage(AmbientLight_CK_Activity.this.mhandler.obtainMessage(4096, null));
            } else if (action.equals("CanUtils.CAN_CK_AMBIENT_LIGHT_DATA_INFO_EVT")) {
                Message messageObtainMessage = AmbientLight_CK_Activity.this.mhandler.obtainMessage(4097);
                messageObtainMessage.obj = intent.getByteArrayExtra("info1");
                AmbientLight_CK_Activity.this.mhandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mCustomerType == 2 && this.mLogoType == 137) {
        }
    }
}
