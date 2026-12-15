package com.szchoiceway.canbus.BENZ;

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
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FengTian.VerticalSeekBar;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverHisFuel extends FragmentCanBase implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    public static final String TAG = "FragmentLandRoverHisFuel";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverHisFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLandRoverHisFuel.this.GetstBasicInfo();
            FragmentLandRoverHisFuel.this.OnRefreshCarSetInofo();
        }
    };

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
        sendQToCan((byte) 82);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_hisfuel_td, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (view == null || getActivity() == null) {
            return;
        }
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip0);
        if (verticalSeekBar != null) {
            verticalSeekBar.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar2 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip1);
        if (verticalSeekBar2 != null) {
            verticalSeekBar2.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar3 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip3);
        if (verticalSeekBar3 != null) {
            verticalSeekBar3.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar4 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip4);
        if (verticalSeekBar4 != null) {
            verticalSeekBar4.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar5 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip5);
        if (verticalSeekBar5 != null) {
            verticalSeekBar5.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar6 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip6);
        if (verticalSeekBar6 != null) {
            verticalSeekBar6.setOnClickListener(this);
        }
        VerticalSeekBar verticalSeekBar7 = (VerticalSeekBar) view.findViewById(R.id.ImgSldHisTrip7);
        if (verticalSeekBar7 != null) {
            verticalSeekBar7.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        switch (view.getId()) {
            case R.id.ImgSldHisTrip0 /* -1609956132 */:
                bundle.putString("title", "A");
                break;
            case R.id.ImgSldHisTrip1 /* -1609956131 */:
                bundle.putString("title", "B");
                break;
            case R.id.ImgSldHisTrip3 /* -1609956129 */:
                bundle.putString("title", "优");
                break;
            case R.id.ImgSldHisTrip4 /* -1609956128 */:
                bundle.putString("title", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                break;
            case R.id.ImgSldHisTrip5 /* -1609956127 */:
                bundle.putString("title", AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                break;
            case R.id.ImgSldHisTrip6 /* -1609956126 */:
                bundle.putString("title", "3");
                break;
            case R.id.ImgSldHisTrip7 /* -1609956125 */:
                bundle.putString("title", "本");
                break;
        }
        Intent intent = new Intent(getContext(), (Class<?>) TripFuelActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(CanUtils.CAN_CAR_TIRP_INFO);
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked) {
            sendCarKey(1, 1);
        } else {
            sendCarKey(1, 0);
        }
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(CanUtils.CAN_CAR_TIRP_INFO)) {
                FragmentLandRoverHisFuel.this.mhandler.sendMessage(FragmentLandRoverHisFuel.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.tvFulUnit);
        if (textView != null) {
            textView.setVisibility(8);
        }
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip0);
        if (verticalSeekBar != null) {
            if (m_stBasicInfo.mTripFuelA > 99.9d || m_stBasicInfo.mTripFuelA < 0.0f) {
                verticalSeekBar.setProgress(0);
            } else {
                verticalSeekBar.setProgress((int) m_stBasicInfo.mTripFuelA);
            }
        }
        VerticalSeekBar verticalSeekBar2 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip1);
        if (verticalSeekBar2 != null) {
            if (m_stBasicInfo.mTripFuelB < 0.0f || m_stBasicInfo.mTripFuelB > 99.9d) {
                verticalSeekBar2.setProgress(0);
            } else {
                verticalSeekBar2.setProgress((int) m_stBasicInfo.mTripFuelB);
            }
        }
        VerticalSeekBar verticalSeekBar3 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip3);
        if (verticalSeekBar3 != null) {
            if (m_stBasicInfo.mTripFuel2 < 0.0f || m_stBasicInfo.mTripFuel2 > 99.9d) {
                verticalSeekBar3.setProgress(0);
            } else {
                verticalSeekBar3.setProgress((int) m_stBasicInfo.mTripFuel2);
            }
        }
        VerticalSeekBar verticalSeekBar4 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip4);
        if (verticalSeekBar4 != null) {
            if (m_stBasicInfo.mTripFuel5 < 0.0f || m_stBasicInfo.mTripFuel5 > 99.9d) {
                verticalSeekBar4.setProgress(0);
            } else {
                verticalSeekBar4.setProgress((int) m_stBasicInfo.mTripFuel5);
            }
        }
        VerticalSeekBar verticalSeekBar5 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip5);
        if (verticalSeekBar5 != null) {
            if (m_stBasicInfo.mTripFuel6 < 0.0f || m_stBasicInfo.mTripFuel6 > 99.9d) {
                verticalSeekBar5.setProgress(0);
            } else {
                verticalSeekBar5.setProgress((int) m_stBasicInfo.mTripFuel6);
            }
        }
        VerticalSeekBar verticalSeekBar6 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip6);
        if (verticalSeekBar6 != null) {
            if (m_stBasicInfo.mTripFuel7 < 0.0f || m_stBasicInfo.mTripFuel7 > 99.9d) {
                verticalSeekBar6.setProgress(0);
            } else {
                verticalSeekBar6.setProgress((int) m_stBasicInfo.mTripFuel7);
            }
        }
        VerticalSeekBar verticalSeekBar7 = (VerticalSeekBar) this.mView.findViewById(R.id.ImgSldHisTrip7);
        if (verticalSeekBar7 != null) {
            if (m_stBasicInfo.mTripFuel < 0.0f || m_stBasicInfo.mTripFuel > 99.9d) {
                verticalSeekBar7.setProgress(0);
            } else {
                verticalSeekBar7.setProgress((int) m_stBasicInfo.mTripFuel);
            }
        }
        SwitchCompat switchCompat = (SwitchCompat) this.mView.findViewById(R.id.sw);
        if (switchCompat != null) {
            switchCompat.setChecked(m_stBasicInfo.mJourenyInfoer);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void sendCarKey(int key, int code) {
        byte[] bArr = {-48, 2, 0, 1};
        bArr[2] = (byte) key;
        bArr[3] = (byte) code;
        SendCmdLstToCanbus(bArr);
    }
}
