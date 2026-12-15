package com.szchoiceway.canbus.M650;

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
import com.szchoiceway.view.BatVerticalBar;

/* JADX INFO: loaded from: classes.dex */
public class FragmentEscaladeHybridXBS extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentEscaladeHybridXBS";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    BatVerticalBar mBatVBar = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.M650.FragmentEscaladeHybridXBS.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentEscaladeHybridXBS.this.GetstBasicInfoInfo();
            FragmentEscaladeHybridXBS.this.OnRefreshCarSetInofo();
        }
    };

    private void bindViewListern(View view) {
        if (view == null) {
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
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
        Log.i(TAG, "onResume()");
        super.onResume();
        sendQToCan((byte) 54, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-109, 2, 54, 0};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_escalade_hybrid_kw, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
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
                FragmentEscaladeHybridXBS.this.mhandler.sendMessage(FragmentEscaladeHybridXBS.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = M650CUSPCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        ShowWgt(R.id.vwFadongjiToMada, false);
        ShowWgt(R.id.LayFadongjiToChelun, false);
        ShowWgt(R.id.vwMadaToDianchi, false);
        ShowWgt(R.id.layChelunQuMada, false);
        ShowWgt(R.id.vwDianchiToMada, false);
        ShowWgt(R.id.layMadaToChelun, false);
        ShowWgt(R.id.layHouMadaToDianchi, false);
        ShowWgt(R.id.layHouDianchiToMada, false);
        ShowWgt(R.id.layHouMadaToChelun, false);
        Log.i(TAG, "OnRefreshCarSetInofo: " + m_stBasicInfo.iHybridStatus);
        if (m_stBasicInfo.iHybridStatus == 1) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_flameout_stop));
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 2) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_automatic_stop));
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 3) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_engine_idle_speed));
            showFadongjiDaisu();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 4) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_battery_charging));
            showDianchiChongdian();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 5) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_battery_powered));
            showDianchiDongli();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 6) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_engine_power));
            showFadongjiGonglv();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 7) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_battery_charging));
            showDianchiChongDian();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 8) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lb_hybird));
            showHunheDongliSiQu();
            return;
        }
        if (m_stBasicInfo.iHybridStatus == 9) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lb_hybird));
            showHunheDongliLiangQu();
        } else if (m_stBasicInfo.iHybridStatus == 10) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_engine_power));
            showFadongjiGonglvLiangqu();
        } else if (m_stBasicInfo.iHybridStatus == 11) {
            WgtSetText(R.id.tvHybridStatus, getString(R.string.lbl_battery_powered));
            showDianchiDongliLiangqu();
        }
    }

    public void SetPicID(int iResID, int iPicID) {
        ImageView imageView;
        if (this.mView == null || getActivity() == null || (imageView = (ImageView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        imageView.setBackgroundResource(iPicID);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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

    public void showFadongjiDaisu() {
        ShowWgt(R.id.vwFadongjiToMada, true);
        ShowWgt(R.id.vwMadaToDianchi, true);
    }

    public void showDianchiChongdian() {
        ShowWgt(R.id.layChelunQuMada, true);
        ShowWgt(R.id.layHouMadaToDianchi, true);
        ShowWgt(R.id.vwMadaToDianchi, true);
    }

    public void showDianchiDongli() {
        ShowWgt(R.id.vwDianchiToMada, true);
        ShowWgt(R.id.layMadaToChelun, true);
        ShowWgt(R.id.layHouDianchiToMada, true);
    }

    public void showFadongjiGonglv() {
        ShowWgt(R.id.layMadaToChelun, true);
        ShowWgt(R.id.layHouMadaToChelun, true);
    }

    public void showDianchiChongDian() {
        ShowWgt(R.id.layChelunQuMada, true);
        ShowWgt(R.id.layHouMadaToDianchi, true);
        ShowWgt(R.id.vwMadaToDianchi, true);
    }

    public void showHunheDongliSiQu() {
        ShowWgt(R.id.layMadaToChelun, true);
        ShowWgt(R.id.layHouMadaToChelun, true);
        ShowWgt(R.id.vwDianchiToMada, true);
    }

    public void showHunheDongliLiangQu() {
        ShowWgt(R.id.layMadaToChelun, true);
        ShowWgt(R.id.vwDianchiToMada, true);
    }

    public void showFadongjiGonglvLiangqu() {
        ShowWgt(R.id.layMadaToChelun, true);
    }

    public void showDianchiDongliLiangqu() {
        ShowWgt(R.id.vwDianchiToMada, true);
        ShowWgt(R.id.layMadaToChelun, true);
    }
}
