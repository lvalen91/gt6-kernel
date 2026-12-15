package com.szchoiceway.canbus.carcool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCKAirfand extends FragmentCanBase {
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.carcool.FragmentCKAirfand.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            FragmentCKAirfand.this.handler.sendEmptyMessage(0);
        }
    };
    private Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.carcool.FragmentCKAirfand.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            FragmentCKAirfand.this.onRefreshView(CarCoolCanbus.getStBasicInfo());
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_carcool_airfand, container, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        registerReceiver();
        this.handler.sendEmptyMessage(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getContext().unregisterReceiver(this.receiver);
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CanUtils.CAN_CAR_AIR_INFO_EVT);
        getContext().registerReceiver(this.receiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(stBasicInfo stBasicInfo) {
        if (getView() == null || getActivity() == null) {
            return;
        }
        ImageView imageView = (ImageView) getView().findViewById(R.id.ivAirOff);
        if (imageView != null) {
            imageView.setSelected(stBasicInfo.airAir == 1);
        }
        TextView textView = (TextView) getView().findViewById(R.id.tvAirOff);
        if (textView != null) {
            textView.setVisibility(stBasicInfo.airAir == 1 ? 8 : 0);
        }
        Button button = (Button) getView().findViewById(R.id.ivSync);
        TextView textView2 = (TextView) getView().findViewById(R.id.tvShiWai);
        if (stBasicInfo.airAir == 0) {
            button.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            textView2.setText("室外" + stBasicInfo.airDoorTemp + "℃");
            button.setVisibility(0);
        }
        TextView textView3 = (TextView) getView().findViewById(R.id.tvAirSeatRightValue);
        if (textView3 != null) {
            textView3.setText(String.valueOf(((double) stBasicInfo.airRightTemperature) / 2.0d));
        }
        TextView textView4 = (TextView) getView().findViewById(R.id.tvAirSeatValue);
        if (textView4 != null) {
            textView4.setText(String.valueOf(((double) stBasicInfo.airLeftTemperature) / 2.0d));
        }
        ImageView imageView2 = (ImageView) getView().findViewById(R.id.ivTopMode);
        if (imageView2 != null) {
            imageView2.setSelected((stBasicInfo.airsupplyMode & 4) > 0);
        }
        ImageView imageView3 = (ImageView) getView().findViewById(R.id.ivRightFrontTou);
        ImageView imageView4 = (ImageView) getView().findViewById(R.id.ivLeftFrontTou);
        if (imageView4 != null) {
            imageView4.setSelected((stBasicInfo.airsupplyMode & 2) > 0);
        }
        if (imageView3 != null) {
            imageView3.setSelected((stBasicInfo.airsupplyMode & 2) > 0);
        }
        ImageView imageView5 = (ImageView) getView().findViewById(R.id.ivLeftFrontJiao);
        ImageView imageView6 = (ImageView) getView().findViewById(R.id.ivRightFrontJiao);
        if (imageView6 != null) {
            imageView6.setSelected((stBasicInfo.airsupplyMode & 1) > 0);
        }
        if (imageView5 != null) {
            imageView5.setSelected((stBasicInfo.airsupplyMode & 1) > 0);
        }
        if (stBasicInfo.airsupplyMode == 0) {
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
        }
    }
}
