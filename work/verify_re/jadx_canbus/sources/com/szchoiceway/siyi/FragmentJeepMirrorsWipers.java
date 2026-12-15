package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepMirrorsWipers extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_mirrors_wipers_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_mirrors_wipers_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        View viewFindViewById = view.findViewById(R.id.chkMirrorDimer);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        View viewFindViewById2 = view.findViewById(R.id.chkHeadlightWiper);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
        View viewFindViewById3 = view.findViewById(R.id.chkWiperOn);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        NotoggleCheckBox notoggleCheckBox = (NotoggleCheckBox) view.findViewById(R.id.chkMirrorDimer);
        if (notoggleCheckBox != null) {
            notoggleCheckBox.setChecked(m_stBasicInfo.bDimmingRearviewMirror);
        }
        NotoggleCheckBox notoggleCheckBox2 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkHeadlightWiper);
        if (notoggleCheckBox2 != null) {
            notoggleCheckBox2.setChecked(m_stBasicInfo.bHeadlightWipersStartAutomatically);
        }
        NotoggleCheckBox notoggleCheckBox3 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkWiperOn);
        if (notoggleCheckBox3 != null) {
            notoggleCheckBox3.setChecked(m_stBasicInfo.bRain_sensingWipers);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.chkHeadlightWiper) {
            int i = !m_stBasicInfo.bHeadlightWipersStartAutomatically ? 1 : 0;
            byte[] bArr = {-58, 2, 38, 0};
            if (this.mLogoType == 273) {
                bArr[2] = 34;
            }
            bArr[3] = (byte) i;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id == R.id.chkMirrorDimer) {
            byte[] bArr2 = {-58, 2, 39, 0};
            bArr2[3] = (byte) (!m_stBasicInfo.bDimmingRearviewMirror ? 1 : 0);
            SendCmdLstToCanbus(bArr2);
        } else {
            if (id != R.id.chkWiperOn) {
                return;
            }
            byte[] bArr3 = {-58, 2, -81, 0};
            bArr3[3] = (byte) (!m_stBasicInfo.bRain_sensingWipers ? 1 : 0);
            SendCmdLstToCanbus(bArr3);
        }
    }
}
