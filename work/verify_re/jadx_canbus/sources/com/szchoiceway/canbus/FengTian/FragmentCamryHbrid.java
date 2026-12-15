package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCamryHbrid extends FragmentCanBase {
    public static final String TAG = "FragmentCamryHbrid";
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentCamryHbrid.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCamryHbrid.this.GetstBasicInfo();
            FragmentCamryHbrid.this.OnRefreshCarSetInofo();
        }
    };

    private void initView(View view) {
        if (view == null) {
        }
    }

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
        sendQToCan((byte) 37, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_camry_hbrid, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        initView(view);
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

    public void OnRefreshCarSetInofo() {
        ImageView imageView;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        ShowWgt(R.id.vwMadaToDianchi, m_stBasicInfo.bDevicebattery);
        ShowWgt(R.id.layMadaToChelun, m_stBasicInfo.bDevicewheel);
        ShowWgt(R.id.vwFadongjiToMada, m_stBasicInfo.bEnginemotor);
        ShowWgt(R.id.LayFadongjiToChelun, m_stBasicInfo.bEnginewheels);
        ShowWgt(R.id.vwDianchiToMada, m_stBasicInfo.bBatterymotor);
        ShowWgt(R.id.layChelunQuMada, m_stBasicInfo.bWheelmotor);
        if (m_stBasicInfo.byFunbattery >= 9 || (imageView = (ImageView) this.mView.findViewById(R.id.vwDianchi)) == null) {
            return;
        }
        imageView.setImageLevel(m_stBasicInfo.byFunbattery);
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
