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
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuleFuel extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTuleFuel";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTuleFuel.this.GetstBasicInfo();
            FragmentTuleFuel.this.OnRefreshCarSetInofo();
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
        byte[] bArr = {-112, 2, 107, 0};
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18 || this.mAirSupplierID == 23) {
            bArr = new byte[]{-112, 2, 113, 0};
        }
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        SendCmdLstToCanbus(bArr);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_fuel, (ViewGroup) null, false);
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
        View viewFindViewById = view.findViewById(R.id.reCurfuel);
        if (this.mAirSupplierID == 1 && this.mCarType == 178 && viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) {
            int[] iArr = {R.id.reCurfuel};
            for (int i = 0; i < 1; i++) {
                View viewFindViewById2 = view.findViewById(iArr[i]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            }
        }
        if (this.mAirSupplierID == 23) {
            int[] iArr2 = {R.id.reCurfuel};
            for (int i2 = 0; i2 < 1; i2++) {
                View viewFindViewById3 = view.findViewById(iArr2[i2]);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(0);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 4 || this.mAirSupplierID == 12) {
            m_stBasicInfo = RichanCan.GetstBasicInfo();
            return;
        }
        if (this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) {
            m_stBasicInfo = TDRichanCan.GetstBasicInfo();
        } else if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCRichanCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3 = m_stBasicInfo.distance_unit == 1 ? "mile" : "km";
        WgtSetText(R.id.TvTotalDistance, m_stBasicInfo.iTotalDistance + " " + str3);
        if (m_stBasicInfo.iMileagemay >= 2000) {
            str = "---- " + str3;
        } else {
            str = m_stBasicInfo.iMileagemay + " " + str3;
        }
        WgtSetText(R.id.TvMileagemay, str);
        if (m_stBasicInfo.consumption_unit == 1) {
            str2 = "L/100KM";
        } else {
            str2 = m_stBasicInfo.consumption_unit == 2 ? "MPG" : "km/L";
        }
        WgtSetText(R.id.TvAveragefuel, (m_stBasicInfo.iAveragefuelconsumption == 65535 || m_stBasicInfo.iAveragefuelconsumption == 0) ? "---- " + str2 : String.format("%.1f", Double.valueOf(((double) m_stBasicInfo.iAveragefuelconsumption) / 10.0d)) + " " + str2);
        WgtSetText(R.id.TvCurfuel, m_stBasicInfo.sInstantaneousFuel);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
}
