package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepEngineOff extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_engine_off_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_engine_off_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkEasyExit, R.id.rdbPowerDelay0, R.id.rdbPowerDelay1, R.id.rdbPowerDelay2, R.id.rdbPowerDelay3, R.id.rdbHeadlightDelay0, R.id.rdbHeadlightDelay1, R.id.rdbHeadlightDelay2, R.id.rdbHeadlightDelay3, R.id.rdbDoorsOn, R.id.rdbDoorsOff};
        for (int i = 0; i < 11; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
        View viewFindViewById = view.findViewById(R.id.groupPowerOffMode);
        if (this.mLogoType != 282) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((NotoggleCheckBox) view.findViewById(R.id.chkEasyExit)).setChecked(m_stBasicInfo.bSeatConvenientAccess);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbPowerDelay3)).setChecked(m_stBasicInfo.byEnginePowerOffDelay == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbPowerDelay2)).setChecked(m_stBasicInfo.byEnginePowerOffDelay == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbPowerDelay1)).setChecked(m_stBasicInfo.byEnginePowerOffDelay == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbPowerDelay0)).setChecked(m_stBasicInfo.byEnginePowerOffDelay == 0);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay3)).setChecked(m_stBasicInfo.byEngineHeadlightsOffDelay == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay2)).setChecked(m_stBasicInfo.byEngineHeadlightsOffDelay == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay1)).setChecked(m_stBasicInfo.byEngineHeadlightsOffDelay == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay0)).setChecked(m_stBasicInfo.byEngineHeadlightsOffDelay == 0);
        if (this.mLogoType == 282) {
            ((RadioButton) this.mMainView.findViewById(R.id.rdbDoorsOn)).setChecked(!m_stBasicInfo.bHeadunitPowerOffMode);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbDoorsOff)).setChecked(m_stBasicInfo.bHeadunitPowerOffMode);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        int id = view.getId();
        if (id != R.id.chkEasyExit) {
            switch (id) {
                case R.id.rdbDoorsOff /* -1609953201 */:
                    sendCarSetInfo(67, 1);
                    bArr = null;
                    break;
                case R.id.rdbDoorsOn /* -1609953200 */:
                    sendCarSetInfo(67, 0);
                    bArr = null;
                    break;
                default:
                    switch (id) {
                        case R.id.rdbHeadlightDelay0 /* -1609953182 */:
                            bArr = new byte[]{-58, 2, 64, 0};
                            break;
                        case R.id.rdbHeadlightDelay1 /* -1609953181 */:
                            bArr = new byte[]{-58, 2, 64, 30};
                            break;
                        case R.id.rdbHeadlightDelay2 /* -1609953180 */:
                            bArr = new byte[]{-58, 2, 64, 60};
                            break;
                        case R.id.rdbHeadlightDelay3 /* -1609953179 */:
                            bArr = new byte[]{-58, 2, 64, 90};
                            break;
                        default:
                            switch (id) {
                                case R.id.rdbPowerDelay0 /* -1609953129 */:
                                    bArr = new byte[]{-58, 2, 65, 0};
                                    break;
                                case R.id.rdbPowerDelay1 /* -1609953128 */:
                                    bArr = new byte[]{-58, 2, 65, 3};
                                    break;
                                case R.id.rdbPowerDelay2 /* -1609953127 */:
                                    bArr = new byte[]{-58, 2, 65, 20};
                                    break;
                                case R.id.rdbPowerDelay3 /* -1609953126 */:
                                    bArr = new byte[]{-58, 2, 65, 40};
                                    break;
                                default:
                                    bArr = null;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            bArr = new byte[]{-58, 2, 66, (byte) (!m_stBasicInfo.bSeatConvenientAccess ? 1 : 0)};
        }
        if (bArr != null) {
            SendCmdLstToCanbus(bArr);
        }
    }
}
