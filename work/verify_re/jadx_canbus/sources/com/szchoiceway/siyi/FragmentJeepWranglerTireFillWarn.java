package com.szchoiceway.siyi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepWranglerTireFillWarn extends FragmentJeep implements View.OnClickListener {
    private static String TAG = "FragmentJeepWranglerTireFillWarn";
    private View mMainView;
    private SysModule mModule = new SysModule();
    private View mLayoutTireFillWarn1 = null;
    private View mLayoutTireFillWarn2 = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepWranglerTireFillWarn.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepWranglerTireFillWarn.this.OnRefreshXPCarSetInofo();
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_tire_fill_warn_wrangler_xp, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.btnPresets, R.id.btnApplySave, R.id.btnFrontPresetsSub, R.id.btnFrontPresetsAdd, R.id.btnRearPresetsSub, R.id.btnRearPresetsAdd};
        for (int i = 0; i < 6; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mLayoutTireFillWarn1 = view.findViewById(R.id.vwLayoutTireFillWarn1);
        this.mLayoutTireFillWarn2 = view.findViewById(R.id.vwLayoutTireFillWarn2);
        View view2 = this.mLayoutTireFillWarn1;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.mLayoutTireFillWarn2;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class SysModule extends BroadcastReceiver {
        SysModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepWranglerTireFillWarn.this.mHandler.sendMessage(FragmentJeepWranglerTireFillWarn.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        String str;
        String str2;
        if (this.mMainView == null || getActivity() == null) {
            return;
        }
        int i = m_stBasicInfo.iFrontWheelInflationRemind;
        if (m_stBasicInfo.iTireFillAssistPressureUnit == 1) {
            str = String.format(Locale.CHINA, "%d kPa", Integer.valueOf(i));
        } else if (m_stBasicInfo.iTireFillAssistPressureUnit == 2) {
            str = String.format(Locale.CHINA, "%.1f bar", Double.valueOf(((double) i) * 0.1d));
        } else {
            str = String.format(Locale.CHINA, "%d psi", Integer.valueOf(i));
        }
        WgtSetText(R.id.tvFrontTirepres, str);
        WgtSetText(R.id.tvFrontTirepresPresets, str);
        int i2 = m_stBasicInfo.iRearWheelInflationRemind;
        if (m_stBasicInfo.iTireFillAssistPressureUnit == 1) {
            str2 = String.format(Locale.CHINA, "%d kPa", Integer.valueOf(i2));
        } else if (m_stBasicInfo.iTireFillAssistPressureUnit == 2) {
            str2 = String.format(Locale.CHINA, "%.1f bar", Double.valueOf(((double) i2) * 0.1d));
        } else {
            str2 = String.format(Locale.CHINA, "%d psi", Integer.valueOf(i2));
        }
        WgtSetText(R.id.tvRearTirepres, str2);
        WgtSetText(R.id.tvRearTirepresPresets, str2);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mMainView == null || getActivity() == null || (textView = (TextView) this.mMainView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        switch (v.getId()) {
            case R.id.btnApplySave /* -1609955039 */:
                View view = this.mLayoutTireFillWarn1;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.mLayoutTireFillWarn2;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                bArr = null;
                break;
            case R.id.btnFrontPresetsAdd /* -1609954803 */:
                bArr = new byte[]{-58, 2, -104, 1};
                break;
            case R.id.btnFrontPresetsSub /* -1609954802 */:
                bArr = new byte[]{-58, 2, -104, 2};
                break;
            case R.id.btnPresets /* -1609954621 */:
                View view3 = this.mLayoutTireFillWarn1;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.mLayoutTireFillWarn2;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                bArr = null;
                break;
            case R.id.btnRearPresetsAdd /* -1609954517 */:
                bArr = new byte[]{-58, 2, -104, 3};
                break;
            case R.id.btnRearPresetsSub /* -1609954516 */:
                bArr = new byte[]{-58, 2, -104, 4};
                break;
            default:
                bArr = null;
                break;
        }
        if (bArr != null) {
            SendCmdLstToCanbus(bArr);
        }
    }
}
