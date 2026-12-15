package com.szchoiceway.canbus.Bentley;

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
public class FragmentBentleySet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBentleySet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleySet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleySet.this.GetstBasicInfo();
            FragmentBentleySet.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 64);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_bentley_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8};
        for (int i = 0; i < 18; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                sendCarCmd(107, 1);
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                sendCarCmd(104, !m_stBasicInfo.bWaterDispensing ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                sendCarCmd(105, !m_stBasicInfo.bInternalEnteringAlarm ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                sendCarCmd(106, !m_stBasicInfo.bIllegalCarAlarm ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                sendCarCmd(102, !m_stBasicInfo.bRadarSound ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                sendCarCmd(103, !m_stBasicInfo.bParkingMethod ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                sendCarCmd(4, !m_stBasicInfo.bTempUnit ? 1 : 0);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i = m_stBasicInfo.iTireUnit + 1;
                sendCarCmd(6, i <= 2 ? i : 2);
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                int i2 = m_stBasicInfo.iFuelUnit + 1;
                sendCarCmd(5, i2 <= 2 ? i2 : 2);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                sendCarCmd(107, 0);
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i3 = m_stBasicInfo.iTireUnit - 1;
                sendCarCmd(6, i3 >= 0 ? i3 : 0);
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                int i4 = m_stBasicInfo.iFuelUnit - 1;
                sendCarCmd(5, i4 >= 0 ? i4 : 0);
                break;
        }
    }

    private void sendCarCmd(int cmd, int data) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) data});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String str;
        String str2;
        if (getContext() == null || getActivity() == null) {
            return;
        }
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iAutoTopLightOffdelay + " s");
        if (m_stBasicInfo.bWaterDispensing) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet1, string);
        if (m_stBasicInfo.bInternalEnteringAlarm) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string2);
        if (m_stBasicInfo.bIllegalCarAlarm) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string3);
        if (m_stBasicInfo.bRadarSound) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet4, string4);
        if (m_stBasicInfo.bParkingMethod) {
            string5 = getString(R.string.lbl_parallel_parking);
        } else {
            string5 = getString(R.string.lbl_vertical_parking);
        }
        WgtSetText(R.id.ZhongkongSet5, string5);
        WgtSetText(R.id.ZhongkongSet6, m_stBasicInfo.bTempUnit ? "F" : "C");
        if (m_stBasicInfo.iTireUnit == 1) {
            str = "kpa";
        } else {
            str = m_stBasicInfo.iTireUnit == 2 ? "bar" : "psi";
        }
        WgtSetText(R.id.ZhongkongSet7, str);
        if (m_stBasicInfo.iFuelUnit == 1) {
            str2 = "km/L";
        } else {
            str2 = m_stBasicInfo.iFuelUnit == 2 ? "mpg" : "L/100km";
        }
        WgtSetText(R.id.ZhongkongSet8, str2);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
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
