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
public class FragmentCurFuel extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentCurFuel";
    private View mView = null;
    private VerticalSeekBar[] mCurfuelSeekBarLst = new VerticalSeekBar[16];
    private TextView m_ImgpingjunValue = null;
    private TextView m_ImgCurrFuelUnit = null;
    private TextView m_ImgElapsedTime = null;
    private TextView m_ImgxuhangValue = null;
    private TextView m_ImgInstantFuelUnit = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentCurFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCurFuel.this.GetstBasicInfo();
            FragmentCurFuel.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 33, (byte) 0);
        sendQToCan((byte) 34, (byte) 0);
        sendQToCan((byte) 35, (byte) 0);
        sendQToCan((byte) 39, (byte) 0);
        sendQToCan((byte) 112, (byte) 0);
        sendQToCan((byte) 53, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.e(TAG, "mCarType=" + this.mCarType);
        if ((this.mCarType == 241 || this.mCarType == 249 || this.mCarType == 252 || this.mCarType == 240 || this.mCarType == 269 || this.mCarType == 272 || this.mCarType == 279) && this.mUINumber != 108) {
            this.mView = inflater.inflate(R.layout.fragment_camry_cur_fuel_cruiser100, (ViewGroup) null, false);
        } else if (this.mAirSupplierID == 8 && (this.mCarType == 127 || this.mCarType == 126)) {
            this.mView = inflater.inflate(R.layout.fragment_pajieluo_cur_fuel, (ViewGroup) null, false);
        } else if ((this.mCarType == 279 || this.mCarType == 253 || this.mCarType == 75 || this.mCarType == 23 || this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 189 || this.mCarType == 223 || this.mCarType == 231 || this.mCarType == 246 || this.mCarType == 255 || this.mCarType == 285 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 72 || this.mCarType == 24 || this.mCarType == 21 || this.mCarType == 22 || this.mCarType == 243 || this.mCarType == 242) && (this.mUINumber == 108 || this.mUINumber == 127 || this.mUINumber == 126)) {
            if (this.mUINumber == 127) {
                this.mView = inflater.inflate(R.layout.fragment_chwy_cur_fuel_1600x720, (ViewGroup) null, false);
            } else if (this.mUINumber == 126) {
                this.mView = inflater.inflate(R.layout.fragment_chwy_cur_fuel_nav, (ViewGroup) null, false);
            } else {
                this.mView = inflater.inflate(R.layout.fragment_chwy_cur_fuel, (ViewGroup) null, false);
            }
        } else {
            this.mView = inflater.inflate(R.layout.fragment_camry_cur_fuel, (ViewGroup) null, false);
        }
        return this.mView;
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
        if (this.mAirSupplierID == 12) {
            if (this.mLogoType == 136 || this.mLogoType == 137 || this.mLogoType == 138 || this.mLogoType == 182 || this.mLogoType == 183) {
                m_stBasicInfo = CamryCan.GetstBasicInfo();
                return;
            } else {
                m_stBasicInfo = CamryXPCan.GetstBasicInfo();
                return;
            }
        }
        m_stBasicInfo = CamryCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        TextView textView;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int[] iArr = {R.id.ImgSldCurTrip0, R.id.ImgSldCurTrip15, R.id.ImgSldCurTrip14, R.id.ImgSldCurTrip13, R.id.ImgSldCurTrip12, R.id.ImgSldCurTrip11, R.id.ImgSldCurTrip10, R.id.ImgSldCurTrip9, R.id.ImgSldCurTrip8, R.id.ImgSldCurTrip7, R.id.ImgSldCurTrip6, R.id.ImgSldCurTrip5, R.id.ImgSldCurTrip4, R.id.ImgSldCurTrip3, R.id.ImgSldCurTrip2, R.id.ImgSldCurTrip1};
        for (int i = 0; i < 16; i++) {
            this.mCurfuelSeekBarLst[i] = (VerticalSeekBar) this.mView.findViewById(iArr[i]);
            Log.i(TAG, "OnRefreshCarSetInofo m_stBasicInfo.m_iMinFuelarray[0]: " + m_stBasicInfo.m_iMinFuelarray[0]);
            if (m_stBasicInfo.m_iMinFuelarray[i] > 65000) {
                m_stBasicInfo.m_iMinFuelarray[i] = 0;
            }
            if (m_stBasicInfo.m_byInstantFuelUnit == 0) {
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
        String str3 = "-- : --";
        if (m_stBasicInfo.m_byUnitType == 0) {
            str2 = "-- : -- ";
            str = "-- : --";
        } else {
            str = (m_stBasicInfo.m_iAverageSpeed / 10) + "." + (m_stBasicInfo.m_iAverageSpeed % 10);
            str2 = (m_stBasicInfo.m_iAverageSpeed / 10) + "." + (m_stBasicInfo.m_iAverageSpeed % 10);
        }
        TextView textView2 = this.m_ImgpingjunValue;
        if (textView2 != null) {
            textView2.setText(str);
        }
        int i2 = m_stBasicInfo.m_byUnitType;
        String str4 = "--";
        if (i2 == 0) {
            str2 = str2 + "--";
            str = "--";
        } else if (i2 == 1) {
            str2 = str2 + "MILE";
            str = "MILE";
        } else if (i2 == 2) {
            str2 = str2 + "KM";
            str = "KM";
        }
        if (getToyotaCarType() && this.mUINumber == 108 && (textView = this.m_ImgpingjunValue) != null) {
            textView.setText(str2);
        }
        TextView textView3 = this.m_ImgCurrFuelUnit;
        if (textView3 != null) {
            textView3.setText(str);
        }
        if (m_stBasicInfo.m_byUnitType != 0) {
            if (isLunarSetting()) {
                str3 = (m_stBasicInfo.m_iElapsedTime / 60) + "小时" + (m_stBasicInfo.m_iElapsedTime % 60) + "分钟";
            } else {
                str3 = (m_stBasicInfo.m_iElapsedTime / 60) + "Hour" + (m_stBasicInfo.m_iElapsedTime % 60) + "Min";
            }
        }
        TextView textView4 = this.m_ImgElapsedTime;
        if (textView4 != null) {
            textView4.setText(str3);
        }
        int i3 = m_stBasicInfo.m_byUnitType;
        if (i3 != 0) {
            if (i3 == 1) {
                str4 = m_stBasicInfo.m_iCrusingRange + "MILE";
            } else {
                str4 = i3 != 2 ? str3 : m_stBasicInfo.m_iCrusingRange + "KM";
            }
        }
        TextView textView5 = this.m_ImgxuhangValue;
        if (textView5 != null) {
            textView5.setText(str4);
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
        if (this.mAirSupplierID == 8 && this.mCarType == 127) {
            TextView textView6 = (TextView) this.mView.findViewById(R.id.ImgshunshiValue);
            String str6 = String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.m_iInstantfuel) * 0.1d));
            if (textView6 != null) {
                textView6.setText(str6);
                return;
            }
            return;
        }
        if (this.mCarType == 240 || this.mCarType == 249 || this.mCarType == 252 || this.mCarType == 241 || this.mCarType == 269 || this.mCarType == 272 || this.mCarType == 279) {
            WgtSetText(R.id.tvInstantaneousFuel, m_stBasicInfo.strInstantaneousFuelConsumption);
            WgtSetText(R.id.tvAverageFuel, m_stBasicInfo.strAverageFuelConsumptionAfterRefuelingk);
            WgtSetText(R.id.tvContinuousMileage, m_stBasicInfo.strContinuousMileage);
            WgtSetText(R.id.tvMile, m_stBasicInfo.strDrivenDistance);
            WgtSetText(R.id.tvAverageSpeed, m_stBasicInfo.strAverageSpeed);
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
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (this.mCustomerType == 13 && this.mUINumber == 126) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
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
