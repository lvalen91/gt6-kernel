package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTrailerBrake extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_trailer_brake_siyi_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_trailer_brake_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.rdbTrailer1, R.id.rdbTrailer2, R.id.rdbTrailer3, R.id.rdbTrailer4, R.id.rdbTrailerBrakeType1, R.id.rdbTrailerBrakeType2, R.id.rdbTrailerBrakeType3, R.id.rdbTrailerBrakeType4, R.id.rdbTrailerX, R.id.rdbTrailerBoat, R.id.rdbTrailerCar, R.id.rdbTrailerCargo, R.id.rdbTrailerDump, R.id.rdbTrailerEquipment, R.id.rdbTrailerFlatbed, R.id.rdbTrailerGooseneck, R.id.rdbTrailerLivestock, R.id.rdbTrailerHorse, R.id.rdbTrailerMotorcycle, R.id.rdbTrailerSnowmobile, R.id.rdbTrailerTravel, R.id.rdbTrailerUtility, R.id.rdbTrailer5thWheel};
        for (int i = 0; i < 23; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.rdbTrailer1 /* -1609953083 */:
                bArr = new byte[]{-58, 2, 80, 1};
                break;
            case R.id.rdbTrailer2 /* -1609953082 */:
                bArr = new byte[]{-58, 2, 80, 2};
                break;
            case R.id.rdbTrailer3 /* -1609953081 */:
                bArr = new byte[]{-58, 2, 80, 3};
                break;
            case R.id.rdbTrailer4 /* -1609953080 */:
                bArr = new byte[]{-58, 2, 80, 4};
                break;
            case R.id.rdbTrailer5thWheel /* -1609953079 */:
                bArr = new byte[]{-58, 2, 82, 14};
                break;
            case R.id.rdbTrailerBoat /* -1609953078 */:
                bArr = new byte[]{-58, 2, 82, 1};
                break;
            case R.id.rdbTrailerBrakeType1 /* -1609953077 */:
                bArr = new byte[]{-58, 2, 81, 0};
                break;
            case R.id.rdbTrailerBrakeType2 /* -1609953076 */:
                bArr = new byte[]{-58, 2, 81, 1};
                break;
            case R.id.rdbTrailerBrakeType3 /* -1609953075 */:
                bArr = new byte[]{-58, 2, 81, 2};
                break;
            case R.id.rdbTrailerBrakeType4 /* -1609953074 */:
                bArr = new byte[]{-58, 2, 81, 3};
                break;
            case R.id.rdbTrailerCar /* -1609953073 */:
                bArr = new byte[]{-58, 2, 82, 2};
                break;
            case R.id.rdbTrailerCargo /* -1609953072 */:
                bArr = new byte[]{-58, 2, 82, 3};
                break;
            case R.id.rdbTrailerDump /* -1609953071 */:
                bArr = new byte[]{-58, 2, 82, 4};
                break;
            case R.id.rdbTrailerEquipment /* -1609953070 */:
                bArr = new byte[]{-58, 2, 82, 5};
                break;
            case R.id.rdbTrailerFlatbed /* -1609953069 */:
                bArr = new byte[]{-58, 2, 82, 6};
                break;
            case R.id.rdbTrailerGooseneck /* -1609953068 */:
                bArr = new byte[]{-58, 2, 82, 7};
                break;
            case R.id.rdbTrailerHorse /* -1609953067 */:
                bArr = new byte[]{-58, 2, 82, 9};
                break;
            case R.id.rdbTrailerLivestock /* -1609953066 */:
                bArr = new byte[]{-58, 2, 82, 8};
                break;
            case R.id.rdbTrailerMotorcycle /* -1609953065 */:
                bArr = new byte[]{-58, 2, 82, 10};
                break;
            case R.id.rdbTrailerSnowmobile /* -1609953064 */:
                bArr = new byte[]{-58, 2, 82, 11};
                break;
            case R.id.rdbTrailerTravel /* -1609953063 */:
                bArr = new byte[]{-58, 2, 82, 12};
                break;
            case R.id.rdbTrailerUtility /* -1609953062 */:
                bArr = new byte[]{-58, 2, 82, 13};
                break;
            case R.id.rdbTrailerX /* -1609953061 */:
                bArr = new byte[]{-58, 2, 82, 0};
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
        ((RadioButton) view.findViewById(R.id.rdbTrailer1)).setChecked(m_stBasicInfo.iTrailer == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailer2)).setChecked(m_stBasicInfo.iTrailer == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailer3)).setChecked(m_stBasicInfo.iTrailer == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailer4)).setChecked(m_stBasicInfo.iTrailer == 4);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailerBrakeType1)).setChecked(m_stBasicInfo.iTrailerBrakeType == 0);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailerBrakeType2)).setChecked(m_stBasicInfo.iTrailerBrakeType == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailerBrakeType3)).setChecked(m_stBasicInfo.iTrailerBrakeType == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbTrailerBrakeType4)).setChecked(m_stBasicInfo.iTrailerBrakeType == 3);
        int[] iArr = {R.id.rdbTrailerX, R.id.rdbTrailerBoat, R.id.rdbTrailerCar, R.id.rdbTrailerCargo, R.id.rdbTrailerDump, R.id.rdbTrailerEquipment, R.id.rdbTrailerFlatbed, R.id.rdbTrailerGooseneck, R.id.rdbTrailerLivestock, R.id.rdbTrailerHorse, R.id.rdbTrailerMotorcycle, R.id.rdbTrailerSnowmobile, R.id.rdbTrailerTravel, R.id.rdbTrailerUtility, R.id.rdbTrailer5thWheel};
        for (int i = 0; i < 15; i++) {
            RadioButton radioButton = (RadioButton) this.mMainView.findViewById(iArr[i]);
            if (m_stBasicInfo.iTrailerName == i) {
                if (radioButton != null) {
                    radioButton.setChecked(true);
                }
            } else if (radioButton != null) {
                radioButton.setChecked(false);
            }
        }
    }
}
