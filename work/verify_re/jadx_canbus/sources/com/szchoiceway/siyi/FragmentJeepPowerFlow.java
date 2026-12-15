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
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepPowerFlow extends FragmentJeep implements View.OnClickListener {
    private PowerModule mModule = new PowerModule();
    private TextView powerMode = null;
    private TextView engine = null;
    private TextView battery = null;
    private TextView climate = null;
    private TextView Battery_Save = null;
    private TextView Battery_Charge = null;
    private ImageView che = null;
    private ImageView zuoqian = null;
    private ImageView youqian = null;
    private ImageView zuohou = null;
    private ImageView youhou = null;
    private ImageView zhong = null;
    private ImageView zuoshang = null;
    private ImageView youshang = null;
    private ImageView zuoxia = null;
    private ImageView youxia = null;
    private ImageView toAir = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepPowerFlow.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepPowerFlow.this.OnRefreshXPCarSetInofo();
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
        if (this.mCustomerType != 53) {
            return inflater.inflate(R.layout.fragment_jeep_power_flow_wyd, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_power_flow, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.powerMode = (TextView) getActivity().findViewById(R.id.powerMode);
        this.engine = (TextView) getActivity().findViewById(R.id.engine);
        this.battery = (TextView) getActivity().findViewById(R.id.battery);
        this.climate = (TextView) getActivity().findViewById(R.id.climate);
        this.che = (ImageView) getActivity().findViewById(R.id.che);
        this.zuoqian = (ImageView) getActivity().findViewById(R.id.zuoqian);
        this.youqian = (ImageView) getActivity().findViewById(R.id.youqian);
        this.zuohou = (ImageView) getActivity().findViewById(R.id.zuohou);
        this.youhou = (ImageView) getActivity().findViewById(R.id.youhou);
        this.zhong = (ImageView) getActivity().findViewById(R.id.zhong);
        this.zuoshang = (ImageView) getActivity().findViewById(R.id.zuoshang);
        this.youshang = (ImageView) getActivity().findViewById(R.id.youshang);
        this.zuoxia = (ImageView) getActivity().findViewById(R.id.zuoxia);
        this.youxia = (ImageView) getActivity().findViewById(R.id.youxia);
        this.toAir = (ImageView) getActivity().findViewById(R.id.toAir);
        this.Battery_Save = (TextView) getActivity().findViewById(R.id.Battery_Save);
        this.Battery_Charge = (TextView) getActivity().findViewById(R.id.Battery_Charge);
        TextView textView = this.Battery_Save;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.Battery_Charge;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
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

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-58, 2, -22, 0, 0};
        switch (v.getId()) {
            case R.id.Battery_Charge /* -1609957369 */:
                bArr[3] = 1;
                break;
            case R.id.Battery_Save /* -1609957368 */:
                bArr[3] = 0;
                break;
        }
        SendCmdLstToCanbus(bArr);
    }

    class PowerModule extends BroadcastReceiver {
        PowerModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepPowerFlow.this.mHandler.sendMessage(FragmentJeepPowerFlow.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        Log.i(TAG, "OnRefreshXPCarSetInofo: 00");
        if (this.powerMode != null) {
            if (m_stBasicInfo.Driver_Mode == 0) {
                this.powerMode.setText("Electric Mode");
            } else if (m_stBasicInfo.Driver_Mode == 1) {
                this.powerMode.setText("Hybrid Mode");
            } else if (m_stBasicInfo.Driver_Mode == 2) {
                this.powerMode.setText("eSave Mode");
            }
        }
        TextView textView = this.engine;
        if (textView != null) {
            textView.setText("" + m_stBasicInfo.Engine + "KW");
        }
        TextView textView2 = this.battery;
        if (textView2 != null) {
            textView2.setText("" + (m_stBasicInfo.Battery - 125) + "KW");
        }
        TextView textView3 = this.climate;
        if (textView3 != null) {
            textView3.setText("" + m_stBasicInfo.Climate + "KW");
        }
        if (this.toAir != null) {
            if (m_stBasicInfo.Climate != 0) {
                this.toAir.setVisibility(0);
            } else {
                this.toAir.setVisibility(8);
            }
        }
        if (this.che != null && this.zuoqian != null && this.youqian != null && this.zuohou != null && this.youhou != null) {
            if (m_stBasicInfo.drive == 0) {
                if (m_stBasicInfo.energy_flow == 0) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(8);
                    this.youhou.setVisibility(8);
                    this.zhong.setVisibility(4);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(8);
                    this.zuoxia.setVisibility(8);
                    this.youxia.setVisibility(8);
                    this.che.setImageResource(R.drawable.mmr_power_0);
                } else if (m_stBasicInfo.energy_flow == 1) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_2);
                } else if (m_stBasicInfo.energy_flow == 2) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuoyou);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouzuo);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohouxia);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhouxia);
                    this.che.setImageResource(R.drawable.mmr_power_3);
                } else if (m_stBasicInfo.energy_flow == 3) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_4);
                } else if (m_stBasicInfo.energy_flow == 4) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_4);
                } else if (m_stBasicInfo.energy_flow == 5) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(8);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_10);
                }
            } else if (m_stBasicInfo.drive == 1) {
                if (m_stBasicInfo.energy_flow == 0) {
                    this.zuoqian.setVisibility(8);
                    this.youqian.setVisibility(8);
                    this.zuohou.setVisibility(8);
                    this.youhou.setVisibility(8);
                    this.zhong.setVisibility(4);
                    this.zuoshang.setVisibility(8);
                    this.youshang.setVisibility(8);
                    this.zuoxia.setVisibility(8);
                    this.youxia.setVisibility(8);
                    this.che.setImageResource(R.drawable.mmr_power_0);
                } else if (m_stBasicInfo.energy_flow == 1) {
                    this.zuoqian.setVisibility(0);
                    this.youqian.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuoqian.setImageResource(R.drawable.mmr_power_zuoqianshang);
                    this.youqian.setImageResource(R.drawable.mmr_power_youqianshang);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_1);
                } else if (m_stBasicInfo.energy_flow == 2) {
                    this.zuoqian.setVisibility(0);
                    this.youqian.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuoyou);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouzuo);
                    this.zuoqian.setImageResource(R.drawable.mmr_power_zuoqianxia);
                    this.youqian.setImageResource(R.drawable.mmr_power_youqianxia);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohouxia);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhouxia);
                    this.che.setImageResource(R.drawable.mmr_power_1);
                } else if (m_stBasicInfo.energy_flow == 3) {
                    this.zuoqian.setVisibility(0);
                    this.youqian.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuoqian.setImageResource(R.drawable.mmr_power_zuoqianshang);
                    this.youqian.setImageResource(R.drawable.mmr_power_youqianshang);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_5);
                } else if (m_stBasicInfo.energy_flow == 4) {
                    this.zuoqian.setVisibility(0);
                    this.youqian.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(0);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuoqian.setImageResource(R.drawable.mmr_power_zuoqianshang);
                    this.youqian.setImageResource(R.drawable.mmr_power_youqianshang);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_6);
                } else if (m_stBasicInfo.energy_flow == 5) {
                    this.zuoqian.setVisibility(0);
                    this.youqian.setVisibility(0);
                    this.zuohou.setVisibility(0);
                    this.youhou.setVisibility(0);
                    this.zhong.setVisibility(0);
                    this.zuoshang.setVisibility(0);
                    this.youshang.setVisibility(8);
                    this.zuoxia.setVisibility(0);
                    this.youxia.setVisibility(0);
                    this.zhong.setImageResource(R.drawable.mmr_power_zhongyouxia);
                    this.zuoshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                    this.zuoxia.setImageResource(R.drawable.mmr_power_houzuozuo);
                    this.youxia.setImageResource(R.drawable.mmr_power_houyouyou);
                    this.zuoqian.setImageResource(R.drawable.mmr_power_zuoqianshang);
                    this.youqian.setImageResource(R.drawable.mmr_power_youqianshang);
                    this.zuohou.setImageResource(R.drawable.mmr_power_zuohoushang);
                    this.youhou.setImageResource(R.drawable.mmr_power_youhoushang);
                    this.che.setImageResource(R.drawable.mmr_power_9);
                }
            }
            if (m_stBasicInfo.energy_flow == 6) {
                this.zuoqian.setVisibility(8);
                this.youqian.setVisibility(8);
                this.zuohou.setVisibility(8);
                this.youhou.setVisibility(8);
                this.zhong.setVisibility(4);
                this.zuoshang.setVisibility(8);
                this.youshang.setVisibility(0);
                this.zuoxia.setVisibility(8);
                this.youxia.setVisibility(8);
                this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                this.che.setImageResource(R.drawable.mmr_power_7);
            } else if (m_stBasicInfo.energy_flow == 7) {
                this.zuoqian.setVisibility(8);
                this.youqian.setVisibility(8);
                this.zuohou.setVisibility(8);
                this.youhou.setVisibility(8);
                this.zhong.setVisibility(4);
                this.zuoshang.setVisibility(8);
                this.youshang.setVisibility(0);
                this.zuoxia.setVisibility(8);
                this.youxia.setVisibility(8);
                this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                this.che.setImageResource(R.drawable.mmr_power_7);
            } else if (m_stBasicInfo.energy_flow == 8) {
                this.zuoqian.setVisibility(8);
                this.youqian.setVisibility(8);
                this.zuohou.setVisibility(8);
                this.youhou.setVisibility(8);
                this.zhong.setVisibility(4);
                this.zuoshang.setVisibility(8);
                this.youshang.setVisibility(0);
                this.zuoxia.setVisibility(8);
                this.youxia.setVisibility(8);
                this.youshang.setImageResource(R.drawable.mmr_power_zhongyoushang);
                this.che.setImageResource(R.drawable.mmr_power_8);
            } else if (m_stBasicInfo.energy_flow == 9) {
                this.zuoqian.setVisibility(8);
                this.youqian.setVisibility(8);
                this.zuohou.setVisibility(8);
                this.youhou.setVisibility(8);
                this.zhong.setVisibility(4);
                this.zuoshang.setVisibility(8);
                this.youshang.setVisibility(0);
                this.zuoxia.setVisibility(8);
                this.youxia.setVisibility(8);
                this.youshang.setImageResource(R.drawable.mmr_power_zhongyouxia);
                this.che.setImageResource(R.drawable.mmr_power_8);
            }
        }
        TextView textView4 = this.Battery_Save;
        if (textView4 != null) {
            textView4.setSelected(m_stBasicInfo.ie_Save_Charging == 1);
        }
        TextView textView5 = this.Battery_Charge;
        if (textView5 != null) {
            textView5.setSelected(m_stBasicInfo.ie_Save_Charging == 2);
        }
    }
}
