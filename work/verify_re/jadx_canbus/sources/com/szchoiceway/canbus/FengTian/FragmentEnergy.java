package com.szchoiceway.canbus.FengTian;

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
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.EnergyView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentEnergy extends FragmentCanBase {
    private static final int MAX_FUEL_VAL = 12;
    private static final int REFRESH_WHAT_UI = 3344;
    private View mView;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.FengTian.FragmentEnergy.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT.equals(intent.getAction())) {
                CarAirState carAirState = (CarAirState) intent.getParcelableExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO);
                FragmentEnergy.this.handler.removeMessages(FragmentEnergy.REFRESH_WHAT_UI);
                Message.obtain(FragmentEnergy.this.handler, FragmentEnergy.REFRESH_WHAT_UI, carAirState).sendToTarget();
            }
        }
    };
    private Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.FengTian.FragmentEnergy.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what != FragmentEnergy.REFRESH_WHAT_UI) {
                return;
            }
            FragmentEnergy.this.onRefreshView((CarAirState) msg.obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView(CarAirState carAirState) {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int[] iArr = new int[5];
        if (carAirState.bAcOn) {
            iArr[1] = 12;
        }
        if (carAirState.byRearFunStrength > 0 || carAirState.byFunStrength > 0) {
            iArr[2] = 12;
        }
        if (carAirState.bOutCircleOn) {
            iArr[4] = 12;
        }
        if (carAirState.bRearOn) {
            iArr[3] = 12;
        }
        if (carAirState.bHuaFenOn) {
            iArr[0] = 12;
        }
        EnergyView energyView = (EnergyView) this.mView.findViewById(R.id.energyView);
        if (energyView != null) {
            energyView.setValue(iArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mUINumber == 127) {
            return inflater.inflate(R.layout.fragment_landrover_energy_td_1600x720, container, false);
        }
        if (this.mUINumber == 126) {
            return inflater.inflate(R.layout.fragment_landrover_energy_td_nav, container, false);
        }
        return inflater.inflate(R.layout.fragment_landrover_energy_td, container, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mView = view;
        view.findViewById(R.id.ibChairHeat).setVisibility(8);
        view.findViewById(R.id.ibAC).setVisibility(8);
        view.findViewById(R.id.ibLeftRearChair).setVisibility(8);
        view.findViewById(R.id.ibFenshan).setVisibility(8);
        view.findViewById(R.id.ibFrontWindow).setVisibility(8);
        view.findViewById(R.id.ibFrontforland).setVisibility(8);
        DayNightImageButton dayNightImageButton = (DayNightImageButton) view.findViewById(R.id.ibWheelInfo);
        if (dayNightImageButton != null) {
            dayNightImageButton.setImageResource(R.drawable.ic_ft_circulation);
        }
        DayNightImageButton dayNightImageButton2 = (DayNightImageButton) view.findViewById(R.id.ibRightFrontChair);
        if (dayNightImageButton2 != null) {
            dayNightImageButton2.setImageResource(R.drawable.svg_huafen_n);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        getActivity().registerReceiver(this.receiver, intentFilter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getActivity().unregisterReceiver(this.receiver);
    }
}
