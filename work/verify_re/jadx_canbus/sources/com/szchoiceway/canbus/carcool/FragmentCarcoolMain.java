package com.szchoiceway.canbus.carcool;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCarcoolMain extends FragmentCanBase {
    private static final String FRAGMENT_AIRFAND = "LandRover_CK_AirFand";
    private static final String FRAGMENT_DASHBOARD = "LandRover_CK_Dashboard";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_toyota_main_horizontal, container, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.layDriveInfo);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String string = getArguments().getString("FragmentNum");
        if (string == null) {
            getActivity().finish();
        } else {
            repaceFragment(string);
        }
    }

    private void repaceFragment(String fragmentNum) {
        FragmentCKDashboard fragmentCKDashboard;
        fragmentNum.hashCode();
        if (fragmentNum.equals(FRAGMENT_DASHBOARD)) {
            fragmentCKDashboard = new FragmentCKDashboard();
        } else {
            if (fragmentNum.equals(FRAGMENT_AIRFAND)) {
                startActivity(new Intent(getContext(), (Class<?>) CarcoolAirActivity.class));
                getActivity().finish();
            }
            fragmentCKDashboard = null;
        }
        if (fragmentCKDashboard != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentCKDashboard, fragmentNum);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
