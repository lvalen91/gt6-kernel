package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepOther extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_other_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_other_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.rdbHeatOff, R.id.rdbHeatRemote, R.id.rdbHeatAll};
        for (int i = 0; i < 3; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((RadioButton) view.findViewById(R.id.rdbHeatAll)).setChecked(m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeatRemote)).setChecked(m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeatOff)).setChecked(m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 == 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.rdbHeatAll /* -1609953178 */:
                bArr = new byte[]{-58, 2, -112, 2};
                break;
            case R.id.rdbHeatOff /* -1609953177 */:
                bArr = new byte[]{-58, 2, -112, 0};
                break;
            case R.id.rdbHeatRemote /* -1609953176 */:
                bArr = new byte[]{-58, 2, -112, 1};
                break;
            default:
                bArr = null;
                break;
        }
        if (bArr != null) {
            SendCmdLstToCanbus(bArr);
        }
    }
}
