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
import androidx.core.view.ViewCompat;
import com.opensource.svgaplayer.BuildConfig;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCamrySet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentCamrySet";
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    private View mView = null;
    private Button mBtnEsp = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentCamrySet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCamrySet.this.GetstBasicInfo();
            FragmentCamrySet.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 83, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mCustomerType == 53 && (this.mLogoType == 137 || this.mLogoType == 138 || this.mLogoType == 136 || this.mLogoType == 182 || this.mLogoType == 183)) {
            return inflater.inflate(R.layout.fragment_camry_set_tantu_siyi, (ViewGroup) null, false);
        }
        if (this.mCarType == 182 || this.mCarType == 183) {
            return inflater.inflate(R.layout.fragment_camry_set_highlander, (ViewGroup) null, false);
        }
        if (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137) {
            return inflater.inflate(R.layout.fragment_camry_set_tantu, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_camry_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        View viewFindViewById;
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26, R.id.BtnPrev_ZhongkongSet28, R.id.BtnNext_ZhongkongSet28, R.id.BtnPrev_ZhongkongSet29, R.id.BtnNext_ZhongkongSet29, R.id.BtnPrev_ZhongkongSet30, R.id.BtnNext_ZhongkongSet30, R.id.BtnPrev_ZhongkongSet31, R.id.BtnNext_ZhongkongSet31, R.id.BtnPrev_ZhongkongSet32, R.id.BtnNext_ZhongkongSet32, R.id.BtnPrev_ZhongkongSet33, R.id.BtnNext_ZhongkongSet33, R.id.BtnPrev_ZhongkongSet34, R.id.BtnNext_ZhongkongSet34, R.id.BtnPrev_ZhongkongSet35, R.id.BtnNext_ZhongkongSet35, R.id.BtnPrev_ZhongkongSet36, R.id.BtnNext_ZhongkongSet36, R.id.btnESP, R.id.btnSave, R.id.BtnPrev_AutomaticDoorLock, R.id.BtnNext_AutomaticDoorLock, R.id.BtnPrev_AutomaticDoorUnlock, R.id.BtnNext_AutomaticDoorUnlock, R.id.BtnPrev_LanguangeSet, R.id.BtnNext_LanguangeSet, R.id.BtnPrev_Snow, R.id.BtnNext_Snow, R.id.BtnPrev_DrivingMode, R.id.BtnNext_DrivingMode, R.id.BtnPrev_RangingRadar, R.id.BtnNext_RangingRadar, R.id.BtnPrev_PreCashSafe, R.id.BtnNext_PreCashSafe, R.id.BtnPrev_StartStop, R.id.BtnNext_StartStop, R.id.BtnPrev_AutoStartStop, R.id.BtnNext_AutoStartStop, R.id.BtnPrev_RearDoorAdjustment, R.id.BtnNext_RearDoorAdjustment, R.id.BtnPrev_MicSelect, R.id.BtnNext_MicSelect, R.id.BtnNext_GyroCalibration, R.id.BtnPrev_ExteriorLights, R.id.BtnNext_ExteriorLights, R.id.BtnPrev_TrajectoryType, R.id.BtnNext_TrajectoryType};
        for (int i = 0; i < 101; i++) {
            View viewFindViewById2 = this.mView.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        this.mBtnEsp = (Button) this.mView.findViewById(R.id.btnESP);
        if (this.mLogoType == 25 || this.mLogoType == 24) {
            View viewFindViewById3 = this.mView.findViewById(R.id.reBadaoAdd);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
        } else if (this.mCarType == 80 || this.mCarType == 81) {
            View viewFindViewById4 = this.mView.findViewById(R.id.liHuangguanAdd);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            View viewFindViewById5 = this.mView.findViewById(R.id.reBadaoAdd);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
        }
        if (this.mLogoType == 137 || this.mLogoType == 138 || this.mLogoType == 136 || this.mLogoType == 182 || this.mLogoType == 183 || ((this.mAirSupplierID == 12 || this.mAirSupplierID == 26) && this.mLogoType == 277)) {
            View viewFindViewById6 = this.mView.findViewById(R.id.liTantuAdd);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
            this.mProvider.getRecordInteger("Sys_CarInfor_ID", 0);
            View viewFindViewById7 = this.mView.findViewById(R.id.liTantu19);
            Log.i(TAG, "initView liTantu19: " + viewFindViewById7);
            if (this.mLogoType != 182 && this.mLogoType != 183 && viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
            if (this.mAirSupplierID == 12 || this.mAirSupplierID == 26) {
                View viewFindViewById8 = view.findViewById(R.id.layWirelessDoorShow);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(0);
                }
                View viewFindViewById9 = view.findViewById(R.id.layAutoLockShow);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setVisibility(0);
                }
            }
            if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                View viewFindViewById10 = view.findViewById(R.id.layWirelessDoorShow);
                if (viewFindViewById10 != null) {
                    viewFindViewById10.setVisibility(0);
                }
                View viewFindViewById11 = view.findViewById(R.id.layMicSelectShow);
                if (viewFindViewById11 != null) {
                    viewFindViewById11.setVisibility(0);
                }
            }
        }
        if (this.mAirSupplierID != 17 || (viewFindViewById = view.findViewById(R.id.reLzLkssAdd)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:331:0x0789  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int id = view.getId();
        switch (id) {
            case R.id.BtnNext_AutoStartStop /* -1609957137 */:
            case R.id.BtnPrev_AutoStartStop /* -1609956666 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 8, 0});
                break;
            case R.id.BtnNext_DrivingMode /* -1609957087 */:
                int i2 = m_stBasicInfo.bDriverAssistOn + 1;
                if (i2 > 2) {
                    i2 = 2;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, (byte) (i2 - 1), 0});
                break;
            case R.id.BtnNext_ExteriorLights /* -1609957075 */:
                int i3 = m_stBasicInfo.bExteriorLightsAutooffTimer + 1;
                if (i3 > 3) {
                    i3 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 50, (byte) i3});
                break;
            case R.id.BtnNext_GyroCalibration /* -1609957059 */:
                SendCmdLstToCanbus(new byte[]{-35, 2, 2, 0});
                break;
            case R.id.BtnNext_LanguangeSet /* -1609957038 */:
                int i4 = m_stBasicInfo.byLanSet + 1;
                if (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137) {
                    if (this.mAirSupplierID == 25) {
                        if (i4 > 3) {
                            i4 = 3;
                        }
                    } else if (i4 > 2) {
                        i4 = 2;
                    }
                } else if (i4 > 1) {
                    i4 = 1;
                }
                byte b = (byte) i4;
                m_stBasicInfo.byLanSet = b;
                byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 36, b};
                if (this.mAirSupplierID != 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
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
            case R.id.BtnNext_MicSelect /* -1609957023 */:
            case R.id.BtnPrev_MicSelect /* -1609956557 */:
                m_stBasicInfo.bMicSelect = !m_stBasicInfo.bMicSelect;
                SendCmdLstToCanbus(new byte[]{-35, 2, 1, m_stBasicInfo.bMicSelect ? (byte) 1 : (byte) 0});
                break;
            case R.id.BtnNext_PreCashSafe /* -1609957006 */:
            case R.id.BtnPrev_PreCashSafe /* -1609956540 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 5, 0});
                break;
            case R.id.BtnNext_RangingRadar /* -1609956999 */:
            case R.id.BtnPrev_RangingRadar /* -1609956533 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 4, 0});
                break;
            case R.id.BtnNext_RearDoorAdjustment /* -1609956997 */:
                int i5 = m_stBasicInfo.iRearDoorAdjustment + 1;
                if (i5 > 4) {
                    i5 = 4;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 35, (byte) i5});
                break;
            case R.id.BtnNext_Snow /* -1609956971 */:
            case R.id.BtnPrev_Snow /* -1609956505 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 3, 0});
                break;
            case R.id.BtnNext_StartStop /* -1609956963 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 7, 1});
                break;
            case R.id.BtnNext_TrajectoryType /* -1609956944 */:
                int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CAR_TRAJECTORY_TYPE_KEY, 0) + 1;
                if (recordInteger > 3) {
                    recordInteger = 3;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 80, (byte) recordInteger});
                this.mProvider.updateRecord(SysProviderOpt.CAN_CAR_TRAJECTORY_TYPE_KEY, recordInteger + "");
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                int i6 = m_stBasicInfo.bAutoLockbySpeed + 1;
                if (i6 > 1) {
                    i6 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i6});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                int i7 = m_stBasicInfo.bAutoLockbyshiftFromP + 1;
                if (i7 > 1) {
                    i7 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i7});
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                int i8 = m_stBasicInfo.bZhiNengDoorLock + 1;
                if (i8 > 1) {
                    i8 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 15, (byte) i8});
                break;
            case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                int i9 = m_stBasicInfo.bDriverDoorUnLock + 1;
                if (i9 > 1) {
                    i9 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 14, (byte) i9});
                break;
            case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                int i10 = m_stBasicInfo.bKeyPressUnlock + 1;
                if (i10 > 1) {
                    i10 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 13, (byte) i10});
                break;
            case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                int i11 = m_stBasicInfo.bLockUnlockFeekBackByLights + 1;
                if (i11 > 1) {
                    i11 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 17, (byte) i11});
                break;
            case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                int i12 = m_stBasicInfo.bAcAutoShift + 1;
                if (i12 > 1) {
                    i12 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 18, (byte) i12});
                break;
            case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                int i13 = m_stBasicInfo.bIntOutAUTOshift + 1;
                if (i13 > 1) {
                    i13 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 19, (byte) i13});
                break;
            case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                int i14 = m_stBasicInfo.bySetCarlightofftime + 1;
                if (i14 > 3) {
                    i14 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i14});
                break;
            case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                int i15 = m_stBasicInfo.byAutoRelockTimer + 1;
                if (i15 > 3) {
                    i15 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i15});
                break;
            case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                int i16 = m_stBasicInfo.bRadarShowOn + 1;
                if (i16 > 1) {
                    i16 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 22, (byte) i16});
                break;
            case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                int i17 = m_stBasicInfo.bRadarDistanceFar + 1;
                if (i17 > 1) {
                    i17 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i17});
                break;
            case R.id.BtnNext_ZhongkongSet26 /* -1609956911 */:
                int i18 = m_stBasicInfo.bFrontRadarDistanceFar + 1;
                if (i18 > 1) {
                    i18 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i18});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i19 = m_stBasicInfo.bDatimeRunninglights + 1;
                if (i19 > 1) {
                    i19 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, (byte) i19});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                int i20 = m_stBasicInfo.bBtnHybrid + 1;
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i21 = m_stBasicInfo.byLockUnlockFeekBackTone + 1;
                if (this.mAirSupplierID != 25 || (this.mLogoType != 136 && this.mLogoType != 138 && this.mLogoType != 137)) {
                    i = 6;
                    if (i21 <= 6) {
                        i = i21;
                    }
                } else if (i21 > 7) {
                    i = 7;
                } else {
                    i = i21;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i22 = m_stBasicInfo.byHeadLampsOnSensitivity + 1;
                if (i22 > 4) {
                    i22 = 4;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i22});
                break;
            case R.id.BtnPrev_DrivingMode /* -1609956617 */:
                int i23 = m_stBasicInfo.bDriverAssistOn - 1;
                if (i23 <= 0) {
                    i23 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, (byte) (i23 + 1), 0});
                break;
            case R.id.BtnPrev_ExteriorLights /* -1609956606 */:
                int i24 = m_stBasicInfo.bExteriorLightsAutooffTimer - 1;
                if (i24 < 0) {
                    i24 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 50, (byte) i24});
                break;
            case R.id.BtnPrev_LanguangeSet /* -1609956572 */:
                int i25 = m_stBasicInfo.byLanSet - 1;
                if (i25 < 0) {
                    i25 = 0;
                }
                byte b2 = (byte) i25;
                m_stBasicInfo.byLanSet = b2;
                byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 36, b2};
                if (this.mAirSupplierID != 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                    if (m_stBasicInfo.byLanSet == 1) {
                        bArr2[3] = 17;
                    } else if (m_stBasicInfo.byLanSet == 2) {
                        bArr2[3] = 18;
                    } else {
                        bArr2[3] = 16;
                    }
                }
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnPrev_RearDoorAdjustment /* -1609956531 */:
                int i26 = m_stBasicInfo.iRearDoorAdjustment - 1;
                if (i26 < 0) {
                    i26 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 35, (byte) i26});
                break;
            case R.id.BtnPrev_StartStop /* -1609956497 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 7, 0});
                break;
            case R.id.BtnPrev_TrajectoryType /* -1609956479 */:
                int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CAR_TRAJECTORY_TYPE_KEY, 0) - 1;
                if (recordInteger2 < 0) {
                    recordInteger2 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 80, (byte) recordInteger2});
                this.mProvider.updateRecord(SysProviderOpt.CAN_CAR_TRAJECTORY_TYPE_KEY, recordInteger2 + "");
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                int i27 = m_stBasicInfo.bAutoLockbySpeed - 1;
                if (i27 < 0) {
                    i27 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) i27});
                break;
            case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                int i28 = m_stCarWarnVolVal.iVolVal - 1;
                if (i28 < 0) {
                    i28 = 0;
                }
                m_stCarWarnVolVal.iVolVal = i28;
                SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i28});
                break;
            case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                int i29 = m_stBasicInfo.bUnitMeasurement - 1;
                if (i29 < 0) {
                    i29 = 0;
                }
                m_stBasicInfo.bUnitMeasurement = i29;
                byte[] bArr3 = {EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i29};
                if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                    bArr3[2] = 49;
                }
                SendCmdLstToCanbus(bArr3);
                if (this.mProvider != null) {
                    this.mProvider.updateRecord(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement + "");
                }
                break;
            case R.id.BtnPrev_ZhongkongSet26 /* -1609956446 */:
                int i30 = m_stBasicInfo.bFrontRadarDistanceFar - 1;
                if (i30 < 0) {
                    i30 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i30});
                break;
            case R.id.BtnPrev_ZhongkongSet28 /* -1609956444 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 26, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet29 /* -1609956443 */:
                int i31 = m_stBasicInfo.bConvenienceServices - 1;
                if (i31 < 0) {
                    i31 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 40, (byte) i31});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                int i32 = m_stBasicInfo.bRemotepressUnlock - 1;
                if (i32 < 0) {
                    i32 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i32});
                break;
            case R.id.BtnPrev_ZhongkongSet30 /* -1609956440 */:
                byte[] bArr4 = {EventUtils.CMD_SYS_RTC_TIME, 2, 37, 0};
                if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                    bArr4[2] = 48;
                }
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnPrev_ZhongkongSet31 /* -1609956439 */:
                int i33 = m_stBasicInfo.bAutoDoorUnlock - 1;
                if (i33 < 0) {
                    i33 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i33});
                break;
            case R.id.BtnPrev_ZhongkongSet32 /* -1609956438 */:
                int i34 = m_stBasicInfo.bAutoDoorLock - 1;
                if (i34 < 0) {
                    i34 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i34});
                break;
            case R.id.BtnPrev_ZhongkongSet33 /* -1609956437 */:
                int i35 = m_stBasicInfo.bDriversSeatEasyExit - 1;
                if (i35 < 0) {
                    i35 = 0;
                }
                byte[] bArr5 = {EventUtils.CMD_SYS_RTC_TIME, 2, 43, (byte) i35};
                if (this.mAirSupplierID == 25) {
                    bArr5[2] = 51;
                }
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnPrev_ZhongkongSet34 /* -1609956436 */:
                int i36 = m_stBasicInfo.bSmallScreenColorSetting - 1;
                if (i36 < 0) {
                    i36 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i36});
                break;
            case R.id.BtnPrev_ZhongkongSet35 /* -1609956435 */:
                int i37 = m_stBasicInfo.bSmallScreenFuelConsumptionUnit - 1;
                if (i37 < 0) {
                    i37 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 25, (byte) i37});
                break;
            case R.id.BtnPrev_ZhongkongSet36 /* -1609956434 */:
                int i38 = (m_stBasicInfo.bLanguage + 2) - 1;
                if (i38 < 2) {
                    i38 = 2;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 36, (byte) i38});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i39 = m_stBasicInfo.bDatimeRunninglights - 1;
                if (i39 < 0) {
                    i39 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, (byte) i39});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                int i40 = m_stBasicInfo.bBtnHybrid - 1;
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i41 = m_stBasicInfo.byLockUnlockFeekBackTone - 1;
                if (i41 < 0) {
                    i41 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) i41});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i42 = m_stBasicInfo.byHeadLampsOnSensitivity - 1;
                if (i42 < 0) {
                    i42 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i42});
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                int i43 = m_stBasicInfo.byHeadlampsAutotimer - 1;
                if (i43 < 0) {
                    i43 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i43});
                break;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                int i44 = m_stBasicInfo.bZhiNengLockOnKeyRun - 1;
                if (i44 < 0) {
                    i44 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 16, (byte) i44});
                break;
            case R.id.btnESP /* -1609954839 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 9, 1});
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 9, 0});
                break;
            case R.id.btnSave /* -1609954461 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 11, 0});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_AutomaticDoorLock /* -1609957134 */:
                        int i45 = m_stBasicInfo.bAutomaticDoorLock + 1;
                        if (i45 > 2) {
                            i45 = 2;
                        }
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i45});
                        break;
                    case R.id.BtnNext_AutomaticDoorUnlock /* -1609957133 */:
                        int i46 = m_stBasicInfo.bAutomaticDoorUnlock + 1;
                        if (i46 > 2) {
                            i46 = 2;
                        }
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i46});
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                int i47 = m_stBasicInfo.bAutoLockbyshiftToP + 1;
                                if (i47 > 1) {
                                    i47 = 1;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i47});
                                break;
                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                int i48 = m_stBasicInfo.byRadarVolVal + 1;
                                if (i48 > 5) {
                                    i48 = 5;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) i48});
                                break;
                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                int i49 = m_stBasicInfo.iAfterCameraGuideLine + 1;
                                if (i49 > 2) {
                                    i49 = 2;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, (byte) i49});
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                                        int i50 = m_stCarWarnVolVal.iVolVal + 1;
                                        int i51 = i50 <= 15 ? i50 : 15;
                                        m_stCarWarnVolVal.iVolVal = i51;
                                        SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i51});
                                        break;
                                    case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                                        int i52 = m_stBasicInfo.bUnitMeasurement + 1;
                                        if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                                            if (i52 > 3) {
                                                i52 = 3;
                                            }
                                        } else if (i52 > 1) {
                                            i52 = 1;
                                        }
                                        m_stBasicInfo.bUnitMeasurement = i52;
                                        byte[] bArr6 = {EventUtils.CMD_SYS_RTC_TIME, 2, 37, (byte) i52};
                                        if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                                            bArr6[2] = 49;
                                        }
                                        SendCmdLstToCanbus(bArr6);
                                        if (this.mProvider != null) {
                                            this.mProvider.updateRecord(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement + "");
                                        }
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnNext_ZhongkongSet28 /* -1609956909 */:
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 26, 1});
                                                break;
                                            case R.id.BtnNext_ZhongkongSet29 /* -1609956908 */:
                                                int i53 = m_stBasicInfo.bConvenienceServices + 1;
                                                if (i53 > 2) {
                                                    i53 = 2;
                                                }
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 40, (byte) i53});
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                                                        int i54 = m_stBasicInfo.bRemotepressUnlock + 1;
                                                        if (i54 > 1) {
                                                            i54 = 1;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) i54});
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet30 /* -1609956905 */:
                                                        byte[] bArr7 = {EventUtils.CMD_SYS_RTC_TIME, 2, 37, 1};
                                                        if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                                                            bArr7[2] = 48;
                                                        }
                                                        SendCmdLstToCanbus(bArr7);
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet31 /* -1609956904 */:
                                                        int i55 = m_stBasicInfo.bAutoDoorUnlock + 1;
                                                        if (i55 > 2) {
                                                            i55 = 2;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i55});
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet32 /* -1609956903 */:
                                                        int i56 = m_stBasicInfo.bAutoDoorLock + 1;
                                                        if (i56 > 2) {
                                                            i56 = 2;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i56});
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet33 /* -1609956902 */:
                                                        int i57 = m_stBasicInfo.bDriversSeatEasyExit + 1;
                                                        if (i57 > 2) {
                                                            i57 = 2;
                                                        }
                                                        byte[] bArr8 = {EventUtils.CMD_SYS_RTC_TIME, 2, 43, (byte) i57};
                                                        if (this.mAirSupplierID == 25) {
                                                            bArr8[2] = 51;
                                                        }
                                                        SendCmdLstToCanbus(bArr8);
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet34 /* -1609956901 */:
                                                        int i58 = m_stBasicInfo.bSmallScreenColorSetting + 1;
                                                        if (i58 > 3) {
                                                            i58 = 3;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 24, (byte) i58});
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet35 /* -1609956900 */:
                                                        int i59 = m_stBasicInfo.bSmallScreenFuelConsumptionUnit + 1;
                                                        if (i59 > 3) {
                                                            i59 = 3;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 25, (byte) i59});
                                                        break;
                                                    case R.id.BtnNext_ZhongkongSet36 /* -1609956899 */:
                                                        int i60 = m_stBasicInfo.bLanguage + 2 + 1;
                                                        if (i60 > 4) {
                                                            i60 = 4;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 36, (byte) i60});
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                                                int i61 = m_stBasicInfo.byHeadlampsAutotimer + 1;
                                                                if (i61 > 3) {
                                                                    i61 = 3;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i61});
                                                                break;
                                                            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                                                int i62 = m_stBasicInfo.bZhiNengLockOnKeyRun + 1;
                                                                if (i62 > 1) {
                                                                    i62 = 1;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 16, (byte) i62});
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.BtnPrev_AutomaticDoorLock /* -1609956663 */:
                                                                        int i63 = m_stBasicInfo.bAutomaticDoorLock - 1;
                                                                        if (i63 < 0) {
                                                                            i63 = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 38, (byte) i63});
                                                                        break;
                                                                    case R.id.BtnPrev_AutomaticDoorUnlock /* -1609956662 */:
                                                                        int i64 = m_stBasicInfo.bAutomaticDoorUnlock - 1;
                                                                        if (i64 < 0) {
                                                                            i64 = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 39, (byte) i64});
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                                                                int i65 = m_stBasicInfo.bAutoLockbyshiftFromP - 1;
                                                                                if (i65 < 0) {
                                                                                    i65 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) i65});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                                                                int i66 = m_stBasicInfo.bZhiNengDoorLock - 1;
                                                                                if (i66 < 0) {
                                                                                    i66 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 15, (byte) i66});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                                                                int i67 = m_stBasicInfo.bDriverDoorUnLock - 1;
                                                                                if (i67 < 0) {
                                                                                    i67 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 14, (byte) i67});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                                                                int i68 = m_stBasicInfo.bKeyPressUnlock - 1;
                                                                                if (i68 < 0) {
                                                                                    i68 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 13, (byte) i68});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                                                                int i69 = m_stBasicInfo.bLockUnlockFeekBackByLights - 1;
                                                                                if (i69 < 0) {
                                                                                    i69 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 17, (byte) i69});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                                                                int i70 = m_stBasicInfo.bAcAutoShift - 1;
                                                                                if (i70 < 0) {
                                                                                    i70 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 18, (byte) i70});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                                                                int i71 = m_stBasicInfo.bIntOutAUTOshift - 1;
                                                                                if (i71 < 0) {
                                                                                    i71 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 19, (byte) i71});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                                                                int i72 = m_stBasicInfo.bySetCarlightofftime - 1;
                                                                                if (i72 < 0) {
                                                                                    i72 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i72});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                                                                int i73 = m_stBasicInfo.byAutoRelockTimer - 1;
                                                                                if (i73 < 0) {
                                                                                    i73 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i73});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                                                                int i74 = m_stBasicInfo.bRadarShowOn - 1;
                                                                                if (i74 < 0) {
                                                                                    i74 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 22, (byte) i74});
                                                                                break;
                                                                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                                                                int i75 = m_stBasicInfo.bRadarDistanceFar - 1;
                                                                                if (i75 < 0) {
                                                                                    i75 = 0;
                                                                                }
                                                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i75});
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                                                                        int i76 = m_stBasicInfo.bAutoLockbyshiftToP - 1;
                                                                                        if (i76 < 0) {
                                                                                            i76 = 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) i76});
                                                                                        break;
                                                                                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                                                                        int i77 = m_stBasicInfo.byRadarVolVal - 1;
                                                                                        if (i77 < 1) {
                                                                                            i77 = 1;
                                                                                        }
                                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) i77});
                                                                                        break;
                                                                                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                                                                        int i78 = m_stBasicInfo.iAfterCameraGuideLine - 1;
                                                                                        if (i78 < 0) {
                                                                                            i78 = 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 34, (byte) i78});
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
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 12) {
            if (this.mLogoType == 136 || this.mLogoType == 137 || this.mLogoType == 138 || this.mLogoType == 182 || this.mLogoType == 183) {
                m_stBasicInfo = CamryCan.GetstBasicInfo();
                return;
            } else {
                m_stBasicInfo = CamryXPCan.GetstBasicInfo();
                return;
            }
        }
        m_stBasicInfo = CamryCan.GetstBasicInfo();
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02ff  */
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
        String str;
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
        String str2;
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String str3;
        String str4;
        String string33;
        String string34;
        String str5;
        String str6 = TAG;
        Log.i(str6, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        getString(R.string.lb_off);
        if (m_stBasicInfo.bAutoLockbySpeed == 1) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        Log.i(str6, "m_stBasicInfo.bAutoLockbySpeed = " + m_stBasicInfo.bAutoLockbySpeed);
        if (m_stBasicInfo.bAutoLockbyshiftFromP == 1) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        Log.i(str6, "m_stBasicInfo.bAutoLockbyshiftFromP = " + m_stBasicInfo.bAutoLockbyshiftFromP);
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
        String string35 = m_stBasicInfo.byRadarVolVal + "";
        WgtSetText(R.id.ZhongkongSet20, string35);
        if (m_stBasicInfo.iAfterCameraGuideLine == 0) {
            string35 = getString(R.string.lbl_static_trajectory);
        } else if (m_stBasicInfo.iAfterCameraGuideLine == 1) {
            string35 = getString(R.string.lbl_dynamic_trajectory);
        } else if (m_stBasicInfo.iAfterCameraGuideLine == 2) {
            string35 = getString(R.string.lbl_warning_line);
        }
        WgtSetText(R.id.ZhongkongSet21, string35);
        String str7 = "MPG US";
        if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
            if (m_stBasicInfo.bUnitMeasurement == 1) {
                str = "MPG imperial";
            } else if (m_stBasicInfo.bUnitMeasurement == 2) {
                str = "KM/L";
            } else if (m_stBasicInfo.bUnitMeasurement == 3) {
                str = "L/100KM";
            } else {
                str = "MPG US";
            }
        } else {
            if (this.mProvider != null) {
                m_stBasicInfo.bUnitMeasurement = this.mProvider.getRecordInteger(SysProviderOpt.SET_CAN_TANTU_UNIT_KEY, m_stBasicInfo.bUnitMeasurement);
            }
            if (m_stBasicInfo.bUnitMeasurement == 1) {
                str = "MPG";
            } else {
                str = "L/100KM";
            }
        }
        WgtSetText(R.id.ZhongkongSet24, str);
        if (m_stBasicInfo.bRadarPower == 1) {
            string18 = getString(R.string.lb_on);
        } else {
            string18 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet25, string18);
        if (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137) {
            if (this.mAirSupplierID == 25) {
                if (m_stBasicInfo.byLanSet == 1) {
                    string19 = getString(R.string.lbl_english);
                } else if (m_stBasicInfo.byLanSet == 2) {
                    string19 = getString(R.string.lbl_french);
                } else if (m_stBasicInfo.byLanSet == 3) {
                    string19 = getString(R.string.lbl_spanish);
                } else {
                    string19 = getString(R.string.lbl_chinese);
                }
            } else if (m_stBasicInfo.byLanSet == 1) {
                string19 = getString(R.string.lbl_french);
            } else if (m_stBasicInfo.byLanSet == 2) {
                string19 = getString(R.string.lbl_spanish);
            } else {
                string19 = getString(R.string.lbl_english);
            }
        } else if (m_stBasicInfo.byLanSet == 1) {
            string19 = getString(R.string.lbl_english);
        } else {
            string19 = getString(R.string.lbl_chinese);
        }
        WgtSetText(R.id.TvLanguangeSet, string19);
        if (m_stBasicInfo.bFrontRadarDistanceFar == 1) {
            string20 = getString(R.string.lb_far);
        } else {
            string20 = getString(R.string.lb_near);
        }
        WgtSetText(R.id.ZhongkongSet26, string20);
        if (m_stBasicInfo.bRadarSound) {
            string21 = getString(R.string.lb_on);
        } else {
            string21 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet28, string21);
        int i4 = m_stBasicInfo.bConvenienceServices;
        if (i4 == 1) {
            string22 = getString(R.string.lbl_on_while_stopped);
        } else if (i4 == 2) {
            string22 = getString(R.string.lb_on);
        } else {
            string22 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet29, string22);
        if (m_stBasicInfo.bWirelessLockWhenDoorOpened) {
            string23 = getString(R.string.lb_on);
        } else {
            string23 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet30, string23);
        int i5 = m_stBasicInfo.bAutoDoorUnlock;
        if (i5 == 1) {
            string24 = getString(R.string.lbl_by_driver_door);
        } else if (i5 == 2) {
            string24 = getString(R.string.lbl_by_shift_to_p);
        } else {
            string24 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet31, string24);
        int i6 = m_stBasicInfo.bAutoDoorLock;
        if (i6 == 1) {
            string25 = getString(R.string.lbl_by_shift_from_p);
        } else if (i6 == 2) {
            string25 = getString(R.string.lbl_by_speed);
        } else {
            string25 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet32, string25);
        int i7 = m_stBasicInfo.bDriversSeatEasyExit;
        if (i7 == 1) {
            string26 = getString(R.string.lbl_partial);
        } else if (i7 == 2) {
            string26 = getString(R.string.lbl_full);
        } else {
            string26 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet33, string26);
        int i8 = m_stBasicInfo.bSmallScreenColorSetting;
        if (i8 == 1) {
            string27 = getString(R.string.lbl_clear_truquoise);
        } else if (i8 == 2) {
            string27 = getString(R.string.lbl_deep_orange);
        } else if (i8 == 3) {
            string27 = getString(R.string.lbl_radiant_orange);
        } else {
            string27 = getString(R.string.lbl_clear_blue);
        }
        WgtSetText(R.id.ZhongkongSet34, string27);
        int i9 = m_stBasicInfo.bSmallScreenFuelConsumptionUnit;
        if (i9 == 1) {
            str7 = "L/100KM";
        } else if (i9 != 2) {
            str7 = i9 != 3 ? "KM/L" : "MPG Imperial";
        }
        WgtSetText(R.id.ZhongkongSet35, str7);
        int i10 = m_stBasicInfo.bLanguage;
        if (i10 != 1) {
            str2 = i10 != 2 ? "English" : "Français";
        } else {
            str2 = "Español";
        }
        WgtSetText(R.id.ZhongkongSet36, str2);
        if (m_stBasicInfo.bSnowOn) {
            string28 = getString(R.string.lb_on);
        } else {
            string28 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSnow, string28);
        int i11 = m_stBasicInfo.bDriverAssistOn;
        if (i11 == 0) {
            string28 = "NORMAL";
        } else if (i11 == 1) {
            string28 = "ECO";
        } else if (i11 == 2) {
            string28 = "POWER";
        }
        WgtSetText(R.id.TvDrivingMode, string28);
        if (m_stBasicInfo.bRangingRadarOn) {
            string29 = getString(R.string.lb_on);
        } else {
            string29 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRangingRadar, string29);
        if (m_stBasicInfo.bPreCrashSafeOn) {
            string30 = getString(R.string.lb_on);
        } else {
            string30 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPreCashSafe, string30);
        if (m_stBasicInfo.bStopStartOn) {
            string31 = getString(R.string.lbl_long);
        } else {
            string31 = getString(R.string.lb_normal);
        }
        WgtSetText(R.id.TvStartStop, string31);
        if (m_stBasicInfo.bAutoStopStartOn) {
            string32 = getString(R.string.lb_on);
        } else {
            string32 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoStartStop, string32);
        if (m_stBasicInfo.bESPOn) {
            Button button = this.mBtnEsp;
            if (button != null) {
                button.setTextColor(-16776961);
            }
        } else {
            Button button2 = this.mBtnEsp;
            if (button2 != null) {
                button2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        String str8 = "OFF";
        if (m_stBasicInfo.bAutomaticDoorLock == 1) {
            str3 = "By Shift From P";
        } else {
            str3 = m_stBasicInfo.bAutomaticDoorLock == 2 ? "By Speed" : "OFF";
        }
        WgtSetText(R.id.TvAutomaticDoorLock, str3);
        if (m_stBasicInfo.bAutomaticDoorUnlock == 1) {
            str8 = "By Driver Door";
        } else if (m_stBasicInfo.bAutomaticDoorUnlock == 2) {
            str8 = "By Shift To P";
        }
        WgtSetText(R.id.TvAutomaticDoorUnlock, str8);
        int i12 = m_stBasicInfo.iRearDoorAdjustment;
        if (i12 == 1) {
            str4 = AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else if (i12 == 2) {
            str4 = "3";
        } else if (i12 != 3) {
            str4 = i12 != 4 ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : "5";
        } else {
            str4 = "4";
        }
        WgtSetText(R.id.TvRearDoorAdjustment, str4);
        if (m_stBasicInfo.bMicSelect) {
            string33 = getString(R.string.lbl_mic_out);
        } else {
            string33 = getString(R.string.lbl_mic_in);
        }
        WgtSetText(R.id.TvMicSelect, string33);
        int i13 = m_stBasicInfo.bExteriorLightsAutooffTimer;
        if (i13 == 1) {
            string34 = "7.5s";
        } else if (i13 != 2) {
            string34 = i13 != 3 ? getString(R.string.lb_off) : "30s";
        } else {
            string34 = "15s";
        }
        WgtSetText(R.id.TvExteriorLights, string34);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CAR_TRAJECTORY_TYPE_KEY, 0);
        if (recordInteger == 1) {
            str5 = BuildConfig.VERSION_NAME;
        } else if (recordInteger != 2) {
            str5 = recordInteger != 3 ? "0.0" : "3.0";
        } else {
            str5 = "2.0";
        }
        WgtSetText(R.id.tvTrajectoryType, str5);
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
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (this.mCustomerType == 13 && this.mUINumber == 126) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
