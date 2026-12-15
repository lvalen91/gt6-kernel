package com.szchoiceway.canbus.FordCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXBSFordSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXBSFordSet";
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentXBSFordSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXBSFordSet.this.GetstBasicInfoInfo();
            FragmentXBSFordSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mhandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentXBSFordSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXBSFordSet.TAG, "Thread run");
                    FragmentXBSFordSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_f450_set_xbs, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_CarAirType, R.id.BtnNext_CarAirType};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.BtnNext_CarAirType) {
            int i = this.m_stBasicInfo.iCarAirTypeInfo + 1;
            if (i > 3) {
                i = 3;
            }
            sendCarSet(i);
            return;
        }
        if (id != R.id.BtnPrev_CarAirType) {
            return;
        }
        int i2 = this.m_stBasicInfo.iCarAirTypeInfo - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        sendCarSet(i2);
    }

    private void sendCarSet(int value) {
        byte[] bArr = {-46, 1, 0};
        bArr[2] = (byte) value;
        SendCmdLstToCanbus(bArr);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentXBSFordSet.this.mhandler.sendMessage(FragmentXBSFordSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        this.m_stBasicInfo = FordF450Can.GetstBasicInfo();
    }

    public void WgtSetText(int iResID, String TextStr) {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        if (getActivity() == null || this.mView == null) {
            return;
        }
        if (this.m_stBasicInfo.iCarAirTypeInfo == 1) {
            str = "13 Auto a/c";
        } else if (this.m_stBasicInfo.iCarAirTypeInfo == 2) {
            str = "16 Manual a/c";
        } else {
            str = this.m_stBasicInfo.iCarAirTypeInfo == 3 ? "16 Auto a/c" : "13 Manual a/c";
        }
        WgtSetText(R.id.TvCarAirType, str);
    }
}
