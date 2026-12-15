package com.szchoiceway.canbus.NeZha;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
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
public class FragmentChargeSet extends FragmentCanBase implements View.OnClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private ProgressBar proBattery;
    private TextView tvQuantity;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.NeZha.FragmentChargeSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentChargeSet.this.OnRefreshCarSetInofo();
        }
    };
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
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_charge_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvQuantity = (TextView) view.findViewById(R.id.tvQuantity);
        this.proBattery = (ProgressBar) view.findViewById(R.id.proBattery);
        int[] iArr = {R.id.tvChargeStart, R.id.tvChargeOver, R.id.tvChargeGunStart, R.id.tvChargeGunOver};
        for (int i = 0; i < 4; i++) {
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
            case R.id.tvChargeGunOver /* -1609952621 */:
                this.data0 = 5;
                this.data1 = 0;
                break;
            case R.id.tvChargeGunStart /* -1609952620 */:
                this.data0 = 5;
                this.data1 = 1;
                break;
            case R.id.tvChargeOver /* -1609952619 */:
                this.data0 = 4;
                this.data1 = 0;
                break;
            case R.id.tvChargeStart /* -1609952617 */:
                this.data0 = 4;
                this.data1 = 1;
                break;
        }
        SendCmdLstToCanbus(new byte[]{-20, 2, (byte) this.data0, (byte) this.data1});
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
        WgtSetSelect(R.id.tvChargeStart, m_stBasicInfo.bChargingState);
        WgtSetSelect(R.id.tvChargeOver, !m_stBasicInfo.bChargingState);
        WgtSetSelect(R.id.tvChargeGunStart, m_stBasicInfo.bChargingGun);
        WgtSetSelect(R.id.tvChargeGunOver, !m_stBasicInfo.bChargingGun);
        TextView textView = this.tvQuantity;
        if (textView != null) {
            textView.setText(m_stBasicInfo.bBattery + "");
        }
        ProgressBar progressBar = this.proBattery;
        if (progressBar != null) {
            progressBar.setProgress(m_stBasicInfo.bBattery);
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
}
