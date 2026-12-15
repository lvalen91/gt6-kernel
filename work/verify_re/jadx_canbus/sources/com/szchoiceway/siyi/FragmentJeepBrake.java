package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.RiChan.RichanXBSCan;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepBrake extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_brake_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_brake_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkAutoParkingBrake, R.id.rdbMenuOff, R.id.rdbMenuOn};
        for (int i = 0; i < 3; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        switch (view.getId()) {
            case R.id.chkAutoParkingBrake /* -1609954265 */:
                bArr = new byte[]{-58, 2, Golf7CanService.DT_GOLF7_UNIT_INFOR, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bAutomaticParkingBrakePark ? 1 : 0);
                break;
            case R.id.rdbMenuOff /* -1609953149 */:
                bArr = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 0};
                break;
            case R.id.rdbMenuOn /* -1609953148 */:
                bArr = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 1};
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
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((RadioButton) view.findViewById(R.id.rdbMenuOn)).setChecked(m_stBasicInfo.bMenuAvailability);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbMenuOff)).setChecked(!m_stBasicInfo.bMenuAvailability);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoParkingBrake)).setChecked(m_stBasicInfo.bAutomaticParkingBrakePark);
    }
}
