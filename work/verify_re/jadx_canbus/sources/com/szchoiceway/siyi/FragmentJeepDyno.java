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
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.RotateDialScale;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepDyno extends FragmentJeep implements View.OnClickListener {
    private static final int MSG_CAR_CAN_INFOR = 9;
    private AccessoryModule mModule = new AccessoryModule();
    private RotateDialScale power = null;
    private RotateDialScale torque = null;
    private RotateDialScale oil_pressure = null;
    private TextView power_default = null;
    private TextView torque_default = null;
    private TextView oil_pressure_default = null;
    private TextView tvSpeed = null;
    private TextView tvSpeedUnit = null;
    private TextView tvGear = null;
    private TextView tvTorque = null;
    private TextView tvPower = null;
    private TextView TvOilPressure = null;
    private TextView tvSport = null;
    private TextView tvTrack = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepDyno.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String str;
            int i = msg.what;
            if (i != 9) {
                if (i != 4096) {
                    return;
                }
                FragmentJeepDyno.this.OnRefreshXPCarSetInofo();
                return;
            }
            byte[] bArr = (byte[]) msg.obj;
            if (bArr == null || bArr.length != 3) {
                return;
            }
            DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
            decimalFormat.format(bArr[0] & 255);
            if (FragmentJeep.m_stBasicInfo.iSpeed == 0) {
                str = decimalFormat.format(bArr[0] & 255);
            } else {
                str = decimalFormat.format((int) (((double) (bArr[0] & 255)) * 0.62d));
            }
            if (FragmentJeepDyno.this.tvSpeed != null) {
                FragmentJeepDyno.this.tvSpeed.setText(str);
            }
            if (FragmentJeepDyno.this.tvSpeedUnit != null) {
                if (FragmentJeep.m_stBasicInfo.iSpeed == 0) {
                    FragmentJeepDyno.this.tvSpeedUnit.setText("km/h");
                } else {
                    FragmentJeepDyno.this.tvSpeedUnit.setText("mph");
                }
            }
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
        return inflater.inflate(R.layout.fragment_jeep_dyno, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.power = (RotateDialScale) getActivity().findViewById(R.id.power);
        this.torque = (RotateDialScale) getActivity().findViewById(R.id.torque);
        this.oil_pressure = (RotateDialScale) getActivity().findViewById(R.id.oil_pressure);
        this.power_default = (TextView) getActivity().findViewById(R.id.power_default);
        this.torque_default = (TextView) getActivity().findViewById(R.id.torque_default);
        this.oil_pressure_default = (TextView) getActivity().findViewById(R.id.oil_pressure_default);
        this.tvSpeed = (TextView) getActivity().findViewById(R.id.tvSpeed);
        this.tvSpeedUnit = (TextView) getActivity().findViewById(R.id.tvSpeedUnit);
        this.tvGear = (TextView) getActivity().findViewById(R.id.tvGear);
        this.tvTorque = (TextView) getActivity().findViewById(R.id.tvTorque);
        this.tvPower = (TextView) getActivity().findViewById(R.id.tvPower);
        this.TvOilPressure = (TextView) getActivity().findViewById(R.id.TvOilPressure);
        this.tvSport = (TextView) getActivity().findViewById(R.id.tvSport);
        this.tvTrack = (TextView) getActivity().findViewById(R.id.tvTrack);
        TextView textView = this.tvSport;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.tvTrack;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-58, 2, -21, 0, 0};
        int id = v.getId();
        if (id == R.id.tvSport) {
            bArr[3] = 0;
        } else if (id == R.id.tvTrack) {
            bArr[3] = 1;
        }
        SendCmdLstToCanbus(bArr);
    }

    class AccessoryModule extends BroadcastReceiver {
        AccessoryModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepDyno.this.mHandler.sendMessage(FragmentJeepDyno.this.mHandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO")) {
                Log.i(FragmentJeep.TAG, "onReceive: MCU_CAR_CAN_INFO == com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA");
                if (byteArrayExtra == null || byteArrayExtra.length <= 0) {
                    return;
                }
                Message messageObtainMessage = FragmentJeepDyno.this.mHandler.obtainMessage();
                messageObtainMessage.what = 9;
                messageObtainMessage.obj = byteArrayExtra;
                FragmentJeepDyno.this.mHandler.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.tvSpeedUnit != null) {
            if (m_stBasicInfo.iSpeed == 0) {
                this.tvSpeedUnit.setText("km/h");
            } else {
                this.tvSpeedUnit.setText("mph");
            }
        }
        if (this.power != null) {
            String str = ((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.power);
            TextView textView = this.power_default;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.tvPower;
            if (textView2 != null) {
                textView2.setText(str + "kw");
            }
            this.power.setMaxSpeed(250);
            this.power.setScaleValue((m_stBasicInfo.power * 250) / 375.0f);
        }
        if (this.torque != null) {
            String str2 = ((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.torque);
            TextView textView3 = this.torque_default;
            if (textView3 != null) {
                textView3.setText(str2);
            }
            TextView textView4 = this.tvTorque;
            if (textView4 != null) {
                textView4.setText(str2 + "Nm");
            }
            this.torque.setMaxSpeed(EventUtils.CARTYPE_SUBARU_XV);
            this.torque.setScaleValue((m_stBasicInfo.torque * EventUtils.CARTYPE_SUBARU_XV) / 675.0f);
        }
        if (this.oil_pressure != null) {
            String str3 = ((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format((int) ((m_stBasicInfo.Oil_Pressure / 25.6f) * 14.5f));
            TextView textView5 = this.oil_pressure_default;
            if (textView5 != null) {
                textView5.setText(str3);
            }
            TextView textView6 = this.TvOilPressure;
            if (textView6 != null) {
                textView6.setText(str3 + "psi");
            }
            this.oil_pressure.setMaxSpeed(EventUtils.CARTYPE_MASERATI_QUATTROPORTE);
            this.oil_pressure.setScaleValue((m_stBasicInfo.Oil_Pressure / 25.6f) * 14.5f * 2.3f);
        }
        String str4 = "";
        String str5 = " ";
        String str6 = m_stBasicInfo.gear_value == 0 ? " " : m_stBasicInfo.gear_value + "";
        if (m_stBasicInfo.gear == 0) {
            str4 = " ";
        } else {
            if (m_stBasicInfo.gear == 1) {
                str4 = "P";
            } else if (m_stBasicInfo.gear == 2) {
                str4 = "R";
            } else if (m_stBasicInfo.gear == 3) {
                str4 = "N";
            } else if (m_stBasicInfo.gear == 4) {
                str4 = "D";
            } else if (m_stBasicInfo.gear == 5) {
                str4 = "A";
            } else if (m_stBasicInfo.gear == 6) {
                str4 = "M";
            } else if (m_stBasicInfo.gear == 7) {
                str4 = "S";
            }
            str5 = str6;
        }
        TextView textView7 = this.tvGear;
        if (textView7 != null) {
            textView7.setText(str4 + str5);
        }
        TextView textView8 = this.tvSport;
        if (textView8 != null) {
            textView8.setSelected(m_stBasicInfo.iSport == 1);
        }
        TextView textView9 = this.tvTrack;
        if (textView9 != null) {
            textView9.setSelected(m_stBasicInfo.iSport == 2);
        }
    }
}
