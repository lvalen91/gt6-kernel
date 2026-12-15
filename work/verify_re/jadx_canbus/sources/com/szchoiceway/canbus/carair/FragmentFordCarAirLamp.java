package com.szchoiceway.canbus.carair;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordCarAirLamp extends FragmentCanBase implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static final String TAG = "FragmentFordCarAirLamp";
    SeekBar mLightSeekBar;
    private View mView = null;
    private TPMSReceiver mModule = new TPMSReceiver();
    private int mCurLamp = 0;
    private CheckBox mChkLampIceBlue = null;
    private CheckBox mChkLampOrange = null;
    private CheckBox mChkLampSoftBlue = null;
    private CheckBox mChkLampRed = null;
    private CheckBox mChkLampGreen = null;
    private CheckBox mChkLampBlue = null;
    private CheckBox mChkLampPurple = null;
    private int mLight_Progress = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.carair.FragmentFordCarAirLamp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentFordCarAirLamp.this.refreshTPMSData();
        }
    };

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_carair_lamp, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.ChkLampIceBlue);
        this.mChkLampIceBlue = checkBox;
        if (checkBox != null) {
            checkBox.setOnClickListener(this);
        }
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.ChkLampOrange);
        this.mChkLampOrange = checkBox2;
        if (checkBox2 != null) {
            checkBox2.setOnClickListener(this);
        }
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.ChkLampSoftBlue);
        this.mChkLampSoftBlue = checkBox3;
        if (checkBox3 != null) {
            checkBox3.setOnClickListener(this);
        }
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.ChkLampRed);
        this.mChkLampRed = checkBox4;
        if (checkBox4 != null) {
            checkBox4.setOnClickListener(this);
        }
        CheckBox checkBox5 = (CheckBox) view.findViewById(R.id.ChkLampGreen);
        this.mChkLampGreen = checkBox5;
        if (checkBox5 != null) {
            checkBox5.setOnClickListener(this);
        }
        CheckBox checkBox6 = (CheckBox) view.findViewById(R.id.ChkLampBlue);
        this.mChkLampBlue = checkBox6;
        if (checkBox6 != null) {
            checkBox6.setOnClickListener(this);
        }
        CheckBox checkBox7 = (CheckBox) view.findViewById(R.id.ChkLampPurple);
        this.mChkLampPurple = checkBox7;
        if (checkBox7 != null) {
            checkBox7.setOnClickListener(this);
        }
        this.mCurLamp = this.mApp.getLampIndex();
        refreshTPMSData();
        View viewFindViewById = view.findViewById(R.id.layout_f150_Brightness);
        if (this.mAirSupplierID != 11 && viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        int[] iArr = {R.id.LED_LightDown, R.id.LED_LightUp};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        this.mLight_Progress = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CAN_F150_AMBIENT_LIGHT_KEY, 0);
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.LightSeekBar);
        this.mLightSeekBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
            this.mLightSeekBar.setProgress(this.mLight_Progress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTPMSData() {
        CheckBox checkBox = this.mChkLampIceBlue;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        CheckBox checkBox2 = this.mChkLampOrange;
        if (checkBox2 != null) {
            checkBox2.setChecked(false);
        }
        CheckBox checkBox3 = this.mChkLampSoftBlue;
        if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        CheckBox checkBox4 = this.mChkLampRed;
        if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        CheckBox checkBox5 = this.mChkLampGreen;
        if (checkBox5 != null) {
            checkBox5.setChecked(false);
        }
        CheckBox checkBox6 = this.mChkLampBlue;
        if (checkBox6 != null) {
            checkBox6.setChecked(false);
        }
        CheckBox checkBox7 = this.mChkLampPurple;
        if (checkBox7 != null) {
            checkBox7.setChecked(false);
        }
        if (this.mAirSupplierID == 15 || this.mAirSupplierID == 11) {
            this.mCurLamp = this.mProvider.getRecordInteger(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, 0);
        }
        switch (this.mCurLamp) {
            case 1:
                CheckBox checkBox8 = this.mChkLampIceBlue;
                if (checkBox8 != null) {
                    checkBox8.setChecked(true);
                }
                break;
            case 2:
                CheckBox checkBox9 = this.mChkLampOrange;
                if (checkBox9 != null) {
                    checkBox9.setChecked(true);
                }
                break;
            case 3:
                CheckBox checkBox10 = this.mChkLampSoftBlue;
                if (checkBox10 != null) {
                    checkBox10.setChecked(true);
                }
                break;
            case 4:
                CheckBox checkBox11 = this.mChkLampRed;
                if (checkBox11 != null) {
                    checkBox11.setChecked(true);
                }
                break;
            case 5:
                if (this.mAirSupplierID != 15 && (this.mCarType == 162 || this.mCarType == 250 || this.mCarType == 161)) {
                    CheckBox checkBox12 = this.mChkLampGreen;
                    if (checkBox12 != null) {
                        checkBox12.setChecked(true);
                    }
                } else {
                    CheckBox checkBox13 = this.mChkLampBlue;
                    if (checkBox13 != null) {
                        checkBox13.setChecked(true);
                    }
                }
                break;
            case 6:
                if (this.mAirSupplierID != 15 && (this.mCarType == 162 || this.mCarType == 250 || this.mCarType == 161)) {
                    CheckBox checkBox14 = this.mChkLampBlue;
                    if (checkBox14 != null) {
                        checkBox14.setChecked(true);
                    }
                } else {
                    CheckBox checkBox15 = this.mChkLampGreen;
                    if (checkBox15 != null) {
                        checkBox15.setChecked(true);
                    }
                }
                break;
            case 7:
                CheckBox checkBox16 = this.mChkLampPurple;
                if (checkBox16 != null) {
                    checkBox16.setChecked(true);
                }
                break;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class TPMSReceiver extends BroadcastReceiver {
        TPMSReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            if (!intent.getAction().equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO") || (byteArrayExtra = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA")) == null || byteArrayExtra.length < 4) {
                return;
            }
            FragmentFordCarAirLamp.this.mCurLamp = byteArrayExtra[3] & 255;
            FragmentFordCarAirLamp.this.mhandler.sendEmptyMessage(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = v.getId();
        switch (id) {
            case R.id.ChkLampBlue /* -1609956314 */:
                if (this.mAirSupplierID != 15 && (this.mCarType == 162 || this.mCarType == 250 || this.mCarType == 161)) {
                    sendCarInfor(6);
                } else {
                    sendCarInfor(5);
                }
                break;
            case R.id.ChkLampGreen /* -1609956313 */:
                if (this.mAirSupplierID != 15 && (this.mCarType == 162 || this.mCarType == 250 || this.mCarType == 161)) {
                    sendCarInfor(5);
                } else {
                    sendCarInfor(6);
                }
                break;
            case R.id.ChkLampIceBlue /* -1609956312 */:
                sendCarInfor(1);
                break;
            case R.id.ChkLampOrange /* -1609956311 */:
                sendCarInfor(2);
                break;
            case R.id.ChkLampPurple /* -1609956310 */:
                sendCarInfor(7);
                break;
            case R.id.ChkLampRed /* -1609956309 */:
                sendCarInfor(4);
                break;
            case R.id.ChkLampSoftBlue /* -1609956308 */:
                sendCarInfor(3);
                break;
            default:
                switch (id) {
                    case R.id.LED_LightDown /* -1609956069 */:
                        int i = this.mLight_Progress;
                        if (i > 0) {
                            this.mLight_Progress = i - 1;
                        }
                        sendCarLightInfor(this.mLight_Progress);
                        SeekBar seekBar = this.mLightSeekBar;
                        if (seekBar != null) {
                            seekBar.setProgress(this.mLight_Progress);
                        }
                        break;
                    case R.id.LED_LightUp /* -1609956068 */:
                        int i2 = this.mLight_Progress;
                        if (i2 < 100) {
                            this.mLight_Progress = i2 + 1;
                        }
                        sendCarLightInfor(this.mLight_Progress);
                        SeekBar seekBar2 = this.mLightSeekBar;
                        if (seekBar2 != null) {
                            seekBar2.setProgress(this.mLight_Progress);
                        }
                        break;
                }
                break;
        }
    }

    public void sendCarInfor(int lamp) {
        Log.i(TAG, "sendCarInfor:" + lamp);
        if (this.mAirSupplierID == 11) {
            byte[] bArr = new byte[5];
            bArr[0] = 46;
            bArr[1] = -124;
            bArr[2] = 1;
            bArr[3] = (byte) (lamp & 255);
            bArr[4] = (byte) (((bArr[1] + bArr[2]) + bArr[3]) ^ 255);
            sendCanbusData(bArr);
            this.mProvider.updateRecord(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, lamp + "");
            this.mhandler.sendEmptyMessage(0);
            return;
        }
        if (this.mAirSupplierID == 15) {
            byte[] bArr2 = new byte[5];
            bArr2[0] = 46;
            bArr2[1] = -11;
            bArr2[2] = 1;
            bArr2[3] = (byte) (lamp & 255);
            bArr2[4] = (byte) (((bArr2[1] + bArr2[2]) + bArr2[3]) ^ 255);
            sendCanbusData(bArr2);
            this.mProvider.updateRecord(SysProviderOpt.SYS_KSP_LAMP_INFO_KEY, lamp + "");
            this.mhandler.sendEmptyMessage(0);
            return;
        }
        byte[] bArr3 = new byte[6];
        bArr3[0] = -1;
        bArr3[1] = 85;
        bArr3[2] = -124;
        bArr3[3] = 1;
        bArr3[4] = (byte) (lamp & 255);
        bArr3[5] = (byte) (bArr3[2] + bArr3[3] + bArr3[4]);
        sendCanbusData(bArr3);
    }

    public void sendCarLightInfor(int lamp) {
        Log.i(TAG, "sendCarLightInfor:" + lamp);
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -58;
        bArr[2] = 2;
        bArr[3] = -67;
        bArr[4] = (byte) (lamp & 255);
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
        this.mProvider.updateRecord(SysProviderOpt.SYS_CAN_F150_AMBIENT_LIGHT_KEY, lamp + "");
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
        this.mApp.getApplicationContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser && seekBar.getId() == R.id.LightSeekBar) {
            this.mLight_Progress = progress;
            sendCarLightInfor(progress);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Log.i(TAG, "onStopTrackingTouch progress = " + seekBar.getProgress());
        if (seekBar.getId() != R.id.LightSeekBar) {
            return;
        }
        sendCarLightInfor(this.mLight_Progress);
    }
}
