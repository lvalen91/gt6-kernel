package com.szchoiceway.canbus.Bentley;

import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBentleyGrade extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBentleyGrade";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean mNightMode;
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyGrade.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleyGrade.this.GetstBasicInfo();
            FragmentBentleyGrade.this.OnRefreshCarSetInofo();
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
        return inflater.inflate(R.layout.fragment_bentley_grade, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnNormal, R.id.btnHighGrade};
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
        int id = view.getId();
        if (id == R.id.btnHighGrade) {
            SendCmdLstToCanbus(new byte[]{-58, 2, 96, 1});
        } else {
            if (id != R.id.btnNormal) {
                return;
            }
            SendCmdLstToCanbus(new byte[]{-58, 2, 96, 0});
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
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getContext() == null || getActivity() == null) {
            return;
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.tvNormal);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHighGrade);
        if (m_stBasicInfo.iCarGrade == 1) {
            WgtSetShowHide(R.id.vwGrade, false);
            WgtSetShowHide(R.id.vwHighGrade, true);
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#FF3FA7FE"));
            }
            if (this.mNightMode) {
                if (textView != null) {
                    textView.setTextColor(-1);
                    return;
                }
                return;
            } else {
                if (textView != null) {
                    textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    return;
                }
                return;
            }
        }
        WgtSetShowHide(R.id.vwGrade, true);
        WgtSetShowHide(R.id.vwHighGrade, false);
        if (textView != null) {
            textView.setTextColor(Color.parseColor("#FF3FA7FE"));
        }
        if (this.mNightMode) {
            if (textView2 != null) {
                textView2.setTextColor(-1);
            }
        } else if (textView2 != null) {
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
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
