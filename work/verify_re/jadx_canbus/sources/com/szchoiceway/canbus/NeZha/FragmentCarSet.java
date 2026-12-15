package com.szchoiceway.canbus.NeZha;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.Chevrolet.stBasicInfo;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCarSet extends FragmentCanBase implements View.OnTouchListener, View.OnLongClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private ImageView imgHeadlamp;
    private TextView tvQuantity;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.NeZha.FragmentCarSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCarSet.this.GetstBasicInfo();
            FragmentCarSet.this.OnRefreshCarSetInofo();
        }
    };
    int data0 = 0;
    int data1 = 0;
    byte dataType = -23;
    boolean send = false;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sendQToCan((byte) 49);
        sendQToCan((byte) 50);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_car_set_aya, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvQuantity = (TextView) view.findViewById(R.id.tvQuantity);
        this.imgHeadlamp = (ImageView) view.findViewById(R.id.imgHeadlamp);
        int[] iArr = {R.id.imgLightOff, R.id.imgLightFlash, R.id.imgLowBeam, R.id.imgLightAuto, R.id.imgFogLamp, R.id.tvLevel_3, R.id.tvLevel_2, R.id.tvLevel_1, R.id.tvLevel_0, R.id.imgTrunk, R.id.tvSlight, R.id.tvMedium, R.id.tvStrong, R.id.tvSwitch, R.id.tvReset, R.id.RdBtnLockDurDriving, R.id.tvNormalMode, R.id.tvSportMode, R.id.tvFlashLightAndWhistle, R.id.tvFlashLight, R.id.tv5s, R.id.tv10s, R.id.tv20s, R.id.tv30s, R.id.RdBtnLockDelayCloseLight, R.id.tv30second, R.id.tv60second, R.id.tv90second, R.id.tv120second, R.id.tvResetting, R.id.tvStartModeNormal, R.id.tvStartModeNovice, R.id.tvStartModeStatic, R.id.RdBtnTractionMode, R.id.tvSinglePedalMode, R.id.tvSlowDown, R.id.tvStop, R.id.RdBtnPedestrianReminder, R.id.RdBtnElectronicHandbrake, R.id.RdBtnAutoParking};
        for (int i = 0; i < 40; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.imgTrunk);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnLongClickListener(this);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                switch (v.getId()) {
                    case R.id.RdBtnAutoParking /* -1609955987 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 53;
                        this.data1 = 0;
                        break;
                    case R.id.RdBtnElectronicHandbrake /* -1609955979 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 52;
                        this.data1 = 0;
                        break;
                    case R.id.RdBtnTractionMode /* -1609955955 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 55;
                        this.data1 = 0;
                        break;
                    case R.id.imgTrunk /* -1609953751 */:
                        this.dataType = (byte) -23;
                        this.data0 = 53;
                        this.data1 = 0;
                        break;
                    case R.id.tvReset /* -1609952345 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 51;
                        this.data1 = 0;
                        break;
                    case R.id.tvResetting /* -1609952342 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 54;
                        this.data1 = 0;
                        break;
                    case R.id.tvSwitch /* -1609952273 */:
                        this.send = true;
                        this.dataType = (byte) -19;
                        this.data0 = 50;
                        this.data1 = 0;
                        break;
                }
                if (this.send) {
                    SendCmdLstToCanbus(new byte[]{this.dataType, 2, (byte) this.data0, (byte) this.data1});
                }
            }
            return false;
        }
        this.send = false;
        switch (v.getId()) {
            case R.id.RdBtnAutoParking /* -1609955987 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 53;
                this.data1 = 1;
                break;
            case R.id.RdBtnElectronicHandbrake /* -1609955979 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 52;
                this.data1 = 1;
                break;
            case R.id.RdBtnLockDelayCloseLight /* -1609955973 */:
                this.dataType = (byte) -21;
                this.data0 = 20;
                if (m_stBasicInfo.bFollowMeHome) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.RdBtnLockDurDriving /* -1609955972 */:
                this.dataType = (byte) -22;
                this.data0 = 31;
                if (m_stBasicInfo.bAutoLockDurDriving) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.RdBtnPedestrianReminder /* -1609955967 */:
                this.dataType = (byte) -22;
                this.data0 = 27;
                if (m_stBasicInfo.bPedestrianAlertTone) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.RdBtnTractionMode /* -1609955955 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 55;
                this.data1 = 1;
                break;
            case R.id.imgFogLamp /* -1609953820 */:
                this.dataType = (byte) -21;
                this.data0 = 15;
                if (m_stBasicInfo.bRearFogLight) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.imgLightAuto /* -1609953797 */:
                this.dataType = (byte) -21;
                this.data0 = 13;
                if (m_stBasicInfo.bAutomaticLight) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.imgLightFlash /* -1609953795 */:
                this.dataType = (byte) -21;
                this.data0 = 27;
                if (m_stBasicInfo.bPositionLights) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.imgLightOff /* -1609953793 */:
                this.dataType = (byte) -21;
                this.data0 = 26;
                this.data1 = 1;
                break;
            case R.id.imgLowBeam /* -1609953785 */:
                this.dataType = (byte) -21;
                this.data0 = 14;
                if (m_stBasicInfo.bDippedLights) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.imgTrunk /* -1609953751 */:
                this.send = true;
                this.dataType = (byte) -23;
                this.data0 = 53;
                this.data1 = 1;
                break;
            case R.id.tv10s /* -1609952696 */:
                this.dataType = (byte) -21;
                this.data0 = 24;
                this.data1 = 1;
                break;
            case R.id.tv120second /* -1609952695 */:
                this.dataType = (byte) -21;
                this.data0 = 25;
                this.data1 = 3;
                break;
            case R.id.tv20s /* -1609952693 */:
                this.dataType = (byte) -21;
                this.data0 = 24;
                this.data1 = 2;
                break;
            case R.id.tv30s /* -1609952691 */:
                this.dataType = (byte) -21;
                this.data0 = 24;
                this.data1 = 3;
                break;
            case R.id.tv30second /* -1609952690 */:
                this.dataType = (byte) -21;
                this.data0 = 25;
                this.data1 = 0;
                break;
            case R.id.tv5s /* -1609952687 */:
                this.dataType = (byte) -21;
                this.data0 = 24;
                this.data1 = 0;
                break;
            case R.id.tv60second /* -1609952685 */:
                this.dataType = (byte) -21;
                this.data0 = 25;
                this.data1 = 1;
                break;
            case R.id.tv90second /* -1609952684 */:
                this.dataType = (byte) -21;
                this.data0 = 25;
                this.data1 = 2;
                break;
            case R.id.tvFlashLight /* -1609952565 */:
                this.dataType = (byte) -21;
                this.data0 = 22;
                this.data1 = 0;
                break;
            case R.id.tvFlashLightAndWhistle /* -1609952564 */:
                this.dataType = (byte) -21;
                this.data0 = 22;
                this.data1 = 1;
                break;
            case R.id.tvLevel_0 /* -1609952425 */:
                this.dataType = (byte) -21;
                this.data0 = 28;
                this.data1 = 0;
                break;
            case R.id.tvLevel_1 /* -1609952424 */:
                this.dataType = (byte) -21;
                this.data0 = 28;
                this.data1 = 1;
                break;
            case R.id.tvLevel_2 /* -1609952423 */:
                this.dataType = (byte) -21;
                this.data0 = 28;
                this.data1 = 2;
                break;
            case R.id.tvLevel_3 /* -1609952422 */:
                this.dataType = (byte) -21;
                this.data0 = 28;
                this.data1 = 3;
                break;
            case R.id.tvMedium /* -1609952411 */:
                this.send = true;
                this.dataType = (byte) -22;
                this.data0 = 33;
                this.data1 = 1;
                break;
            case R.id.tvNormalMode /* -1609952392 */:
                this.dataType = (byte) -22;
                this.data0 = 30;
                this.data1 = 0;
                break;
            case R.id.tvReset /* -1609952345 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 51;
                this.data1 = 1;
                break;
            case R.id.tvResetting /* -1609952342 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 54;
                this.data1 = 1;
                break;
            case R.id.tvSinglePedalMode /* -1609952306 */:
                this.dataType = (byte) -22;
                this.data0 = 29;
                if (m_stBasicInfo.bSinglePedalMode) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                break;
            case R.id.tvSlight /* -1609952305 */:
                this.send = true;
                this.dataType = (byte) -22;
                this.data0 = 33;
                this.data1 = 0;
                break;
            case R.id.tvSlowDown /* -1609952304 */:
                this.dataType = (byte) -22;
                this.data0 = 28;
                this.data1 = 0;
                break;
            case R.id.tvSportMode /* -1609952293 */:
                this.dataType = (byte) -22;
                this.data0 = 30;
                this.data1 = 1;
                break;
            case R.id.tvStartModeNormal /* -1609952290 */:
                this.dataType = (byte) -22;
                this.data0 = 32;
                this.data1 = 1;
                break;
            case R.id.tvStartModeNovice /* -1609952289 */:
                this.dataType = (byte) -22;
                this.data0 = 32;
                this.data1 = 0;
                break;
            case R.id.tvStartModeStatic /* -1609952288 */:
                this.dataType = (byte) -22;
                this.data0 = 32;
                this.data1 = 2;
                break;
            case R.id.tvStop /* -1609952277 */:
                this.dataType = (byte) -22;
                this.data0 = 28;
                this.data1 = 1;
                break;
            case R.id.tvStrong /* -1609952276 */:
                this.send = true;
                this.dataType = (byte) -22;
                this.data0 = 33;
                this.data1 = 2;
                break;
            case R.id.tvSwitch /* -1609952273 */:
                this.send = true;
                this.dataType = (byte) -19;
                this.data0 = 50;
                this.data1 = 1;
                break;
        }
        SendCmdLstToCanbus(new byte[]{this.dataType, 2, (byte) this.data0, (byte) this.data1});
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.i(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = XCCorvetteCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        if (getActivity() == null) {
            return;
        }
        if (this.imgHeadlamp != null) {
            if (m_stBasicInfo.bDippedLights || m_stBasicInfo.bAutomaticLight) {
                this.imgHeadlamp.setVisibility(0);
            } else {
                this.imgHeadlamp.setVisibility(8);
            }
        }
        WgtSetSelect(R.id.imgLightFlash, m_stBasicInfo.bPositionLights);
        WgtSetSelect(R.id.imgLowBeam, m_stBasicInfo.bDippedLights);
        WgtSetSelect(R.id.imgLightAuto, m_stBasicInfo.bAutomaticLight);
        WgtSetSelect(R.id.imgFogLamp, m_stBasicInfo.bRearFogLight);
        WgtSetSelect(R.id.tvLevel_3, false);
        WgtSetSelect(R.id.tvLevel_2, false);
        WgtSetSelect(R.id.tvLevel_1, false);
        WgtSetSelect(R.id.tvLevel_0, false);
        if (m_stBasicInfo.iHeadlampHeight == 0) {
            WgtSetSelect(R.id.tvLevel_0, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 1) {
            WgtSetSelect(R.id.tvLevel_1, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 2) {
            WgtSetSelect(R.id.tvLevel_2, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 3) {
            WgtSetSelect(R.id.tvLevel_3, true);
        }
        WgtSetSelect(R.id.tvSlight, false);
        WgtSetSelect(R.id.tvMedium, false);
        WgtSetSelect(R.id.tvStrong, false);
        if (m_stBasicInfo.iEnergyRecoveryIntensity == 0) {
            WgtSetSelect(R.id.tvSlight, true);
        } else if (m_stBasicInfo.iEnergyRecoveryIntensity == 1) {
            WgtSetSelect(R.id.tvMedium, true);
        } else if (m_stBasicInfo.iEnergyRecoveryIntensity == 2) {
            WgtSetSelect(R.id.tvStrong, true);
        }
        WgtSetCheck(R.id.RdBtnLockDurDriving, m_stBasicInfo.bAutoLockDurDriving);
        if (m_stBasicInfo.bDrivingMode == 0) {
            WgtSetSelect(R.id.tvNormalMode, true);
            WgtSetSelect(R.id.tvSportMode, false);
        } else {
            WgtSetSelect(R.id.tvNormalMode, false);
            WgtSetSelect(R.id.tvSportMode, true);
        }
        if (m_stBasicInfo.iCarSearchIndicationMode == 0) {
            WgtSetSelect(R.id.tvFlashLight, true);
            WgtSetSelect(R.id.tvFlashLightAndWhistle, false);
        } else {
            WgtSetSelect(R.id.tvFlashLight, false);
            WgtSetSelect(R.id.tvFlashLightAndWhistle, true);
        }
        WgtSetSelect(R.id.tv5s, false);
        WgtSetSelect(R.id.tv10s, false);
        WgtSetSelect(R.id.tv20s, false);
        WgtSetSelect(R.id.tv30s, false);
        if (m_stBasicInfo.iCarSearchDurationSetting == 0) {
            WgtSetSelect(R.id.tv5s, true);
        } else if (m_stBasicInfo.iCarSearchDurationSetting == 1) {
            WgtSetSelect(R.id.tv10s, true);
        } else if (m_stBasicInfo.iCarSearchDurationSetting == 2) {
            WgtSetSelect(R.id.tv20s, true);
        } else if (m_stBasicInfo.iCarSearchDurationSetting == 3) {
            WgtSetSelect(R.id.tv30s, true);
        }
        WgtSetCheck(R.id.RdBtnLockDelayCloseLight, m_stBasicInfo.bFollowMeHome);
        WgtSetSelect(R.id.tv30second, false);
        WgtSetSelect(R.id.tv60second, false);
        WgtSetSelect(R.id.tv90second, false);
        WgtSetSelect(R.id.tv120second, false);
        if (m_stBasicInfo.iDelayInTurningOffLightsDuringLockUp == 0) {
            WgtSetSelect(R.id.tv30second, true);
        } else if (m_stBasicInfo.iDelayInTurningOffLightsDuringLockUp == 1) {
            WgtSetSelect(R.id.tv60second, true);
        } else if (m_stBasicInfo.iDelayInTurningOffLightsDuringLockUp == 2) {
            WgtSetSelect(R.id.tv90second, true);
        } else if (m_stBasicInfo.iDelayInTurningOffLightsDuringLockUp == 3) {
            WgtSetSelect(R.id.tv120second, true);
        }
        WgtSetSelect(R.id.tvStartModeNovice, false);
        WgtSetSelect(R.id.tvStartModeNormal, false);
        WgtSetSelect(R.id.tvStartModeStatic, false);
        if (m_stBasicInfo.iCarStartMode == 0) {
            WgtSetSelect(R.id.tvStartModeNovice, true);
        } else if (m_stBasicInfo.iCarStartMode == 1) {
            WgtSetSelect(R.id.tvStartModeNormal, true);
        } else if (m_stBasicInfo.iCarStartMode == 2) {
            WgtSetSelect(R.id.tvStartModeStatic, true);
        }
        WgtSetCheck(R.id.RdBtnTractionMode, m_stBasicInfo.bTractionMode);
        WgtSetCheck(R.id.tvSinglePedalMode, m_stBasicInfo.bSinglePedalMode);
        WgtSetSelect(R.id.tvSlowDown, m_stBasicInfo.iParkingMode == 0);
        WgtSetSelect(R.id.tvStop, m_stBasicInfo.iParkingMode == 1);
        WgtSetCheck(R.id.RdBtnPedestrianReminder, m_stBasicInfo.bPedestrianAlertTone);
        WgtSetCheck(R.id.RdBtnElectronicHandbrake, m_stBasicInfo.bElectronicHandbrakeSwitch);
        WgtSetCheck(R.id.RdBtnAutoParking, m_stBasicInfo.bAutoParking);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 50};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void WgtSetSelect(int iResID, boolean TextStr) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setSelected(TextStr);
    }

    public void WgtSetCheck(int iResID, boolean TextStr) {
        RadioButton radioButton;
        if (getActivity() == null || (radioButton = (RadioButton) getView().findViewById(iResID)) == null) {
            return;
        }
        radioButton.setChecked(TextStr);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        if (v.getId() == R.id.imgTrunk) {
            this.dataType = (byte) -23;
            this.data0 = 53;
            this.data1 = 2;
        }
        SendCmdLstToCanbus(new byte[]{this.dataType, 2, (byte) this.data0, (byte) this.data1});
        return false;
    }
}
