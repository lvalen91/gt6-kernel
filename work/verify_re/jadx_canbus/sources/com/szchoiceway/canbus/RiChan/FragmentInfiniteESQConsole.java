package com.szchoiceway.canbus.RiChan;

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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentInfiniteESQConsole extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentInfiniteESQConsole";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentInfiniteESQConsole.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentInfiniteESQConsole.this.GetstBasicInfo();
            FragmentInfiniteESQConsole.this.OnRefreshCarSetInofo();
            FragmentInfiniteESQConsole.this.refreshShowSetUI();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 23) {
            this.mView = inflater.inflate(R.layout.fragment_infinite_esq_console_set_xc, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_infinite_esq_console_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_Key_Horn, R.id.BtnNext_Key_Horn, R.id.BtnPrev_Key_Light, R.id.BtnNext_Key_Light, R.id.BtnPrev_IntelligentKeyLock_Sound, R.id.BtnNext_IntelligentKeyLock_Sound, R.id.BtnPrev_IntelligentKeyLock_Beepsound, R.id.BtnNext_IntelligentKeyLock_Beepsound, R.id.BtnPrev_AutoRelockTime, R.id.BtnNext_AutoRelockTime, R.id.BtnPrev_SpeedSenseWiper, R.id.BtnNext_SpeedSenseWiper, R.id.BtnPrev_ParkingSensor, R.id.BtnNext_ParkingSensor, R.id.BtnPrev_CornerSensor, R.id.BtnNext_CornerSensor, R.id.BtnPrev_CentreSensor, R.id.BtnNext_CentreSensor, R.id.BtnPrev_CameraLens, R.id.BtnNext_CameraLens, R.id.BtnPrev_Buzzer, R.id.BtnNext_Buzzer, R.id.BtnPrev_LateralAngleRadarSaid, R.id.BtnNext_LateralAngleRadarSaid, R.id.BtnPrev_CarMqtx, R.id.BtnNext_CarMqtx, R.id.BtnPrev_DefaultFrontCamera, R.id.BtnNext_DefaultFrontCamera, R.id.BtnPrev_DynamicCarLine, R.id.BtnNext_DynamicCarLine, R.id.BtnPrev_AngleRadarSensitivity, R.id.BtnNext_AngleRadarSensitivity, R.id.BtnPrev_CentralRadarSensitivity, R.id.BtnNext_CentralRadarSensitivity, R.id.BtnPrev_WarningSoundVolume, R.id.BtnNext_WarningSoundVolume, R.id.BtnPrev_AutomaticDisplayAuxiliaryParkingRadar, R.id.BtnNext_AutomaticDisplayAuxiliaryParkingRadar, R.id.BtnPrev_HighlightVerticalBoundary, R.id.BtnNext_HighlightVerticalBoundary, R.id.BtnPrev_VoiceGuidanceParkingGuide, R.id.BtnNext_VoiceGuidanceParkingGuide, R.id.BtnPrev_EstimatedDrivingRouteDisplay, R.id.BtnNext_EstimatedDrivingRouteDisplay, R.id.BtnPrev_MOD, R.id.BtnNext_MOD, R.id.BtnPrev_Radar, R.id.BtnNext_Radar, R.id.BtnPrev_FrontAuxiliaryParkingRadaOnly, R.id.BtnNext_FrontAuxiliaryParkingRadaOnly, R.id.BtnPrev_RearSeatScreenDisplay, R.id.BtnNext_RearSeatScreenDisplay, R.id.btnPrev22, R.id.BtnNext22, R.id.btnPrev23, R.id.BtnNext23, R.id.btnPrev24, R.id.BtnNext24, R.id.BtnPrev_WiperSpeedSensing, R.id.BtnNext_WiperSpeedSensing, R.id.BtnPrev_RemoteDoorResponse, R.id.BtnNext_RemoteDoorResponse, R.id.BtnPrev_PowerSavingMode, R.id.BtnNext_PowerSavingMode, R.id.BtnPrev_AutoLock, R.id.BtnNext_AutoLock, R.id.BtnPrev_AutoUnlock, R.id.BtnNext_AutoUnlock, R.id.BtnPrev_ChangeLane, R.id.BtnNext_ChangeLane, R.id.BtnPrev_HeadlightFlashAnswer, R.id.BtnNext_HeadlightFlashAnswer, R.id.BtnPrev_WipeOffRaindrops, R.id.BtnNext_WipeOffRaindrops, R.id.BtnPrev_LanguageSet, R.id.BtnNext_LanguageSet, R.id.BtnPrev_TempUnit, R.id.BtnNext_TempUnit, R.id.BtnPrev_FulUnit, R.id.BtnNext_FulUnit, R.id.BtnPrev_LaneControlSystemALC, R.id.BtnNext_LaneControlSystemALC, R.id.BtnPrev_SmartKeySystem, R.id.BtnNext_SmartKeySystem, R.id.BtnPrev_EngineGearbox, R.id.BtnNext_EngineGearbox, R.id.BtnPrev_SteeringForce, R.id.BtnNext_SteeringForce, R.id.BtnPrev_SteeringResponse, R.id.BtnNext_SteeringResponse, R.id.BtnPrev_LaneControlSystem, R.id.BtnNext_LaneControlSystem, R.id.BtnPrev_TrackingSystem, R.id.BtnNext_TrackingSystem, R.id.BtnNext_DefaultReset, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21};
        for (int i = 0; i < 117; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mAirSupplierID == 23) {
            SendCmdLstToCanbus(new byte[]{-112, 1, 115});
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext22 /* -1609957302 */:
                int i = m_stBasicInfo.ifirstShow;
                if (i == 2 || i == 3) {
                    sendInfinintXCBackCarkey(23);
                } else if (i == 4 || i == 5) {
                    sendInfinintXCBackCarkey(21);
                } else {
                    sendInfinintXCBackCarkey(22);
                }
                break;
            case R.id.BtnNext23 /* -1609957301 */:
                int i2 = m_stBasicInfo.ifirstShow;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        sendInfinintXCBackCarkey(25);
                                    }
                                }
                            }
                        }
                        sendInfinintXCBackCarkey(25);
                    }
                    sendInfinintXCBackCarkey(24);
                }
                sendInfinintXCBackCarkey(26);
                break;
            case R.id.BtnNext24 /* -1609957300 */:
                int i3 = m_stBasicInfo.ifirstShow;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 != 5) {
                                        sendInfinintXCBackCarkey(27);
                                    }
                                }
                            }
                            sendInfinintXCBackCarkey(29);
                        }
                    }
                    sendInfinintXCBackCarkey(27);
                }
                sendInfinintXCBackCarkey(28);
                break;
            case R.id.BtnNext_AngleRadarSensitivity /* -1609957157 */:
                sendInfinintXCBackCarkey(6);
                break;
            case R.id.BtnNext_AutoLock /* -1609957148 */:
                int i4 = m_stBasicInfo.iAutomaticLock + 1;
                if (i4 > 2) {
                    i4 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-28, 2, 42, (byte) i4});
                break;
            case R.id.BtnNext_AutoRelockTime /* -1609957139 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 17, 0});
                break;
            case R.id.BtnNext_AutoUnlock /* -1609957136 */:
                int i5 = m_stBasicInfo.iAutoUnlock + 1;
                if (i5 > 2) {
                    i5 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-28, 2, 43, (byte) i5});
                break;
            case R.id.BtnNext_AutomaticDisplayAuxiliaryParkingRadar /* -1609957135 */:
            case R.id.BtnPrev_AutomaticDisplayAuxiliaryParkingRadar /* -1609956664 */:
                sendInfinintXCBackCarkey(20);
                break;
            case R.id.BtnNext_Buzzer /* -1609957112 */:
            case R.id.BtnPrev_Buzzer /* -1609956641 */:
                sendInfinintXCBackCarkey(9);
                break;
            case R.id.BtnNext_CarMqtx /* -1609957109 */:
            case R.id.BtnPrev_CarMqtx /* -1609956638 */:
                sendInfinintXCBackCarkey(3);
                break;
            case R.id.BtnNext_CentralRadarSensitivity /* -1609957105 */:
                sendInfinintXCBackCarkey(8);
                break;
            case R.id.BtnNext_CentreSensor /* -1609957104 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 23, 0});
                break;
            case R.id.BtnNext_ChangeLane /* -1609957103 */:
            case R.id.BtnPrev_ChangeLane /* -1609956632 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bChangeLane = true ^ stbasicinfo.bChangeLane;
                byte[] bArr = {-28, 2, 39, 0};
                bArr[3] = m_stBasicInfo.bChangeLane ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_CornerSensor /* -1609957101 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 21, 0});
                break;
            case R.id.BtnNext_DefaultFrontCamera /* -1609957098 */:
            case R.id.BtnPrev_DefaultFrontCamera /* -1609956627 */:
                sendInfinintXCBackCarkey(2);
                break;
            case R.id.BtnNext_DefaultReset /* -1609957097 */:
                sendInfinintCarDriveModeXC(7, 0);
                break;
            case R.id.BtnNext_DynamicCarLine /* -1609957085 */:
            case R.id.BtnPrev_DynamicCarLine /* -1609956615 */:
                sendInfinintXCBackCarkey(1);
                break;
            case R.id.BtnNext_EngineGearbox /* -1609957079 */:
                int i6 = m_stBasicInfo.iEngineGearbox + 1;
                if (i6 > 2) {
                    i6 = 2;
                }
                sendInfinintCarDriveModeXC(2, i6);
                break;
            case R.id.BtnNext_EstimatedDrivingRouteDisplay /* -1609957077 */:
            case R.id.BtnPrev_EstimatedDrivingRouteDisplay /* -1609956608 */:
                sendInfinintXCBackCarkey(17);
                break;
            case R.id.BtnNext_FrontAuxiliaryParkingRadaOnly /* -1609957065 */:
            case R.id.BtnPrev_FrontAuxiliaryParkingRadaOnly /* -1609956597 */:
                sendInfinintXCBackCarkey(16);
                break;
            case R.id.BtnNext_HeadlightFlashAnswer /* -1609957056 */:
            case R.id.BtnPrev_HeadlightFlashAnswer /* -1609956590 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bHeadlightFlashAnswer = true ^ stbasicinfo2.bHeadlightFlashAnswer;
                byte[] bArr2 = {-28, 2, 40, 0};
                bArr2[3] = m_stBasicInfo.bHeadlightFlashAnswer ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_HighlightVerticalBoundary /* -1609957054 */:
            case R.id.BtnPrev_HighlightVerticalBoundary /* -1609956588 */:
                sendInfinintXCBackCarkey(19);
                break;
            case R.id.BtnNext_IntelligentKeyLock_Beepsound /* -1609957052 */:
            case R.id.BtnPrev_IntelligentKeyLock_Beepsound /* -1609956586 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 16, 0});
                break;
            case R.id.BtnNext_IntelligentKeyLock_Sound /* -1609957051 */:
            case R.id.BtnPrev_IntelligentKeyLock_Sound /* -1609956585 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 15, 0});
                break;
            case R.id.BtnNext_Key_Horn /* -1609957050 */:
            case R.id.BtnPrev_Key_Horn /* -1609956584 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 13, 0});
                break;
            case R.id.BtnNext_Key_Light /* -1609957049 */:
            case R.id.BtnPrev_Key_Light /* -1609956583 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 14, 0});
                break;
            case R.id.BtnNext_LaneControlSystem /* -1609957048 */:
            case R.id.BtnPrev_LaneControlSystem /* -1609956582 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bActiveLaneControlSystem = !stbasicinfo3.bActiveLaneControlSystem;
                sendInfinintCarDriveModeXC(5, m_stBasicInfo.bActiveLaneControlSystem ? 1 : 0);
                break;
            case R.id.BtnNext_LaneControlSystemALC /* -1609957047 */:
            case R.id.BtnPrev_LaneControlSystemALC /* -1609956581 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bActiveLaneControlSystemALC = !stbasicinfo4.bActiveLaneControlSystemALC;
                sendInfinintCarDriveModeXC(1, m_stBasicInfo.bActiveLaneControlSystemALC ? 1 : 0);
                break;
            case R.id.BtnNext_LanguageSet /* -1609957039 */:
            case R.id.BtnPrev_LanguageSet /* -1609956573 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bInstrumentLanguage = true ^ stbasicinfo5.bInstrumentLanguage;
                byte[] bArr3 = {-28, 2, 44, 0};
                bArr3[3] = m_stBasicInfo.bInstrumentLanguage ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_LateralAngleRadarSaid /* -1609957037 */:
            case R.id.BtnPrev_LateralAngleRadarSaid /* -1609956571 */:
                sendInfinintXCBackCarkey(4);
                break;
            case R.id.BtnNext_MOD /* -1609957026 */:
            case R.id.BtnPrev_MOD /* -1609956560 */:
                sendInfinintXCBackCarkey(14);
                break;
            case R.id.BtnNext_ParkingSensor /* -1609957017 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 20, 0});
                break;
            case R.id.BtnNext_PowerSavingMode /* -1609957012 */:
            case R.id.BtnPrev_PowerSavingMode /* -1609956546 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bPowerSavingMode = true ^ stbasicinfo6.bPowerSavingMode;
                byte[] bArr4 = {-28, 2, 38, 0};
                bArr4[3] = m_stBasicInfo.bPowerSavingMode ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnNext_Radar /* -1609957004 */:
            case R.id.BtnPrev_Radar /* -1609956538 */:
                sendInfinintXCBackCarkey(15);
                break;
            case R.id.BtnNext_RearSeatScreenDisplay /* -1609956993 */:
            case R.id.BtnPrev_RearSeatScreenDisplay /* -1609956527 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 48, 0});
                break;
            case R.id.BtnNext_RemoteDoorResponse /* -1609956989 */:
            case R.id.BtnPrev_RemoteDoorResponse /* -1609956523 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bRemoteDoorOpenCloseResponse = true ^ stbasicinfo7.bRemoteDoorOpenCloseResponse;
                byte[] bArr5 = {-28, 2, 37, 0};
                bArr5[3] = m_stBasicInfo.bRemoteDoorOpenCloseResponse ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnNext_SmartKeySystem /* -1609956973 */:
            case R.id.BtnPrev_SmartKeySystem /* -1609956507 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bSmartKeySystem = !stbasicinfo8.bSmartKeySystem;
                sendInfinintCarDriveModeXC(8, m_stBasicInfo.bSmartKeySystem ? 1 : 0);
                break;
            case R.id.BtnNext_SpeedSenseWiper /* -1609956968 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 19, 0});
                break;
            case R.id.BtnNext_SteeringForce /* -1609956962 */:
                int i7 = m_stBasicInfo.iSteeringForce + 1;
                sendInfinintCarDriveModeXC(3, i7 <= 2 ? i7 : 2);
                break;
            case R.id.BtnNext_SteeringResponse /* -1609956961 */:
                int i8 = m_stBasicInfo.iSteeringResponse + 1;
                sendInfinintCarDriveModeXC(4, i8 <= 2 ? i8 : 2);
                break;
            case R.id.BtnNext_TrackingSystem /* -1609956948 */:
            case R.id.BtnPrev_TrackingSystem /* -1609956483 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bActiveTrackingSystem = !stbasicinfo9.bActiveTrackingSystem;
                sendInfinintCarDriveModeXC(6, m_stBasicInfo.bActiveTrackingSystem ? 1 : 0);
                break;
            case R.id.BtnNext_VoiceGuidanceParkingGuide /* -1609956940 */:
            case R.id.BtnPrev_VoiceGuidanceParkingGuide /* -1609956475 */:
                sendInfinintXCBackCarkey(18);
                break;
            case R.id.BtnNext_WarningSoundVolume /* -1609956937 */:
                sendInfinintXCBackCarkey(13);
                break;
            case R.id.BtnNext_WipeOffRaindrops /* -1609956934 */:
            case R.id.BtnPrev_WipeOffRaindrops /* -1609956469 */:
                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                stbasicinfo10.bWipeOffRaindrops = true ^ stbasicinfo10.bWipeOffRaindrops;
                byte[] bArr6 = {-28, 2, 41, 0};
                bArr6[3] = m_stBasicInfo.bWipeOffRaindrops ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnNext_WiperSpeedSensing /* -1609956933 */:
            case R.id.BtnPrev_WiperSpeedSensing /* -1609956468 */:
                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                stbasicinfo11.bWiperSpeedSensing = true ^ stbasicinfo11.bWiperSpeedSensing;
                byte[] bArr7 = {-28, 2, 36, 0};
                bArr7[3] = m_stBasicInfo.bWiperSpeedSensing ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 11, 0});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 10, 0});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 2, 0});
                break;
            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
            case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                SendCmdLstToCanbus(new byte[]{-27, 1, 1});
                break;
            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
            case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                SendCmdLstToCanbus(new byte[]{-27, 1, 2});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 7, 0});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 8, 0});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 4, 0});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 6, 0});
                break;
            case R.id.BtnPrev_AngleRadarSensitivity /* -1609956686 */:
                sendInfinintXCBackCarkey(5);
                break;
            case R.id.BtnPrev_AutoLock /* -1609956677 */:
                int i9 = m_stBasicInfo.iAutomaticLock - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-28, 2, 42, (byte) i9});
                break;
            case R.id.BtnPrev_AutoRelockTime /* -1609956668 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 18, 0});
                break;
            case R.id.BtnPrev_AutoUnlock /* -1609956665 */:
                int i10 = m_stBasicInfo.iAutoUnlock - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-28, 2, 43, (byte) i10});
                break;
            case R.id.BtnPrev_CentralRadarSensitivity /* -1609956634 */:
                sendInfinintXCBackCarkey(7);
                break;
            case R.id.BtnPrev_CentreSensor /* -1609956633 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 24, 0});
                break;
            case R.id.BtnPrev_CornerSensor /* -1609956630 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 22, 0});
                break;
            case R.id.BtnPrev_EngineGearbox /* -1609956610 */:
                int i11 = m_stBasicInfo.iEngineGearbox - 1;
                sendInfinintCarDriveModeXC(2, i11 < 0 ? 0 : i11);
                break;
            case R.id.BtnPrev_ParkingSensor /* -1609956551 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 20, 0});
                break;
            case R.id.BtnPrev_SpeedSenseWiper /* -1609956502 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 19, 0});
                break;
            case R.id.BtnPrev_SteeringForce /* -1609956496 */:
                int i12 = m_stBasicInfo.iSteeringForce - 1;
                sendInfinintCarDriveModeXC(3, i12 < 0 ? 0 : i12);
                break;
            case R.id.BtnPrev_SteeringResponse /* -1609956495 */:
                int i13 = m_stBasicInfo.iSteeringResponse - 1;
                sendInfinintCarDriveModeXC(4, i13 < 0 ? 0 : i13);
                break;
            case R.id.BtnPrev_WarningSoundVolume /* -1609956472 */:
                sendInfinintXCBackCarkey(12);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 11, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 10, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 2, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 7, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 8, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 3, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 5, 0});
                break;
            case R.id.btnPrev22 /* -1609954605 */:
                int i14 = m_stBasicInfo.ifirstShow;
                if (i14 == 2 || i14 == 3) {
                    sendInfinintXCBackCarkey(21);
                } else if (i14 == 4 || i14 == 5) {
                    sendInfinintXCBackCarkey(22);
                } else {
                    sendInfinintXCBackCarkey(23);
                }
                break;
            case R.id.btnPrev23 /* -1609954604 */:
                int i15 = m_stBasicInfo.ifirstShow;
                if (i15 != 0) {
                    if (i15 != 1) {
                        if (i15 != 2) {
                            if (i15 != 3) {
                                if (i15 != 4) {
                                    if (i15 != 5) {
                                        sendInfinintXCBackCarkey(25);
                                    }
                                }
                            }
                        }
                        sendInfinintXCBackCarkey(26);
                    }
                    sendInfinintXCBackCarkey(25);
                }
                sendInfinintXCBackCarkey(24);
                break;
            case R.id.btnPrev24 /* -1609954603 */:
                int i16 = m_stBasicInfo.ifirstShow;
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                if (i16 != 4) {
                                    if (i16 != 5) {
                                        sendInfinintXCBackCarkey(27);
                                    }
                                }
                            }
                            sendInfinintXCBackCarkey(28);
                        }
                    }
                    sendInfinintXCBackCarkey(29);
                }
                sendInfinintXCBackCarkey(27);
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCRichanCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = TDRichanCan.GetstBasicInfo();
        }
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String str;
        String str2;
        String str3;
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
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String string33;
        String string34;
        String string35;
        String string36;
        String string37;
        String string38;
        String string39;
        String string40;
        String string41;
        String string42;
        String string43;
        String string44;
        String string45;
        if (getContext() == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        if (m_stBasicInfo.bSteeringWheelLiftWhenGettingOff) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (m_stBasicInfo.bTheInteriorLightsAutomaticallyTurnOnWhenTheDoorIsUnlocked) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (m_stBasicInfo.bSelectiveUnlock) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        if (m_stBasicInfo.bSmartKeyUnlockFunction) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet4, string5);
        int i = m_stBasicInfo.bAutomaticLampSensitivityAdjustment;
        if (i == 2) {
            string6 = getString(R.string.lbl_car_tishiqi_2);
        } else if (i == 3) {
            string6 = getString(R.string.lbl_car_tishiqi_3);
        } else if (i == 4) {
            string6 = getString(R.string.lbl_car_tishiqi_4);
        } else {
            string6 = getString(R.string.lbl_car_tishiqi_1);
        }
        WgtSetText(R.id.ZhongkongSet5, string6);
        String str4 = "30s";
        switch (m_stBasicInfo.bAutomaticLightingTimeSetting) {
            case 1:
                str = "30s";
                break;
            case 2:
                str = "45s";
                break;
            case 3:
                str = "60s";
                break;
            case 4:
                str = "90s";
                break;
            case 5:
                str = "120s";
                break;
            case 6:
                str = "150s";
                break;
            case 7:
                str = "180s";
                break;
            default:
                str = "0s";
                break;
        }
        WgtSetText(R.id.ZhongkongSet6, str);
        String str5 = "lock";
        if (m_stBasicInfo.iKeylessRmoteRespone_Horn == 3) {
            str2 = "lock and unlock";
        } else if (m_stBasicInfo.iKeylessRmoteRespone_Horn == 2) {
            str2 = "unlock";
        } else {
            str2 = m_stBasicInfo.iKeylessRmoteRespone_Horn == 1 ? "lock" : "OFF";
        }
        WgtSetText(R.id.TvKey_Horn, str2);
        if (m_stBasicInfo.iKeylessRmoteRespone_Light == 3) {
            str5 = "lock and unlock";
        } else if (m_stBasicInfo.iKeylessRmoteRespone_Light == 2) {
            str5 = "unlock";
        } else if (m_stBasicInfo.iKeylessRmoteRespone_Light != 1) {
            str5 = "OFF";
        }
        WgtSetText(R.id.TvKey_Light, str5);
        if (m_stBasicInfo.iIntelligentKeyLockResponse_Sound == 2) {
            str3 = "horn chirp";
        } else {
            str3 = m_stBasicInfo.iIntelligentKeyLockResponse_Sound == 1 ? "beeper" : "OFF";
        }
        WgtSetText(R.id.TvIntelligentKeyLock_Sound, str3);
        if (m_stBasicInfo.bIntelligentKeyUnlockResponse_BeepSound) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvIntelligentKeyLock_Beepsound, string7);
        int i2 = m_stBasicInfo.iAutoRelockTime;
        if (i2 != 1) {
            if (i2 == 2) {
                str4 = "1min";
            } else if (i2 != 3) {
                str4 = i2 != 4 ? "OFF" : "5min";
            } else {
                str4 = "2min";
            }
        }
        WgtSetText(R.id.TvAutoRelockTime, str4);
        if (m_stBasicInfo.bSpeedSensingWiperInterval) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSpeedSenseWiper, string8);
        if (m_stBasicInfo.bParkingSensorDisplay) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvParkingSensor, string9);
        WgtSetText(R.id.TvCornerSensor, m_stBasicInfo.iCornerSensorSensitivity + "");
        WgtSetText(R.id.TvCentreSensor, m_stBasicInfo.iCentreSensorSensitivity + "");
        if (m_stBasicInfo.iCameraLens == 2) {
            string10 = getString(R.string.lbl_front_camera);
        } else if (m_stBasicInfo.iCameraLens == 1) {
            string10 = getString(R.string.lbl_rear_camera);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCameraLens, string10);
        if (m_stBasicInfo.bBuzzer) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvBuzzer, string11);
        if (m_stBasicInfo.bLateralAngleRadarSaid) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLateralAngleRadarSaid, string12);
        if (m_stBasicInfo.bCarMqtx) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCarMqtx, string13);
        if (m_stBasicInfo.bDefaultFrontCamera) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDefaultFrontCamera, string14);
        if (m_stBasicInfo.bDynamicCarLine) {
            string15 = getString(R.string.lb_on);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDynamicCarLine, string15);
        if (m_stBasicInfo.iAngleRadarSensitivity == 4) {
            string16 = getString(R.string.lbl_car_tishiqi_4);
        } else if (m_stBasicInfo.iAngleRadarSensitivity == 3) {
            string16 = getString(R.string.lbl_car_tishiqi_3);
        } else {
            if (m_stBasicInfo.iAngleRadarSensitivity == 2) {
                string17 = getString(R.string.lbl_car_tishiqi_2);
            } else if (m_stBasicInfo.iAngleRadarSensitivity == 1) {
                string17 = getString(R.string.lbl_car_tishiqi_1);
            } else {
                string16 = getString(R.string.off);
            }
            string16 = string17;
        }
        WgtSetText(R.id.TvAngleRadarSensitivity, string16);
        if (m_stBasicInfo.iCentralRadarSensitivity == 4) {
            string18 = getString(R.string.lbl_car_tishiqi_4);
        } else if (m_stBasicInfo.iCentralRadarSensitivity == 3) {
            string18 = getString(R.string.lbl_car_tishiqi_3);
        } else if (m_stBasicInfo.iCentralRadarSensitivity == 2) {
            string18 = getString(R.string.lbl_car_tishiqi_2);
        } else if (m_stBasicInfo.iCentralRadarSensitivity == 1) {
            string18 = getString(R.string.lbl_car_tishiqi_1);
        } else {
            string18 = getString(R.string.off);
        }
        WgtSetText(R.id.TvCentralRadarSensitivity, string18);
        WgtSetText(R.id.TvWarningSoundVolume, m_stBasicInfo.iWarningSoundVolume + "");
        if (m_stBasicInfo.bAutomaticDisplayAuxiliaryParkingRadar) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutomaticDisplayAuxiliaryParkingRadar, string19);
        if (m_stBasicInfo.bHighlightVerticalBoundary) {
            string20 = getString(R.string.lb_on);
        } else {
            string20 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHighlightVerticalBoundary, string20);
        if (m_stBasicInfo.bVoiceGuidanceParkingGuide) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvVoiceGuidanceParkingGuide, string21);
        if (m_stBasicInfo.bEstimatedDrivingRouteDisplay) {
            string22 = getString(R.string.lb_on);
        } else {
            string22 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvEstimatedDrivingRouteDisplay, string22);
        if (m_stBasicInfo.bMOD) {
            string23 = getString(R.string.lb_on);
        } else {
            string23 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvMOD, string23);
        if (m_stBasicInfo.bRadar) {
            string24 = getString(R.string.lb_on);
        } else {
            string24 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRadar, string24);
        if (m_stBasicInfo.bFrontAuxiliaryParkingRadaOnly) {
            string25 = getString(R.string.lb_on);
        } else {
            string25 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontAuxiliaryParkingRadaOnly, string25);
        if (m_stBasicInfo.bRearSeatScreenDisplay) {
            string26 = getString(R.string.lb_on);
        } else {
            string26 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearSeatScreenDisplay, string26);
        if (m_stBasicInfo.bWiperSpeedSensing) {
            string27 = getString(R.string.lb_on);
        } else {
            string27 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvWiperSpeedSensing, string27);
        if (m_stBasicInfo.bRemoteDoorOpenCloseResponse) {
            string28 = getString(R.string.lbl_satety);
        } else {
            string28 = getString(R.string.lbl_comfortably);
        }
        WgtSetText(R.id.TvRemoteDoorResponse, string28);
        if (m_stBasicInfo.bPowerSavingMode) {
            string29 = getString(R.string.lb_on);
        } else {
            string29 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPowerSavingMode, string29);
        if (m_stBasicInfo.iAutomaticLock == 1) {
            string30 = getString(R.string.lbl_by_shift_from_p);
        } else if (m_stBasicInfo.iAutomaticLock == 2) {
            string30 = getString(R.string.lb_speed_warning);
        } else {
            string30 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoLock, string30);
        if (m_stBasicInfo.iAutoUnlock == 1) {
            string31 = getString(R.string.lbl_by_shift_to_p);
        } else if (m_stBasicInfo.iAutoUnlock == 2) {
            string31 = getString(R.string.lbl_ignition);
        } else {
            string31 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoUnlock, string31);
        if (m_stBasicInfo.bChangeLane) {
            string32 = getString(R.string.lb_on);
        } else {
            string32 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvChangeLane, string32);
        if (m_stBasicInfo.bHeadlightFlashAnswer) {
            string33 = getString(R.string.lb_on);
        } else {
            string33 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvHeadlightFlashAnswer, string33);
        if (m_stBasicInfo.bWipeOffRaindrops) {
            string34 = getString(R.string.lb_on);
        } else {
            string34 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvWipeOffRaindrops, string34);
        if (m_stBasicInfo.bInstrumentLanguage) {
            string35 = getString(R.string.lbl_english);
        } else {
            string35 = getString(R.string.lbl_chinese);
        }
        WgtSetText(R.id.TvLanguageSet, string35);
        if (m_stBasicInfo.iDrivingModeStatus == 1) {
            string36 = getString(R.string.lb_sport);
        } else if (m_stBasicInfo.iDrivingModeStatus == 2) {
            string36 = getString(R.string.lb_normal);
        } else if (m_stBasicInfo.iDrivingModeStatus == 3) {
            string36 = getString(R.string.lbl_snow);
        } else {
            string36 = getString(R.string.lbl_customize);
        }
        WgtSetText(R.id.TvDrivingMode, string36);
        if (m_stBasicInfo.bActiveLaneControlSystemALC) {
            string37 = getString(R.string.lb_on);
        } else {
            string37 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLaneControlSystemALC, string37);
        if (m_stBasicInfo.bSmartKeySystem) {
            string38 = getString(R.string.lbl_open);
        } else {
            string38 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSmartKeySystem, string38);
        if (m_stBasicInfo.iEngineGearbox == 1) {
            string39 = getString(R.string.lb_normal);
        } else if (m_stBasicInfo.iEngineGearbox == 2) {
            string39 = getString(R.string.lbl_snow);
        } else {
            string39 = getString(R.string.lb_sport);
        }
        WgtSetText(R.id.TvEngineGearbox, string39);
        if (m_stBasicInfo.iSteeringForce == 1) {
            string40 = getString(R.string.lb_normal);
        } else if (m_stBasicInfo.iSteeringForce == 2) {
            string40 = getString(R.string.lb_veryclose);
        } else {
            string40 = getString(R.string.lb_veryfar);
        }
        WgtSetText(R.id.TvSteeringForce, string40);
        if (m_stBasicInfo.iSteeringResponse == 1) {
            string41 = getString(R.string.lb_normal);
        } else if (m_stBasicInfo.iSteeringResponse == 2) {
            string41 = getString(R.string.lbl_slow);
        } else {
            string41 = getString(R.string.lbl_fast);
        }
        WgtSetText(R.id.TvSteeringResponse, string41);
        if (m_stBasicInfo.bActiveLaneControlSystem) {
            string42 = getString(R.string.lbl_hi);
        } else {
            string42 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvLaneControlSystem, string42);
        if (m_stBasicInfo.bActiveTrackingSystem) {
            string43 = getString(R.string.lb_on);
        } else {
            string43 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTrackingSystem, string43);
        if (m_stBasicInfo.bLeftheadrestshow) {
            string44 = getString(R.string.lb_on);
        } else {
            string44 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet20, string44);
        if (m_stBasicInfo.bRightheadrestdisplay) {
            string45 = getString(R.string.lb_on);
        } else {
            string45 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet21, string45);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshShowSetUI() {
        View view;
        if (getContext() == null || (view = this.mView) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tvHi22);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHi23);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvHi24);
        int i = m_stBasicInfo.ifirstShow;
        if (i == 1) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_overlooking));
            }
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_wide_area));
            }
            if (textView3 != null) {
                textView3.setText(getString(R.string.lbl_side_camera));
                return;
            }
            return;
        }
        if (i == 2) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_side_camera));
            }
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_overlooking));
            }
            if (textView3 != null) {
                textView3.setText(getString(R.string.lbl_wide_area));
                return;
            }
            return;
        }
        if (i == 3) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_side_camera));
            }
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_wide_area));
            }
            if (textView3 != null) {
                textView3.setText(getString(R.string.lbl_overlooking));
                return;
            }
            return;
        }
        if (i == 4) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_wide_area));
            }
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_overlooking));
            }
            if (textView3 != null) {
                textView3.setText(getString(R.string.lbl_side_camera));
                return;
            }
            return;
        }
        if (i != 5) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_overlooking));
            }
            if (textView2 != null) {
                textView2.setText(getString(R.string.lbl_side_camera));
            }
            if (textView3 != null) {
                textView3.setText(getString(R.string.lbl_wide_area));
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(getString(R.string.lbl_wide_area));
        }
        if (textView2 != null) {
            textView2.setText(getString(R.string.lbl_side_camera));
        }
        if (textView3 != null) {
            textView3.setText(getString(R.string.lbl_overlooking));
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendInfinintXCBackCarkey(int key) {
        SendCmdLstToCanbus(new byte[]{-27, 1, (byte) key});
    }

    public void sendInfinintCarDriveModeXC(int byCmd, int data1) {
        SendCmdLstToCanbus(new byte[]{-116, 2, (byte) byCmd, (byte) data1});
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
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
