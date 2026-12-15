package com.szchoiceway.atmosphere.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.szchoiceway.atmosphere.MainActivity;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.atmosphere.util.AtmosphereUtil;
import com.szchoiceway.canbus.BENZ.TDLandRoverCan;
import com.szchoiceway.canbus.BENZ.stBasicInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;

/* JADX INFO: loaded from: classes.dex */
public class MenuFragment extends BaseFragment implements View.OnClickListener {
    private static final String SELECTID = "SELECTID";
    private static final String TAG = "MenuFragment";
    private BroadcastReceiver mModel = new BroadcastReceiver() { // from class: com.szchoiceway.atmosphere.ui.MenuFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MenuFragment.this.onRefreshView();
        }
    };
    private stBasicInfo m_stBasicInfo;
    private int selectId;

    @Override // com.szchoiceway.atmosphere.base.BaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_atmosphere_menu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshView() {
        stBasicInfo stbasicinfoGetstBasicInfo = TDLandRoverCan.GetstBasicInfo();
        this.m_stBasicInfo = stbasicinfoGetstBasicInfo;
        if (stbasicinfoGetstBasicInfo.iAmbientLightColor == 1) {
            refreshSelected(R.id.btnClassic);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 2) {
            refreshSelected(R.id.btnDynamicRed);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 6) {
            refreshSelected(R.id.btnJungleGreen);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 5) {
            refreshSelected(R.id.btnPurple);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 4) {
            refreshSelected(R.id.btnSeaBlue);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 3) {
            refreshSelected(R.id.btnSunOrange);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 7) {
            refreshSelected(R.id.btnse7);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 8) {
            refreshSelected(R.id.btnse8);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 9) {
            refreshSelected(R.id.btnse9);
        } else if (this.m_stBasicInfo.iAmbientLightColor == 10) {
            refreshSelected(R.id.btnse10);
        } else {
            Log.e(TAG, "no color " + this.m_stBasicInfo.iAmbientLightColor);
        }
        if (this.m_stBasicInfo.iAmbientLightColor <= 10) {
            AtmosphereFragment fragment = AtmosphereFragment.getFragment(this.m_stBasicInfo.iAmbientLightColor, this.m_stBasicInfo.iAmbientLightBrightness);
            Fragment fragmentFindFragmentById = getActivity().getSupportFragmentManager().findFragmentById(R.id.frame_content);
            if (!(fragmentFindFragmentById instanceof AtmosphereFragment) || fragmentFindFragmentById == null) {
                ((MainActivity) getActivity()).showContentFragment(fragment);
            }
            fragment.onResh();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x009a  */
    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.btnClassic).setOnClickListener(this);
        view.findViewById(R.id.btnDynamicRed).setOnClickListener(this);
        view.findViewById(R.id.btnSunOrange).setOnClickListener(this);
        view.findViewById(R.id.btnSeaBlue).setOnClickListener(this);
        view.findViewById(R.id.btnPurple).setOnClickListener(this);
        view.findViewById(R.id.btnse7).setOnClickListener(this);
        view.findViewById(R.id.btnse8).setOnClickListener(this);
        view.findViewById(R.id.btnse9).setOnClickListener(this);
        view.findViewById(R.id.btnse10).setOnClickListener(this);
        view.findViewById(R.id.btnJungleGreen).setOnClickListener(this);
        Object obj = CacheMemoryUtils.getInstance().get(SELECTID);
        if (obj != null) {
            Integer num = (Integer) obj;
            if (num.intValue() != 0) {
                View view2 = new View(view.getContext());
                view2.setId(num.intValue());
                onClick(view2);
                showFragment(AtmosphereFragment.getFragment(color2(num)));
            } else {
                refreshSelected(R.id.btnClassic);
                showFragment(AtmosphereFragment.getFragment(1));
            }
        } else {
            refreshSelected(R.id.btnClassic);
            showFragment(AtmosphereFragment.getFragment(1));
        }
        registerReceiver();
    }

    private int color2(Integer selectId) {
        switch (selectId.intValue()) {
            case R.id.btnClassic /* -1609954870 */:
                return 1;
            case R.id.btnDynamicRed /* -1609954842 */:
                return 2;
            case R.id.btnJungleGreen /* -1609954753 */:
                return 6;
            case R.id.btnPurple /* -1609954554 */:
                return 5;
            case R.id.btnSeaBlue /* -1609954459 */:
                return 4;
            case R.id.btnSunOrange /* -1609954419 */:
                return 3;
            case R.id.btnse10 /* -1609954323 */:
                return 10;
            case R.id.btnse7 /* -1609954322 */:
                return 7;
            case R.id.btnse8 /* -1609954321 */:
                return 8;
            case R.id.btnse9 /* -1609954320 */:
                return 9;
            default:
                return 0;
        }
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModel, intentFilter);
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getContext().unregisterReceiver(this.mModel);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnClassic /* -1609954870 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(1);
                break;
            case R.id.btnDynamicRed /* -1609954842 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(2);
                break;
            case R.id.btnJungleGreen /* -1609954753 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(6);
                break;
            case R.id.btnPurple /* -1609954554 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(5);
                break;
            case R.id.btnSeaBlue /* -1609954459 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(4);
                break;
            case R.id.btnSunOrange /* -1609954419 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(3);
                break;
            case R.id.btnse10 /* -1609954323 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(10);
                break;
            case R.id.btnse7 /* -1609954322 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(7);
                break;
            case R.id.btnse8 /* -1609954321 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(8);
                break;
            case R.id.btnse9 /* -1609954320 */:
                AtmosphereUtil.getInstance().setAtmosphereColor(9);
                break;
        }
    }

    private void refreshSelected(int resId) {
        this.selectId = resId;
        getView().findViewById(R.id.btnOff).setSelected(resId == R.id.btnOff);
        getView().findViewById(R.id.btnClassic).setSelected(resId == R.id.btnClassic);
        getView().findViewById(R.id.btnDynamicRed).setSelected(resId == R.id.btnDynamicRed);
        getView().findViewById(R.id.btnSunOrange).setSelected(resId == R.id.btnSunOrange);
        getView().findViewById(R.id.btnSeaBlue).setSelected(resId == R.id.btnSeaBlue);
        getView().findViewById(R.id.btnPurple).setSelected(resId == R.id.btnPurple);
        getView().findViewById(R.id.btnJungleGreen).setSelected(resId == R.id.btnJungleGreen);
        getView().findViewById(R.id.btnse7).setSelected(resId == R.id.btnse7);
        getView().findViewById(R.id.btnse8).setSelected(resId == R.id.btnse8);
        getView().findViewById(R.id.btnse9).setSelected(resId == R.id.btnse9);
        getView().findViewById(R.id.btnse10).setSelected(resId == R.id.btnse10);
    }

    private void showFragment(BaseFragment fragment) {
        if (fragment != null && (getActivity() instanceof MainActivity)) {
            ((MainActivity) getActivity()).showContentFragment(fragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CacheMemoryUtils.getInstance().put(SELECTID, Integer.valueOf(this.selectId));
    }
}
