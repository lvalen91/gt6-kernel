package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepAuxSwitches extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_aux_switches_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_aux_switches_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkAux1RecalledLastState, R.id.chkAux2RecalledLastState, R.id.chkAux3RecalledLastState, R.id.chkAux4RecalledLastState, R.id.rdbAux1Momentary, R.id.rdbAux1Latching, R.id.rdbAux1Ignition, R.id.rdbAux1Battery, R.id.rdbAux2Momentary, R.id.rdbAux2Latching, R.id.rdbAux2Ignition, R.id.rdbAux2Battery, R.id.rdbAux3Momentary, R.id.rdbAux3Latching, R.id.rdbAux3Ignition, R.id.rdbAux3Battery, R.id.rdbAux4Momentary, R.id.rdbAux4Latching, R.id.rdbAux4Ignition, R.id.rdbAux4Battery};
        for (int i = 0; i < 20; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.chkAux1RecalledLastState /* -1609954262 */:
                sendCarSetInfo(98, !m_stBasicInfo.bAux1RecalledLastState ? 1 : 0);
                break;
            case R.id.chkAux2RecalledLastState /* -1609954261 */:
                sendCarSetInfo(101, !m_stBasicInfo.bAux2RecalledLastState ? 1 : 0);
                break;
            case R.id.chkAux3RecalledLastState /* -1609954260 */:
                sendCarSetInfo(104, !m_stBasicInfo.bAux3RecalledLastState ? 1 : 0);
                break;
            case R.id.chkAux4RecalledLastState /* -1609954259 */:
                sendCarSetInfo(107, !m_stBasicInfo.bAux4RecalledLastState ? 1 : 0);
                break;
            default:
                switch (id) {
                    case R.id.rdbAux1Battery /* -1609953234 */:
                        sendCarSetInfo(97, 0);
                        break;
                    case R.id.rdbAux1Ignition /* -1609953233 */:
                        sendCarSetInfo(97, 1);
                        break;
                    case R.id.rdbAux1Latching /* -1609953232 */:
                        sendCarSetInfo(96, 0);
                        break;
                    case R.id.rdbAux1Momentary /* -1609953231 */:
                        sendCarSetInfo(96, 1);
                        break;
                    case R.id.rdbAux2Battery /* -1609953230 */:
                        sendCarSetInfo(100, 0);
                        break;
                    case R.id.rdbAux2Ignition /* -1609953229 */:
                        sendCarSetInfo(100, 1);
                        break;
                    case R.id.rdbAux2Latching /* -1609953228 */:
                        sendCarSetInfo(99, 0);
                        break;
                    case R.id.rdbAux2Momentary /* -1609953227 */:
                        sendCarSetInfo(99, 1);
                        break;
                    case R.id.rdbAux3Battery /* -1609953226 */:
                        sendCarSetInfo(103, 0);
                        break;
                    case R.id.rdbAux3Ignition /* -1609953225 */:
                        sendCarSetInfo(103, 1);
                        break;
                    case R.id.rdbAux3Latching /* -1609953224 */:
                        sendCarSetInfo(102, 0);
                        break;
                    case R.id.rdbAux3Momentary /* -1609953223 */:
                        sendCarSetInfo(102, 1);
                        break;
                    case R.id.rdbAux4Battery /* -1609953222 */:
                        sendCarSetInfo(106, 0);
                        break;
                    case R.id.rdbAux4Ignition /* -1609953221 */:
                        sendCarSetInfo(106, 1);
                        break;
                    case R.id.rdbAux4Latching /* -1609953220 */:
                        sendCarSetInfo(105, 0);
                        break;
                    case R.id.rdbAux4Momentary /* -1609953219 */:
                        sendCarSetInfo(105, 1);
                        break;
                }
                break;
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((RadioButton) view.findViewById(R.id.rdbAux1Momentary)).setChecked(m_stBasicInfo.bAux1Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux1Latching)).setChecked(!m_stBasicInfo.bAux1Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux1Ignition)).setChecked(m_stBasicInfo.bAux1PowerSource);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux1Battery)).setChecked(!m_stBasicInfo.bAux1PowerSource);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAux1RecalledLastState)).setChecked(m_stBasicInfo.bAux1RecalledLastState);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux2Momentary)).setChecked(m_stBasicInfo.bAux2Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux2Latching)).setChecked(!m_stBasicInfo.bAux2Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux2Ignition)).setChecked(m_stBasicInfo.bAux2PowerSource);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux2Battery)).setChecked(!m_stBasicInfo.bAux2PowerSource);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAux2RecalledLastState)).setChecked(m_stBasicInfo.bAux2RecalledLastState);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux3Momentary)).setChecked(m_stBasicInfo.bAux3Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux3Latching)).setChecked(!m_stBasicInfo.bAux3Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux3Ignition)).setChecked(m_stBasicInfo.bAux3PowerSource);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux3Battery)).setChecked(!m_stBasicInfo.bAux3PowerSource);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAux3RecalledLastState)).setChecked(m_stBasicInfo.bAux3RecalledLastState);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux4Momentary)).setChecked(m_stBasicInfo.bAux4Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux4Latching)).setChecked(!m_stBasicInfo.bAux4Type);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux4Ignition)).setChecked(m_stBasicInfo.bAux4PowerSource);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbAux4Battery)).setChecked(!m_stBasicInfo.bAux4PowerSource);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAux4RecalledLastState)).setChecked(m_stBasicInfo.bAux4RecalledLastState);
    }
}
