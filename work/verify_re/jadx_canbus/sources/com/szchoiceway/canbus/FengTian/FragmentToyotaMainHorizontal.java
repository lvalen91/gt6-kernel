package com.szchoiceway.canbus.FengTian;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.BENZ.FragmentLandRover4x4Info;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.SelectStateTextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentToyotaMainHorizontal extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_AIR_FANMODE = "LandRover_AirFanMode";
    public static final String FRAGMENT_CAR_SETTING = "LandRover_CAR_SETTING";
    public static final String FRAGMENT_CUR_FUEL = "LandRover_CUR_FUEL";
    public static final String FRAGMENT_Energy = "LandRover_Energy";
    public static final String FRAGMENT_GONGFANG = "LandRover_GONGFANG";
    public static final String FRAGMENT_HIS_FUEL = "LandRover_HIS_FUEL";
    public static final String FRAGMENT_OTHER_SETTING = "LandRover_OTHER_SETTING";
    private static final String FRAGMENT_TAG_WHEEL_RULER = "LandRover_WHEEL_RULER";
    private static final String LandRover_4x4iInfo = "LandRover_4x4iInfo";
    public static final String LandRover_Driving_Style = "LandRover_Driving_Style";
    private static final int WHAT_INIT_UI = 17493;
    private static String currentPage = null;
    private static final String daynight = "com.szchoiceway.eventcenter.EventUtils.HANDLER_DAY_NIGHT_MODE_EVENT";
    private static FragmentToyotaMainHorizontal fragment;
    private String mFragmentNum;
    private boolean mInitVar = true;
    private Handler mhandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.canbus.FengTian.FragmentToyotaMainHorizontal.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == FragmentToyotaMainHorizontal.WHAT_INIT_UI) {
                FragmentToyotaMainHorizontal fragmentToyotaMainHorizontal = FragmentToyotaMainHorizontal.this;
                fragmentToyotaMainHorizontal.repaceFragment(fragmentToyotaMainHorizontal.mFragmentNum);
            }
        }
    };
    private View view;

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        currentPage = null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_toyota_main_horizontal, container, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.view = view;
        view.findViewById(R.id.btnCurFuel).setOnClickListener(this);
        view.findViewById(R.id.btnHisFuel).setOnClickListener(this);
        view.findViewById(R.id.btnCarSet).setOnClickListener(this);
        view.findViewById(R.id.BtnCarGongfang).setOnClickListener(this);
        view.findViewById(R.id.btnOtherSet).setOnClickListener(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInitVar) {
            Log.e("FragmentToyotaMainHorizontal", "onResume+");
            String string = getArguments().getString("FragmentNum");
            if (string == null) {
                string = FRAGMENT_CUR_FUEL;
            }
            repaceFragment(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void repaceFragment(String fragmentNum) {
        Fragment fragmentCurFuel;
        if (fragmentNum == null || !fragmentNum.equals(currentPage)) {
            currentPage = fragmentNum;
            if (fragmentNum == null) {
                fragmentNum = "";
            }
            this.mFragmentNum = fragmentNum;
            byte b = -1;
            switch (fragmentNum.hashCode()) {
                case -2038193251:
                    if (fragmentNum.equals(FRAGMENT_OTHER_SETTING)) {
                        b = 8;
                    }
                    break;
                case -2027722354:
                    if (fragmentNum.equals(FRAGMENT_TAG_WHEEL_RULER)) {
                        b = 10;
                    }
                    break;
                case -1851466911:
                    if (fragmentNum.equals(FRAGMENT_CAR_SETTING)) {
                        b = 6;
                    }
                    break;
                case -1374068441:
                    if (fragmentNum.equals(FRAGMENT_HIS_FUEL)) {
                        b = 4;
                    }
                    break;
                case -1165439380:
                    if (fragmentNum.equals(FRAGMENT_Energy)) {
                        b = 1;
                    }
                    break;
                case -672082251:
                    if (fragmentNum.equals(LandRover_Driving_Style)) {
                        b = 2;
                    }
                    break;
                case 17922192:
                    if (fragmentNum.equals(FRAGMENT_AIR_FANMODE)) {
                        b = 0;
                    }
                    break;
                case 309276555:
                    if (fragmentNum.equals(LandRover_4x4iInfo)) {
                        b = 9;
                    }
                    break;
                case 533294905:
                    if (fragmentNum.equals(FRAGMENT_CUR_FUEL)) {
                        b = 3;
                    }
                    break;
                case 2042814105:
                    if (fragmentNum.equals(FRAGMENT_GONGFANG)) {
                        b = 7;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    Intent intent = new Intent(getActivity(), (Class<?>) FtAirModeActivity.class);
                    intent.putExtra("autoClose", getArguments().getBoolean("autoClose"));
                    startActivity(intent);
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                    WgtHideView(R.id.layDriveInfo, false);
                    return;
                case 1:
                    startActivity(new Intent(getActivity(), (Class<?>) FtEngroyActivity.class));
                    WgtHideView(R.id.layDriveInfo, false);
                    if (getActivity() != null) {
                        getActivity().finish();
                        return;
                    }
                    return;
                case 2:
                case 3:
                    fragmentCurFuel = new FragmentCurFuel();
                    WgtHideView(R.id.layDriveInfo, true);
                    refreshView(R.id.btnCurFuel);
                    break;
                case 4:
                    fragmentCurFuel = new FragmentHisFuel();
                    WgtHideView(R.id.layDriveInfo, true);
                    refreshView(R.id.btnHisFuel);
                    break;
                case 5:
                case 6:
                default:
                    fragmentCurFuel = new FragmentChwySet();
                    WgtHideView(R.id.layDriveInfo, true);
                    refreshView(R.id.btnCarSet);
                    break;
                case 7:
                    fragmentCurFuel = new FragmentCamryAmp();
                    WgtHideView(R.id.layDriveInfo, true);
                    refreshView(R.id.BtnCarGongfang);
                    break;
                case 8:
                    fragmentCurFuel = new FragmentAirAndCarYear();
                    WgtHideView(R.id.layDriveInfo, true);
                    refreshView(R.id.btnOtherSet);
                    break;
                case 9:
                case 10:
                    fragmentCurFuel = new FragmentLandRover4x4Info();
                    WgtHideView(R.id.layDriveInfo, false);
                    break;
            }
            if (fragmentCurFuel != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentCurFuel, fragmentNum);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    private void WgtHideView(int id, boolean show) {
        View view = this.view;
        if (view != null) {
            view.findViewById(id).setVisibility(show ? 0 : 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnCarGongfang /* -1609957359 */:
                repaceFragment(FRAGMENT_GONGFANG);
                break;
            case R.id.btnCarSet /* -1609954990 */:
                repaceFragment(FRAGMENT_CAR_SETTING);
                break;
            case R.id.btnCurFuel /* -1609954864 */:
                repaceFragment(FRAGMENT_CUR_FUEL);
                break;
            case R.id.btnHisFuel /* -1609954778 */:
                repaceFragment(FRAGMENT_HIS_FUEL);
                break;
            case R.id.btnOtherSet /* -1609954642 */:
                repaceFragment(FRAGMENT_OTHER_SETTING);
                break;
        }
    }

    private void refreshView(int resId) {
        int[] iArr = {R.id.btnCurFuel, R.id.btnHisFuel, R.id.btnCarSet, R.id.BtnCarGongfang, R.id.btnOtherSet};
        for (int i = 0; i < 5; i++) {
            SelectStateTextView selectStateTextView = (SelectStateTextView) this.view.findViewById(iArr[i]);
            if (resId == iArr[i]) {
                selectStateTextView.setSelected(true);
            } else {
                selectStateTextView.setSelected(false);
            }
        }
    }
}
