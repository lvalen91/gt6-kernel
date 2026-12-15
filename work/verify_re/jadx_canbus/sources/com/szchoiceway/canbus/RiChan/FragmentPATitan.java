package com.szchoiceway.canbus.RiChan;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentPATitan extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentPATitan";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentPATitan.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentPATitan.this.GetstBasicInfo();
            FragmentPATitan.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mHandler.removeCallbacksAndMessages(null);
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.FragmentPATitan.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentPATitan.TAG, "Thread run");
                    FragmentPATitan.this.SendCmdLstToCanbus(new byte[]{-112, 2, -109, 0});
                    FragmentPATitan.this.mHandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_titan_set_pa, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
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
        int[] iArr = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField, R.id.btnPrevRightCamera, R.id.btnNextRightCamera, R.id.btnPrevFrontCamera, R.id.btnNextFrontCamera, R.id.btnPrevRightSignal, R.id.btnNextRightSignal, R.id.btnPrevFrontViewD, R.id.btnNextFrontViewD, R.id.btnPrevFrontCameraRadar, R.id.btnNextFrontCameraRadar, R.id.btnPrevSpeedAutoExit, R.id.btnNextSpeedAutoExit, R.id.btnPrevFrontViewAutoExit, R.id.btnNextFrontViewAutoExit, R.id.BtnPrev_MicSelect, R.id.BtnNext_MicSelect, R.id.BtnNext_GyroCalibration, R.id.BtnPrev_LaneDeparture, R.id.BtnNext_LaneDeparture, R.id.BtnPrev_BlindSpot, R.id.BtnNext_BlindSpot, R.id.BtnPrev_MoveObject, R.id.BtnNext_MoveObject, R.id.BtnPrev_DoorUnlockLightAutoOpen, R.id.BtnNext_DoorUnlockLightAutoOpen, R.id.BtnPrev_AutoLightSensitivity, R.id.BtnNext_AutoLightSensitivity, R.id.BtnPrev_CarSpeedLinkWiper, R.id.BtnNext_CarSpeedLinkWiper, R.id.BtnPrev_AutoLightsOffTime, R.id.BtnNext_AutoLightsOffTime, R.id.BtnPrev_SmartKeyUnlock, R.id.BtnNext_SmartKeyUnlock, R.id.BtnPrev_DriverSeatAutoRetreats, R.id.BtnNext_DriverSeatAutoRetreats, R.id.BtnPrev_SelectDoorUnlock, R.id.BtnNext_SelectDoorUnlock, R.id.BtnPrev_RadarSonar, R.id.BtnNext_RadarSonar, R.id.BtnPrev_CornerSonar, R.id.BtnNext_CornerSonar, R.id.BtnPrev_CenterSonar, R.id.BtnNext_CenterSonar, R.id.BtnNext_Alldefault};
        for (int i = 0; i < 62; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_Alldefault /* -1609957165 */:
                setCarAmpCmd(90, 1);
                break;
            case R.id.BtnNext_AutoLightSensitivity /* -1609957150 */:
                int i = m_stBasicInfo.iAutoLightSensor + 1;
                setCarAmpCmd(85, i <= 3 ? i : 3);
                break;
            case R.id.BtnNext_AutoLightsOffTime /* -1609957149 */:
                int i2 = m_stBasicInfo.iAutoLightOffTimeSet + 1;
                setCarAmpCmd(87, i2 <= 7 ? i2 : 7);
                break;
            case R.id.BtnNext_BlindSpot /* -1609957114 */:
            case R.id.BtnPrev_BlindSpot /* -1609956643 */:
                setCarAmpCmd(83, 1);
                break;
            case R.id.BtnNext_CarSpeedLinkWiper /* -1609957108 */:
            case R.id.BtnPrev_CarSpeedLinkWiper /* -1609956637 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bCarSpeedLinkWiper = !stbasicinfo.bCarSpeedLinkWiper;
                setCarAmpCmd(86, m_stBasicInfo.bCarSpeedLinkWiper ? 1 : 0);
                break;
            case R.id.BtnNext_CenterSonar /* -1609957106 */:
                int i3 = m_stBasicInfo.iCenterSonarSensitivity + 1;
                setCarAmpCmd(EventUtils.CARTYPE_VW_CC_LO, i3 <= 3 ? i3 : 3);
                break;
            case R.id.BtnNext_CornerSonar /* -1609957100 */:
                int i4 = m_stBasicInfo.iCornerSonarSensitivity + 1;
                setCarAmpCmd(EventUtils.CARTYPE_MAGOTAN_MANUAL_AIR, i4 <= 3 ? i4 : 3);
                break;
            case R.id.BtnNext_DoorUnlockLightAutoOpen /* -1609957091 */:
            case R.id.BtnPrev_DoorUnlockLightAutoOpen /* -1609956621 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bDoorUnLockLightsAutoOpen = !stbasicinfo2.bDoorUnLockLightsAutoOpen;
                setCarAmpCmd(84, m_stBasicInfo.bDoorUnLockLightsAutoOpen ? 1 : 0);
                break;
            case R.id.BtnNext_DriverSeatAutoRetreats /* -1609957088 */:
            case R.id.BtnPrev_DriverSeatAutoRetreats /* -1609956618 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bDriverSeatAutoRetreats = !stbasicinfo3.bDriverSeatAutoRetreats;
                setCarAmpCmd(89, m_stBasicInfo.bDriverSeatAutoRetreats ? 1 : 0);
                break;
            case R.id.BtnNext_GyroCalibration /* -1609957059 */:
                SendCmdLstToCanbus(new byte[]{-35, 2, 2, 0});
                break;
            case R.id.BtnNext_LaneDeparture /* -1609957046 */:
            case R.id.BtnPrev_LaneDeparture /* -1609956580 */:
                setCarAmpCmd(82, 1);
                break;
            case R.id.BtnNext_MicSelect /* -1609957023 */:
            case R.id.BtnPrev_MicSelect /* -1609956557 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bMicSelect = !stbasicinfo4.bMicSelect;
                SendCmdLstToCanbus(new byte[]{-35, 2, 1, m_stBasicInfo.bMicSelect ? (byte) 1 : (byte) 0});
                break;
            case R.id.BtnNext_MoveObject /* -1609957021 */:
            case R.id.BtnPrev_MoveObject /* -1609956555 */:
                setCarAmpCmd(81, 1);
                break;
            case R.id.BtnNext_RadarSonar /* -1609957002 */:
            case R.id.BtnPrev_RadarSonar /* -1609956536 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bRadarSonar = !stbasicinfo5.bRadarSonar;
                setCarAmpCmd(129, m_stBasicInfo.bRadarSonar ? 1 : 0);
                break;
            case R.id.BtnNext_SelectDoorUnlock /* -1609956976 */:
            case R.id.BtnPrev_SelectDoorUnlock /* -1609956510 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bselectiveDoorUnlock = !stbasicinfo6.bselectiveDoorUnlock;
                setCarAmpCmd(128, m_stBasicInfo.bselectiveDoorUnlock ? 1 : 0);
                break;
            case R.id.BtnNext_SmartKeyUnlock /* -1609956972 */:
            case R.id.BtnPrev_SmartKeyUnlock /* -1609956506 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bSmartKeyUnlock = !stbasicinfo7.bSmartKeyUnlock;
                setCarAmpCmd(88, m_stBasicInfo.bSmartKeyUnlock ? 1 : 0);
                break;
            case R.id.BtnPrev_AutoLightSensitivity /* -1609956679 */:
                int i5 = m_stBasicInfo.iAutoLightSensor - 1;
                setCarAmpCmd(85, i5 >= 0 ? i5 : 0);
                break;
            case R.id.BtnPrev_AutoLightsOffTime /* -1609956678 */:
                int i6 = m_stBasicInfo.iAutoLightOffTimeSet - 1;
                setCarAmpCmd(87, i6 >= 0 ? i6 : 0);
                break;
            case R.id.BtnPrev_CenterSonar /* -1609956635 */:
                int i7 = m_stBasicInfo.iCornerSonarSensitivity - 1;
                setCarAmpCmd(EventUtils.CARTYPE_VW_CC_LO, i7 >= 0 ? i7 : 0);
                break;
            case R.id.BtnPrev_CornerSonar /* -1609956629 */:
                int i8 = m_stBasicInfo.iCornerSonarSensitivity - 1;
                setCarAmpCmd(EventUtils.CARTYPE_MAGOTAN_MANUAL_AIR, i8 >= 0 ? i8 : 0);
                break;
            case R.id.btnChangeNextBass /* -1609954944 */:
                setCarAmpCmd(34, 33);
                break;
            case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                setCarAmpCmd(39, 1);
                break;
            case R.id.btnChangeNextDriversSoundField /* -1609954941 */:
                setCarAmpCmd(41, 1);
                break;
            case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                setCarAmpCmd(37, 33);
                break;
            case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                setCarAmpCmd(36, 33);
                break;
            case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                setCarAmpCmd(38, 33);
                break;
            case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                setCarAmpCmd(40, 33);
                break;
            case R.id.btnChangeNextTreble /* -1609954930 */:
                setCarAmpCmd(35, 33);
                break;
            case R.id.btnChangeNextVolume /* -1609954929 */:
                setCarAmpCmd(33, 33);
                break;
            case R.id.btnChangePrevBass /* -1609954889 */:
                setCarAmpCmd(34, 49);
                break;
            case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                setCarAmpCmd(39, 0);
                break;
            case R.id.btnChangePrevDriversSoundField /* -1609954886 */:
                setCarAmpCmd(41, 0);
                break;
            case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                setCarAmpCmd(37, 49);
                break;
            case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                setCarAmpCmd(36, 49);
                break;
            case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                setCarAmpCmd(38, 49);
                break;
            case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                setCarAmpCmd(40, 49);
                break;
            case R.id.btnChangePrevTreble /* -1609954875 */:
                setCarAmpCmd(35, 49);
                break;
            case R.id.btnChangePrevVolume /* -1609954874 */:
                setCarAmpCmd(33, 49);
                break;
            case R.id.btnNextFrontCamera /* -1609954674 */:
            case R.id.btnPrevFrontCamera /* -1609954583 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bFrontCamera = !stbasicinfo8.bFrontCamera;
                setCarAvmCmd(2, m_stBasicInfo.bFrontCamera ? 1 : 0);
                break;
            case R.id.btnNextFrontCameraRadar /* -1609954673 */:
            case R.id.btnPrevFrontCameraRadar /* -1609954582 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bFCameraFRadar = !stbasicinfo9.bFCameraFRadar;
                setCarAvmCmd(5, m_stBasicInfo.bFCameraFRadar ? 1 : 0);
                break;
            case R.id.btnNextFrontViewAutoExit /* -1609954671 */:
            case R.id.btnPrevFrontViewAutoExit /* -1609954580 */:
                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                stbasicinfo10.bFCameraAutoExitView15 = !stbasicinfo10.bFCameraAutoExitView15;
                setCarAvmCmd(7, m_stBasicInfo.bFCameraAutoExitView15 ? 1 : 0);
                break;
            case R.id.btnNextFrontViewD /* -1609954670 */:
            case R.id.btnPrevFrontViewD /* -1609954579 */:
                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                stbasicinfo11.bFCameraAndD = !stbasicinfo11.bFCameraAndD;
                setCarAvmCmd(4, m_stBasicInfo.bFCameraAndD ? 1 : 0);
                break;
            case R.id.btnNextRightCamera /* -1609954659 */:
            case R.id.btnPrevRightCamera /* -1609954568 */:
                stBasicInfo stbasicinfo12 = m_stBasicInfo;
                stbasicinfo12.bRightCamera = !stbasicinfo12.bRightCamera;
                setCarAvmCmd(1, m_stBasicInfo.bRightCamera ? 1 : 0);
                break;
            case R.id.btnNextRightSignal /* -1609954658 */:
            case R.id.btnPrevRightSignal /* -1609954567 */:
                stBasicInfo stbasicinfo13 = m_stBasicInfo;
                stbasicinfo13.bRCameraTurnSignal = !stbasicinfo13.bRCameraTurnSignal;
                setCarAvmCmd(3, m_stBasicInfo.bRCameraTurnSignal ? 1 : 0);
                break;
            case R.id.btnNextSpeedAutoExit /* -1609954655 */:
            case R.id.btnPrevSpeedAutoExit /* -1609954564 */:
                stBasicInfo stbasicinfo14 = m_stBasicInfo;
                stbasicinfo14.bFCameraAutoExitSpeed20 = !stbasicinfo14.bFCameraAutoExitSpeed20;
                setCarAvmCmd(6, m_stBasicInfo.bFCameraAutoExitSpeed20 ? 1 : 0);
                break;
        }
    }

    public void setCarAmpCmd(int cmd, int data) {
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, (byte) cmd, (byte) data});
    }

    public void setCarAvmCmd(int cmd, int data) {
        SendCmdLstToCanbus(new byte[]{-34, 2, (byte) cmd, (byte) data});
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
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
        String str;
        String string16;
        String string17;
        String string18;
        String string19;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        WgtSetText(R.id.tvVolume, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bVOLUME)));
        WgtSetText(R.id.tvBass, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bBASS)));
        WgtSetText(R.id.tvTreble, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bTREBLE)));
        WgtSetText(R.id.tvSoundFieldLR, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bBAL)));
        WgtSetText(R.id.tvSoundFieldFR, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bFAD)));
        WgtSetText(R.id.tvSpeedLink, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bSpeedCompensatedVolume)));
        if (m_stBasicInfo.bBOSECenterpoint) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.tvBoseCenterpoint, string);
        WgtSetText(R.id.tvSurroundVolume, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.bSurroundVolume)));
        if (m_stBasicInfo.bDriverSeatSoundField) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.tvDriversSoundField, string2);
        if (m_stBasicInfo.bRightCamera) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRightCamera, string3);
        if (m_stBasicInfo.bFrontCamera) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontCamera, string4);
        if (m_stBasicInfo.bRCameraTurnSignal) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRightSignal, string5);
        if (m_stBasicInfo.bFCameraAndD) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontViewD, string6);
        if (m_stBasicInfo.bFCameraFRadar) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontCameraRadar, string7);
        if (m_stBasicInfo.bFCameraAutoExitSpeed20) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSpeedAutoExit, string8);
        if (m_stBasicInfo.bFCameraAutoExitView15) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontViewAutoExit, string9);
        if (m_stBasicInfo.bMicSelect) {
            string10 = getString(R.string.lbl_mic_out);
        } else {
            string10 = getString(R.string.lbl_mic_in);
        }
        WgtSetText(R.id.TvMicSelect, string10);
        if (m_stBasicInfo.bLaneDeptDetion) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLaneDeparture, string11);
        if (m_stBasicInfo.bBlindSpotDetion) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvBlindSpot, string12);
        if (m_stBasicInfo.bMoveObjectDetion) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMoveObject, string13);
        if (m_stBasicInfo.bDoorUnLockLightsAutoOpen) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDoorUnlockLightAutoOpen, string14);
        WgtSetText(R.id.TvAutoLightSensitivity, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.iAutoLightSensor + 1)));
        if (m_stBasicInfo.bCarSpeedLinkWiper) {
            string15 = getString(R.string.lb_on);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCarSpeedLinkWiper, string15);
        if (m_stBasicInfo.iAutoLightOffTimeSet == 1) {
            str = "30 s";
        } else if (m_stBasicInfo.iAutoLightOffTimeSet == 2) {
            str = "45 s";
        } else if (m_stBasicInfo.iAutoLightOffTimeSet == 3) {
            str = "60 s";
        } else if (m_stBasicInfo.iAutoLightOffTimeSet == 4) {
            str = "90 s";
        } else if (m_stBasicInfo.iAutoLightOffTimeSet == 5) {
            str = "120 s";
        } else if (m_stBasicInfo.iAutoLightOffTimeSet == 6) {
            str = "150 s";
        } else {
            str = m_stBasicInfo.iAutoLightOffTimeSet == 7 ? "180 s" : "0 s";
        }
        WgtSetText(R.id.TvAutoLightsOffTime, str);
        if (m_stBasicInfo.bSmartKeyUnlock) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSmartKeyUnlock, string16);
        if (m_stBasicInfo.bDriverSeatAutoRetreats) {
            string17 = getString(R.string.lb_on);
        } else {
            string17 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDriverSeatAutoRetreats, string17);
        if (m_stBasicInfo.bselectiveDoorUnlock) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSelectDoorUnlock, string18);
        if (m_stBasicInfo.bRadarSonar) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRadarSonar, string19);
        WgtSetText(R.id.TvCornerSonar, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.iCornerSonarSensitivity)));
        WgtSetText(R.id.TvCenterSonar, String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.iCenterSonarSensitivity)));
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        if (getContext() != null) {
            getContext().registerReceiver(this.mModule, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModule);
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentPATitan.TAG, "****action**** = " + action);
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentPATitan.this.mHandler.sendMessage(FragmentPATitan.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = PARichanCan.GetstBasicInfo();
    }
}
