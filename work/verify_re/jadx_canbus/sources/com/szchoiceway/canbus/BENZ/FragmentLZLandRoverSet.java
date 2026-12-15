package com.szchoiceway.canbus.BENZ;

import android.os.Build;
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
public class FragmentLZLandRoverSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLZLandRoverSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLZLandRoverSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLZLandRoverSet.this.GetstBasicInfoInfo();
            FragmentLZLandRoverSet.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_landrover_set_lz, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrevSpeedWarningOff, R.id.BtnNextSpeedWarningOff, R.id.BtnPrevSpeedWarning, R.id.BtnNextSpeedWarning, R.id.BtnPrevTempUnit, R.id.BtnNextTempUnit, R.id.BtnPrevOilConsumptionUnit, R.id.BtnNextOilConsumptionUnit, R.id.BtnPrevDistanceUnit, R.id.BtnNextDistanceUnit, R.id.BtnPrevLanguage, R.id.BtnNextLanguage, R.id.BtnNextFuelConsumption1Reset, R.id.BtnNextFuelConsumption2Reset, R.id.BtnNextAverageSpeedReset, R.id.BtnPrevLimit, R.id.BtnNextLimit, R.id.BtnPrevRange, R.id.BtnNextRange, R.id.BtnPrevTime, R.id.BtnNextTime, R.id.BtnPrevConsumption1, R.id.BtnNextConsumption1, R.id.BtnPrevConsumption2, R.id.BtnNextConsumption2, R.id.BtnPrevAverageSpeed, R.id.BtnNextAverageSpeed, R.id.BtnPrevDate, R.id.BtnNextDate};
        for (int i = 0; i < 29; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNextAverageSpeed /* -1609957268 */:
            case R.id.BtnPrevAverageSpeed /* -1609956792 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bAverageSpeed = !stbasicinfo.bAverageSpeed;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextAverageSpeedReset /* -1609957267 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 13, 2});
                break;
            case R.id.BtnNextConsumption1 /* -1609957260 */:
            case R.id.BtnPrevConsumption1 /* -1609956785 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bConsumption1 = !stbasicinfo2.bConsumption1;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextConsumption2 /* -1609957259 */:
            case R.id.BtnPrevConsumption2 /* -1609956784 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bConsumption2 = !stbasicinfo3.bConsumption2;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextDate /* -1609957258 */:
            case R.id.BtnPrevDate /* -1609956783 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bDate = !stbasicinfo4.bDate;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextFuelConsumption1Reset /* -1609957240 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 13, 0});
                break;
            case R.id.BtnNextFuelConsumption2Reset /* -1609957239 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 13, 1});
                break;
            case R.id.BtnNextLanguage /* -1609957231 */:
                int i = m_stBasicInfo.iLanguage + 1;
                if (i > 11) {
                    i = 11;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 12, (byte) i});
                break;
            case R.id.BtnNextLimit /* -1609957229 */:
            case R.id.BtnPrevLimit /* -1609956756 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bLimit = !stbasicinfo5.bLimit;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextOilConsumptionUnit /* -1609957224 */:
                int i2 = m_stBasicInfo.iOilConsumptionUnit + 1;
                if (i2 > 2) {
                    i2 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 3, (byte) i2});
                break;
            case R.id.BtnNextRange /* -1609957214 */:
            case R.id.BtnPrevRange /* -1609956741 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bRange = !stbasicinfo6.bRange;
                setTripItemsDisplay();
                break;
            case R.id.BtnNextSpeedWarning /* -1609957195 */:
                int i3 = m_stBasicInfo.iSpeedWarning + 1;
                if (m_stBasicInfo.bDistanceUnit) {
                    if (i3 > 156) {
                        i3 = 156;
                    }
                } else if (i3 > 250) {
                    i3 = 250;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 0, (byte) i3});
                break;
            case R.id.BtnNextSpeedWarningOff /* -1609957194 */:
            case R.id.BtnPrevSpeedWarningOff /* -1609956722 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bSpeedWarningOff = !stbasicinfo7.bSpeedWarningOff;
                byte[] bArr = {-58, 2, 1, 1};
                bArr[3] = m_stBasicInfo.bSpeedWarningOff ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNextTempUnit /* -1609957191 */:
            case R.id.BtnPrevTempUnit /* -1609956719 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bTempUnit = !stbasicinfo8.bTempUnit;
                byte[] bArr2 = {-58, 2, 2, 1};
                bArr2[3] = m_stBasicInfo.bTempUnit ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNextTime /* -1609957190 */:
            case R.id.BtnPrevTime /* -1609956718 */:
                stBasicInfo stbasicinfo9 = m_stBasicInfo;
                stbasicinfo9.bTime = !stbasicinfo9.bTime;
                setTripItemsDisplay();
                break;
            case R.id.BtnPrevLanguage /* -1609956758 */:
                int i4 = m_stBasicInfo.iLanguage - 1;
                if (i4 < 0) {
                    i4 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 12, (byte) i4});
                break;
            case R.id.BtnPrevOilConsumptionUnit /* -1609956751 */:
                int i5 = m_stBasicInfo.iOilConsumptionUnit - 1;
                if (i5 < 0) {
                    i5 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 3, (byte) i5});
                break;
            case R.id.BtnPrevSpeedWarning /* -1609956723 */:
                int i6 = m_stBasicInfo.iSpeedWarning - 1;
                if (m_stBasicInfo.bDistanceUnit) {
                    if (i6 < 10) {
                        i6 = 10;
                    }
                } else if (i6 < 16) {
                    i6 = 16;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 0, (byte) i6});
                break;
        }
    }

    public void setTripItemsDisplay() {
        byte b = (byte) (m_stBasicInfo.bLimit ? 128 : 0);
        byte b2 = (byte) (m_stBasicInfo.bRange ? 64 : 0);
        byte b3 = (byte) (m_stBasicInfo.bTime ? 32 : 0);
        byte b4 = (byte) (m_stBasicInfo.bConsumption1 ? 16 : 0);
        SendCmdLstToCanbus(new byte[]{-58, 2, 10, (byte) (b | b2 | b3 | b4 | ((byte) (m_stBasicInfo.bConsumption2 ? 8 : 0)) | ((byte) (m_stBasicInfo.bAverageSpeed ? 4 : 0)) | ((byte) (m_stBasicInfo.bDate ? 2 : 0)))});
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length;
        int i = length + 2;
        byte[] bArr = new byte[i];
        bArr[0] = 46;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            bArr[i3] = czData[i2];
            i2 = i3;
        }
        byte b = 0;
        for (int i4 = 1; i4 < length + 1; i4++) {
            b = (byte) (b + bArr[i4]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[i + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, i);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = LuZhengLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String string;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Log.d(TAG, "****OnRefreshCarSetInofo***");
        if (m_stBasicInfo.bDistanceUnit) {
            str = m_stBasicInfo.iOilMile + " mil";
        } else {
            str = m_stBasicInfo.iOilMile + " km";
        }
        WgtSetText(R.id.TvOilMile, str);
        if (m_stBasicInfo.bDistanceUnit) {
            str2 = m_stBasicInfo.iTotalMile + " mil";
        } else {
            str2 = m_stBasicInfo.iTotalMile + " km";
        }
        WgtSetText(R.id.TvTotalMile, str2);
        if (m_stBasicInfo.iOilConsumptionUnit == 1) {
            str3 = String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption1) * 0.1d)) + " mpg";
        } else {
            str3 = m_stBasicInfo.iOilConsumptionUnit == 2 ? String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption1) * 0.1d)) + " km/l" : String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption1) * 0.1d)) + " l/100km";
        }
        WgtSetText(R.id.TvFuelConsumption1, str3);
        if (m_stBasicInfo.iOilConsumptionUnit == 1) {
            str4 = String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption2) * 0.1d)) + " mpg";
        } else {
            str4 = m_stBasicInfo.iOilConsumptionUnit == 2 ? String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption2) * 0.1d)) + " km/l" : String.format(Locale.US, "%.1f", Double.valueOf(((double) m_stBasicInfo.iFuelConsumption2) * 0.1d)) + " l/100km";
        }
        WgtSetText(R.id.TvFuelConsumption2, str4);
        if (m_stBasicInfo.bDistanceUnit) {
            str5 = (m_stBasicInfo.iAverageSpeed * 0.1f) + " mph/h";
        } else {
            str5 = (m_stBasicInfo.iAverageSpeed * 0.1f) + " km/h";
        }
        WgtSetText(R.id.TvAverageSpeed, str5);
        if (m_stBasicInfo.bSpeedWarningOff) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSpeedWarningOff, string);
        if (m_stBasicInfo.bDistanceUnit) {
            str6 = m_stBasicInfo.iSpeedWarning + " mph";
        } else {
            str6 = m_stBasicInfo.iSpeedWarning + " km";
        }
        WgtSetText(R.id.TvSpeedWarning, str6);
        WgtSetText(R.id.TvTempUnit, m_stBasicInfo.bTempUnit ? "°F" : "°C");
        if (m_stBasicInfo.iOilConsumptionUnit == 1) {
            str7 = "mpg";
        } else {
            str7 = m_stBasicInfo.iOilConsumptionUnit == 2 ? "km/l" : "l/100km";
        }
        WgtSetText(R.id.TvOilConsumptionUnit, str7);
        WgtSetText(R.id.TvDistanceUnit, m_stBasicInfo.bDistanceUnit ? "mil" : "km");
        WgtSetText(R.id.TvLimit, m_stBasicInfo.bLimit ? "display on" : "display off");
        WgtSetText(R.id.TvRange, m_stBasicInfo.bRange ? "display on" : "display off");
        WgtSetText(R.id.TvTime, m_stBasicInfo.bTime ? "display on" : "display off");
        WgtSetText(R.id.TvConsumption1, m_stBasicInfo.bConsumption1 ? "display on" : "display off");
        WgtSetText(R.id.TvConsumption2, m_stBasicInfo.bConsumption2 ? "display on" : "display off");
        WgtSetText(R.id.TvAverageSpeedDisplay, m_stBasicInfo.bAverageSpeed ? "display on" : "display off");
        WgtSetText(R.id.TvDate, m_stBasicInfo.bDate ? "display on" : "display off");
        if (m_stBasicInfo.iLanguage == 1) {
            str8 = "English(us)";
        } else if (m_stBasicInfo.iLanguage == 2) {
            str8 = "italiano";
        } else if (m_stBasicInfo.iLanguage == 3) {
            str8 = "espanol";
        } else if (m_stBasicInfo.iLanguage == 4) {
            str8 = "deutsch";
        } else if (m_stBasicInfo.iLanguage == 5) {
            str8 = "francais";
        } else if (m_stBasicInfo.iLanguage == 6) {
            str8 = "nederlands";
        } else if (m_stBasicInfo.iLanguage == 7) {
            str8 = "svenska";
        } else if (m_stBasicInfo.iLanguage == 8) {
            str8 = "dansk";
        } else if (m_stBasicInfo.iLanguage == 9) {
            str8 = "norsk";
        } else if (m_stBasicInfo.iLanguage == 10) {
            str8 = "suomi";
        } else {
            str8 = m_stBasicInfo.iLanguage == 11 ? "portugues" : "English";
        }
        WgtSetText(R.id.TvLanguage, str8);
        if (m_stBasicInfo.iDrivingMode == 1) {
            str9 = "grass gravel snow";
        } else if (m_stBasicInfo.iDrivingMode == 2) {
            str9 = "mud-ruts";
        } else if (m_stBasicInfo.iDrivingMode == 3) {
            str9 = "sand";
        } else {
            str9 = m_stBasicInfo.iDrivingMode == 4 ? "rock crawl" : "special program off";
        }
        WgtSetText(R.id.TvDrivingMode, str9);
        if (m_stBasicInfo.iAirSuspensionMode == 1) {
            str10 = "off road";
        } else {
            str10 = m_stBasicInfo.iAirSuspensionMode == 2 ? "access" : "standard";
        }
        WgtSetText(R.id.TvAirSuspensionMode, str10);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }
}
