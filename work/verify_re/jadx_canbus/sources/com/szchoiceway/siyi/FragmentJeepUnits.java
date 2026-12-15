package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepUnits extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_units_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_units_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.rdbAmerican, R.id.rdbMetric, R.id.rdbUnitsCustom, R.id.rdbLKM, R.id.rdbKML, R.id.rdbMPGUS, R.id.rdbMPGUK, R.id.rdbKM, R.id.rdbMi, R.id.rdbCentigrade, R.id.rdbFahrenheit, R.id.rdbPsi, R.id.rdbKpa, R.id.rdbBar, R.id.rdbSpeedKM, R.id.rdbSpeedMi};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.rdbAmerican);
        if (radioButton != null) {
            radioButton.setChecked(m_stBasicInfo.byUnitSet == 0);
        }
        RadioButton radioButton2 = (RadioButton) this.mMainView.findViewById(R.id.rdbMetric);
        if (radioButton2 != null) {
            radioButton2.setChecked(m_stBasicInfo.byUnitSet == 1);
        }
        RadioButton radioButton3 = (RadioButton) this.mMainView.findViewById(R.id.rdbUnitsCustom);
        if (radioButton3 != null) {
            radioButton3.setChecked(m_stBasicInfo.byUnitSet == 2);
        }
        View viewFindViewById = this.mMainView.findViewById(R.id.layout_CustomUnit);
        if (m_stBasicInfo.byUnitSet == 2) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        RadioButton radioButton4 = (RadioButton) this.mMainView.findViewById(R.id.rdbLKM);
        if (radioButton4 != null) {
            radioButton4.setChecked(m_stBasicInfo.bFuelConsumption == 0);
        }
        RadioButton radioButton5 = (RadioButton) this.mMainView.findViewById(R.id.rdbKML);
        if (radioButton5 != null) {
            radioButton5.setChecked(m_stBasicInfo.bFuelConsumption == 1);
        }
        RadioButton radioButton6 = (RadioButton) this.mMainView.findViewById(R.id.rdbMPGUS);
        if (radioButton6 != null) {
            radioButton6.setChecked(m_stBasicInfo.bFuelConsumption == 2);
        }
        RadioButton radioButton7 = (RadioButton) this.mMainView.findViewById(R.id.rdbMPGUK);
        if (radioButton7 != null) {
            radioButton7.setChecked(m_stBasicInfo.bFuelConsumption == 3);
        }
        RadioButton radioButton8 = (RadioButton) this.mMainView.findViewById(R.id.rdbKM);
        if (radioButton8 != null) {
            radioButton8.setChecked(m_stBasicInfo.bDistance == 0);
        }
        RadioButton radioButton9 = (RadioButton) this.mMainView.findViewById(R.id.rdbMi);
        if (radioButton9 != null) {
            radioButton9.setChecked(m_stBasicInfo.bDistance == 1);
        }
        RadioButton radioButton10 = (RadioButton) this.mMainView.findViewById(R.id.rdbCentigrade);
        if (radioButton10 != null) {
            radioButton10.setChecked(m_stBasicInfo.bTemperature == 0);
        }
        RadioButton radioButton11 = (RadioButton) this.mMainView.findViewById(R.id.rdbFahrenheit);
        if (radioButton11 != null) {
            radioButton11.setChecked(m_stBasicInfo.bTemperature == 1);
        }
        RadioButton radioButton12 = (RadioButton) this.mMainView.findViewById(R.id.rdbPsi);
        if (radioButton12 != null) {
            radioButton12.setChecked(m_stBasicInfo.bPressure == 0);
        }
        RadioButton radioButton13 = (RadioButton) this.mMainView.findViewById(R.id.rdbKpa);
        if (radioButton13 != null) {
            radioButton13.setChecked(m_stBasicInfo.bPressure == 1);
        }
        RadioButton radioButton14 = (RadioButton) this.mMainView.findViewById(R.id.rdbBar);
        if (radioButton14 != null) {
            radioButton14.setChecked(m_stBasicInfo.bPressure == 2);
        }
        RadioButton radioButton15 = (RadioButton) this.mMainView.findViewById(R.id.rdbSpeedKM);
        if (radioButton15 != null) {
            radioButton15.setChecked(m_stBasicInfo.iSpeed == 0);
        }
        RadioButton radioButton16 = (RadioButton) this.mMainView.findViewById(R.id.rdbSpeedMi);
        if (radioButton16 != null) {
            radioButton16.setChecked(m_stBasicInfo.iSpeed == 1);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.rdbAmerican /* -1609953239 */:
                bArr = new byte[]{-58, 2, 1, 0};
                break;
            case R.id.rdbBar /* -1609953218 */:
                bArr = new byte[]{-58, 2, 7, 2};
                break;
            case R.id.rdbCentigrade /* -1609953206 */:
                bArr = new byte[]{-58, 2, 4, 0};
                break;
            case R.id.rdbFahrenheit /* -1609953193 */:
                bArr = new byte[]{-58, 2, 4, 1};
                break;
            case R.id.rdbKM /* -1609953171 */:
                bArr = new byte[]{-58, 2, 3, 0};
                break;
            case R.id.rdbKML /* -1609953170 */:
                bArr = new byte[]{-58, 2, 5, 1};
                break;
            case R.id.rdbKpa /* -1609953167 */:
                bArr = new byte[]{-58, 2, 7, 1};
                break;
            case R.id.rdbLKM /* -1609953166 */:
                bArr = new byte[]{-58, 2, 5, 0};
                break;
            case R.id.rdbMPGUK /* -1609953156 */:
                bArr = new byte[]{-58, 2, 5, 3};
                break;
            case R.id.rdbMPGUS /* -1609953155 */:
                bArr = new byte[]{-58, 2, 5, 2};
                break;
            case R.id.rdbMetric /* -1609953147 */:
                bArr = new byte[]{-58, 2, 1, 1};
                break;
            case R.id.rdbMi /* -1609953146 */:
                bArr = new byte[]{-58, 2, 3, 1};
                break;
            case R.id.rdbPsi /* -1609953123 */:
                bArr = new byte[]{-58, 2, 7, 0};
                break;
            case R.id.rdbSpeedKM /* -1609953095 */:
                bArr = new byte[]{-58, 2, 8, 0};
                break;
            case R.id.rdbSpeedMi /* -1609953094 */:
                bArr = new byte[]{-58, 2, 8, 1};
                break;
            case R.id.rdbUnitsCustom /* -1609953059 */:
                bArr = new byte[]{-58, 2, 1, 2};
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
