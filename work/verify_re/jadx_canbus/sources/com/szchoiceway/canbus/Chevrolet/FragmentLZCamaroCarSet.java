package com.szchoiceway.canbus.Chevrolet;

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
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLZCamaroCarSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLZCamaroCarSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Chevrolet.FragmentLZCamaroCarSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLZCamaroCarSet.this.GetCarSetInfo();
            FragmentLZCamaroCarSet.this.OnRefreshCarSetInofo();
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chevrolet.FragmentLZCamaroCarSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLZCamaroCarSet.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
        sendQToCan((byte) 54, (byte) 0);
        sendQToCan((byte) 53, (byte) 0);
        sendQToCan((byte) 56, (byte) 0);
        sendQToCan((byte) 55, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_camaro_car_set, (ViewGroup) null);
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
        int[] iArr = {R.id.BtnPrev_AutoModeAir, R.id.BtnNext_AutoModeAir, R.id.BtnPrev_AirQualitySensor, R.id.BtnNext_AirQualitySensor, R.id.BtnPrev_AiStartMode, R.id.BtnNext_AiStartMode, R.id.BtnPrev_AutoFrontDefog, R.id.BtnNext_AutoFrontDefog, R.id.BtnPrev_AutoRearDefog, R.id.BtnNext_AutoRearDefog, R.id.BtnPrev_AirZoneTemp, R.id.BtnNext_AirZoneTemp, R.id.BtnPrev_StartAutoSeatHot, R.id.BtnNext_StartAutoSeatHot, R.id.BtnPrev_FindLights, R.id.BtnNext_FindLights, R.id.BtnPrev_LockHeadlightDelay, R.id.BtnNext_LockHeadlightDelay, R.id.BtnPrev_AutoLockOpenDoor, R.id.BtnNext_AutoLockOpenDoor, R.id.BtnPrev_AutoParkingUnlock, R.id.BtnNext_AutoParkingUnlock, R.id.BtnPrev_AutoLockAtStart, R.id.BtnNext_AutoLockAtStart, R.id.BtnPrev_LockoutDelay, R.id.BtnNext_LockoutDelay, R.id.BtnPrev_UnlockLightFeedback, R.id.BtnNext_UnlockLightFeedback, R.id.BtnPrev_DoorLightsHorn, R.id.BtnNext_DoorLightsHorn, R.id.BtnPrev_RemoteUnlockSet, R.id.BtnNext_RemoteUnlockSet, R.id.BtnPrev_AssistRadar, R.id.BtnNext_AssistRadar, R.id.BtnPrev_ReversingWipe, R.id.BtnNext_ReversingWipe, R.id.BtnPrev_CarWindow, R.id.BtnNext_CarWindow, R.id.BtnPrev_PassiveDoorUnlock, R.id.BtnNext_PassiveDoorUnlock, R.id.BtnPrev_LeftVehicleAlert, R.id.BtnNext_LeftVehicleAlert, R.id.BtnPrev_Language, R.id.BtnNext_Language, R.id.BtnNext_Factory};
        for (int i = 0; i < 45; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_AiStartMode /* -1609957169 */:
                int i = m_stBasicInfo.iAiStartModeSet + 1;
                sendSetToCan(38, i <= 2 ? i : 2);
                break;
            case R.id.BtnNext_AirQualitySensor /* -1609957168 */:
                int i2 = m_stBasicInfo.iAirQualitySensor + 1;
                sendSetToCan(33, i2 <= 2 ? i2 : 2);
                break;
            case R.id.BtnNext_AirZoneTemp /* -1609957167 */:
                int i3 = m_stBasicInfo.iAirZoneTemp + 1;
                sendSetToCan(34, i3 <= 2 ? i3 : 2);
                break;
            case R.id.BtnNext_AssistRadar /* -1609957155 */:
            case R.id.BtnPrev_AssistRadar /* -1609956684 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bBackCarAssistRadar = !stbasicinfo.bBackCarAssistRadar;
                sendSetToCan(26, m_stBasicInfo.bBackCarAssistRadar ? 1 : 0);
                break;
            case R.id.BtnNext_AutoFrontDefog /* -1609957153 */:
            case R.id.BtnPrev_AutoFrontDefog /* -1609956682 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bAutoDefogFrontWindow = !stbasicinfo2.bAutoDefogFrontWindow;
                sendSetToCan(36, m_stBasicInfo.bAutoDefogFrontWindow ? 1 : 0);
                break;
            case R.id.BtnNext_AutoLockAtStart /* -1609957147 */:
            case R.id.BtnPrev_AutoLockAtStart /* -1609956676 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bAutoLockAtStart = !stbasicinfo3.bAutoLockAtStart;
                sendSetToCan(3, m_stBasicInfo.bAutoLockAtStart ? 1 : 0);
                break;
            case R.id.BtnNext_AutoLockOpenDoor /* -1609957145 */:
            case R.id.BtnPrev_AutoLockOpenDoor /* -1609956674 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bPreventAutoLockOpenDoor = !stbasicinfo4.bPreventAutoLockOpenDoor;
                sendSetToCan(2, m_stBasicInfo.bPreventAutoLockOpenDoor ? 1 : 0);
                break;
            case R.id.BtnNext_AutoModeAir /* -1609957142 */:
                int i4 = m_stBasicInfo.iAutoModeAirSet + 1;
                sendSetToCan(32, i4 <= 2 ? i4 : 2);
                break;
            case R.id.BtnNext_AutoParkingUnlock /* -1609957141 */:
                int i5 = m_stBasicInfo.iAutoParkingUnlock + 1;
                sendSetToCan(4, i5 <= 2 ? i5 : 2);
                break;
            case R.id.BtnNext_AutoRearDefog /* -1609957140 */:
            case R.id.BtnPrev_AutoRearDefog /* -1609956669 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bAutoDefogRearWindow = !stbasicinfo5.bAutoDefogRearWindow;
                sendSetToCan(35, m_stBasicInfo.bAutoDefogRearWindow ? 1 : 0);
                break;
            case R.id.BtnNext_CarWindow /* -1609957107 */:
            case R.id.BtnPrev_CarWindow /* -1609956636 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bRemoteCarWindow = !stbasicinfo6.bRemoteCarWindow;
                sendSetToCan(25, m_stBasicInfo.bRemoteCarWindow ? 1 : 0);
                break;
            case R.id.BtnNext_DoorLightsHorn /* -1609957094 */:
                int i6 = m_stBasicInfo.iRemoteDoorLightsHorn + 1;
                sendSetToCan(7, i6 <= 3 ? i6 : 3);
                break;
            case R.id.BtnNext_Factory /* -1609957073 */:
                sendSetToCan(128, 1);
                break;
            case R.id.BtnNext_FindLights /* -1609957072 */:
            case R.id.BtnPrev_FindLights /* -1609956604 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bFindLightsSet = !stbasicinfo7.bFindLightsSet;
                sendSetToCan(0, m_stBasicInfo.bFindLightsSet ? 1 : 0);
                break;
            case R.id.BtnNext_Language /* -1609957040 */:
                int i7 = m_stBasicInfo.iLanguage + 1;
                sendSetToCan(27, i7 <= 3 ? i7 : 3);
                break;
            case R.id.BtnNext_LeftVehicleAlert /* -1609957034 */:
            case R.id.BtnPrev_LeftVehicleAlert /* -1609956568 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bRemoteLeftVehicleAlert = !stbasicinfo8.bRemoteLeftVehicleAlert;
                sendSetToCan(28, m_stBasicInfo.bRemoteLeftVehicleAlert ? 1 : 0);
                break;
            case R.id.BtnNext_LockHeadlightDelay /* -1609957031 */:
                int i8 = m_stBasicInfo.iLockHeadlightDelay + 1;
                sendSetToCan(1, i8 <= 3 ? i8 : 3);
                break;
            case R.id.BtnNext_LockoutDelay /* -1609957029 */:
            case R.id.BtnPrev_LockoutDelay /* -1609956563 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bLockoutDelay = !stbasicinfo9.bLockoutDelay;
                sendSetToCan(5, m_stBasicInfo.bLockoutDelay ? 1 : 0);
                break;
            case R.id.BtnNext_PassiveDoorUnlock /* -1609957015 */:
            case R.id.BtnPrev_PassiveDoorUnlock /* -1609956549 */:
                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                stbasicinfo10.bPassiveDoorUnlock = !stbasicinfo10.bPassiveDoorUnlock;
                sendSetToCan(29, m_stBasicInfo.bPassiveDoorUnlock ? 1 : 0);
                break;
            case R.id.BtnNext_RemoteUnlockSet /* -1609956985 */:
            case R.id.BtnPrev_RemoteUnlockSet /* -1609956519 */:
                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                stbasicinfo11.bRemoteUnlockSet = !stbasicinfo11.bRemoteUnlockSet;
                sendSetToCan(8, m_stBasicInfo.bRemoteUnlockSet ? 1 : 0);
                break;
            case R.id.BtnNext_ReversingWipe /* -1609956981 */:
            case R.id.BtnPrev_ReversingWipe /* -1609956515 */:
                stBasicInfo stbasicinfo12 = m_stBasicInfo;
                stbasicinfo12.bAfterReversingWipe = !stbasicinfo12.bAfterReversingWipe;
                sendSetToCan(9, m_stBasicInfo.bAfterReversingWipe ? 1 : 0);
                break;
            case R.id.BtnNext_StartAutoSeatHot /* -1609956964 */:
            case R.id.BtnPrev_StartAutoSeatHot /* -1609956498 */:
                stBasicInfo stbasicinfo13 = m_stBasicInfo;
                stbasicinfo13.bRemoteStartAutoSeatHot = !stbasicinfo13.bRemoteStartAutoSeatHot;
                sendSetToCan(37, m_stBasicInfo.bRemoteStartAutoSeatHot ? 1 : 0);
                break;
            case R.id.BtnNext_UnlockLightFeedback /* -1609956941 */:
            case R.id.BtnPrev_UnlockLightFeedback /* -1609956476 */:
                stBasicInfo stbasicinfo14 = m_stBasicInfo;
                stbasicinfo14.bRemoteUnlockLightFeedback = !stbasicinfo14.bRemoteUnlockLightFeedback;
                sendSetToCan(6, m_stBasicInfo.bRemoteUnlockLightFeedback ? 1 : 0);
                break;
            case R.id.BtnPrev_AiStartMode /* -1609956697 */:
                int i9 = m_stBasicInfo.iAiStartModeSet - 1;
                sendSetToCan(38, i9 >= 0 ? i9 : 0);
                break;
            case R.id.BtnPrev_AirQualitySensor /* -1609956696 */:
                int i10 = m_stBasicInfo.iAirQualitySensor - 1;
                sendSetToCan(33, i10 >= 0 ? i10 : 0);
                break;
            case R.id.BtnPrev_AirZoneTemp /* -1609956695 */:
                int i11 = m_stBasicInfo.iAirZoneTemp - 1;
                sendSetToCan(34, i11 >= 0 ? i11 : 0);
                break;
            case R.id.BtnPrev_AutoModeAir /* -1609956671 */:
                int i12 = m_stBasicInfo.iAutoModeAirSet - 1;
                sendSetToCan(32, i12 >= 0 ? i12 : 0);
                break;
            case R.id.BtnPrev_AutoParkingUnlock /* -1609956670 */:
                int i13 = m_stBasicInfo.iAutoParkingUnlock - 1;
                sendSetToCan(4, i13 >= 0 ? i13 : 0);
                break;
            case R.id.BtnPrev_DoorLightsHorn /* -1609956624 */:
                int i14 = m_stBasicInfo.iRemoteDoorLightsHorn - 1;
                sendSetToCan(7, i14 >= 0 ? i14 : 0);
                break;
            case R.id.BtnPrev_Language /* -1609956574 */:
                int i15 = m_stBasicInfo.iLanguage - 1;
                sendSetToCan(27, i15 >= 0 ? i15 : 0);
                break;
            case R.id.BtnPrev_LockHeadlightDelay /* -1609956565 */:
                int i16 = m_stBasicInfo.iLockHeadlightDelay - 1;
                sendSetToCan(1, i16 >= 0 ? i16 : 0);
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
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
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String str3;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bDistanceUnit) {
            str = m_stBasicInfo.iOilMile + "mil";
        } else {
            str = m_stBasicInfo.iOilMile + "km";
        }
        WgtSetText(R.id.TvOilMile, str);
        if (m_stBasicInfo.bDistanceUnit) {
            str2 = m_stBasicInfo.iTotalMile + "mil";
        } else {
            str2 = m_stBasicInfo.iTotalMile + "km";
        }
        WgtSetText(R.id.TvTotalMile, str2);
        WgtSetText(R.id.TvBatteryVoltage, String.format(Locale.CHINA, "%.1fV", Double.valueOf(((double) m_stBasicInfo.iBatteryVoltage) * 0.1d)));
        WgtSetText(R.id.TvOilPressure, m_stBasicInfo.iEngineOilPressure + "kpa");
        WgtSetText(R.id.TvOilTemp, m_stBasicInfo.iEngineOilTemp + "c");
        WgtSetText(R.id.TvWaterTemp, m_stBasicInfo.iWaterTemp + "c");
        WgtSetText(R.id.TvCoolantTemp, m_stBasicInfo.iCoolantTemp + "c");
        WgtSetShowHide(R.id.RelayAutoModeAir, m_stBasicInfo.bAutoModeAirEnable);
        WgtSetShowHide(R.id.RelayAirQualitySensor, m_stBasicInfo.bAirSensorEnable);
        WgtSetShowHide(R.id.RelayAiStartMode, m_stBasicInfo.bAiStartModeEnable);
        WgtSetShowHide(R.id.RelayAutoFrontDefog, m_stBasicInfo.bAutoDefogFrontEnable);
        WgtSetShowHide(R.id.RelayAutoRearDefog, m_stBasicInfo.bAutoDefogRearEnable);
        WgtSetShowHide(R.id.RelayAirZoneTemp, m_stBasicInfo.bAirZoneTempEnable);
        WgtSetShowHide(R.id.RelayStartAutoSeatHot, m_stBasicInfo.bRemoteStartAutoSeatHotEnable);
        WgtSetShowHide(R.id.RelayFindLights, m_stBasicInfo.bFindLightsSetEnable);
        WgtSetShowHide(R.id.RelayLockHeadlightDelay, m_stBasicInfo.bLockHeadlightDelayEnable);
        WgtSetShowHide(R.id.RelayAutoLockOpenDoor, m_stBasicInfo.bPreventAutoLockOpenDoorEnable);
        WgtSetShowHide(R.id.RelayAutoParkingUnlock, m_stBasicInfo.bAutoParkingUnlockEnable);
        WgtSetShowHide(R.id.RelayAutoLockAtStart, m_stBasicInfo.bAutoLockAtStartEnable);
        WgtSetShowHide(R.id.RelayLockoutDelay, m_stBasicInfo.bLockoutDelayEnable);
        WgtSetShowHide(R.id.RelayUnlockLightFeedback, m_stBasicInfo.bRemoteUnlockLightFeedbackEnable);
        WgtSetShowHide(R.id.RelayDoorLightsHorn, m_stBasicInfo.bRemoteDoorLightsHornEnable);
        WgtSetShowHide(R.id.RelayRemoteUnlockSet, m_stBasicInfo.bRemoteUnlockSetEnable);
        WgtSetShowHide(R.id.RelayAssistRadar, m_stBasicInfo.bBackCarAssistRadarEnable);
        WgtSetShowHide(R.id.RelayReversingWipe, m_stBasicInfo.bAfterReversingWipeEnable);
        WgtSetShowHide(R.id.RelayCarWindow, m_stBasicInfo.bRemoteCarWindowEnable);
        WgtSetShowHide(R.id.RelayPassiveDoorUnlock, m_stBasicInfo.bPassiveDoorUnlockEnable);
        WgtSetShowHide(R.id.RelayLeftVehicleAlert, m_stBasicInfo.bRemoteLeftVehicleAlertEnable);
        if (m_stBasicInfo.iAutoModeAirSet == 1) {
            string = getString(R.string.lbl_hi);
        } else if (m_stBasicInfo.iAutoModeAirSet == 2) {
            string = getString(R.string.lbl_mi);
        } else {
            string = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvAutoModeAir, string);
        if (m_stBasicInfo.iAirQualitySensor == 1) {
            string2 = getString(R.string.lbl_low_sentivity);
        } else if (m_stBasicInfo.iAirQualitySensor == 2) {
            string2 = getString(R.string.lbl_hi_sentivity);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAirQualitySensor, string2);
        if (m_stBasicInfo.iAiStartModeSet == 1) {
            string3 = getString(R.string.lb_on);
        } else if (m_stBasicInfo.iAiStartModeSet == 2) {
            string3 = getString(R.string.lbl_last_setting);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAiStartMode, string3);
        if (m_stBasicInfo.bAutoDefogFrontWindow) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoFrontDefog, string4);
        if (m_stBasicInfo.bAutoDefogRearWindow) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoRearDefog, string5);
        if (m_stBasicInfo.iAirZoneTemp == 1) {
            string6 = getString(R.string.lbl_partitioning_setup);
        } else if (m_stBasicInfo.iAirZoneTemp == 2) {
            string6 = getString(R.string.lbl_last_setting);
        } else {
            string6 = getString(R.string.lbl_unified_set);
        }
        WgtSetText(R.id.TvAirZoneTemp, string6);
        if (m_stBasicInfo.bRemoteStartAutoSeatHot) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvStartAutoSeatHot, string7);
        if (m_stBasicInfo.bFindLightsSet) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFindLights, string8);
        if (m_stBasicInfo.iLockHeadlightDelay == 1) {
            string9 = "30s";
        } else if (m_stBasicInfo.iLockHeadlightDelay == 2) {
            string9 = "1Min";
        } else {
            string9 = m_stBasicInfo.iLockHeadlightDelay == 3 ? "2Min" : getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLockHeadlightDelay, string9);
        if (m_stBasicInfo.bPreventAutoLockOpenDoor) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoLockOpenDoor, string10);
        if (m_stBasicInfo.iAutoParkingUnlock == 1) {
            string11 = getString(R.string.lb_driver_door);
        } else if (m_stBasicInfo.iAutoParkingUnlock == 2) {
            string11 = getString(R.string.lb_all_doors);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoParkingUnlock, string11);
        if (m_stBasicInfo.bAutoLockAtStart) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoLockAtStart, string12);
        if (m_stBasicInfo.bLockoutDelay) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLockoutDelay, string13);
        if (m_stBasicInfo.bRemoteUnlockLightFeedback) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvUnlockLightFeedback, string14);
        if (m_stBasicInfo.iRemoteDoorLightsHorn == 1) {
            string15 = getString(R.string.lbl_light_speaker);
        } else if (m_stBasicInfo.iRemoteDoorLightsHorn == 2) {
            string15 = getString(R.string.lbl_only_speaker);
        } else if (m_stBasicInfo.iRemoteDoorLightsHorn == 3) {
            string15 = getString(R.string.lb_off);
        } else {
            string15 = getString(R.string.lbl_only_light);
        }
        WgtSetText(R.id.TvDoorLightsHorn, string15);
        if (m_stBasicInfo.bRemoteUnlockSet) {
            string16 = getString(R.string.lb_all_doors);
        } else {
            string16 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.TvRemoteUnlockSet, string16);
        if (m_stBasicInfo.bBackCarAssistRadar) {
            string17 = getString(R.string.lb_on);
        } else {
            string17 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAssistRadar, string17);
        if (m_stBasicInfo.bAfterReversingWipe) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvReversingWipe, string18);
        if (m_stBasicInfo.bRemoteCarWindow) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCarWindow, string19);
        if (m_stBasicInfo.bPassiveDoorUnlock) {
            string20 = getString(R.string.lb_all_doors);
        } else {
            string20 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.TvPassiveDoorUnlock, string20);
        if (m_stBasicInfo.bRemoteLeftVehicleAlert) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLeftVehicleAlert, string21);
        int i = m_stBasicInfo.iLanguage;
        if (i == 1) {
            str3 = "English";
        } else if (i != 2) {
            str3 = i != 3 ? "中文" : "Espanol";
        } else {
            str3 = "France";
        }
        WgtSetText(R.id.TvLanguage, str3);
    }

    public void GetCarSetInfo() {
        m_stBasicInfo = CamaroLZCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        View viewFindViewById = this.mView.findViewById(iResID);
        if (bShow) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 0};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void sendSetToCan(int byCmd, int byItem) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) byCmd, (byte) byItem});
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
