package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepESaving extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_esaving_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_esaving_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.rdbMaxRegenerationOff, R.id.rdbMaxRegenerationOn, R.id.rdbBatterySave, R.id.rdbBatteryCharge};
        for (int i = 0; i < 4; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((RadioButton) view.findViewById(R.id.rdbMaxRegenerationOff)).setChecked(!m_stBasicInfo.bMaxRegeneration);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbMaxRegenerationOn)).setChecked(m_stBasicInfo.bMaxRegeneration);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbBatterySave)).setChecked(!m_stBasicInfo.bESaveCharging);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbBatteryCharge)).setChecked(m_stBasicInfo.bESaveCharging);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.rdbBatteryCharge /* -1609953217 */:
                bArr = new byte[]{-58, 2, EventUtils.CMD_SYS_RTC_TIME, 1};
                break;
            case R.id.rdbBatterySave /* -1609953216 */:
                bArr = new byte[]{-58, 2, EventUtils.CMD_SYS_RTC_TIME, 0};
                break;
            case R.id.rdbMaxRegenerationOff /* -1609953154 */:
                bArr = new byte[]{-58, 2, EventUtils.CMD_DISC_AUTO_IN, 0};
                break;
            case R.id.rdbMaxRegenerationOn /* -1609953153 */:
                bArr = new byte[]{-58, 2, EventUtils.CMD_DISC_AUTO_IN, 1};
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
