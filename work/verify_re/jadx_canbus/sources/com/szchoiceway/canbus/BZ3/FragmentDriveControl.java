package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public class FragmentDriveControl extends FragmentCanBase implements View.OnClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentDriveControl.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentDriveControl.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    int data0 = 0;
    int data1 = 0;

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
        sendQToCan((byte) 49);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_drive_control, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        int[] iArr = {R.id.tvECO, R.id.tvNORMAL, R.id.tvSPORT, R.id.tvSNOW, R.id.tvSmall, R.id.tvModerate, R.id.tvLarger, R.id.tvBig, R.id.tvComfortable, R.id.tvSports};
        for (int i = 0; i < 10; i++) {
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
        switch (v.getId()) {
            case R.id.tvBig /* -1609952634 */:
                this.data0 = 33;
                this.data1 = 3;
                this.datatype = (byte) -22;
                break;
            case R.id.tvComfortable /* -1609952615 */:
                this.data0 = 58;
                this.data1 = 0;
                this.datatype = (byte) -19;
                break;
            case R.id.tvECO /* -1609952578 */:
                this.data0 = 3;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tvLarger /* -1609952453 */:
                this.data0 = 33;
                this.data1 = 2;
                this.datatype = (byte) -22;
                break;
            case R.id.tvModerate /* -1609952399 */:
                this.data0 = 33;
                this.data1 = 1;
                this.datatype = (byte) -22;
                break;
            case R.id.tvNORMAL /* -1609952394 */:
                this.data0 = 2;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tvSNOW /* -1609952315 */:
                this.data0 = 4;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tvSPORT /* -1609952314 */:
                this.data0 = 1;
                this.data1 = 1;
                this.datatype = (byte) -21;
                break;
            case R.id.tvSmall /* -1609952303 */:
                this.data0 = 33;
                this.data1 = 0;
                this.datatype = (byte) -22;
                break;
            case R.id.tvSports /* -1609952292 */:
                this.data0 = 58;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
        }
        SendCmdLstToCanbus(new byte[]{this.datatype, 2, (byte) this.data0, (byte) this.data1});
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
        WgtSetSelect(R.id.tvECO, false);
        WgtSetSelect(R.id.tvNORMAL, false);
        WgtSetSelect(R.id.tvSPORT, false);
        WgtSetSelect(R.id.tvSNOW, false);
        WgtVisibility(R.id.imgECO, 8);
        WgtVisibility(R.id.imgNormal, 8);
        WgtVisibility(R.id.imgSport, 8);
        WgtVisibility(R.id.imgSnow, 8);
        if (m_stBasicInfo.bDrivingMode == 0) {
            WgtSetSelect(R.id.tvECO, true);
            WgtVisibility(R.id.imgECO, 0);
        } else if (m_stBasicInfo.bDrivingMode == 1) {
            WgtSetSelect(R.id.tvNORMAL, true);
            WgtVisibility(R.id.imgNormal, 0);
        } else if (m_stBasicInfo.bDrivingMode == 2) {
            WgtSetSelect(R.id.tvSPORT, true);
            WgtVisibility(R.id.imgSport, 0);
        } else if (m_stBasicInfo.bDrivingMode == 3) {
            WgtSetSelect(R.id.tvSNOW, true);
            WgtVisibility(R.id.imgSnow, 0);
        }
        WgtSetSelect(R.id.tvSmall, false);
        WgtSetSelect(R.id.tvModerate, false);
        WgtSetSelect(R.id.tvLarger, false);
        WgtSetSelect(R.id.tvBig, false);
        if (m_stBasicInfo.iEnergyRecoveryIntensity == 0) {
            WgtSetSelect(R.id.tvSmall, true);
        } else if (m_stBasicInfo.iEnergyRecoveryIntensity == 1) {
            WgtSetSelect(R.id.tvModerate, true);
        } else if (m_stBasicInfo.iEnergyRecoveryIntensity == 2) {
            WgtSetSelect(R.id.tvLarger, true);
        } else if (m_stBasicInfo.iEnergyRecoveryIntensity == 3) {
            WgtSetSelect(R.id.tvBig, true);
        }
        WgtSetSelect(R.id.tvComfortable, false);
        WgtSetSelect(R.id.tvSports, false);
        if (m_stBasicInfo.bPowerSteering) {
            WgtSetSelect(R.id.tvSports, true);
        } else {
            WgtSetSelect(R.id.tvComfortable, true);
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

    public void WgtVisibility(int iResID, int TextStr) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(TextStr);
    }
}
