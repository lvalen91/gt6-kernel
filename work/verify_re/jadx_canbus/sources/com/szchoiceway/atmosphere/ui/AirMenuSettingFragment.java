package com.szchoiceway.atmosphere.ui;

import android.os.Bundle;
import android.view.View;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.canbus.BENZ.AirSettingMainActivity;
import com.szchoiceway.canbus.BENZ.RadarSoundFragment;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class AirMenuSettingFragment extends BaseFragment implements View.OnClickListener {
    @Override // com.szchoiceway.atmosphere.base.BaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_airmenu_setting;
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.btnOff).setOnClickListener(this);
        view.findViewById(R.id.btnFrontWindow).setOnClickListener(this);
        view.findViewById(R.id.btnAfterWindow).setOnClickListener(this);
        view.findViewById(R.id.btnPowerSupply).setOnClickListener(this);
        view.findViewById(R.id.btnPower).setOnClickListener(this);
        view.findViewById(R.id.btnAir).setOnClickListener(this);
        view.findViewById(R.id.btnAirClean).setOnClickListener(this);
        view.findViewById(R.id.btnInduction).setOnClickListener(this);
        view.findViewById(R.id.btnVentilate).setOnClickListener(this);
        view.findViewById(R.id.btnZone).setOnClickListener(this);
        view.findViewById(R.id.btnRudder).setOnClickListener(this);
        view.findViewById(R.id.btnAirSetting).setOnClickListener(this);
        view.findViewById(R.id.btnRadar).setOnClickListener(this);
        view.findViewById(R.id.btnlanguage).setOnClickListener(this);
        refreshView(R.id.btnFrontWindow);
        refreshText(R.id.tvFrontWindow);
        showFragment(AirContentFragment.getFragment(R.array.frontWindow));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnAfterWindow /* -1609955059 */:
                refreshText(R.id.tvAfterWindow);
                refreshView(R.id.btnAfterWindow);
                showFragment(AirContentFragment.getFragment(R.array.afterWindow));
                break;
            case R.id.btnAir /* -1609955058 */:
                refreshText(R.id.tvAir);
                refreshView(R.id.btnAir);
                showFragment(AirContentFragment.getFragment(R.array.air));
                break;
            case R.id.btnAirClean /* -1609955056 */:
                refreshText(R.id.tvAirClean);
                refreshView(R.id.btnAirClean);
                showFragment(AirContentFragment.getFragment(R.array.airclean));
                break;
            case R.id.btnAirSetting /* -1609955050 */:
                refreshText(R.id.tvAirSetting);
                refreshView(R.id.btnAirSetting);
                showFragment(AirContentFragment.getFragment(R.array.air_setting));
                break;
            case R.id.btnFrontWindow /* -1609954800 */:
                refreshText(R.id.tvFrontWindow);
                refreshView(R.id.btnFrontWindow);
                showFragment(AirContentFragment.getFragment(R.array.frontWindow));
                break;
            case R.id.btnInduction /* -1609954766 */:
                refreshText(R.id.tvInduction);
                refreshView(R.id.btnInduction);
                showFragment(AirContentFragment.getFragment(R.array.induction));
                break;
            case R.id.btnOff /* -1609954643 */:
                refreshView(R.id.btnOff);
                SendCmdLstToCanbus(CanApp.getInstance(), new byte[]{-31, 2, 0, 0});
                break;
            case R.id.btnPower /* -1609954624 */:
                refreshText(R.id.tvPower);
                refreshView(R.id.btnPower);
                showFragment(AirContentFragment.getFragment(R.array.power));
                break;
            case R.id.btnPowerSupply /* -1609954623 */:
                refreshText(R.id.tvPowerSupply);
                refreshView(R.id.btnPowerSupply);
                showFragment(AirContentFragment.getFragment(R.array.powerSupply));
                break;
            case R.id.btnRadar /* -1609954544 */:
                refreshText(R.id.tvRadar);
                refreshView(R.id.btnRadar);
                showFragment(new RadarSoundFragment());
                break;
            case R.id.btnRudder /* -1609954464 */:
                refreshText(R.id.tvRudder);
                refreshView(R.id.btnRudder);
                showFragment(AirContentFragment.getFragment(R.array.rudder));
                break;
            case R.id.btnVentilate /* -1609954388 */:
                refreshText(R.id.tvVentilate);
                refreshView(R.id.btnVentilate);
                showFragment(AirContentFragment.getFragment(R.array.ventilate));
                break;
            case R.id.btnZone /* -1609954355 */:
                refreshText(R.id.tvZone);
                refreshView(R.id.btnZone);
                showFragment(AirContentFragment.getFragment(R.array.zone));
                break;
            case R.id.btnlanguage /* -1609954330 */:
                refreshText(R.id.tvlanguage);
                refreshView(R.id.btnlanguage);
                showFragment(AirContentFragment.getFragment(R.array.language_settings));
                break;
        }
    }

    private void refreshView(int resId) {
        int[] iArr = {R.id.btnOff, R.id.btnFrontWindow, R.id.btnAfterWindow, R.id.btnPowerSupply, R.id.btnPower, R.id.btnAir, R.id.btnAirClean, R.id.btnInduction, R.id.btnZone, R.id.btnVentilate, R.id.btnRudder, R.id.btnAirSetting, R.id.btnRadar, R.id.btnlanguage};
        for (int i = 0; i < 14; i++) {
            int i2 = iArr[i];
            if (i2 == resId) {
                getView().findViewById(i2).setSelected(true);
            } else {
                getView().findViewById(i2).setSelected(false);
            }
        }
    }

    private void refreshText(int resId) {
        int[] iArr = {R.id.tvFrontWindow, R.id.tvAfterWindow, R.id.tvPower, R.id.tvZone, R.id.tvAir, R.id.tvAirClean, R.id.tvVentilate, R.id.tvRudder, R.id.tvRadar, R.id.tvlanguage};
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            View viewFindViewById = getView().findViewById(i2);
            if (viewFindViewById != null) {
                if (i2 == resId) {
                    viewFindViewById.setSelected(true);
                } else {
                    viewFindViewById.setSelected(false);
                }
            }
        }
    }

    private void showFragment(BaseFragment fragment) {
        if (fragment != null && (getActivity() instanceof AirSettingMainActivity)) {
            ((AirSettingMainActivity) getActivity()).showContentFragment(fragment);
        }
    }
}
