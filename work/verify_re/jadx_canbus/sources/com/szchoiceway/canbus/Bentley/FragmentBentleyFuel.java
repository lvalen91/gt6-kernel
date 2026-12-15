package com.szchoiceway.canbus.Bentley;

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
public class FragmentBentleyFuel extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBentleyFuel";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyFuel.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleyFuel.this.GetstBasicInfo();
            FragmentBentleyFuel.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 82);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_bentley_fuel, (ViewGroup) null, false);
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
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getContext() == null || getActivity() == null) {
            return;
        }
        int i = (m_stBasicInfo.iMileagemay >> 14) & 3;
        int i2 = m_stBasicInfo.iMileagemay & 16383;
        String str10 = "--";
        if (i2 == 16383) {
            str = "--";
        } else if (i == 1) {
            str = i2 + " mile";
        } else {
            str = i2 + " km";
        }
        WgtSetText(R.id.TvMileagemay, str);
        int i3 = (m_stBasicInfo.iTotalDistance >> 30) & 3;
        int i4 = m_stBasicInfo.iTotalDistance & 1073741823;
        if (i4 == 1073741823) {
            str2 = "--";
        } else if (i3 == 1) {
            str2 = i4 + " mile";
        } else {
            str2 = i4 + " km";
        }
        WgtSetText(R.id.TvTotalDistance, str2);
        WgtSetText(R.id.TvVoltage, String.format(Locale.US, "%.1f V", Double.valueOf(((double) m_stBasicInfo.iBatteryvoltage) * 0.1d)));
        int i5 = (m_stBasicInfo.iLong_term_Long_mileage >> 14) & 3;
        int i6 = m_stBasicInfo.iLong_term_Long_mileage & 16383;
        if (i6 == 16383) {
            str3 = "--";
        } else if (i5 == 1) {
            str3 = i6 + " mile";
        } else {
            str3 = i6 + " km";
        }
        WgtSetText(R.id.TvLongTermDistance, str3);
        int i7 = (m_stBasicInfo.iLong_term_Fuel_Info >> 14) & 3;
        int i8 = m_stBasicInfo.iLong_term_Fuel_Info & 16383;
        if (i8 == 16383) {
            str4 = " mile";
            str5 = "--";
        } else if (i7 == 1) {
            str4 = " mile";
            str5 = String.format(Locale.US, "%.1f km/l", Double.valueOf(((double) i8) * 0.1d));
        } else {
            str4 = " mile";
            if (i7 == 2) {
                str5 = String.format(Locale.US, "%.1f mpg/l", Double.valueOf(((double) i8) * 0.1d));
            } else {
                str5 = String.format(Locale.US, "%.1f l/100km", Double.valueOf(((double) i8) * 0.1d));
            }
        }
        WgtSetText(R.id.TvLongTermFuelInfo, str5);
        int i9 = (m_stBasicInfo.iLong_term_Average_Speed >> 14) & 3;
        int i10 = m_stBasicInfo.iLong_term_Average_Speed & 16383;
        if (i10 == 16383) {
            str6 = "--";
        } else if (i9 == 1) {
            str6 = i10 + " mph";
        } else {
            str6 = i10 + " km/h";
        }
        WgtSetText(R.id.TvLongTermAveragespeed, str6);
        int i11 = (m_stBasicInfo.iFrom_Start_Mileage >> 14) & 3;
        int i12 = m_stBasicInfo.iFrom_Start_Mileage & 16383;
        if (i12 == 16383) {
            str7 = "--";
        } else if (i11 == 1) {
            str7 = i12 + str4;
        } else {
            str7 = i12 + " km";
        }
        WgtSetText(R.id.TvFromStartDistance, str7);
        int i13 = (m_stBasicInfo.iFrom_Start_Fuel_Info >> 14) & 3;
        int i14 = m_stBasicInfo.iFrom_Start_Fuel_Info & 16383;
        if (i14 == 16383) {
            str8 = "--";
        } else if (i13 == 1) {
            str8 = String.format(Locale.US, "%.1f km/l", Double.valueOf(((double) i14) * 0.1d));
        } else if (i13 == 2) {
            str8 = String.format(Locale.US, "%.1f mpg/l", Double.valueOf(((double) i14) * 0.1d));
        } else {
            str8 = String.format(Locale.US, "%.1f l/100km", Double.valueOf(((double) i14) * 0.1d));
        }
        WgtSetText(R.id.TvFromStartFuelInfo, str8);
        int i15 = (m_stBasicInfo.iFrom_Start_Average_Fuel_Info >> 14) & 3;
        int i16 = m_stBasicInfo.iFrom_Start_Average_Fuel_Info & 16383;
        if (i16 == 16383) {
            str9 = "--";
        } else if (i15 == 1) {
            str9 = String.format(Locale.US, "%.1f km/l", Double.valueOf(((double) i16) * 0.1d));
        } else if (i15 == 2) {
            str9 = String.format(Locale.US, "%.1f mpg/l", Double.valueOf(((double) i16) * 0.1d));
        } else {
            str9 = String.format(Locale.US, "%.1f l/100km", Double.valueOf(((double) i16) * 0.1d));
        }
        WgtSetText(R.id.TvFromStartAverageFuelInfo, str9);
        int i17 = (m_stBasicInfo.iFrom_Start_Average_Speed >> 14) & 3;
        int i18 = m_stBasicInfo.iFrom_Start_Average_Speed & 16383;
        if (i18 != 16383) {
            if (i17 == 1) {
                str10 = i18 + " mph";
            } else {
                str10 = i18 + " km/h";
            }
        }
        WgtSetText(R.id.TvFromStartAveragespeed, str10);
        WgtSetText(R.id.TvFromStartTime, String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(m_stBasicInfo.iFrom_Start_Time / 60), Integer.valueOf(m_stBasicInfo.iFrom_Start_Time % 60)));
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
}
