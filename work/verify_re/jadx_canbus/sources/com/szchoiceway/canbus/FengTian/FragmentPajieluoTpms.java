package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FocusCanbus.FordTaurusCan;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentPajieluoTpms extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentPajieluoTpms";
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentPajieluoTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentPajieluoTpms.this.GetstBasicInfo();
            FragmentPajieluoTpms.this.OnRefreshCarSetInofo();
        }
    };

    private void initView(View view) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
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
        sendQToCan((byte) 96, (byte) 0);
        sendQToCan((byte) 64, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_pajieluo_tpms, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        initView(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202)) {
            m_stBasicInfo = FordTaurusCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = CamryCan.GetstBasicInfo();
        }
    }

    public void OnRefreshCarSetInofo() {
        WgtSetText(R.id.ImgTmpsFLValue, m_stBasicInfo.m_byFLTmpsDataSport);
        WgtSetText(R.id.tvFltemp, getString(R.string.lb_temperature) + " : " + m_stBasicInfo.m_byFLTempDataSport + "℃");
        WgtSetText(R.id.tvFlpower, getString(R.string.lb_battery_power) + " : " + m_stBasicInfo.m_byFLPowerDataSport + getString(R.string.lbl_case));
        WgtSetText(R.id.ImgTmpsFRValue, m_stBasicInfo.m_byFRTmpsDataSport);
        WgtSetText(R.id.tvFRtemp, getString(R.string.lb_temperature) + " : " + m_stBasicInfo.m_byFRTempDataSport + "℃");
        WgtSetText(R.id.tvFRpower, getString(R.string.lb_battery_power) + " : " + m_stBasicInfo.m_byFRPowerDataSport + getString(R.string.lbl_case));
        WgtSetText(R.id.ImgTmpsRLValue, m_stBasicInfo.m_byRLTmpsDataSport);
        WgtSetText(R.id.tvRLtemp, getString(R.string.lb_temperature) + " : " + m_stBasicInfo.m_byRLTempDataSport + "℃");
        WgtSetText(R.id.tvRLpower, getString(R.string.lb_battery_power) + " : " + m_stBasicInfo.m_byRLPowerDataSport + getString(R.string.lbl_case));
        WgtSetText(R.id.ImgTmpsRRValue, m_stBasicInfo.m_byRRTmpsDataSport);
        WgtSetText(R.id.tvRRtemp, getString(R.string.lb_temperature) + " : " + m_stBasicInfo.m_byRRTempDataSport + "℃");
        WgtSetText(R.id.tvRRpower, getString(R.string.lb_battery_power) + " : " + m_stBasicInfo.m_byRRPowerDataSport + getString(R.string.lbl_case));
        WgtSetText(R.id.ImgTmpsSpareValue, m_stBasicInfo.m_bySpareTmpsDataSport);
        WgtSetText(R.id.tvSparetemp, getString(R.string.lb_temperature) + " : " + m_stBasicInfo.m_bySpareTempDataSport + "℃");
        WgtSetText(R.id.tvSparepower, getString(R.string.lb_battery_power) + " : " + m_stBasicInfo.m_bySparePowerDataSport + getString(R.string.lbl_case));
        WgtSetText(R.id.ImgCellVoltage, " : " + m_stBasicInfo.m_byCellVoltageDataSport + "V");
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        if (languageEnv != null) {
            return languageEnv.trim().equals("zh-CN") || languageEnv.trim().equals("zh-TW");
        }
        return false;
    }

    private String getLanguageEnv() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                return "zh-CN";
            }
            return "tw".equals(lowerCase) ? "zh-TW" : language;
        }
        if (!"pt".equals(language)) {
            return language;
        }
        if ("br".equals(lowerCase)) {
            return "pt-BR";
        }
        return "pt".equals(lowerCase) ? "pt-PT" : language;
    }
}
