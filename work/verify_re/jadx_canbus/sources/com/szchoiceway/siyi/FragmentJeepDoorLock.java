package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepDoorLock extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_doorlock_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_doorlock_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.chkDoorLocking, R.id.chkAutoLock, R.id.chkAutoUnLock, R.id.chkFlashlightWithLock, R.id.chkSoundHornWithLock, R.id.chkPassiveEntry, R.id.chkPersonalization, R.id.chkTailDoorAlarm, R.id.chkPowerLiftGate, R.id.chkRemoteStart, R.id.rdbSoundHornWithLockOff, R.id.rdbSoundHornWithLockFirst, R.id.rdbSoundHornWithLockSecond, R.id.rdbKeyFobAllDrivers, R.id.rdbKeyFobAllDoors, R.id.rdbRemoteDoorUnlockDriver, R.id.rdbRemoteDoorUnlockAll};
        for (int i = 0; i < 17; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
        View viewFindViewById = view.findViewById(R.id.chkSoundHornWithLock);
        View viewFindViewById2 = view.findViewById(R.id.groupSoundHornWithLock);
        if (this.mLogoType == 273) {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(8);
        } else {
            viewFindViewById2.setVisibility(0);
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((NotoggleCheckBox) view.findViewById(R.id.chkDoorLocking)).setChecked(m_stBasicInfo.bAutomaticDoorLocking);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoLock)).setChecked(m_stBasicInfo.bDrivingAutomaticlatch);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAutoUnLock)).setChecked(m_stBasicInfo.bAutomaticallyUnlock);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkFlashlightWithLock)).setChecked(m_stBasicInfo.bLockCarTurningLightsFlashing);
        if (this.mLogoType == 273) {
            ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkSoundHornWithLock)).setChecked(m_stBasicInfo.bCarLockToneSounds2 > 0);
        } else {
            ((RadioButton) this.mMainView.findViewById(R.id.rdbSoundHornWithLockOff)).setChecked(m_stBasicInfo.bCarLockToneSounds2 == 0);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbSoundHornWithLockFirst)).setChecked(m_stBasicInfo.bCarLockToneSounds2 == 1);
            ((RadioButton) this.mMainView.findViewById(R.id.rdbSoundHornWithLockSecond)).setChecked(m_stBasicInfo.bCarLockToneSounds2 == 2);
        }
        ((RadioButton) this.mMainView.findViewById(R.id.rdbKeyFobAllDrivers)).setChecked(m_stBasicInfo.bFirstCarkeysToUnlock);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbKeyFobAllDoors)).setChecked(!m_stBasicInfo.bFirstCarkeysToUnlock);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkPassiveEntry)).setChecked(m_stBasicInfo.bKeylessEntry);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkPersonalization)).setChecked(m_stBasicInfo.bSmartKeyPersonalization);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkTailDoorAlarm)).setChecked(m_stBasicInfo.bPowerTailgateAlarm);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkPowerLiftGate)).setChecked(m_stBasicInfo.bDoorAlarm);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkRemoteStart)).setChecked(m_stBasicInfo.bRemoteStartHum);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbRemoteDoorUnlockDriver)).setChecked(m_stBasicInfo.bRemoteDoorUnlock);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbRemoteDoorUnlockAll)).setChecked(!m_stBasicInfo.bRemoteDoorUnlock);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr;
        byte[] bArr2;
        switch (view.getId()) {
            case R.id.chkAutoLock /* -1609954267 */:
                bArr = new byte[]{-58, 2, 53, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bDrivingAutomaticlatch ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkAutoUnLock /* -1609954264 */:
                bArr = new byte[]{-58, 2, 49, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bAutomaticallyUnlock ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkDoorLocking /* -1609954241 */:
                bArr = new byte[]{-58, 2, 48, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bAutomaticDoorLocking ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkFlashlightWithLock /* -1609954234 */:
                bArr = new byte[]{-58, 2, 50, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bLockCarTurningLightsFlashing ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkPassiveEntry /* -1609954195 */:
                bArr = new byte[]{-58, 2, 54, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bKeylessEntry ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkPersonalization /* -1609954194 */:
                bArr = new byte[]{-58, 2, 56, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bSmartKeyPersonalization ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkPowerLiftGate /* -1609954192 */:
                bArr = new byte[]{-58, 2, 58, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bDoorAlarm ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkRemoteStart /* -1609954172 */:
                bArr = new byte[]{-58, 2, 59, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bRemoteStartHum ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.chkSoundHornWithLock /* -1609954152 */:
                int i = m_stBasicInfo.bCarLockToneSounds2 == 1 ? 0 : 1;
                bArr2 = new byte[]{-58, 2, 55, 0};
                if (this.mLogoType == 273) {
                    bArr2[2] = 51;
                }
                bArr2[3] = (byte) i;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.chkTailDoorAlarm /* -1609954144 */:
                bArr = new byte[]{-58, 2, 57, 0};
                bArr[3] = (byte) (!m_stBasicInfo.bPowerTailgateAlarm ? 1 : 0);
                bArr2 = bArr;
                break;
            case R.id.rdbKeyFobAllDoors /* -1609953169 */:
                bArr2 = new byte[]{-58, 2, 52, 0};
                break;
            case R.id.rdbKeyFobAllDrivers /* -1609953168 */:
                bArr2 = new byte[]{-58, 2, 52, 1};
                break;
            case R.id.rdbRemoteDoorUnlockAll /* -1609953118 */:
                bArr2 = new byte[]{-58, 2, 60, 0};
                break;
            case R.id.rdbRemoteDoorUnlockDriver /* -1609953117 */:
                bArr2 = new byte[]{-58, 2, 60, 1};
                break;
            case R.id.rdbSoundHornWithLockFirst /* -1609953106 */:
                bArr2 = new byte[]{-58, 2, 55, 1};
                if (this.mLogoType == 273) {
                    bArr2[2] = 51;
                }
                break;
            case R.id.rdbSoundHornWithLockOff /* -1609953105 */:
                bArr2 = new byte[]{-58, 2, 55, 0};
                if (this.mLogoType == 273) {
                    bArr2[2] = 51;
                }
                break;
            case R.id.rdbSoundHornWithLockSecond /* -1609953104 */:
                bArr2 = new byte[]{-58, 2, 55, 2};
                if (this.mLogoType == 273) {
                    bArr2[2] = 51;
                }
                break;
            default:
                bArr2 = null;
                break;
        }
        if (bArr2 != null) {
            SendCmdLstToCanbus(bArr2);
        }
    }
}
