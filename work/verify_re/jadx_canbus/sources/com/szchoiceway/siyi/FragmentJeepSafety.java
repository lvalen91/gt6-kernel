package com.szchoiceway.siyi;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepSafety extends FragmentJeep implements View.OnClickListener {
    private int mDodgeRamYear = 0;
    private View mMainView;

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstancestate) {
        super.onCreate(savedInstancestate);
        this.mDodgeRamYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_DODGE_RAM_YEAR_KEY, this.mDodgeRamYear);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_safety_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_safety_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        NotoggleCheckBox notoggleCheckBox;
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkMirrorOn, R.id.chkGuidelineOn, R.id.chkHillStartAssist, R.id.chkImageLine, R.id.chkAutoParking, R.id.chkBrakeAssit, R.id.chkAutoBrake, R.id.chkForwardWarning, R.id.chkTraction, R.id.chkTireFill, R.id.rdbForwardCollisionNear, R.id.rdbForwardCollisionFar, R.id.rdbForwardCollisionMid, R.id.rdbSound, R.id.rdbSoundDisplay, R.id.rdbLowFront, R.id.rdbMediumFront, R.id.rdbHighFront, R.id.rdbLowRear, R.id.rdbMediumRear, R.id.rdbHighRear, R.id.rdbLaneSenseLate, R.id.rdbLaneSenseMiddle, R.id.rdbLaneSenseEarly, R.id.rdbLaneAjustHigh, R.id.rdbLaneAjustMedium, R.id.rdbLaneAjustLow, R.id.rdbBusySpotLightAlarm, R.id.rdbBusySpotLight, R.id.rdbBusySpotOff, R.id.rdbForwardBrakeAndWarning, R.id.rdbForwardWarning, R.id.rdbForwardBrake, R.id.rdbForwardWarningOff, R.id.rdbTraileBlindSpotAlertAuto, R.id.rdbTraileBlindSpotAlertMax, R.id.rdbPaddleShiftingDisable, R.id.rdbPaddleShiftingEnable, R.id.rdbBedLoweringOff, R.id.rdbBedLoweringOn, R.id.rdbElectricPedalRetract, R.id.rdbElectricPedalDeploy, R.id.rdbCargoCameraDynamicOff, R.id.rdbCargoCameraDynamicOn, R.id.rdbPowerSideStepAuto, R.id.rdbPowerSideStepStore};
        for (int i = 0; i < 46; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        NotoggleCheckBox notoggleCheckBox2 = (NotoggleCheckBox) view.findViewById(R.id.chkForwardWarning);
        View viewFindViewById2 = view.findViewById(R.id.linearForwardWarning);
        if (((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mDodgeRamYear == 1) || this.mLogoType == 282) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (notoggleCheckBox2 != null) {
                notoggleCheckBox2.setVisibility(8);
            }
        } else {
            if (notoggleCheckBox2 != null) {
                notoggleCheckBox2.setVisibility(0);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        }
        if (this.mLogoType != 282 || (notoggleCheckBox = (NotoggleCheckBox) view.findViewById(R.id.rdbForwardBrake)) == null) {
            return;
        }
        notoggleCheckBox.setVisibility(8);
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.rdbSound);
        if (radioButton != null) {
            radioButton.setChecked(m_stBasicInfo.byParkingRadarParksense == 0);
        }
        RadioButton radioButton2 = (RadioButton) this.mMainView.findViewById(R.id.rdbSoundDisplay);
        if (radioButton2 != null) {
            radioButton2.setChecked(m_stBasicInfo.byParkingRadarParksense == 1);
        }
        RadioButton radioButton3 = (RadioButton) this.mMainView.findViewById(R.id.rdbLowFront);
        if (radioButton3 != null) {
            radioButton3.setChecked(m_stBasicInfo.byVolumeAgoParksense == 0);
        }
        RadioButton radioButton4 = (RadioButton) this.mMainView.findViewById(R.id.rdbMediumFront);
        if (radioButton4 != null) {
            radioButton4.setChecked(m_stBasicInfo.byVolumeAgoParksense == 1);
        }
        RadioButton radioButton5 = (RadioButton) this.mMainView.findViewById(R.id.rdbHighFront);
        if (radioButton5 != null) {
            radioButton5.setChecked(m_stBasicInfo.byVolumeAgoParksense == 2);
        }
        RadioButton radioButton6 = (RadioButton) this.mMainView.findViewById(R.id.rdbLowRear);
        if (radioButton6 != null) {
            radioButton6.setChecked(m_stBasicInfo.byAfterParksenseVolume == 0);
        }
        RadioButton radioButton7 = (RadioButton) this.mMainView.findViewById(R.id.rdbMediumRear);
        if (radioButton7 != null) {
            radioButton7.setChecked(m_stBasicInfo.byAfterParksenseVolume == 1);
        }
        RadioButton radioButton8 = (RadioButton) this.mMainView.findViewById(R.id.rdbHighRear);
        if (radioButton8 != null) {
            radioButton8.setChecked(m_stBasicInfo.byAfterParksenseVolume == 2);
        }
        NotoggleCheckBox notoggleCheckBox = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkMirrorOn);
        if (notoggleCheckBox != null) {
            notoggleCheckBox.setChecked(m_stBasicInfo.bReversingRearviewMirror);
        }
        NotoggleCheckBox notoggleCheckBox2 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkGuidelineOn);
        if (notoggleCheckBox2 != null) {
            notoggleCheckBox2.setChecked(m_stBasicInfo.bParkingGuideLinesParkview);
        }
        NotoggleCheckBox notoggleCheckBox3 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkHillStartAssist);
        if (notoggleCheckBox3 != null) {
            notoggleCheckBox3.setChecked(m_stBasicInfo.bHill_StartAssist);
        }
        NotoggleCheckBox notoggleCheckBox4 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkImageLine);
        if (notoggleCheckBox4 != null) {
            notoggleCheckBox4.setChecked(m_stBasicInfo.bParkingParkViewImageLine);
        }
        NotoggleCheckBox notoggleCheckBox5 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoParking);
        if (notoggleCheckBox5 != null) {
            notoggleCheckBox5.setChecked(m_stBasicInfo.bBackRadarAutomaticParking);
        }
        NotoggleCheckBox notoggleCheckBox6 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkBrakeAssit);
        if (notoggleCheckBox6 != null) {
            notoggleCheckBox6.setChecked(m_stBasicInfo.bRearRadarParkAssist);
        }
        NotoggleCheckBox notoggleCheckBox7 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoBrake);
        if (notoggleCheckBox7 != null) {
            notoggleCheckBox7.setChecked(m_stBasicInfo.bAutomaticParkingBrake);
        }
        RadioButton radioButton9 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneSenseLate);
        if (radioButton9 != null) {
            radioButton9.setChecked(m_stBasicInfo.byLaneDepartureWarning == 2);
        }
        RadioButton radioButton10 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneSenseMiddle);
        if (radioButton10 != null) {
            radioButton10.setChecked(m_stBasicInfo.byLaneDepartureWarning == 1);
        }
        RadioButton radioButton11 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneSenseEarly);
        if (radioButton11 != null) {
            radioButton11.setChecked(m_stBasicInfo.byLaneDepartureWarning == 0);
        }
        RadioButton radioButton12 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneAjustHigh);
        if (radioButton12 != null) {
            radioButton12.setChecked(m_stBasicInfo.byLaneDepartureReadjustment == 2);
        }
        RadioButton radioButton13 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneAjustMedium);
        if (radioButton13 != null) {
            radioButton13.setChecked(m_stBasicInfo.byLaneDepartureReadjustment == 1);
        }
        RadioButton radioButton14 = (RadioButton) this.mMainView.findViewById(R.id.rdbLaneAjustLow);
        if (radioButton14 != null) {
            radioButton14.setChecked(m_stBasicInfo.byLaneDepartureReadjustment == 0);
        }
        RadioButton radioButton15 = (RadioButton) this.mMainView.findViewById(R.id.rdbBusySpotLightAlarm);
        if (radioButton15 != null) {
            radioButton15.setChecked(m_stBasicInfo.bBusySpotAlert2 == 2);
        }
        RadioButton radioButton16 = (RadioButton) this.mMainView.findViewById(R.id.rdbBusySpotLight);
        if (radioButton16 != null) {
            radioButton16.setChecked(m_stBasicInfo.bBusySpotAlert2 == 1);
        }
        RadioButton radioButton17 = (RadioButton) this.mMainView.findViewById(R.id.rdbBusySpotOff);
        if (radioButton17 != null) {
            radioButton17.setChecked(m_stBasicInfo.bBusySpotAlert2 == 0);
        }
        RadioButton radioButton18 = (RadioButton) this.mMainView.findViewById(R.id.rdbForwardCollisionNear);
        if (radioButton18 != null) {
            radioButton18.setChecked(m_stBasicInfo.iForwardCollisionWarning == 0);
        }
        RadioButton radioButton19 = (RadioButton) this.mMainView.findViewById(R.id.rdbForwardCollisionFar);
        if (radioButton19 != null) {
            radioButton19.setChecked(m_stBasicInfo.iForwardCollisionWarning == 1);
        }
        RadioButton radioButton20 = (RadioButton) this.mMainView.findViewById(R.id.rdbForwardCollisionMid);
        if (radioButton20 != null) {
            radioButton20.setChecked(m_stBasicInfo.iForwardCollisionWarning == 2);
        }
        if (((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mDodgeRamYear == 1) || this.mLogoType == 282) {
            ((RadioButton) this.mMainView.findViewById(R.id.rdbForwardBrakeAndWarning)).setChecked(m_stBasicInfo.iForwardWarningAutomaticBraking == 3);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbForwardWarning)).setChecked(m_stBasicInfo.iForwardWarningAutomaticBraking == 1);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbForwardBrake)).setChecked(m_stBasicInfo.iForwardWarningAutomaticBraking == 2);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbForwardWarningOff)).setChecked(m_stBasicInfo.iForwardWarningAutomaticBraking == 0);
        } else {
            NotoggleCheckBox notoggleCheckBox8 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkForwardWarning);
            if (notoggleCheckBox8 != null) {
                notoggleCheckBox8.setChecked(m_stBasicInfo.bForwardWarningAutomaticBraking);
            }
        }
        NotoggleCheckBox notoggleCheckBox9 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkTraction);
        if (notoggleCheckBox9 != null) {
            notoggleCheckBox9.setChecked(m_stBasicInfo.bTractionControlButton);
        }
        NotoggleCheckBox notoggleCheckBox10 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.chkTireFill);
        if (notoggleCheckBox10 != null) {
            notoggleCheckBox10.setChecked(m_stBasicInfo.bTireFillingAssistance);
        }
        NotoggleCheckBox notoggleCheckBox11 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbTraileBlindSpotAlertAuto);
        if (notoggleCheckBox11 != null) {
            notoggleCheckBox11.setChecked(!m_stBasicInfo.bTraileBlindSpotAlert);
        }
        NotoggleCheckBox notoggleCheckBox12 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbTraileBlindSpotAlertMax);
        if (notoggleCheckBox12 != null) {
            notoggleCheckBox12.setChecked(m_stBasicInfo.bTraileBlindSpotAlert);
        }
        NotoggleCheckBox notoggleCheckBox13 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbPaddleShiftingDisable);
        if (notoggleCheckBox13 != null) {
            notoggleCheckBox13.setChecked(!m_stBasicInfo.bPaddleShifting);
        }
        NotoggleCheckBox notoggleCheckBox14 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbPaddleShiftingEnable);
        if (notoggleCheckBox14 != null) {
            notoggleCheckBox14.setChecked(m_stBasicInfo.bPaddleShifting);
        }
        NotoggleCheckBox notoggleCheckBox15 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbBedLoweringOff);
        if (notoggleCheckBox15 != null) {
            notoggleCheckBox15.setChecked(!m_stBasicInfo.bBedLowering);
        }
        NotoggleCheckBox notoggleCheckBox16 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbBedLoweringOn);
        if (notoggleCheckBox16 != null) {
            notoggleCheckBox16.setChecked(m_stBasicInfo.bBedLowering);
        }
        NotoggleCheckBox notoggleCheckBox17 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbElectricPedalRetract);
        if (notoggleCheckBox17 != null) {
            notoggleCheckBox17.setChecked(!m_stBasicInfo.bElectricPedal);
        }
        NotoggleCheckBox notoggleCheckBox18 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbElectricPedalDeploy);
        if (notoggleCheckBox18 != null) {
            notoggleCheckBox18.setChecked(m_stBasicInfo.bElectricPedal);
        }
        NotoggleCheckBox notoggleCheckBox19 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbCargoCameraDynamicOff);
        if (notoggleCheckBox19 != null) {
            notoggleCheckBox19.setChecked(!m_stBasicInfo.bCargoCameraDynamicCenterLineCargo);
        }
        NotoggleCheckBox notoggleCheckBox20 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbCargoCameraDynamicOn);
        if (notoggleCheckBox20 != null) {
            notoggleCheckBox20.setChecked(m_stBasicInfo.bCargoCameraDynamicCenterLineCargo);
        }
        NotoggleCheckBox notoggleCheckBox21 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbPowerSideStepAuto);
        if (notoggleCheckBox21 != null) {
            notoggleCheckBox21.setChecked(!m_stBasicInfo.bPowerSideStep);
        }
        NotoggleCheckBox notoggleCheckBox22 = (NotoggleCheckBox) this.mMainView.findViewById(R.id.rdbPowerSideStepStore);
        if (notoggleCheckBox22 != null) {
            notoggleCheckBox22.setChecked(m_stBasicInfo.bPowerSideStep);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        byte[] bArr2 = null;
        switch (view.getId()) {
            case R.id.chkAutoBrake /* -1609954270 */:
                bArr2 = new byte[]{-58, 2, -15, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bAutomaticParkingBrake ? 1 : 0);
                break;
            case R.id.chkAutoParking /* -1609954266 */:
                bArr2 = new byte[]{-58, 2, -16, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bBackRadarAutomaticParking ? 1 : 0);
                if (this.mCarType == 47 || this.mCarType == 48) {
                    this.mProvider.updateRecord(SysProviderOpt.SYS_BACK_RADAR_AUTO_PARKING_KEY, (m_stBasicInfo.bBackRadarAutomaticParking ? 1 : 0) + "");
                }
                break;
            case R.id.chkBrakeAssit /* -1609954257 */:
                int i = !m_stBasicInfo.bRearRadarParkAssist ? 1 : 0;
                bArr2 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 0};
                bArr2[3] = (byte) i;
                break;
            case R.id.chkForwardWarning /* -1609954233 */:
                bArr2 = new byte[]{-58, 2, -85, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bForwardWarningAutomaticBraking ? 1 : 0);
                break;
            case R.id.chkGuidelineOn /* -1609954218 */:
                bArr2 = new byte[]{-58, 2, -92, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bParkingGuideLinesParkview ? 1 : 0);
                break;
            case R.id.chkHillStartAssist /* -1609954216 */:
                int i2 = !m_stBasicInfo.bHill_StartAssist ? 1 : 0;
                bArr2 = new byte[]{-58, 2, -90, 0};
                if (this.mLogoType == 273) {
                    bArr2[2] = 16;
                }
                bArr2[3] = (byte) i2;
                break;
            case R.id.chkImageLine /* -1609954215 */:
                int i3 = !m_stBasicInfo.bParkingParkViewImageLine ? 1 : 0;
                bArr2 = new byte[]{-58, 2, EventUtils.CMD_CANBUS_ALL_ADD, 0};
                bArr2[3] = (byte) i3;
                break;
            case R.id.chkMirrorOn /* -1609954197 */:
                bArr2 = new byte[]{-58, 2, -83, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bReversingRearviewMirror ? 1 : 0);
                break;
            case R.id.chkTireFill /* -1609954143 */:
                int i4 = !m_stBasicInfo.bTireFillingAssistance ? 1 : 0;
                Log.i(TAG, "onClick mLogoType: " + this.mLogoType);
                if (this.mCustomerType == 53 && (this.mLogoType == 211 || this.mLogoType == 213 || this.mLogoType == 212 || this.mLogoType == 210)) {
                    bArr = new byte[]{-58, 2, -89, 0};
                } else {
                    if (this.mAirSupplierID == 12) {
                        bArr = new byte[]{-58, 2, -103, 0};
                    }
                    bArr2[3] = (byte) i4;
                }
                bArr2 = bArr;
                bArr2[3] = (byte) i4;
                break;
            case R.id.chkTraction /* -1609954141 */:
                bArr2 = new byte[]{-58, 2, -88, 0};
                bArr2[3] = (byte) (!m_stBasicInfo.bTractionControlButton ? 1 : 0);
                break;
            case R.id.rdbBedLoweringOff /* -1609953215 */:
                bArr2 = new byte[]{-58, 2, -69, 0};
                break;
            case R.id.rdbBedLoweringOn /* -1609953214 */:
                bArr2 = new byte[]{-58, 2, -69, 1};
                break;
            case R.id.rdbBusySpotLight /* -1609953212 */:
                bArr2 = new byte[]{-58, 2, -84, 1};
                break;
            case R.id.rdbBusySpotLightAlarm /* -1609953211 */:
                bArr2 = new byte[]{-58, 2, -84, 2};
                break;
            case R.id.rdbBusySpotOff /* -1609953210 */:
                bArr2 = new byte[]{-58, 2, -84, 0};
                break;
            case R.id.rdbCargoCameraDynamicOff /* -1609953208 */:
                bArr2 = new byte[]{-58, 2, -68, 0};
                break;
            case R.id.rdbCargoCameraDynamicOn /* -1609953207 */:
                bArr2 = new byte[]{-58, 2, -68, 1};
                break;
            case R.id.rdbElectricPedalDeploy /* -1609953197 */:
                bArr2 = new byte[]{-58, 2, -70, 1};
                break;
            case R.id.rdbElectricPedalRetract /* -1609953196 */:
                bArr2 = new byte[]{-58, 2, -70, 0};
                break;
            case R.id.rdbForwardBrake /* -1609953192 */:
                bArr2 = new byte[]{-58, 2, -85, 1};
                break;
            case R.id.rdbForwardBrakeAndWarning /* -1609953191 */:
                bArr2 = new byte[]{-58, 2, -85, 3};
                break;
            case R.id.rdbForwardCollisionFar /* -1609953190 */:
                bArr2 = new byte[]{-58, 2, -86, 1};
                break;
            case R.id.rdbForwardCollisionMid /* -1609953189 */:
                bArr2 = new byte[]{-58, 2, -86, 2};
                break;
            case R.id.rdbForwardCollisionNear /* -1609953188 */:
                bArr2 = new byte[]{-58, 2, -86, 0};
                break;
            case R.id.rdbForwardWarning /* -1609953187 */:
                bArr2 = new byte[]{-58, 2, -85, 2};
                break;
            case R.id.rdbForwardWarningOff /* -1609953186 */:
                bArr2 = new byte[]{-58, 2, -85, 0};
                break;
            case R.id.rdbHighFront /* -1609953175 */:
                bArr2 = new byte[]{-58, 2, -95, 2};
                break;
            case R.id.rdbHighRear /* -1609953174 */:
                bArr2 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 2};
                break;
            case R.id.rdbLaneAjustHigh /* -1609953165 */:
                bArr2 = new byte[]{-58, 2, -82, 2};
                break;
            case R.id.rdbLaneAjustLow /* -1609953164 */:
                bArr2 = new byte[]{-58, 2, -82, 0};
                break;
            case R.id.rdbLaneAjustMedium /* -1609953163 */:
                bArr2 = new byte[]{-58, 2, -82, 1};
                break;
            case R.id.rdbLaneSenseEarly /* -1609953162 */:
                bArr2 = new byte[]{-58, 2, -87, 0};
                break;
            case R.id.rdbLaneSenseLate /* -1609953161 */:
                bArr2 = new byte[]{-58, 2, -87, 2};
                break;
            case R.id.rdbLaneSenseMiddle /* -1609953160 */:
                bArr2 = new byte[]{-58, 2, -87, 1};
                break;
            case R.id.rdbLowFront /* -1609953158 */:
                bArr2 = new byte[]{-58, 2, -95, 0};
                break;
            case R.id.rdbLowRear /* -1609953157 */:
                bArr2 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 0};
                break;
            case R.id.rdbMediumFront /* -1609953151 */:
                bArr2 = new byte[]{-58, 2, -95, 1};
                break;
            case R.id.rdbMediumRear /* -1609953150 */:
                bArr2 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 1};
                break;
            case R.id.rdbPaddleShiftingDisable /* -1609953136 */:
                bArr2 = new byte[]{-58, 2, -89, 0};
                break;
            case R.id.rdbPaddleShiftingEnable /* -1609953135 */:
                bArr2 = new byte[]{-58, 2, -89, 1};
                break;
            case R.id.rdbPowerSideStepAuto /* -1609953125 */:
                bArr2 = new byte[]{-58, 2, -71, 0};
                break;
            case R.id.rdbPowerSideStepStore /* -1609953124 */:
                bArr2 = new byte[]{-58, 2, -71, 1};
                break;
            case R.id.rdbSound /* -1609953108 */:
                bArr2 = new byte[]{-58, 2, -96, 0};
                break;
            case R.id.rdbSoundDisplay /* -1609953107 */:
                bArr2 = new byte[]{-58, 2, -96, 1};
                break;
            case R.id.rdbTraileBlindSpotAlertAuto /* -1609953085 */:
                bArr2 = new byte[]{-58, 2, -14, 0};
                break;
            case R.id.rdbTraileBlindSpotAlertMax /* -1609953084 */:
                bArr2 = new byte[]{-58, 2, -14, 1};
                break;
        }
        if (bArr2 != null) {
            SendCmdLstToCanbus(bArr2);
        }
    }
}
