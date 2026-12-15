package com.szchoiceway.canbus.Keleos;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FengTian.stCarWarnVolVal;
import com.szchoiceway.canbus.FengTian.stZhongKongItemVal;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentHiworldClioSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentHiworldClioSet";
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private int iLange = 1;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.FragmentHiworldClioSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentHiworldClioSet.this.GetstBasicInfo();
            FragmentHiworldClioSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_clio_set_hiworld, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.btnClearPage1, R.id.BtnPrevAmbientColor, R.id.BtnNextAmbientColor, R.id.BtnPrevAmbientIntensity, R.id.BtnNextAmbientIntensity, R.id.BtnPrevAmbientMeter, R.id.BtnNextAmbientMeter, R.id.BtnPrevAmbientFront, R.id.BtnNextAmbientFront, R.id.BtnPrevAmbientRear, R.id.BtnNextAmbientRear, R.id.BtnPrevAmbientSwitch, R.id.BtnNextAmbientSwitch, R.id.BtnPrevMultiSense, R.id.BtnNextMultiSense, R.id.BtnPrevDisplayStyle, R.id.BtnNextDisplayStyle, R.id.BtnPrevSteering, R.id.BtnNextSteering, R.id.BtnPrevPowertrain, R.id.BtnNextPowertrain, R.id.BtnPrevClimate, R.id.BtnNextClimate, R.id.BtnPrevInternalWelcomeSound, R.id.BtnNextInternalWelcomeSound, R.id.BtnPrevAutoDoorLock, R.id.BtnNextAutoDoorLock, R.id.BtnPrevAlertVolume, R.id.BtnNextAlertVolume, R.id.BtnPrevExternalWelcomeHw, R.id.BtnNextExternalWelcomeHw, R.id.BtnPrevAutoInteriorLights, R.id.BtnNextAutoInteriorLights, R.id.BtnPrevParkingSoundSwitch, R.id.BtnNextParkingSoundSwitch, R.id.BtnPrevParkingSoundType, R.id.BtnNextParkingSoundType, R.id.BtnPrevParkingVolume, R.id.BtnNextParkingVolume, R.id.BtnPrevRearParkingSensor, R.id.BtnNextRearParkingSensor, R.id.BtnPrevRearViewSwitch, R.id.BtnNextRearViewSwitch, R.id.BtnPrevVibrationIntensity, R.id.BtnNextVibrationIntensity, R.id.BtnPrevWarning, R.id.BtnNextWarning, R.id.BtnPrevActiveBraking, R.id.BtnNextActiveBraking, R.id.BtnPrevDistanceAhead, R.id.BtnNextDistanceAhead, R.id.BtnPrevTurnLightVolume, R.id.BtnNextTurnLightVolume, R.id.BtnPrevKeylessLock_Unlock, R.id.BtnNextKeylessLock_Unlock, R.id.BtnPrevUnlock_Locked, R.id.BtnNextUnlock_Locked, R.id.BtnPrevMuteMode, R.id.BtnNextMuteMode, R.id.BtnPrevAutoLockLeaving, R.id.BtnNextAutoLockLeaving, R.id.BtnPrevOpenRearWiper, R.id.BtnNextOpenRearWiper, R.id.BtnPrevFrontWiperAuto, R.id.BtnNextFrontWiperAuto, R.id.BtnPrevFRWiperDelayStop, R.id.BtnNextFRWiperDelayStop, R.id.BtnPrevAutoFoldingExteriorMirrors, R.id.BtnNextAutoFoldingExteriorMirrors, R.id.BtnPrevAutoAirCirculation, R.id.BtnNextAutoAirCirculation, R.id.BtnPrevFreshCycle, R.id.BtnNextFreshCycle, R.id.BtnNextResetTy, R.id.BtnNextRestoreFactory, R.id.BtnNextResetJsfz, R.id.BtnNextResetAccess, R.id.BtnNextResetWipersLights, R.id.BtnNextResetWelcome, R.id.BtnNextResetMultiSense, R.id.BtnPrevLanguage, R.id.BtnNextLanguage};
        for (int i = 0; i < 82; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 3;
        switch (view.getId()) {
            case R.id.BtnNextActiveBraking /* -1609957290 */:
            case R.id.BtnPrevActiveBraking /* -1609956814 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bActiveBrakingHw = !stbasicinfo.bActiveBrakingHw;
                sendCarSetCmd((byte) 34, m_stBasicInfo.bActiveBrakingHw ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAlertVolume /* -1609957288 */:
                int i2 = m_stBasicInfo.iAlertVolume + 1;
                sendCarSetCmd((byte) 20, (byte) (i2 <= 2 ? i2 : 2));
                break;
            case R.id.BtnNextAmbientColor /* -1609957287 */:
                int i3 = m_stBasicInfo.iAmbientColor + 1;
                sendCarSetCmd((byte) 1, (byte) (i3 <= 7 ? i3 : 7));
                break;
            case R.id.BtnNextAmbientFront /* -1609957286 */:
            case R.id.BtnPrevAmbientFront /* -1609956810 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bAmbientFront = !stbasicinfo2.bAmbientFront;
                sendCarSetCmd((byte) 4, m_stBasicInfo.bAmbientFront ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAmbientIntensity /* -1609957285 */:
                int i4 = m_stBasicInfo.iAmbientIntensity + 1;
                sendCarSetCmd((byte) 2, (byte) (i4 <= 20 ? i4 : 20));
                break;
            case R.id.BtnNextAmbientMeter /* -1609957284 */:
            case R.id.BtnPrevAmbientMeter /* -1609956808 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bAmbientMeter = !stbasicinfo3.bAmbientMeter;
                sendCarSetCmd((byte) 3, m_stBasicInfo.bAmbientMeter ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAmbientRear /* -1609957283 */:
            case R.id.BtnPrevAmbientRear /* -1609956807 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bAmbientRear = !stbasicinfo4.bAmbientRear;
                sendCarSetCmd((byte) 5, m_stBasicInfo.bAmbientRear ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAmbientSwitch /* -1609957282 */:
            case R.id.BtnPrevAmbientSwitch /* -1609956806 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bAmbientSwitch = !stbasicinfo5.bAmbientSwitch;
                sendCarSetCmd((byte) 6, m_stBasicInfo.bAmbientSwitch ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoAirCirculation /* -1609957280 */:
            case R.id.BtnPrevAutoAirCirculation /* -1609956804 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bAutoAirCirculation = !stbasicinfo6.bAutoAirCirculation;
                sendCarSetCmd((byte) 45, m_stBasicInfo.bAutoAirCirculation ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoDoorLock /* -1609957278 */:
            case R.id.BtnPrevAutoDoorLock /* -1609956802 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bDrivingAutoDoorLock = !stbasicinfo7.bDrivingAutoDoorLock;
                sendCarSetCmd((byte) 18, m_stBasicInfo.bDrivingAutoDoorLock ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoFoldingExteriorMirrors /* -1609957275 */:
            case R.id.BtnPrevAutoFoldingExteriorMirrors /* -1609956799 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bAutoFoldingExteriorMirrors = !stbasicinfo8.bAutoFoldingExteriorMirrors;
                sendCarSetCmd((byte) 44, m_stBasicInfo.bAutoFoldingExteriorMirrors ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoInteriorLights /* -1609957273 */:
            case R.id.BtnPrevAutoInteriorLights /* -1609956797 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bAutoInteriorLights = !stbasicinfo9.bAutoInteriorLights;
                sendCarSetCmd((byte) 22, m_stBasicInfo.bAutoInteriorLights ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoLockLeaving /* -1609957272 */:
            case R.id.BtnPrevAutoLockLeaving /* -1609956796 */:
                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                stbasicinfo10.bAutoLockLeaving = !stbasicinfo10.bAutoLockLeaving;
                sendCarSetCmd((byte) 40, m_stBasicInfo.bAutoLockLeaving ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextClimate /* -1609957263 */:
            case R.id.BtnPrevClimate /* -1609956788 */:
                sendCarSetCmd((byte) 11, (byte) (m_stBasicInfo.iClimate != 2 ? 2 : 3));
                break;
            case R.id.BtnNextDisplayStyle /* -1609957255 */:
                int i5 = m_stBasicInfo.iDisplayStyle + 1;
                sendCarSetCmd((byte) 8, (byte) (i5 <= 3 ? i5 : 3));
                break;
            case R.id.BtnNextDistanceAhead /* -1609957254 */:
            case R.id.BtnPrevDistanceAhead /* -1609956779 */:
                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                stbasicinfo11.bDistanceAhead = !stbasicinfo11.bDistanceAhead;
                sendCarSetCmd((byte) 35, m_stBasicInfo.bDistanceAhead ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextExternalWelcomeHw /* -1609957248 */:
            case R.id.BtnPrevExternalWelcomeHw /* -1609956773 */:
                stBasicInfo stbasicinfo12 = m_stBasicInfo;
                stbasicinfo12.bExternalWelcomeHw = !stbasicinfo12.bExternalWelcomeHw;
                sendCarSetCmd((byte) 21, m_stBasicInfo.bExternalWelcomeHw ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFRWiperDelayStop /* -1609957246 */:
            case R.id.BtnPrevFRWiperDelayStop /* -1609956771 */:
                stBasicInfo stbasicinfo13 = m_stBasicInfo;
                stbasicinfo13.bFRWiperDelayStop = !stbasicinfo13.bFRWiperDelayStop;
                sendCarSetCmd((byte) 43, m_stBasicInfo.bFRWiperDelayStop ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFreshCycle /* -1609957243 */:
            case R.id.BtnPrevFreshCycle /* -1609956768 */:
                stBasicInfo stbasicinfo14 = m_stBasicInfo;
                stbasicinfo14.bFreshCycle = !stbasicinfo14.bFreshCycle;
                sendCarSetCmd((byte) 46, m_stBasicInfo.bFreshCycle ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFrontWiperAuto /* -1609957241 */:
            case R.id.BtnPrevFrontWiperAuto /* -1609956766 */:
                stBasicInfo stbasicinfo15 = m_stBasicInfo;
                stbasicinfo15.bFrontWiperAuto = !stbasicinfo15.bFrontWiperAuto;
                sendCarSetCmd((byte) 42, m_stBasicInfo.bFrontWiperAuto ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextInternalWelcomeSound /* -1609957233 */:
            case R.id.BtnPrevInternalWelcomeSound /* -1609956760 */:
                stBasicInfo stbasicinfo16 = m_stBasicInfo;
                stbasicinfo16.bInternalWelcomeSound = !stbasicinfo16.bInternalWelcomeSound;
                sendCarSetCmd((byte) 17, m_stBasicInfo.bInternalWelcomeSound ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextKeylessLock_Unlock /* -1609957232 */:
            case R.id.BtnPrevKeylessLock_Unlock /* -1609956759 */:
                stBasicInfo stbasicinfo17 = m_stBasicInfo;
                stbasicinfo17.bKeylessLock_Unlock = !stbasicinfo17.bKeylessLock_Unlock;
                sendCarSetCmd((byte) 37, m_stBasicInfo.bKeylessLock_Unlock ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextLanguage /* -1609957231 */:
                int i6 = this.iLange + 1;
                this.iLange = i6;
                if (i6 > 10) {
                    this.iLange = 10;
                }
                int i7 = this.iLange;
                byte[] bArr = {-102, 1, (byte) i7};
                if (i7 == 10) {
                    bArr[2] = 16;
                }
                SendCmdLstToCanbus(bArr);
                OnRefreshCarSetInofo();
                break;
            case R.id.BtnNextMultiSense /* -1609957226 */:
                int i8 = m_stBasicInfo.iMulti_Sense + 1;
                sendCarSetCmd((byte) 7, (byte) (i8 > 4 ? 4 : i8));
                break;
            case R.id.BtnNextMuteMode /* -1609957225 */:
            case R.id.BtnPrevMuteMode /* -1609956752 */:
                stBasicInfo stbasicinfo18 = m_stBasicInfo;
                stbasicinfo18.bMuteMode = !stbasicinfo18.bMuteMode;
                sendCarSetCmd((byte) 39, m_stBasicInfo.bMuteMode ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextOpenRearWiper /* -1609957222 */:
            case R.id.BtnPrevOpenRearWiper /* -1609956749 */:
                stBasicInfo stbasicinfo19 = m_stBasicInfo;
                stbasicinfo19.bOpenRearWiper = !stbasicinfo19.bOpenRearWiper;
                sendCarSetCmd((byte) 41, m_stBasicInfo.bOpenRearWiper ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextParkingSoundSwitch /* -1609957219 */:
            case R.id.BtnPrevParkingSoundSwitch /* -1609956746 */:
                stBasicInfo stbasicinfo20 = m_stBasicInfo;
                stbasicinfo20.bParkingSoundSwitch = !stbasicinfo20.bParkingSoundSwitch;
                sendCarSetCmd((byte) 26, m_stBasicInfo.bParkingSoundSwitch ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextParkingSoundType /* -1609957218 */:
                int i9 = m_stBasicInfo.bParkingSoundType + 1;
                sendCarSetCmd((byte) 27, (byte) (i9 <= 2 ? i9 : 2));
                break;
            case R.id.BtnNextParkingVolume /* -1609957217 */:
                int i10 = m_stBasicInfo.iParkingVolume + 1;
                sendCarSetCmd((byte) 28, (byte) (i10 > 31 ? 31 : i10));
                break;
            case R.id.BtnNextPowertrain /* -1609957216 */:
            case R.id.BtnPrevPowertrain /* -1609956743 */:
                int i11 = m_stBasicInfo.iPowerTrain;
                if (i11 == 0) {
                    i = 2;
                } else if (i11 != 2) {
                    i = 0;
                }
                sendCarSetCmd((byte) 10, (byte) i);
                break;
            case R.id.BtnNextRearParkingSensor /* -1609957213 */:
            case R.id.BtnPrevRearParkingSensor /* -1609956740 */:
                stBasicInfo stbasicinfo21 = m_stBasicInfo;
                stbasicinfo21.bRearParkingSensor = !stbasicinfo21.bRearParkingSensor;
                sendCarSetCmd((byte) 29, m_stBasicInfo.bRearParkingSensor ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextRearViewSwitch /* -1609957211 */:
            case R.id.BtnPrevRearViewSwitch /* -1609956738 */:
                stBasicInfo stbasicinfo22 = m_stBasicInfo;
                stbasicinfo22.bRearViewSwitch = !stbasicinfo22.bRearViewSwitch;
                sendCarSetCmd((byte) 30, m_stBasicInfo.bRearViewSwitch ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextResetAccess /* -1609957207 */:
                sendCarSetCmd((byte) 49, (byte) 1);
                break;
            case R.id.BtnNextResetJsfz /* -1609957206 */:
                sendCarSetCmd((byte) 48, (byte) 1);
                break;
            case R.id.BtnNextResetMultiSense /* -1609957205 */:
                sendCarSetCmd((byte) 52, (byte) 1);
                break;
            case R.id.BtnNextResetTy /* -1609957204 */:
                sendCarSetCmd((byte) 25, (byte) 1);
                break;
            case R.id.BtnNextResetWelcome /* -1609957203 */:
                sendCarSetCmd((byte) 51, (byte) 1);
                break;
            case R.id.BtnNextResetWipersLights /* -1609957202 */:
                sendCarSetCmd((byte) 50, (byte) 1);
                break;
            case R.id.BtnNextRestoreFactory /* -1609957201 */:
                sendCarSetCmd((byte) 31, (byte) 1);
                break;
            case R.id.BtnNextSteering /* -1609957193 */:
                int i12 = m_stBasicInfo.iSteering + 1;
                sendCarSetCmd((byte) 9, (byte) (i12 <= 2 ? i12 : 2));
                break;
            case R.id.BtnNextTurnLightVolume /* -1609957187 */:
                int i13 = m_stBasicInfo.iTurnLightVolume + 1;
                sendCarSetCmd((byte) 36, (byte) (i13 <= 2 ? i13 : 2));
                break;
            case R.id.BtnNextUnlock_Locked /* -1609957184 */:
            case R.id.BtnPrevUnlock_Locked /* -1609956712 */:
                stBasicInfo stbasicinfo23 = m_stBasicInfo;
                stbasicinfo23.bUnlock_LockedCar = !stbasicinfo23.bUnlock_LockedCar;
                sendCarSetCmd((byte) 38, m_stBasicInfo.bUnlock_LockedCar ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextVibrationIntensity /* -1609957182 */:
                int i14 = m_stBasicInfo.iVibrationIntensity + 1;
                sendCarSetCmd((byte) 32, (byte) (i14 <= 2 ? i14 : 2));
                break;
            case R.id.BtnNextWarning /* -1609957181 */:
                int i15 = m_stBasicInfo.iWarningHw + 1;
                sendCarSetCmd((byte) 33, (byte) (i15 <= 2 ? i15 : 2));
                break;
            case R.id.BtnPrevAlertVolume /* -1609956812 */:
                int i16 = m_stBasicInfo.iAlertVolume - 1;
                if (i16 < 0) {
                    i16 = 0;
                }
                sendCarSetCmd((byte) 20, (byte) i16);
                break;
            case R.id.BtnPrevAmbientColor /* -1609956811 */:
                int i17 = m_stBasicInfo.iAmbientColor - 1;
                if (i17 < 0) {
                    i17 = 0;
                }
                sendCarSetCmd((byte) 1, (byte) i17);
                break;
            case R.id.BtnPrevAmbientIntensity /* -1609956809 */:
                int i18 = m_stBasicInfo.iAmbientIntensity - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                sendCarSetCmd((byte) 2, (byte) i18);
                break;
            case R.id.BtnPrevDisplayStyle /* -1609956780 */:
                int i19 = m_stBasicInfo.iDisplayStyle - 1;
                if (i19 < 0) {
                    i19 = 0;
                }
                sendCarSetCmd((byte) 8, (byte) i19);
                break;
            case R.id.BtnPrevLanguage /* -1609956758 */:
                int i20 = this.iLange - 1;
                this.iLange = i20;
                if (i20 < 1) {
                    this.iLange = 1;
                }
                SendCmdLstToCanbus(new byte[]{-102, 1, (byte) this.iLange});
                OnRefreshCarSetInofo();
                break;
            case R.id.BtnPrevMultiSense /* -1609956753 */:
                int i21 = m_stBasicInfo.iMulti_Sense - 1;
                if (i21 < 0) {
                    i21 = 0;
                }
                sendCarSetCmd((byte) 7, (byte) i21);
                break;
            case R.id.BtnPrevParkingSoundType /* -1609956745 */:
                int i22 = m_stBasicInfo.bParkingSoundType - 1;
                if (i22 < 0) {
                    i22 = 0;
                }
                sendCarSetCmd((byte) 27, (byte) i22);
                break;
            case R.id.BtnPrevParkingVolume /* -1609956744 */:
                int i23 = m_stBasicInfo.iParkingVolume - 1;
                if (i23 < 0) {
                    i23 = 0;
                }
                sendCarSetCmd((byte) 28, (byte) i23);
                break;
            case R.id.BtnPrevSteering /* -1609956721 */:
                int i24 = m_stBasicInfo.iSteering - 1;
                if (i24 < 0) {
                    i24 = 0;
                }
                sendCarSetCmd((byte) 9, (byte) i24);
                break;
            case R.id.BtnPrevTurnLightVolume /* -1609956715 */:
                int i25 = m_stBasicInfo.iTurnLightVolume - 1;
                if (i25 < 0) {
                    i25 = 0;
                }
                sendCarSetCmd((byte) 36, (byte) i25);
                break;
            case R.id.BtnPrevVibrationIntensity /* -1609956710 */:
                int i26 = m_stBasicInfo.iVibrationIntensity - 1;
                if (i26 < 0) {
                    i26 = 0;
                }
                sendCarSetCmd((byte) 32, (byte) i26);
                break;
            case R.id.BtnPrevWarning /* -1609956709 */:
                int i27 = m_stBasicInfo.iWarningHw - 1;
                if (i27 < 0) {
                    i27 = 0;
                }
                sendCarSetCmd((byte) 33, (byte) i27);
                break;
            case R.id.btnClearPage1 /* -1609954868 */:
                SendCmdLstToCanbus(new byte[]{27, 2, 2, 1, -1});
                break;
        }
    }

    public void sendCarSetCmd(byte byCmd, byte bydata) {
        Log.i(TAG, "sendCarSetCmd byCmd = " + ((int) byCmd) + ", bydata = " + ((int) bydata));
        SendCmdLstToCanbus(new byte[]{111, byCmd, bydata, 0, 0});
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] bydata) {
        if (bydata == null || bydata.length == 0) {
            return;
        }
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = 90;
        bArr[1] = EventUtils.CMD_CANBUS_ALL_ADD;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        try {
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                this.mApp.getEvtService().sendCanbusData(bArr2);
            }
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = RenaultHiworldCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String str;
        String str2;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        String str3 = TAG;
        Log.i(str3, "OnRefreshCarSetInofo()");
        int i = m_stBasicInfo.iAverageFuel;
        WgtSetText(R.id.TvAveragefuel, i == 65535 ? "--" : String.format("%.1f ", Float.valueOf(i * 0.1f)) + "L/100km");
        int i2 = m_stBasicInfo.iTripInfo1AverageSpeed;
        WgtSetText(R.id.TvAverageSpeed, i2 == 65535 ? "--" : String.format("%.1f ", Float.valueOf(i2 * 0.1f)) + "km/h");
        int i3 = m_stBasicInfo.iTripInfo1Accumulatedmileage;
        WgtSetText(R.id.TvMile, i3 == 16777215 ? "--" : String.format("%.1f ", Float.valueOf(i3 * 0.1f)) + "km");
        int i4 = m_stBasicInfo.iTripTimeM;
        String str4 = i4 == 255 ? "--" : String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i4));
        int i5 = m_stBasicInfo.iTripTimeH;
        WgtSetText(R.id.TvtravellingTime, (i5 == 65535 ? "--" : String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i5))) + ":" + str4);
        int i6 = m_stBasicInfo.iTotalFuel;
        WgtSetText(R.id.TvConsumption, i6 == 65535 ? "--" : String.format("%.1f L", Float.valueOf(i6 * 0.1f)));
        int i7 = m_stBasicInfo.iNoConsumptionMileage;
        WgtSetText(R.id.TvLifeMile, i7 != 65535 ? String.format("%.1f km", Float.valueOf(i7 * 0.1f)) : "--");
        switch (m_stBasicInfo.iAmbientColor) {
            case 1:
                string = getString(R.string.lbl_red_red);
                break;
            case 2:
                string = getString(R.string.lbl_blue_blue);
                break;
            case 3:
                string = getString(R.string.lbl_violet);
                break;
            case 4:
                string = getString(R.string.lbl_brown);
                break;
            case 5:
                string = getString(R.string.lbl_light_blue);
                break;
            case 6:
                string = getString(R.string.lb_yellow);
                break;
            case 7:
                string = getString(R.string.lb_Orange);
                break;
            default:
                string = getString(R.string.lbl_cyan);
                break;
        }
        WgtSetText(R.id.TvAmbientColor, string);
        WgtSetText(R.id.TvAmbientIntensity, (m_stBasicInfo.iAmbientIntensity * 5) + "");
        if (m_stBasicInfo.bAmbientMeter) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAmbientMeter, string2);
        if (m_stBasicInfo.bAmbientFront) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAmbientFront, string3);
        if (m_stBasicInfo.bAmbientRear) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAmbientRear, string4);
        if (m_stBasicInfo.bAmbientSwitch) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAmbientSwitch, string5);
        int i8 = m_stBasicInfo.iMulti_Sense;
        String str5 = "Comfort";
        String str6 = "Sport";
        if (i8 == 1) {
            str = "Comfort";
        } else if (i8 == 2) {
            str = "Neutral";
        } else if (i8 != 3) {
            str = i8 != 4 ? "Sport" : "Perso";
        } else {
            str = "Eco";
        }
        WgtSetText(R.id.TvMultiSense, str);
        int i9 = m_stBasicInfo.iDisplayStyle;
        if (i9 == 1) {
            str2 = "Style2";
        } else if (i9 != 2) {
            str2 = i9 != 3 ? "Style1" : "Style4";
        } else {
            str2 = "Style3";
        }
        WgtSetText(R.id.TvDisplayStyle, str2);
        int i10 = m_stBasicInfo.iSteering;
        if (i10 != 1) {
            str5 = i10 != 2 ? "Sport" : "Neutral";
        }
        WgtSetText(R.id.TvSteering, str5);
        Log.i(str3, "m_stBasicInfo.iPowerTrain = " + m_stBasicInfo.iPowerTrain);
        int i11 = m_stBasicInfo.iPowerTrain;
        if (i11 == 2) {
            str6 = "Neutral";
        } else if (i11 == 3) {
            str6 = "Eco";
        }
        WgtSetText(R.id.TvPowertrain, str6);
        Log.i(str3, "m_stBasicInfo.iClimate = " + m_stBasicInfo.iClimate);
        int i12 = m_stBasicInfo.iClimate;
        WgtSetText(R.id.TvClimate, (i12 == 2 || i12 != 3) ? "Neutral" : "Eco");
        if (m_stBasicInfo.bInternalWelcomeSound) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvInternalWelcomeSound, string6);
        if (m_stBasicInfo.bDrivingAutoDoorLock) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoDoorLock, string7);
        WgtSetText(R.id.TvAlertVolume, getString(R.string.lbl_Volume) + (m_stBasicInfo.iAlertVolume + 1));
        if (m_stBasicInfo.bExternalWelcomeHw) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvExternalWelcomeHw, string8);
        if (m_stBasicInfo.bAutoInteriorLights) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoInteriorLights, string9);
        if (m_stBasicInfo.bParkingSoundSwitch) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvParkingSoundSwitch, string10);
        WgtSetText(R.id.TvParkingSoundType, "Type" + (m_stBasicInfo.bParkingSoundType + 1));
        WgtSetText(R.id.TvParkingVolume, m_stBasicInfo.iParkingVolume + "");
        if (m_stBasicInfo.bRearParkingSensor) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearParkingSensor, string11);
        if (m_stBasicInfo.bRearViewSwitch) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearViewSwitch, string12);
        if (m_stBasicInfo.iVibrationIntensity == 1) {
            string13 = getString(R.string.lbl_mi);
        } else if (m_stBasicInfo.iVibrationIntensity == 2) {
            string13 = getString(R.string.lbl_hi);
        } else {
            string13 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvVibrationIntensity, string13);
        if (m_stBasicInfo.iWarningHw == 1) {
            string14 = getString(R.string.lb_medium_light);
        } else if (m_stBasicInfo.iWarningHw == 2) {
            string14 = getString(R.string.lb_late);
        } else {
            string14 = getString(R.string.lb_early);
        }
        WgtSetText(R.id.TvWarning, string14);
        if (m_stBasicInfo.bActiveBrakingHw) {
            string15 = getString(R.string.lb_on);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvActiveBraking, string15);
        if (m_stBasicInfo.bDistanceAhead) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDistanceAhead, string16);
        if (m_stBasicInfo.iTurnLightVolume == 1) {
            string17 = getString(R.string.lbl_mi);
        } else if (m_stBasicInfo.iTurnLightVolume == 2) {
            string17 = getString(R.string.lbl_hi);
        } else {
            string17 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvTurnLightVolume, string17);
        if (m_stBasicInfo.bKeylessLock_Unlock) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvKeylessLock_Unlock, string18);
        if (m_stBasicInfo.bUnlock_LockedCar) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvUnlock_Locked, string19);
        if (m_stBasicInfo.bMuteMode) {
            string20 = getString(R.string.lb_on);
        } else {
            string20 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMuteMode, string20);
        if (m_stBasicInfo.bAutoLockLeaving) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoLockLeaving, string21);
        if (m_stBasicInfo.bOpenRearWiper) {
            string22 = getString(R.string.lb_on);
        } else {
            string22 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvOpenRearWiper, string22);
        if (m_stBasicInfo.bFrontWiperAuto) {
            string23 = getString(R.string.lb_on);
        } else {
            string23 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontWiperAuto, string23);
        if (m_stBasicInfo.bFRWiperDelayStop) {
            string24 = getString(R.string.lb_on);
        } else {
            string24 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFRWiperDelayStop, string24);
        if (m_stBasicInfo.bAutoFoldingExteriorMirrors) {
            string25 = getString(R.string.lb_on);
        } else {
            string25 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoFoldingExteriorMirrors, string25);
        if (m_stBasicInfo.bAutoAirCirculation) {
            string26 = getString(R.string.lb_on);
        } else {
            string26 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoAirCirculation, string26);
        if (m_stBasicInfo.bFreshCycle) {
            string27 = getString(R.string.lb_on);
        } else {
            string27 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFreshCycle, string27);
        switch (this.iLange) {
            case 1:
                string27 = "English";
                break;
            case 2:
                string27 = "简体中文";
                break;
            case 3:
                string27 = "Deutsch";
                break;
            case 4:
                string27 = "Italiano";
                break;
            case 5:
                string27 = "Francais";
                break;
            case 6:
                string27 = "Svenska";
                break;
            case 7:
                string27 = "Espanol";
                break;
            case 8:
                string27 = "Netherlands";
                break;
            case 9:
                string27 = "Portugues";
                break;
            case 10:
                string27 = "Turkce";
                break;
        }
        WgtSetText(R.id.TvLanguage, string27);
    }
}
