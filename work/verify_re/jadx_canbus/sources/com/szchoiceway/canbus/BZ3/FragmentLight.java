package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import com.szchoiceway.canbus.CarAirState;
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
public class FragmentLight extends FragmentCanBase implements View.OnClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    public CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private ImageView imgDoorLightIcon = null;
    private ImageView imgDRLLightIcon = null;
    private ImageView imgAutoLightIcon = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentLight.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLight.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
    int press = 0;
    int press1 = 0;
    boolean bRearFogLight = false;
    boolean bDRLSwitch = false;
    boolean bAHB = false;
    boolean bDoorDomeLight = false;
    boolean bAutomaticLight = false;
    boolean bDippedLights = false;
    boolean bPositionLights = false;
    int iHeadlampHeight = 0;
    int iHomeLightingDelay = 0;
    int iLeavingLightingDelay = 0;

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
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_light_bz3, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.imgDoorLightIcon = (ImageView) view.findViewById(R.id.imgDoorLightIcon);
        this.imgDRLLightIcon = (ImageView) view.findViewById(R.id.imgDRLLightIcon);
        this.imgAutoLightIcon = (ImageView) view.findViewById(R.id.imgAutoLightIcon);
        int[] iArr = {R.id.tvLightOff, R.id.imgDomeLight, R.id.imgLowLight, R.id.tvLightAuto, R.id.RdBtnRearFogLight, R.id.RdBtnDRL, R.id.RdBtnAHB, R.id.tv5thGear, R.id.tv4thGear, R.id.tv3rdGear, R.id.tv2ndGear, R.id.tv1stGear, R.id.tvZeroGear, R.id.tvBackHomeDelayOff, R.id.tvBackHomeDelay10s, R.id.tvBackHomeDelay20s, R.id.tvBackHomeDelay30s, R.id.tvBackHomeDelay40s, R.id.tvBackHomeDelay50s, R.id.tvBackHomeDelay60s, R.id.tvLeavingHomeDelayOff, R.id.tvLeavingHomeDelay10s, R.id.tvLeavingHomeDelay20s, R.id.tvLeavingHomeDelay30s, R.id.tvLeavingHomeDelay40s, R.id.tvLeavingHomeDelay50s, R.id.tvLeavingHomeDelay60s, R.id.RdBtnDoorSwitch};
        for (int i = 0; i < 28; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        this.press1 = 0;
        int id = v.getId();
        switch (id) {
            case R.id.RdBtnAHB /* -1609955990 */:
                this.press = 3;
                this.data0 = (byte) 19;
                if (m_stBasicInfo.bAHB) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                this.datatype = (byte) -21;
                break;
            case R.id.RdBtnRearFogLight /* -1609955964 */:
                this.press = 2;
                this.press1 = 2;
                this.data0 = (byte) 15;
                if (m_stBasicInfo.bRearFogLight) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                this.datatype = (byte) -21;
                break;
            case R.id.imgDomeLight /* -1609953826 */:
                this.press = 1;
                this.data0 = (byte) 27;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.imgLowLight /* -1609953784 */:
                this.press = 2;
                this.press1 = 2;
                this.data0 = (byte) 14;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tv1stGear /* -1609952694 */:
                this.press = 4;
                this.data0 = (byte) 28;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tv2ndGear /* -1609952692 */:
                this.press = 4;
                this.data0 = (byte) 28;
                this.data1 = 2;
                this.datatype = (byte) -21;
                break;
            case R.id.tv5thGear /* -1609952686 */:
                this.press = 4;
                this.data0 = (byte) 28;
                this.data1 = 5;
                this.datatype = (byte) -21;
                break;
            case R.id.tvZeroGear /* -1609952230 */:
                this.press = 4;
                this.data0 = (byte) 28;
                this.data1 = 0;
                this.datatype = (byte) -21;
                break;
            default:
                switch (id) {
                    case R.id.RdBtnDRL /* -1609955985 */:
                        this.press = 1;
                        this.press1 = 1;
                        this.data0 = (byte) 16;
                        if (m_stBasicInfo.bDRLSwitch) {
                            this.data1 = 0;
                        } else {
                            this.data1 = 1;
                        }
                        this.datatype = (byte) -21;
                        break;
                    case R.id.RdBtnDoorSwitch /* -1609955984 */:
                        this.press = 5;
                        this.data0 = (byte) 29;
                        if (m_stBasicInfo.bDoorDomeLight) {
                            this.data1 = 0;
                        } else {
                            this.data1 = 1;
                        }
                        this.datatype = (byte) -21;
                        break;
                    default:
                        switch (id) {
                            case R.id.tv3rdGear /* -1609952689 */:
                                this.press = 4;
                                this.data0 = (byte) 28;
                                this.data1 = 3;
                                this.datatype = (byte) -21;
                                break;
                            case R.id.tv4thGear /* -1609952688 */:
                                this.press = 4;
                                this.data0 = (byte) 28;
                                this.data1 = 4;
                                this.datatype = (byte) -21;
                                break;
                            default:
                                switch (id) {
                                    case R.id.tvBackHomeDelay10s /* -1609952645 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 1;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelay20s /* -1609952644 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 2;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelay30s /* -1609952643 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 3;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelay40s /* -1609952642 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 4;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelay50s /* -1609952641 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 5;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelay60s /* -1609952640 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 6;
                                        this.datatype = (byte) -21;
                                        break;
                                    case R.id.tvBackHomeDelayOff /* -1609952639 */:
                                        this.press = 7;
                                        this.data0 = (byte) 25;
                                        this.data1 = 0;
                                        this.datatype = (byte) -21;
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.tvLeavingHomeDelay10s /* -1609952450 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 1;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelay20s /* -1609952449 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 2;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelay30s /* -1609952448 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 3;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelay40s /* -1609952447 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 4;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelay50s /* -1609952446 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 5;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelay60s /* -1609952445 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 6;
                                                this.datatype = (byte) -21;
                                                break;
                                            case R.id.tvLeavingHomeDelayOff /* -1609952444 */:
                                                this.press = 7;
                                                this.data0 = (byte) 22;
                                                this.data1 = 0;
                                                this.datatype = (byte) -21;
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.tvLightAuto /* -1609952420 */:
                                                        this.press = 2;
                                                        this.press1 = 3;
                                                        this.data0 = (byte) 13;
                                                        this.data1 = 1;
                                                        this.datatype = (byte) -21;
                                                        break;
                                                    case R.id.tvLightOff /* -1609952419 */:
                                                        this.press = 6;
                                                        this.data0 = (byte) 26;
                                                        this.data1 = 1;
                                                        this.datatype = (byte) -21;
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
        SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = XCCorvetteCan.GetstBasicInfo();
    }

    private void OnLightImage() {
        WgtVisibility(R.id.imgLight1, 8);
        WgtVisibility(R.id.imgLight2, 8);
        WgtVisibility(R.id.imgDomeLightOn, 8);
        WgtVisibility(R.id.imgDomeLightOff, 8);
        WgtVisibility(R.id.imgNormal, 8);
        WgtVisibility(R.id.imgFrontLight1, 8);
        WgtVisibility(R.id.imgFrontLight2, 8);
        WgtVisibility(R.id.imgLightAutoIcon, 8);
        WgtVisibility(R.id.imgLowPositionLightIcon, 8);
        WgtVisibility(R.id.imgLightOffIcon, 8);
        WgtVisibility(R.id.imgLowLightIcon, 8);
        WgtVisibility(R.id.imgAutoLightIcon, 8);
        WgtVisibility(R.id.imgDRLLightIcon, 8);
        WgtVisibility(R.id.imgDoorLightIcon, 8);
        int i = this.press;
        if (i == 1) {
            if (m_stBasicInfo.bPositionLights || m_stBasicInfo.bDRLSwitch) {
                WgtVisibility(R.id.imgFrontLight2, 0);
                if (m_stBasicInfo.bPositionLights) {
                    WgtVisibility(R.id.imgLowPositionLightIcon, 0);
                }
                if (this.press1 == 1) {
                    WgtVisibility(R.id.imgLowPositionLightIcon, 8);
                    WgtVisibility(R.id.imgDRLLightIcon, 0);
                    if (m_stBasicInfo.bDRLSwitch) {
                        this.imgDRLLightIcon.setAlpha(0.0f);
                        return;
                    } else {
                        this.imgDRLLightIcon.setAlpha(1.0f);
                        return;
                    }
                }
                return;
            }
            WgtVisibility(R.id.imgNormal, 0);
            return;
        }
        if (i == 2) {
            if (m_stBasicInfo.bDippedLights || m_stBasicInfo.bRearFogLight || m_stBasicInfo.bAutomaticLight) {
                WgtVisibility(R.id.imgFrontLight1, 0);
                int i2 = this.press1;
                if (i2 == 3) {
                    if (m_stBasicInfo.bAutomaticLight) {
                        WgtVisibility(R.id.imgLightAutoIcon, 0);
                        return;
                    }
                    return;
                } else {
                    if (i2 == 2) {
                        if (m_stBasicInfo.bDippedLights || m_stBasicInfo.bRearFogLight) {
                            WgtVisibility(R.id.imgLowLightIcon, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            WgtVisibility(R.id.imgNormal, 0);
            return;
        }
        if (i == 3) {
            WgtVisibility(R.id.imgAutoLightIcon, 0);
            if (m_stBasicInfo.bAHB) {
                WgtVisibility(R.id.imgLight1, 0);
                this.imgAutoLightIcon.setAlpha(0.0f);
                return;
            } else {
                WgtVisibility(R.id.imgLight2, 0);
                this.imgAutoLightIcon.setAlpha(1.0f);
                return;
            }
        }
        if (i == 4) {
            WgtVisibility(R.id.imgLight2, 0);
            return;
        }
        if (i == 5) {
            WgtVisibility(R.id.imgDoorLightIcon, 0);
            if (m_stBasicInfo.bDoorDomeLight) {
                WgtVisibility(R.id.imgDomeLightOn, 0);
                this.imgDoorLightIcon.setAlpha(0.0f);
                return;
            } else {
                WgtVisibility(R.id.imgDomeLightOff, 0);
                this.imgDoorLightIcon.setAlpha(1.0f);
                return;
            }
        }
        if (i != 6) {
            if (i == 7) {
                WgtVisibility(R.id.imgFrontLight1, 0);
                return;
            } else {
                WgtVisibility(R.id.imgNormal, 0);
                return;
            }
        }
        WgtVisibility(R.id.imgNormal, 0);
        if (m_stBasicInfo.bAutomaticLight || m_stBasicInfo.bDippedLights || m_stBasicInfo.bPositionLights) {
            return;
        }
        WgtVisibility(R.id.imgLightOffIcon, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        if (getActivity() == null) {
            return;
        }
        WgtSetCheck(R.id.RdBtnRearFogLight, m_stBasicInfo.bRearFogLight);
        WgtSetCheck(R.id.RdBtnDRL, m_stBasicInfo.bDRLSwitch);
        WgtSetCheck(R.id.RdBtnAHB, m_stBasicInfo.bAHB);
        WgtSetCheck(R.id.RdBtnDoorSwitch, m_stBasicInfo.bDoorDomeLight);
        WgtSetSelect(R.id.tvLightAuto, m_stBasicInfo.bAutomaticLight);
        WgtSetSelect(R.id.imgLowLight, m_stBasicInfo.bDippedLights);
        WgtSetSelect(R.id.imgDomeLight, m_stBasicInfo.bPositionLights);
        WgtSetSelect(R.id.tvLightOff, (m_stBasicInfo.bAutomaticLight || m_stBasicInfo.bDippedLights || m_stBasicInfo.bPositionLights) ? false : true);
        WgtSetSelect(R.id.tvZeroGear, false);
        WgtSetSelect(R.id.tv1stGear, false);
        WgtSetSelect(R.id.tv2ndGear, false);
        WgtSetSelect(R.id.tv3rdGear, false);
        WgtSetSelect(R.id.tv4thGear, false);
        WgtSetSelect(R.id.tv5thGear, false);
        if (m_stBasicInfo.iHeadlampHeight == 0) {
            WgtSetSelect(R.id.tvZeroGear, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 1) {
            WgtSetSelect(R.id.tv1stGear, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 2) {
            WgtSetSelect(R.id.tv2ndGear, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 3) {
            WgtSetSelect(R.id.tv3rdGear, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 4) {
            WgtSetSelect(R.id.tv4thGear, true);
        } else if (m_stBasicInfo.iHeadlampHeight == 5) {
            WgtSetSelect(R.id.tv5thGear, true);
        }
        WgtSetSelect(R.id.tvBackHomeDelayOff, false);
        WgtSetSelect(R.id.tvBackHomeDelay10s, false);
        WgtSetSelect(R.id.tvBackHomeDelay20s, false);
        WgtSetSelect(R.id.tvBackHomeDelay30s, false);
        WgtSetSelect(R.id.tvBackHomeDelay40s, false);
        WgtSetSelect(R.id.tvBackHomeDelay50s, false);
        WgtSetSelect(R.id.tvBackHomeDelay60s, false);
        if (m_stBasicInfo.iHomeLightingDelay == 0) {
            WgtSetSelect(R.id.tvBackHomeDelayOff, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 1) {
            WgtSetSelect(R.id.tvBackHomeDelay10s, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 2) {
            WgtSetSelect(R.id.tvBackHomeDelay20s, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 3) {
            WgtSetSelect(R.id.tvBackHomeDelay30s, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 4) {
            WgtSetSelect(R.id.tvBackHomeDelay40s, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 5) {
            WgtSetSelect(R.id.tvBackHomeDelay50s, true);
        } else if (m_stBasicInfo.iHomeLightingDelay == 6) {
            WgtSetSelect(R.id.tvBackHomeDelay60s, true);
        }
        WgtSetSelect(R.id.tvLeavingHomeDelayOff, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay10s, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay20s, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay30s, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay40s, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay50s, false);
        WgtSetSelect(R.id.tvLeavingHomeDelay60s, false);
        if (m_stBasicInfo.iLeavingLightingDelay == 0) {
            WgtSetSelect(R.id.tvLeavingHomeDelayOff, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 1) {
            WgtSetSelect(R.id.tvLeavingHomeDelay10s, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 2) {
            WgtSetSelect(R.id.tvLeavingHomeDelay20s, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 3) {
            WgtSetSelect(R.id.tvLeavingHomeDelay30s, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 4) {
            WgtSetSelect(R.id.tvLeavingHomeDelay40s, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 5) {
            WgtSetSelect(R.id.tvLeavingHomeDelay50s, true);
        } else if (m_stBasicInfo.iLeavingLightingDelay == 6) {
            WgtSetSelect(R.id.tvLeavingHomeDelay60s, true);
        }
        OnLightImage();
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

    public void WgtVisibility(int iResID, int Visibility) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(Visibility);
    }
}
