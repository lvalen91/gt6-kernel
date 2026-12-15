package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepShowCompass extends FragmentJeep implements View.OnClickListener {
    private byte mCompassdeviation = 0;
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_compass_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_compass_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.btnCalibration, R.id.btnDeviationSub, R.id.btnDeviationAdd, R.id.rdbNone, R.id.rdbNorthWest, R.id.rdbWest, R.id.rdbSouthWest, R.id.rdbSouth, R.id.rdbSouthEast, R.id.rdbEast, R.id.rdbNorthEast, R.id.rdbNorth};
        for (int i = 0; i < 12; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        switch (view.getId()) {
            case R.id.btnCalibration /* -1609955006 */:
                bArr = new byte[]{-58, 2, -79, (byte) (!m_stBasicInfo.byCompassCalibration ? 1 : 0)};
                break;
            case R.id.btnDeviationAdd /* -1609954850 */:
                byte b = (byte) (this.mCompassdeviation - 1);
                this.mCompassdeviation = b;
                if (b < 0) {
                    this.mCompassdeviation = (byte) 15;
                }
                bArr = new byte[]{-58, 2, -80, this.mCompassdeviation};
                break;
            case R.id.btnDeviationSub /* -1609954849 */:
                byte b2 = (byte) (this.mCompassdeviation + 1);
                this.mCompassdeviation = b2;
                if (b2 > 15) {
                    this.mCompassdeviation = (byte) 0;
                }
                bArr = new byte[]{-58, 2, -80, this.mCompassdeviation};
                break;
            case R.id.rdbEast /* -1609953198 */:
                bArr = new byte[]{-55, 2, 16, 0};
                break;
            case R.id.rdbNone /* -1609953144 */:
                bArr = new byte[]{-55, 2, 64, 0};
                break;
            case R.id.rdbNorth /* -1609953142 */:
                bArr = new byte[]{-55, 2, 0, 0};
                break;
            case R.id.rdbNorthEast /* -1609953141 */:
                bArr = new byte[]{-55, 2, 8, 0};
                break;
            case R.id.rdbNorthWest /* -1609953140 */:
                bArr = new byte[]{-55, 2, 56, 0};
                break;
            case R.id.rdbSouth /* -1609953103 */:
                bArr = new byte[]{-55, 2, 32, 0};
                break;
            case R.id.rdbSouthEast /* -1609953102 */:
                bArr = new byte[]{-55, 2, 24, 0};
                break;
            case R.id.rdbSouthWest /* -1609953101 */:
                bArr = new byte[]{-55, 2, 40, 0};
                break;
            case R.id.rdbWest /* -1609953057 */:
                bArr = new byte[]{-55, 2, 48, 0};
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
        ((TextView) view.findViewById(R.id.tvCalibration)).setText(m_stBasicInfo.byCompassCalibration ? R.string.lbl_is_the_calibration : R.string.lbl_complete);
        ((TextView) this.mMainView.findViewById(R.id.tvDeviation)).setText("" + ((int) m_stBasicInfo.byCompassdeviation));
        ((RadioButton) this.mMainView.findViewById(R.id.rdbNorth)).setChecked(m_stBasicInfo.byCompasspoint == 0);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbNorthEast)).setChecked(m_stBasicInfo.byCompasspoint == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbEast)).setChecked(m_stBasicInfo.byCompasspoint == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSouthEast)).setChecked(m_stBasicInfo.byCompasspoint == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSouth)).setChecked(m_stBasicInfo.byCompasspoint == 4);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSouthWest)).setChecked(m_stBasicInfo.byCompasspoint == 5);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbWest)).setChecked(m_stBasicInfo.byCompasspoint == 6);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbNorthWest)).setChecked(m_stBasicInfo.byCompasspoint == 7);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbNone)).setChecked(m_stBasicInfo.byCompasspoint == 8);
    }
}
