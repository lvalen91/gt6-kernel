package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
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
public class FragmentHisFuel extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentHisFuel";
    private View mView = null;
    private VerticalSeekBar[] mHisfuelSeekBarLst = new VerticalSeekBar[6];
    private TextView m_ImgHisFuelUnit = null;
    private RelativeLayout mlytCurScaleTableY1 = null;
    private RelativeLayout mlytCurScaleTableY2 = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentHisFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentHisFuel.this.GetstBasicInfo();
            FragmentHisFuel.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if ((this.mCarType == 279 || this.mCarType == 253 || this.mCarType == 75 || this.mCarType == 23 || this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 189 || this.mCarType == 223 || this.mCarType == 231 || this.mCarType == 246 || this.mCarType == 255 || this.mCarType == 285 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 72 || this.mCarType == 24 || this.mCarType == 21 || this.mCarType == 22 || this.mCarType == 243 || this.mCarType == 242) && (this.mUINumber == 108 || this.mUINumber == 127 || this.mUINumber == 126)) {
            if (this.mUINumber == 126) {
                return inflater.inflate(R.layout.fragment_chwy_his_fuel_nav, (ViewGroup) null, false);
            }
            return inflater.inflate(R.layout.fragment_chwy_his_fuel, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_camry_his_fuel, (ViewGroup) null, false);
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
        int[] iArr = {R.id.ImgUpDatehisTrip, R.id.ImgClearhisTrip};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if ((this.mAirSupplierID == 12 && this.mCarType == 42) || this.mCarType == 43) {
            ShowWgt(R.id.LayDistanceInfo, true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.ImgClearhisTrip) {
            if (view instanceof RadioButton) {
                ((RadioButton) view).setChecked(false);
            }
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 9, 0});
        } else {
            if (id != R.id.ImgUpDatehisTrip) {
                return;
            }
            if (view instanceof RadioButton) {
                ((RadioButton) view).setChecked(false);
            }
            SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 8, 0});
        }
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
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int[] iArr = {R.id.ImgSldHisTrip0, R.id.ImgSldHisTrip5, R.id.ImgSldHisTrip4, R.id.ImgSldHisTrip3, R.id.ImgSldHisTrip2, R.id.ImgSldHisTrip1};
        for (int i = 0; i < 6; i++) {
            this.mHisfuelSeekBarLst[i] = (VerticalSeekBar) this.mView.findViewById(iArr[i]);
            if (m_stBasicInfo.m_iHistoryFuelarray[i] > 65000) {
                m_stBasicInfo.m_iHistoryFuelarray[i] = 0;
            }
            if (m_stBasicInfo.m_byHistoryFuelUnit == 0) {
                VerticalSeekBar[] verticalSeekBarArr = this.mHisfuelSeekBarLst;
                if (verticalSeekBarArr[i] != null) {
                    verticalSeekBarArr[i].setMax(600);
                    this.mHisfuelSeekBarLst[i].setProgress(m_stBasicInfo.m_iHistoryFuelarray[i]);
                }
            } else {
                VerticalSeekBar[] verticalSeekBarArr2 = this.mHisfuelSeekBarLst;
                if (verticalSeekBarArr2[i] != null) {
                    verticalSeekBarArr2[i].setMax(EventUtils.CARTYPE_Xtrail_OLD);
                    this.mHisfuelSeekBarLst[i].setProgress(m_stBasicInfo.m_iHistoryFuelarray[i]);
                }
            }
        }
        int i2 = m_stBasicInfo.m_byHistoryFuelUnit;
        if (i2 == 0) {
            WgtSetText(R.id.tvCurScaleTable1, "60");
            WgtSetText(R.id.tvCurScaleTable2, "40");
            WgtSetText(R.id.tvCurScaleTable3, "20");
            str = "MPG";
        } else if (i2 == 1) {
            WgtSetText(R.id.tvCurScaleTable1, "30");
            WgtSetText(R.id.tvCurScaleTable2, "20");
            WgtSetText(R.id.tvCurScaleTable3, "10");
            str = "KM/L";
        } else if (i2 != 2) {
            str = "--:--";
        } else {
            WgtSetText(R.id.tvCurScaleTable1, "30");
            WgtSetText(R.id.tvCurScaleTable2, "20");
            WgtSetText(R.id.tvCurScaleTable3, "10");
            str = "L/100KM";
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.ImgHisFuelUnit);
        this.m_ImgHisFuelUnit = textView;
        if (textView != null) {
            textView.setText(str);
        }
        WgtSetText(R.id.TvTotalDistance, m_stBasicInfo.iTotalMileage_xp + " Km");
        WgtSetText(R.id.TvRechargeMileage, m_stBasicInfo.iRechargeMileage_xp + " Km");
        WgtSetText(R.id.TvMileageA, String.format(Locale.US, "%.1f Km", Double.valueOf(((double) m_stBasicInfo.iMileageA_xp) * 0.1d)));
        WgtSetText(R.id.TvMileageB, String.format(Locale.US, "%.1f Km", Double.valueOf(((double) m_stBasicInfo.iMileageB_xp) * 0.1d)));
        WgtSetText(R.id.TvInstantaneousSpeed, String.format(Locale.US, "%.2f Km/h", Double.valueOf(((double) m_stBasicInfo.iInstantaneousSpeed_xp) * 0.01d)));
        WgtSetText(R.id.TvAverageSpeed, String.format(Locale.US, "%.1f Km", Double.valueOf(((double) m_stBasicInfo.iAverageSpeed_xp) * 0.1d)));
        WgtSetText(R.id.TvEngineSpeed, String.format(Locale.US, "%d RPM", Integer.valueOf(m_stBasicInfo.iEngineSpeed_xp)));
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
}
