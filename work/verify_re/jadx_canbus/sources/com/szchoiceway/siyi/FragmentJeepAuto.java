package com.szchoiceway.siyi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepAuto extends FragmentJeep implements View.OnClickListener {
    private RadioButton RbtAutoStartStop;
    private DayNightImageButton mBtnAutoStartStop;
    private AutoModule mModule = new AutoModule();
    private boolean mInitVar = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepAuto.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepAuto.this.OnRefreshXPCarSetInofo();
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.siyi.FragmentJeepAuto.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentJeep.TAG, "Thread run");
                    if (FragmentJeepAuto.this.mAirSupplierID == 12) {
                        FragmentJeepAuto.this.SendCmdLstToCanbus(new byte[]{-112, 4, 64, -1, 0, 0});
                        FragmentJeepAuto.this.SendCmdLstToCanbus(new byte[]{-112, 4, 23, -1, 0, 0});
                    }
                    if (FragmentJeepAuto.this.mAirSupplierID == 12) {
                        FragmentJeepAuto.this.LoadSiyiCanSndSet();
                        FragmentJeepAuto.this.OnRefreshXPCarSetInofo();
                    }
                    FragmentJeepAuto.this.mHandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_auto, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.RbtAutoStartStop);
        this.RbtAutoStartStop = radioButton;
        radioButton.setOnClickListener(this);
        DayNightImageButton dayNightImageButton = (DayNightImageButton) view.findViewById(R.id.btnAutoStartStop);
        this.mBtnAutoStartStop = dayNightImageButton;
        if (dayNightImageButton != null && this.mCustomerType == 53 && this.mCarType == 282) {
            this.mBtnAutoStartStop.setVisibility(0);
            this.mBtnAutoStartStop.setOnClickListener(this);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class AutoModule extends BroadcastReceiver {
        AutoModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepAuto.this.mHandler.sendMessage(FragmentJeepAuto.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.RbtAutoStartStop) {
            m_stBasicInfo.bAutoStartStop = !m_stBasicInfo.bAutoStartStop;
            sendCarSetInfo(68, m_stBasicInfo.bAutoStartStop ? 1 : 0);
        } else if (id == R.id.btnAutoStartStop) {
            sendCarSetInfo(114, !m_stBasicInfo.bAutoStartStop_PanelKey ? 1 : 0);
        }
        OnRefreshXPCarSetInofo();
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        RadioButton radioButton = this.RbtAutoStartStop;
        if (radioButton != null) {
            radioButton.setSelected(m_stBasicInfo.bAutoStartStop);
        }
        DayNightImageButton dayNightImageButton = this.mBtnAutoStartStop;
        if (dayNightImageButton != null) {
            dayNightImageButton.onBtnSelect(m_stBasicInfo.bAutoStartStop_PanelKey);
        }
    }
}
