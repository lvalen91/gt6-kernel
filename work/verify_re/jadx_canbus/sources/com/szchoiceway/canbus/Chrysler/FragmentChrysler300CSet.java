package com.szchoiceway.canbus.Chrysler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentChrysler300CSet extends FragmentCanBase implements View.OnClickListener {
    private static String TAG = "FragmentChrysler300CSet";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Chrysler.FragmentChrysler300CSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentChrysler300CSet.this.GetstBasicInfo();
            FragmentChrysler300CSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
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
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Chrysler.FragmentChrysler300CSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentChrysler300CSet.TAG, "Thread run");
                    FragmentChrysler300CSet.this.LoadCanSndSet();
                    FragmentChrysler300CSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
        sendQToCan((byte) 56);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_chrysler_300c_set_lz, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_Lockcarhorn, R.id.BtnNext_Lockcarhorn, R.id.BtnPrev_WhistleOnRemoteStart, R.id.BtnNext_WhistleOnRemoteStart, R.id.BtnPrev_FADVol, R.id.BtnNext_FADVol, R.id.BtnPrev_BALVol, R.id.BtnNext_BALVol, R.id.BtnPrev_ASLVal, R.id.BtnNext_ASLVal, R.id.BtnPrev_Bass, R.id.BtnNext_Bass, R.id.BtnPrev_Treble, R.id.BtnNext_Treble, R.id.BtnPrev_Middle, R.id.BtnNext_Middle, R.id.BtnPrev_MainVol, R.id.BtnNext_MainVol, R.id.BtnPrev_Loopbacksound, R.id.BtnNext_Loopbacksound, R.id.BtnPrev_RearviewMirror, R.id.BtnNext_RearviewMirror, R.id.BtnPrev_Forwardwarningautomaticbraking, R.id.BtnNext_Forwardwarningautomaticbraking, R.id.BtnPrev_Forwardcollisionwarning, R.id.BtnNext_Forwardcollisionwarning, R.id.BtnPrev_ParkingguideLinesparkview, R.id.BtnNext_ParkingguideLinesparkview, R.id.BtnPrev_Sport, R.id.BtnNext_Sport, R.id.BtnPrev_LaneDepartureWarning, R.id.BtnNext_LaneDepartureWarning, R.id.BtnPrev_ForwardCollisionWarning2, R.id.BtnNext_ForwardCollisionWarning2, R.id.BtnPrev_PKey, R.id.BtnNext_PKey, R.id.BtnPrev_VolumeAgoParksense, R.id.BtnNext_VolumeAgoParksense, R.id.BtnPrev_AfterParksenseVolume, R.id.BtnNext_AfterParksenseVolume, R.id.BtnPrev_LanesenseWarning, R.id.BtnNext_LanesenseWarning, R.id.BtnPrev_LanesenseIntensity, R.id.BtnNext_LanesenseIntensity, R.id.BtnPrev_PowerSteering, R.id.BtnNext_PowerSteering, R.id.BtnPrev_BusySpotAlert, R.id.BtnNext_BusySpotAlert, R.id.BtnPrev_StartStop, R.id.BtnNext_StartStop, R.id.BtnPrev_PowerMirrors, R.id.BtnNext_PowerMirrors, R.id.BtnPrev_FrontSensorDriving, R.id.BtnNext_FrontSensorDriving, R.id.BtnPrev_PowerTailgate, R.id.BtnNext_PowerTailgate, R.id.BtnPrev_AutoAdjust, R.id.BtnNext_AutoAdjust, R.id.BtnPrev_SuspensionInfor, R.id.BtnNext_SuspensionInfor, R.id.BtnPrev_TireJack, R.id.BtnNext_TireJack, R.id.BtnPrev_TransportMode, R.id.BtnNext_TransportMode, R.id.BtnPrev_WheelCalibrationMode, R.id.BtnNext_WheelCalibrationMode, R.id.BtnPrev_DoorAlarm, R.id.BtnNext_DoorAlarm, R.id.BtnPrev_LowerHeadlightAngle, R.id.BtnNext_LowerHeadlightAngle, R.id.BtnPrev_SurroundCarLine, R.id.BtnNext_SurroundCarLine, R.id.BtnPrev_SpeedUnit, R.id.BtnNext_SpeedUnit, R.id.BtnPrev_FuelUnit, R.id.BtnNext_FuelUnit, R.id.BtnPrev_VolumetricUnit, R.id.BtnNext_VolumetricUnit, R.id.BtnPrev_PressureUnit, R.id.BtnNext_PressureUnit, R.id.BtnPrev_TempUnit, R.id.BtnNext_TempUnit, R.id.BtnPrev_PowerUnit, R.id.BtnNext_PowerUnit};
        for (int i = 0; i < 130; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-58, 2, 0, 0};
        switch (v.getId()) {
            case R.id.BtnNext_ASLVal /* -1609957179 */:
                this.m_stBasicInfo.byASLVal++;
                if (this.m_stBasicInfo.byASLVal > 3) {
                    this.m_stBasicInfo.byASLVal = 3;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_AfterParksenseVolume /* -1609957170 */:
                bArr[2] = 30;
                int i = this.m_stBasicInfo.iAfterParksenseVolume + 1;
                bArr[3] = (byte) (i <= 2 ? i : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AutoAdjust /* -1609957154 */:
                bArr[2] = 47;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_BALVol /* -1609957117 */:
                this.m_stBasicInfo.iBALVol++;
                if (this.m_stBasicInfo.iBALVol > 19) {
                    this.m_stBasicInfo.iBALVol = 19;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_Bass /* -1609957115 */:
                this.m_stBasicInfo.iBassVol++;
                if (this.m_stBasicInfo.iBassVol > 19) {
                    this.m_stBasicInfo.iBassVol = 19;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_BusySpotAlert /* -1609957113 */:
                bArr[2] = 36;
                int i2 = this.m_stBasicInfo.iBusySpotAlert + 1;
                bArr[3] = (byte) (i2 <= 2 ? i2 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_DoorAlarm /* -1609957095 */:
                sendCarSetKey(60, 1);
                break;
            case R.id.BtnNext_FADVol /* -1609957074 */:
                this.m_stBasicInfo.iFADVol++;
                if (this.m_stBasicInfo.iFADVol > 19) {
                    this.m_stBasicInfo.iFADVol = 19;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_ForwardCollisionWarning2 /* -1609957068 */:
            case R.id.BtnPrev_ForwardCollisionWarning2 /* -1609956600 */:
                bArr[2] = 40;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                SystemClock.sleep(50L);
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_Forwardcollisionwarning /* -1609957067 */:
                bArr[2] = 34;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_Forwardwarningautomaticbraking /* -1609957066 */:
                bArr[2] = 33;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_FrontSensorDriving /* -1609957063 */:
                bArr[2] = 45;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_FuelUnit /* -1609957061 */:
                sendCarSetKey(54, 1);
                break;
            case R.id.BtnNext_LaneDepartureWarning /* -1609957045 */:
            case R.id.BtnPrev_LaneDepartureWarning /* -1609956579 */:
                bArr[2] = 39;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                SystemClock.sleep(50L);
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_LanesenseIntensity /* -1609957042 */:
                bArr[2] = 32;
                int i3 = this.m_stBasicInfo.iLanesenseIntensity + 1;
                bArr[3] = (byte) (i3 <= 2 ? i3 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_LanesenseWarning /* -1609957041 */:
                bArr[2] = 31;
                int i4 = this.m_stBasicInfo.iLanesenseWarning + 1;
                bArr[3] = (byte) (i4 <= 2 ? i4 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_Lockcarhorn /* -1609957030 */:
                bArr[2] = 26;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_Loopbacksound /* -1609957028 */:
                this.m_stBasicInfo.byLoopbacksoundVal++;
                if (this.m_stBasicInfo.byLoopbacksoundVal > 1) {
                    this.m_stBasicInfo.byLoopbacksoundVal = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_LowerHeadlightAngle /* -1609957027 */:
                sendCarSetKey(59, 1);
                break;
            case R.id.BtnNext_MainVol /* -1609957025 */:
                this.m_stBasicInfo.iMainVol++;
                if (this.m_stBasicInfo.iMainVol > 38) {
                    this.m_stBasicInfo.iMainVol = 38;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_Middle /* -1609957022 */:
                this.m_stBasicInfo.iMiddleVol++;
                if (this.m_stBasicInfo.iMiddleVol > 19) {
                    this.m_stBasicInfo.iMiddleVol = 19;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_PKey /* -1609957019 */:
            case R.id.BtnPrev_PKey /* -1609956553 */:
                bArr[2] = 41;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                SystemClock.sleep(50L);
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ParkingguideLinesparkview /* -1609957016 */:
                bArr[2] = 37;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_PowerMirrors /* -1609957013 */:
                bArr[2] = 44;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_PowerSteering /* -1609957010 */:
                bArr[2] = 35;
                int i5 = this.m_stBasicInfo.iPowerSteering + 1;
                bArr[3] = (byte) (i5 <= 2 ? i5 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_PowerTailgate /* -1609957008 */:
                bArr[2] = 46;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_PowerUnit /* -1609957007 */:
                sendCarSetKey(58, 1);
                break;
            case R.id.BtnNext_PressureUnit /* -1609957005 */:
                sendCarSetKey(56, 1);
                break;
            case R.id.BtnNext_RearviewMirror /* -1609956991 */:
                bArr[2] = 28;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_SpeedUnit /* -1609956966 */:
                sendCarSetKey(53, 1);
                break;
            case R.id.BtnNext_Sport /* -1609956965 */:
                bArr[2] = 38;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_StartStop /* -1609956963 */:
                bArr[2] = 43;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_SurroundCarLine /* -1609956958 */:
                sendCarSetKey(52, 1);
                break;
            case R.id.BtnNext_SuspensionInfor /* -1609956956 */:
                bArr[2] = 48;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_TempUnit /* -1609956954 */:
                sendCarSetKey(57, 1);
                break;
            case R.id.BtnNext_TireJack /* -1609956951 */:
                bArr[2] = 49;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_TransportMode /* -1609956943 */:
                bArr[2] = 50;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_Treble /* -1609956942 */:
                this.m_stBasicInfo.iTrebleVol++;
                if (this.m_stBasicInfo.iTrebleVol > 19) {
                    this.m_stBasicInfo.iTrebleVol = 19;
                }
                sendAmpData();
                break;
            case R.id.BtnNext_VolumeAgoParksense /* -1609956939 */:
                bArr[2] = 29;
                int i6 = this.m_stBasicInfo.iVolumeAgoParksense + 1;
                bArr[3] = (byte) (i6 <= 2 ? i6 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_VolumetricUnit /* -1609956938 */:
                sendCarSetKey(55, 1);
                break;
            case R.id.BtnNext_WheelCalibrationMode /* -1609956936 */:
                bArr[2] = 51;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_WhistleOnRemoteStart /* -1609956935 */:
                bArr[2] = 27;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                bArr[2] = 0;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                bArr[2] = 1;
                int i7 = this.m_stBasicInfo.bParkingAuxiliary + 1;
                bArr[3] = (byte) (i7 <= 2 ? i7 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                bArr[2] = 10;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                bArr[2] = 13;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                bArr[2] = 14;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                bArr[2] = 15;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                bArr[2] = 17;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                bArr[2] = 18;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                bArr[2] = 16;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                bArr[2] = 19;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                bArr[2] = 3;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                bArr[2] = 20;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                bArr[2] = 2;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                bArr[2] = 21;
                int i8 = this.m_stBasicInfo.bEnginePowerOffDelay + 1;
                if (i8 > 3) {
                    i8 = 3;
                }
                bArr[3] = (byte) i8;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                bArr[2] = 22;
                int i9 = this.m_stBasicInfo.bEngineOffHeadlightOffDelay + 1;
                if (i9 > 3) {
                    i9 = 3;
                }
                bArr[3] = (byte) i9;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet22 /* -1609956915 */:
                bArr[2] = 12;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                bArr[2] = 4;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                bArr[2] = 5;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                bArr[2] = 6;
                int i10 = this.m_stBasicInfo.bHeadlightOffDelay + 1;
                if (i10 > 3) {
                    i10 = 3;
                }
                bArr[3] = (byte) i10;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                bArr[2] = 7;
                int i11 = this.m_stBasicInfo.bTurnOnTheHeadlightsWhenTheRemoteControlKeyIsUnlocked + 1;
                if (i11 > 3) {
                    i11 = 3;
                }
                bArr[3] = (byte) i11;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                bArr[2] = 8;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                bArr[2] = 9;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                bArr[2] = 11;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ASLVal /* -1609956707 */:
                this.m_stBasicInfo.byASLVal--;
                if (this.m_stBasicInfo.byASLVal < 0) {
                    this.m_stBasicInfo.byASLVal = 0;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_AfterParksenseVolume /* -1609956698 */:
                bArr[2] = 30;
                int i12 = this.m_stBasicInfo.iAfterParksenseVolume - 1;
                bArr[3] = (byte) (i12 >= 0 ? i12 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_AutoAdjust /* -1609956683 */:
                bArr[2] = 47;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_BALVol /* -1609956646 */:
                this.m_stBasicInfo.iBALVol--;
                if (this.m_stBasicInfo.iBALVol < 1) {
                    this.m_stBasicInfo.iBALVol = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_Bass /* -1609956644 */:
                this.m_stBasicInfo.iBassVol--;
                if (this.m_stBasicInfo.iBassVol < 1) {
                    this.m_stBasicInfo.iBassVol = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_BusySpotAlert /* -1609956642 */:
                bArr[2] = 36;
                int i13 = this.m_stBasicInfo.iBusySpotAlert - 1;
                bArr[3] = (byte) (i13 >= 0 ? i13 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_DoorAlarm /* -1609956625 */:
                sendCarSetKey(60, 0);
                break;
            case R.id.BtnPrev_FADVol /* -1609956605 */:
                this.m_stBasicInfo.iFADVol--;
                if (this.m_stBasicInfo.iFADVol < 1) {
                    this.m_stBasicInfo.iFADVol = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_Forwardcollisionwarning /* -1609956599 */:
                bArr[2] = 34;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_Forwardwarningautomaticbraking /* -1609956598 */:
                bArr[2] = 33;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_FrontSensorDriving /* -1609956595 */:
                bArr[2] = 45;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_FuelUnit /* -1609956593 */:
                sendCarSetKey(54, 0);
                break;
            case R.id.BtnPrev_LanesenseIntensity /* -1609956576 */:
                bArr[2] = 32;
                int i14 = this.m_stBasicInfo.iLanesenseIntensity - 1;
                bArr[3] = (byte) (i14 >= 0 ? i14 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_LanesenseWarning /* -1609956575 */:
                bArr[2] = 31;
                int i15 = this.m_stBasicInfo.iLanesenseWarning - 1;
                bArr[3] = (byte) (i15 >= 0 ? i15 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_Lockcarhorn /* -1609956564 */:
                bArr[2] = 26;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_Loopbacksound /* -1609956562 */:
                this.m_stBasicInfo.byLoopbacksoundVal--;
                if (this.m_stBasicInfo.byLoopbacksoundVal < 0) {
                    this.m_stBasicInfo.byLoopbacksoundVal = 0;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_LowerHeadlightAngle /* -1609956561 */:
                sendCarSetKey(59, 0);
                break;
            case R.id.BtnPrev_MainVol /* -1609956559 */:
                this.m_stBasicInfo.iMainVol--;
                if (this.m_stBasicInfo.iMainVol < 0) {
                    this.m_stBasicInfo.iMainVol = 0;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_Middle /* -1609956556 */:
                this.m_stBasicInfo.iMiddleVol--;
                if (this.m_stBasicInfo.iMiddleVol < 1) {
                    this.m_stBasicInfo.iMiddleVol = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_ParkingguideLinesparkview /* -1609956550 */:
                bArr[2] = 37;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_PowerMirrors /* -1609956547 */:
                bArr[2] = 44;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_PowerSteering /* -1609956544 */:
                bArr[2] = 35;
                int i16 = this.m_stBasicInfo.iPowerSteering - 1;
                bArr[3] = (byte) (i16 >= 0 ? i16 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_PowerTailgate /* -1609956542 */:
                bArr[2] = 46;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_PowerUnit /* -1609956541 */:
                sendCarSetKey(58, 0);
                break;
            case R.id.BtnPrev_PressureUnit /* -1609956539 */:
                sendCarSetKey(56, 0);
                break;
            case R.id.BtnPrev_RearviewMirror /* -1609956525 */:
                bArr[2] = 28;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_SpeedUnit /* -1609956500 */:
                sendCarSetKey(53, 0);
                break;
            case R.id.BtnPrev_Sport /* -1609956499 */:
                bArr[2] = 38;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_StartStop /* -1609956497 */:
                bArr[2] = 43;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_SurroundCarLine /* -1609956492 */:
                sendCarSetKey(52, 0);
                break;
            case R.id.BtnPrev_SuspensionInfor /* -1609956490 */:
                bArr[2] = 48;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_TempUnit /* -1609956488 */:
                sendCarSetKey(57, 0);
                break;
            case R.id.BtnPrev_TireJack /* -1609956485 */:
                bArr[2] = 49;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_TransportMode /* -1609956478 */:
                bArr[2] = 50;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_Treble /* -1609956477 */:
                this.m_stBasicInfo.iTrebleVol--;
                if (this.m_stBasicInfo.iTrebleVol < 1) {
                    this.m_stBasicInfo.iTrebleVol = 1;
                }
                sendAmpData();
                break;
            case R.id.BtnPrev_VolumeAgoParksense /* -1609956474 */:
                bArr[2] = 29;
                int i17 = this.m_stBasicInfo.iVolumeAgoParksense - 1;
                bArr[3] = (byte) (i17 >= 0 ? i17 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_VolumetricUnit /* -1609956473 */:
                sendCarSetKey(55, 0);
                break;
            case R.id.BtnPrev_WheelCalibrationMode /* -1609956471 */:
                bArr[2] = 51;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_WhistleOnRemoteStart /* -1609956470 */:
                bArr[2] = 27;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                bArr[2] = 0;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                bArr[2] = 1;
                int i18 = this.m_stBasicInfo.bParkingAuxiliary - 1;
                bArr[3] = (byte) (i18 >= 0 ? i18 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                bArr[2] = 10;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                bArr[2] = 13;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                bArr[2] = 14;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                bArr[2] = 15;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                bArr[2] = 17;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                bArr[2] = 18;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                bArr[2] = 16;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                bArr[2] = 19;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                bArr[2] = 3;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                bArr[2] = 20;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                bArr[2] = 2;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                bArr[2] = 21;
                int i19 = this.m_stBasicInfo.bEnginePowerOffDelay - 1;
                bArr[3] = (byte) (i19 >= 0 ? i19 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                bArr[2] = 22;
                int i20 = this.m_stBasicInfo.bEngineOffHeadlightOffDelay - 1;
                bArr[3] = (byte) (i20 >= 0 ? i20 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet22 /* -1609956450 */:
                bArr[2] = 12;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                bArr[2] = 4;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                bArr[2] = 5;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                bArr[2] = 6;
                int i21 = this.m_stBasicInfo.bHeadlightOffDelay - 1;
                bArr[3] = (byte) (i21 >= 0 ? i21 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                bArr[2] = 7;
                int i22 = this.m_stBasicInfo.bTurnOnTheHeadlightsWhenTheRemoteControlKeyIsUnlocked - 1;
                bArr[3] = (byte) (i22 >= 0 ? i22 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                bArr[2] = 8;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                bArr[2] = 9;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                bArr[2] = 11;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
        }
    }

    public void sendCarSetKey(int cmd, int key) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) key});
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-1, 1, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void sendAmpData() {
        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 7, (byte) this.m_stBasicInfo.iMainVol, (byte) this.m_stBasicInfo.iBALVol, (byte) this.m_stBasicInfo.iFADVol, (byte) this.m_stBasicInfo.iBassVol, (byte) this.m_stBasicInfo.iMiddleVol, (byte) this.m_stBasicInfo.iTrebleVol, (byte) (((this.m_stBasicInfo.byLoopbacksoundVal << 7) & 128) | this.m_stBasicInfo.byASLVal)});
        setCanSndSet();
        OnRefreshCarSetInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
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
        String str3;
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
        String str4;
        String str5;
        String str6;
        String str7;
        String string46;
        String string47;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        getString(R.string.lb_off);
        if (this.m_stBasicInfo.bTheMeterShowsTheFuelSavingMode) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        int i = this.m_stBasicInfo.bParkingAuxiliary;
        if (i == 1) {
            string2 = getString(R.string.lb_sound);
        } else if (i == 2) {
            string2 = getString(R.string.lb_sound_show);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (this.m_stBasicInfo.bRearViewMirrorReversingAssistAdjustment) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (this.m_stBasicInfo.bRainSensorWiper) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        if (this.m_stBasicInfo.bHillStartAssist) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet4, string5);
        int i2 = this.m_stBasicInfo.bHeadlightOffDelay;
        String str8 = "90s";
        if (i2 == 1) {
            str = "30s";
        } else if (i2 != 2) {
            str = i2 != 3 ? "0s" : "90s";
        } else {
            str = "60s";
        }
        WgtSetText(R.id.ZhongkongSet5, str);
        int i3 = this.m_stBasicInfo.bTurnOnTheHeadlightsWhenTheRemoteControlKeyIsUnlocked;
        if (i3 == 1) {
            str2 = "30s";
        } else if (i3 != 2) {
            str2 = i3 != 3 ? "0s" : "90s";
        } else {
            str2 = "60s";
        }
        WgtSetText(R.id.ZhongkongSet6, str2);
        if (this.m_stBasicInfo.bStartTheWiperToTurnOnTheHeadlightsAutomatically) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet7, string6);
        if (this.m_stBasicInfo.bHighBeamAssist) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet8, string7);
        if (this.m_stBasicInfo.bDaytimeRunningLamps) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet9, string8);
        if (this.m_stBasicInfo.bHeadlightFollower) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet10, string9);
        if (this.m_stBasicInfo.bTheCarLightsFlashWhenLocked) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet11, string10);
        if (this.m_stBasicInfo.bAutomaticPadlock) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet12, string11);
        if (this.m_stBasicInfo.bAutoUnlocking) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet13, string12);
        if (this.m_stBasicInfo.bKeylessEntry) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet14, string13);
        if (this.m_stBasicInfo.bIntelligentKeyPersonalizedSettings) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet15, string14);
        if (this.m_stBasicInfo.bPressTheKeyOnceToUnlockIt) {
            string15 = getString(R.string.lb_driver_door);
        } else {
            string15 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.ZhongkongSet16, string15);
        if (this.m_stBasicInfo.bTurnOnHeatingAssist) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet17, string16);
        WgtSetText(R.id.ZhongkongSet18, this.m_stBasicInfo.bDistanceUnit ? "mil" : "km");
        if (this.m_stBasicInfo.bEasyAccessToSeats) {
            string17 = getString(R.string.lb_on);
        } else {
            string17 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet19, string17);
        int i4 = this.m_stBasicInfo.bEnginePowerOffDelay;
        if (i4 == 1) {
            str3 = "45s";
        } else if (i4 != 2) {
            str3 = i4 != 3 ? "0s" : "10min";
        } else {
            str3 = "5min";
        }
        WgtSetText(R.id.ZhongkongSet20, str3);
        int i5 = this.m_stBasicInfo.bEngineOffHeadlightOffDelay;
        if (i5 == 1) {
            str8 = "30s";
        } else if (i5 == 2) {
            str8 = "60s";
        } else if (i5 != 3) {
            str8 = "0s";
        }
        WgtSetText(R.id.ZhongkongSet21, str8);
        WgtSetText(R.id.ZhongkongSet22, this.m_stBasicInfo.bLanguage != 1 ? "中文" : "English");
        if (this.m_stBasicInfo.bLockcarhorn) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLockcarhorn, string18);
        if (this.m_stBasicInfo.bWhistleOnRemoteStart) {
            string19 = getString(R.string.lb_on);
        } else {
            string19 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvWhistleOnRemoteStart, string19);
        if (this.m_stBasicInfo.bDimmingRearviewMirror) {
            string20 = getString(R.string.lb_on);
        } else {
            string20 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearviewMirror, string20);
        if (this.m_stBasicInfo.bForwardWarningAutomaticBraking) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvForwardwarningautomaticbraking, string21);
        if (this.m_stBasicInfo.bForwardCollisionWarning) {
            string22 = getString(R.string.lb_far);
        } else {
            string22 = getString(R.string.lb_near);
        }
        WgtSetText(R.id.TvForwardcollisionwarning, string22);
        if (this.m_stBasicInfo.bParkingGuideLinesParkview) {
            string23 = getString(R.string.lb_on);
        } else {
            string23 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvParkingguideLinesparkview, string23);
        if (this.m_stBasicInfo.bSport) {
            string24 = getString(R.string.lb_on);
        } else {
            string24 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSport, string24);
        if (this.m_stBasicInfo.bLaneDepartureWarning) {
            string25 = getString(R.string.lb_on);
        } else {
            string25 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLaneDepartureWarning, string25);
        if (this.m_stBasicInfo.bForwardCollisionWarning2) {
            string26 = getString(R.string.lb_on);
        } else {
            string26 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvForwardCollisionWarning2, string26);
        if (this.m_stBasicInfo.bPKey) {
            string27 = getString(R.string.lb_on);
        } else {
            string27 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPKey, string27);
        int i6 = this.m_stBasicInfo.iVolumeAgoParksense;
        if (i6 == 1) {
            string28 = getString(R.string.lbl_mi);
        } else if (i6 == 2) {
            string28 = getString(R.string.lbl_hi);
        } else {
            string28 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvVolumeAgoParksense, string28);
        int i7 = this.m_stBasicInfo.iAfterParksenseVolume;
        if (i7 == 1) {
            string29 = getString(R.string.lbl_mi);
        } else if (i7 == 2) {
            string29 = getString(R.string.lbl_hi);
        } else {
            string29 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvAfterParksenseVolume, string29);
        int i8 = this.m_stBasicInfo.iLanesenseWarning;
        if (i8 == 1) {
            string30 = getString(R.string.lb_medium_light);
        } else if (i8 == 2) {
            string30 = getString(R.string.lb_early);
        } else {
            string30 = getString(R.string.lb_late);
        }
        WgtSetText(R.id.TvLanesenseWarning, string30);
        int i9 = this.m_stBasicInfo.iLanesenseIntensity;
        if (i9 == 1) {
            string31 = getString(R.string.lbl_mi);
        } else if (i9 == 2) {
            string31 = getString(R.string.lbl_hi);
        } else {
            string31 = getString(R.string.lbl_lo);
        }
        WgtSetText(R.id.TvLanesenseIntensity, string31);
        int i10 = this.m_stBasicInfo.iPowerSteering;
        if (i10 == 1) {
            string32 = getString(R.string.lbl_sport);
        } else if (i10 == 2) {
            string32 = getString(R.string.lbl_comfortable);
        } else {
            string32 = getString(R.string.lbl_normal);
        }
        WgtSetText(R.id.TvPowerSteering, string32);
        int i11 = this.m_stBasicInfo.iBusySpotAlert;
        if (i11 == 1) {
            string33 = getString(R.string.lb_factory_light);
        } else if (i11 == 2) {
            string33 = getString(R.string.lbl_light_with_alarm);
        } else {
            string33 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvBusySpotAlert, string33);
        if (this.m_stBasicInfo.bStartStop) {
            string34 = getString(R.string.lb_on);
        } else {
            string34 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvStartStop, string34);
        if (this.m_stBasicInfo.bPowerMirrors) {
            string35 = getString(R.string.lb_on);
        } else {
            string35 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPowerMirrors, string35);
        if (this.m_stBasicInfo.bFrontSensorDriving) {
            string36 = getString(R.string.lb_on);
        } else {
            string36 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontSensorDriving, string36);
        if (this.m_stBasicInfo.bPowerTailgate) {
            string37 = getString(R.string.lb_on);
        } else {
            string37 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPowerTailgate, string37);
        if (this.m_stBasicInfo.bOnOffAutomaticallyAdjust) {
            string38 = getString(R.string.lb_on);
        } else {
            string38 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoAdjust, string38);
        if (this.m_stBasicInfo.bSuspensionInforDisplay) {
            string39 = getString(R.string.lbl_warning);
        } else {
            string39 = getString(R.string.lbl_all);
        }
        WgtSetText(R.id.TvSuspensionInfor, string39);
        if (this.m_stBasicInfo.bTireJack) {
            string40 = getString(R.string.lb_on);
        } else {
            string40 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTireJack, string40);
        if (this.m_stBasicInfo.bTransportMode) {
            string41 = getString(R.string.lb_on);
        } else {
            string41 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTransportMode, string41);
        if (this.m_stBasicInfo.bWheelCalibrationMode) {
            string42 = getString(R.string.lb_on);
        } else {
            string42 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvWheelCalibrationMode, string42);
        if (this.m_stBasicInfo.bCarDoorAlarm) {
            string43 = getString(R.string.lb_on);
        } else {
            string43 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDoorAlarm, string43);
        if (this.m_stBasicInfo.bLoweringAngleHeadlight) {
            string44 = getString(R.string.lb_on);
        } else {
            string44 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLowerHeadlightAngle, string44);
        if (this.m_stBasicInfo.bSurroundCarGuidanceLine) {
            string45 = getString(R.string.lb_on);
        } else {
            string45 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSurroundCarLine, string45);
        WgtSetText(R.id.TvSpeedUnit, this.m_stBasicInfo.bSpeedUnit ? "mph" : "km/h");
        if (this.m_stBasicInfo.iFuelUnit == 1) {
            str4 = "l/100km";
        } else if (this.m_stBasicInfo.iFuelUnit == 2) {
            str4 = "mpg(uk)";
        } else {
            str4 = this.m_stBasicInfo.iFuelUnit == 3 ? "mpg(us)" : "km/l";
        }
        WgtSetText(R.id.TvFuelUnit, str4);
        if (this.m_stBasicInfo.iVolumetricUnit == 1) {
            str5 = "gal(uk)";
        } else {
            str5 = this.m_stBasicInfo.iVolumetricUnit == 2 ? "gal(us)" : "L";
        }
        WgtSetText(R.id.TvVolumetricUnit, str5);
        if (this.m_stBasicInfo.iPressureUnit == 1) {
            str6 = "bar";
        } else {
            str6 = this.m_stBasicInfo.iPressureUnit == 2 ? "psi" : "kpa";
        }
        WgtSetText(R.id.TvPressureUnit, str6);
        WgtSetText(R.id.TvTempUnit, this.m_stBasicInfo.bTempUnit ? "f" : "c");
        if (this.m_stBasicInfo.iPowerUnit == 1) {
            str7 = "hp(uk)";
        } else {
            str7 = this.m_stBasicInfo.iPowerUnit == 2 ? "hp(us)" : "kw";
        }
        WgtSetText(R.id.TvPowerUnit, str7);
        WgtSetText(R.id.TvFADVol, (this.m_stBasicInfo.iFADVol - 10) + "");
        WgtSetText(R.id.TvBALVol, (this.m_stBasicInfo.iBALVol - 10) + "");
        if (this.m_stBasicInfo.byASLVal == 0) {
            string46 = getString(R.string.lb_off);
        } else {
            string46 = this.m_stBasicInfo.byASLVal + "";
        }
        WgtSetText(R.id.TvASLVal, string46);
        WgtSetText(R.id.TvBass, (this.m_stBasicInfo.iBassVol - 10) + "");
        WgtSetText(R.id.TvTreble, (this.m_stBasicInfo.iTrebleVol - 10) + "");
        WgtSetText(R.id.TvMiddle, (this.m_stBasicInfo.iMiddleVol - 10) + "");
        WgtSetText(R.id.TvMainVol, this.m_stBasicInfo.iMainVol + "");
        if (this.m_stBasicInfo.byLoopbacksoundVal == 0) {
            string47 = getString(R.string.lb_off);
        } else {
            string47 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.TvLoopbacksound, string47);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        this.m_stBasicInfo = ChryslerCan.GetstBasicInfo();
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 25);
            this.m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            this.m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            this.m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            this.m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            this.m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            this.m_stBasicInfo.byASLVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            this.m_stBasicInfo.byLoopbacksoundVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
        }
    }

    public void setCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, this.m_stBasicInfo.iMainVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, this.m_stBasicInfo.iBALVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, this.m_stBasicInfo.iFADVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, this.m_stBasicInfo.iBassVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, this.m_stBasicInfo.iMiddleVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, this.m_stBasicInfo.iTrebleVol + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, this.m_stBasicInfo.byASLVal + "");
            this.mProvider.updateRecord(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, this.m_stBasicInfo.byLoopbacksoundVal + "");
        }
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
