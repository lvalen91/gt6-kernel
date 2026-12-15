package com.szchoiceway.canbus.BENZ;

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
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverWadeSense extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLandRoverWadeSense";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private DayNightImageButton btnIcon1;
    private DayNightImageButton btnIcon2;
    private DayNightImageButton btnIcon3;
    private DayNightImageButton btnIcon3_2;
    private DayNightImageButton btnIcon4;
    private DayNightImageButton btnIcon5;
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    private boolean mInitVar = false;
    private boolean isRefresh = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverWadeSense.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 0) {
                if (i == 4096 && FragmentLandRoverWadeSense.this.isRefresh) {
                    FragmentLandRoverWadeSense.this.GetstBasicInfo();
                    FragmentLandRoverWadeSense.this.OnRefreshCarSetInofo();
                    return;
                }
                return;
            }
            FragmentLandRoverWadeSense.this.isRefresh = true;
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverWadeSense.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLandRoverWadeSense.TAG, "Thread run");
                    FragmentLandRoverWadeSense.this.registerReceiver();
                    FragmentLandRoverWadeSense.this.sendQToCan((byte) 82);
                    FragmentLandRoverWadeSense.this.mhandler.removeMessages(0);
                    FragmentLandRoverWadeSense.this.mhandler.sendEmptyMessageDelayed(0, 1000L);
                    FragmentLandRoverWadeSense.this.mhandler.removeMessages(4096);
                    FragmentLandRoverWadeSense.this.mhandler.sendEmptyMessageDelayed(4096, 2000L);
                }
            }).start();
            this.mInitVar = false;
        } else {
            this.mhandler.removeMessages(4096);
            this.mhandler.sendEmptyMessageDelayed(4096, 0L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_wadesense_td, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        this.btnIcon3 = (DayNightImageButton) view.findViewById(R.id.btnIcon3);
        this.btnIcon3_2 = (DayNightImageButton) view.findViewById(R.id.btnIcon3_2);
        this.btnIcon2 = (DayNightImageButton) view.findViewById(R.id.btnIcon2);
        this.btnIcon4 = (DayNightImageButton) view.findViewById(R.id.btnIcon4);
        this.btnIcon5 = (DayNightImageButton) view.findViewById(R.id.btnIcon5);
        this.btnIcon1 = (DayNightImageButton) view.findViewById(R.id.btnIcon1);
        ImageView imageView = (ImageView) view.findViewById(R.id.vwChe);
        if (imageView != null) {
            if (this.mCarYear <= 3) {
                imageView.setImageResource(R.drawable.chwy_ui4_wadesense_che);
            } else {
                imageView.setImageResource(R.drawable.chwy_ui4_wadesense_che_yundong);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentLandRoverWadeSense.this.mhandler.sendMessage(FragmentLandRoverWadeSense.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null || this.btnIcon3 == null || this.btnIcon3_2 == null) {
            return;
        }
        if (m_stBasicInfo.iLow_High_Gear == 0) {
            this.btnIcon3.setVisibility(8);
            this.btnIcon3_2.setVisibility(8);
        } else if (m_stBasicInfo.iLow_High_Gear == 2) {
            this.btnIcon3.setVisibility(0);
            this.btnIcon3_2.setVisibility(8);
        } else if (m_stBasicInfo.iLow_High_Gear == 1) {
            this.btnIcon3.setVisibility(8);
            this.btnIcon3_2.setVisibility(0);
        }
        int i = m_stBasicInfo.iAirSuspensionMode;
        DayNightImageButton dayNightImageButton = this.btnIcon1;
        if (dayNightImageButton == null || this.btnIcon2 == null || this.btnIcon4 == null || this.btnIcon5 == null) {
            return;
        }
        if (i == 0) {
            dayNightImageButton.onBtnSelect(true);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 1) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(true);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 2) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(true);
            this.btnIcon5.onBtnSelect(false);
            return;
        }
        if (i == 3) {
            dayNightImageButton.onBtnSelect(false);
            this.btnIcon2.onBtnSelect(false);
            this.btnIcon4.onBtnSelect(false);
            this.btnIcon5.onBtnSelect(true);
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

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }
}
