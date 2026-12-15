package com.szchoiceway.siyi;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepLights extends FragmentJeep implements View.OnClickListener {
    private byte mLightLevel = 0;
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_lights_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_lights_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkDaytimeLights, R.id.chkLockcarFlash, R.id.chkAutoDimHighBeam, R.id.chkCornerLights, R.id.chkGreetinglights, R.id.btnLightSub, R.id.btnLightAdd, R.id.rdbHeadlightDelay0, R.id.rdbHeadlightDelay1, R.id.rdbHeadlightDelay2, R.id.rdbHeadlightDelay3, R.id.rdbApproach0, R.id.rdbApproach1, R.id.rdbApproach2, R.id.rdbApproach3, R.id.rdbSensitivity0, R.id.rdbSensitivity1, R.id.rdbSensitivity2, R.id.chkRearGuidanceLights_w_CargoLights, R.id.chkSteeringDirectedLights};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.interiorLinght);
        if (this.mLogoType == 282 || viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setVisibility(8);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        byte[] bArr2;
        switch (view.getId()) {
            case R.id.btnLightAdd /* -1609954723 */:
                bArr = new byte[]{-58, 2, 43, 0};
                byte b = (byte) (this.mLightLevel + 1);
                this.mLightLevel = b;
                if (b > 6) {
                    this.mLightLevel = (byte) 6;
                }
                bArr[3] = this.mLightLevel;
                break;
            case R.id.btnLightSub /* -1609954722 */:
                bArr = new byte[]{-58, 2, 43, 0};
                byte b2 = (byte) (this.mLightLevel - 1);
                this.mLightLevel = b2;
                if (b2 < 0) {
                    this.mLightLevel = (byte) 0;
                }
                bArr[3] = this.mLightLevel;
                break;
            case R.id.chkAutoDimHighBeam /* -1609954269 */:
                bArr2 = new byte[]{-58, 2, 40, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bAuto_DimmingHighBeams ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkCornerLights /* -1609954245 */:
                bArr2 = new byte[]{-58, 2, 37, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bCorneringLights ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkDaytimeLights /* -1609954242 */:
                bArr2 = new byte[]{-58, 2, 36, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bDaytimeRunningLights ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkGreetinglights /* -1609954219 */:
                bArr2 = new byte[]{-58, 2, 42, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bGreetingLights ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkLockcarFlash /* -1609954201 */:
                bArr2 = new byte[]{-58, 2, 35, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bLockCarTurningLightsFlashing ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkRearGuidanceLights_w_CargoLights /* -1609954182 */:
                bArr2 = new byte[]{-58, 2, -67, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bRearGuidanceLights_w_CargoLights ? 1 : 0);
                bArr = bArr2;
                break;
            case R.id.chkSteeringDirectedLights /* -1609954148 */:
                int i = !m_stBasicInfo.bSteeringDirectedLights ? 1 : 0;
                bArr2 = new byte[]{-58, 2, EventUtils.MCU_KEY_APPLIST, 0};
                bArr2[3] = (byte) i;
                bArr = bArr2;
                break;
            case R.id.rdbApproach0 /* -1609953238 */:
                bArr = new byte[]{-58, 2, 33, 0};
                break;
            case R.id.rdbApproach1 /* -1609953237 */:
                bArr = new byte[]{-58, 2, 33, 30};
                break;
            case R.id.rdbApproach2 /* -1609953236 */:
                bArr = new byte[]{-58, 2, 33, 60};
                break;
            case R.id.rdbApproach3 /* -1609953235 */:
                bArr = new byte[]{-58, 2, 33, 90};
                break;
            case R.id.rdbHeadlightDelay0 /* -1609953182 */:
                bArr = new byte[]{-58, 2, 32, 0};
                break;
            case R.id.rdbHeadlightDelay1 /* -1609953181 */:
                bArr = new byte[]{-58, 2, 32, 30};
                break;
            case R.id.rdbHeadlightDelay2 /* -1609953180 */:
                bArr = new byte[]{-58, 2, 32, 60};
                break;
            case R.id.rdbHeadlightDelay3 /* -1609953179 */:
                bArr = new byte[]{-58, 2, 32, 90};
                break;
            case R.id.rdbSensitivity0 /* -1609953112 */:
                bArr = new byte[]{-58, 2, 41, 1};
                break;
            case R.id.rdbSensitivity1 /* -1609953111 */:
                bArr = new byte[]{-58, 2, 41, 2};
                break;
            case R.id.rdbSensitivity2 /* -1609953110 */:
                bArr = new byte[]{-58, 2, 41, 3};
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
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.rdbHeadlightDelay3);
        if (radioButton != null) {
            radioButton.setChecked(m_stBasicInfo.byHeadlightsOffDelay == 3);
        }
        RadioButton radioButton2 = (RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay2);
        if (radioButton2 != null) {
            radioButton2.setChecked(m_stBasicInfo.byHeadlightsOffDelay == 2);
        }
        RadioButton radioButton3 = (RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay1);
        if (radioButton3 != null) {
            radioButton3.setChecked(m_stBasicInfo.byHeadlightsOffDelay == 1);
        }
        RadioButton radioButton4 = (RadioButton) this.mMainView.findViewById(R.id.rdbHeadlightDelay0);
        if (radioButton4 != null) {
            radioButton4.setChecked(m_stBasicInfo.byHeadlightsOffDelay == 0);
        }
        RadioButton radioButton5 = (RadioButton) this.mMainView.findViewById(R.id.rdbApproach3);
        if (radioButton5 != null) {
            radioButton5.setChecked(m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 3);
        }
        RadioButton radioButton6 = (RadioButton) this.mMainView.findViewById(R.id.rdbApproach2);
        if (radioButton6 != null) {
            radioButton6.setChecked(m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 2);
        }
        RadioButton radioButton7 = (RadioButton) this.mMainView.findViewById(R.id.rdbApproach1);
        if (radioButton7 != null) {
            radioButton7.setChecked(m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 1);
        }
        RadioButton radioButton8 = (RadioButton) this.mMainView.findViewById(R.id.rdbApproach0);
        if (radioButton8 != null) {
            radioButton8.setChecked(m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 0);
        }
        RadioButton radioButton9 = (RadioButton) this.mMainView.findViewById(R.id.rdbSensitivity2);
        if (radioButton9 != null) {
            radioButton9.setChecked(m_stBasicInfo.bHeadlightSensitivity == 2);
        }
        RadioButton radioButton10 = (RadioButton) this.mMainView.findViewById(R.id.rdbSensitivity1);
        if (radioButton10 != null) {
            radioButton10.setChecked(m_stBasicInfo.bHeadlightSensitivity == 1);
        }
        RadioButton radioButton11 = (RadioButton) this.mMainView.findViewById(R.id.rdbSensitivity0);
        if (radioButton11 != null) {
            radioButton11.setChecked(m_stBasicInfo.bHeadlightSensitivity == 0);
        }
        NotoggleCheckBox notoggleCheckBox = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkDaytimeLights);
        if (notoggleCheckBox != null) {
            notoggleCheckBox.setChecked(m_stBasicInfo.bDaytimeRunningLights);
        }
        NotoggleCheckBox notoggleCheckBox2 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkLockcarFlash);
        if (notoggleCheckBox2 != null) {
            notoggleCheckBox2.setChecked(m_stBasicInfo.bLockCarTurningLightsFlashing);
        }
        NotoggleCheckBox notoggleCheckBox3 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoDimHighBeam);
        if (notoggleCheckBox3 != null) {
            notoggleCheckBox3.setChecked(m_stBasicInfo.bAuto_DimmingHighBeams);
        }
        NotoggleCheckBox notoggleCheckBox4 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkCornerLights);
        if (notoggleCheckBox4 != null) {
            notoggleCheckBox4.setChecked(m_stBasicInfo.bCorneringLights);
        }
        NotoggleCheckBox notoggleCheckBox5 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkGreetinglights);
        if (notoggleCheckBox5 != null) {
            notoggleCheckBox5.setChecked(m_stBasicInfo.bGreetingLights);
        }
        NotoggleCheckBox notoggleCheckBox6 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkSteeringDirectedLights);
        if (notoggleCheckBox6 != null) {
            notoggleCheckBox6.setChecked(m_stBasicInfo.bSteeringDirectedLights);
        }
        NotoggleCheckBox notoggleCheckBox7 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkRearGuidanceLights_w_CargoLights);
        if (notoggleCheckBox7 != null) {
            notoggleCheckBox7.setChecked(m_stBasicInfo.bRearGuidanceLights_w_CargoLights);
        }
        if (this.mLogoType == 282) {
            ((TextView) this.mMainView.findViewById(R.id.tvLightness)).setText(m_stBasicInfo.iLightLevel + "");
        }
    }
}
