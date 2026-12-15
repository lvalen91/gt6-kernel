package com.szchoiceway.siyi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.RotateDialScale;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepAccessoryGauges extends FragmentJeep {
    private AccessoryModule mModule = new AccessoryModule();
    private RotateDialScale coolant_temp = null;
    private RotateDialScale oil_temp = null;
    private RotateDialScale oil_pressure = null;
    private RotateDialScale trans_temp = null;
    private RotateDialScale battery_voltage = null;
    private TextView coolant_temp_default = null;
    private TextView oil_temp_default = null;
    private TextView oil_pressure_default = null;
    private TextView trans_temp_default = null;
    private TextView battery_voltage_default = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepAccessoryGauges.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepAccessoryGauges.this.OnRefreshXPCarSetInofo();
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_accessory_gauges, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.coolant_temp = (RotateDialScale) getActivity().findViewById(R.id.coolant_temp);
        this.oil_temp = (RotateDialScale) getActivity().findViewById(R.id.oil_temp);
        this.oil_pressure = (RotateDialScale) getActivity().findViewById(R.id.oil_pressure);
        this.trans_temp = (RotateDialScale) getActivity().findViewById(R.id.trans_temp);
        this.battery_voltage = (RotateDialScale) getActivity().findViewById(R.id.battery_voltage);
        this.coolant_temp_default = (TextView) getActivity().findViewById(R.id.coolant_temp_default);
        this.oil_temp_default = (TextView) getActivity().findViewById(R.id.oil_temp_default);
        this.oil_pressure_default = (TextView) getActivity().findViewById(R.id.oil_pressure_default);
        this.trans_temp_default = (TextView) getActivity().findViewById(R.id.trans_temp_default);
        this.battery_voltage_default = (TextView) getActivity().findViewById(R.id.battery_voltage_default);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class AccessoryModule extends BroadcastReceiver {
        AccessoryModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepAccessoryGauges.this.mHandler.sendMessage(FragmentJeepAccessoryGauges.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.coolant_temp != null) {
            if (this.coolant_temp_default != null) {
                this.coolant_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format((int) (((m_stBasicInfo.Coolant_Temp - 40.0f) * 1.8f) + 32.0f)) + "°");
            }
            this.coolant_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.coolant_temp.setScaleValue(m_stBasicInfo.Coolant_Temp * 0.7f);
        }
        if (this.oil_temp != null) {
            if (this.oil_temp_default != null) {
                this.oil_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format((int) (((m_stBasicInfo.Oil_Temp - 40.0f) * 1.8f) + 32.0f)) + "°");
            }
            this.oil_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.oil_temp.setScaleValue(m_stBasicInfo.Oil_Temp * 0.7f);
        }
        if (this.oil_pressure != null) {
            if (this.oil_pressure_default != null) {
                DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
                decimalFormat.applyPattern("0.0");
                this.oil_pressure_default.setText(decimalFormat.format(m_stBasicInfo.Oil_Pressure / 25.6f));
            }
            this.oil_pressure.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.oil_pressure.setScaleValue(m_stBasicInfo.Oil_Pressure * 0.7f);
        }
        if (this.trans_temp != null) {
            if (this.trans_temp_default != null) {
                this.trans_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format((int) (((m_stBasicInfo.Trans_Temp - 50.0f) * 1.8f) + 32.0f)) + "°");
            }
            this.trans_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.trans_temp.setScaleValue(m_stBasicInfo.Trans_Temp * 0.7f);
        }
        if (this.battery_voltage != null) {
            if (this.battery_voltage_default != null) {
                DecimalFormat decimalFormat2 = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
                decimalFormat2.applyPattern("0.0");
                this.battery_voltage_default.setText(decimalFormat2.format(m_stBasicInfo.Battery_Voltage / 10.0f));
            }
            this.battery_voltage.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.battery_voltage.setScaleValue(m_stBasicInfo.Battery_Voltage * 0.7f);
        }
    }
}
