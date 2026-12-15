package com.szchoiceway.canbus.Jeep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.RiChan.RichanXBSCan;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentDaqieSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentDaqieSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private consoleModule mModule = new consoleModule();
    private int mDodgeRamYear = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentDaqieSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentDaqieSet.this.GetstBasicInfoInfo();
            if (FragmentDaqieSet.this.mAirSupplierID == 12 || FragmentDaqieSet.this.mAirSupplierID == 17 || FragmentDaqieSet.this.mAirSupplierID == 18 || FragmentDaqieSet.this.mAirSupplierID == 25 || FragmentDaqieSet.this.mAirSupplierID == 4) {
                if (FragmentDaqieSet.this.mAirSupplierID == 12 || FragmentDaqieSet.this.mAirSupplierID == 4) {
                    FragmentDaqieSet.this.LoadSiyiCanSndSet();
                }
                FragmentDaqieSet.this.OnRefreshXPCarSetInofo();
                return;
            }
            FragmentDaqieSet.this.OnRefreshCarSetInofo();
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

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
        this.mhandler.removeCallbacksAndMessages(null);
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
        if (this.mAirSupplierID != 12 && this.mAirSupplierID != 17 && this.mAirSupplierID != 18 && this.mAirSupplierID != 25 && this.mAirSupplierID != 4) {
            sendQToCan_RZC((byte) 7);
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentDaqieSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentDaqieSet.TAG, "Thread run");
                    if (FragmentDaqieSet.this.mAirSupplierID != 12 && FragmentDaqieSet.this.mAirSupplierID != 18 && FragmentDaqieSet.this.mAirSupplierID != 25 && FragmentDaqieSet.this.mAirSupplierID != 4) {
                        if (FragmentDaqieSet.this.mAirSupplierID == 17) {
                            FragmentDaqieSet.this.SendCmdLstToCanbus(new byte[]{-112, 4, 23, -1, 0, 0});
                        }
                    } else {
                        FragmentDaqieSet.this.SendCmdLstToCanbus(new byte[]{-112, 4, 64, -1, 0, 0});
                        FragmentDaqieSet.this.SendCmdLstToCanbus(new byte[]{-112, 4, 23, -1, 0, 0});
                    }
                    FragmentDaqieSet.this.GetstBasicInfoInfo();
                    FragmentDaqieSet.m_stBasicInfo.iOriginalVehiclePowerAmplifierControl = FragmentDaqieSet.this.mProvider.getRecordInteger(SysProviderOpt.SYS_ORIGINAL_AMP_KEY, 0);
                    if (FragmentDaqieSet.this.mAirSupplierID == 12 || FragmentDaqieSet.this.mAirSupplierID == 17 || FragmentDaqieSet.this.mAirSupplierID == 18 || FragmentDaqieSet.this.mAirSupplierID == 25 || FragmentDaqieSet.this.mAirSupplierID == 4) {
                        if (FragmentDaqieSet.this.mAirSupplierID == 12 || FragmentDaqieSet.this.mAirSupplierID == 4) {
                            FragmentDaqieSet.this.LoadSiyiCanSndSet();
                        }
                        FragmentDaqieSet.this.OnRefreshXPCarSetInofo();
                    } else {
                        FragmentDaqieSet.this.LoadCanSndSet();
                        FragmentDaqieSet.this.OnRefreshCarSetInofo();
                    }
                    FragmentDaqieSet.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str = TAG;
        Log.i(str, "onCreateView");
        Log.i(str, "mLogoType = " + this.mLogoType + ", mCarType = " + this.mCarType);
        this.mDodgeRamYear = this.mProvider.getRecordInteger(SysProviderOpt.SYS_DODGE_RAM_YEAR_KEY, this.mDodgeRamYear);
        if (this.mLogoType == 210 || this.mLogoType == 212) {
            if (this.mAirSupplierID == 12 && this.mCustomerType == 4) {
                if (this.mCarYear == 1) {
                    this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xbs_console_2012gongyang, (ViewGroup) null);
                } else {
                    this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xbs_console, (ViewGroup) null);
                }
            } else if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
                this.mView = getLayoutInflater().inflate(R.layout.jeep_xp_console_item_siyi, (ViewGroup) null);
            } else {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_daoqi_gongyang_console, (ViewGroup) null);
            }
        } else if (this.mLogoType == 211 || this.mLogoType == 261) {
            if (this.mAirSupplierID == 12) {
                if (this.mCustomerType == 4) {
                    if (this.mCarYear == 1) {
                        this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xbs_console_2012gongyang, (ViewGroup) null);
                    } else {
                        this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xbs_console, (ViewGroup) null);
                    }
                } else if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
                    this.mView = getLayoutInflater().inflate(R.layout.jeep_xp_console_item_siyi, (ViewGroup) null);
                } else {
                    this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xp_console_item, (ViewGroup) null);
                }
            } else if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
                this.mView = getLayoutInflater().inflate(R.layout.daoqi_gongyang_console_item_hi_siyi, (ViewGroup) null);
            } else {
                this.mView = getLayoutInflater().inflate(R.layout.daoqi_gongyang_console_item_hi, (ViewGroup) null);
            }
        } else if (this.mLogoType == 213) {
            if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
                this.mView = getLayoutInflater().inflate(R.layout.jeep_xp_console_item_siyi, (ViewGroup) null);
            } else {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_gongyang_hi_hi_console_item, (ViewGroup) null);
            }
        } else if (this.mLogoType == 273) {
            this.mView = getLayoutInflater().inflate(R.layout.ram1500_console_item, (ViewGroup) null);
        } else if (this.mCarType == 232) {
            this.mView = getLayoutInflater().inflate(R.layout.chryler_300c_console_item, (ViewGroup) null);
        } else if (this.mCarType == 282 || ((this.mAirSupplierID == 4 || this.mAirSupplierID == 12 || this.mAirSupplierID == 18) && (this.mLogoType == 97 || this.mLogoType == 98))) {
            if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
                this.mView = getLayoutInflater().inflate(R.layout.jeep_wrangler_xp_console_item_siyi, (ViewGroup) null);
            } else if (this.mAirSupplierID == 25) {
                this.mView = getLayoutInflater().inflate(R.layout.jeep_wrangler_xp_console_item_ck, (ViewGroup) null);
            } else if (this.mAirSupplierID == 18) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_wrangler_xp_console_item_td, (ViewGroup) null);
            } else if (this.mCustomerType == 4 || this.mCustomerType == 61) {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_xbs_console, (ViewGroup) null);
            } else {
                this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_wrangler_xp_console, (ViewGroup) null);
            }
        } else if ((this.mCustomerType == 2 && (this.mUINumber == 71 || this.mUINumber == 103)) || this.mCustomerType == 53) {
            this.mView = getLayoutInflater().inflate(R.layout.jeep_cherokee_console_item_siyi, (ViewGroup) null);
        } else {
            this.mView = getLayoutInflater().inflate(R.layout.fragment_jeep_cherokee_console_item, (ViewGroup) null);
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
        View viewFindViewById;
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26, R.id.BtnPrev_ZhongkongSet27, R.id.BtnNext_ZhongkongSet27, R.id.BtnPrev_ZhongkongSet28, R.id.BtnNext_ZhongkongSet28, R.id.BtnPrev_ZhongkongSet29, R.id.BtnNext_ZhongkongSet29, R.id.BtnPrev_ZhongkongSet30, R.id.BtnNext_ZhongkongSet30, R.id.BtnPrev_ZhongkongSet31, R.id.BtnNext_ZhongkongSet31, R.id.BtnPrev_ZhongkongSet32, R.id.BtnNext_ZhongkongSet32, R.id.BtnPrev_ZhongkongSet33, R.id.BtnNext_ZhongkongSet33, R.id.BtnPrev_ZhongkongSet34, R.id.BtnNext_ZhongkongSet34, R.id.BtnPrev_ZhongkongSet35, R.id.BtnNext_ZhongkongSet35, R.id.BtnPrev_ZhongkongSet36, R.id.BtnNext_ZhongkongSet36, R.id.BtnPrev_ZhongkongSet37, R.id.BtnNext_ZhongkongSet37, R.id.BtnPrev_ZhongkongSet38, R.id.BtnNext_ZhongkongSet38, R.id.BtnPrev_ZhongkongSet39, R.id.BtnNext_ZhongkongSet39, R.id.BtnPrev_ZhongkongSet40, R.id.BtnNext_ZhongkongSet40, R.id.BtnPrev_ZhongkongSet41, R.id.BtnNext_ZhongkongSet41, R.id.BtnPrev_ZhongkongSet42, R.id.BtnNext_ZhongkongSet42, R.id.BtnPrev_ZhongkongSet43, R.id.BtnNext_ZhongkongSet43, R.id.BtnPrev_ZhongkongSet44, R.id.BtnNext_ZhongkongSet44, R.id.BtnPrev_ZhongkongSet45, R.id.BtnNext_ZhongkongSet45, R.id.BtnPrev_ZhongkongSet46, R.id.BtnNext_ZhongkongSet46, R.id.BtnPrev_ZhongkongSet47, R.id.BtnNext_ZhongkongSet47, R.id.BtnPrev_ZhongkongSet48, R.id.BtnNext_ZhongkongSet48, R.id.BtnPrev_ZhongkongSet49, R.id.BtnNext_ZhongkongSet49, R.id.BtnPrev_ZhongkongSet50, R.id.BtnNext_ZhongkongSet50, R.id.BtnPrev_ZhongkongSet51, R.id.BtnNext_ZhongkongSet51, R.id.BtnPrev_ZhongkongSet52, R.id.BtnNext_ZhongkongSet52, R.id.BtnPrev_ZhongkongSet53, R.id.BtnNext_ZhongkongSet53, R.id.BtnPrev_ZhongkongSet54, R.id.BtnNext_ZhongkongSet54, R.id.BtnPrev_ZhongkongSet55, R.id.BtnNext_ZhongkongSet55, R.id.BtnPrev_ZhongkongSet56, R.id.BtnNext_ZhongkongSet56, R.id.BtnPrev_ZhongkongSet57, R.id.BtnNext_ZhongkongSet57, R.id.BtnPrev_ZhongkongSet58, R.id.BtnNext_ZhongkongSet58, R.id.BtnPrev_ZhongkongSet59, R.id.BtnNext_ZhongkongSet59, R.id.BtnPrev_ZhongkongSet60, R.id.BtnNext_ZhongkongSet60, R.id.BtnPrev_ZhongkongSet61, R.id.BtnNext_ZhongkongSet61, R.id.BtnPrev_ZhongkongSet62, R.id.BtnNext_ZhongkongSet62, R.id.BtnPrev_ZhongkongSet63, R.id.BtnNext_ZhongkongSet63, R.id.BtnPrev_ZhongkongSet64, R.id.BtnNext_ZhongkongSet64, R.id.BtnPrev_ZhongkongSet65, R.id.BtnNext_ZhongkongSet65, R.id.BtnPrev_ZhongkongSet66, R.id.BtnNext_ZhongkongSet66, R.id.BtnPrev_ZhongkongSet67, R.id.BtnNext_ZhongkongSet67, R.id.BtnPrev_ZhongkongSet68, R.id.BtnNext_ZhongkongSet68, R.id.BtnPrev_ZhongkongSet69, R.id.BtnNext_ZhongkongSet69, R.id.BtnPrev_ZhongkongSet70, R.id.BtnNext_ZhongkongSet70, R.id.BtnPrev_ZhongkongSet71, R.id.BtnNext_ZhongkongSet71, R.id.BtnPrev_ZhongkongSet72, R.id.BtnNext_ZhongkongSet72, R.id.BtnPrev_ZhongkongSet73, R.id.BtnNext_ZhongkongSet73, R.id.BtnPrev_ZhongkongSet74, R.id.BtnNext_ZhongkongSet74, R.id.BtnPrev_ZhongkongSet75, R.id.BtnNext_ZhongkongSet75, R.id.BtnPrev_ZhongkongSet76, R.id.BtnNext_ZhongkongSet76, R.id.BtnPrev_ZhongkongSet77, R.id.BtnNext_ZhongkongSet77, R.id.BtnPrev_ZhongkongSet78, R.id.BtnNext_ZhongkongSet78, R.id.BtnPrev_EngineHeadlightsOffDelay, R.id.BtnNext_EngineHeadlightsOffDelay, R.id.BtnPrev_Speed, R.id.BtnNext_Speed, R.id.BtnPrev_PaddleShifting, R.id.BtnNext_PaddleShifting, R.id.BtnPrev_PowerSteering, R.id.BtnNext_PowerSteering, R.id.BtnNext_HeadRestFold, R.id.BtnPrev_LeftSeat, R.id.BtnNext_LeftSeat, R.id.BtnPrev_RightSeat, R.id.BtnNext_RightSeat, R.id.BtnPrev_SteeringWheelHeat, R.id.BtnNext_SteeringWheelHeat, R.id.BtnPrev_RadarOnOff, R.id.BtnNext_RadarOnOff, R.id.BtnPrev_PowerSupply, R.id.BtnNext_PowerSupply, R.id.BtnNext_ESP, R.id.BtnNext_TowHaul, R.id.BtnPrev_FuelSaver, R.id.BtnNext_FuelSaver, R.id.BtnPrev_Trailer, R.id.BtnNext_Trailer, R.id.BtnPrev_TrailerBrakeType, R.id.BtnNext_TrailerBrakeType, R.id.BtnPrev_FrontRadar, R.id.BtnNext_FrontRadar, R.id.BtnPrev_RearRadar, R.id.BtnNext_RearRadar, R.id.BtnPrev_Suspension, R.id.BtnNext_Suspension, R.id.BtnPrev_AUX1, R.id.BtnNext_AUX1, R.id.BtnPrev_AUX2, R.id.BtnNext_AUX2, R.id.BtnPrev_AUX3, R.id.BtnNext_AUX3, R.id.BtnPrev_AUX4, R.id.BtnNext_AUX4, R.id.BtnPrev_AUX5, R.id.BtnNext_AUX5, R.id.BtnPrev_ExhaustBrake, R.id.BtnNext_ExhaustBrake, R.id.BtnPrev_Theme, R.id.BtnNext_Theme, R.id.BtnPrev_TractionControlBtn, R.id.BtnNext_TractionControlBtn, R.id.BtnPrev_HeadunitPowerOffMode, R.id.BtnNext_HeadunitPowerOffMode, R.id.BtnPrev_Aux1Type, R.id.BtnNext_Aux1Type, R.id.BtnPrev_Aux1PowerSource, R.id.BtnNext_Aux1PowerSource, R.id.BtnPrev_Aux1RecalledLastState, R.id.BtnNext_Aux1RecalledLastState, R.id.BtnPrev_Aux2Type, R.id.BtnNext_Aux2Type, R.id.BtnPrev_Aux2PowerSource, R.id.BtnNext_Aux2PowerSource, R.id.BtnPrev_Aux2RecalledLastState, R.id.BtnNext_Aux2RecalledLastState, R.id.BtnPrev_Aux3Type, R.id.BtnNext_Aux3Type, R.id.BtnPrev_Aux3PowerSource, R.id.BtnNext_Aux3PowerSource, R.id.BtnPrev_Aux3RecalledLastState, R.id.BtnNext_Aux3RecalledLastState, R.id.BtnPrev_Aux4Type, R.id.BtnNext_Aux4Type, R.id.BtnPrev_Aux4PowerSource, R.id.BtnNext_Aux4PowerSource, R.id.BtnPrev_Aux4RecalledLastState, R.id.BtnNext_Aux4RecalledLastState, R.id.BtnPrev_AutoStartStop, R.id.BtnNext_AutoStartStop, R.id.BtnPrev_PedestrianEmergencyBraking, R.id.BtnNext_PedestrianEmergencyBraking, R.id.BtnPrev_MicSelect, R.id.BtnNext_MicSelect, R.id.BtnPrev_DeployStep, R.id.BtnNext_DeployStep, R.id.BtnPrev_RadioOffDoorInstalled, R.id.BtnNext_RadioOffDoorInstalled, R.id.BtnPrev_RadioOffDoorRemoved, R.id.BtnNext_RadioOffDoorRemoved, R.id.BtnPrev_AutoSeatheatSteeringWheelHeat, R.id.BtnNext_AutoSeatheatSteeringWheelHeat, R.id.BtnPrev_LaneSense, R.id.BtnNext_LaneSense, R.id.BtnPrev_PowerSidestep, R.id.BtnNext_PowerSidestep, R.id.BtnPrev_DoorOnPowerOff, R.id.BtnNext_DoorOnPowerOff, R.id.BtnPrev_DoorOffPowerOff, R.id.BtnNext_DoorOffPowerOff, R.id.BtnPrev_ForwardCameraGuidelines, R.id.BtnNext_ForwardCameraGuideline, R.id.BtnPrev_DoubleFlashKey, R.id.BtnNext_DoubleFlashKey, R.id.btnFrontRadaOff, R.id.btnRearRadaOff, R.id.btnSuspensionDown, R.id.btnSuspensionUp, R.id.btnEcoOff, R.id.btnLaunchDaqie, R.id.btnSportOn_Daqie, R.id.btnExhaustBrake, R.id.btnParkAssist, R.id.btnRadarOff, R.id.btnAutoStartStop, R.id.btnForwardCollisionWarning, R.id.btnLaneChangeReminder, R.id.btnSunshade_Daqie, R.id.btnEspOff};
        for (int i = 0; i < 274; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        if ((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mCarYear == 1) {
            int[] iArr2 = {R.id.reCarLight, R.id.reAmpControl};
            for (int i2 = 0; i2 < 2; i2++) {
                View viewFindViewById3 = view.findViewById(iArr2[i2]);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(0);
                }
            }
        }
        if (this.mCustomerType == 4) {
            if ((this.mLogoType == 97 || this.mLogoType == 98 || this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && (viewFindViewById = view.findViewById(R.id.ll_Panelkey)) != null) {
                viewFindViewById.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:1537:0x194e  */
    /* JADX WARN: Code duplicated, block: B:1592:0x1a14  */
    /* JADX WARN: Code duplicated, block: B:1598:0x1a35  */
    /* JADX WARN: Code duplicated, block: B:2343:0x2753  */
    /* JADX WARN: Code duplicated, block: B:2344:0x2764  */
    /* JADX WARN: Code duplicated, block: B:2353:0x2785  */
    /* JADX WARN: Code duplicated, block: B:2354:0x278e  */
    /* JADX WARN: Code duplicated, block: B:2355:0x2797  */
    /* JADX WARN: Code duplicated, block: B:2356:0x27a0  */
    /* JADX WARN: Code duplicated, block: B:2357:0x27a9  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = view.getId();
        int i = 3;
        switch (id) {
            case R.id.BtnNext_AUX1 /* -1609957178 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 15});
                break;
            case R.id.BtnNext_AUX2 /* -1609957177 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 16});
                break;
            case R.id.BtnNext_AUX3 /* -1609957176 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 18});
                break;
            case R.id.BtnNext_AUX4 /* -1609957175 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 19});
                break;
            case R.id.BtnNext_AUX5 /* -1609957174 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 20});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_AutoSeatheatSteeringWheelHeat /* -1609957138 */:
                        if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                            stBasicInfo stbasicinfo = m_stBasicInfo;
                            stbasicinfo.bAutoStartsdrivingSeatAndSteereWheelHeating = !stbasicinfo.bAutoStartsdrivingSeatAndSteereWheelHeating;
                            sendCarSetInfo(145, m_stBasicInfo.bAutoStartsdrivingSeatAndSteereWheelHeating ? 1 : 0);
                        }
                        break;
                    case R.id.BtnNext_AutoStartStop /* -1609957137 */:
                        stBasicInfo stbasicinfo2 = m_stBasicInfo;
                        stbasicinfo2.bAutoStartStop = !stbasicinfo2.bAutoStartStop;
                        sendCarSetInfo(68, m_stBasicInfo.bAutoStartStop ? 1 : 0);
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_Aux1PowerSource /* -1609957131 */:
                            case R.id.BtnPrev_Aux1PowerSource /* -1609956660 */:
                                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                                stbasicinfo3.bAux1PowerSource = !stbasicinfo3.bAux1PowerSource;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(97, m_stBasicInfo.bAux1PowerSource ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_CHRYSLER_300C, m_stBasicInfo.bAux1PowerSource ? 1 : 0);
                                }
                                break;
                            case R.id.BtnNext_Aux1RecalledLastState /* -1609957130 */:
                            case R.id.BtnPrev_Aux1RecalledLastState /* -1609956659 */:
                                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                                stbasicinfo4.bAux1RecalledLastState = !stbasicinfo4.bAux1RecalledLastState;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(98, m_stBasicInfo.bAux1RecalledLastState ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_TOYOTA_TUNDRA_LO, m_stBasicInfo.bAux1RecalledLastState ? 1 : 0);
                                }
                                break;
                            case R.id.BtnNext_Aux1Type /* -1609957129 */:
                            case R.id.BtnPrev_Aux1Type /* -1609956658 */:
                                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                                stbasicinfo5.bAux1Type = !stbasicinfo5.bAux1Type;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(96, m_stBasicInfo.bAux1Type ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_LEXUS_GX, m_stBasicInfo.bAux1Type ? 1 : 0);
                                }
                                break;
                            case R.id.BtnNext_Aux2PowerSource /* -1609957128 */:
                            case R.id.BtnPrev_Aux2PowerSource /* -1609956657 */:
                                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                                stbasicinfo6.bAux2PowerSource = !stbasicinfo6.bAux2PowerSource;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(100, m_stBasicInfo.bAux2PowerSource ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_CHRYSLER_300C, m_stBasicInfo.bAux2PowerSource ? 3 : 2);
                                }
                                break;
                            case R.id.BtnNext_Aux2RecalledLastState /* -1609957127 */:
                            case R.id.BtnPrev_Aux2RecalledLastState /* -1609956656 */:
                                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                                stbasicinfo7.bAux2RecalledLastState = !stbasicinfo7.bAux2RecalledLastState;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(101, m_stBasicInfo.bAux2RecalledLastState ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_TOYOTA_TUNDRA_LO, m_stBasicInfo.bAux2RecalledLastState ? 3 : 2);
                                }
                                break;
                            case R.id.BtnNext_Aux2Type /* -1609957126 */:
                            case R.id.BtnPrev_Aux2Type /* -1609956655 */:
                                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                                stbasicinfo8.bAux2Type = !stbasicinfo8.bAux2Type;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(99, m_stBasicInfo.bAux2Type ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_LEXUS_GX, m_stBasicInfo.bAux2Type ? 3 : 2);
                                }
                                break;
                            case R.id.BtnNext_Aux3PowerSource /* -1609957125 */:
                            case R.id.BtnPrev_Aux3PowerSource /* -1609956654 */:
                                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                                stbasicinfo9.bAux3PowerSource = !stbasicinfo9.bAux3PowerSource;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(103, m_stBasicInfo.bAux3PowerSource ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_CHRYSLER_300C, m_stBasicInfo.bAux3PowerSource ? 5 : 4);
                                }
                                break;
                            case R.id.BtnNext_Aux3RecalledLastState /* -1609957124 */:
                            case R.id.BtnPrev_Aux3RecalledLastState /* -1609956653 */:
                                stBasicInfo stbasicinfo10 = m_stBasicInfo;
                                stbasicinfo10.bAux3RecalledLastState = !stbasicinfo10.bAux3RecalledLastState;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(104, m_stBasicInfo.bAux3RecalledLastState ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_TOYOTA_TUNDRA_LO, m_stBasicInfo.bAux3RecalledLastState ? 5 : 4);
                                }
                                break;
                            case R.id.BtnNext_Aux3Type /* -1609957123 */:
                            case R.id.BtnPrev_Aux3Type /* -1609956652 */:
                                stBasicInfo stbasicinfo11 = m_stBasicInfo;
                                stbasicinfo11.bAux3Type = !stbasicinfo11.bAux3Type;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(102, m_stBasicInfo.bAux3Type ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_LEXUS_GX, m_stBasicInfo.bAux3Type ? 5 : 4);
                                }
                                break;
                            case R.id.BtnNext_Aux4PowerSource /* -1609957122 */:
                            case R.id.BtnPrev_Aux4PowerSource /* -1609956651 */:
                                stBasicInfo stbasicinfo12 = m_stBasicInfo;
                                stbasicinfo12.bAux4PowerSource = true ^ stbasicinfo12.bAux4PowerSource;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(106, m_stBasicInfo.bAux4PowerSource ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_CHRYSLER_300C, m_stBasicInfo.bAux4PowerSource ? 7 : 6);
                                }
                                break;
                            case R.id.BtnNext_Aux4RecalledLastState /* -1609957121 */:
                            case R.id.BtnPrev_Aux4RecalledLastState /* -1609956650 */:
                                stBasicInfo stbasicinfo13 = m_stBasicInfo;
                                stbasicinfo13.bAux4RecalledLastState = true ^ stbasicinfo13.bAux4RecalledLastState;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(107, m_stBasicInfo.bAux4RecalledLastState ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_TOYOTA_TUNDRA_LO, m_stBasicInfo.bAux4RecalledLastState ? 7 : 6);
                                }
                                break;
                            case R.id.BtnNext_Aux4Type /* -1609957120 */:
                            case R.id.BtnPrev_Aux4Type /* -1609956649 */:
                                stBasicInfo stbasicinfo14 = m_stBasicInfo;
                                stbasicinfo14.bAux4Type = true ^ stbasicinfo14.bAux4Type;
                                if (this.mAirSupplierID != 25) {
                                    sendCarSetInfo(105, m_stBasicInfo.bAux4Type ? 1 : 0);
                                } else {
                                    sendCarSetInfo(EventUtils.CARTYPE_LEXUS_GX, m_stBasicInfo.bAux4Type ? 7 : 6);
                                }
                                break;
                            case R.id.BtnNext_DeployStep /* -1609957096 */:
                            case R.id.BtnPrev_DeployStep /* -1609956626 */:
                                stBasicInfo stbasicinfo15 = m_stBasicInfo;
                                stbasicinfo15.bDeployStep = !stbasicinfo15.bDeployStep;
                                sendCarSetInfo(EventUtils.CARTYPE_CHEVROLET_KEPAQI_HI, m_stBasicInfo.bDeployStep ? 1 : 0);
                                break;
                            case R.id.BtnNext_DoubleFlashKey /* -1609957090 */:
                            case R.id.BtnPrev_DoubleFlashKey /* -1609956620 */:
                                stBasicInfo stbasicinfo16 = m_stBasicInfo;
                                stbasicinfo16.bDoubleFlashKey = !stbasicinfo16.bDoubleFlashKey;
                                if (this.mAirSupplierID == 18) {
                                    sendCarSetInfo(EventUtils.CARTYPE_TAHOE, m_stBasicInfo.bDoubleFlashKey ? 1 : 0);
                                }
                                break;
                            case R.id.BtnNext_ESP /* -1609957082 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 2});
                                break;
                            case R.id.BtnNext_EngineHeadlightsOffDelay /* -1609957078 */:
                                stBasicInfo stbasicinfo17 = m_stBasicInfo;
                                stbasicinfo17.byEngineHeadlightsOffDelay = (byte) (stbasicinfo17.byEngineHeadlightsOffDelay + 1);
                                if (m_stBasicInfo.byEngineHeadlightsOffDelay > 3) {
                                    m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 0;
                                }
                                byte[] bArr = {-105, 2, 50, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr = new byte[]{-58, 2, 64, 0};
                                }
                                if (m_stBasicInfo.byEngineHeadlightsOffDelay == 1) {
                                    bArr[3] = 30;
                                } else if (m_stBasicInfo.byEngineHeadlightsOffDelay == 2) {
                                    bArr[3] = 60;
                                } else if (m_stBasicInfo.byEngineHeadlightsOffDelay == 3) {
                                    bArr[3] = 90;
                                } else {
                                    bArr[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.BtnNext_ExhaustBrake /* -1609957076 */:
                            case R.id.BtnPrev_ExhaustBrake /* -1609956607 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 14});
                                break;
                            case R.id.BtnNext_ForwardCameraGuideline /* -1609957070 */:
                            case R.id.BtnPrev_ForwardCameraGuidelines /* -1609956602 */:
                                stBasicInfo stbasicinfo18 = m_stBasicInfo;
                                stbasicinfo18.bForwardFacingCameraGuidelines = !stbasicinfo18.bForwardFacingCameraGuidelines;
                                if (this.mAirSupplierID == 25) {
                                    sendCarSetInfo(EventUtils.CARTYPE_PAJIELUO_SPORT, m_stBasicInfo.bForwardFacingCameraGuidelines ? 1 : 0);
                                }
                                break;
                            case R.id.BtnNext_FrontRadar /* -1609957064 */:
                            case R.id.BtnPrev_FrontRadar /* -1609956596 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 12});
                                break;
                            case R.id.BtnNext_FuelSaver /* -1609957062 */:
                            case R.id.BtnPrev_FuelSaver /* -1609956594 */:
                                stBasicInfo stbasicinfo19 = m_stBasicInfo;
                                stbasicinfo19.bFuelSaver = !stbasicinfo19.bFuelSaver;
                                byte[] bArr2 = {-58, 2, 2, 0};
                                bArr2[3] = m_stBasicInfo.bFuelSaver ? (byte) 1 : (byte) 0;
                                SendCmdLstToCanbus(bArr2);
                                break;
                            case R.id.BtnNext_HeadRestFold /* -1609957057 */:
                                SendCmdLstToCanbus(new byte[]{-58, 2, -43, 1});
                                break;
                            case R.id.BtnNext_HeadunitPowerOffMode /* -1609957055 */:
                            case R.id.BtnPrev_HeadunitPowerOffMode /* -1609956589 */:
                                stBasicInfo stbasicinfo20 = m_stBasicInfo;
                                stbasicinfo20.bHeadunitPowerOffMode = !stbasicinfo20.bHeadunitPowerOffMode;
                                sendCarSetInfo(67, m_stBasicInfo.bHeadunitPowerOffMode ? 1 : 0);
                                break;
                            case R.id.BtnNext_LaneSense /* -1609957044 */:
                                int i2 = m_stBasicInfo.iLaneSense + 1;
                                sendCarSetInfo(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT, i2 <= 2 ? i2 : 2);
                                break;
                            case R.id.BtnNext_LeftSeat /* -1609957035 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 6});
                                break;
                            case R.id.BtnNext_MicSelect /* -1609957023 */:
                            case R.id.BtnPrev_MicSelect /* -1609956557 */:
                                stBasicInfo stbasicinfo21 = m_stBasicInfo;
                                stbasicinfo21.bMicSelect = !stbasicinfo21.bMicSelect;
                                SendCmdLstToCanbus(new byte[]{-35, 2, 1, m_stBasicInfo.bMicSelect ? (byte) 1 : (byte) 0});
                                break;
                            case R.id.BtnNext_PaddleShifting /* -1609957018 */:
                                SendCmdLstToCanbus(new byte[]{-58, 2, -89, 1});
                                break;
                            case R.id.BtnNext_PedestrianEmergencyBraking /* -1609957014 */:
                                int i3 = m_stBasicInfo.iPedestrianEmergencyBraking + 1;
                                sendCarSetInfo(EventUtils.CARTYPE_CHEVROLET_KEPAQI_LO, i3 <= 3 ? i3 : 3);
                                break;
                            case R.id.BtnNext_RadarOnOff /* -1609957003 */:
                            case R.id.BtnPrev_RadarOnOff /* -1609956537 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 4});
                                break;
                            case R.id.BtnNext_RearRadar /* -1609956996 */:
                            case R.id.BtnPrev_RearRadar /* -1609956530 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 13});
                                break;
                            case R.id.BtnNext_RightSeat /* -1609956980 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 8});
                                break;
                            case R.id.BtnNext_Speed /* -1609956969 */:
                                m_stBasicInfo.iSpeed--;
                                if (m_stBasicInfo.iSpeed < 0) {
                                    m_stBasicInfo.iSpeed = 1;
                                }
                                byte[] bArr3 = {-58, 2, 8, 0};
                                if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                    bArr3[2] = 12;
                                }
                                bArr3[3] = (byte) m_stBasicInfo.iSpeed;
                                SendCmdLstToCanbus(bArr3);
                                break;
                            case R.id.BtnNext_SteeringWheelHeat /* -1609956959 */:
                            case R.id.BtnPrev_SteeringWheelHeat /* -1609956493 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 5});
                                break;
                            case R.id.BtnNext_Suspension /* -1609956957 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 10});
                                break;
                            case R.id.BtnNext_Theme /* -1609956952 */:
                                SendCmdLstToCanbus(new byte[]{-58, 2, -20, 1});
                                break;
                            case R.id.BtnNext_TowHaul /* -1609956949 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 1});
                                break;
                            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                                stBasicInfo stbasicinfo22 = m_stBasicInfo;
                                stbasicinfo22.byHeadlightsOffDelay = (byte) (stbasicinfo22.byHeadlightsOffDelay + 1);
                                if (m_stBasicInfo.byHeadlightsOffDelay > 3) {
                                    m_stBasicInfo.byHeadlightsOffDelay = (byte) 0;
                                }
                                byte[] bArr4 = {-105, 2, 17, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr4 = new byte[]{-58, 2, 32, 0};
                                }
                                if (m_stBasicInfo.byHeadlightsOffDelay == 1) {
                                    bArr4[3] = 30;
                                } else if (m_stBasicInfo.byHeadlightsOffDelay == 2) {
                                    bArr4[3] = 60;
                                } else if (m_stBasicInfo.byHeadlightsOffDelay == 3) {
                                    bArr4[3] = 90;
                                } else {
                                    bArr4[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr4);
                                break;
                            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                                stBasicInfo stbasicinfo23 = m_stBasicInfo;
                                stbasicinfo23.bLockCarTurningLightsFlashing = !stbasicinfo23.bLockCarTurningLightsFlashing;
                                byte[] bArr5 = {-105, 2, 21, 0};
                                bArr5[3] = (byte) (m_stBasicInfo.bLockCarTurningLightsFlashing ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr5 = new byte[]{-58, 2, 35, 0};
                                    bArr5[3] = m_stBasicInfo.bLockCarTurningLightsFlashing ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr5);
                                break;
                            case R.id.BtnNext_ZhongkongSet40 /* -1609956893 */:
                                stBasicInfo stbasicinfo24 = m_stBasicInfo;
                                stbasicinfo24.bSuspensionInforDisplay = !stbasicinfo24.bSuspensionInforDisplay;
                                byte[] bArr6 = {-105, 2, 66, 0};
                                bArr6[3] = (byte) (m_stBasicInfo.bSuspensionInforDisplay ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr6 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 0};
                                    bArr6[3] = m_stBasicInfo.bSuspensionInforDisplay ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr6);
                                break;
                            case R.id.BtnNext_ZhongkongSet41 /* -1609956892 */:
                                stBasicInfo stbasicinfo25 = m_stBasicInfo;
                                stbasicinfo25.bTireJack = !stbasicinfo25.bTireJack;
                                byte[] bArr7 = {-105, 2, 67, 0};
                                bArr7[3] = (byte) (m_stBasicInfo.bTireJack ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr7 = new byte[]{-58, 2, -47, 0};
                                    bArr7[3] = m_stBasicInfo.bTireJack ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr7);
                                break;
                            case R.id.BtnNext_ZhongkongSet42 /* -1609956891 */:
                                stBasicInfo stbasicinfo26 = m_stBasicInfo;
                                stbasicinfo26.bTransportMode = !stbasicinfo26.bTransportMode;
                                byte[] bArr8 = {-105, 2, 68, 0};
                                bArr8[3] = (byte) (m_stBasicInfo.bTransportMode ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr8 = new byte[]{-58, 2, -46, 0};
                                    bArr8[3] = m_stBasicInfo.bTransportMode ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr8);
                                break;
                            case R.id.BtnNext_ZhongkongSet43 /* -1609956890 */:
                                stBasicInfo stbasicinfo27 = m_stBasicInfo;
                                stbasicinfo27.bWheelCalibrationMode = !stbasicinfo27.bWheelCalibrationMode;
                                byte[] bArr9 = {-105, 2, 69, 0};
                                bArr9[3] = (byte) (m_stBasicInfo.bWheelCalibrationMode ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr9 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_ACCEL_BRAKING_G_INFO, 0};
                                    bArr9[3] = m_stBasicInfo.bTransportMode ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr9);
                                break;
                            case R.id.BtnNext_ZhongkongSet44 /* -1609956889 */:
                                m_stBasicInfo.iVolume++;
                                if (m_stBasicInfo.iVolume > 38) {
                                    m_stBasicInfo.iVolume = 38;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 2, m_stBasicInfo.iVolume);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet45 /* -1609956888 */:
                                m_stBasicInfo.iBalance++;
                                if (m_stBasicInfo.iBalance > 19) {
                                    m_stBasicInfo.iBalance = 19;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 4, m_stBasicInfo.iBalance);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet46 /* -1609956887 */:
                                m_stBasicInfo.iFader++;
                                if (m_stBasicInfo.iFader > 19) {
                                    m_stBasicInfo.iFader = 19;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 3, m_stBasicInfo.iFader);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet47 /* -1609956886 */:
                                m_stBasicInfo.iBass++;
                                if (m_stBasicInfo.iBass > 19) {
                                    m_stBasicInfo.iBass = 19;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 5, m_stBasicInfo.iBass);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet48 /* -1609956885 */:
                                m_stBasicInfo.iMiddle++;
                                if (m_stBasicInfo.iMiddle > 19) {
                                    m_stBasicInfo.iMiddle = 19;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 7, m_stBasicInfo.iMiddle);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet49 /* -1609956884 */:
                                m_stBasicInfo.iTreble++;
                                if (m_stBasicInfo.iTreble > 19) {
                                    m_stBasicInfo.iTreble = 19;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 6, m_stBasicInfo.iTreble);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                                stBasicInfo stbasicinfo28 = m_stBasicInfo;
                                stbasicinfo28.bAuto_DimmingHighBeams = !stbasicinfo28.bAuto_DimmingHighBeams;
                                byte[] bArr10 = {-105, 2, 22, 0};
                                bArr10[3] = (byte) (m_stBasicInfo.bAuto_DimmingHighBeams ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr10 = new byte[]{-58, 2, 40, 0};
                                    bArr10[3] = m_stBasicInfo.bAuto_DimmingHighBeams ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr10);
                                break;
                            case R.id.BtnNext_ZhongkongSet51 /* -1609956881 */:
                                stBasicInfo stbasicinfo29 = m_stBasicInfo;
                                stbasicinfo29.bySpeed = (byte) (stbasicinfo29.bySpeed + 1);
                                if (m_stBasicInfo.bySpeed > 3) {
                                    m_stBasicInfo.bySpeed = (byte) 0;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 9, m_stBasicInfo.bySpeed);
                                    if (this.mAirSupplierID == 12 || this.mAirSupplierID == 4) {
                                        SaveSiyiCanSndSet();
                                        PostRefreshUI();
                                    }
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet52 /* -1609956880 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo30 = m_stBasicInfo;
                                    stbasicinfo30.bSurround_Sound = !stbasicinfo30.bSurround_Sound;
                                    SendXPAmpToCan((byte) 10, m_stBasicInfo.bSurround_Sound ? 1 : 0);
                                    if (this.mAirSupplierID == 12 || this.mAirSupplierID == 4) {
                                        SaveSiyiCanSndSet();
                                        PostRefreshUI();
                                    }
                                } else {
                                    stBasicInfo stbasicinfo31 = m_stBasicInfo;
                                    stbasicinfo31.bSurround_Sound = !stbasicinfo31.bSurround_Sound;
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet53 /* -1609956879 */:
                            case R.id.BtnPrev_ZhongkongSet53 /* -1609956414 */:
                                if (this.mAirSupplierID != 12 && this.mAirSupplierID != 18 && this.mAirSupplierID != 25 && this.mAirSupplierID != 4) {
                                    stBasicInfo stbasicinfo32 = m_stBasicInfo;
                                    stbasicinfo32.bAmplifier = !stbasicinfo32.bAmplifier;
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet54 /* -1609956878 */:
                            case R.id.BtnPrev_ZhongkongSet54 /* -1609956413 */:
                                stBasicInfo stbasicinfo33 = m_stBasicInfo;
                                stbasicinfo33.bAutomaticComfortSystem = !stbasicinfo33.bAutomaticComfortSystem;
                                byte[] bArr11 = {-105, 2, 84, 0};
                                bArr11[3] = (byte) (m_stBasicInfo.bAutomaticComfortSystem ? 2 : 1);
                                SendCmdLstToCanbus(bArr11);
                                break;
                            case R.id.BtnNext_ZhongkongSet55 /* -1609956877 */:
                                stBasicInfo stbasicinfo34 = m_stBasicInfo;
                                stbasicinfo34.byLockCarWhistle = (byte) (stbasicinfo34.byLockCarWhistle + 1);
                                if (m_stBasicInfo.byLockCarWhistle > 2) {
                                    m_stBasicInfo.byLockCarWhistle = (byte) 0;
                                }
                                byte[] bArr12 = {-105, 2, 85, 0};
                                if (m_stBasicInfo.byLockCarWhistle == 1) {
                                    bArr12[3] = 1;
                                } else if (m_stBasicInfo.byLockCarWhistle == 2) {
                                    bArr12[3] = 2;
                                } else {
                                    bArr12[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr12);
                                break;
                            case R.id.BtnNext_ZhongkongSet56 /* -1609956876 */:
                                stBasicInfo stbasicinfo35 = m_stBasicInfo;
                                stbasicinfo35.byRemoteStartsWhistle = !stbasicinfo35.byRemoteStartsWhistle;
                                byte[] bArr13 = {-105, 2, 40, 0};
                                bArr13[3] = (byte) (m_stBasicInfo.byRemoteStartsWhistle ? 2 : 1);
                                SendCmdLstToCanbus(bArr13);
                                break;
                            case R.id.BtnNext_ZhongkongSet57 /* -1609956875 */:
                            case R.id.BtnPrev_ZhongkongSet57 /* -1609956410 */:
                                stBasicInfo stbasicinfo36 = m_stBasicInfo;
                                stbasicinfo36.bCorneringLights = !stbasicinfo36.bCorneringLights;
                                byte[] bArr14 = {-58, 2, 37, 0};
                                bArr14[3] = m_stBasicInfo.bCorneringLights ? (byte) 1 : (byte) 0;
                                SendCmdLstToCanbus(bArr14);
                                break;
                            case R.id.BtnNext_ZhongkongSet58 /* -1609956874 */:
                                m_stBasicInfo.bHeadlightSensitivity++;
                                if (m_stBasicInfo.bHeadlightSensitivity > 2) {
                                    m_stBasicInfo.bHeadlightSensitivity = 0;
                                }
                                byte[] bArr15 = {-58, 2, 41, 0};
                                bArr15[3] = (byte) (m_stBasicInfo.bHeadlightSensitivity + 1);
                                SendCmdLstToCanbus(bArr15);
                                break;
                            case R.id.BtnNext_ZhongkongSet59 /* -1609956873 */:
                            case R.id.BtnPrev_ZhongkongSet59 /* -1609956408 */:
                                stBasicInfo stbasicinfo37 = m_stBasicInfo;
                                stbasicinfo37.bGreetingLights = !stbasicinfo37.bGreetingLights;
                                byte[] bArr16 = {-58, 2, 42, 0};
                                bArr16[3] = m_stBasicInfo.bGreetingLights ? (byte) 1 : (byte) 0;
                                SendCmdLstToCanbus(bArr16);
                                break;
                            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                                stBasicInfo stbasicinfo38 = m_stBasicInfo;
                                stbasicinfo38.bAutomaticDoorLocking = !stbasicinfo38.bAutomaticDoorLocking;
                                byte[] bArr17 = {-105, 2, 32, 0};
                                bArr17[3] = (byte) (m_stBasicInfo.bAutomaticDoorLocking ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr17 = new byte[]{-58, 2, 48, 0};
                                    bArr17[3] = m_stBasicInfo.bAutomaticDoorLocking ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr17);
                                break;
                            case R.id.BtnNext_ZhongkongSet60 /* -1609956871 */:
                            case R.id.BtnPrev_ZhongkongSet60 /* -1609956406 */:
                                stBasicInfo stbasicinfo39 = m_stBasicInfo;
                                stbasicinfo39.bLockCarTurningLightsFlashing = !stbasicinfo39.bLockCarTurningLightsFlashing;
                                byte[] bArr18 = {-58, 2, 50, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr18 = new byte[]{-58, 2, 50, 0};
                                    bArr18[3] = m_stBasicInfo.bLockCarTurningLightsFlashing ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr18);
                                break;
                            case R.id.BtnNext_ZhongkongSet61 /* -1609956870 */:
                            case R.id.BtnPrev_ZhongkongSet61 /* -1609956405 */:
                                stBasicInfo stbasicinfo40 = m_stBasicInfo;
                                stbasicinfo40.bRemoteStartHum = !stbasicinfo40.bRemoteStartHum;
                                byte[] bArr19 = {-58, 2, 59, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr19 = (this.mCustomerType == 4 || this.mCustomerType == 61) ? new byte[]{-58, 2, -29, 0} : new byte[]{-58, 2, 59, 0};
                                    bArr19[3] = m_stBasicInfo.bRemoteStartHum ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr19);
                                break;
                            case R.id.BtnNext_ZhongkongSet62 /* -1609956869 */:
                            case R.id.BtnPrev_ZhongkongSet62 /* -1609956404 */:
                                stBasicInfo stbasicinfo41 = m_stBasicInfo;
                                stbasicinfo41.bRemoteDoorUnlock = !stbasicinfo41.bRemoteDoorUnlock;
                                byte[] bArr20 = {-58, 2, 60, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr20 = new byte[]{-58, 2, 60, 0};
                                    bArr20[3] = m_stBasicInfo.bRemoteDoorUnlock ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr20);
                                break;
                            case R.id.BtnNext_ZhongkongSet63 /* -1609956868 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo42 = m_stBasicInfo;
                                    stbasicinfo42.byCompasspoint = (byte) (stbasicinfo42.byCompasspoint + 1);
                                    if (m_stBasicInfo.byCompasspoint > 8) {
                                        m_stBasicInfo.byCompasspoint = (byte) 0;
                                    }
                                    byte[] bArr21 = {-55, 2, -80, 0};
                                    switch (m_stBasicInfo.byCompasspoint) {
                                        case 0:
                                            bArr21[2] = 0;
                                            break;
                                        case 1:
                                            bArr21[2] = 8;
                                            break;
                                        case 2:
                                            bArr21[2] = 16;
                                            break;
                                        case 3:
                                            bArr21[2] = 24;
                                            break;
                                        case 4:
                                            bArr21[2] = 32;
                                            break;
                                        case 5:
                                            bArr21[2] = 40;
                                            break;
                                        case 6:
                                            bArr21[2] = 48;
                                            break;
                                        case 7:
                                            bArr21[2] = 56;
                                            break;
                                        case 8:
                                            bArr21[2] = 64;
                                            break;
                                        default:
                                            bArr21[2] = 0;
                                            break;
                                    }
                                    SendCmdLstToCanbus(bArr21);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet64 /* -1609956867 */:
                            case R.id.BtnPrev_ZhongkongSet64 /* -1609956402 */:
                                stBasicInfo stbasicinfo43 = m_stBasicInfo;
                                stbasicinfo43.bMenuAvailability = !stbasicinfo43.bMenuAvailability;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr22 = {-58, 2, -64, 0};
                                    bArr22[3] = m_stBasicInfo.bMenuAvailability ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr22);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet65 /* -1609956866 */:
                            case R.id.BtnPrev_ZhongkongSet65 /* -1609956401 */:
                                stBasicInfo stbasicinfo44 = m_stBasicInfo;
                                stbasicinfo44.bAutomaticParkingBrakePark = !stbasicinfo44.bAutomaticParkingBrakePark;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr23 = {-58, 2, Golf7CanService.DT_GOLF7_UNIT_INFOR, 0};
                                    bArr23[3] = m_stBasicInfo.bAutomaticParkingBrakePark ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr23);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet66 /* -1609956865 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bFuelConsumption++;
                                    if (m_stBasicInfo.bFuelConsumption > 3) {
                                        m_stBasicInfo.bFuelConsumption = 0;
                                    }
                                    byte[] bArr24 = {-58, 2, 5, 0};
                                    bArr24[3] = (byte) m_stBasicInfo.bFuelConsumption;
                                    SendCmdLstToCanbus(bArr24);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet67 /* -1609956864 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bDistance++;
                                    if (m_stBasicInfo.bDistance > 1) {
                                        m_stBasicInfo.bDistance = 0;
                                    }
                                    byte[] bArr25 = {-58, 2, 3, 0};
                                    bArr25[3] = (byte) m_stBasicInfo.bDistance;
                                    SendCmdLstToCanbus(bArr25);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet68 /* -1609956863 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bTemperature++;
                                    if (m_stBasicInfo.bTemperature > 1) {
                                        m_stBasicInfo.bTemperature = 0;
                                    }
                                    byte[] bArr26 = {-58, 2, 4, 0};
                                    bArr26[3] = (byte) m_stBasicInfo.bTemperature;
                                    SendCmdLstToCanbus(bArr26);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet69 /* -1609956862 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bPressure++;
                                    if (m_stBasicInfo.bPressure > 2) {
                                        m_stBasicInfo.bPressure = 0;
                                    }
                                    byte[] bArr27 = {-58, 2, 7, 0};
                                    bArr27[3] = (byte) m_stBasicInfo.bPressure;
                                    SendCmdLstToCanbus(bArr27);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                                stBasicInfo stbasicinfo45 = m_stBasicInfo;
                                stbasicinfo45.bDrivingAutomaticlatch = !stbasicinfo45.bDrivingAutomaticlatch;
                                byte[] bArr28 = {-105, 2, 33, 0};
                                bArr28[3] = (byte) (m_stBasicInfo.bDrivingAutomaticlatch ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr28 = new byte[]{-58, 2, 53, 0};
                                    bArr28[3] = m_stBasicInfo.bDrivingAutomaticlatch ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr28);
                                break;
                            case R.id.BtnNext_ZhongkongSet70 /* -1609956860 */:
                            case R.id.BtnPrev_ZhongkongSet70 /* -1609956395 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr29 = {EventUtils.CMD_DISC_AUTO_IN, 2, 1, 0};
                                    bArr29[3] = 83;
                                    SendCmdLstToCanbus(bArr29);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet71 /* -1609956859 */:
                            case R.id.BtnPrev_ZhongkongSet71 /* -1609956394 */:
                                stBasicInfo stbasicinfo46 = m_stBasicInfo;
                                stbasicinfo46.bMeterShowsTheOilSavingMode = !stbasicinfo46.bMeterShowsTheOilSavingMode;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr30 = {-58, 2, -30, 0};
                                    bArr30[3] = m_stBasicInfo.bMeterShowsTheOilSavingMode ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr30);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet72 /* -1609956858 */:
                            case R.id.BtnPrev_ZhongkongSet72 /* -1609956393 */:
                                stBasicInfo stbasicinfo47 = m_stBasicInfo;
                                stbasicinfo47.bLightsFlickerWhenLowered = !stbasicinfo47.bLightsFlickerWhenLowered;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr31 = {-58, 2, -28, 0};
                                    bArr31[3] = m_stBasicInfo.bLightsFlickerWhenLowered ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr31);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet73 /* -1609956857 */:
                            case R.id.BtnPrev_ZhongkongSet73 /* -1609956392 */:
                                stBasicInfo stbasicinfo48 = m_stBasicInfo;
                                stbasicinfo48.bHornHonksWhenTheRemoteControlIsLowered = !stbasicinfo48.bHornHonksWhenTheRemoteControlIsLowered;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr32 = {-58, 2, -27, 0};
                                    bArr32[3] = m_stBasicInfo.bHornHonksWhenTheRemoteControlIsLowered ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr32);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet74 /* -1609956856 */:
                            case R.id.BtnPrev_ZhongkongSet74 /* -1609956391 */:
                                stBasicInfo stbasicinfo49 = m_stBasicInfo;
                                stbasicinfo49.bAirSuspensionMode = !stbasicinfo49.bAirSuspensionMode;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr33 = {-58, 2, -26, 0};
                                    bArr33[3] = m_stBasicInfo.bAirSuspensionMode ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr33);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet75 /* -1609956855 */:
                            case R.id.BtnPrev_ZhongkongSet75 /* -1609956390 */:
                                stBasicInfo stbasicinfo50 = m_stBasicInfo;
                                stbasicinfo50.bInstrumentDisplaysTheNavigationCornersInTurn = !stbasicinfo50.bInstrumentDisplaysTheNavigationCornersInTurn;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr34 = {-58, 2, -31, 0};
                                    bArr34[3] = m_stBasicInfo.bInstrumentDisplaysTheNavigationCornersInTurn ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr34);
                                }
                                break;
                            case R.id.BtnNext_ZhongkongSet76 /* -1609956854 */:
                                m_stBasicInfo.iOriginalVehiclePowerAmplifierControl++;
                                if (m_stBasicInfo.iOriginalVehiclePowerAmplifierControl > 2) {
                                    m_stBasicInfo.iOriginalVehiclePowerAmplifierControl = 2;
                                    this.mProvider.updateRecord(SysProviderOpt.SYS_ORIGINAL_AMP_KEY, m_stBasicInfo.iOriginalVehiclePowerAmplifierControl + "");
                                }
                                if (m_stBasicInfo.iOriginalVehiclePowerAmplifierControl == 2) {
                                    SendXPAmpToCan((byte) 8, EventUtils.CARTYPE_Badao_HI_HI);
                                } else {
                                    SendXPAmpToCan((byte) 8, m_stBasicInfo.iOriginalVehiclePowerAmplifierControl);
                                }
                                PostRefreshUI();
                                break;
                            case R.id.BtnNext_ZhongkongSet77 /* -1609956853 */:
                                byte[] bArr35 = {-58, 2, 43, 0};
                                m_stBasicInfo.iLightLevel++;
                                if (m_stBasicInfo.iLightLevel > 6) {
                                    m_stBasicInfo.iLightLevel = 6;
                                }
                                bArr35[3] = (byte) m_stBasicInfo.iLightLevel;
                                SendCmdLstToCanbus(bArr35);
                                break;
                            case R.id.BtnNext_ZhongkongSet78 /* -1609956852 */:
                                byte[] bArr36 = {-58, 2, -89, 1};
                                if (this.mAirSupplierID == 25) {
                                    bArr36[2] = -59;
                                }
                                SendCmdLstToCanbus(bArr36);
                                break;
                            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                stBasicInfo stbasicinfo51 = m_stBasicInfo;
                                stbasicinfo51.bAutomaticallyUnlock = !stbasicinfo51.bAutomaticallyUnlock;
                                byte[] bArr37 = {-105, 2, 34, 0};
                                bArr37[3] = (byte) (m_stBasicInfo.bAutomaticallyUnlock ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr37 = new byte[]{-58, 2, 49, 0};
                                    bArr37[3] = m_stBasicInfo.bAutomaticallyUnlock ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr37);
                                break;
                            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                stBasicInfo stbasicinfo52 = m_stBasicInfo;
                                stbasicinfo52.bCarLockToneSounds = !stbasicinfo52.bCarLockToneSounds;
                                byte[] bArr38 = {-105, 2, 35, 0};
                                bArr38[3] = (byte) (m_stBasicInfo.bCarLockToneSounds ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr38 = new byte[]{-58, 2, 55, 0};
                                    m_stBasicInfo.bCarLockToneSounds2++;
                                    if (this.mLogoType == 273) {
                                        if (m_stBasicInfo.bCarLockToneSounds2 > 1) {
                                            m_stBasicInfo.bCarLockToneSounds2 = 0;
                                        }
                                        bArr38[2] = 51;
                                    } else if (m_stBasicInfo.bCarLockToneSounds2 > 2) {
                                        m_stBasicInfo.bCarLockToneSounds2 = 0;
                                    }
                                    bArr38[3] = (byte) m_stBasicInfo.bCarLockToneSounds2;
                                }
                                SendCmdLstToCanbus(bArr38);
                                break;
                            case R.id.BtnPrev_AUX1 /* -1609956706 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 15});
                                break;
                            case R.id.BtnPrev_AUX2 /* -1609956705 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 16});
                                break;
                            case R.id.BtnPrev_AUX3 /* -1609956704 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 18});
                                break;
                            case R.id.BtnPrev_AUX4 /* -1609956703 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 19});
                                break;
                            case R.id.BtnPrev_AUX5 /* -1609956702 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 20});
                                break;
                            case R.id.BtnPrev_AutoSeatheatSteeringWheelHeat /* -1609956667 */:
                                if (this.mAirSupplierID == 18) {
                                    stBasicInfo stbasicinfo53 = m_stBasicInfo;
                                    stbasicinfo53.bAutoStartsdrivingSeatAndSteereWheelHeating = !stbasicinfo53.bAutoStartsdrivingSeatAndSteereWheelHeating;
                                    sendCarSetInfo(145, m_stBasicInfo.bAutoStartsdrivingSeatAndSteereWheelHeating ? 1 : 0);
                                }
                                break;
                            case R.id.BtnPrev_AutoStartStop /* -1609956666 */:
                                stBasicInfo stbasicinfo54 = m_stBasicInfo;
                                stbasicinfo54.bAutoStartStop = !stbasicinfo54.bAutoStartStop;
                                sendCarSetInfo(68, m_stBasicInfo.bAutoStartStop ? 1 : 0);
                                break;
                            case R.id.BtnPrev_DoorOffPowerOff /* -1609956623 */:
                                m_stBasicInfo.iDoorOffKeyOffPowerDelay--;
                                if (m_stBasicInfo.iDoorOffKeyOffPowerDelay < 0) {
                                    m_stBasicInfo.iDoorOffKeyOffPowerDelay = 0;
                                }
                                if (this.mAirSupplierID == 25) {
                                    if (m_stBasicInfo.iDoorOffKeyOffPowerDelay != 1) {
                                        if (m_stBasicInfo.iDoorOffKeyOffPowerDelay == 2) {
                                            i = 20;
                                        } else {
                                            i = m_stBasicInfo.iDoorOffKeyOffPowerDelay == 3 ? 40 : 0;
                                        }
                                    }
                                    sendCarSetInfo(68, i);
                                }
                                break;
                            case R.id.BtnPrev_DoorOnPowerOff /* -1609956622 */:
                                m_stBasicInfo.iDoorOnKeyOffPowerDelay--;
                                if (m_stBasicInfo.iDoorOnKeyOffPowerDelay < 0) {
                                    m_stBasicInfo.iDoorOnKeyOffPowerDelay = 0;
                                }
                                if (this.mAirSupplierID == 25) {
                                    if (m_stBasicInfo.iDoorOnKeyOffPowerDelay != 1) {
                                        if (m_stBasicInfo.iDoorOnKeyOffPowerDelay == 2) {
                                            i = 20;
                                        } else {
                                            i = m_stBasicInfo.iDoorOnKeyOffPowerDelay == 3 ? 40 : 0;
                                        }
                                    }
                                    sendCarSetInfo(67, i);
                                }
                                break;
                            case R.id.BtnPrev_EngineHeadlightsOffDelay /* -1609956609 */:
                                stBasicInfo stbasicinfo55 = m_stBasicInfo;
                                stbasicinfo55.byEngineHeadlightsOffDelay = (byte) (stbasicinfo55.byEngineHeadlightsOffDelay - 1);
                                if (m_stBasicInfo.byEngineHeadlightsOffDelay < 0) {
                                    m_stBasicInfo.byEngineHeadlightsOffDelay = (byte) 3;
                                }
                                byte[] bArr39 = {-105, 2, 50, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr39 = new byte[]{-58, 2, 64, 0};
                                }
                                if (m_stBasicInfo.byEngineHeadlightsOffDelay == 1) {
                                    bArr39[3] = 30;
                                } else if (m_stBasicInfo.byEngineHeadlightsOffDelay == 2) {
                                    bArr39[3] = 60;
                                } else if (m_stBasicInfo.byEngineHeadlightsOffDelay == 3) {
                                    bArr39[3] = 90;
                                } else {
                                    bArr39[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr39);
                                break;
                            case R.id.BtnPrev_LaneSense /* -1609956578 */:
                                int i4 = m_stBasicInfo.iLaneSense - 1;
                                sendCarSetInfo(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT, i4 >= 0 ? i4 : 0);
                                break;
                            case R.id.BtnPrev_LeftSeat /* -1609956569 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 7});
                                break;
                            case R.id.BtnPrev_PaddleShifting /* -1609956552 */:
                                SendCmdLstToCanbus(new byte[]{-58, 2, -89, 0});
                                break;
                            case R.id.BtnPrev_PedestrianEmergencyBraking /* -1609956548 */:
                                int i5 = m_stBasicInfo.iPedestrianEmergencyBraking - 1;
                                sendCarSetInfo(EventUtils.CARTYPE_CHEVROLET_KEPAQI_LO, i5 >= 0 ? i5 : 0);
                                break;
                            case R.id.BtnPrev_PowerSidestep /* -1609956545 */:
                                stBasicInfo stbasicinfo56 = m_stBasicInfo;
                                stbasicinfo56.bPowerSidestep = !stbasicinfo56.bPowerSidestep;
                                sendCarSetInfo(EventUtils.CARTYPE_OLD_TEANA_LO, m_stBasicInfo.bPowerSidestep ? 1 : 0);
                                break;
                            case R.id.BtnPrev_PowerSteering /* -1609956544 */:
                                int i6 = m_stBasicInfo.iPowerSteering - 1;
                                int i7 = i6 >= 0 ? i6 : 0;
                                byte[] bArr40 = {-58, 2, -88, 0};
                                bArr40[3] = (byte) i7;
                                SendCmdLstToCanbus(bArr40);
                                break;
                            case R.id.BtnPrev_PowerSupply /* -1609956543 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 3});
                                break;
                            case R.id.BtnPrev_RadioOffDoorInstalled /* -1609956535 */:
                                if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                    int i8 = m_stBasicInfo.iRadioOffDoorInstalled - 1;
                                    if (i8 < 0) {
                                        i8 = 0;
                                    }
                                    if (i8 != 1) {
                                        i = i8 == 2 ? 20 : i8 == 3 ? 40 : 0;
                                    }
                                    sendCarSetInfo(67, i);
                                }
                                break;
                            case R.id.BtnPrev_RadioOffDoorRemoved /* -1609956534 */:
                                if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                    int i9 = m_stBasicInfo.iRadioOffDoorRemoved - 1;
                                    if (i9 < 0) {
                                        i9 = 0;
                                    }
                                    if (i9 != 1) {
                                        i = i9 == 2 ? 20 : i9 == 3 ? 40 : 0;
                                    }
                                    sendCarSetInfo(68, i);
                                }
                                break;
                            case R.id.BtnPrev_RightSeat /* -1609956514 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 9});
                                break;
                            case R.id.BtnPrev_Speed /* -1609956503 */:
                                m_stBasicInfo.iSpeed++;
                                if (m_stBasicInfo.iSpeed > 1) {
                                    m_stBasicInfo.iSpeed = 0;
                                }
                                byte[] bArr41 = {-58, 2, 8, 0};
                                if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                    bArr41[2] = 12;
                                }
                                bArr41[3] = (byte) m_stBasicInfo.iSpeed;
                                SendCmdLstToCanbus(bArr41);
                                break;
                            case R.id.BtnPrev_Suspension /* -1609956491 */:
                                SendCmdLstToCanbus(new byte[]{-48, 1, 11});
                                break;
                            case R.id.BtnPrev_Theme /* -1609956486 */:
                                SendCmdLstToCanbus(new byte[]{-58, 2, -20, 0});
                                break;
                            case R.id.BtnPrev_TractionControlBtn /* -1609956482 */:
                                stBasicInfo stbasicinfo57 = m_stBasicInfo;
                                stbasicinfo57.bTractionControlButton = !stbasicinfo57.bTractionControlButton;
                                byte[] bArr42 = {-58, 2, -88, 0};
                                bArr42[3] = m_stBasicInfo.bTractionControlButton ? (byte) 1 : (byte) 0;
                                SendCmdLstToCanbus(bArr42);
                                break;
                            case R.id.BtnPrev_Trailer /* -1609956481 */:
                                byte[] bArr43 = {-58, 2, 80, 0};
                                m_stBasicInfo.iTrailer--;
                                if (m_stBasicInfo.iTrailer < 1) {
                                    m_stBasicInfo.iTrailer = 1;
                                }
                                bArr43[3] = (byte) m_stBasicInfo.iTrailer;
                                SendCmdLstToCanbus(bArr43);
                                break;
                            case R.id.BtnPrev_TrailerBrakeType /* -1609956480 */:
                                byte[] bArr44 = {-58, 2, 81, 0};
                                m_stBasicInfo.iTrailerBrakeType--;
                                if (m_stBasicInfo.iTrailerBrakeType < 0) {
                                    m_stBasicInfo.iTrailerBrakeType = 0;
                                }
                                bArr44[3] = (byte) m_stBasicInfo.iTrailerBrakeType;
                                SendCmdLstToCanbus(bArr44);
                                break;
                            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                                stBasicInfo stbasicinfo58 = m_stBasicInfo;
                                stbasicinfo58.byHeadlightsOffDelay = (byte) (stbasicinfo58.byHeadlightsOffDelay - 1);
                                if (m_stBasicInfo.byHeadlightsOffDelay < 0) {
                                    m_stBasicInfo.byHeadlightsOffDelay = (byte) 3;
                                }
                                byte[] bArr45 = {-105, 2, 17, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr45 = new byte[]{-58, 2, 32, 0};
                                }
                                if (m_stBasicInfo.byHeadlightsOffDelay == 1) {
                                    bArr45[3] = 30;
                                } else if (m_stBasicInfo.byHeadlightsOffDelay == 2) {
                                    bArr45[3] = 60;
                                } else if (m_stBasicInfo.byHeadlightsOffDelay == 3) {
                                    bArr45[3] = 90;
                                } else {
                                    bArr45[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr45);
                                break;
                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                stBasicInfo stbasicinfo59 = m_stBasicInfo;
                                stbasicinfo59.byHeadlightsAutomaticallyTurnOn = (byte) (stbasicinfo59.byHeadlightsAutomaticallyTurnOn - 1);
                                if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn < 0) {
                                    m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 3;
                                }
                                byte[] bArr46 = {-105, 2, 18, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr46 = new byte[]{-58, 2, 33, 0};
                                }
                                if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 1) {
                                    bArr46[3] = 30;
                                } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 2) {
                                    bArr46[3] = 60;
                                } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 3) {
                                    bArr46[3] = 90;
                                } else {
                                    bArr46[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr46);
                                break;
                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                stBasicInfo stbasicinfo60 = m_stBasicInfo;
                                stbasicinfo60.bFirstCarkeysToUnlock = !stbasicinfo60.bFirstCarkeysToUnlock;
                                byte[] bArr47 = {-105, 2, 36, 0};
                                bArr47[3] = (byte) (m_stBasicInfo.bFirstCarkeysToUnlock ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr47 = new byte[]{-58, 2, 52, 0};
                                    bArr47[3] = m_stBasicInfo.bFirstCarkeysToUnlock ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr47);
                                break;
                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                stBasicInfo stbasicinfo61 = m_stBasicInfo;
                                stbasicinfo61.bKeylessEntry = !stbasicinfo61.bKeylessEntry;
                                byte[] bArr48 = {-105, 2, 37, 0};
                                bArr48[3] = (byte) (m_stBasicInfo.bKeylessEntry ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr48 = new byte[]{-58, 2, 54, 0};
                                    bArr48[3] = m_stBasicInfo.bKeylessEntry ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr48);
                                break;
                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                stBasicInfo stbasicinfo62 = m_stBasicInfo;
                                stbasicinfo62.bSmartKeyPersonalization = !stbasicinfo62.bSmartKeyPersonalization;
                                byte[] bArr49 = {-105, 2, 38, 0};
                                bArr49[3] = (byte) (m_stBasicInfo.bSmartKeyPersonalization ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr49 = new byte[]{-58, 2, 56, 0};
                                    bArr49[3] = m_stBasicInfo.bSmartKeyPersonalization ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr49);
                                break;
                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                stBasicInfo stbasicinfo63 = m_stBasicInfo;
                                stbasicinfo63.bPowerTailgateAlarm = !stbasicinfo63.bPowerTailgateAlarm;
                                byte[] bArr50 = {-105, 2, 39, 0};
                                bArr50[3] = (byte) (m_stBasicInfo.bPowerTailgateAlarm ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr50 = new byte[]{-58, 2, 57, 0};
                                    bArr50[3] = m_stBasicInfo.bPowerTailgateAlarm ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr50);
                                break;
                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                stBasicInfo stbasicinfo64 = m_stBasicInfo;
                                stbasicinfo64.bDoorAlarm = !stbasicinfo64.bDoorAlarm;
                                byte[] bArr51 = {-105, 2, 40, 0};
                                bArr51[3] = (byte) (m_stBasicInfo.bDoorAlarm ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr51 = new byte[]{-58, 2, 58, 0};
                                    bArr51[3] = m_stBasicInfo.bDoorAlarm ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr51);
                                break;
                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                stBasicInfo stbasicinfo65 = m_stBasicInfo;
                                stbasicinfo65.bSeatConvenientAccess = !stbasicinfo65.bSeatConvenientAccess;
                                byte[] bArr52 = {-105, 2, 49, 0};
                                bArr52[3] = (byte) (m_stBasicInfo.bSeatConvenientAccess ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr52 = new byte[]{-58, 2, 66, 0};
                                    bArr52[3] = m_stBasicInfo.bSeatConvenientAccess ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr52);
                                break;
                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                stBasicInfo stbasicinfo66 = m_stBasicInfo;
                                stbasicinfo66.byEnginePowerOffDelay = (byte) (stbasicinfo66.byEnginePowerOffDelay - 1);
                                if (m_stBasicInfo.byEnginePowerOffDelay < 0) {
                                    m_stBasicInfo.byEnginePowerOffDelay = (byte) 3;
                                }
                                byte[] bArr53 = {-105, 2, 50, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr53 = new byte[]{-58, 2, 65, 0};
                                }
                                if (m_stBasicInfo.byEnginePowerOffDelay == 1) {
                                    bArr53[3] = 3;
                                } else if (m_stBasicInfo.byEnginePowerOffDelay == 2) {
                                    bArr53[3] = 20;
                                } else if (m_stBasicInfo.byEnginePowerOffDelay == 3) {
                                    bArr53[3] = 40;
                                } else {
                                    bArr53[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr53);
                                break;
                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                stBasicInfo stbasicinfo67 = m_stBasicInfo;
                                stbasicinfo67.bDimmingRearviewMirror = !stbasicinfo67.bDimmingRearviewMirror;
                                byte[] bArr54 = {-105, 2, 81, 0};
                                bArr54[3] = (byte) (m_stBasicInfo.bDimmingRearviewMirror ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr54 = new byte[]{-58, 2, 39, 0};
                                    bArr54[3] = m_stBasicInfo.bDimmingRearviewMirror ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr54);
                                break;
                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                stBasicInfo stbasicinfo68 = m_stBasicInfo;
                                stbasicinfo68.byUnitSet = (byte) (stbasicinfo68.byUnitSet - 1);
                                if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                    if (m_stBasicInfo.byUnitSet < 0) {
                                        m_stBasicInfo.byUnitSet = (byte) 0;
                                    }
                                } else if (m_stBasicInfo.byUnitSet < 0) {
                                    m_stBasicInfo.byUnitSet = (byte) 1;
                                }
                                byte[] bArr55 = {-105, 2, 82, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr55 = new byte[]{-58, 2, 1, 0};
                                }
                                bArr55[3] = m_stBasicInfo.byUnitSet;
                                SendCmdLstToCanbus(bArr55);
                                break;
                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                byte[] bArr56 = {-105, 2, 83, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    byte[] bArr57 = {-58, 2, 0, 0};
                                    Log.i(TAG, "onClick:mCustomerType " + this.mCustomerType + " | " + this.mCarType);
                                    if (this.mCustomerType == 4 && this.mCarType == 97) {
                                        stBasicInfo stbasicinfo69 = m_stBasicInfo;
                                        stbasicinfo69.byLanguageSet = (byte) (stbasicinfo69.byLanguageSet - 1);
                                        if (m_stBasicInfo.byLanguageSet < 0) {
                                            m_stBasicInfo.byLanguageSet = (byte) 4;
                                        }
                                    } else {
                                        stBasicInfo stbasicinfo70 = m_stBasicInfo;
                                        stbasicinfo70.byLanguageSet = (byte) (stbasicinfo70.byLanguageSet - 1);
                                        if (m_stBasicInfo.byLanguageSet < 0) {
                                            m_stBasicInfo.byLanguageSet = (byte) 13;
                                        }
                                    }
                                    bArr57[3] = m_stBasicInfo.byLanguageSet;
                                    SendCmdLstToCanbus(bArr57);
                                } else {
                                    if (m_stBasicInfo.byLanguageSet == 0) {
                                        m_stBasicInfo.byLanguageSet = (byte) 1;
                                        bArr56[3] = 9;
                                    } else {
                                        m_stBasicInfo.byLanguageSet = (byte) 0;
                                        bArr56[3] = 1;
                                    }
                                    SendCmdLstToCanbus(bArr56);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                stBasicInfo stbasicinfo71 = m_stBasicInfo;
                                stbasicinfo71.bHeadlightWipersStartAutomatically = !stbasicinfo71.bHeadlightWipersStartAutomatically;
                                byte[] bArr58 = {-105, 2, 19, 0};
                                bArr58[3] = (byte) (m_stBasicInfo.bHeadlightWipersStartAutomatically ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr58 = new byte[]{-58, 2, 38, 0};
                                    if (this.mLogoType == 273) {
                                        bArr58[2] = 34;
                                    }
                                    bArr58[3] = m_stBasicInfo.bHeadlightWipersStartAutomatically ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr58);
                                break;
                            case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                stBasicInfo stbasicinfo72 = m_stBasicInfo;
                                stbasicinfo72.bAutomaticallyStartsdrivingSeatHeating = !stbasicinfo72.bAutomaticallyStartsdrivingSeatHeating;
                                byte[] bArr59 = {-105, 2, 84, 0};
                                bArr59[3] = (byte) (m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr59 = new byte[]{-58, 2, -112, 0};
                                    m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2--;
                                    if (m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 < 0) {
                                        m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 = 2;
                                    }
                                    bArr59[3] = (byte) m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2;
                                }
                                SendCmdLstToCanbus(bArr59);
                                break;
                            case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo73 = m_stBasicInfo;
                                    stbasicinfo73.byCompassCalibration = !stbasicinfo73.byCompassCalibration;
                                    byte[] bArr60 = {-58, 2, -79, 0};
                                    bArr60[3] = m_stBasicInfo.byCompassCalibration ? (byte) 1 : (byte) 0;
                                    SendCmdLstToCanbus(bArr60);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet22 /* -1609956450 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo74 = m_stBasicInfo;
                                    stbasicinfo74.byCompassdeviation = (byte) (stbasicinfo74.byCompassdeviation - 1);
                                    if (m_stBasicInfo.byCompassdeviation < 0) {
                                        m_stBasicInfo.byCompassdeviation = (byte) 15;
                                    }
                                    byte[] bArr61 = {-58, 2, -80, 0};
                                    bArr61[3] = m_stBasicInfo.byCompassdeviation;
                                    SendCmdLstToCanbus(bArr61);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                                stBasicInfo stbasicinfo75 = m_stBasicInfo;
                                stbasicinfo75.byParkingRadarParksense = (byte) (stbasicinfo75.byParkingRadarParksense - 1);
                                byte[] bArr62 = {-105, 2, 1, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr62 = new byte[]{-58, 2, -96, 0};
                                    if (m_stBasicInfo.byParkingRadarParksense < 0) {
                                        m_stBasicInfo.byParkingRadarParksense = (byte) 1;
                                    }
                                    bArr62[3] = m_stBasicInfo.byParkingRadarParksense;
                                } else {
                                    if (m_stBasicInfo.byParkingRadarParksense < 1) {
                                        m_stBasicInfo.byParkingRadarParksense = (byte) 2;
                                    }
                                    bArr62[3] = m_stBasicInfo.byParkingRadarParksense;
                                }
                                SendCmdLstToCanbus(bArr62);
                                break;
                            case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                                stBasicInfo stbasicinfo76 = m_stBasicInfo;
                                stbasicinfo76.byVolumeAgoParksense = (byte) (stbasicinfo76.byVolumeAgoParksense - 1);
                                byte[] bArr63 = {-105, 2, 2, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr63 = new byte[]{-58, 2, -95, 0};
                                    if (m_stBasicInfo.byVolumeAgoParksense < 0) {
                                        m_stBasicInfo.byVolumeAgoParksense = (byte) 2;
                                    }
                                    bArr63[3] = m_stBasicInfo.byVolumeAgoParksense;
                                } else {
                                    if (m_stBasicInfo.byVolumeAgoParksense < 1) {
                                        m_stBasicInfo.byVolumeAgoParksense = (byte) 3;
                                    }
                                    bArr63[3] = (byte) (m_stBasicInfo.byVolumeAgoParksense - 1);
                                }
                                SendCmdLstToCanbus(bArr63);
                                break;
                            case R.id.BtnPrev_ZhongkongSet25 /* -1609956447 */:
                                stBasicInfo stbasicinfo77 = m_stBasicInfo;
                                stbasicinfo77.byAfterParksenseVolume = (byte) (stbasicinfo77.byAfterParksenseVolume - 1);
                                byte[] bArr64 = {-105, 2, 3, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr64 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 0};
                                    if (m_stBasicInfo.byAfterParksenseVolume < 0) {
                                        m_stBasicInfo.byAfterParksenseVolume = (byte) 2;
                                    }
                                    bArr64[3] = m_stBasicInfo.byAfterParksenseVolume;
                                } else {
                                    if (m_stBasicInfo.byAfterParksenseVolume < 1) {
                                        m_stBasicInfo.byAfterParksenseVolume = (byte) 3;
                                    }
                                    bArr64[3] = (byte) (m_stBasicInfo.byAfterParksenseVolume - 1);
                                }
                                SendCmdLstToCanbus(bArr64);
                                break;
                            case R.id.BtnPrev_ZhongkongSet26 /* -1609956446 */:
                                stBasicInfo stbasicinfo78 = m_stBasicInfo;
                                stbasicinfo78.bReversingRearviewMirror = !stbasicinfo78.bReversingRearviewMirror;
                                byte[] bArr65 = {-105, 2, 4, 0};
                                bArr65[3] = (byte) (m_stBasicInfo.bReversingRearviewMirror ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr65 = new byte[]{-58, 2, -83, 0};
                                    bArr65[3] = m_stBasicInfo.bReversingRearviewMirror ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr65);
                                break;
                            case R.id.BtnPrev_ZhongkongSet27 /* -1609956445 */:
                                stBasicInfo stbasicinfo79 = m_stBasicInfo;
                                stbasicinfo79.bParkingGuideLinesParkview = !stbasicinfo79.bParkingGuideLinesParkview;
                                byte[] bArr66 = {-105, 2, 5, 0};
                                bArr66[3] = m_stBasicInfo.bParkingGuideLinesParkview ? (byte) 1 : (byte) 0;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr66 = new byte[]{-58, 2, -92, 0};
                                    bArr66[3] = m_stBasicInfo.bParkingGuideLinesParkview ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr66);
                                break;
                            case R.id.BtnPrev_ZhongkongSet28 /* -1609956444 */:
                                stBasicInfo stbasicinfo80 = m_stBasicInfo;
                                stbasicinfo80.bRain_sensingWipers = !stbasicinfo80.bRain_sensingWipers;
                                byte[] bArr67 = {-105, 2, 6, 0};
                                bArr67[3] = (byte) (m_stBasicInfo.bRain_sensingWipers ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr67 = new byte[]{-58, 2, -81, 0};
                                    bArr67[3] = m_stBasicInfo.bRain_sensingWipers ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr67);
                                break;
                            case R.id.BtnPrev_ZhongkongSet29 /* -1609956443 */:
                                stBasicInfo stbasicinfo81 = m_stBasicInfo;
                                stbasicinfo81.bHill_StartAssist = !stbasicinfo81.bHill_StartAssist;
                                byte[] bArr68 = {-105, 2, 7, 0};
                                bArr68[3] = (byte) (m_stBasicInfo.bHill_StartAssist ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr68 = new byte[]{-58, 2, -90, 0};
                                    if (this.mLogoType == 273) {
                                        bArr68[2] = 16;
                                    }
                                    bArr68[3] = m_stBasicInfo.bHill_StartAssist ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr68);
                                break;
                            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                                stBasicInfo stbasicinfo82 = m_stBasicInfo;
                                stbasicinfo82.bDaytimeRunningLights = !stbasicinfo82.bDaytimeRunningLights;
                                byte[] bArr69 = {-105, 2, 20, 0};
                                bArr69[3] = (byte) (m_stBasicInfo.bDaytimeRunningLights ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr69 = new byte[]{-58, 2, 36, 0};
                                    bArr69[3] = m_stBasicInfo.bDaytimeRunningLights ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr69);
                                break;
                            case R.id.BtnPrev_ZhongkongSet30 /* -1609956440 */:
                                stBasicInfo stbasicinfo83 = m_stBasicInfo;
                                stbasicinfo83.bParkingParkViewImageLine = !stbasicinfo83.bParkingParkViewImageLine;
                                byte[] bArr70 = {-105, 2, 8, 0};
                                bArr70[3] = m_stBasicInfo.bParkingParkViewImageLine ? (byte) 1 : (byte) 0;
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr70 = new byte[]{-58, 2, EventUtils.CMD_CANBUS_ALL_ADD, 0};
                                    bArr70[3] = m_stBasicInfo.bParkingParkViewImageLine ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr70);
                                break;
                            case R.id.BtnPrev_ZhongkongSet31 /* -1609956439 */:
                                stBasicInfo stbasicinfo84 = m_stBasicInfo;
                                stbasicinfo84.bBackRadarAutomaticParking = !stbasicinfo84.bBackRadarAutomaticParking;
                                byte[] bArr71 = {-105, 2, 9, 0};
                                bArr71[3] = (byte) (m_stBasicInfo.bBackRadarAutomaticParking ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr71 = new byte[]{-58, 2, -16, 0};
                                    bArr71[3] = m_stBasicInfo.bBackRadarAutomaticParking ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr71);
                                if (this.mCarType == 47 || this.mCarType == 48) {
                                    this.mProvider.updateRecord(SysProviderOpt.SYS_BACK_RADAR_AUTO_PARKING_KEY, (m_stBasicInfo.bBackRadarAutomaticParking ? 1 : 0) + "");
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet32 /* -1609956438 */:
                                byte[] bArr72 = {-105, 2, 10, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo85 = m_stBasicInfo;
                                    stbasicinfo85.bRearRadarParkAssist = !stbasicinfo85.bRearRadarParkAssist;
                                    bArr72 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 0};
                                    bArr72[3] = m_stBasicInfo.bRearRadarParkAssist ? (byte) 1 : (byte) 0;
                                } else {
                                    stBasicInfo stbasicinfo86 = m_stBasicInfo;
                                    stbasicinfo86.bAllowsAutomaticAtartService = true ^ stbasicinfo86.bAllowsAutomaticAtartService;
                                    bArr72[3] = m_stBasicInfo.bAllowsAutomaticAtartService ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr72);
                                break;
                            case R.id.BtnPrev_ZhongkongSet33 /* -1609956437 */:
                                stBasicInfo stbasicinfo87 = m_stBasicInfo;
                                stbasicinfo87.bAutomaticParkingBrake = !stbasicinfo87.bAutomaticParkingBrake;
                                byte[] bArr73 = {-105, 2, 11, 0};
                                bArr73[3] = (byte) (m_stBasicInfo.bAutomaticParkingBrake ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr73 = new byte[]{-58, 2, -15, 0};
                                    bArr73[3] = m_stBasicInfo.bAutomaticParkingBrake ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr73);
                                break;
                            case R.id.BtnPrev_ZhongkongSet34 /* -1609956436 */:
                                stBasicInfo stbasicinfo88 = m_stBasicInfo;
                                stbasicinfo88.byLaneDepartureWarning = (byte) (stbasicinfo88.byLaneDepartureWarning - 1);
                                if (m_stBasicInfo.byLaneDepartureWarning < 0) {
                                    m_stBasicInfo.byLaneDepartureWarning = (byte) 2;
                                }
                                byte[] bArr74 = {-105, 2, 12, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr74 = new byte[]{-58, 2, -87, 0};
                                }
                                bArr74[3] = m_stBasicInfo.byLaneDepartureWarning;
                                SendCmdLstToCanbus(bArr74);
                                break;
                            case R.id.BtnPrev_ZhongkongSet35 /* -1609956435 */:
                                stBasicInfo stbasicinfo89 = m_stBasicInfo;
                                stbasicinfo89.byLaneDepartureReadjustment = (byte) (stbasicinfo89.byLaneDepartureReadjustment - 1);
                                if (m_stBasicInfo.byLaneDepartureReadjustment < 0) {
                                    m_stBasicInfo.byLaneDepartureReadjustment = (byte) 2;
                                }
                                byte[] bArr75 = {-105, 2, 13, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr75 = new byte[]{-58, 2, -82, 0};
                                }
                                bArr75[3] = m_stBasicInfo.byLaneDepartureReadjustment;
                                SendCmdLstToCanbus(bArr75);
                                break;
                            case R.id.BtnPrev_ZhongkongSet36 /* -1609956434 */:
                                byte[] bArr76 = {-105, 2, 14, 0};
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr76 = new byte[]{-58, 2, -84, 0};
                                    m_stBasicInfo.bBusySpotAlert2--;
                                    if (m_stBasicInfo.bBusySpotAlert2 < 0) {
                                        m_stBasicInfo.bBusySpotAlert2 = 2;
                                    }
                                    bArr76[3] = (byte) m_stBasicInfo.bBusySpotAlert2;
                                } else {
                                    stBasicInfo stbasicinfo90 = m_stBasicInfo;
                                    stbasicinfo90.bBusySpotAlert = !stbasicinfo90.bBusySpotAlert;
                                    bArr76[3] = (byte) (m_stBasicInfo.bBusySpotAlert ? 2 : 1);
                                }
                                SendCmdLstToCanbus(bArr76);
                                break;
                            case R.id.BtnPrev_ZhongkongSet37 /* -1609956433 */:
                                stBasicInfo stbasicinfo91 = m_stBasicInfo;
                                stbasicinfo91.bForwardWarningAutomaticBraking = !stbasicinfo91.bForwardWarningAutomaticBraking;
                                byte[] bArr77 = {-105, 2, 15, 0};
                                bArr77[3] = (byte) (m_stBasicInfo.bForwardWarningAutomaticBraking ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr77 = new byte[]{-58, 2, -85, 0};
                                    if ((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mCarYear == 1) {
                                        m_stBasicInfo.iForwardWarningAutomaticBraking--;
                                        if (m_stBasicInfo.iForwardWarningAutomaticBraking < 0) {
                                            m_stBasicInfo.iForwardWarningAutomaticBraking = 0;
                                        }
                                        bArr77[3] = (byte) m_stBasicInfo.iForwardWarningAutomaticBraking;
                                    } else {
                                        bArr77[3] = m_stBasicInfo.bForwardWarningAutomaticBraking ? (byte) 1 : (byte) 0;
                                    }
                                }
                                SendCmdLstToCanbus(bArr77);
                                break;
                            case R.id.BtnPrev_ZhongkongSet38 /* -1609956432 */:
                                stBasicInfo stbasicinfo92 = m_stBasicInfo;
                                stbasicinfo92.bForwardCollisionWarning = !stbasicinfo92.bForwardCollisionWarning;
                                byte[] bArr78 = {-105, 2, 16, 0};
                                bArr78[3] = (byte) (m_stBasicInfo.bForwardCollisionWarning ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr78 = new byte[]{-58, 2, -86, 0};
                                    bArr78[3] = m_stBasicInfo.bForwardCollisionWarning ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr78);
                                break;
                            case R.id.BtnPrev_ZhongkongSet39 /* -1609956431 */:
                                stBasicInfo stbasicinfo93 = m_stBasicInfo;
                                stbasicinfo93.bOnOffAutomaticallyAdjust = !stbasicinfo93.bOnOffAutomaticallyAdjust;
                                byte[] bArr79 = {-105, 2, 65, 0};
                                bArr79[3] = (byte) (m_stBasicInfo.bOnOffAutomaticallyAdjust ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr79 = new byte[]{-58, 2, -48, 0};
                                    bArr79[3] = m_stBasicInfo.bOnOffAutomaticallyAdjust ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr79);
                                break;
                            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                                stBasicInfo stbasicinfo94 = m_stBasicInfo;
                                stbasicinfo94.bLockCarTurningLightsFlashing = !stbasicinfo94.bLockCarTurningLightsFlashing;
                                byte[] bArr80 = {-105, 2, 21, 0};
                                bArr80[3] = (byte) (m_stBasicInfo.bLockCarTurningLightsFlashing ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr80 = new byte[]{-58, 2, 35, 0};
                                    bArr80[3] = m_stBasicInfo.bLockCarTurningLightsFlashing ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr80);
                                break;
                            case R.id.BtnPrev_ZhongkongSet40 /* -1609956428 */:
                                stBasicInfo stbasicinfo95 = m_stBasicInfo;
                                stbasicinfo95.bSuspensionInforDisplay = !stbasicinfo95.bSuspensionInforDisplay;
                                byte[] bArr81 = {-105, 2, 66, 0};
                                bArr81[3] = (byte) (m_stBasicInfo.bSuspensionInforDisplay ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr81 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_CORNERING_G_INFO, 0};
                                    bArr81[3] = m_stBasicInfo.bSuspensionInforDisplay ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr81);
                                break;
                            case R.id.BtnPrev_ZhongkongSet41 /* -1609956427 */:
                                stBasicInfo stbasicinfo96 = m_stBasicInfo;
                                stbasicinfo96.bTireJack = !stbasicinfo96.bTireJack;
                                byte[] bArr82 = {-105, 2, 67, 0};
                                bArr82[3] = (byte) (m_stBasicInfo.bTireJack ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr82 = new byte[]{-58, 2, -47, 0};
                                    bArr82[3] = m_stBasicInfo.bTireJack ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr82);
                                break;
                            case R.id.BtnPrev_ZhongkongSet42 /* -1609956426 */:
                                stBasicInfo stbasicinfo97 = m_stBasicInfo;
                                stbasicinfo97.bTransportMode = !stbasicinfo97.bTransportMode;
                                byte[] bArr83 = {-105, 2, 68, 0};
                                bArr83[3] = (byte) (m_stBasicInfo.bTransportMode ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr83 = new byte[]{-58, 2, -46, 0};
                                    bArr83[3] = m_stBasicInfo.bTransportMode ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr83);
                                break;
                            case R.id.BtnPrev_ZhongkongSet43 /* -1609956425 */:
                                stBasicInfo stbasicinfo98 = m_stBasicInfo;
                                stbasicinfo98.bWheelCalibrationMode = !stbasicinfo98.bWheelCalibrationMode;
                                byte[] bArr84 = {-105, 2, 69, 0};
                                bArr84[3] = (byte) (m_stBasicInfo.bWheelCalibrationMode ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr84 = new byte[]{-58, 2, RichanXBSCan.CAN_CAR_ACCEL_BRAKING_G_INFO, 0};
                                    bArr84[3] = m_stBasicInfo.bWheelCalibrationMode ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr84);
                                break;
                            case R.id.BtnPrev_ZhongkongSet44 /* -1609956424 */:
                                m_stBasicInfo.iVolume--;
                                if (m_stBasicInfo.iVolume < 0) {
                                    m_stBasicInfo.iVolume = 0;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 2, m_stBasicInfo.iVolume);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet45 /* -1609956423 */:
                                m_stBasicInfo.iBalance--;
                                if (m_stBasicInfo.iBalance < 1) {
                                    m_stBasicInfo.iBalance = 1;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 4, m_stBasicInfo.iBalance);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet46 /* -1609956422 */:
                                m_stBasicInfo.iFader--;
                                if (m_stBasicInfo.iFader < 1) {
                                    m_stBasicInfo.iFader = 1;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 3, m_stBasicInfo.iFader);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet47 /* -1609956421 */:
                                m_stBasicInfo.iBass--;
                                if (m_stBasicInfo.iBass < 1) {
                                    m_stBasicInfo.iBass = 1;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 5, m_stBasicInfo.iBass);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet48 /* -1609956420 */:
                                m_stBasicInfo.iMiddle--;
                                if (m_stBasicInfo.iMiddle < 1) {
                                    m_stBasicInfo.iMiddle = 1;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 7, m_stBasicInfo.iMiddle);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet49 /* -1609956419 */:
                                m_stBasicInfo.iTreble--;
                                if (m_stBasicInfo.iTreble < 1) {
                                    m_stBasicInfo.iTreble = 1;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 6, m_stBasicInfo.iTreble);
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                                stBasicInfo stbasicinfo99 = m_stBasicInfo;
                                stbasicinfo99.bAuto_DimmingHighBeams = !stbasicinfo99.bAuto_DimmingHighBeams;
                                byte[] bArr85 = {-105, 2, 22, 0};
                                bArr85[3] = (byte) (m_stBasicInfo.bAuto_DimmingHighBeams ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr85 = new byte[]{-58, 2, 40, 0};
                                    bArr85[3] = m_stBasicInfo.bAuto_DimmingHighBeams ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr85);
                                break;
                            case R.id.BtnPrev_ZhongkongSet51 /* -1609956416 */:
                                stBasicInfo stbasicinfo100 = m_stBasicInfo;
                                stbasicinfo100.bySpeed = (byte) (stbasicinfo100.bySpeed - 1);
                                if (m_stBasicInfo.bySpeed < 0) {
                                    m_stBasicInfo.bySpeed = (byte) 3;
                                }
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    SendXPAmpToCan((byte) 9, m_stBasicInfo.bySpeed);
                                    if (this.mAirSupplierID == 12 || this.mAirSupplierID == 4) {
                                        SaveSiyiCanSndSet();
                                        PostRefreshUI();
                                    }
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet52 /* -1609956415 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo101 = m_stBasicInfo;
                                    stbasicinfo101.bSurround_Sound = !stbasicinfo101.bSurround_Sound;
                                    SendXPAmpToCan((byte) 10, m_stBasicInfo.bSurround_Sound ? 1 : 0);
                                    if (this.mAirSupplierID == 12 || this.mAirSupplierID == 4) {
                                        SaveSiyiCanSndSet();
                                        PostRefreshUI();
                                    }
                                } else {
                                    SendSndSetToCan();
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet55 /* -1609956412 */:
                                stBasicInfo stbasicinfo102 = m_stBasicInfo;
                                stbasicinfo102.byLockCarWhistle = (byte) (stbasicinfo102.byLockCarWhistle - 1);
                                if (m_stBasicInfo.byLockCarWhistle < 0) {
                                    m_stBasicInfo.byLockCarWhistle = (byte) 2;
                                }
                                byte[] bArr86 = {-105, 2, 85, 0};
                                if (m_stBasicInfo.byLockCarWhistle == 1) {
                                    bArr86[3] = 1;
                                } else if (m_stBasicInfo.byLockCarWhistle == 2) {
                                    bArr86[3] = 2;
                                } else {
                                    bArr86[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr86);
                                break;
                            case R.id.BtnPrev_ZhongkongSet56 /* -1609956411 */:
                                stBasicInfo stbasicinfo103 = m_stBasicInfo;
                                stbasicinfo103.byRemoteStartsWhistle = !stbasicinfo103.byRemoteStartsWhistle;
                                byte[] bArr87 = {-105, 2, 40, 0};
                                bArr87[3] = (byte) (m_stBasicInfo.byRemoteStartsWhistle ? 2 : 1);
                                SendCmdLstToCanbus(bArr87);
                                break;
                            case R.id.BtnPrev_ZhongkongSet58 /* -1609956409 */:
                                m_stBasicInfo.bHeadlightSensitivity--;
                                if (m_stBasicInfo.bHeadlightSensitivity < 0) {
                                    m_stBasicInfo.bHeadlightSensitivity = 2;
                                }
                                byte[] bArr88 = {-58, 2, 41, 0};
                                bArr88[3] = (byte) (m_stBasicInfo.bHeadlightSensitivity + 1);
                                SendCmdLstToCanbus(bArr88);
                                break;
                            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                                stBasicInfo stbasicinfo104 = m_stBasicInfo;
                                stbasicinfo104.bAutomaticDoorLocking = !stbasicinfo104.bAutomaticDoorLocking;
                                byte[] bArr89 = {-105, 2, 32, 0};
                                bArr89[3] = (byte) (m_stBasicInfo.bAutomaticDoorLocking ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr89 = new byte[]{-58, 2, 48, 0};
                                    bArr89[3] = m_stBasicInfo.bAutomaticDoorLocking ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr89);
                                break;
                            case R.id.BtnPrev_ZhongkongSet63 /* -1609956403 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    stBasicInfo stbasicinfo105 = m_stBasicInfo;
                                    stbasicinfo105.byCompasspoint = (byte) (stbasicinfo105.byCompasspoint - 1);
                                    if (m_stBasicInfo.byCompasspoint < 0) {
                                        m_stBasicInfo.byCompasspoint = (byte) 8;
                                    }
                                    byte[] bArr90 = {-55, 2, -80, 0};
                                    switch (m_stBasicInfo.byCompasspoint) {
                                        case 0:
                                            bArr90[2] = 0;
                                            break;
                                        case 1:
                                            bArr90[2] = 8;
                                            break;
                                        case 2:
                                            bArr90[2] = 16;
                                            break;
                                        case 3:
                                            bArr90[2] = 24;
                                            break;
                                        case 4:
                                            bArr90[2] = 32;
                                            break;
                                        case 5:
                                            bArr90[2] = 40;
                                            break;
                                        case 6:
                                            bArr90[2] = 48;
                                            break;
                                        case 7:
                                            bArr90[2] = 56;
                                            break;
                                        case 8:
                                            bArr90[2] = 64;
                                            break;
                                        default:
                                            bArr90[2] = 0;
                                            break;
                                    }
                                    SendCmdLstToCanbus(bArr90);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet66 /* -1609956400 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bFuelConsumption--;
                                    if (m_stBasicInfo.bFuelConsumption < 0) {
                                        m_stBasicInfo.bFuelConsumption = 3;
                                    }
                                    byte[] bArr91 = {-58, 2, 5, 0};
                                    bArr91[3] = (byte) m_stBasicInfo.bFuelConsumption;
                                    SendCmdLstToCanbus(bArr91);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet67 /* -1609956399 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bDistance--;
                                    if (m_stBasicInfo.bDistance < 0) {
                                        m_stBasicInfo.bDistance = 1;
                                    }
                                    byte[] bArr92 = {-58, 2, 3, 0};
                                    bArr92[3] = (byte) m_stBasicInfo.bDistance;
                                    SendCmdLstToCanbus(bArr92);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet68 /* -1609956398 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bTemperature--;
                                    if (m_stBasicInfo.bTemperature < 0) {
                                        m_stBasicInfo.bTemperature = 1;
                                    }
                                    byte[] bArr93 = {-58, 2, 4, 0};
                                    bArr93[3] = (byte) m_stBasicInfo.bTemperature;
                                    SendCmdLstToCanbus(bArr93);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet69 /* -1609956397 */:
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    m_stBasicInfo.bPressure--;
                                    if (m_stBasicInfo.bPressure < 0) {
                                        m_stBasicInfo.bPressure = 2;
                                    }
                                    byte[] bArr94 = {-58, 2, 7, 0};
                                    bArr94[3] = (byte) m_stBasicInfo.bPressure;
                                    SendCmdLstToCanbus(bArr94);
                                }
                                break;
                            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                                stBasicInfo stbasicinfo106 = m_stBasicInfo;
                                stbasicinfo106.bDrivingAutomaticlatch = !stbasicinfo106.bDrivingAutomaticlatch;
                                byte[] bArr95 = {-105, 2, 33, 0};
                                bArr95[3] = (byte) (m_stBasicInfo.bDrivingAutomaticlatch ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr95 = new byte[]{-58, 2, 53, 0};
                                    bArr95[3] = m_stBasicInfo.bDrivingAutomaticlatch ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr95);
                                break;
                            case R.id.BtnPrev_ZhongkongSet76 /* -1609956389 */:
                                m_stBasicInfo.iOriginalVehiclePowerAmplifierControl--;
                                if (m_stBasicInfo.iOriginalVehiclePowerAmplifierControl < 0) {
                                    m_stBasicInfo.iOriginalVehiclePowerAmplifierControl = 0;
                                    this.mProvider.updateRecord(SysProviderOpt.SYS_ORIGINAL_AMP_KEY, m_stBasicInfo.iOriginalVehiclePowerAmplifierControl + "");
                                }
                                SendXPAmpToCan((byte) 8, m_stBasicInfo.iOriginalVehiclePowerAmplifierControl);
                                PostRefreshUI();
                                break;
                            case R.id.BtnPrev_ZhongkongSet77 /* -1609956388 */:
                                byte[] bArr96 = {-58, 2, 43, 0};
                                m_stBasicInfo.iLightLevel--;
                                if (m_stBasicInfo.iLightLevel < 0) {
                                    m_stBasicInfo.iLightLevel = 0;
                                }
                                bArr96[3] = (byte) m_stBasicInfo.iLightLevel;
                                SendCmdLstToCanbus(bArr96);
                                break;
                            case R.id.BtnPrev_ZhongkongSet78 /* -1609956387 */:
                                byte[] bArr97 = {-58, 2, -89, 0};
                                if (this.mAirSupplierID == 25) {
                                    bArr97[2] = -59;
                                }
                                SendCmdLstToCanbus(bArr97);
                                break;
                            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                                stBasicInfo stbasicinfo107 = m_stBasicInfo;
                                stbasicinfo107.bAutomaticallyUnlock = !stbasicinfo107.bAutomaticallyUnlock;
                                byte[] bArr98 = {-105, 2, 34, 0};
                                bArr98[3] = (byte) (m_stBasicInfo.bAutomaticallyUnlock ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr98 = new byte[]{-58, 2, 49, 0};
                                    bArr98[3] = m_stBasicInfo.bAutomaticallyUnlock ? (byte) 1 : (byte) 0;
                                }
                                SendCmdLstToCanbus(bArr98);
                                break;
                            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                                stBasicInfo stbasicinfo108 = m_stBasicInfo;
                                stbasicinfo108.bCarLockToneSounds = !stbasicinfo108.bCarLockToneSounds;
                                byte[] bArr99 = {-105, 2, 35, 0};
                                bArr99[3] = (byte) (m_stBasicInfo.bCarLockToneSounds ? 2 : 1);
                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                    bArr99 = new byte[]{-58, 2, 55, 0};
                                    m_stBasicInfo.bCarLockToneSounds2--;
                                    if (this.mLogoType == 273) {
                                        if (m_stBasicInfo.bCarLockToneSounds2 < 0) {
                                            m_stBasicInfo.bCarLockToneSounds2 = 1;
                                        }
                                        bArr99[2] = 51;
                                    } else if (m_stBasicInfo.bCarLockToneSounds2 < 0) {
                                        m_stBasicInfo.bCarLockToneSounds2 = 2;
                                    }
                                    bArr99[3] = (byte) m_stBasicInfo.bCarLockToneSounds2;
                                }
                                SendCmdLstToCanbus(bArr99);
                                break;
                            case R.id.btnAutoStartStop /* -1609955024 */:
                                sendXBSCarBtn(28);
                                break;
                            case R.id.btnEcoOff /* -1609954838 */:
                                sendXBSCarBtn(25);
                                break;
                            case R.id.btnEspOff /* -1609954835 */:
                                sendXBSCarBtn(29);
                                break;
                            case R.id.btnExhaustBrake /* -1609954834 */:
                                sendXBSCarBtn(14);
                                break;
                            case R.id.btnForwardCollisionWarning /* -1609954806 */:
                                sendXBSCarBtn(23);
                                break;
                            case R.id.btnFrontRadaOff /* -1609954801 */:
                                sendXBSCarBtn(12);
                                break;
                            case R.id.btnLaneChangeReminder /* -1609954747 */:
                                sendXBSCarBtn(24);
                                break;
                            case R.id.btnLaunchDaqie /* -1609954745 */:
                                sendXBSCarBtn(27);
                                break;
                            case R.id.btnParkAssist /* -1609954636 */:
                                sendXBSCarBtn(21);
                                break;
                            case R.id.btnRadarOff /* -1609954543 */:
                                sendXBSCarBtn(22);
                                break;
                            case R.id.btnRearRadaOff /* -1609954515 */:
                                sendXBSCarBtn(13);
                                break;
                            case R.id.btnSportOn_Daqie /* -1609954423 */:
                                sendXBSCarBtn(26);
                                break;
                            case R.id.btnSunshade_Daqie /* -1609954418 */:
                                sendXBSCarBtn(30);
                                break;
                            case R.id.btnSuspensionDown /* -1609954413 */:
                                sendXBSCarBtn(11);
                                break;
                            case R.id.btnSuspensionUp /* -1609954412 */:
                                sendXBSCarBtn(10);
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_DoorOffPowerOff /* -1609957093 */:
                                        m_stBasicInfo.iDoorOffKeyOffPowerDelay++;
                                        if (m_stBasicInfo.iDoorOffKeyOffPowerDelay > 3) {
                                            m_stBasicInfo.iDoorOffKeyOffPowerDelay = 3;
                                        }
                                        if (this.mAirSupplierID == 25) {
                                            if (m_stBasicInfo.iDoorOffKeyOffPowerDelay != 1) {
                                                if (m_stBasicInfo.iDoorOffKeyOffPowerDelay == 2) {
                                                    i = 20;
                                                } else {
                                                    i = m_stBasicInfo.iDoorOffKeyOffPowerDelay == 3 ? 40 : 0;
                                                }
                                            }
                                            sendCarSetInfo(68, i);
                                        }
                                        break;
                                    case R.id.BtnNext_DoorOnPowerOff /* -1609957092 */:
                                        m_stBasicInfo.iDoorOnKeyOffPowerDelay++;
                                        if (m_stBasicInfo.iDoorOnKeyOffPowerDelay > 3) {
                                            m_stBasicInfo.iDoorOnKeyOffPowerDelay = 3;
                                        }
                                        if (this.mAirSupplierID == 25) {
                                            if (m_stBasicInfo.iDoorOnKeyOffPowerDelay != 1) {
                                                if (m_stBasicInfo.iDoorOnKeyOffPowerDelay == 2) {
                                                    i = 20;
                                                } else {
                                                    i = m_stBasicInfo.iDoorOnKeyOffPowerDelay == 3 ? 40 : 0;
                                                }
                                            }
                                            sendCarSetInfo(67, i);
                                        }
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnNext_PowerSidestep /* -1609957011 */:
                                                stBasicInfo stbasicinfo510 = m_stBasicInfo;
                                                stbasicinfo510.bPowerSidestep = !stbasicinfo510.bPowerSidestep;
                                                sendCarSetInfo(EventUtils.CARTYPE_OLD_TEANA_LO, m_stBasicInfo.bPowerSidestep ? 1 : 0);
                                                break;
                                            case R.id.BtnNext_PowerSteering /* -1609957010 */:
                                                int i10 = m_stBasicInfo.iPowerSteering + 1;
                                                int i11 = i10 <= 2 ? i10 : 2;
                                                byte[] bArr100 = {-58, 2, -88, 0};
                                                bArr100[3] = (byte) i11;
                                                SendCmdLstToCanbus(bArr100);
                                                break;
                                            case R.id.BtnNext_PowerSupply /* -1609957009 */:
                                                SendCmdLstToCanbus(new byte[]{-48, 1, 3});
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnNext_RadioOffDoorInstalled /* -1609957001 */:
                                                        if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                                            int i12 = m_stBasicInfo.iRadioOffDoorInstalled + 1;
                                                            if (i12 > 3) {
                                                                i12 = 3;
                                                            }
                                                            if (i12 != 1) {
                                                                i = i12 == 2 ? 20 : i12 == 3 ? 40 : 0;
                                                            }
                                                            sendCarSetInfo(67, i);
                                                        }
                                                        break;
                                                    case R.id.BtnNext_RadioOffDoorRemoved /* -1609957000 */:
                                                        if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                                            int i13 = m_stBasicInfo.iRadioOffDoorRemoved + 1;
                                                            if (i13 > 3) {
                                                                i13 = 3;
                                                            }
                                                            if (i13 != 1) {
                                                                i = i13 == 2 ? 20 : i13 == 3 ? 40 : 0;
                                                            }
                                                            sendCarSetInfo(68, i);
                                                        }
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnNext_TractionControlBtn /* -1609956947 */:
                                                                stBasicInfo stbasicinfo511 = m_stBasicInfo;
                                                                stbasicinfo511.bTractionControlButton = !stbasicinfo511.bTractionControlButton;
                                                                byte[] bArr410 = {-58, 2, -88, 0};
                                                                bArr410[3] = m_stBasicInfo.bTractionControlButton ? (byte) 1 : (byte) 0;
                                                                SendCmdLstToCanbus(bArr410);
                                                                break;
                                                            case R.id.BtnNext_Trailer /* -1609956946 */:
                                                                byte[] bArr101 = {-58, 2, 80, 0};
                                                                m_stBasicInfo.iTrailer++;
                                                                if (m_stBasicInfo.iTrailer > 4) {
                                                                    m_stBasicInfo.iTrailer = 4;
                                                                }
                                                                bArr101[3] = (byte) m_stBasicInfo.iTrailer;
                                                                SendCmdLstToCanbus(bArr101);
                                                                break;
                                                            case R.id.BtnNext_TrailerBrakeType /* -1609956945 */:
                                                                byte[] bArr102 = {-58, 2, 81, 0};
                                                                m_stBasicInfo.iTrailerBrakeType++;
                                                                if (m_stBasicInfo.iTrailerBrakeType > 3) {
                                                                    m_stBasicInfo.iTrailerBrakeType = 3;
                                                                }
                                                                bArr102[3] = (byte) m_stBasicInfo.iTrailerBrakeType;
                                                                SendCmdLstToCanbus(bArr102);
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                                                                        stBasicInfo stbasicinfo109 = m_stBasicInfo;
                                                                        stbasicinfo109.byHeadlightsAutomaticallyTurnOn = (byte) (stbasicinfo109.byHeadlightsAutomaticallyTurnOn + 1);
                                                                        if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn > 3) {
                                                                            m_stBasicInfo.byHeadlightsAutomaticallyTurnOn = (byte) 0;
                                                                        }
                                                                        byte[] bArr103 = {-105, 2, 18, 0};
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr103 = new byte[]{-58, 2, 33, 0};
                                                                        }
                                                                        if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 1) {
                                                                            bArr103[3] = 30;
                                                                        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 2) {
                                                                            bArr103[3] = 60;
                                                                        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 3) {
                                                                            bArr103[3] = 90;
                                                                        } else {
                                                                            bArr103[3] = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr103);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                                                                        stBasicInfo stbasicinfo110 = m_stBasicInfo;
                                                                        stbasicinfo110.bFirstCarkeysToUnlock = !stbasicinfo110.bFirstCarkeysToUnlock;
                                                                        byte[] bArr104 = {-105, 2, 36, 0};
                                                                        bArr104[3] = (byte) (m_stBasicInfo.bFirstCarkeysToUnlock ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr104 = new byte[]{-58, 2, 52, 0};
                                                                            bArr104[3] = m_stBasicInfo.bFirstCarkeysToUnlock ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr104);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                                                                        stBasicInfo stbasicinfo111 = m_stBasicInfo;
                                                                        stbasicinfo111.bKeylessEntry = !stbasicinfo111.bKeylessEntry;
                                                                        byte[] bArr105 = {-105, 2, 37, 0};
                                                                        bArr105[3] = (byte) (m_stBasicInfo.bKeylessEntry ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr105 = new byte[]{-58, 2, 54, 0};
                                                                            bArr105[3] = m_stBasicInfo.bKeylessEntry ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr105);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                                                                        stBasicInfo stbasicinfo112 = m_stBasicInfo;
                                                                        stbasicinfo112.bSmartKeyPersonalization = !stbasicinfo112.bSmartKeyPersonalization;
                                                                        byte[] bArr106 = {-105, 2, 38, 0};
                                                                        bArr106[3] = (byte) (m_stBasicInfo.bSmartKeyPersonalization ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr106 = new byte[]{-58, 2, 56, 0};
                                                                            bArr106[3] = m_stBasicInfo.bSmartKeyPersonalization ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr106);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                                                                        stBasicInfo stbasicinfo113 = m_stBasicInfo;
                                                                        stbasicinfo113.bPowerTailgateAlarm = !stbasicinfo113.bPowerTailgateAlarm;
                                                                        byte[] bArr107 = {-105, 2, 39, 0};
                                                                        bArr107[3] = (byte) (m_stBasicInfo.bPowerTailgateAlarm ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr107 = new byte[]{-58, 2, 57, 0};
                                                                            bArr107[3] = m_stBasicInfo.bPowerTailgateAlarm ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr107);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                                                                        stBasicInfo stbasicinfo114 = m_stBasicInfo;
                                                                        stbasicinfo114.bDoorAlarm = !stbasicinfo114.bDoorAlarm;
                                                                        byte[] bArr108 = {-105, 2, 40, 0};
                                                                        bArr108[3] = (byte) (m_stBasicInfo.bDoorAlarm ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr108 = new byte[]{-58, 2, 58, 0};
                                                                            bArr108[3] = m_stBasicInfo.bDoorAlarm ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr108);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                                                                        stBasicInfo stbasicinfo115 = m_stBasicInfo;
                                                                        stbasicinfo115.bSeatConvenientAccess = !stbasicinfo115.bSeatConvenientAccess;
                                                                        byte[] bArr109 = {-105, 2, 49, 0};
                                                                        bArr109[3] = (byte) (m_stBasicInfo.bSeatConvenientAccess ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr109 = new byte[]{-58, 2, 66, 0};
                                                                            bArr109[3] = m_stBasicInfo.bSeatConvenientAccess ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr109);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                                                                        stBasicInfo stbasicinfo116 = m_stBasicInfo;
                                                                        stbasicinfo116.byEnginePowerOffDelay = (byte) (stbasicinfo116.byEnginePowerOffDelay + 1);
                                                                        if (m_stBasicInfo.byEnginePowerOffDelay > 3) {
                                                                            m_stBasicInfo.byEnginePowerOffDelay = (byte) 0;
                                                                        }
                                                                        byte[] bArr110 = {-105, 2, 50, 0};
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr110 = new byte[]{-58, 2, 65, 0};
                                                                        }
                                                                        if (m_stBasicInfo.byEnginePowerOffDelay == 1) {
                                                                            bArr110[3] = 3;
                                                                        } else if (m_stBasicInfo.byEnginePowerOffDelay == 2) {
                                                                            bArr110[3] = 20;
                                                                        } else if (m_stBasicInfo.byEnginePowerOffDelay == 3) {
                                                                            bArr110[3] = 40;
                                                                        } else {
                                                                            bArr110[3] = 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr110);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                                                                        stBasicInfo stbasicinfo117 = m_stBasicInfo;
                                                                        stbasicinfo117.bDimmingRearviewMirror = !stbasicinfo117.bDimmingRearviewMirror;
                                                                        byte[] bArr111 = {-105, 2, 81, 0};
                                                                        bArr111[3] = (byte) (m_stBasicInfo.bDimmingRearviewMirror ? 2 : 1);
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr111 = new byte[]{-58, 2, 39, 0};
                                                                            bArr111[3] = m_stBasicInfo.bDimmingRearviewMirror ? (byte) 1 : (byte) 0;
                                                                        }
                                                                        SendCmdLstToCanbus(bArr111);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                                                                        stBasicInfo stbasicinfo118 = m_stBasicInfo;
                                                                        stbasicinfo118.byUnitSet = (byte) (stbasicinfo118.byUnitSet + 1);
                                                                        if (this.mAirSupplierID == 18 && (this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98)) {
                                                                            if (m_stBasicInfo.byUnitSet > 2) {
                                                                                m_stBasicInfo.byUnitSet = (byte) 2;
                                                                            }
                                                                        } else if (m_stBasicInfo.byUnitSet > 1) {
                                                                            m_stBasicInfo.byUnitSet = (byte) 0;
                                                                        }
                                                                        byte[] bArr112 = {-105, 2, 82, 0};
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            bArr112 = new byte[]{-58, 2, 1, 0};
                                                                        }
                                                                        bArr112[3] = m_stBasicInfo.byUnitSet;
                                                                        SendCmdLstToCanbus(bArr112);
                                                                        break;
                                                                    case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                                                                        byte[] bArr113 = {-105, 2, 83, 0};
                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                            byte[] bArr114 = {-58, 2, 0, 0};
                                                                            if (this.mCustomerType == 4 && this.mCarType == 97) {
                                                                                stBasicInfo stbasicinfo119 = m_stBasicInfo;
                                                                                stbasicinfo119.byLanguageSet = (byte) (stbasicinfo119.byLanguageSet + 1);
                                                                                if (m_stBasicInfo.byLanguageSet == 3) {
                                                                                    m_stBasicInfo.byLanguageSet = (byte) 4;
                                                                                }
                                                                                if (m_stBasicInfo.byLanguageSet > 4) {
                                                                                    m_stBasicInfo.byLanguageSet = (byte) 1;
                                                                                }
                                                                            } else {
                                                                                stBasicInfo stbasicinfo120 = m_stBasicInfo;
                                                                                stbasicinfo120.byLanguageSet = (byte) (stbasicinfo120.byLanguageSet + 1);
                                                                                if (m_stBasicInfo.byLanguageSet > 13) {
                                                                                    m_stBasicInfo.byLanguageSet = (byte) 0;
                                                                                }
                                                                            }
                                                                            bArr114[3] = m_stBasicInfo.byLanguageSet;
                                                                            SendCmdLstToCanbus(bArr114);
                                                                        } else {
                                                                            if (m_stBasicInfo.byLanguageSet == 0) {
                                                                                m_stBasicInfo.byLanguageSet = (byte) 1;
                                                                                bArr113[3] = 9;
                                                                            } else {
                                                                                m_stBasicInfo.byLanguageSet = (byte) 0;
                                                                                bArr113[3] = 1;
                                                                            }
                                                                            SendCmdLstToCanbus(bArr113);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                                                                stBasicInfo stbasicinfo121 = m_stBasicInfo;
                                                                                stbasicinfo121.bHeadlightWipersStartAutomatically = !stbasicinfo121.bHeadlightWipersStartAutomatically;
                                                                                byte[] bArr115 = {-105, 2, 19, 0};
                                                                                bArr115[3] = (byte) (m_stBasicInfo.bHeadlightWipersStartAutomatically ? 2 : 1);
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr115 = new byte[]{-58, 2, 38, 0};
                                                                                    if (this.mLogoType == 273) {
                                                                                        bArr115[2] = 34;
                                                                                    }
                                                                                    bArr115[3] = m_stBasicInfo.bHeadlightWipersStartAutomatically ? (byte) 1 : (byte) 0;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr115);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                                                                stBasicInfo stbasicinfo122 = m_stBasicInfo;
                                                                                stbasicinfo122.bAutomaticallyStartsdrivingSeatHeating = !stbasicinfo122.bAutomaticallyStartsdrivingSeatHeating;
                                                                                byte[] bArr116 = {-105, 2, 84, 0};
                                                                                bArr116[3] = (byte) (m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating ? 2 : 1);
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr116 = new byte[]{-58, 2, -112, 0};
                                                                                    m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2++;
                                                                                    if (m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 > 2) {
                                                                                        m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2 = 0;
                                                                                    }
                                                                                    bArr116[3] = (byte) m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr116);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    stBasicInfo stbasicinfo123 = m_stBasicInfo;
                                                                                    stbasicinfo123.byCompassCalibration = !stbasicinfo123.byCompassCalibration;
                                                                                    byte[] bArr117 = {-58, 2, -79, 0};
                                                                                    bArr117[3] = m_stBasicInfo.byCompassCalibration ? (byte) 1 : (byte) 0;
                                                                                    SendCmdLstToCanbus(bArr117);
                                                                                }
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet22 /* -1609956915 */:
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    stBasicInfo stbasicinfo124 = m_stBasicInfo;
                                                                                    stbasicinfo124.byCompassdeviation = (byte) (stbasicinfo124.byCompassdeviation + 1);
                                                                                    if (m_stBasicInfo.byCompassdeviation > 15) {
                                                                                        m_stBasicInfo.byCompassdeviation = (byte) 0;
                                                                                    }
                                                                                    byte[] bArr118 = {-58, 2, -80, 0};
                                                                                    bArr118[3] = m_stBasicInfo.byCompassdeviation;
                                                                                    SendCmdLstToCanbus(bArr118);
                                                                                }
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                                                                                stBasicInfo stbasicinfo125 = m_stBasicInfo;
                                                                                stbasicinfo125.byParkingRadarParksense = (byte) (stbasicinfo125.byParkingRadarParksense + 1);
                                                                                byte[] bArr119 = {-105, 2, 1, 0};
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr119 = new byte[]{-58, 2, -96, 0};
                                                                                    if (m_stBasicInfo.byParkingRadarParksense > 1) {
                                                                                        m_stBasicInfo.byParkingRadarParksense = (byte) 0;
                                                                                    }
                                                                                    bArr119[3] = m_stBasicInfo.byParkingRadarParksense;
                                                                                } else {
                                                                                    if (m_stBasicInfo.byParkingRadarParksense > 2) {
                                                                                        m_stBasicInfo.byParkingRadarParksense = (byte) 1;
                                                                                    }
                                                                                    bArr119[3] = m_stBasicInfo.byParkingRadarParksense;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr119);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                                                                                stBasicInfo stbasicinfo126 = m_stBasicInfo;
                                                                                stbasicinfo126.byVolumeAgoParksense = (byte) (stbasicinfo126.byVolumeAgoParksense + 1);
                                                                                byte[] bArr120 = {-105, 2, 2, 0};
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr120 = new byte[]{-58, 2, -95, 0};
                                                                                    if (m_stBasicInfo.byVolumeAgoParksense > 2) {
                                                                                        m_stBasicInfo.byVolumeAgoParksense = (byte) 0;
                                                                                    }
                                                                                    bArr120[3] = m_stBasicInfo.byVolumeAgoParksense;
                                                                                } else {
                                                                                    if (m_stBasicInfo.byVolumeAgoParksense > 3) {
                                                                                        m_stBasicInfo.byVolumeAgoParksense = (byte) 1;
                                                                                    }
                                                                                    bArr120[3] = (byte) (m_stBasicInfo.byVolumeAgoParksense - 1);
                                                                                }
                                                                                SendCmdLstToCanbus(bArr120);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet25 /* -1609956912 */:
                                                                                stBasicInfo stbasicinfo127 = m_stBasicInfo;
                                                                                stbasicinfo127.byAfterParksenseVolume = (byte) (stbasicinfo127.byAfterParksenseVolume + 1);
                                                                                byte[] bArr121 = {-105, 2, 3, 0};
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr121 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_INSTALL_STATE_CMD, 0};
                                                                                    if (m_stBasicInfo.byAfterParksenseVolume > 2) {
                                                                                        m_stBasicInfo.byAfterParksenseVolume = (byte) 0;
                                                                                    }
                                                                                    bArr121[3] = m_stBasicInfo.byAfterParksenseVolume;
                                                                                } else {
                                                                                    if (m_stBasicInfo.byAfterParksenseVolume > 3) {
                                                                                        m_stBasicInfo.byAfterParksenseVolume = (byte) 1;
                                                                                    }
                                                                                    bArr121[3] = (byte) (m_stBasicInfo.byAfterParksenseVolume - 1);
                                                                                }
                                                                                SendCmdLstToCanbus(bArr121);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet26 /* -1609956911 */:
                                                                                stBasicInfo stbasicinfo128 = m_stBasicInfo;
                                                                                stbasicinfo128.bReversingRearviewMirror = !stbasicinfo128.bReversingRearviewMirror;
                                                                                byte[] bArr122 = {-105, 2, 4, 0};
                                                                                bArr122[3] = (byte) (m_stBasicInfo.bReversingRearviewMirror ? 2 : 1);
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr122 = new byte[]{-58, 2, -83, 0};
                                                                                    bArr122[3] = m_stBasicInfo.bReversingRearviewMirror ? (byte) 1 : (byte) 0;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr122);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet27 /* -1609956910 */:
                                                                                stBasicInfo stbasicinfo129 = m_stBasicInfo;
                                                                                stbasicinfo129.bParkingGuideLinesParkview = !stbasicinfo129.bParkingGuideLinesParkview;
                                                                                byte[] bArr123 = {-105, 2, 5, 0};
                                                                                bArr123[3] = m_stBasicInfo.bParkingGuideLinesParkview ? (byte) 1 : (byte) 0;
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr123 = new byte[]{-58, 2, -92, 0};
                                                                                    bArr123[3] = m_stBasicInfo.bParkingGuideLinesParkview ? (byte) 1 : (byte) 0;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr123);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet28 /* -1609956909 */:
                                                                                stBasicInfo stbasicinfo130 = m_stBasicInfo;
                                                                                stbasicinfo130.bRain_sensingWipers = !stbasicinfo130.bRain_sensingWipers;
                                                                                byte[] bArr124 = {-105, 2, 6, 0};
                                                                                bArr124[3] = (byte) (m_stBasicInfo.bRain_sensingWipers ? 2 : 1);
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr124 = new byte[]{-58, 2, -81, 0};
                                                                                    bArr124[3] = m_stBasicInfo.bRain_sensingWipers ? (byte) 1 : (byte) 0;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr124);
                                                                                break;
                                                                            case R.id.BtnNext_ZhongkongSet29 /* -1609956908 */:
                                                                                stBasicInfo stbasicinfo131 = m_stBasicInfo;
                                                                                stbasicinfo131.bHill_StartAssist = !stbasicinfo131.bHill_StartAssist;
                                                                                byte[] bArr125 = {-105, 2, 7, 0};
                                                                                bArr125[3] = (byte) (m_stBasicInfo.bHill_StartAssist ? 2 : 1);
                                                                                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                    bArr125 = new byte[]{-58, 2, -90, 0};
                                                                                    if (this.mLogoType == 273) {
                                                                                        bArr125[2] = 16;
                                                                                    }
                                                                                    bArr125[3] = m_stBasicInfo.bHill_StartAssist ? (byte) 1 : (byte) 0;
                                                                                }
                                                                                SendCmdLstToCanbus(bArr125);
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                                                                                        stBasicInfo stbasicinfo132 = m_stBasicInfo;
                                                                                        stbasicinfo132.bDaytimeRunningLights = !stbasicinfo132.bDaytimeRunningLights;
                                                                                        byte[] bArr126 = {-105, 2, 20, 0};
                                                                                        bArr126[3] = (byte) (m_stBasicInfo.bDaytimeRunningLights ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr126 = new byte[]{-58, 2, 36, 0};
                                                                                            bArr126[3] = m_stBasicInfo.bDaytimeRunningLights ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr126);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet30 /* -1609956905 */:
                                                                                        stBasicInfo stbasicinfo133 = m_stBasicInfo;
                                                                                        stbasicinfo133.bParkingParkViewImageLine = !stbasicinfo133.bParkingParkViewImageLine;
                                                                                        byte[] bArr127 = {-105, 2, 8, 0};
                                                                                        bArr127[3] = m_stBasicInfo.bParkingParkViewImageLine ? (byte) 1 : (byte) 0;
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr127 = new byte[]{-58, 2, EventUtils.CMD_CANBUS_ALL_ADD, 0};
                                                                                            bArr127[3] = m_stBasicInfo.bParkingParkViewImageLine ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr127);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet31 /* -1609956904 */:
                                                                                        stBasicInfo stbasicinfo134 = m_stBasicInfo;
                                                                                        stbasicinfo134.bBackRadarAutomaticParking = !stbasicinfo134.bBackRadarAutomaticParking;
                                                                                        byte[] bArr128 = {-105, 2, 9, 0};
                                                                                        bArr128[3] = (byte) (m_stBasicInfo.bBackRadarAutomaticParking ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr128 = new byte[]{-58, 2, -16, 0};
                                                                                            bArr128[3] = m_stBasicInfo.bBackRadarAutomaticParking ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr128);
                                                                                        if (this.mCarType == 47 || this.mCarType == 48) {
                                                                                            this.mProvider.updateRecord(SysProviderOpt.SYS_BACK_RADAR_AUTO_PARKING_KEY, (m_stBasicInfo.bBackRadarAutomaticParking ? 1 : 0) + "");
                                                                                        }
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet32 /* -1609956903 */:
                                                                                        byte[] bArr129 = {-105, 2, 10, 0};
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            stBasicInfo stbasicinfo135 = m_stBasicInfo;
                                                                                            stbasicinfo135.bRearRadarParkAssist = !stbasicinfo135.bRearRadarParkAssist;
                                                                                            bArr129 = new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 0};
                                                                                            bArr129[3] = m_stBasicInfo.bRearRadarParkAssist ? (byte) 1 : (byte) 0;
                                                                                        } else {
                                                                                            stBasicInfo stbasicinfo136 = m_stBasicInfo;
                                                                                            stbasicinfo136.bAllowsAutomaticAtartService = true ^ stbasicinfo136.bAllowsAutomaticAtartService;
                                                                                            bArr129[3] = m_stBasicInfo.bAllowsAutomaticAtartService ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr129);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet33 /* -1609956902 */:
                                                                                        stBasicInfo stbasicinfo137 = m_stBasicInfo;
                                                                                        stbasicinfo137.bAutomaticParkingBrake = !stbasicinfo137.bAutomaticParkingBrake;
                                                                                        byte[] bArr130 = {-105, 2, 11, 0};
                                                                                        bArr130[3] = (byte) (m_stBasicInfo.bAutomaticParkingBrake ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr130 = new byte[]{-58, 2, -15, 0};
                                                                                            bArr130[3] = m_stBasicInfo.bAutomaticParkingBrake ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr130);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet34 /* -1609956901 */:
                                                                                        stBasicInfo stbasicinfo138 = m_stBasicInfo;
                                                                                        stbasicinfo138.byLaneDepartureWarning = (byte) (stbasicinfo138.byLaneDepartureWarning + 1);
                                                                                        if (m_stBasicInfo.byLaneDepartureWarning > 2) {
                                                                                            m_stBasicInfo.byLaneDepartureWarning = (byte) 0;
                                                                                        }
                                                                                        byte[] bArr131 = {-105, 2, 12, 0};
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr131 = new byte[]{-58, 2, -87, 0};
                                                                                        }
                                                                                        bArr131[3] = m_stBasicInfo.byLaneDepartureWarning;
                                                                                        SendCmdLstToCanbus(bArr131);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet35 /* -1609956900 */:
                                                                                        stBasicInfo stbasicinfo139 = m_stBasicInfo;
                                                                                        stbasicinfo139.byLaneDepartureReadjustment = (byte) (stbasicinfo139.byLaneDepartureReadjustment + 1);
                                                                                        if (m_stBasicInfo.byLaneDepartureReadjustment > 2) {
                                                                                            m_stBasicInfo.byLaneDepartureReadjustment = (byte) 0;
                                                                                        }
                                                                                        byte[] bArr132 = {-105, 2, 13, 0};
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr132 = new byte[]{-58, 2, -82, 0};
                                                                                        }
                                                                                        bArr132[3] = m_stBasicInfo.byLaneDepartureReadjustment;
                                                                                        SendCmdLstToCanbus(bArr132);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet36 /* -1609956899 */:
                                                                                        byte[] bArr133 = {-105, 2, 14, 0};
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr133 = new byte[]{-58, 2, -84, 0};
                                                                                            m_stBasicInfo.bBusySpotAlert2++;
                                                                                            if (m_stBasicInfo.bBusySpotAlert2 > 2) {
                                                                                                m_stBasicInfo.bBusySpotAlert2 = 0;
                                                                                            }
                                                                                            bArr133[3] = (byte) m_stBasicInfo.bBusySpotAlert2;
                                                                                        } else {
                                                                                            stBasicInfo stbasicinfo140 = m_stBasicInfo;
                                                                                            stbasicinfo140.bBusySpotAlert = !stbasicinfo140.bBusySpotAlert;
                                                                                            bArr133[3] = (byte) (m_stBasicInfo.bBusySpotAlert ? 2 : 1);
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr133);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet37 /* -1609956898 */:
                                                                                        stBasicInfo stbasicinfo141 = m_stBasicInfo;
                                                                                        stbasicinfo141.bForwardWarningAutomaticBraking = !stbasicinfo141.bForwardWarningAutomaticBraking;
                                                                                        byte[] bArr134 = {-105, 2, 15, 0};
                                                                                        bArr134[3] = (byte) (m_stBasicInfo.bForwardWarningAutomaticBraking ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr134 = new byte[]{-58, 2, -85, 0};
                                                                                            if ((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mCarYear == 1) {
                                                                                                m_stBasicInfo.iForwardWarningAutomaticBraking++;
                                                                                                if (m_stBasicInfo.iForwardWarningAutomaticBraking > 3) {
                                                                                                    m_stBasicInfo.iForwardWarningAutomaticBraking = 3;
                                                                                                }
                                                                                                bArr134[3] = (byte) m_stBasicInfo.iForwardWarningAutomaticBraking;
                                                                                            } else {
                                                                                                bArr134[3] = m_stBasicInfo.bForwardWarningAutomaticBraking ? (byte) 1 : (byte) 0;
                                                                                            }
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr134);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet38 /* -1609956897 */:
                                                                                        stBasicInfo stbasicinfo142 = m_stBasicInfo;
                                                                                        stbasicinfo142.bForwardCollisionWarning = !stbasicinfo142.bForwardCollisionWarning;
                                                                                        byte[] bArr135 = {-105, 2, 16, 0};
                                                                                        bArr135[3] = (byte) (m_stBasicInfo.bForwardCollisionWarning ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr135 = new byte[]{-58, 2, -86, 0};
                                                                                            bArr135[3] = m_stBasicInfo.bForwardCollisionWarning ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr135);
                                                                                        break;
                                                                                    case R.id.BtnNext_ZhongkongSet39 /* -1609956896 */:
                                                                                        stBasicInfo stbasicinfo143 = m_stBasicInfo;
                                                                                        stbasicinfo143.bOnOffAutomaticallyAdjust = !stbasicinfo143.bOnOffAutomaticallyAdjust;
                                                                                        byte[] bArr136 = {-105, 2, 65, 0};
                                                                                        bArr136[3] = (byte) (m_stBasicInfo.bOnOffAutomaticallyAdjust ? 2 : 1);
                                                                                        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                                                                                            bArr136 = new byte[]{-58, 2, -48, 0};
                                                                                            bArr136[3] = m_stBasicInfo.bOnOffAutomaticallyAdjust ? (byte) 1 : (byte) 0;
                                                                                        }
                                                                                        SendCmdLstToCanbus(bArr136);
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
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
            return;
        }
        PostRefreshUI();
    }

    public void PostRefreshUI() {
        Handler handler = this.mhandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(4096, 50L);
        }
    }

    public void sendCarSetInfo(int cmd, int key) {
        Log.i(TAG, "sendCarSetInfo cmd = 0x" + Integer.toHexString(cmd) + ", key = 0x" + Integer.toHexString(key));
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) key});
    }

    public void sendXBSCarBtn(int key) {
        Log.i(TAG, "sendXBSCarBtn key = 0x" + Integer.toHexString(key));
        SendCmdLstToCanbus(new byte[]{-48, 1, (byte) key});
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentDaqieSet.this.mhandler.sendMessage(FragmentDaqieSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 3 || this.mAirSupplierID == 7) {
            m_stBasicInfo = BGJeepCan.GetstBasicInfo();
            return;
        }
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
            m_stBasicInfo = SPJeepCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = JeepCan.GetstBasicInfo();
        }
    }

    public void OnRefreshCarSetInofo() {
        String str;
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
        String str2;
        String str3;
        String string37;
        String string38;
        String string39;
        String string40;
        String str4 = TAG;
        Log.d(str4, "****OnRefreshCarSetInofo***");
        if (getActivity() == null || this.mView == null) {
            return;
        }
        String str5 = "90 sec";
        String str6 = "0 sec";
        if (m_stBasicInfo.byHeadlightsOffDelay == 0) {
            str = "0 sec";
        } else if (m_stBasicInfo.byHeadlightsOffDelay == 1) {
            str = "30 sec";
        } else if (m_stBasicInfo.byHeadlightsOffDelay == 2) {
            str = "60 sec";
        } else {
            str = m_stBasicInfo.byHeadlightsOffDelay == 3 ? "90 sec" : "OFF";
        }
        WgtSetText(R.id.ZhongkongSet0, str);
        if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 0) {
            str5 = "0 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 1) {
            str5 = "30 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 2) {
            str5 = "60 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn != 3) {
            str5 = str;
        }
        WgtSetText(R.id.ZhongkongSet1, str5);
        if (!m_stBasicInfo.bHeadlightWipersStartAutomatically) {
            string = getString(R.string.lb_off);
        } else {
            string = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet2, string);
        if (!m_stBasicInfo.bDaytimeRunningLights) {
            string2 = getString(R.string.lb_off);
        } else {
            string2 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet3, string2);
        if (!m_stBasicInfo.bLockCarTurningLightsFlashing) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet4, string3);
        if (!m_stBasicInfo.bAuto_DimmingHighBeams) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet5, string4);
        if (!m_stBasicInfo.bAutomaticDoorLocking) {
            string5 = getString(R.string.lb_off);
        } else {
            string5 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet6, string5);
        if (!m_stBasicInfo.bDrivingAutomaticlatch) {
            string6 = getString(R.string.lb_off);
        } else {
            string6 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet7, string6);
        Log.i(str4, "m_stBasicInfo.bAutomaticDoorLocking: " + m_stBasicInfo.bDrivingAutomaticlatch);
        if (!m_stBasicInfo.bAutomaticallyUnlock) {
            string7 = getString(R.string.lb_off);
        } else {
            string7 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet8, string7);
        if (!m_stBasicInfo.bCarLockToneSounds) {
            string8 = getString(R.string.lb_off);
        } else {
            string8 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet9, string8);
        if (!m_stBasicInfo.bFirstCarkeysToUnlock) {
            string9 = getString(R.string.lb_all_doors);
        } else {
            string9 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.ZhongkongSet10, string9);
        if (!m_stBasicInfo.bKeylessEntry) {
            string10 = getString(R.string.lb_off);
        } else {
            string10 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet11, string10);
        if (!m_stBasicInfo.bSmartKeyPersonalization) {
            string11 = getString(R.string.lb_off);
        } else {
            string11 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet12, string11);
        if (!m_stBasicInfo.bPowerTailgateAlarm) {
            string12 = getString(R.string.lb_off);
        } else {
            string12 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet13, string12);
        if (!m_stBasicInfo.bDoorAlarm) {
            string13 = getString(R.string.lb_off);
        } else {
            string13 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet14, string13);
        if (!m_stBasicInfo.bSeatConvenientAccess) {
            string14 = getString(R.string.lb_off);
        } else {
            string14 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet15, string14);
        if (m_stBasicInfo.byEnginePowerOffDelay != 0) {
            if (m_stBasicInfo.byEnginePowerOffDelay == 1) {
                str6 = "45 sec";
            } else if (m_stBasicInfo.byEnginePowerOffDelay == 2) {
                str6 = "5 Min";
            } else {
                str6 = m_stBasicInfo.byEnginePowerOffDelay == 3 ? "10 Min" : string14;
            }
        }
        WgtSetText(R.id.ZhongkongSet16, str6);
        if (!m_stBasicInfo.bDimmingRearviewMirror) {
            string15 = getString(R.string.lb_off);
        } else {
            string15 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet17, string15);
        if (m_stBasicInfo.byUnitSet == 0) {
            string15 = getString(R.string.lb_metric_system);
        } else if (m_stBasicInfo.byUnitSet == 1) {
            string15 = getString(R.string.lb_american);
        }
        WgtSetText(R.id.ZhongkongSet18, string15);
        if (m_stBasicInfo.byLanguageSet == 1) {
            string16 = getString(R.string.lbl_chinese);
        } else {
            string16 = getString(R.string.lbl_english);
        }
        WgtSetText(R.id.ZhongkongSet19, string16);
        if (!m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating) {
            string17 = getString(R.string.lb_off);
        } else {
            string17 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet20, string17);
        String string41 = "--";
        WgtSetText(R.id.ZhongkongSet21, "--");
        WgtSetText(R.id.ZhongkongSet22, "--");
        if (m_stBasicInfo.byParkingRadarParksense == 1) {
            string41 = getString(R.string.lb_sound);
        } else if (m_stBasicInfo.byParkingRadarParksense == 2) {
            string41 = getString(R.string.lb_sound_show);
        }
        WgtSetText(R.id.ZhongkongSet23, string41);
        if (m_stBasicInfo.byVolumeAgoParksense == 1) {
            string18 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byVolumeAgoParksense == 2) {
            string18 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byVolumeAgoParksense == 3) {
            string18 = getString(R.string.lbl_hight);
        } else {
            string18 = getString(R.string.lbl_low);
        }
        WgtSetText(R.id.ZhongkongSet24, string18);
        if (m_stBasicInfo.byAfterParksenseVolume == 1) {
            string19 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byAfterParksenseVolume == 2) {
            string19 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byAfterParksenseVolume == 3) {
            string19 = getString(R.string.lbl_hight);
        } else {
            string19 = getString(R.string.lbl_low);
        }
        WgtSetText(R.id.ZhongkongSet25, string19);
        if (!m_stBasicInfo.bReversingRearviewMirror) {
            string20 = getString(R.string.lb_off);
        } else {
            string20 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet26, string20);
        if (!m_stBasicInfo.bParkingGuideLinesParkview) {
            string21 = getString(R.string.lb_off);
        } else {
            string21 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet27, string21);
        if (!m_stBasicInfo.bRain_sensingWipers) {
            string22 = getString(R.string.lb_off);
        } else {
            string22 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet28, string22);
        if (!m_stBasicInfo.bHill_StartAssist) {
            string23 = getString(R.string.lb_off);
        } else {
            string23 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet29, string23);
        if (!m_stBasicInfo.bParkingParkViewImageLine) {
            string24 = getString(R.string.lb_off);
        } else {
            string24 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet30, string24);
        if (!m_stBasicInfo.bBackRadarAutomaticParking) {
            string25 = getString(R.string.lb_off);
        } else {
            string25 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet31, string25);
        if (!m_stBasicInfo.bAllowsAutomaticAtartService) {
            string26 = getString(R.string.lb_off);
        } else {
            string26 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet32, string26);
        if (!m_stBasicInfo.bAutomaticParkingBrake) {
            string27 = getString(R.string.lb_off);
        } else {
            string27 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet33, string27);
        if (m_stBasicInfo.byLaneDepartureWarning == 0) {
            string27 = getString(R.string.lb_early);
        } else if (m_stBasicInfo.byLaneDepartureWarning == 1) {
            string27 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byLaneDepartureWarning == 2) {
            string27 = getString(R.string.lb_late);
        }
        WgtSetText(R.id.ZhongkongSet34, string27);
        if (m_stBasicInfo.byLaneDepartureReadjustment == 0) {
            string27 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byLaneDepartureReadjustment == 1) {
            string27 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byLaneDepartureReadjustment == 2) {
            string27 = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet35, string27);
        if (!m_stBasicInfo.bBusySpotAlert) {
            string28 = getString(R.string.lb_off);
        } else {
            string28 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet36, string28);
        if (!m_stBasicInfo.bForwardWarningAutomaticBraking) {
            string29 = getString(R.string.lb_off);
        } else {
            string29 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet37, string29);
        if (!m_stBasicInfo.bForwardCollisionWarning) {
            string30 = getString(R.string.lb_near);
        } else {
            string30 = getString(R.string.lb_far);
        }
        WgtSetText(R.id.ZhongkongSet38, string30);
        if (!m_stBasicInfo.bOnOffAutomaticallyAdjust) {
            string31 = getString(R.string.lb_off);
        } else {
            string31 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet39, string31);
        if (!m_stBasicInfo.bSuspensionInforDisplay) {
            string32 = getString(R.string.lbl_all);
        } else {
            string32 = getString(R.string.lbl_warning);
        }
        WgtSetText(R.id.ZhongkongSet40, string32);
        if (!m_stBasicInfo.bTireJack) {
            string33 = getString(R.string.lb_off);
        } else {
            string33 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet41, string33);
        if (!m_stBasicInfo.bTransportMode) {
            string34 = getString(R.string.lb_off);
        } else {
            string34 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet42, string34);
        if (!m_stBasicInfo.bWheelCalibrationMode) {
            string35 = getString(R.string.lb_off);
        } else {
            string35 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet43, string35);
        WgtSetText(R.id.TvTheme, m_stBasicInfo.iTheme + "");
        String string42 = m_stBasicInfo.iVolume + "";
        WgtSetText(R.id.ZhongkongSet44, string42);
        if (m_stBasicInfo.byLockCarWhistle == 0) {
            string42 = getString(R.string.lb_off);
        } else if (m_stBasicInfo.byLockCarWhistle == 1) {
            string42 = getString(R.string.lb_press_for_the_first_time);
        } else if (m_stBasicInfo.byLockCarWhistle == 2) {
            string42 = getString(R.string.lb_press_for_the_second_time);
        }
        WgtSetText(R.id.ZhongkongSet55, string42);
        if (!m_stBasicInfo.byRemoteStartsWhistle) {
            string36 = getString(R.string.lb_off);
        } else {
            string36 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet56, string36);
        if (this.mLogoType == 115 || this.mLogoType == 116) {
            if (m_stBasicInfo.iBalance <= 9) {
                str2 = "L" + Math.abs(m_stBasicInfo.iBalance - 10);
            } else {
                str2 = "R" + (m_stBasicInfo.iBalance - 10);
            }
            WgtSetText(R.id.ZhongkongSet45, str2);
            if (m_stBasicInfo.iFader <= 9) {
                str3 = "F" + Math.abs(m_stBasicInfo.iFader - 10);
            } else {
                str3 = "R" + (m_stBasicInfo.iFader - 10);
            }
            WgtSetText(R.id.ZhongkongSet46, str3);
            WgtSetText(R.id.ZhongkongSet47, (m_stBasicInfo.iBass - 10) + "");
            WgtSetText(R.id.ZhongkongSet48, (m_stBasicInfo.iMiddle - 10) + "");
            WgtSetText(R.id.ZhongkongSet49, (m_stBasicInfo.iTreble - 10) + "");
        } else {
            WgtSetText(R.id.ZhongkongSet45, m_stBasicInfo.iBalance + "");
            WgtSetText(R.id.ZhongkongSet46, m_stBasicInfo.iFader + "");
            WgtSetText(R.id.ZhongkongSet47, (m_stBasicInfo.iBass - 9) + "");
            WgtSetText(R.id.ZhongkongSet48, (m_stBasicInfo.iMiddle - 9) + "");
            WgtSetText(R.id.ZhongkongSet49, (m_stBasicInfo.iTreble - 9) + "");
        }
        if (!m_stBasicInfo.bMute) {
            string37 = getString(R.string.lbl_mute_off);
        } else {
            string37 = getString(R.string.lbl_mute_on);
        }
        WgtSetText(R.id.ZhongkongSet50, string37);
        String string43 = ((int) m_stBasicInfo.bySpeed) + "";
        if (m_stBasicInfo.bySpeed == 0) {
            string43 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet51, string43);
        if (!m_stBasicInfo.bSurround_Sound) {
            string38 = getString(R.string.lb_off);
        } else {
            string38 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet52, string38);
        if (!m_stBasicInfo.bAmplifier) {
            string39 = getString(R.string.lb_off);
        } else {
            string39 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet53, string39);
        if (!m_stBasicInfo.bAutomaticComfortSystem) {
            string40 = getString(R.string.lb_off);
        } else {
            string40 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet54, string40);
    }

    void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + m_stBasicInfo.iVolume);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + m_stBasicInfo.iBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + m_stBasicInfo.iFader);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + m_stBasicInfo.iBass);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + m_stBasicInfo.iMiddle);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + m_stBasicInfo.iTreble);
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + ((int) m_stBasicInfo.bySpeed));
            if (m_stBasicInfo.bSurround_Sound) {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            } else {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        }
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.bySpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    void SendSndSetToCan() {
        int iBIT_OFF;
        if (this.mLogoType == 116 || this.mLogoType == 115) {
            byte[] bArr = {-109, 6, 20, 10, 10, 10, 10, 10};
            bArr[2] = (byte) m_stBasicInfo.iVolume;
            bArr[3] = (byte) m_stBasicInfo.iBalance;
            bArr[4] = (byte) m_stBasicInfo.iFader;
            bArr[5] = (byte) m_stBasicInfo.iBass;
            bArr[6] = (byte) m_stBasicInfo.iMiddle;
            bArr[7] = (byte) m_stBasicInfo.iTreble;
            SendCmdLstToCanbus(bArr);
        } else {
            byte[] bArr2 = {-109, 7, 20, 10, 10, 10, 10, 10, 0};
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
            bArr2[3] = (byte) m_stBasicInfo.iBalance;
            bArr2[4] = (byte) m_stBasicInfo.iFader;
            bArr2[5] = (byte) m_stBasicInfo.iBass;
            bArr2[6] = (byte) m_stBasicInfo.iMiddle;
            bArr2[7] = (byte) m_stBasicInfo.iTreble;
            int i = m_stBasicInfo.bySpeed << 1;
            if (m_stBasicInfo.bSurround_Sound) {
                iBIT_OFF = BIT_ON(i, 0);
            } else {
                iBIT_OFF = BIT_OFF(i, 0);
            }
            bArr2[8] = (byte) iBIT_OFF;
            SendCmdLstToCanbus(bArr2);
        }
        SaveCanSndSet();
    }

    void SendXPAmpToCan(byte a, int b) {
        byte[] bArr = {-124, 2, 1, 1};
        bArr[2] = a;
        bArr[3] = (byte) b;
        SendCmdLstToCanbus(bArr);
    }

    public void OnRefreshXPCarSetInofo() {
        String str;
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
        String str2;
        String str3;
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
        String string46;
        String string47;
        String string48;
        String string49;
        String string50;
        String string51;
        String string52;
        String string53;
        String str6;
        String string54;
        String string55;
        String string56;
        String string57;
        String string58;
        String string59;
        String string60;
        String string61;
        String string62;
        String string63;
        String string64;
        String string65;
        String string66;
        String string67;
        String string68;
        String string69;
        String string70;
        String string71;
        String string72;
        String string73;
        String string74;
        String string75;
        String string76;
        String string77;
        String string78;
        String string79;
        String string80;
        String string81;
        String string82;
        String string83;
        String str7;
        String str8;
        String string84;
        String string85;
        String str9;
        String string86;
        String string87;
        String str10 = TAG;
        Log.d(str10, "****OnRefreshXPCarSetInofo***");
        String str11 = "30 sec";
        String str12 = "0 sec";
        if (m_stBasicInfo.byHeadlightsOffDelay == 0) {
            str = "0 sec";
        } else if (m_stBasicInfo.byHeadlightsOffDelay == 1) {
            str = "30 sec";
        } else if (m_stBasicInfo.byHeadlightsOffDelay == 2) {
            str = "60 sec";
        } else {
            str = m_stBasicInfo.byHeadlightsOffDelay == 3 ? "90 sec" : "OFF";
        }
        WgtSetText(R.id.ZhongkongSet0, str);
        if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 0) {
            str = "0 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 1) {
            str = "30 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 2) {
            str = "60 sec";
        } else if (m_stBasicInfo.byHeadlightsAutomaticallyTurnOn == 3) {
            str = "90 sec";
        }
        WgtSetText(R.id.ZhongkongSet1, str);
        if (!m_stBasicInfo.bHeadlightWipersStartAutomatically) {
            string = getString(R.string.lb_off);
        } else {
            string = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet2, string);
        if (!m_stBasicInfo.bDaytimeRunningLights) {
            string2 = getString(R.string.lb_off);
        } else {
            string2 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet3, string2);
        if (!m_stBasicInfo.bLockCarTurningLightsFlashing) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet4, string3);
        if (!m_stBasicInfo.bAuto_DimmingHighBeams) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet5, string4);
        if (!m_stBasicInfo.bAutomaticDoorLocking) {
            string5 = getString(R.string.lb_off);
        } else {
            string5 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet6, string5);
        if (!m_stBasicInfo.bDrivingAutomaticlatch) {
            string6 = getString(R.string.lb_off);
        } else {
            string6 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet7, string6);
        Log.i(str10, "m_stBasicInfo.bAutomaticDoorLocking: " + m_stBasicInfo.bDrivingAutomaticlatch);
        if (!m_stBasicInfo.bAutomaticallyUnlock) {
            string7 = getString(R.string.lb_off);
        } else {
            string7 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet8, string7);
        int i = m_stBasicInfo.bCarLockToneSounds2;
        if (i == 0) {
            string7 = getString(R.string.lb_off);
        } else if (i == 1) {
            string7 = this.mLogoType == 273 ? getString(R.string.lb_on) : "First";
        } else if (i == 2) {
            string7 = "Second";
        }
        WgtSetText(R.id.ZhongkongSet9, string7);
        if (!m_stBasicInfo.bFirstCarkeysToUnlock) {
            string8 = getString(R.string.lb_all_doors);
        } else {
            string8 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.ZhongkongSet10, string8);
        if (!m_stBasicInfo.bKeylessEntry) {
            string9 = getString(R.string.lb_off);
        } else {
            string9 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet11, string9);
        if (!m_stBasicInfo.bSmartKeyPersonalization) {
            string10 = getString(R.string.lb_off);
        } else {
            string10 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet12, string10);
        if (!m_stBasicInfo.bPowerTailgateAlarm) {
            string11 = getString(R.string.lb_off);
        } else {
            string11 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet13, string11);
        if (!m_stBasicInfo.bDoorAlarm) {
            string12 = getString(R.string.lb_off);
        } else {
            string12 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet14, string12);
        if (!m_stBasicInfo.bSeatConvenientAccess) {
            string13 = getString(R.string.lb_off);
        } else {
            string13 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet15, string13);
        if (m_stBasicInfo.byEnginePowerOffDelay == 0) {
            string13 = "0 sec";
        } else if (m_stBasicInfo.byEnginePowerOffDelay == 1) {
            string13 = "45 sec";
        } else if (m_stBasicInfo.byEnginePowerOffDelay == 2) {
            string13 = "5 Min";
        } else if (m_stBasicInfo.byEnginePowerOffDelay == 3) {
            string13 = "10 Min";
        }
        WgtSetText(R.id.ZhongkongSet16, string13);
        if (m_stBasicInfo.byEngineHeadlightsOffDelay == 0) {
            str11 = "0 sec";
        } else if (m_stBasicInfo.byEngineHeadlightsOffDelay != 1) {
            if (m_stBasicInfo.byEngineHeadlightsOffDelay == 2) {
                str11 = "60 sec";
            } else {
                str11 = m_stBasicInfo.byEngineHeadlightsOffDelay == 3 ? "90 sec" : string13;
            }
        }
        WgtSetText(R.id.TvEngineHeadlightsOffDelay, str11);
        if (!m_stBasicInfo.bDimmingRearviewMirror) {
            string14 = getString(R.string.lb_off);
        } else {
            string14 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet17, string14);
        if (m_stBasicInfo.byUnitSet == 0) {
            string14 = getString(R.string.lb_american);
        } else if (m_stBasicInfo.byUnitSet == 1) {
            string14 = getString(R.string.lb_metric_system);
        }
        if (this.mAirSupplierID == 18 && ((this.mCarType == 282 || this.mCarType == 97 || this.mCarType == 98) && m_stBasicInfo.byUnitSet == 2)) {
            string14 = "User-defined";
        }
        WgtSetText(R.id.ZhongkongSet18, string14);
        switch (m_stBasicInfo.byLanguageSet) {
            case 1:
                string15 = "English(US)";
                break;
            case 2:
                string15 = "Françai";
                break;
            case 3:
                string15 = "Deutsh";
                break;
            case 4:
                string15 = "España";
                break;
            case 5:
                string15 = "Italiano";
                break;
            case 6:
                string15 = "Nederl";
                break;
            case 7:
                string15 = "Polski";
                break;
            case 8:
                string15 = "Portugues";
                break;
            case 9:
                string15 = "Turkce";
                break;
            case 10:
                string15 = "简体中文";
                break;
            case 11:
                string15 = "English(UK)";
                break;
            case 12:
                string15 = "Portugues";
                break;
            case 13:
                string15 = "Russian";
                break;
            default:
                string15 = "English(UK)";
                break;
        }
        WgtSetText(R.id.ZhongkongSet19, string15);
        Log.i(str10, "bAutomaticallyStartsdrivingSeatHeating2 = " + m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2);
        int i2 = m_stBasicInfo.bAutomaticallyStartsdrivingSeatHeating2;
        if (i2 == 0) {
            string15 = getString(R.string.lb_off);
        } else if (i2 == 1) {
            string15 = getString(R.string.lbl_remote);
        } else if (i2 == 2) {
            string15 = getString(R.string.lb_all);
        }
        WgtSetText(R.id.ZhongkongSet20, string15);
        if (m_stBasicInfo.byCompassCalibration) {
            string16 = getString(R.string.lbl_is_the_calibration);
        } else {
            string16 = getString(R.string.lbl_complete);
        }
        WgtSetText(R.id.ZhongkongSet21, string16);
        String string88 = ((int) m_stBasicInfo.byCompassdeviation) + "";
        WgtSetText(R.id.ZhongkongSet22, string88);
        if (m_stBasicInfo.byParkingRadarParksense == 0) {
            string88 = getString(R.string.lb_sound);
        } else if (m_stBasicInfo.byParkingRadarParksense == 1) {
            string88 = getString(R.string.lb_sound_show);
        }
        WgtSetText(R.id.ZhongkongSet23, string88);
        if (m_stBasicInfo.byVolumeAgoParksense == 0) {
            string17 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byVolumeAgoParksense == 1) {
            string17 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byVolumeAgoParksense == 2) {
            string17 = getString(R.string.lbl_hight);
        } else {
            string17 = getString(R.string.lbl_low);
        }
        WgtSetText(R.id.ZhongkongSet24, string17);
        if (m_stBasicInfo.byAfterParksenseVolume == 0) {
            string18 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byAfterParksenseVolume == 1) {
            string18 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byAfterParksenseVolume == 2) {
            string18 = getString(R.string.lbl_hight);
        } else {
            string18 = getString(R.string.lbl_low);
        }
        WgtSetText(R.id.ZhongkongSet25, string18);
        if (!m_stBasicInfo.bReversingRearviewMirror) {
            string19 = getString(R.string.lb_off);
        } else {
            string19 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet26, string19);
        if (!m_stBasicInfo.bParkingGuideLinesParkview) {
            string20 = getString(R.string.lb_off);
        } else {
            string20 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet27, string20);
        if (!m_stBasicInfo.bRain_sensingWipers) {
            string21 = getString(R.string.lb_off);
        } else {
            string21 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet28, string21);
        if (!m_stBasicInfo.bHill_StartAssist) {
            string22 = getString(R.string.lb_off);
        } else {
            string22 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet29, string22);
        if (!m_stBasicInfo.bParkingParkViewImageLine) {
            string23 = getString(R.string.lb_off);
        } else {
            string23 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet30, string23);
        if (!m_stBasicInfo.bBackRadarAutomaticParking) {
            string24 = getString(R.string.lb_off);
        } else {
            string24 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet31, string24);
        if (!m_stBasicInfo.bRearRadarParkAssist) {
            string25 = getString(R.string.lb_off);
        } else {
            string25 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet32, string25);
        if (!m_stBasicInfo.bAutomaticParkingBrake) {
            string26 = getString(R.string.lb_off);
        } else {
            string26 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet33, string26);
        if (m_stBasicInfo.byLaneDepartureWarning == 0) {
            string26 = getString(R.string.lb_early);
        } else if (m_stBasicInfo.byLaneDepartureWarning == 1) {
            string26 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byLaneDepartureWarning == 2) {
            string26 = getString(R.string.lb_late);
        }
        WgtSetText(R.id.ZhongkongSet34, string26);
        if (m_stBasicInfo.byLaneDepartureReadjustment == 0) {
            string26 = getString(R.string.lbl_low);
        } else if (m_stBasicInfo.byLaneDepartureReadjustment == 1) {
            string26 = getString(R.string.lbl_middle);
        } else if (m_stBasicInfo.byLaneDepartureReadjustment == 2) {
            string26 = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet35, string26);
        int i3 = m_stBasicInfo.bBusySpotAlert2;
        if (i3 == 0) {
            string26 = getString(R.string.lb_off);
        } else if (i3 == 1) {
            string26 = getString(R.string.lb_factory_light);
        } else if (i3 == 2) {
            string26 = getString(R.string.lbl_light_with_alarm);
        }
        WgtSetText(R.id.ZhongkongSet36, string26);
        if ((this.mLogoType == 210 || this.mLogoType == 212 || this.mLogoType == 211) && this.mCarYear == 1) {
            int i4 = m_stBasicInfo.iForwardWarningAutomaticBraking;
            if (i4 == 1) {
                string27 = getString(R.string.lbl_brake);
            } else if (i4 == 2) {
                string27 = getString(R.string.lbl_warning);
            } else if (i4 == 3) {
                string27 = getString(R.string.lbl_brake_and_warning);
            } else {
                string27 = getString(R.string.lb_off);
            }
        } else if (!m_stBasicInfo.bForwardWarningAutomaticBraking) {
            string27 = getString(R.string.lb_off);
        } else {
            string27 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet37, string27);
        if (!m_stBasicInfo.bForwardCollisionWarning) {
            string28 = getString(R.string.lb_near);
        } else {
            string28 = getString(R.string.lb_far);
        }
        WgtSetText(R.id.ZhongkongSet38, string28);
        if (!m_stBasicInfo.bOnOffAutomaticallyAdjust) {
            string29 = getString(R.string.lb_off);
        } else {
            string29 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet39, string29);
        if (!m_stBasicInfo.bSuspensionInforDisplay) {
            string30 = getString(R.string.lbl_all);
        } else {
            string30 = getString(R.string.lbl_warning);
        }
        WgtSetText(R.id.ZhongkongSet40, string30);
        if (!m_stBasicInfo.bTireJack) {
            string31 = getString(R.string.lb_off);
        } else {
            string31 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet41, string31);
        if (!m_stBasicInfo.bTransportMode) {
            string32 = getString(R.string.lb_off);
        } else {
            string32 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet42, string32);
        if (!m_stBasicInfo.bWheelCalibrationMode) {
            string33 = getString(R.string.lb_off);
        } else {
            string33 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet43, string33);
        WgtSetText(R.id.TvTheme, m_stBasicInfo.iTheme + "");
        String string89 = m_stBasicInfo.iVolume + "";
        WgtSetText(R.id.ZhongkongSet44, string89);
        if (m_stBasicInfo.byLockCarWhistle == 0) {
            string89 = getString(R.string.lb_off);
        } else if (m_stBasicInfo.byLockCarWhistle == 1) {
            string89 = getString(R.string.lb_press_for_the_first_time);
        } else if (m_stBasicInfo.byLockCarWhistle == 2) {
            string89 = getString(R.string.lb_press_for_the_second_time);
        }
        WgtSetText(R.id.ZhongkongSet55, string89);
        if (!m_stBasicInfo.byRemoteStartsWhistle) {
            string34 = getString(R.string.lb_off);
        } else {
            string34 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet56, string34);
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 17 || this.mAirSupplierID == 18 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
            if (m_stBasicInfo.iBalance <= 9) {
                str2 = "L" + Math.abs(m_stBasicInfo.iBalance - 10);
            } else {
                str2 = "R" + (m_stBasicInfo.iBalance - 10);
            }
            WgtSetText(R.id.ZhongkongSet45, str2);
            if (m_stBasicInfo.iFader <= 9) {
                str3 = "F" + Math.abs(m_stBasicInfo.iFader - 10);
            } else {
                str3 = "R" + (m_stBasicInfo.iFader - 10);
            }
            WgtSetText(R.id.ZhongkongSet46, str3);
            WgtSetText(R.id.ZhongkongSet47, (m_stBasicInfo.iBass - 10) + "");
            WgtSetText(R.id.ZhongkongSet48, (m_stBasicInfo.iMiddle - 10) + "");
            WgtSetText(R.id.ZhongkongSet49, (m_stBasicInfo.iTreble - 10) + "");
        }
        if (m_stBasicInfo.bAmp) {
            string35 = getString(R.string.lb_have);
        } else {
            string35 = getString(R.string.lb_no_have);
        }
        WgtSetText(R.id.ZhongkongSet50, string35);
        String string90 = ((int) m_stBasicInfo.bySpeed) + "";
        if (m_stBasicInfo.bySpeed == 0) {
            string90 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet51, string90);
        if (!m_stBasicInfo.bSurround_Sound) {
            string36 = getString(R.string.lb_off);
        } else {
            string36 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet52, string36);
        if (!m_stBasicInfo.bAmplifier) {
            string37 = getString(R.string.lb_off);
        } else {
            string37 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet53, string37);
        if (!m_stBasicInfo.bAutomaticComfortSystem) {
            string38 = getString(R.string.lb_off);
        } else {
            string38 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet54, string38);
        if (!m_stBasicInfo.bCorneringLights) {
            string39 = getString(R.string.lb_off);
        } else {
            string39 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet57, string39);
        WgtSetText(R.id.ZhongkongSet58, (m_stBasicInfo.bHeadlightSensitivity + 1) + "");
        if (!m_stBasicInfo.bGreetingLights) {
            string40 = getString(R.string.lb_off);
        } else {
            string40 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet59, string40);
        if (!m_stBasicInfo.bLockCarTurningLightsFlashing) {
            string41 = getString(R.string.lb_off);
        } else {
            string41 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet60, string41);
        if (!m_stBasicInfo.bRemoteStartHum) {
            string42 = getString(R.string.lb_off);
        } else {
            string42 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet61, string42);
        if (!m_stBasicInfo.bRemoteDoorUnlock) {
            string43 = getString(R.string.lb_all);
        } else {
            string43 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.ZhongkongSet62, string43);
        switch (m_stBasicInfo.byCompasspoint) {
            case 0:
                string43 = getString(R.string.lbl_north);
                break;
            case 1:
                string43 = getString(R.string.lbl_northeast);
                break;
            case 2:
                string43 = getString(R.string.lbl_east);
                break;
            case 3:
                string43 = getString(R.string.lbl_southeast);
                break;
            case 4:
                string43 = getString(R.string.lbl_south);
                break;
            case 5:
                string43 = getString(R.string.lbl_southwest);
                break;
            case 6:
                string43 = getString(R.string.lbl_west);
                break;
            case 7:
                string43 = getString(R.string.lbl_northwest);
                break;
            case 8:
                string43 = "--";
                break;
        }
        WgtSetText(R.id.ZhongkongSet63, string43);
        if (!m_stBasicInfo.bMenuAvailability) {
            string44 = getString(R.string.lbl_disable);
        } else {
            string44 = getString(R.string.lbl_available);
        }
        WgtSetText(R.id.ZhongkongSet64, string44);
        if (!m_stBasicInfo.bAutomaticParkingBrakePark) {
            string45 = getString(R.string.lb_off);
        } else {
            string45 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet65, string45);
        int i5 = m_stBasicInfo.bFuelConsumption;
        if (i5 == 0) {
            str4 = "L/100KM";
        } else if (i5 == 1) {
            str4 = "KM/L";
        } else if (i5 != 2) {
            str4 = i5 != 3 ? "L/100KM" : "MPG(UK)";
        } else {
            str4 = "MPG(US)";
        }
        WgtSetText(R.id.ZhongkongSet66, str4);
        int i6 = m_stBasicInfo.bDistance;
        String str13 = (i6 == 0 || i6 != 1) ? "KM" : "mi";
        WgtSetText(R.id.ZhongkongSet67, str13);
        int i7 = m_stBasicInfo.bTemperature;
        String str14 = (i7 == 0 || i7 != 1) ? "°C" : "°F";
        WgtSetText(R.id.ZhongkongSet68, str14);
        int i8 = m_stBasicInfo.bPressure;
        if (i8 == 0) {
            str5 = "psi";
        } else if (i8 != 1) {
            str5 = i8 != 2 ? "psi" : "bar";
        } else {
            str5 = "kPa";
        }
        WgtSetText(R.id.ZhongkongSet69, str5);
        int i9 = m_stBasicInfo.iSpeed;
        if (i9 == 0) {
            str5 = "km/h";
        } else if (i9 == 1) {
            str5 = "MPH";
        }
        WgtSetText(R.id.TvSpeed, str5);
        if (m_stBasicInfo.bPowerMirrors) {
            string46 = getString(R.string.lb_on);
        } else {
            string46 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet70, string46);
        if (m_stBasicInfo.bMeterShowsTheOilSavingMode) {
            string47 = getString(R.string.lb_on);
        } else {
            string47 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet71, string47);
        if (m_stBasicInfo.bLightsFlickerWhenLowered) {
            string48 = getString(R.string.lb_on);
        } else {
            string48 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet72, string48);
        if (m_stBasicInfo.bHornHonksWhenTheRemoteControlIsLowered) {
            string49 = getString(R.string.lb_on);
        } else {
            string49 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet73, string49);
        if (m_stBasicInfo.bAirSuspensionMode) {
            string50 = getString(R.string.lb_on);
        } else {
            string50 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet74, string50);
        if (m_stBasicInfo.bInstrumentDisplaysTheNavigationCornersInTurn) {
            string51 = getString(R.string.lb_on);
        } else {
            string51 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet75, string51);
        int i10 = m_stBasicInfo.iOriginalVehiclePowerAmplifierControl;
        if (i10 == 1) {
            string52 = getString(R.string.lbl_original_car_amplifier);
        } else if (i10 == 2) {
            string52 = getString(R.string.lbl_restore_default_settings);
        } else {
            string52 = getString(R.string.lbl_not_the_original_car_power_amplifier);
        }
        WgtSetText(R.id.ZhongkongSet76, string52);
        WgtSetText(R.id.ZhongkongSet77, m_stBasicInfo.iLightLevel + "");
        if (m_stBasicInfo.bTireFillingAssistance) {
            string53 = getString(R.string.lb_on);
        } else {
            string53 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet78, string53);
        WgtSetText(R.id.TvPaddleShifting, m_stBasicInfo.bPaddleShifting ? "Enable" : "Disable");
        int i11 = m_stBasicInfo.iPowerSteering;
        if (i11 != 1) {
            str6 = i11 != 2 ? "Normal" : "Comfort";
        } else {
            str6 = "Sport";
        }
        WgtSetText(R.id.TvPowerSteering, str6);
        int i12 = m_stBasicInfo.byLeftStatusLevel;
        if (i12 == 1) {
            string54 = getString(R.string.lbl_heating) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        } else if (i12 == 2) {
            string54 = getString(R.string.lbl_heating) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else if (i12 == 16) {
            string54 = getString(R.string.lbl_ventilation) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        } else if (i12 == 32) {
            string54 = getString(R.string.lbl_ventilation) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else {
            string54 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLeftSeat, string54);
        int i13 = m_stBasicInfo.byRightStatusLevel;
        if (i13 == 1) {
            string55 = getString(R.string.lbl_heating) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        } else if (i13 == 2) {
            string55 = getString(R.string.lbl_heating) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else if (i13 == 16) {
            string55 = getString(R.string.lbl_ventilation) + AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        } else if (i13 == 32) {
            string55 = getString(R.string.lbl_ventilation) + AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE;
        } else {
            string55 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRightSeat, string55);
        if (m_stBasicInfo.bRadar) {
            string56 = getString(R.string.lb_on);
        } else {
            string56 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRadarOnOff, string56);
        if (m_stBasicInfo.bPower) {
            string57 = getString(R.string.lb_on);
        } else {
            string57 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPowerSupply, string57);
        if (m_stBasicInfo.bWheelHeat) {
            string58 = getString(R.string.lb_on);
        } else {
            string58 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSteeringWheelHeat, string58);
        if (m_stBasicInfo.bFuelSaver) {
            string59 = getString(R.string.lb_on);
        } else {
            string59 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFuelSaver, string59);
        int i14 = m_stBasicInfo.iTrailer;
        if (i14 == 1) {
            string59 = "Trailer1";
        } else if (i14 == 2) {
            string59 = "Trailer2";
        } else if (i14 == 3) {
            string59 = "Trailer3";
        } else if (i14 == 4) {
            string59 = "Trailer4";
        }
        WgtSetText(R.id.TvTrailer, string59);
        int i15 = m_stBasicInfo.iTrailerBrakeType;
        if (i15 == 0) {
            string59 = "Light Electric";
        } else if (i15 == 1) {
            string59 = "Heavy Electric";
        } else if (i15 == 2) {
            string59 = "Light Electric over Hydraulic";
        } else if (i15 == 3) {
            string59 = "Heavy Electric over Hydraulic";
        }
        WgtSetText(R.id.TvTrailerBrakeType, string59);
        if (m_stBasicInfo.bFrontRadar) {
            string60 = getString(R.string.lb_on);
        } else {
            string60 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFrontRadar, string60);
        if (m_stBasicInfo.bRearRadar) {
            string61 = getString(R.string.lb_on);
        } else {
            string61 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRearRadar, string61);
        WgtSetText(R.id.TvSuspension, m_stBasicInfo.iSuspension + "");
        if (m_stBasicInfo.bAUX1) {
            string62 = getString(R.string.lb_on);
        } else {
            string62 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAUX1, string62);
        if (m_stBasicInfo.bAUX2) {
            string63 = getString(R.string.lb_on);
        } else {
            string63 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAUX2, string63);
        if (m_stBasicInfo.bAUX3) {
            string64 = getString(R.string.lb_on);
        } else {
            string64 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAUX3, string64);
        if (m_stBasicInfo.bAUX4) {
            string65 = getString(R.string.lb_on);
        } else {
            string65 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAUX4, string65);
        if (m_stBasicInfo.bAUX5) {
            string66 = getString(R.string.lb_on);
        } else {
            string66 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAUX5, string66);
        if (m_stBasicInfo.bExhaustBrake) {
            string67 = getString(R.string.lb_on);
        } else {
            string67 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvExhaustBrake, string67);
        if (m_stBasicInfo.bTractionControlButton) {
            string68 = getString(R.string.lb_on);
        } else {
            string68 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvTractionControlBtn, string68);
        WgtSetText(R.id.TvHeadunitPowerOffMode, m_stBasicInfo.bHeadunitPowerOffMode ? "Doors OFF" : "Doors ON");
        if (m_stBasicInfo.bAux1Type) {
            string69 = getString(R.string.lbl_momentary);
        } else {
            string69 = getString(R.string.lbl_latching);
        }
        WgtSetText(R.id.TvAux1Type, string69);
        if (m_stBasicInfo.bAux1PowerSource) {
            string70 = getString(R.string.lbl_ignition);
        } else {
            string70 = getString(R.string.lbl_battery);
        }
        WgtSetText(R.id.TvAux1PowerSource, string70);
        if (m_stBasicInfo.bAux1RecalledLastState) {
            string71 = getString(R.string.lb_on);
        } else {
            string71 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAux1RecalledLastState, string71);
        if (m_stBasicInfo.bAux2Type) {
            string72 = getString(R.string.lbl_momentary);
        } else {
            string72 = getString(R.string.lbl_latching);
        }
        WgtSetText(R.id.TvAux2Type, string72);
        if (m_stBasicInfo.bAux2PowerSource) {
            string73 = getString(R.string.lbl_ignition);
        } else {
            string73 = getString(R.string.lbl_battery);
        }
        WgtSetText(R.id.TvAux2PowerSource, string73);
        if (m_stBasicInfo.bAux2RecalledLastState) {
            string74 = getString(R.string.lb_on);
        } else {
            string74 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAux2RecalledLastState, string74);
        if (m_stBasicInfo.bAux3Type) {
            string75 = getString(R.string.lbl_momentary);
        } else {
            string75 = getString(R.string.lbl_latching);
        }
        WgtSetText(R.id.TvAux3Type, string75);
        if (m_stBasicInfo.bAux3PowerSource) {
            string76 = getString(R.string.lbl_ignition);
        } else {
            string76 = getString(R.string.lbl_battery);
        }
        WgtSetText(R.id.TvAux3PowerSource, string76);
        if (m_stBasicInfo.bAux3RecalledLastState) {
            string77 = getString(R.string.lb_on);
        } else {
            string77 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAux3RecalledLastState, string77);
        if (m_stBasicInfo.bAux4Type) {
            string78 = getString(R.string.lbl_momentary);
        } else {
            string78 = getString(R.string.lbl_latching);
        }
        WgtSetText(R.id.TvAux4Type, string78);
        if (m_stBasicInfo.bAux4PowerSource) {
            string79 = getString(R.string.lbl_ignition);
        } else {
            string79 = getString(R.string.lbl_battery);
        }
        WgtSetText(R.id.TvAux4PowerSource, string79);
        if (m_stBasicInfo.bAux4RecalledLastState) {
            string80 = getString(R.string.lb_on);
        } else {
            string80 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAux4RecalledLastState, string80);
        if (m_stBasicInfo.bAutoStartStop) {
            string81 = getString(R.string.lb_on);
        } else {
            string81 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoStartStop, string81);
        if (m_stBasicInfo.iPedestrianEmergencyBraking == 1) {
            string82 = getString(R.string.lbl_brake);
        } else if (m_stBasicInfo.iPedestrianEmergencyBraking == 2) {
            string82 = getString(R.string.lbl_warning_only);
        } else if (m_stBasicInfo.iPedestrianEmergencyBraking == 3) {
            string82 = getString(R.string.lbl_brake_and_warning);
        } else {
            string82 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPedestrianEmergencyBraking, string82);
        if (m_stBasicInfo.bMicSelect) {
            string83 = getString(R.string.lbl_mic_out);
        } else {
            string83 = getString(R.string.lbl_mic_in);
        }
        WgtSetText(R.id.TvMicSelect, string83);
        WgtSetText(R.id.TvDeployStep, m_stBasicInfo.bDeployStep ? "Retract" : "Deploy");
        if (m_stBasicInfo.iRadioOffDoorInstalled == 1) {
            str7 = "45 sec";
        } else if (m_stBasicInfo.iRadioOffDoorInstalled == 2) {
            str7 = "5 Min";
        } else {
            str7 = m_stBasicInfo.iRadioOffDoorInstalled == 3 ? "10 Min" : "0 sec";
        }
        WgtSetText(R.id.TvRadioOffDoorInstalled, str7);
        if (m_stBasicInfo.iRadioOffDoorRemoved == 1) {
            str8 = "45 sec";
        } else if (m_stBasicInfo.iRadioOffDoorRemoved == 2) {
            str8 = "5 Min";
        } else {
            str8 = m_stBasicInfo.iRadioOffDoorRemoved == 3 ? "10 Min" : "0 sec";
        }
        WgtSetText(R.id.TvRadioOffDoorRemoved, str8);
        if (m_stBasicInfo.bAutoStartsdrivingSeatAndSteereWheelHeating) {
            string84 = getString(R.string.lb_on);
        } else {
            string84 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoSeatheatSteeringWheelHeat, string84);
        if (m_stBasicInfo.iLaneSense == 1) {
            string85 = getString(R.string.lb_sound);
        } else if (m_stBasicInfo.iLaneSense == 2) {
            string85 = getString(R.string.lb_sound_show);
        } else {
            string85 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvLaneSense, string85);
        WgtSetText(R.id.TvPowerSidestep, m_stBasicInfo.bPowerSidestep ? "Store" : "Auto");
        if (m_stBasicInfo.iDoorOnKeyOffPowerDelay == 1) {
            str9 = "45 sec";
        } else if (m_stBasicInfo.iDoorOnKeyOffPowerDelay == 2) {
            str9 = "5 Min";
        } else {
            str9 = m_stBasicInfo.iDoorOnKeyOffPowerDelay == 3 ? "10 Min" : "0 sec";
        }
        WgtSetText(R.id.TvDoorOnPowerOff, str9);
        if (m_stBasicInfo.iDoorOffKeyOffPowerDelay == 1) {
            str12 = "45 sec";
        } else if (m_stBasicInfo.iDoorOffKeyOffPowerDelay == 2) {
            str12 = "5 Min";
        } else if (m_stBasicInfo.iDoorOffKeyOffPowerDelay == 3) {
            str12 = "10 Min";
        }
        WgtSetText(R.id.TvDoorOffPowerOff, str12);
        if (m_stBasicInfo.bForwardFacingCameraGuidelines) {
            string86 = getString(R.string.lb_on);
        } else {
            string86 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvForwardCameraGuideline, string86);
        if (m_stBasicInfo.bDoubleFlashKey) {
            string87 = getString(R.string.lbl_self_locking);
        } else {
            string87 = getString(R.string.lbl_no_self_locking);
        }
        WgtSetText(R.id.TvDoubleFlashKey, string87);
        OnRefreshXBSDaqieCarSetInofo();
    }

    public void OnRefreshXBSDaqieCarSetInofo() {
        setBtnStatus(R.id.btnFrontRadaOff, m_stBasicInfo.bFrontRadar);
        setBtnStatus(R.id.btnRearRadaOff, m_stBasicInfo.bRearRadar);
        WgtSetText(R.id.TvSuspensionNum, m_stBasicInfo.iSuspension + "");
        setBtnStatus(R.id.btnExhaustBrake, m_stBasicInfo.bExhaustBrake);
        setBtnStatus(R.id.btnParkAssist, m_stBasicInfo.bParkingAssistance);
        setBtnStatus(R.id.btnRadarOff, m_stBasicInfo.bRadarOff);
        setBtnStatus(R.id.btnForwardCollisionWarning, m_stBasicInfo.bCollisionWarning);
        setBtnStatus(R.id.btnLaneChangeReminder, m_stBasicInfo.bLaneChangeReminder);
        setBtnStatus(R.id.btnEcoOff, m_stBasicInfo.bECO_Off);
        setBtnStatus(R.id.btnSportOn_Daqie, m_stBasicInfo.bSPORT_On);
        setBtnStatus(R.id.btnLaunchDaqie, m_stBasicInfo.bLaunch_On);
        setBtnStatus(R.id.btnAutoStartStop, m_stBasicInfo.bAutoStartStop_XBS);
        setBtnStatus(R.id.btnEspOff, m_stBasicInfo.bESP_OFF);
    }

    public void setBtnStatus(int id, boolean bBtnSelect) {
        ImageButton imageButton;
        View view = this.mView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        if (imageButton instanceof DayNightImageBtnDrawable) {
            ((DayNightImageBtnDrawable) imageButton).onBtnSelect(bBtnSelect);
        } else if (imageButton instanceof DayNightImageButton) {
            ((DayNightImageButton) imageButton).onBtnSelect(bBtnSelect);
        }
    }

    public void sendQToCan_RZC(byte byItem) {
        byte[] bArr = {-15, 1, 5};
        bArr[2] = byItem;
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

    public void LoadSiyiCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.bySpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 0) == 0) {
                m_stBasicInfo.bSurround_Sound = false;
            } else {
                m_stBasicInfo.bSurround_Sound = true;
            }
        }
    }

    public void SaveSiyiCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + ((int) m_stBasicInfo.bySpeed));
            if (m_stBasicInfo.bSurround_Sound) {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            } else {
                this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        }
    }
}
