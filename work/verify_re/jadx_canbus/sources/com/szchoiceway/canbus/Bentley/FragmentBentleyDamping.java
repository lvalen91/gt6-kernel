package com.szchoiceway.canbus.Bentley;

import android.content.res.Configuration;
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
public class FragmentBentleyDamping extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBentleyDamping";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean mNightMode;
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyDamping.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleyDamping.this.GetstBasicInfo();
            FragmentBentleyDamping.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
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
        sendQToCan((byte) 83);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_bentley_damping, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.btnDampingSub, R.id.btnDampingAdd};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.vwChe);
        if (viewFindViewById2 == null || this.mCarYear != 1) {
            return;
        }
        viewFindViewById2.setBackgroundResource(R.drawable.bentley_che_oulu);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnDampingAdd /* -1609954858 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 97, 1});
                break;
            case R.id.btnDampingSub /* -1609954857 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 97, 0});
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
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getContext() == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.iDamping == 1) {
            string = getString(R.string.lbl_more_comfortable);
            WgtSetBackground(R.id.vwLeft, R.drawable.bentley_jianzhen_1);
            WgtSetBackground(R.id.vwRight, R.drawable.bentley_jianzhen_1);
        } else if (m_stBasicInfo.iDamping == 2) {
            string = getString(R.string.lbl_partial_movement);
            WgtSetBackground(R.id.vwLeft, R.drawable.bentley_jianzhen_2);
            WgtSetBackground(R.id.vwRight, R.drawable.bentley_jianzhen_2);
        } else if (m_stBasicInfo.iDamping == 3) {
            string = getString(R.string.lb_sport);
            WgtSetBackground(R.id.vwLeft, R.drawable.bentley_jianzhen_3);
            WgtSetBackground(R.id.vwRight, R.drawable.bentley_jianzhen_3);
        } else {
            string = getString(R.string.lbl_comfortable);
            WgtSetBackground(R.id.vwLeft, R.drawable.bentley_jianzhen_0);
            WgtSetBackground(R.id.vwRight, R.drawable.bentley_jianzhen_0);
        }
        WgtSetText(R.id.tvDampingStatus, string);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void WgtSetBackground(int iResID, int iDwable) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setBackgroundResource(iDwable);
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

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        String str = TAG;
        Log.d(str, "onConfigurationChanged" + newConfig);
        Log.d(str, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }
}
