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
import android.widget.RadioGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSLSAmp extends FragmentCanBase implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    public static final String TAG = "FragmentSLSAmp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.carair.FragmentSLSAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSLSAmp.this.GetstBasicInfoInfo();
            FragmentSLSAmp.this.refreshSoundEffect();
        }
    };

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mHandler.removeCallbacksAndMessages(null);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.carair.FragmentSLSAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSLSAmp.TAG, "Thread run");
                    FragmentSLSAmp.this.registerReceiver();
                }
            }).start();
            this.mInitVar = false;
        }
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_sls_sound_effect_amp, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnTreSub, R.id.btnTreAdd, R.id.btnMidAdd, R.id.btnMidSub, R.id.btnBassAdd, R.id.btnBassSub, R.id.btnBLFront, R.id.btnBLRear, R.id.btnBLLeft, R.id.btnBLRight};
        for (int i = 0; i < 10; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.RGroupSndEffect, R.id.RGroupSndChannel};
        for (int i2 = 0; i2 < 2; i2++) {
            RadioGroup radioGroup = (RadioGroup) view.findViewById(iArr2[i2]);
            if (radioGroup != null) {
                radioGroup.setOnCheckedChangeListener(this);
            }
        }
        int[] iArr3 = {R.id.RdBtnEffectRear, R.id.RdBtnEffectDriver, R.id.RdBtnEffectCtrpt, R.id.RdBtnEffectNormal, R.id.RdBtnFRCSndChannel, R.id.RdBtnLRSndChannel};
        for (int i3 = 0; i3 < 6; i3++) {
            try {
                View viewFindViewById2 = view.findViewById(iArr3[i3]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(this);
                }
            } catch (Exception unused) {
            }
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                Log.i(FragmentSLSAmp.TAG, "****CAN_CAR_DATA_INFO_EVT****");
                FragmentSLSAmp.this.mHandler.sendEmptyMessageDelayed(4096, 0L);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = CarSLSConsole.GetstBasicInfo();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            OnChkClick(v);
        }
        switch (v.getId()) {
            case R.id.RdBtnEffectCtrpt /* -1609955983 */:
                sendAmplifierKey(12);
                break;
            case R.id.RdBtnEffectDriver /* -1609955982 */:
                sendAmplifierKey(13);
                break;
            case R.id.RdBtnEffectNormal /* -1609955981 */:
                sendAmplifierKey(11);
                break;
            case R.id.RdBtnEffectRear /* -1609955980 */:
                sendAmplifierKey(14);
                break;
            case R.id.RdBtnFRCSndChannel /* -1609955977 */:
                sendAmplifierKey(6);
                break;
            case R.id.RdBtnLRSndChannel /* -1609955976 */:
                sendAmplifierKey(5);
                break;
            case R.id.btnBLFront /* -1609955022 */:
                sendAmplifierKey(7);
                break;
            case R.id.btnBLLeft /* -1609955021 */:
                sendAmplifierKey(9);
                break;
            case R.id.btnBLRear /* -1609955020 */:
                sendAmplifierKey(8);
                break;
            case R.id.btnBLRight /* -1609955019 */:
                sendAmplifierKey(10);
                break;
            case R.id.btnBassAdd /* -1609955011 */:
                sendAmplifierKey(4);
                break;
            case R.id.btnBassSub /* -1609955010 */:
                sendAmplifierKey(3);
                break;
            case R.id.btnMidAdd /* -1609954711 */:
                sendAmplifierKey(16);
                break;
            case R.id.btnMidSub /* -1609954710 */:
                sendAmplifierKey(15);
                break;
            case R.id.btnTreAdd /* -1609954397 */:
                sendAmplifierKey(2);
                break;
            case R.id.btnTreSub /* -1609954396 */:
                sendAmplifierKey(1);
                break;
        }
    }

    private void OnChkClick(View v) {
        CheckBox checkBox = (CheckBox) v;
        checkBox.setChecked(!checkBox.isChecked());
        switch (v.getId()) {
            case R.id.RdBtnEffectCtrpt /* -1609955983 */:
                sendAmplifierKey(12);
                break;
            case R.id.RdBtnEffectDriver /* -1609955982 */:
                sendAmplifierKey(13);
                break;
            case R.id.RdBtnEffectNormal /* -1609955981 */:
                sendAmplifierKey(11);
                break;
            case R.id.RdBtnEffectRear /* -1609955980 */:
                sendAmplifierKey(14);
                break;
            case R.id.RdBtnFRCSndChannel /* -1609955977 */:
                sendAmplifierKey(6);
                break;
            case R.id.RdBtnLRSndChannel /* -1609955976 */:
                sendAmplifierKey(5);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshSoundEffect() {
        if (m_stBasicInfo.mAmpData == null || m_stBasicInfo.mAmpData.length < 8 || this.mView == null || getActivity() == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.RdBtnEffectNormal);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.RdBtnEffectCtrpt);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.RdBtnEffectDriver);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.RdBtnEffectRear);
        int i = m_stBasicInfo.mAmpData[0] & 255;
        if (i == 0) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        } else if (i == 1) {
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        } else if (i == 2) {
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(true);
            }
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        } else if (i == 3) {
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
            if (checkBox4 != null) {
                checkBox4.setChecked(true);
            }
        }
        WgtSetText(R.id.tvTreble, (m_stBasicInfo.mAmpData[1] & 255) + "");
        WgtSetText(R.id.tvMid, (m_stBasicInfo.mAmpData[2] & 255) + "");
        WgtSetText(R.id.tvBass, (m_stBasicInfo.mAmpData[3] & 255) + "");
        WgtSetText(R.id.tvSoundFieldFR, (m_stBasicInfo.mAmpData[4] & 255) + "");
        WgtSetText(R.id.tvSoundFieldLR, (m_stBasicInfo.mAmpData[5] & 255) + "");
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.RdBtnLRSndChannel);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.RdBtnFRCSndChannel);
        byte b = m_stBasicInfo.mAmpData[7];
        if (b == 0) {
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
            if (checkBox6 != null) {
                checkBox6.setChecked(false);
                return;
            }
            return;
        }
        if (b != 1) {
            return;
        }
        if (checkBox5 != null) {
            checkBox5.setChecked(false);
        }
        if (checkBox6 != null) {
            checkBox6.setChecked(true);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
}
