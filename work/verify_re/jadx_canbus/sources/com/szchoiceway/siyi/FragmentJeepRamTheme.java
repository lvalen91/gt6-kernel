package com.szchoiceway.siyi;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepRamTheme extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_ram_theme_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_ram_theme_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        int[] iArr = {R.id.rdb_ram_theme_1, R.id.rdb_ram_theme_2, R.id.rdb_ram_theme_3, R.id.rdb_ram_theme_4, R.id.rdb_ram_theme_5};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        OnRefreshXPCarSetInofo();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.rdb_ram_theme_1 /* -1609953053 */:
                bArr = new byte[]{-58, 2, -52, 0};
                break;
            case R.id.rdb_ram_theme_2 /* -1609953052 */:
                bArr = new byte[]{-58, 2, -52, 1};
                break;
            case R.id.rdb_ram_theme_3 /* -1609953051 */:
                bArr = new byte[]{-58, 2, -52, 2};
                break;
            case R.id.rdb_ram_theme_4 /* -1609953050 */:
                bArr = new byte[]{-58, 2, -52, 3};
                break;
            case R.id.rdb_ram_theme_5 /* -1609953049 */:
                bArr = new byte[]{-58, 2, -52, 4};
                break;
            default:
                bArr = null;
                break;
        }
        if (bArr != null) {
            SendCmdLstToCanbus(bArr);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.mMainView == null) {
            return;
        }
        int i = m_stBasicInfo.iRamThemeNum;
        Log.e(TAG, "OnRefreshXPCarSetInofo: " + m_stBasicInfo.iRamThemeNum);
        ((RadioButton) this.mMainView.findViewById(R.id.rdb_ram_theme_1)).setChecked(i == 0);
        ((RadioButton) this.mMainView.findViewById(R.id.rdb_ram_theme_2)).setChecked(i == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdb_ram_theme_3)).setChecked(i == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdb_ram_theme_4)).setChecked(i == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdb_ram_theme_5)).setChecked(i == 4);
    }
}
