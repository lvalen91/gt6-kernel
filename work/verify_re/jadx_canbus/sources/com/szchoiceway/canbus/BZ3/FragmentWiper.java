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
import android.widget.TextView;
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
public class FragmentWiper extends FragmentCanBase implements View.OnClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    public CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private ImageView imgMaintenanceIcon = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentWiper.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentWiper.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
    boolean bpress = false;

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
        sendQToCan((byte) 50);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_wiper, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.imgMaintenanceIcon = (ImageView) view.findViewById(R.id.imgMaintenanceIcon);
        int[] iArr = {R.id.tvWiperOff, R.id.tvIntermittence, R.id.tvLowSpeed, R.id.tvHighSpeed, R.id.tvAuto, R.id.tvLowSpeedIntermittence, R.id.tvMediumSpeedIntermittence, R.id.tvHighSpeedIntermittence, R.id.tvExtremeSpeedIntermittence, R.id.tvLowAutomatic, R.id.tvMediumAutomatic, R.id.tvHighAutomatic, R.id.tvExtremeAutomatic, R.id.RdBtnWiperMaintenance};
        for (int i = 0; i < 14; i++) {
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
        this.bpress = false;
        switch (v.getId()) {
            case R.id.RdBtnWiperMaintenance /* -1609955951 */:
                this.bpress = true;
                this.data0 = (byte) 21;
                if (m_stBasicInfo.bWiperMaintenance) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                this.datatype = (byte) -22;
                break;
            case R.id.tvAuto /* -1609952650 */:
                this.data0 = (byte) 66;
                this.data1 = 4;
                this.datatype = (byte) -23;
                break;
            case R.id.tvExtremeAutomatic /* -1609952573 */:
                this.data0 = (byte) 68;
                this.data1 = 3;
                this.datatype = (byte) -23;
                break;
            case R.id.tvExtremeSpeedIntermittence /* -1609952572 */:
                this.data0 = (byte) 67;
                this.data1 = 3;
                this.datatype = (byte) -23;
                break;
            case R.id.tvHighAutomatic /* -1609952514 */:
                this.data0 = (byte) 68;
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.tvHighSpeed /* -1609952512 */:
                this.data0 = (byte) 66;
                this.data1 = 3;
                this.datatype = (byte) -23;
                break;
            case R.id.tvHighSpeedIntermittence /* -1609952511 */:
                this.data0 = (byte) 67;
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.tvIntermittence /* -1609952503 */:
                this.data0 = (byte) 66;
                this.data1 = 1;
                this.datatype = (byte) -23;
                break;
            case R.id.tvLowAutomatic /* -1609952414 */:
                this.data0 = (byte) 68;
                this.data1 = 0;
                this.datatype = (byte) -23;
                break;
            case R.id.tvLowSpeed /* -1609952413 */:
                this.data0 = (byte) 66;
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.tvLowSpeedIntermittence /* -1609952412 */:
                this.data0 = (byte) 67;
                this.data1 = 0;
                this.datatype = (byte) -23;
                break;
            case R.id.tvMediumAutomatic /* -1609952410 */:
                this.data0 = (byte) 68;
                this.data1 = 1;
                this.datatype = (byte) -23;
                break;
            case R.id.tvMediumSpeedIntermittence /* -1609952409 */:
                this.data0 = (byte) 67;
                this.data1 = 1;
                this.datatype = (byte) -23;
                break;
            case R.id.tvWiperOff /* -1609952236 */:
                this.data0 = (byte) 66;
                this.data1 = 0;
                this.datatype = (byte) -23;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        if (getActivity() == null) {
            return;
        }
        WgtVisibility(R.id.llyIntermittence, 8);
        WgtVisibility(R.id.rlyAutomatic, 8);
        WgtVisibility(R.id.imgWiperOff, 8);
        WgtVisibility(R.id.imgWiperOn, 8);
        WgtVisibility(R.id.imgIntermittenceIcon, 8);
        WgtVisibility(R.id.imgLowSpeedIcon, 8);
        WgtVisibility(R.id.imgHighSpeedIcon, 8);
        WgtVisibility(R.id.imgAutoIcon, 8);
        WgtVisibility(R.id.imgMaintenanceIcon, 8);
        WgtSetCheck(R.id.RdBtnWiperMaintenance, m_stBasicInfo.bWiperMaintenance);
        WgtSetSelect(R.id.tvWiperOff, false);
        WgtSetSelect(R.id.tvIntermittence, false);
        WgtSetSelect(R.id.tvLowSpeed, false);
        WgtSetSelect(R.id.tvHighSpeed, false);
        WgtSetSelect(R.id.tvAuto, false);
        if (m_stBasicInfo.iWiperSpeed == 0) {
            WgtVisibility(R.id.imgWiperOff, 0);
            WgtVisibility(R.id.imgWiperOn, 8);
            WgtSetSelect(R.id.tvWiperOff, true);
        } else if (m_stBasicInfo.iWiperSpeed == 1) {
            WgtVisibility(R.id.imgWiperOff, 8);
            WgtVisibility(R.id.imgWiperOn, 0);
            WgtVisibility(R.id.imgIntermittenceIcon, 0);
            WgtVisibility(R.id.llyIntermittence, 0);
            WgtSetSelect(R.id.tvIntermittence, true);
        } else if (m_stBasicInfo.iWiperSpeed == 2) {
            WgtVisibility(R.id.imgWiperOff, 8);
            WgtVisibility(R.id.imgWiperOn, 0);
            WgtVisibility(R.id.imgLowSpeedIcon, 0);
            WgtSetSelect(R.id.tvLowSpeed, true);
        } else if (m_stBasicInfo.iWiperSpeed == 3) {
            WgtVisibility(R.id.imgWiperOff, 8);
            WgtVisibility(R.id.imgWiperOn, 0);
            WgtVisibility(R.id.imgHighSpeedIcon, 0);
            WgtSetSelect(R.id.tvHighSpeed, true);
        } else if (m_stBasicInfo.iWiperSpeed == 4) {
            WgtVisibility(R.id.imgWiperOff, 8);
            WgtVisibility(R.id.imgWiperOn, 0);
            WgtVisibility(R.id.rlyAutomatic, 0);
            WgtVisibility(R.id.imgAutoIcon, 0);
            WgtSetSelect(R.id.tvAuto, true);
        }
        WgtSetSelect(R.id.tvLowSpeedIntermittence, false);
        WgtSetSelect(R.id.tvMediumSpeedIntermittence, false);
        WgtSetSelect(R.id.tvHighSpeedIntermittence, false);
        WgtSetSelect(R.id.tvExtremeSpeedIntermittence, false);
        if (m_stBasicInfo.iIntermittentSpeedOfWiper == 0) {
            WgtSetSelect(R.id.tvLowSpeedIntermittence, true);
        } else if (m_stBasicInfo.iIntermittentSpeedOfWiper == 1) {
            WgtSetSelect(R.id.tvMediumSpeedIntermittence, true);
        } else if (m_stBasicInfo.iIntermittentSpeedOfWiper == 2) {
            WgtSetSelect(R.id.tvHighSpeedIntermittence, true);
        } else if (m_stBasicInfo.iIntermittentSpeedOfWiper == 3) {
            WgtSetSelect(R.id.tvExtremeSpeedIntermittence, true);
        }
        WgtSetSelect(R.id.tvLowAutomatic, false);
        WgtSetSelect(R.id.tvMediumAutomatic, false);
        WgtSetSelect(R.id.tvHighAutomatic, false);
        WgtSetSelect(R.id.tvExtremeAutomatic, false);
        if (m_stBasicInfo.iAutoSensitivityOfWiper == 0) {
            WgtSetSelect(R.id.tvLowAutomatic, true);
        } else if (m_stBasicInfo.iAutoSensitivityOfWiper == 1) {
            WgtSetSelect(R.id.tvMediumAutomatic, true);
        } else if (m_stBasicInfo.iAutoSensitivityOfWiper == 2) {
            WgtSetSelect(R.id.tvHighAutomatic, true);
        } else if (m_stBasicInfo.iAutoSensitivityOfWiper == 3) {
            WgtSetSelect(R.id.tvExtremeAutomatic, true);
        }
        if (this.bpress) {
            WgtVisibility(R.id.imgIntermittenceIcon, 8);
            WgtVisibility(R.id.imgLowSpeedIcon, 8);
            WgtVisibility(R.id.imgHighSpeedIcon, 8);
            WgtVisibility(R.id.imgAutoIcon, 8);
            WgtVisibility(R.id.imgMaintenanceIcon, 0);
            if (m_stBasicInfo.bWiperMaintenance) {
                this.imgMaintenanceIcon.setAlpha(1.0f);
            } else {
                this.imgMaintenanceIcon.setAlpha(0.5f);
            }
        }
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
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setSelected(TextStr);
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
