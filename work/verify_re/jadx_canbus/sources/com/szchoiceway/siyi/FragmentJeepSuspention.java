package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.RiChan.RichanXBSCan;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepSuspention extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_suspend_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_suspend_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkAutoAjust, R.id.chkTireJack, R.id.chkTransportMode, R.id.chkWheelCalibration, R.id.rdbAll, R.id.rdbWarning, R.id.chkAeroMode, R.id.chkFlashLightSwithLower, R.id.chkSoundHornWithLower, R.id.chkAutoEntryOrExitSuspension};
        for (int i = 0; i < 10; i++) {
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
        ((NotoggleCheckBox) view.findViewById(R.id.chkAutoAjust)).setChecked(m_stBasicInfo.bOnOffAutomaticallyAdjust);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbWarning)).setChecked(m_stBasicInfo.bSuspensionInforDisplay);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAll)).setChecked(!m_stBasicInfo.bSuspensionInforDisplay);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkTireJack)).setChecked(m_stBasicInfo.bTireJack);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkTransportMode)).setChecked(m_stBasicInfo.bTransportMode);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkWheelCalibration)).setChecked(m_stBasicInfo.bWheelCalibrationMode);
        NotoggleCheckBox notoggleCheckBox = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAeroMode);
        if (notoggleCheckBox != null) {
            notoggleCheckBox.setChecked(m_stBasicInfo.bAeroMode);
        }
        NotoggleCheckBox notoggleCheckBox2 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkFlashLightSwithLower);
        if (notoggleCheckBox2 != null) {
            notoggleCheckBox2.setChecked(m_stBasicInfo.bFlashLightSwithLower);
        }
        NotoggleCheckBox notoggleCheckBox3 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkSoundHornWithLower);
        if (notoggleCheckBox3 != null) {
            notoggleCheckBox3.setChecked(m_stBasicInfo.bSoundHornWithLower);
        }
        NotoggleCheckBox notoggleCheckBox4 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoEntryOrExitSuspension);
        if (notoggleCheckBox4 != null) {
            notoggleCheckBox4.setChecked(m_stBasicInfo.bAutoEntryOrExitSuspension);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4 = null;
        switch (view.getId()) {
            case R.id.chkAeroMode /* -1609954276 */:
                int i = !m_stBasicInfo.bAeroMode ? 1 : 0;
                if (this.mCustomerType == 53 && (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210)) {
                    bArr = new byte[]{-58, 2, -43, 0};
                } else {
                    if (this.mAirSupplierID == 12) {
                        bArr = new byte[]{-58, 2, -42, 0};
                    }
                    bArr4[3] = (byte) i;
                }
                bArr4 = bArr;
                bArr4[3] = (byte) i;
                break;
            case R.id.chkAutoAjust /* -1609954271 */:
                bArr4 = new byte[]{-58, 2, -48, 0};
                bArr4[3] = (byte) (!m_stBasicInfo.bOnOffAutomaticallyAdjust ? 1 : 0);
                break;
            case R.id.chkAutoEntryOrExitSuspension /* -1609954268 */:
                int i2 = !m_stBasicInfo.bAutoEntryOrExitSuspension ? 1 : 0;
                bArr4 = this.mAirSupplierID == 12 ? new byte[]{-58, 2, -43, 0} : null;
                bArr4[3] = (byte) i2;
                break;
            case R.id.chkFlashLightSwithLower /* -1609954235 */:
                int i3 = !m_stBasicInfo.bFlashLightSwithLower ? 1 : 0;
                if (this.mCustomerType == 53 && (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210)) {
                    bArr2 = new byte[]{-58, 2, -42, 0};
                } else {
                    if (this.mAirSupplierID == 12) {
                        bArr2 = new byte[]{-58, 2, -41, 0};
                    }
                    bArr4[3] = (byte) i3;
                }
                bArr4 = bArr2;
                bArr4[3] = (byte) i3;
                break;
            case R.id.chkSoundHornWithLower /* -1609954151 */:
                int i4 = !m_stBasicInfo.bSoundHornWithLower ? 1 : 0;
                if (this.mCustomerType == 53 && (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210)) {
                    bArr3 = new byte[]{-58, 2, -41, 0};
                } else {
                    if (this.mAirSupplierID == 12) {
                        bArr3 = new byte[]{-58, 2, -40, 0};
                    }
                    bArr4[3] = (byte) i4;
                }
                bArr4 = bArr3;
                bArr4[3] = (byte) i4;
                break;
            case R.id.chkTireJack /* -1609954142 */:
                bArr4 = new byte[]{-58, 2, -47, 0};
                bArr4[3] = (byte) (!m_stBasicInfo.bTireJack ? 1 : 0);
                break;
            case R.id.chkTransportMode /* -1609954139 */:
                bArr4 = new byte[]{-58, 2, -46, 0};
                bArr4[3] = (byte) (!m_stBasicInfo.bTransportMode ? 1 : 0);
                break;
            case R.id.chkWheelCalibration /* -1609954138 */:
                int i5 = !m_stBasicInfo.bWheelCalibrationMode ? 1 : 0;
                bArr4 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_ACCEL_BRAKING_G_INFO, 0};
                bArr4[3] = (byte) i5;
                break;
            case R.id.rdbAll /* -1609953241 */:
                bArr4 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 0};
                break;
            case R.id.rdbWarning /* -1609953058 */:
                bArr4 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 1};
                break;
        }
        if (bArr4 != null) {
            SendCmdLstToCanbus(bArr4);
        }
    }
}
