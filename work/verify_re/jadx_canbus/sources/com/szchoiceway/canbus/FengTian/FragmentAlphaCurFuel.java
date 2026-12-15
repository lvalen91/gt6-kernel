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
public class FragmentAlphaCurFuel extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentAlphaCurFuel";
    private View mView = null;
    private VerticalSeekBar[] mCurfuelSeekBarLst = new VerticalSeekBar[16];
    private TextView m_ImgpingjunValue = null;
    private TextView m_ImgCurrFuelUnit = null;
    private TextView m_ImgElapsedTime = null;
    private TextView m_ImgxuhangValue = null;
    private TextView m_ImgInstantFuelUnit = null;
    private TextView m_TvAverageFul = null;
    private TextView m_TvTotalDistance = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentAlphaCurFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentAlphaCurFuel.this.GetstBasicInfo();
            FragmentAlphaCurFuel.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 35, (byte) 0);
        sendQToCan((byte) 39, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_alpha_cur_fuel_lz, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        initView(view);
    }

    private void initView(View view) {
        int[] iArr = {R.id.ImgClearCurTrip};
        for (int i = 0; i < 1; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.ImgClearCurTrip) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 10, 0});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = LuZhengAlphaCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int[] iArr = {R.id.ImgSldCurTrip0, R.id.ImgSldCurTrip15, R.id.ImgSldCurTrip14, R.id.ImgSldCurTrip13, R.id.ImgSldCurTrip12, R.id.ImgSldCurTrip11, R.id.ImgSldCurTrip10, R.id.ImgSldCurTrip9, R.id.ImgSldCurTrip8, R.id.ImgSldCurTrip7, R.id.ImgSldCurTrip6, R.id.ImgSldCurTrip5, R.id.ImgSldCurTrip4, R.id.ImgSldCurTrip3, R.id.ImgSldCurTrip2, R.id.ImgSldCurTrip1};
        for (int i = 0; i < 16; i++) {
            this.mCurfuelSeekBarLst[i] = (VerticalSeekBar) this.mView.findViewById(iArr[i]);
            if (m_stBasicInfo.m_iMinFuelarray[i] > 65000) {
                m_stBasicInfo.m_iMinFuelarray[i] = 0;
            }
            if (m_stBasicInfo.m_byMinFuelUnit == 0) {
                VerticalSeekBar[] verticalSeekBarArr = this.mCurfuelSeekBarLst;
                if (verticalSeekBarArr[i] != null) {
                    verticalSeekBarArr[i].setMax(600);
                    this.mCurfuelSeekBarLst[i].setProgress(m_stBasicInfo.m_iMinFuelarray[i]);
                }
            } else {
                VerticalSeekBar[] verticalSeekBarArr2 = this.mCurfuelSeekBarLst;
                if (verticalSeekBarArr2[i] != null) {
                    verticalSeekBarArr2[i].setMax(EventUtils.CARTYPE_Xtrail_OLD);
                    this.mCurfuelSeekBarLst[i].setProgress(m_stBasicInfo.m_iMinFuelarray[i]);
                }
            }
        }
        this.m_ImgpingjunValue = (TextView) this.mView.findViewById(R.id.ImgpingjunValue);
        this.m_ImgCurrFuelUnit = (TextView) this.mView.findViewById(R.id.ImgCurrFuelUnit);
        this.m_ImgElapsedTime = (TextView) this.mView.findViewById(R.id.ImgElapsedTime);
        this.m_ImgxuhangValue = (TextView) this.mView.findViewById(R.id.ImgxuhangValue);
        this.m_ImgInstantFuelUnit = (TextView) this.mView.findViewById(R.id.ImgInstantFuelUnit);
        String str2 = "-- : --";
        String str3 = m_stBasicInfo.m_byUnitType == 0 ? "-- : --" : m_stBasicInfo.m_iAverageSpeed + "";
        if (m_stBasicInfo.m_iAverageSpeed == 65535) {
            str3 = "-- : --";
        }
        TextView textView = this.m_ImgpingjunValue;
        if (textView != null) {
            textView.setText(str3);
        }
        int i2 = m_stBasicInfo.m_byUnitType;
        if (i2 == 0) {
            str3 = "--";
        } else if (i2 == 1) {
            str3 = "MILE";
        } else if (i2 == 2) {
            str3 = "KM";
        }
        TextView textView2 = this.m_ImgCurrFuelUnit;
        if (textView2 != null) {
            textView2.setText(str3);
        }
        if (m_stBasicInfo.m_byUnitType != 0) {
            if (isLunarSetting()) {
                str2 = (m_stBasicInfo.m_iElapsedTime / 60) + "小时" + (m_stBasicInfo.m_iElapsedTime % 60) + "分钟";
            } else {
                str2 = (m_stBasicInfo.m_iElapsedTime / 60) + "Hour" + (m_stBasicInfo.m_iElapsedTime % 60) + "Min";
            }
        }
        TextView textView3 = this.m_ImgElapsedTime;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        int i3 = m_stBasicInfo.m_byUnitType;
        if (i3 == 0) {
            str2 = "--";
        } else if (i3 == 1) {
            str2 = m_stBasicInfo.m_iCrusingRange + "MILE";
        } else if (i3 == 2) {
            str2 = m_stBasicInfo.m_iCrusingRange + "KM";
        }
        String str4 = m_stBasicInfo.m_iCrusingRange != 65535 ? str2 : "--";
        TextView textView4 = this.m_ImgxuhangValue;
        if (textView4 != null) {
            textView4.setText(str4);
        }
        int i4 = m_stBasicInfo.m_byInstantFuelUnit;
        if (i4 == 0) {
            WgtSetText(R.id.tvCurScaleTable1, "60");
            WgtSetText(R.id.tvCurScaleTable2, "40");
            WgtSetText(R.id.tvCurScaleTable3, "20");
            str4 = "MPG";
        } else if (i4 == 1) {
            WgtSetText(R.id.tvCurScaleTable1, "30");
            WgtSetText(R.id.tvCurScaleTable2, "20");
            WgtSetText(R.id.tvCurScaleTable3, "10");
            str4 = "KM/L";
        } else if (i4 == 2) {
            WgtSetText(R.id.tvCurScaleTable1, "30");
            WgtSetText(R.id.tvCurScaleTable2, "20");
            WgtSetText(R.id.tvCurScaleTable3, "10");
            str4 = "L/100KM";
        }
        String str5 = TAG;
        Log.i(str5, "OnRefreshCarSetInofo: " + str4);
        if (this.m_ImgInstantFuelUnit != null) {
            Log.i(str5, "OnRefreshCarSetInofo: m_ImgInstantFuelUnit" + str4);
            this.m_ImgInstantFuelUnit.setText(str4);
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.TvAverageFul);
        this.m_TvAverageFul = textView5;
        if (textView5 != null) {
            int i5 = m_stBasicInfo.m_byAverageFulUnitType;
            if (i5 == 0) {
                str4 = (m_stBasicInfo.m_byAverageFul * 0.1f) + " MPG";
            } else if (i5 == 1) {
                str4 = (m_stBasicInfo.m_byAverageFul * 0.1f) + " KM/L";
            } else if (i5 == 2) {
                str4 = (m_stBasicInfo.m_byAverageFul * 0.1f) + " L/100KM";
            }
            this.m_TvAverageFul.setText(str4);
        }
        this.m_TvTotalDistance = (TextView) this.mView.findViewById(R.id.TvTotalDistance);
        if (m_stBasicInfo.m_byUnitType == 1) {
            str = m_stBasicInfo.iODOMileage + " MILE";
        } else {
            str = m_stBasicInfo.m_byUnitType == 2 ? m_stBasicInfo.iODOMileage + " KM" : "----";
        }
        TextView textView6 = this.m_TvTotalDistance;
        if (textView6 != null) {
            textView6.setText(str);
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
