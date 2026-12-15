package com.szchoiceway.canbus.Keleos;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXPClioSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXPClioSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private boolean bCarAmpType = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.FragmentXPClioSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXPClioSet.this.GetstBasicInfoInfo();
            if (FragmentXPClioSet.this.mAirSupplierID == 12 && (FragmentXPClioSet.this.mCarType == 173 || FragmentXPClioSet.this.mCarType == 172)) {
                FragmentXPClioSet.this.OnRefreshKoleosCarSetInofo();
            } else {
                FragmentXPClioSet.this.OnRefreshCarSetInofo();
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        sendQToCan((byte) 64, (byte) 0);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.FragmentXPClioSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXPClioSet.TAG, "Thread run");
                    FragmentXPClioSet.this.registerReceiver();
                    FragmentXPClioSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 12 && this.mCarType == 244) {
            this.mView = inflater.inflate(R.layout.fragment_subaru_set_xp, (ViewGroup) null, false);
        } else if (this.mAirSupplierID == 12 && (this.mCarType == 173 || this.mCarType == 172)) {
            this.mView = inflater.inflate(R.layout.fragment_koleos_set_xp, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_clio_set_xp, (ViewGroup) null, false);
        }
        return this.mView;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        this.bCarAmpType = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CAR_AMP_TYPE_KEY, this.bCarAmpType);
        int[] iArr = {R.id.BtnResetConsumptionInfo, R.id.BtnPrevParkAssist, R.id.BtnNextParkAssist, R.id.BtnPrevLanguage, R.id.BtnNextLanguage, R.id.BtnPrevRAB, R.id.BtnNextRAB, R.id.BtnPrevInteriorLight, R.id.BtnNextInteriorLight, R.id.BtnPrevDefogger, R.id.BtnNextDefogger, R.id.BtnPrevOneTouchLaneChanger, R.id.BtnNextOneTouchLaneChanger, R.id.BtnPrevHazardWarningFlasher, R.id.BtnNextHazardWarningFlasher, R.id.BtnPrevSecurityReLocking, R.id.BtnNextSecurityReLocking, R.id.BtnPrevAutoDoorLock, R.id.BtnNextAutoDoorLock, R.id.BtnPrevAutoDoorUnlock, R.id.BtnNextAutoDoorUnlock, R.id.BtnPrevSteeringWheelType, R.id.BtnNextSteeringWheelType, R.id.BtnPrevCarAmpType, R.id.BtnNextCarAmpType, R.id.BtnPrevAMPPwrOnoff, R.id.BtnNextAMPPwrOnoff, R.id.BtnPrevMainVol, R.id.BtnNextMainVol, R.id.BtnPrevFADVol, R.id.BtnNextFADVol, R.id.BtnPrevBALVol, R.id.BtnNextBALVol, R.id.BtnPrevBassVol, R.id.BtnNextBassVol, R.id.BtnPrevTrebleVol, R.id.BtnNextTrebleVol, R.id.BtnPrevMiddleVol, R.id.BtnNextMiddleVol, R.id.BtnResetAmplifier, R.id.BtnPrevTurnVolume, R.id.BtnNextTurnVolume, R.id.BtnPrevAutoDoorLockDriving, R.id.BtnNextAutoDoorLockDriving, R.id.BtnPrevHandsFreeKey, R.id.BtnNextHandsFreeKey, R.id.BtnPrevAutoUnlockeLocke, R.id.BtnNextAutoUnlockeLocke, R.id.BtnPrevSilentMode, R.id.BtnNextSilentMode, R.id.BtnPrevAutoRelock, R.id.BtnNextAutoRelock, R.id.BtnPrevVibration, R.id.BtnNextVibration, R.id.BtnPrevWarning, R.id.BtnNextWarning, R.id.BtnPrevActiveBraking, R.id.BtnNextActiveBraking, R.id.BtnPrevFolloweDistance, R.id.BtnNextFolloweDistance, R.id.BtnPrevTrafficSigns, R.id.BtnNextTrafficSigns, R.id.BtnPrevOverspeedAlert, R.id.BtnNextOverspeedAlert, R.id.BtnPrevRiskAreaDisplay, R.id.BtnNextRiskAreaDisplay, R.id.BtnPrevRiskAreaSoundAlert, R.id.BtnNextRiskAreaSoundAlert, R.id.BtnPrevRearWiperGear, R.id.BtnNextRearWiperGear, R.id.BtnPrevAutoFrontWiper, R.id.BtnNextAutoFrontWiper, R.id.BtnPrevFRWiperDrop, R.id.BtnNextFRWiperDrop, R.id.BtnPrevExternalWelcome, R.id.BtnNextExternalWelcome, R.id.BtnPrevAutoMirrors, R.id.BtnNextAutoMirrors, R.id.BtnPrevInternalWelcome, R.id.BtnNextInternalWelcome, R.id.BtnPrevAutoCabinLight, R.id.BtnNextAutoCabinLight, R.id.BtnPrevRearSensors, R.id.BtnNextRearSensors, R.id.BtnPrevFrontSensors, R.id.BtnNextFrontSensors, R.id.BtnPrevTyrePressure, R.id.BtnNextTyrePressure};
        for (int i = 0; i < 88; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0199  */
    /* JADX WARN: Code duplicated, block: B:140:0x0298  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:184:0x037a  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:206:0x03fe A[PHI: r2
      0x03fe: PHI (r2v38 int) = (r2v37 int), (r2v39 int) binds: [B:205:0x03fc, B:202:0x03f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:207:0x0400  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x010f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0127  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 5;
        int i9 = 3;
        int i10 = 1;
        switch (view.getId()) {
            case R.id.BtnNextAMPPwrOnoff /* -1609957291 */:
            case R.id.BtnPrevAMPPwrOnoff /* -1609956815 */:
                int i11 = m_stBasicInfo.byAMPPwrOnoff + 1;
                if (i11 > 1) {
                    i11 = 0;
                }
                sendCarAmpCmd((byte) 1, (byte) i11);
                break;
            case R.id.BtnNextActiveBraking /* -1609957290 */:
            case R.id.BtnPrevActiveBraking /* -1609956814 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bActiveBraking = !stbasicinfo.bActiveBraking;
                sendCarSetCmd((byte) 16, m_stBasicInfo.bActiveBraking ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoCabinLight /* -1609957279 */:
            case R.id.BtnPrevAutoCabinLight /* -1609956803 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bAutoCabinLight = !stbasicinfo2.bAutoCabinLight;
                sendCarSetCmd((byte) 44, m_stBasicInfo.bAutoCabinLight ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoDoorLock /* -1609957278 */:
                int i12 = m_stBasicInfo.iAutoDoorLock + 1;
                sendCarSetCmd((byte) 8, (byte) (i12 <= 2 ? i12 : 2));
                break;
            case R.id.BtnNextAutoDoorLockDriving /* -1609957277 */:
            case R.id.BtnPrevAutoDoorLockDriving /* -1609956801 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bAutoDoorLockDriving = !stbasicinfo3.bAutoDoorLockDriving;
                sendCarSetCmd((byte) 33, m_stBasicInfo.bAutoDoorLockDriving ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoDoorUnlock /* -1609957276 */:
                int i13 = m_stBasicInfo.iAutoDoorUnlock + 1;
                sendCarSetCmd((byte) 9, (byte) (i13 <= 2 ? i13 : 2));
                break;
            case R.id.BtnNextAutoFrontWiper /* -1609957274 */:
            case R.id.BtnPrevAutoFrontWiper /* -1609956798 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bAutoFrontWiper = !stbasicinfo4.bAutoFrontWiper;
                sendCarSetCmd((byte) 39, m_stBasicInfo.bAutoFrontWiper ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoMirrors /* -1609957271 */:
            case R.id.BtnPrevAutoMirrors /* -1609956795 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bAutoMirrorsUnfolding = !stbasicinfo5.bAutoMirrorsUnfolding;
                sendCarSetCmd((byte) 42, m_stBasicInfo.bAutoMirrorsUnfolding ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoRelock /* -1609957270 */:
            case R.id.BtnPrevAutoRelock /* -1609956794 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bAutoRelock = !stbasicinfo6.bAutoRelock;
                sendCarSetCmd((byte) 37, m_stBasicInfo.bAutoRelock ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextAutoUnlockeLocke /* -1609957269 */:
            case R.id.BtnPrevAutoUnlockeLocke /* -1609956793 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bApproachUnlocking_WalkAwayLocking = !stbasicinfo7.bApproachUnlocking_WalkAwayLocking;
                sendCarSetCmd((byte) 35, m_stBasicInfo.bApproachUnlocking_WalkAwayLocking ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextBALVol /* -1609957266 */:
                int i14 = m_stBasicInfo.iBALVol + 1;
                if (this.bCarAmpType) {
                    i = 19;
                    if (i14 > 19) {
                        i2 = i;
                    } else {
                        i2 = i14;
                    }
                } else {
                    i = 17;
                    if (i14 > 17) {
                        i2 = i;
                    } else {
                        i2 = i14;
                    }
                }
                sendCarAmpCmd((byte) 4, (byte) i2);
                break;
            case R.id.BtnNextBassVol /* -1609957265 */:
                int i15 = m_stBasicInfo.iBALVol + 1;
                if (this.bCarAmpType) {
                    if (i15 > 19) {
                        i3 = 19;
                    } else {
                        i3 = i15;
                    }
                } else if (i15 > 15) {
                    i3 = 15;
                } else {
                    i3 = i15;
                }
                sendCarAmpCmd((byte) 5, (byte) i3);
                break;
            case R.id.BtnNextCarAmpType /* -1609957264 */:
            case R.id.BtnPrevCarAmpType /* -1609956789 */:
                this.bCarAmpType = !this.bCarAmpType;
                this.mProvider.updateRecord(SysProviderOpt.SYS_CAR_AMP_TYPE_KEY, "" + (this.bCarAmpType ? 1 : 0));
                this.mhandler.sendEmptyMessage(4096);
                break;
            case R.id.BtnNextDefogger /* -1609957256 */:
            case R.id.BtnPrevDefogger /* -1609956781 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bDefogger = !stbasicinfo8.bDefogger;
                sendCarSetCmd((byte) 4, m_stBasicInfo.bDefogger ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextExternalWelcome /* -1609957249 */:
            case R.id.BtnPrevExternalWelcome /* -1609956774 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bExternalWelcome = !stbasicinfo9.bExternalWelcome;
                sendCarSetCmd((byte) 41, m_stBasicInfo.bExternalWelcome ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFADVol /* -1609957247 */:
                int i16 = m_stBasicInfo.iFADVol + 1;
                if (this.bCarAmpType) {
                    if (i16 > 19) {
                        i4 = 19;
                    } else {
                        i4 = i16;
                    }
                } else if (i16 > 17) {
                    i4 = 17;
                } else {
                    i4 = i16;
                }
                sendCarAmpCmd((byte) 3, (byte) i4);
                break;
            case R.id.BtnNextFRWiperDrop /* -1609957245 */:
            case R.id.BtnPrevFRWiperDrop /* -1609956770 */:
                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                stbasicinfo10.bFront_RearWiperDrop = !stbasicinfo10.bFront_RearWiperDrop;
                sendCarSetCmd((byte) 40, m_stBasicInfo.bFront_RearWiperDrop ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFolloweDistance /* -1609957244 */:
            case R.id.BtnPrevFolloweDistance /* -1609956769 */:
                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                stbasicinfo11.bFollowingDistanceWarning = !stbasicinfo11.bFollowingDistanceWarning;
                sendCarSetCmd((byte) 17, m_stBasicInfo.bFollowingDistanceWarning ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextFrontSensors /* -1609957242 */:
            case R.id.BtnPrevFrontSensors /* -1609956767 */:
                stBasicInfo stbasicinfo12 = m_stBasicInfo;
                stbasicinfo12.bFrontParkingSensors = !stbasicinfo12.bFrontParkingSensors;
                sendCarSetCmd((byte) 49, m_stBasicInfo.bFrontParkingSensors ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextHandsFreeKey /* -1609957238 */:
            case R.id.BtnPrevHandsFreeKey /* -1609956765 */:
                stBasicInfo stbasicinfo13 = m_stBasicInfo;
                stbasicinfo13.bHandsFreeKeyFunctions = !stbasicinfo13.bHandsFreeKeyFunctions;
                sendCarSetCmd((byte) 34, m_stBasicInfo.bHandsFreeKeyFunctions ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextHazardWarningFlasher /* -1609957237 */:
            case R.id.BtnPrevHazardWarningFlasher /* -1609956764 */:
                stBasicInfo stbasicinfo14 = m_stBasicInfo;
                stbasicinfo14.bHazardWarningFlasher = !stbasicinfo14.bHazardWarningFlasher;
                sendCarSetCmd((byte) 6, m_stBasicInfo.bHazardWarningFlasher ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextInteriorLight /* -1609957236 */:
                int i17 = m_stBasicInfo.iInteriorLight + 1;
                if (i17 > 3) {
                    i17 = 3;
                }
                sendCarSetCmd((byte) 3, (byte) i17);
                break;
            case R.id.BtnNextInternalWelcome /* -1609957234 */:
            case R.id.BtnPrevInternalWelcome /* -1609956761 */:
                stBasicInfo stbasicinfo15 = m_stBasicInfo;
                stbasicinfo15.bInternalWelcome = !stbasicinfo15.bInternalWelcome;
                sendCarSetCmd((byte) 43, m_stBasicInfo.bInternalWelcome ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextLanguage /* -1609957231 */:
                int i18 = m_stBasicInfo.byLanSet + 1;
                if (this.mAirSupplierID == 12 && (this.mCarType == 172 || this.mCarType == 173)) {
                    sendCarSetCmd((byte) 1, (byte) (i18 > 20 ? 20 : i18));
                } else {
                    sendCarSetCmd((byte) 3, (byte) (i18 <= 7 ? i18 : 7));
                }
                break;
            case R.id.BtnNextMainVol /* -1609957228 */:
                int i19 = m_stBasicInfo.iMainVol + 1;
                if (this.bCarAmpType) {
                    if (i19 > 38) {
                        i5 = 38;
                    } else {
                        i5 = i19;
                    }
                } else if (i19 > 63) {
                    i5 = 63;
                } else {
                    i5 = i19;
                }
                sendCarAmpCmd((byte) 2, (byte) i5);
                break;
            case R.id.BtnNextMiddleVol /* -1609957227 */:
                int i20 = m_stBasicInfo.iMiddleVol + 1;
                if (this.bCarAmpType) {
                    if (i20 > 19) {
                        i6 = 19;
                    } else {
                        i6 = i20;
                    }
                } else if (i20 > 15) {
                    i6 = 15;
                } else {
                    i6 = i20;
                }
                sendCarAmpCmd((byte) 7, (byte) i6);
                break;
            case R.id.BtnNextOneTouchLaneChanger /* -1609957223 */:
            case R.id.BtnPrevOneTouchLaneChanger /* -1609956750 */:
                stBasicInfo stbasicinfo16 = m_stBasicInfo;
                stbasicinfo16.bOneTouchLaneChanger = !stbasicinfo16.bOneTouchLaneChanger;
                sendCarSetCmd((byte) 5, m_stBasicInfo.bOneTouchLaneChanger ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextOverspeedAlert /* -1609957221 */:
            case R.id.BtnPrevOverspeedAlert /* -1609956748 */:
                stBasicInfo stbasicinfo17 = m_stBasicInfo;
                stbasicinfo17.bOverspeedSoundAlert = !stbasicinfo17.bOverspeedSoundAlert;
                sendCarSetCmd((byte) 19, m_stBasicInfo.bOverspeedSoundAlert ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextParkAssist /* -1609957220 */:
            case R.id.BtnPrevParkAssist /* -1609956747 */:
                stBasicInfo stbasicinfo18 = m_stBasicInfo;
                stbasicinfo18.bParkAssist = !stbasicinfo18.bParkAssist;
                byte[] bArr = {-58, 3, 1, 1, 0};
                bArr[3] = m_stBasicInfo.bParkAssist ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNextRAB /* -1609957215 */:
            case R.id.BtnPrevRAB /* -1609956742 */:
                stBasicInfo stbasicinfo19 = m_stBasicInfo;
                stbasicinfo19.bRABStatus = !stbasicinfo19.bRABStatus;
                sendCarSetCmd((byte) 2, m_stBasicInfo.bRABStatus ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextRearSensors /* -1609957212 */:
            case R.id.BtnPrevRearSensors /* -1609956739 */:
                stBasicInfo stbasicinfo20 = m_stBasicInfo;
                stbasicinfo20.bRearParkingSensors = !stbasicinfo20.bRearParkingSensors;
                sendCarSetCmd((byte) 48, m_stBasicInfo.bRearParkingSensors ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextRearWiperGear /* -1609957209 */:
            case R.id.BtnPrevRearWiperGear /* -1609956736 */:
                stBasicInfo stbasicinfo21 = m_stBasicInfo;
                stbasicinfo21.bRearWiperReverseGear = !stbasicinfo21.bRearWiperReverseGear;
                sendCarSetCmd((byte) 38, m_stBasicInfo.bRearWiperReverseGear ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextRiskAreaDisplay /* -1609957199 */:
            case R.id.BtnPrevRiskAreaDisplay /* -1609956727 */:
                stBasicInfo stbasicinfo22 = m_stBasicInfo;
                stbasicinfo22.bRiskAreaDisplay = !stbasicinfo22.bRiskAreaDisplay;
                sendCarSetCmd((byte) 20, m_stBasicInfo.bRiskAreaDisplay ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextRiskAreaSoundAlert /* -1609957198 */:
            case R.id.BtnPrevRiskAreaSoundAlert /* -1609956726 */:
                stBasicInfo stbasicinfo23 = m_stBasicInfo;
                stbasicinfo23.bRiskAreaSoundAlert = !stbasicinfo23.bRiskAreaSoundAlert;
                sendCarSetCmd((byte) 21, m_stBasicInfo.bRiskAreaSoundAlert ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextSecurityReLocking /* -1609957197 */:
                int i21 = m_stBasicInfo.iSecurityReLocking + 1;
                sendCarSetCmd((byte) 7, (byte) (i21 <= 5 ? i21 : 5));
                break;
            case R.id.BtnNextSilentMode /* -1609957196 */:
            case R.id.BtnPrevSilentMode /* -1609956724 */:
                stBasicInfo stbasicinfo24 = m_stBasicInfo;
                stbasicinfo24.bSilentMode = !stbasicinfo24.bSilentMode;
                sendCarSetCmd((byte) 36, m_stBasicInfo.bSilentMode ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextSteeringWheelType /* -1609957192 */:
            case R.id.BtnPrevSteeringWheelType /* -1609956720 */:
                stBasicInfo stbasicinfo25 = m_stBasicInfo;
                stbasicinfo25.bSteeringWheelType = !stbasicinfo25.bSteeringWheelType;
                sendCarSetCmd((byte) 10, m_stBasicInfo.bSteeringWheelType ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextTrafficSigns /* -1609957189 */:
            case R.id.BtnPrevTrafficSigns /* -1609956717 */:
                stBasicInfo stbasicinfo26 = m_stBasicInfo;
                stbasicinfo26.bTrafficSigns = !stbasicinfo26.bTrafficSigns;
                sendCarSetCmd((byte) 18, m_stBasicInfo.bTrafficSigns ? (byte) 1 : (byte) 0);
                break;
            case R.id.BtnNextTrebleVol /* -1609957188 */:
                int i22 = m_stBasicInfo.iTrebleVol + 1;
                if (this.bCarAmpType) {
                    if (i22 > 19) {
                        i7 = 19;
                    } else {
                        i7 = i22;
                    }
                } else if (i22 > 15) {
                    i7 = 15;
                } else {
                    i7 = i22;
                }
                sendCarAmpCmd((byte) 6, (byte) i7);
                break;
            case R.id.BtnNextTurnVolume /* -1609957186 */:
                int i23 = m_stBasicInfo.iTurnSoundVolume + 1;
                sendCarSetCmd((byte) 32, (byte) (i23 <= 2 ? i23 : 2));
                break;
            case R.id.BtnNextTyrePressure /* -1609957185 */:
            case R.id.BtnPrevTyrePressure /* -1609956713 */:
                sendCarSetCmd((byte) 64, (byte) 1);
                break;
            case R.id.BtnNextVibration /* -1609957183 */:
                int i24 = m_stBasicInfo.iVibration + 1;
                sendCarSetCmd((byte) 22, (byte) (i24 <= 2 ? i24 : 2));
                break;
            case R.id.BtnNextWarning /* -1609957181 */:
                int i25 = m_stBasicInfo.iWarning + 1;
                sendCarSetCmd((byte) 23, (byte) (i25 <= 2 ? i25 : 2));
                break;
            case R.id.BtnPrevAutoDoorLock /* -1609956802 */:
                int i26 = m_stBasicInfo.iAutoDoorLock - 1;
                if (i26 < 0) {
                    i26 = 0;
                }
                sendCarSetCmd((byte) 8, (byte) i26);
                break;
            case R.id.BtnPrevAutoDoorUnlock /* -1609956800 */:
                int i27 = m_stBasicInfo.iAutoDoorUnlock - 1;
                if (i27 < 0) {
                    i27 = 0;
                }
                sendCarSetCmd((byte) 9, (byte) i27);
                break;
            case R.id.BtnPrevBALVol /* -1609956791 */:
                int i28 = m_stBasicInfo.iBALVol - 1;
                if (this.bCarAmpType) {
                    if (i28 < 1) {
                        i9 = 1;
                    } else {
                        i9 = i28;
                    }
                } else if (i28 >= 3) {
                    i9 = i28;
                }
                sendCarAmpCmd((byte) 4, (byte) i9);
                break;
            case R.id.BtnPrevBassVol /* -1609956790 */:
                int i29 = m_stBasicInfo.iBassVol - 1;
                if (this.bCarAmpType) {
                    if (i29 >= 1) {
                        i10 = i29;
                    }
                } else if (i29 < 5) {
                    i10 = 5;
                } else {
                    i10 = i29;
                }
                sendCarAmpCmd((byte) 5, (byte) i10);
                break;
            case R.id.BtnPrevFADVol /* -1609956772 */:
                int i30 = m_stBasicInfo.iFADVol - 1;
                if (this.bCarAmpType) {
                    if (i30 >= 1) {
                        i10 = i30;
                    }
                } else if (i30 < 3) {
                    i10 = 3;
                } else {
                    i10 = i30;
                }
                sendCarAmpCmd((byte) 3, (byte) i10);
                break;
            case R.id.BtnPrevInteriorLight /* -1609956763 */:
                int i31 = m_stBasicInfo.iInteriorLight - 1;
                if (i31 < 0) {
                    i31 = 0;
                }
                sendCarSetCmd((byte) 3, (byte) i31);
                break;
            case R.id.BtnPrevLanguage /* -1609956758 */:
                int i32 = m_stBasicInfo.byLanSet - 1;
                if (i32 < 0) {
                    i32 = 0;
                }
                if (this.mAirSupplierID == 12 && (this.mCarType == 172 || this.mCarType == 173)) {
                    sendCarSetCmd((byte) 1, (byte) i32);
                } else {
                    sendCarSetCmd((byte) 3, (byte) i32);
                }
                break;
            case R.id.BtnPrevMainVol /* -1609956755 */:
                int i33 = m_stBasicInfo.iMainVol + 1;
                if (i33 > 1) {
                    i33 = 0;
                }
                sendCarAmpCmd((byte) 2, (byte) i33);
                break;
            case R.id.BtnPrevMiddleVol /* -1609956754 */:
                int i34 = m_stBasicInfo.iMiddleVol - 1;
                if (this.bCarAmpType) {
                    if (i34 < 1) {
                        i8 = 1;
                    } else {
                        i8 = i34;
                    }
                } else if (i34 >= 5) {
                    i8 = i34;
                }
                sendCarAmpCmd((byte) 7, (byte) i8);
                break;
            case R.id.BtnPrevSecurityReLocking /* -1609956725 */:
                int i35 = m_stBasicInfo.iSecurityReLocking - 1;
                if (i35 < 0) {
                    i35 = 0;
                }
                sendCarSetCmd((byte) 7, (byte) i35);
                break;
            case R.id.BtnPrevTrebleVol /* -1609956716 */:
                int i36 = m_stBasicInfo.iTrebleVol - 1;
                if (this.bCarAmpType) {
                    if (i36 < 1) {
                        i8 = 1;
                    } else {
                        i8 = i36;
                    }
                } else if (i36 >= 5) {
                    i8 = i36;
                }
                sendCarAmpCmd((byte) 6, (byte) i8);
                break;
            case R.id.BtnPrevTurnVolume /* -1609956714 */:
                int i37 = m_stBasicInfo.iTurnSoundVolume - 1;
                if (i37 < 0) {
                    i37 = 0;
                }
                sendCarSetCmd((byte) 32, (byte) i37);
                break;
            case R.id.BtnPrevVibration /* -1609956711 */:
                int i38 = m_stBasicInfo.iVibration - 1;
                if (i38 < 0) {
                    i38 = 0;
                }
                sendCarSetCmd((byte) 22, (byte) i38);
                break;
            case R.id.BtnPrevWarning /* -1609956709 */:
                int i39 = m_stBasicInfo.iWarning - 1;
                if (i39 < 0) {
                    i39 = 0;
                }
                sendCarSetCmd((byte) 23, (byte) i39);
                break;
            case R.id.BtnResetAmplifier /* -1609956368 */:
                sendCarAmpCmd((byte) 8, (byte) -86);
                break;
            case R.id.BtnResetConsumptionInfo /* -1609956367 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 2, 1, 0});
                break;
        }
    }

    public void sendCarSetCmd(byte byCmd, byte bydata) {
        Log.i(TAG, "sendCarSetCmd byCmd = " + ((int) byCmd) + ", bydata = " + ((int) bydata));
        SendCmdLstToCanbus(new byte[]{-58, 3, byCmd, bydata, 0});
    }

    public void sendCarAmpCmd(byte byCmd, byte bydata) {
        Log.i(TAG, "sendCarAmpCmd byCmd = " + ((int) byCmd) + ", bydata = " + ((int) bydata));
        SendCmdLstToCanbus(new byte[]{-124, 2, byCmd, bydata});
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                this.mApp.getEvtService().sendCanbusData(bArr2);
            } else {
                this.mApp.getEvtService().sendCanbusData(bArr);
            }
            Log.i(TAG, "SendCmdLstToCanbus " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentXPClioSet.TAG, "onReceive: " + action);
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentXPClioSet.this.mhandler.sendMessage(FragmentXPClioSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 173 || this.mCarType == 172)) {
            m_stBasicInfo = KoleosXpCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = RenaultXpCan.GetstBasicInfo();
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String string;
        String string2;
        String str3;
        String string3;
        String string4;
        String str4;
        String str5;
        String str6;
        String string5;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        byte b = m_stBasicInfo.byFuelUnitSet;
        if (b == 3) {
            str = "MGP(UK)";
        } else if (b == 2) {
            str = "MPG(US)";
        } else {
            str = b == 1 ? "KM/L" : "L/100KM";
        }
        WgtSetText(R.id.TvOilConsumptionUnit, str);
        int i = m_stBasicInfo.iAverageFuel;
        WgtSetText(R.id.TvAveragefuel, i == 65535 ? "--" : String.format("%.1f ", Float.valueOf(i * 0.1f)) + str);
        int i2 = m_stBasicInfo.iConsumption;
        if (i2 == 65535) {
            str2 = "--";
        } else {
            str2 = b >= 2 ? String.format("%.1f", Float.valueOf(i2 * 0.1f)) + " Gal" : String.format("%.1f", Float.valueOf(i2 * 0.1f)) + " L";
        }
        WgtSetText(R.id.TvConsumption, str2);
        String str12 = m_stBasicInfo.iMileageUnit == 1 ? "MILE" : "KM";
        WgtSetText(R.id.TvDistanceUnit, str12);
        int i3 = m_stBasicInfo.iDistance;
        WgtSetText(R.id.TvMile, i3 == 16777215 ? "--" : String.format("%.1f ", Float.valueOf(i3 * 0.1f)) + str12);
        int i4 = m_stBasicInfo.iTripInfo1AverageSpeed;
        WgtSetText(R.id.TvAverageSpeed, i4 != 65535 ? String.format("%.1f ", Float.valueOf(i4 * 0.1f)) + "KM/H" : "--");
        if (m_stBasicInfo.bParkAssist) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvParkAssist, string);
        switch (m_stBasicInfo.byLanSet) {
            case 0:
                string = "English";
                break;
            case 1:
                string = "Francais";
                break;
            case 2:
                string = "Espanol";
                break;
            case 3:
                string = "Pyccknn";
                break;
            case 4:
                string = "Turkce";
                break;
            case 5:
                string = "Portugues";
                break;
            case 6:
                string = "Italiano";
                break;
            case 7:
                string = "Deutsch";
                break;
        }
        WgtSetText(R.id.TvLanguage, string);
        if (m_stBasicInfo.bRABStatus) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRAB, string2);
        String str13 = "30s";
        String str14 = "OFF";
        if (m_stBasicInfo.iInteriorLight == 1) {
            str3 = "10s";
        } else if (m_stBasicInfo.iInteriorLight == 2) {
            str3 = "20s";
        } else {
            str3 = m_stBasicInfo.iInteriorLight == 3 ? "30s" : "OFF";
        }
        WgtSetText(R.id.TvInteriorLight, str3);
        WgtSetText(R.id.TvDefogger, m_stBasicInfo.bDefogger ? "Continuously" : "15 Minutes");
        if (m_stBasicInfo.bOneTouchLaneChanger) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvOneTouchLaneChanger, string3);
        if (m_stBasicInfo.bHazardWarningFlasher) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHazardWarningFlasher, string4);
        if (m_stBasicInfo.iSecurityReLocking == 1) {
            str13 = "20s";
        } else if (m_stBasicInfo.iSecurityReLocking != 2) {
            if (m_stBasicInfo.iSecurityReLocking == 3) {
                str13 = "40s";
            } else if (m_stBasicInfo.iSecurityReLocking == 4) {
                str13 = "50s";
            } else {
                str13 = m_stBasicInfo.iSecurityReLocking == 5 ? "60s" : "OFF";
            }
        }
        WgtSetText(R.id.TvSecurityReLocking, str13);
        if (m_stBasicInfo.iAutoDoorLock == 1) {
            str4 = "Vehicle Speed";
        } else {
            str4 = m_stBasicInfo.iAutoDoorLock == 2 ? "Shift into or out of PARK" : "OFF";
        }
        WgtSetText(R.id.TvAutoDoorLock, str4);
        if (m_stBasicInfo.iAutoDoorUnlock == 1) {
            str14 = "Shift into or out of PARK";
        } else if (m_stBasicInfo.iAutoDoorUnlock == 2) {
            str14 = "Ignition off";
        } else if (m_stBasicInfo.iAutoDoorUnlock == 3) {
            str14 = "Driver door open";
        }
        WgtSetText(R.id.TvAutoDoorUnlock, str14);
        if (m_stBasicInfo.bSteeringWheelType) {
            str5 = getString(R.string.lbl_type) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else {
            str5 = getString(R.string.lbl_type) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        }
        WgtSetText(R.id.TvSteeringWheelType, str5);
        if (this.bCarAmpType) {
            str6 = getString(R.string.lbl_type) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else {
            str6 = getString(R.string.lbl_type) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        }
        WgtSetText(R.id.TvCarAmpType, str6);
        if (m_stBasicInfo.byAMPPwrOnoff == 1) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAMPPwrOnoff, string5);
        WgtSetText(R.id.TvMainVol, m_stBasicInfo.iMainVol + "");
        if (m_stBasicInfo.iFADVol < 10) {
            str7 = "F" + (10 - m_stBasicInfo.iFADVol);
        } else if (m_stBasicInfo.iFADVol > 10) {
            str7 = "R" + (m_stBasicInfo.iFADVol - 10);
        } else {
            str7 = "" + (10 - m_stBasicInfo.iFADVol);
        }
        WgtSetText(R.id.TvFADVol, str7);
        if (m_stBasicInfo.iBALVol < 10) {
            str8 = "L" + (10 - m_stBasicInfo.iBALVol);
        } else if (m_stBasicInfo.iFADVol > 10) {
            str8 = "R" + (m_stBasicInfo.iBALVol - 10);
        } else {
            str8 = "" + (10 - m_stBasicInfo.iBALVol);
        }
        WgtSetText(R.id.TvBALVol, str8);
        if (m_stBasicInfo.iBassVol < 10) {
            str9 = "" + (m_stBasicInfo.iBassVol - 10);
        } else if (m_stBasicInfo.iBassVol > 10) {
            str9 = "+" + (m_stBasicInfo.iBassVol - 10);
        } else {
            str9 = "" + (10 - m_stBasicInfo.iBassVol);
        }
        WgtSetText(R.id.TvBassVol, str9);
        if (m_stBasicInfo.iTrebleVol < 10) {
            str10 = "" + (m_stBasicInfo.iTrebleVol - 10);
        } else if (m_stBasicInfo.iTrebleVol > 10) {
            str10 = "+" + (m_stBasicInfo.iTrebleVol - 10);
        } else {
            str10 = "" + (10 - m_stBasicInfo.iTrebleVol);
        }
        WgtSetText(R.id.TvTrebleVol, str10);
        if (m_stBasicInfo.iMiddleVol < 10) {
            str11 = "" + (m_stBasicInfo.iMiddleVol - 10);
        } else if (m_stBasicInfo.iMiddleVol > 10) {
            str11 = "+" + (m_stBasicInfo.iMiddleVol - 10);
        } else {
            str11 = "" + (10 - m_stBasicInfo.iMiddleVol);
        }
        WgtSetText(R.id.TvMiddleVol, str11);
    }

    public void OnRefreshKoleosCarSetInofo() {
        String string;
        String str;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String str2;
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
        Log.i(TAG, "OnRefreshKoleosCarSetInofo()");
        int i = m_stBasicInfo.iAverageFuel;
        WgtSetText(R.id.TvAveragefuel, i == 65535 ? "--" : String.format("%.1f L/100KM", Float.valueOf(i * 0.1f)));
        int i2 = m_stBasicInfo.iDistance;
        WgtSetText(R.id.TvMile, i2 == 16777215 ? "--" : String.format("%.1f KM", Float.valueOf(i2 * 0.1f)));
        int i3 = m_stBasicInfo.iTripInfo1AverageSpeed;
        WgtSetText(R.id.TvAverageSpeed, i3 != 65535 ? String.format("%.1f ", Float.valueOf(i3 * 0.1f)) + "KM/H" : "--");
        if (m_stBasicInfo.bParkAssist) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvParkAssist, string);
        switch (m_stBasicInfo.byLanSet) {
            case 0:
                string = "English";
                break;
            case 1:
                string = "Francais";
                break;
            case 2:
                string = "Espanol";
                break;
            case 3:
                string = "Pyccknn";
                break;
            case 4:
                string = "Turkce";
                break;
            case 5:
                string = "Portugues";
                break;
            case 6:
                string = "Italiano";
                break;
            case 7:
                string = "Deutsch";
                break;
            case 8:
                string = "Arabic";
                break;
            case 9:
                string = "Bulgarian";
                break;
            case 10:
                string = "Cesky";
                break;
            case 11:
                string = "Suomi";
                break;
            case 12:
                string = "Greek";
                break;
            case 13:
                string = "Japanese";
                break;
            case 14:
                string = "Korean";
                break;
            case 15:
                string = "Norsk";
                break;
            case 16:
                string = "Romana";
                break;
            case 17:
                string = "Slovencina";
                break;
            case 18:
                string = "Slovenscina";
                break;
            case 19:
                string = "Ukrainian";
                break;
            case 20:
                string = "Hebrew";
                break;
        }
        WgtSetText(R.id.TvLanguage, string);
        String str3 = "High";
        if (m_stBasicInfo.iTurnSoundVolume == 1) {
            str = "Middle";
        } else {
            str = m_stBasicInfo.iTurnSoundVolume == 2 ? "High" : "Low";
        }
        WgtSetText(R.id.TvTurnVolume, str);
        if (m_stBasicInfo.bAutoDoorLockDriving) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoDoorLockDriving, string2);
        if (m_stBasicInfo.bHandsFreeKeyFunctions) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHandsFreeKey, string3);
        if (m_stBasicInfo.bApproachUnlocking_WalkAwayLocking) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoUnlockeLocke, string4);
        if (m_stBasicInfo.bSilentMode) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSilentMode, string5);
        if (m_stBasicInfo.bAutoRelock) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoRelock, string6);
        if (m_stBasicInfo.iVibration == 1) {
            str3 = "Middle";
        } else if (m_stBasicInfo.iVibration != 2) {
            str3 = "Low";
        }
        WgtSetText(R.id.TvVibration, str3);
        if (m_stBasicInfo.iWarning == 1) {
            str2 = "Standard";
        } else {
            str2 = m_stBasicInfo.iWarning == 2 ? "Late" : "Early";
        }
        WgtSetText(R.id.TvWarning, str2);
        if (m_stBasicInfo.bActiveBraking) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvActiveBraking, string7);
        if (m_stBasicInfo.bFollowingDistanceWarning) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFolloweDistance, string8);
        if (m_stBasicInfo.bTrafficSigns) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTrafficSigns, string9);
        if (m_stBasicInfo.bOverspeedSoundAlert) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvOverspeedAlert, string10);
        if (m_stBasicInfo.bRiskAreaDisplay) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRiskAreaDisplay, string11);
        if (m_stBasicInfo.bRiskAreaSoundAlert) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRiskAreaSoundAlert, string12);
        if (m_stBasicInfo.bRearWiperReverseGear) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearWiperGear, string13);
        if (m_stBasicInfo.bAutoFrontWiper) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoFrontWiper, string14);
        if (m_stBasicInfo.bFront_RearWiperDrop) {
            string15 = getString(R.string.lb_on);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFRWiperDrop, string15);
        if (m_stBasicInfo.bExternalWelcome) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvExternalWelcome, string16);
        if (m_stBasicInfo.bAutoMirrorsUnfolding) {
            string17 = getString(R.string.lb_on);
        } else {
            string17 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoMirrors, string17);
        if (m_stBasicInfo.bInternalWelcome) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvInternalWelcome, string18);
        if (m_stBasicInfo.bAutoCabinLight) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoCabinLight, string19);
        if (m_stBasicInfo.bRearParkingSensors) {
            string20 = getString(R.string.lb_on);
        } else {
            string20 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearSensors, string20);
        if (m_stBasicInfo.bFrontParkingSensors) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontSensors, string21);
        if (m_stBasicInfo.iTirePressureStatus == 1) {
            string22 = getString(R.string.lbl_display);
        } else {
            string22 = getString(R.string.lbl_no_display);
        }
        WgtSetText(R.id.TvTyrePressure, string22);
    }
}
