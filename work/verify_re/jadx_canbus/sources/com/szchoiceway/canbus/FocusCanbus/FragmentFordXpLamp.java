package com.szchoiceway.canbus.FocusCanbus;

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
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordXpLamp extends FragmentCanBase implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static final String TAG = "FragmentFordXpLamp";
    SeekBar mLightSeekBar;
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private int mCurLamp = 0;
    private CheckBox mChkLampIceBlue = null;
    private CheckBox mChkLampOrange = null;
    private CheckBox mChkLampSoftBlue = null;
    private CheckBox mChkLampRed = null;
    private CheckBox mChkLampGreen = null;
    private CheckBox mChkLampBlue = null;
    private CheckBox mChkLampPurple = null;
    private int mLight_Progress = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                FragmentFordXpLamp.this.refreshTPMSData();
            } else {
                if (i != 1) {
                    return;
                }
                FragmentFordXpLamp.this.GetstBasicInfoInfo();
                FragmentFordXpLamp fragmentFordXpLamp = FragmentFordXpLamp.this;
                fragmentFordXpLamp.mLight_Progress = fragmentFordXpLamp.m_stBasicInfo.iAMbientLight;
            }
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
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mhandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFordXpLamp.TAG, "Thread run");
                    FragmentFordXpLamp.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mCustomerType == 53) {
            this.mView = inflater.inflate(R.layout.fragment_ford_lamp_siyi, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_ford_carair_lamp, (ViewGroup) null, false);
        }
        return this.mView;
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
        this.mCurLamp = FordF150Can.getmCurLamp();
        GetstBasicInfoInfo();
        Log.i(TAG, "bindViewListern: " + this.mCurLamp);
        int[] iArr = {R.id.LED_LightDown, R.id.LED_LightUp};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mLight_Progress = this.m_stBasicInfo.iAMbientLight;
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.LightSeekBar);
        this.mLightSeekBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
            this.mLightSeekBar.setProgress(this.mLight_Progress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTPMSData() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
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
        switch (this.mCurLamp) {
            case 0:
                CheckBox checkBox8 = this.mChkLampIceBlue;
                if (checkBox8 != null) {
                    checkBox8.setChecked(true);
                }
                break;
            case 1:
                CheckBox checkBox9 = this.mChkLampOrange;
                if (checkBox9 != null) {
                    checkBox9.setChecked(true);
                }
                break;
            case 2:
                CheckBox checkBox10 = this.mChkLampSoftBlue;
                if (checkBox10 != null) {
                    checkBox10.setChecked(true);
                }
                break;
            case 3:
                CheckBox checkBox11 = this.mChkLampRed;
                if (checkBox11 != null) {
                    checkBox11.setChecked(true);
                }
                break;
            case 4:
                CheckBox checkBox12 = this.mChkLampGreen;
                if (checkBox12 != null) {
                    checkBox12.setChecked(true);
                }
                break;
            case 5:
                CheckBox checkBox13 = this.mChkLampBlue;
                if (checkBox13 != null) {
                    checkBox13.setChecked(true);
                }
                break;
            case 6:
                CheckBox checkBox14 = this.mChkLampPurple;
                if (checkBox14 != null) {
                    checkBox14.setChecked(true);
                }
                break;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_CAR_LAMP_INFO);
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        if (getContext() != null) {
            getContext().registerReceiver(this.mModule, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModule);
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_LAMP_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.MCU_CAR_LAMP_DATA_INFO);
                Log.i(FragmentFordXpLamp.TAG, "onReceive: " + EventUtils.bytesToHexString(byteArrayExtra));
                if (byteArrayExtra == null || byteArrayExtra.length < 4) {
                    return;
                }
                FragmentFordXpLamp.this.mCurLamp = byteArrayExtra[3] & 255;
                FragmentFordXpLamp.this.mhandler.sendEmptyMessage(0);
                return;
            }
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentFordXpLamp.this.mhandler.sendEmptyMessage(1);
            }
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
                sendCarInfor(5);
                break;
            case R.id.ChkLampGreen /* -1609956313 */:
                sendCarInfor(4);
                break;
            case R.id.ChkLampIceBlue /* -1609956312 */:
                sendCarInfor(0);
                break;
            case R.id.ChkLampOrange /* -1609956311 */:
                sendCarInfor(1);
                break;
            case R.id.ChkLampPurple /* -1609956310 */:
                sendCarInfor(6);
                break;
            case R.id.ChkLampRed /* -1609956309 */:
                sendCarInfor(3);
                break;
            case R.id.ChkLampSoftBlue /* -1609956308 */:
                sendCarInfor(2);
                break;
            default:
                switch (id) {
                    case R.id.LED_LightDown /* -1609956069 */:
                        int i = this.m_stBasicInfo.iAMbientLight;
                        this.mLight_Progress = i;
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
                        int i2 = this.m_stBasicInfo.iAMbientLight;
                        this.mLight_Progress = i2;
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
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -58;
        bArr[2] = 2;
        bArr[3] = -79;
        bArr[4] = (byte) (lamp & 255);
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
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
        if (getContext() != null) {
            getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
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

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 3 || this.mCarType == 4 || this.mCarType == 238 || this.mCarType == 237 || this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185)) {
            this.m_stBasicInfo = FordXPCan.GetstBasicInfo();
        } else {
            this.m_stBasicInfo = FordF150Can.GetstBasicInfoInfo();
        }
    }
}
