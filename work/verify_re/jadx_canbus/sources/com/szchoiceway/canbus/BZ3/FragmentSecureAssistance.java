package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
public class FragmentSecureAssistance extends FragmentCanBase implements View.OnTouchListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentSecureAssistance.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSecureAssistance.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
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
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_secure_assistance, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        int[] iArr = {R.id.RdBtnPCS, R.id.tvNormalSecure, R.id.tvModerateSecure, R.id.tvIntelligence, R.id.RdBtnEmergencyLaneAssistance, R.id.RdBtnAutoEmergencyBraking};
        for (int i = 0; i < 6; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                int id = v.getId();
                if (id == R.id.RdBtnAutoEmergencyBraking) {
                    this.send = true;
                    this.data0 = (byte) 73;
                    this.data1 = 0;
                    this.datatype = (byte) -19;
                } else if (id == R.id.RdBtnEmergencyLaneAssistance) {
                    this.send = true;
                    this.data0 = (byte) 72;
                    this.data1 = 0;
                    this.datatype = (byte) -19;
                } else if (id == R.id.RdBtnPCS) {
                    this.send = true;
                    this.data0 = (byte) 70;
                    this.data1 = 0;
                    this.datatype = (byte) -19;
                }
                if (this.send) {
                    SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
                }
            }
            return false;
        }
        this.send = true;
        switch (v.getId()) {
            case R.id.RdBtnAutoEmergencyBraking /* -1609955989 */:
                this.data0 = (byte) 73;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnEmergencyLaneAssistance /* -1609955978 */:
                this.data0 = (byte) 72;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnPCS /* -1609955969 */:
                this.data0 = (byte) 70;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvIntelligence /* -1609952504 */:
                this.send = false;
                this.data0 = (byte) 71;
                this.data1 = 2;
                this.datatype = (byte) -19;
                break;
            case R.id.tvModerateSecure /* -1609952398 */:
                this.send = false;
                this.data0 = (byte) 71;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvNormalSecure /* -1609952391 */:
                this.send = false;
                this.data0 = (byte) 71;
                this.data1 = 0;
                this.datatype = (byte) -19;
                break;
        }
        SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
        return true;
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
        WgtSetCheck(R.id.RdBtnPCS, m_stBasicInfo.bPCSPredictiveCollisionWarning);
        WgtSetSelect(R.id.tvNormalSecure, false);
        WgtSetSelect(R.id.tvModerateSecure, false);
        WgtSetSelect(R.id.tvIntelligence, false);
        if (m_stBasicInfo.iPCSPredictiveCollisionSystemSensitivity == 0) {
            WgtSetSelect(R.id.tvNormalSecure, true);
        } else if (m_stBasicInfo.iPCSPredictiveCollisionSystemSensitivity == 1) {
            WgtSetSelect(R.id.tvModerateSecure, true);
        } else if (m_stBasicInfo.iPCSPredictiveCollisionSystemSensitivity == 2) {
            WgtSetSelect(R.id.tvIntelligence, true);
        }
        WgtSetCheck(R.id.RdBtnEmergencyLaneAssistance, m_stBasicInfo.bLDAEmergencyLaneAssistance);
        WgtSetCheck(R.id.RdBtnAutoEmergencyBraking, m_stBasicInfo.bPCSAutoEmergencyBraking);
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

    public void WgtVisibility(int iResID, int TextStr) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(TextStr);
    }
}
