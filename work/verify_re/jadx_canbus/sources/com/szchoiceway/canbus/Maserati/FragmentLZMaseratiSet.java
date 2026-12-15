package com.szchoiceway.canbus.Maserati;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLZMaseratiSet extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    private static String TAG = "FragmentLZMaseratiSet";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.FragmentLZMaseratiSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLZMaseratiSet.this.GetstBasicInfo();
            FragmentLZMaseratiSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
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
        SendCmdLstToCanbus(new byte[]{-1, 1, 53});
        SendCmdLstToCanbus(new byte[]{-1, 1, 55});
        SendCmdLstToCanbus(new byte[]{-1, 1, 56});
        SendCmdLstToCanbus(new byte[]{-1, 1, 57});
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Maserati.FragmentLZMaseratiSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLZMaseratiSet.TAG, "Thread run");
                    FragmentLZMaseratiSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_maserati_set_lz, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8, R.id.item9, R.id.item10, R.id.item11, R.id.item12, R.id.item13, R.id.item14, R.id.item15, R.id.item16, R.id.item17, R.id.item18, R.id.item19, R.id.item20, R.id.item21, R.id.item22, R.id.item23, R.id.item24, R.id.item25, R.id.item26};
        for (int i = 0; i < 26; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) view.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
        int[] iArr2 = {R.id.btnResetMilA, R.id.btnResetMilB};
        for (int i2 = 0; i2 < 2; i2++) {
            View viewFindViewById = view.findViewById(iArr2[i2]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-58, 2, 1, 0};
        switch (v.getId()) {
            case R.id.btnResetMilA /* -1609954495 */:
                bArr[2] = 13;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnResetMilB /* -1609954494 */:
                bArr[2] = 13;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        byte[] bArr = {-58, 2, 1, 0};
        switch (view.getId()) {
            case R.id.item11 /* -1609953732 */:
                bArr[2] = 0;
                int i = (this.m_stBasicInfo.bSpeedLimit & 255) - 5;
                if (i < 30) {
                    i = 30;
                }
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 1;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 2;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
            case R.id.item22 /* -1609953720 */:
                bArr[2] = 3;
                int i2 = (this.m_stBasicInfo.bConsumptionUnit & 255) - 1;
                bArr[3] = (byte) (i2 >= 0 ? i2 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 4;
                int i3 = (this.m_stBasicInfo.bInstrumentPanelBuzzerVolume & 255) - 1;
                bArr[3] = (byte) (i3 >= 0 ? i3 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                bArr[2] = 5;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 6;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 7;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                bArr[2] = 9;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                bArr[2] = 10;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                bArr[2] = 11;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = 8;
                int i4 = (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) - 1;
                bArr[3] = (byte) (i4 >= 1 ? i4 : 1);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = 12;
                int i5 = (this.m_stBasicInfo.bLanguage & 255) - 1;
                bArr[3] = (byte) (i5 >= 0 ? i5 : 0);
                SendCmdLstToCanbus(bArr);
                break;
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-58, 2, 1, 0};
        switch (view.getId()) {
            case R.id.item11 /* -1609953732 */:
                bArr[2] = 0;
                bArr[2] = 0;
                int i = (this.m_stBasicInfo.bSpeedLimit & 255) + 5;
                if (i > 250) {
                    i = 250;
                }
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 1;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 2;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
            case R.id.item22 /* -1609953720 */:
                bArr[2] = 3;
                int i2 = (this.m_stBasicInfo.bConsumptionUnit & 255) + 1;
                if (i2 > 3) {
                    i2 = 3;
                }
                bArr[3] = (byte) i2;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 4;
                int i3 = (this.m_stBasicInfo.bInstrumentPanelBuzzerVolume & 255) + 1;
                bArr[3] = (byte) (i3 <= 7 ? i3 : 7);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                bArr[2] = 5;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 6;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 7;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                bArr[2] = 9;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                bArr[2] = 10;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                bArr[2] = 11;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = 8;
                int i4 = (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) + 1;
                if (i4 > 3) {
                    i4 = 3;
                }
                bArr[3] = (byte) i4;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = 12;
                int i5 = (this.m_stBasicInfo.bLanguage & 255) + 1;
                bArr[3] = (byte) (i5 <= 6 ? i5 : 6);
                SendCmdLstToCanbus(bArr);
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
        if (this.mAirSupplierID == 23) {
            this.m_stBasicInfo = XCCorvetteCan.GetstBasicInfo1();
        } else {
            this.m_stBasicInfo = LZMaseratiCan.GetstBasicInfo();
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        CustomCanbusItemView customCanbusItemView;
        View view = this.mView;
        if (view == null || (customCanbusItemView = (CustomCanbusItemView) view.findViewById(iResID)) == null) {
            return;
        }
        customCanbusItemView.setContentText(TextStr);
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

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String str5;
        if (this.m_stBasicInfo.bDistanceUnit) {
            str = this.m_stBasicInfo.bDrivingRange + " km";
        } else {
            str = this.m_stBasicInfo.bDrivingRange + " mi";
        }
        WgtSetText(R.id.item1, str);
        if (this.m_stBasicInfo.bDistanceUnit) {
            str2 = this.m_stBasicInfo.bTotalDistance + " km";
        } else {
            str2 = this.m_stBasicInfo.bTotalDistance + " mi";
        }
        WgtSetText(R.id.item2, str2);
        WgtSetText(R.id.item3, (this.m_stBasicInfo.bMilA_Hour & 255) + " : " + (this.m_stBasicInfo.bMilA_Min & 255));
        WgtSetText(R.id.item4, (this.m_stBasicInfo.iMilA_Average_Speed & 255) + " km/h");
        if (this.m_stBasicInfo.bDistanceUnit) {
            str3 = this.m_stBasicInfo.bMilA_Average_Travel_Distance + " km";
        } else {
            str3 = this.m_stBasicInfo.bMilA_Average_Travel_Distance + " mi";
        }
        WgtSetText(R.id.item5, str3);
        int i = this.m_stBasicInfo.bConsumptionUnit;
        if (i == 0) {
            str3 = this.m_stBasicInfo.bMilA_Average_Fuel_Consumption + " l/100";
        } else if (i == 1) {
            str3 = this.m_stBasicInfo.bMilA_Average_Fuel_Consumption + " mpg uk";
        } else if (i == 2) {
            str3 = this.m_stBasicInfo.bMilA_Average_Fuel_Consumption + " km/l";
        } else if (i == 3) {
            str3 = this.m_stBasicInfo.bMilA_Average_Fuel_Consumption + " mpg us";
        }
        WgtSetText(R.id.item6, str3);
        WgtSetText(R.id.item7, (this.m_stBasicInfo.bMilB_Hour & 255) + " : " + (this.m_stBasicInfo.bMilB_Min & 255));
        WgtSetText(R.id.item8, (this.m_stBasicInfo.iMilB_Average_Speed & 255) + " km/h");
        if (this.m_stBasicInfo.bDistanceUnit) {
            str4 = this.m_stBasicInfo.bMilB_Average_Travel_Distance + " km";
        } else {
            str4 = this.m_stBasicInfo.bMilB_Average_Travel_Distance + " mi";
        }
        WgtSetText(R.id.item9, str4);
        int i2 = this.m_stBasicInfo.bConsumptionUnit;
        if (i2 == 0) {
            str4 = this.m_stBasicInfo.bMilB_Average_Fuel_Consumption + " l/100";
        } else if (i2 == 1) {
            str4 = this.m_stBasicInfo.bMilB_Average_Fuel_Consumption + " mpg uk";
        } else if (i2 == 2) {
            str4 = this.m_stBasicInfo.bMilB_Average_Fuel_Consumption + " km/l";
        } else if (i2 == 3) {
            str4 = this.m_stBasicInfo.bMilB_Average_Fuel_Consumption + " mpg us";
        }
        WgtSetText(R.id.item10, str4);
        WgtSetText(R.id.item11, (this.m_stBasicInfo.bSpeedLimit & 255) + " km/h");
        if (this.m_stBasicInfo.bSpeedLimitActivation) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item12, string);
        String str6 = this.m_stBasicInfo.bTempUnit ? "f" : "c";
        WgtSetText(R.id.item13, str6);
        int i3 = this.m_stBasicInfo.bConsumptionUnit;
        if (i3 == 0) {
            str6 = "l/100";
        } else if (i3 == 1) {
            str6 = "mpg uk";
        } else if (i3 == 2) {
            str6 = "km/l";
        } else if (i3 == 3) {
            str6 = "mpg us";
        }
        WgtSetText(R.id.item14, str6);
        WgtSetText(R.id.item15, (this.m_stBasicInfo.bInstrumentPanelBuzzerVolume & 255) + "");
        if (this.m_stBasicInfo.bAutomaticDoorLocking) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item16, string2);
        if (this.m_stBasicInfo.bIndependentUnlockingOfDriverDoor) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item17, string3);
        if (this.m_stBasicInfo.bIndependentTrunkLidUnlocking) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item18, string4);
        if (this.m_stBasicInfo.bStop_goParkingSensorsActivation) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item19, string5);
        if (this.m_stBasicInfo.bEasyEntryActivation) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item20, string6);
        if (this.m_stBasicInfo.bDayRunningLightActivation) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item21, string7);
        WgtSetText(R.id.item22, this.m_stBasicInfo.bDistanceUnit ? "km" : "mi");
        WgtSetText(R.id.item23, (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) + "");
        String str7 = "English";
        switch (this.m_stBasicInfo.bLanguage) {
            case 1:
                str7 = "English(us)";
                break;
            case 2:
                str7 = "italiano";
                break;
            case 3:
                str7 = "espanol";
                break;
            case 4:
                str7 = "deutsch";
                break;
            case 5:
                str7 = "francais";
                break;
            case 6:
                str7 = "nederlands";
                break;
        }
        WgtSetText(R.id.item24, str7);
        if (this.m_stBasicInfo.bDistanceUnit) {
            str5 = this.m_stBasicInfo.bServiceCycle + " km";
        } else {
            str5 = this.m_stBasicInfo.bServiceCycle + " mi";
        }
        WgtSetText(R.id.item25, str5);
        WgtSetText(R.id.item26, (this.m_stBasicInfo.bMaintenanceDays & 255) + " day");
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
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
