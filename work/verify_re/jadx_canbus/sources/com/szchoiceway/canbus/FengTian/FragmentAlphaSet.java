package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
public class FragmentAlphaSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentAlphaSet";
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    private View mView = null;
    private Button mBtnEsp = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentAlphaSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentAlphaSet.this.GetstBasicInfo();
            FragmentAlphaSet.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 38, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_alphad_carset, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26, R.id.BtnPrev_AutomaticDoorLock, R.id.BtnNext_AutomaticDoorLock, R.id.BtnPrev_AutomaticDoorUnlock, R.id.BtnNext_AutomaticDoorUnlock, R.id.BtnPrev_ZhongkongSet27, R.id.BtnNext_ZhongkongSet27, R.id.BtnPrev_AutoIntExtAirSensor, R.id.BtnNext_AutoIntExtAirSensor, R.id.BtnPrev_DrivingSeatCar, R.id.BtnNext_DrivingSeatCar};
        for (int i = 0; i < 64; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.BtnNext_AutoIntExtAirSensor /* -1609957152 */:
                int i = m_stBasicInfo.iAutomaticAirSensorSensitivity + 1;
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) (i <= 6 ? i : 6)});
                break;
            case R.id.BtnNext_DrivingSeatCar /* -1609957086 */:
                int i2 = m_stBasicInfo.bDriversSeatEasyExit + 1;
                if (i2 > 2) {
                    i2 = 2;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i2});
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                int i3 = m_stBasicInfo.bAutoLockbySpeed + 1;
                if (i3 > 1) {
                    i3 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i3});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                int i4 = m_stBasicInfo.bAutoLockbyshiftFromP + 1;
                if (i4 > 1) {
                    i4 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i4});
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                int i5 = m_stBasicInfo.bZhiNengDoorLock + 1;
                if (i5 > 1) {
                    i5 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 15, (byte) i5});
                break;
            case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                int i6 = m_stBasicInfo.bDriverDoorUnLock + 1;
                if (i6 > 1) {
                    i6 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 14, (byte) i6});
                break;
            case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                int i7 = m_stBasicInfo.bKeyPressUnlock + 1;
                if (i7 > 1) {
                    i7 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 13, (byte) i7});
                break;
            case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                int i8 = m_stBasicInfo.bLockUnlockFeekBackByLights + 1;
                if (i8 > 1) {
                    i8 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 17, (byte) i8});
                break;
            case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                int i9 = m_stBasicInfo.bAcAutoShift + 1;
                if (i9 > 1) {
                    i9 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 18, (byte) i9});
                break;
            case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                int i10 = m_stBasicInfo.bIntOutAUTOshift + 1;
                if (i10 > 1) {
                    i10 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 19, (byte) i10});
                break;
            case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                int i11 = m_stBasicInfo.bySetCarlightofftime + 1;
                if (i11 > 3) {
                    i11 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i11});
                break;
            case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                int i12 = m_stBasicInfo.byAutoRelockTimer + 1;
                if (i12 > 3) {
                    i12 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i12});
                break;
            case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                int i13 = m_stBasicInfo.bRadarShowOn + 1;
                if (i13 > 1) {
                    i13 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 22, (byte) i13});
                break;
            case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                int i14 = m_stBasicInfo.bRadarDistanceFar + 1;
                if (i14 > 1) {
                    i14 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i14});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                int i15 = m_stBasicInfo.bRemotepressUnlock + 1;
                if (i15 > 1) {
                    i15 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i15});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i16 = m_stBasicInfo.bDatimeRunninglights + 1;
                if (i16 > 1) {
                    i16 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, (byte) i16});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                int i17 = m_stBasicInfo.bBtnHybrid + 1;
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i18 = m_stBasicInfo.byLockUnlockFeekBackTone + 1;
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) (i18 <= 6 ? i18 : 6)});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i19 = m_stBasicInfo.byHeadLampsOnSensitivity + 1;
                if (i19 > 4) {
                    i19 = 4;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i19});
                break;
            case R.id.BtnPrev_AutoIntExtAirSensor /* -1609956681 */:
                int i20 = m_stBasicInfo.iAutomaticAirSensorSensitivity - 1;
                if (i20 < 0) {
                    i20 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i20});
                break;
            case R.id.BtnPrev_DrivingSeatCar /* -1609956616 */:
                int i21 = m_stBasicInfo.bDriversSeatEasyExit - 1;
                if (i21 < 0) {
                    i21 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i21});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                int i22 = m_stBasicInfo.bAutoLockbySpeed - 1;
                if (i22 < 0) {
                    i22 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i22});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                int i23 = m_stBasicInfo.bRemotepressUnlock - 1;
                if (i23 < 0) {
                    i23 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i23});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i24 = m_stBasicInfo.bDatimeRunninglights - 1;
                if (i24 < 0) {
                    i24 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, (byte) i24});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                int i25 = m_stBasicInfo.bBtnHybrid - 1;
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i26 = m_stBasicInfo.byLockUnlockFeekBackTone - 1;
                if (i26 < 0) {
                    i26 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) i26});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i27 = m_stBasicInfo.byHeadLampsOnSensitivity - 1;
                if (i27 < 0) {
                    i27 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i27});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_AutomaticDoorLock /* -1609957134 */:
                        int i28 = m_stBasicInfo.bAutomaticDoorLock + 1;
                        if (i28 > 2) {
                            i28 = 2;
                        }
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i28});
                        break;
                    case R.id.BtnNext_AutomaticDoorUnlock /* -1609957133 */:
                        int i29 = m_stBasicInfo.bAutomaticDoorUnlock + 1;
                        if (i29 > 2) {
                            i29 = 2;
                        }
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i29});
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                int i30 = m_stBasicInfo.bAutoLockbyshiftToP + 1;
                                if (i30 > 1) {
                                    i30 = 1;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i30});
                                break;
                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                int i31 = m_stBasicInfo.byRadarVolVal + 1;
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) (i31 <= 5 ? i31 : 5)});
                                break;
                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                int i32 = m_stBasicInfo.iAfterCameraGuideLine + 1;
                                if (i32 > 2) {
                                    i32 = 2;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, (byte) i32});
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                                        int i33 = m_stCarWarnVolVal.iVolVal + 1;
                                        int i34 = i33 > 15 ? 15 : i33;
                                        m_stCarWarnVolVal.iVolVal = i34;
                                        SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i34});
                                        break;
                                    case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                                        int i35 = m_stBasicInfo.bUnitMeasurement + 1;
                                        if (i35 > 1) {
                                            i35 = 1;
                                        }
                                        m_stBasicInfo.bUnitMeasurement = i35;
                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i35});
                                        if (this.mProvider != null) {
                                            this.mProvider.updateRecord(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement + "");
                                        }
                                        break;
                                    case R.id.BtnNext_ZhongkongSet25 /* -1609956912 */:
                                        int i36 = m_stBasicInfo.byLanSet + 1;
                                        if (this.mLogoType == 136 || this.mLogoType == 137) {
                                            if (i36 > 2) {
                                                i36 = 2;
                                            }
                                        } else if (i36 > 1) {
                                            i36 = 1;
                                        }
                                        byte b = (byte) i36;
                                        m_stBasicInfo.byLanSet = b;
                                        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 36, b};
                                        if (this.mLogoType == 136 || this.mLogoType == 137) {
                                            if (m_stBasicInfo.byLanSet == 1) {
                                                bArr[3] = 17;
                                            } else if (m_stBasicInfo.byLanSet == 2) {
                                                bArr[3] = 18;
                                            } else {
                                                bArr[3] = 16;
                                            }
                                        }
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.BtnNext_ZhongkongSet26 /* -1609956911 */:
                                        int i37 = m_stBasicInfo.bFrontRadarDistanceFar + 1;
                                        if (i37 > 1) {
                                            i37 = 1;
                                        }
                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i37});
                                        break;
                                    case R.id.BtnNext_ZhongkongSet27 /* -1609956910 */:
                                        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0) + 1;
                                        if (recordInteger > 8) {
                                            recordInteger = 8;
                                        }
                                        byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 39, 1};
                                        bArr2[3] = (byte) recordInteger;
                                        SendCmdLstToCanbus(bArr2);
                                        this.mProvider.updateRecord(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, "" + recordInteger);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                                int i38 = m_stBasicInfo.byHeadlampsAutotimer + 1;
                                                if (i38 > 3) {
                                                    i38 = 3;
                                                }
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i38});
                                                break;
                                            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                                int i39 = m_stBasicInfo.bZhiNengLockOnKeyRun + 1;
                                                if (i39 > 1) {
                                                    i39 = 1;
                                                }
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 16, (byte) i39});
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnPrev_AutomaticDoorLock /* -1609956663 */:
                                                        int i40 = m_stBasicInfo.bAutomaticDoorLock - 1;
                                                        if (i40 < 0) {
                                                            i40 = 0;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i40});
                                                        break;
                                                    case R.id.BtnPrev_AutomaticDoorUnlock /* -1609956662 */:
                                                        int i41 = m_stBasicInfo.bAutomaticDoorUnlock - 1;
                                                        if (i41 < 0) {
                                                            i41 = 0;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i41});
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                                                int i42 = m_stBasicInfo.bAutoLockbyshiftFromP - 1;
                                                                if (i42 < 0) {
                                                                    i42 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i42});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                                                int i43 = m_stBasicInfo.bZhiNengDoorLock - 1;
                                                                if (i43 < 0) {
                                                                    i43 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 15, (byte) i43});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                                                int i44 = m_stBasicInfo.bDriverDoorUnLock - 1;
                                                                if (i44 < 0) {
                                                                    i44 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 14, (byte) i44});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                                                int i45 = m_stBasicInfo.bKeyPressUnlock - 1;
                                                                if (i45 < 0) {
                                                                    i45 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 13, (byte) i45});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                                                int i46 = m_stBasicInfo.bLockUnlockFeekBackByLights - 1;
                                                                if (i46 < 0) {
                                                                    i46 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 17, (byte) i46});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                                                int i47 = m_stBasicInfo.bAcAutoShift - 1;
                                                                if (i47 < 0) {
                                                                    i47 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 18, (byte) i47});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                                                int i48 = m_stBasicInfo.bIntOutAUTOshift - 1;
                                                                if (i48 < 0) {
                                                                    i48 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 19, (byte) i48});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                                                int i49 = m_stBasicInfo.bySetCarlightofftime - 1;
                                                                if (i49 < 0) {
                                                                    i49 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i49});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                                                int i50 = m_stBasicInfo.byAutoRelockTimer - 1;
                                                                if (i50 < 0) {
                                                                    i50 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i50});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                                                int i51 = m_stBasicInfo.bRadarShowOn - 1;
                                                                if (i51 < 0) {
                                                                    i51 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 22, (byte) i51});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                                                int i52 = m_stBasicInfo.bRadarDistanceFar - 1;
                                                                if (i52 < 0) {
                                                                    i52 = 0;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i52});
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                                                        int i53 = m_stBasicInfo.bAutoLockbyshiftToP - 1;
                                                                        if (i53 < 0) {
                                                                            i53 = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i53});
                                                                        break;
                                                                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                                                        int i54 = m_stBasicInfo.byRadarVolVal - 1;
                                                                        if (i54 < 1) {
                                                                            i54 = 1;
                                                                        }
                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) i54});
                                                                        break;
                                                                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                                                        int i55 = m_stBasicInfo.iAfterCameraGuideLine - 1;
                                                                        if (i55 < 0) {
                                                                            i55 = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, (byte) i55});
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                                                                                int i56 = m_stCarWarnVolVal.iVolVal - 1;
                                                                                if (i56 < 0) {
                                                                                    i56 = 0;
                                                                                }
                                                                                m_stCarWarnVolVal.iVolVal = i56;
                                                                                SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i56});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                                                                                int i57 = m_stBasicInfo.bUnitMeasurement - 1;
                                                                                if (i57 < 0) {
                                                                                    i57 = 0;
                                                                                }
                                                                                m_stBasicInfo.bUnitMeasurement = i57;
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i57});
                                                                                if (this.mProvider != null) {
                                                                                    this.mProvider.updateRecord(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement + "");
                                                                                }
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet25 /* -1609956447 */:
                                                                                int i58 = m_stBasicInfo.byLanSet - 1;
                                                                                if (i58 < 0) {
                                                                                    i58 = 0;
                                                                                }
                                                                                byte b2 = (byte) i58;
                                                                                m_stBasicInfo.byLanSet = b2;
                                                                                byte[] bArr3 = {EventUtils.CMD_SYS_RTC_TIME, 2, 36, b2};
                                                                                if (this.mLogoType == 136 || this.mLogoType == 137) {
                                                                                    if (m_stBasicInfo.byLanSet == 1) {
                                                                                        bArr3[3] = 17;
                                                                                    } else if (m_stBasicInfo.byLanSet == 2) {
                                                                                        bArr3[3] = 18;
                                                                                    } else {
                                                                                        bArr3[3] = 16;
                                                                                    }
                                                                                }
                                                                                SendCmdLstToCanbus(bArr3);
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet26 /* -1609956446 */:
                                                                                int i59 = m_stBasicInfo.bFrontRadarDistanceFar - 1;
                                                                                if (i59 < 0) {
                                                                                    i59 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i59});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet27 /* -1609956445 */:
                                                                                int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0) - 1;
                                                                                int i60 = recordInteger2 >= 0 ? recordInteger2 : 0;
                                                                                byte[] bArr4 = {EventUtils.CMD_SYS_RTC_TIME, 2, 39, 0};
                                                                                bArr4[3] = (byte) i60;
                                                                                SendCmdLstToCanbus(bArr4);
                                                                                this.mProvider.updateRecord(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, i60 + "");
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                                                                                        int i61 = m_stBasicInfo.byHeadlampsAutotimer - 1;
                                                                                        if (i61 < 0) {
                                                                                            i61 = 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i61});
                                                                                        break;
                                                                                    case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                                                                                        int i62 = m_stBasicInfo.bZhiNengLockOnKeyRun - 1;
                                                                                        if (i62 < 0) {
                                                                                            i62 = 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 16, (byte) i62});
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        OnRefreshCarSetInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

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
        String string16;
        String string17;
        String string18;
        String string19;
        String str;
        String string20;
        getString(R.string.lb_off);
        if (m_stBasicInfo.bAutoLockbySpeed == 1) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        String str2 = TAG;
        Log.i(str2, "m_stBasicInfo.bAutoLockbySpeed = " + m_stBasicInfo.bAutoLockbySpeed);
        if (m_stBasicInfo.bAutoLockbyshiftFromP == 1) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        Log.i(str2, "m_stBasicInfo.bAutoLockbyshiftFromP = " + m_stBasicInfo.bAutoLockbyshiftFromP);
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (m_stBasicInfo.bAutoLockbyshiftToP == 1) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (m_stBasicInfo.bRemotepressUnlock == 1) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        if (m_stBasicInfo.bDatimeRunninglights == 1) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet4, string5);
        if (m_stBasicInfo.bBtnHybrid == 1) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet5, string6);
        WgtSetText(R.id.ZhongkongSet6, m_stBasicInfo.byLockUnlockFeekBackTone + "");
        WgtSetText(R.id.ZhongkongSet7, m_stBasicInfo.byHeadLampsOnSensitivity + "");
        int i = m_stBasicInfo.byHeadlampsAutotimer;
        if (i == 0) {
            string7 = getString(R.string.lb_off);
        } else if (i == 1) {
            string7 = getString(R.string.lb_30s);
        } else if (i == 2) {
            string7 = getString(R.string.lb_60s);
        } else if (i == 3) {
            string7 = getString(R.string.lb_90s);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet8, string7);
        if (m_stBasicInfo.bZhiNengLockOnKeyRun == 1) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet9, string8);
        if (m_stBasicInfo.bZhiNengDoorLock == 1) {
            string9 = getString(R.string.lb_driver_door);
        } else {
            string9 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.ZhongkongSet10, string9);
        if (m_stBasicInfo.bDriverDoorUnLock == 1) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet11, string10);
        if (m_stBasicInfo.bKeyPressUnlock == 1) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet12, string11);
        if (m_stBasicInfo.bLockUnlockFeekBackByLights == 1) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet13, string12);
        if (m_stBasicInfo.bAcAutoShift == 1) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet14, string13);
        if (m_stBasicInfo.bIntOutAUTOshift == 1) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet15, string14);
        int i2 = m_stBasicInfo.bySetCarlightofftime;
        if (i2 == 0) {
            string15 = getString(R.string.lb_off);
        } else if (i2 == 1) {
            string15 = getString(R.string.lb_7_5s);
        } else if (i2 == 2) {
            string15 = getString(R.string.lb_15s);
        } else if (i2 == 3) {
            string15 = getString(R.string.lb_30s);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet16, string15);
        int i3 = m_stBasicInfo.byAutoRelockTimer;
        if (i3 == 0) {
            string15 = getString(R.string.lb_off);
        } else if (i3 == 1) {
            string15 = getString(R.string.lb_30s);
        } else if (i3 == 2) {
            string15 = getString(R.string.lb_60s);
        } else if (i3 == 3) {
            string15 = getString(R.string.lb_120s);
        }
        WgtSetText(R.id.ZhongkongSet17, string15);
        if (m_stBasicInfo.bRadarShowOn == 1) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet18, string16);
        if (m_stBasicInfo.bRadarDistanceFar == 1) {
            string17 = getString(R.string.lb_far);
        } else {
            string17 = getString(R.string.lb_near);
        }
        WgtSetText(R.id.ZhongkongSet19, string17);
        String string21 = m_stBasicInfo.byRadarVolVal + "";
        WgtSetText(R.id.ZhongkongSet20, string21);
        if (m_stBasicInfo.iAfterCameraGuideLine == 0) {
            string21 = getString(R.string.lbl_static_trajectory);
        } else if (m_stBasicInfo.iAfterCameraGuideLine == 1) {
            string21 = getString(R.string.lbl_dynamic_trajectory);
        } else if (m_stBasicInfo.iAfterCameraGuideLine == 2) {
            string21 = getString(R.string.lbl_warning_line);
        }
        WgtSetText(R.id.ZhongkongSet21, string21);
        if (this.mProvider != null) {
            m_stBasicInfo.bUnitMeasurement = this.mProvider.getRecordInteger(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement);
        }
        WgtSetText(R.id.ZhongkongSet24, m_stBasicInfo.bUnitMeasurement == 1 ? "MPG" : "L/100KM");
        if (this.mLogoType == 136 || this.mLogoType == 137) {
            if (m_stBasicInfo.byLanSet == 1) {
                string18 = getString(R.string.lbl_french);
            } else if (m_stBasicInfo.byLanSet == 2) {
                string18 = getString(R.string.lbl_spanish);
            } else {
                string18 = getString(R.string.lbl_english);
            }
        } else if (m_stBasicInfo.byLanSet == 1) {
            string18 = getString(R.string.lbl_english);
        } else {
            string18 = getString(R.string.lbl_chinese);
        }
        WgtSetText(R.id.ZhongkongSet25, string18);
        if (m_stBasicInfo.bFrontRadarDistanceFar == 1) {
            string19 = getString(R.string.lb_far);
        } else {
            string19 = getString(R.string.lb_near);
        }
        WgtSetText(R.id.ZhongkongSet26, string19);
        switch (this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0)) {
            case 0:
                string19 = "2.0";
                break;
            case 1:
                string19 = "3.0";
                break;
            case 2:
                string19 = "14 prado Auto";
                break;
            case 3:
                string19 = "14 prado AC";
                break;
            case 4:
                string19 = "IS GS HI";
                break;
            case 5:
                string19 = "IS GS LO";
                break;
            case 6:
                string19 = "11 RX270";
                break;
            case 7:
                string19 = "11 Cruiser";
                break;
            case 8:
                string19 = "18 Cruiser";
                break;
        }
        WgtSetText(R.id.ZhongkongSet27, string19);
        String str3 = "OFF";
        if (m_stBasicInfo.bAutomaticDoorLock == 1) {
            str = "By Shift From P";
        } else {
            str = m_stBasicInfo.bAutomaticDoorLock == 2 ? "By Speed" : "OFF";
        }
        WgtSetText(R.id.TvAutomaticDoorLock, str);
        if (m_stBasicInfo.bAutomaticDoorUnlock == 1) {
            str3 = "By Driver Door";
        } else if (m_stBasicInfo.bAutomaticDoorUnlock == 2) {
            str3 = "By Shift To P";
        }
        WgtSetText(R.id.TvAutomaticDoorUnlock, str3);
        WgtSetText(R.id.TvAutoIntExtAirSensor, (m_stBasicInfo.iAutomaticAirSensorSensitivity + 1) + "");
        if (m_stBasicInfo.bDriversSeatEasyExit == 1) {
            string20 = getString(R.string.lb_normal);
        } else if (m_stBasicInfo.bDriversSeatEasyExit == 2) {
            string20 = getString(R.string.lbl_small);
        } else {
            string20 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDrivingSeatCar, string20);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = LuZhengAlphaCan.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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
