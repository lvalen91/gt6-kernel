package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.FocusCanbus.FordTaurusCan;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordCarLight extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    public static final String TAG = "FragmentFordCarLight";
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentFordCarLight.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentFordCarLight.this.GetstBasicInfo();
            FragmentFordCarLight.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_ford_taurus_light, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int[] iArr = {R.id.item1, R.id.item2};
        for (int i = 0; i < 2; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        byte[] bArr = {-55, 2, 0, 0};
        int id = view.getId();
        if (id == R.id.item1) {
            m_stBasicInfo.bColor--;
            if (m_stBasicInfo.bColor < 0) {
                m_stBasicInfo.bColor = 0;
            }
            bArr[2] = 1;
            bArr[3] = (byte) m_stBasicInfo.bColor;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item2) {
            return;
        }
        m_stBasicInfo.bLightLevel--;
        if (m_stBasicInfo.bLightLevel < 0) {
            m_stBasicInfo.bLightLevel = 0;
        }
        bArr[2] = 2;
        bArr[3] = (byte) (m_stBasicInfo.bLightLevel * 20);
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-55, 2, 0, 0};
        int id = view.getId();
        if (id == R.id.item1) {
            m_stBasicInfo.bColor++;
            if (m_stBasicInfo.bColor > 6) {
                m_stBasicInfo.bColor = 6;
            }
            bArr[2] = 1;
            bArr[3] = (byte) m_stBasicInfo.bColor;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.item2) {
            return;
        }
        m_stBasicInfo.bLightLevel++;
        if (m_stBasicInfo.bLightLevel > 5) {
            m_stBasicInfo.bLightLevel = 5;
        }
        bArr[2] = 2;
        bArr[3] = (byte) (m_stBasicInfo.bLightLevel * 20);
        SendCmdLstToCanbus(bArr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        CustomCanbusItemView customCanbusItemView;
        if (this.mView == null || getActivity() == null || (customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        customCanbusItemView.setContentText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void OnRefreshCarSetInofo() {
        String string;
        Log.i(TAG, "OnRefreshCarSetInofo: " + m_stBasicInfo.bColor);
        switch (m_stBasicInfo.bColor) {
            case 0:
                string = getString(R.string.lbl_violet);
                break;
            case 1:
                string = getString(R.string.lbl_blue_blue);
                break;
            case 2:
                string = getString(R.string.lbl_green_green);
                break;
            case 3:
                string = getString(R.string.lbl_red_red);
                break;
            case 4:
                string = getString(R.string.lbl_light_blue);
                break;
            case 5:
                string = getString(R.string.lbl_light_red);
                break;
            case 6:
                string = getString(R.string.lbl_light_green);
                break;
            default:
                string = "OFF";
                break;
        }
        WgtSetText(R.id.item1, string);
        WgtSetText(R.id.item2, m_stBasicInfo.bLightLevel != 0 ? m_stBasicInfo.bLightLevel + getString(R.string.lbl_case) : "OFF");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
            m_stBasicInfo = FordTaurusCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = CamryCan.GetstBasicInfo();
        }
    }
}
