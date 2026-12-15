package com.szchoiceway.canbus.RiChan;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXHTuleSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXHTuleSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXHTuleSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXHTuleSet.this.GetstBasicInfo();
            FragmentXHTuleSet.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_set_xinhang, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_SeatSlidek, R.id.BtnNext_SeatSlidek, R.id.BtnPrev_SteeringWheel, R.id.BtnNext_SteeringWheel};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_SeatSlidek /* -1609956977 */:
            case R.id.BtnPrev_SeatSlidek /* -1609956511 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 105, 0});
                break;
            case R.id.BtnNext_SteeringWheel /* -1609956960 */:
            case R.id.BtnPrev_SteeringWheel /* -1609956494 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 104, 0});
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 98, 0});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 99, 0});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 100, 0});
                break;
            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
            case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, -97, 1, 0});
                break;
            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
            case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, -97, 2, 0});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 101, 0});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 97, 0});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 103, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 96, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 102, 0});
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
        m_stBasicInfo = RichanXHCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String str;
        String string5;
        String string6;
        String string7;
        String string8;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bAutoInteriorIllumination) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        if (m_stBasicInfo.bSpeedSensingWiperInterval) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (m_stBasicInfo.bSelectiveDoorUnlock) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (m_stBasicInfo.bIntelligentKeyLockUnlock) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        WgtSetText(R.id.ZhongkongSet4, m_stBasicInfo.iLightSensitivity + "");
        if (m_stBasicInfo.iLightOffdelay == 1) {
            str = "15 S";
        } else if (m_stBasicInfo.iLightOffdelay == 2) {
            str = "30 S";
        } else if (m_stBasicInfo.iLightOffdelay == 3) {
            str = "45 S";
        } else if (m_stBasicInfo.iLightOffdelay == 4) {
            str = "60 S";
        } else if (m_stBasicInfo.iLightOffdelay == 5) {
            str = "90 S";
        } else if (m_stBasicInfo.iLightOffdelay == 6) {
            str = "120 S";
        } else if (m_stBasicInfo.iLightOffdelay == 7) {
            str = "150 S";
        } else {
            str = m_stBasicInfo.iLightOffdelay == 8 ? "180 S" : "0 S";
        }
        WgtSetText(R.id.ZhongkongSet5, str);
        if (m_stBasicInfo.bLeftheadrestshow) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet20, string5);
        if (m_stBasicInfo.bRightheadrestdisplay) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet21, string6);
        if (m_stBasicInfo.bPowerSeatRearSlidingWhenGettingOff) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSeatSlidek, string7);
        if (m_stBasicInfo.bSteeringWheelLiftWhenGettingOff) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSteeringWheel, string8);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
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
}
