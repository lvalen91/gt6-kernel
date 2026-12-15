package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAirAndCarYear extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentAirAndCarYear";
    private View mView = null;
    private CheckBox mChkPower = null;
    private CheckBox mChkLock = null;
    private int mCarAmpVolMemory = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentAirAndCarYear.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentAirAndCarYear.this.GetstBasicInfo();
            FragmentAirAndCarYear.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mCarAmpVolMemory = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CAR_AMP_VOL_MEMORY_KEY, 0);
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
        sendQToCan((byte) 104, (byte) 0);
        sendQToCan((byte) 102, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if ((this.mCarType == 279 || this.mCarType == 253 || this.mCarType == 75 || this.mCarType == 23 || this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 189 || this.mCarType == 223 || this.mCarType == 231 || this.mCarType == 246 || this.mCarType == 255 || this.mCarType == 285 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 72 || this.mCarType == 24 || this.mCarType == 21 || this.mCarType == 22 || this.mCarType == 243 || this.mCarType == 242) && (this.mUINumber == 108 || this.mUINumber == 127 || this.mUINumber == 126)) {
            if (this.mUINumber == 127) {
                return inflater.inflate(R.layout.fragment_chwy_air_car_year_1600x720, (ViewGroup) null, false);
            }
            return inflater.inflate(R.layout.fragment_chwy_air_car_year, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_camry_air_car_year, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnPrev360BackCarYear, R.id.btnNext360BackCarYear, R.id.btnPrevAirButton, R.id.btnNextAirButton, R.id.btnPrevAirStatus, R.id.btnNextAirStatus, R.id.btnMinuteAdd, R.id.btnHourAdd, R.id.btnMinuteClear, R.id.chkPower, R.id.chkLock, R.id.btnPrevForcedCelsius, R.id.btnNextForcedCelsius, R.id.btnPrevCarAmpVolMemory, R.id.btnNextCarAmpVolMemory, R.id.btnPrevLC08AirBtnAbn, R.id.btnNextLC08AirBtnAbn};
        for (int i = 0; i < 17; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        WgtSetText(R.id.TvMinuteAdd, getString(R.string.lbl_minute) + "+");
        WgtSetText(R.id.TvHourAdd, getString(R.string.lbl_hour) + "+");
        WgtSetText(R.id.TvMinuteClear, getString(R.string.lbl_minute) + AtmosphereMainActivity.FRAGMENT_NAV);
        this.mChkLock = (CheckBox) view.findViewById(R.id.chkLock);
        this.mChkPower = (CheckBox) view.findViewById(R.id.chkPower);
        int[] iArr2 = {R.id.btnAirButton, R.id.cbair_status, R.id.btnCarAmpVolMemory, R.id.btnForcedCelsius, R.id.btnLC08AirBtnAbn};
        for (int i2 = 0; i2 < 5; i2++) {
            View viewFindViewById2 = view.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Log.i("onClick", "===============");
        boolean z = view instanceof CheckBox;
        if (z) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.btnAirButton /* -1609955057 */:
                SendCmdLstToCanbus(new byte[]{-115, 2, 3, (byte) ((z && ((CheckBox) view).isChecked()) ? 0 : 1)});
                break;
            case R.id.btnCarAmpVolMemory /* -1609954997 */:
                if (z) {
                    if (((CheckBox) view).isChecked()) {
                        this.mCarAmpVolMemory = 0;
                    } else {
                        this.mCarAmpVolMemory = 1;
                    }
                }
                this.mProvider.updateRecord(SysProviderOpt.SYS_CAR_AMP_VOL_MEMORY_KEY, this.mCarAmpVolMemory + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnForcedCelsius /* -1609954807 */:
                SendCmdLstToCanbus(new byte[]{-115, 2, 5, (byte) ((z && ((CheckBox) view).isChecked()) ? 0 : 1)});
                break;
            case R.id.btnHourAdd /* -1609954776 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 66, 2});
                break;
            case R.id.btnLC08AirBtnAbn /* -1609954752 */:
                SendCmdLstToCanbus(new byte[]{-115, 2, 6, (byte) ((z && ((CheckBox) view).isChecked()) ? 1 : 0)});
                break;
            case R.id.btnMinuteAdd /* -1609954707 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 66, 1});
                break;
            case R.id.btnMinuteClear /* -1609954706 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 66, 3});
                break;
            case R.id.btnNext360BackCarYear /* -1609954686 */:
                int i = m_stBasicInfo.i360BackCarYear + 1;
                if (i > 1) {
                    i = 1;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 2, (byte) i});
                break;
            case R.id.btnNextAirButton /* -1609954683 */:
                int i2 = m_stBasicInfo.iAirButton + 1;
                if (i2 > 1) {
                    i2 = 1;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 3, (byte) i2});
                break;
            case R.id.btnNextAirStatus /* -1609954682 */:
                int i3 = m_stBasicInfo.iAirStatus + 1;
                if (i3 > 1) {
                    i3 = 1;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 4, (byte) i3});
                break;
            case R.id.btnNextCarAmpVolMemory /* -1609954679 */:
                this.mCarAmpVolMemory = 1;
                this.mProvider.updateRecord(SysProviderOpt.SYS_CAR_AMP_VOL_MEMORY_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                OnRefreshCarSetInofo();
                break;
            case R.id.btnNextForcedCelsius /* -1609954675 */:
                int i4 = m_stBasicInfo.iForcedAirCelsius + 1;
                if (i4 > 1) {
                    i4 = 1;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 5, (byte) i4});
                break;
            case R.id.btnNextLC08AirBtnAbn /* -1609954667 */:
                int i5 = m_stBasicInfo.iLancu08AirBtnAbn + 1;
                if (i5 > 1) {
                    i5 = 1;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 6, (byte) i5});
                break;
            case R.id.btnPrev360BackCarYear /* -1609954601 */:
                int i6 = m_stBasicInfo.i360BackCarYear - 1;
                if (i6 < 0) {
                    i6 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 2, (byte) i6});
                break;
            case R.id.btnPrevAirButton /* -1609954592 */:
                int i7 = m_stBasicInfo.iAirButton - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 3, (byte) i7});
                break;
            case R.id.btnPrevAirStatus /* -1609954591 */:
                int i8 = m_stBasicInfo.iAirStatus - 1;
                if (i8 < 0) {
                    i8 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 4, (byte) i8});
                break;
            case R.id.btnPrevCarAmpVolMemory /* -1609954588 */:
                this.mCarAmpVolMemory = 0;
                this.mProvider.updateRecord(SysProviderOpt.SYS_CAR_AMP_VOL_MEMORY_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                OnRefreshCarSetInofo();
                break;
            case R.id.btnPrevForcedCelsius /* -1609954584 */:
                int i9 = m_stBasicInfo.iForcedAirCelsius - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 5, (byte) i9});
                break;
            case R.id.btnPrevLC08AirBtnAbn /* -1609954576 */:
                int i10 = m_stBasicInfo.iLancu08AirBtnAbn - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-115, 2, 6, (byte) i10});
                break;
            case R.id.cbair_status /* -1609954301 */:
                SendCmdLstToCanbus(new byte[]{-115, 2, 4, (byte) ((z && ((CheckBox) view).isChecked()) ? 0 : 1)});
                break;
            case R.id.chkLock /* -1609954202 */:
                byte[] bArr = {-124, 2, 97, 0};
                if (m_stBasicInfo.bLockOn) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = 1;
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.chkPower /* -1609954193 */:
                byte[] bArr2 = {-124, 2, 96, 0};
                if (m_stBasicInfo.bPowerOn) {
                    bArr2[3] = 0;
                } else {
                    bArr2[3] = 1;
                }
                SendCmdLstToCanbus(bArr2);
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = CamryCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        boolean z;
        String string2;
        boolean z2;
        String string3;
        boolean z3;
        String string4;
        boolean z4;
        String string5;
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        boolean z5 = true;
        WgtSetText(R.id.Tv360BackCarYear, m_stBasicInfo.i360BackCarYear == 1 ? "2016" : "2010");
        if (m_stBasicInfo.iAirButton == 1) {
            string = getString(R.string.lbl_right_rudder);
            z = true;
        } else {
            string = getString(R.string.lbl_left_rudder);
            z = false;
        }
        WgtSetText(R.id.TvAirButton, string);
        WgtCheckBox(R.id.btnAirButton, z);
        if (m_stBasicInfo.iAirStatus == 1) {
            string2 = getString(R.string.lbl_right_rudder);
            z2 = true;
        } else {
            string2 = getString(R.string.lbl_left_rudder);
            z2 = false;
        }
        WgtSetText(R.id.TvAirStatus, string2);
        WgtCheckBox(R.id.cbair_status, z2);
        if (m_stBasicInfo.bPowerOn) {
            CheckBox checkBox = this.mChkPower;
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
        } else {
            CheckBox checkBox2 = this.mChkPower;
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
        }
        if (m_stBasicInfo.bLockOn) {
            CheckBox checkBox3 = this.mChkLock;
            if (checkBox3 != null) {
                checkBox3.setChecked(true);
            }
        } else {
            CheckBox checkBox4 = this.mChkLock;
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        }
        if (m_stBasicInfo.iForcedAirCelsius == 1) {
            string3 = getString(R.string.lbl_forced_celsius);
            z3 = true;
        } else {
            string3 = getString(R.string.lbl_not_mandatory);
            z3 = false;
        }
        WgtSetText(R.id.TvForcedCelsius, string3);
        WgtCheckBox(R.id.btnForcedCelsius, z3);
        if (this.mCarAmpVolMemory == 1) {
            string4 = getString(R.string.lb_on);
            z4 = true;
        } else {
            string4 = getString(R.string.lb_off);
            z4 = false;
        }
        WgtSetText(R.id.TvCarAmpVolMemory, string4);
        WgtCheckBox(R.id.btnCarAmpVolMemory, z4);
        if (m_stBasicInfo.iLancu08AirBtnAbn == 1) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
            z5 = false;
        }
        WgtSetText(R.id.TvLC08AirBtnAbn, string5);
        WgtCheckBox(R.id.btnLC08AirBtnAbn, z5);
    }

    private void WgtCheckBox(int id, boolean isCheck) {
        CheckBox checkBox;
        View view = this.mView;
        if (view == null || (checkBox = (CheckBox) view.findViewById(id)) == null) {
            return;
        }
        checkBox.setChecked(isCheck);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
