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
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXBSMaseratiSet extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    private static String TAG = "FragmentXBSMaseratiSet";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.FragmentXBSMaseratiSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXBSMaseratiSet.this.GetstBasicInfo();
            FragmentXBSMaseratiSet.this.OnRefreshCarSetInofo();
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
        SendCmdLstToCanbus(new byte[]{-112, 1, 82});
        SendCmdLstToCanbus(new byte[]{-112, 1, 64});
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Maserati.FragmentXBSMaseratiSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXBSMaseratiSet.TAG, "Thread run");
                    FragmentXBSMaseratiSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_maserati_set_xbs, (ViewGroup) null, false);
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
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8, R.id.item9, R.id.item10, R.id.item11, R.id.item12, R.id.item13, R.id.item14, R.id.item15, R.id.item16, R.id.item17, R.id.item18, R.id.item19, R.id.item20, R.id.item21, R.id.item22, R.id.item23, R.id.item24, R.id.item25, R.id.item26, R.id.item27, R.id.item28, R.id.item29, R.id.item30, R.id.item31, R.id.item32, R.id.item33};
        for (int i = 0; i < 33; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) view.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
        int[] iArr2 = {R.id.btnResetMilA, R.id.btnResetMilB, R.id.btnResetAmp};
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById = view.findViewById(iArr2[i2]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-58, 2, 6, 0};
        switch (v.getId()) {
            case R.id.btnResetAmp /* -1609954498 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 8, -86});
                break;
            case R.id.btnResetMilA /* -1609954495 */:
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnResetMilB /* -1609954494 */:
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
                bArr[2] = 16;
                int i = (this.m_stBasicInfo.bSpeedLimit & 255) - 1;
                if (i < 6) {
                    i = 6;
                }
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 17;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 4;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
                bArr[2] = 5;
                int i2 = (this.m_stBasicInfo.bConsumptionUnit & 255) - 1;
                bArr[3] = (byte) (i2 >= 0 ? i2 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 11;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                bArr[2] = 7;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 8;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 9;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                bArr[2] = 14;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                bArr[2] = 12;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                bArr[2] = 15;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item22 /* -1609953720 */:
                bArr[2] = 13;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = 10;
                int i3 = (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) - 1;
                bArr[3] = (byte) (i3 >= 0 ? i3 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = 1;
                int i4 = (this.m_stBasicInfo.bLanguage & 255) - 1;
                bArr[3] = (byte) (i4 >= 0 ? i4 : 0);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item26 /* -1609953716 */:
                byte[] bArr2 = {-124, 2, 2, 0};
                int i5 = (this.m_stBasicInfo.bVOLUME & 255) - 1;
                bArr2[3] = (byte) (i5 >= 0 ? i5 : 0);
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.item27 /* -1609953715 */:
                byte[] bArr3 = {-124, 2, 3, 0};
                int i6 = (this.m_stBasicInfo.bFAD & 255) - 1;
                bArr3[3] = (byte) (i6 >= 1 ? i6 : 1);
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.item28 /* -1609953714 */:
                byte[] bArr4 = {-124, 2, 4, 0};
                int i7 = (this.m_stBasicInfo.bBAL & 255) - 1;
                bArr4[3] = (byte) (i7 >= 1 ? i7 : 1);
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.item29 /* -1609953713 */:
                byte[] bArr5 = {-124, 2, 5, 0};
                int i8 = (this.m_stBasicInfo.bBASS & 255) - 1;
                bArr5[3] = (byte) (i8 >= 1 ? i8 : 1);
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.item30 /* -1609953711 */:
                byte[] bArr6 = {-124, 2, 6, 0};
                int i9 = (this.m_stBasicInfo.bTREBLE & 255) - 1;
                bArr6[3] = (byte) (i9 >= 1 ? i9 : 1);
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.item31 /* -1609953710 */:
                byte[] bArr7 = {-124, 2, 7, 0};
                int i10 = (this.m_stBasicInfo.bMIDDLE & 255) - 1;
                bArr7[3] = (byte) (i10 >= 1 ? i10 : 1);
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.item32 /* -1609953709 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, 0});
                break;
            case R.id.item33 /* -1609953708 */:
                byte[] bArr8 = {-124, 2, 9, 0};
                int i11 = (this.m_stBasicInfo.bSpeedCompensatedVolume & 255) - 1;
                bArr8[3] = (byte) (i11 >= 0 ? i11 : 0);
                SendCmdLstToCanbus(bArr8);
                break;
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-58, 2, 1, 0};
        switch (view.getId()) {
            case R.id.item11 /* -1609953732 */:
                bArr[2] = 16;
                int i = (this.m_stBasicInfo.bSpeedLimit & 255) + 1;
                if (i > 50) {
                    i = 50;
                }
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 17;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 4;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
                bArr[2] = 5;
                int i2 = (this.m_stBasicInfo.bConsumptionUnit & 255) + 1;
                if (i2 > 3) {
                    i2 = 3;
                }
                bArr[3] = (byte) i2;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 11;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                bArr[2] = 7;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 8;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 9;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                bArr[2] = 14;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                bArr[2] = 12;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                bArr[2] = 15;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item22 /* -1609953720 */:
                bArr[2] = 13;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = 10;
                int i3 = (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) + 1;
                if (i3 > 3) {
                    i3 = 3;
                }
                bArr[3] = (byte) i3;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = 1;
                int i4 = (this.m_stBasicInfo.bLanguage & 255) + 1;
                bArr[3] = (byte) (i4 <= 8 ? i4 : 8);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item26 /* -1609953716 */:
                byte[] bArr2 = {-124, 2, 2, 0};
                int i5 = (this.m_stBasicInfo.bVOLUME & 255) + 1;
                if (i5 > 38) {
                    i5 = 38;
                }
                bArr2[3] = (byte) i5;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.item27 /* -1609953715 */:
                byte[] bArr3 = {-124, 2, 3, 0};
                int i6 = (this.m_stBasicInfo.bFAD & 255) + 1;
                bArr3[3] = (byte) (i6 <= 19 ? i6 : 19);
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.item28 /* -1609953714 */:
                byte[] bArr4 = {-124, 2, 4, 0};
                int i7 = (this.m_stBasicInfo.bBAL & 255) + 1;
                bArr4[3] = (byte) (i7 <= 19 ? i7 : 19);
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.item29 /* -1609953713 */:
                byte[] bArr5 = {-124, 2, 5, 0};
                int i8 = (this.m_stBasicInfo.bBASS & 255) + 1;
                bArr5[3] = (byte) (i8 <= 19 ? i8 : 19);
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.item30 /* -1609953711 */:
                byte[] bArr6 = {-124, 2, 6, 0};
                int i9 = (this.m_stBasicInfo.bTREBLE & 255) + 1;
                bArr6[3] = (byte) (i9 <= 19 ? i9 : 19);
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.item31 /* -1609953710 */:
                byte[] bArr7 = {-124, 2, 7, 0};
                int i10 = (this.m_stBasicInfo.bMIDDLE & 255) + 1;
                bArr7[3] = (byte) (i10 <= 19 ? i10 : 19);
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.item32 /* -1609953709 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 10, 1});
                break;
            case R.id.item33 /* -1609953708 */:
                byte[] bArr8 = {-124, 2, 9, 0};
                int i11 = (this.m_stBasicInfo.bSpeedCompensatedVolume & 255) + 1;
                if (i11 > 3) {
                    i11 = 3;
                }
                bArr8[3] = (byte) i11;
                SendCmdLstToCanbus(bArr8);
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
        this.m_stBasicInfo = XBSMaseratiCan.GetstBasicInfo();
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
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String str2;
        String string10;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string11;
        String string12;
        WgtSetText(R.id.item1, this.m_stBasicInfo.bDrivingRange);
        WgtSetText(R.id.item2, this.m_stBasicInfo.bTotalDistance);
        WgtSetText(R.id.item3, String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(this.m_stBasicInfo.iMilA_Time / 60), Integer.valueOf(this.m_stBasicInfo.iMilA_Time % 60)));
        int i = this.m_stBasicInfo.iMilA_Average_Speed & 16383;
        int i2 = (this.m_stBasicInfo.iMilA_Average_Speed >> 14) & 3;
        String str8 = "--";
        if (i == 16383) {
            str = "--";
        } else if (i2 == 1) {
            str = (this.m_stBasicInfo.iMilA_Average_Speed & 255) + " MPH";
        } else {
            str = (this.m_stBasicInfo.iMilA_Average_Speed & 255) + " km/h";
        }
        WgtSetText(R.id.item4, str);
        WgtSetText(R.id.item5, this.m_stBasicInfo.bMilA_Average_Travel_Distance);
        WgtSetText(R.id.item6, this.m_stBasicInfo.bMilA_Average_Fuel_Consumption);
        WgtSetText(R.id.item7, String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(this.m_stBasicInfo.iMilB_Time / 60), Integer.valueOf(this.m_stBasicInfo.iMilB_Time % 60)));
        int i3 = this.m_stBasicInfo.iMilB_Average_Speed & 16383;
        int i4 = (this.m_stBasicInfo.iMilB_Average_Speed >> 14) & 3;
        if (i3 != 16383) {
            if (i4 == 1) {
                str8 = (this.m_stBasicInfo.iMilB_Average_Speed & 255) + " MPH";
            } else {
                str8 = (this.m_stBasicInfo.iMilB_Average_Speed & 255) + " km/h";
            }
        }
        WgtSetText(R.id.item8, str8);
        WgtSetText(R.id.item9, this.m_stBasicInfo.bMilB_Average_Travel_Distance);
        WgtSetText(R.id.item10, this.m_stBasicInfo.bMilB_Average_Fuel_Consumption);
        WgtSetText(R.id.item11, ((this.m_stBasicInfo.bSpeedLimit & 255) * 5) + " km/h");
        if (this.m_stBasicInfo.bSpeedLimitActivation) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item12, string);
        String str9 = this.m_stBasicInfo.bTempUnit ? "f" : "c";
        WgtSetText(R.id.item13, str9);
        int i5 = this.m_stBasicInfo.bConsumptionUnit;
        if (i5 == 0) {
            str9 = "L/100 and km";
        } else if (i5 == 1) {
            str9 = "mpg UK and mi";
        } else if (i5 == 2) {
            str9 = "km/l and km";
        } else if (i5 == 3) {
            str9 = "mpg US and mi";
        }
        WgtSetText(R.id.item14, str9);
        if (this.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Radio) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item15, string2);
        if (this.m_stBasicInfo.bAutomaticDoorLocking) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item16, string3);
        if (this.m_stBasicInfo.bIndependentUnlockingOfDriverDoor) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item17, string4);
        if (this.m_stBasicInfo.bIndependentTrunkLidUnlocking) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item18, string5);
        if (this.m_stBasicInfo.bStop_goParkingSensorsActivation) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item19, string6);
        if (this.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Telephone) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item20, string7);
        if (this.m_stBasicInfo.bDayRunningLightActivation) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item21, string8);
        if (this.m_stBasicInfo.bInfoRepetitionOninstrumentpanel_Navigation) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item22, string9);
        WgtSetText(R.id.item23, (this.m_stBasicInfo.bTwilightSensorSensitivity & 255) + "");
        switch (this.m_stBasicInfo.bLanguage) {
            case 0:
                str2 = "italiano";
                break;
            case 1:
                str2 = "English(us)";
                break;
            case 2:
                str2 = "English(UK)";
                break;
            case 3:
                str2 = "espanol";
                break;
            case 4:
                str2 = "deutsch";
                break;
            case 5:
                str2 = "francais";
                break;
            case 6:
                str2 = "nederlands";
                break;
            case 7:
                str2 = "Русский";
                break;
            default:
                str2 = "中文";
                break;
        }
        WgtSetText(R.id.item24, str2);
        if (this.m_stBasicInfo.bAmplifier) {
            string10 = getString(R.string.lb_have);
        } else {
            string10 = getString(R.string.lb_no_have);
        }
        WgtSetText(R.id.item25, string10);
        WgtSetText(R.id.item26, this.m_stBasicInfo.bVOLUME + "");
        if (this.m_stBasicInfo.bFAD > 10) {
            str3 = "R" + (this.m_stBasicInfo.bFAD - 10);
        } else if (this.m_stBasicInfo.bFAD < 10) {
            str3 = "F" + (10 - this.m_stBasicInfo.bFAD);
        } else {
            str3 = (this.m_stBasicInfo.bFAD - 10) + "";
        }
        WgtSetText(R.id.item27, str3);
        if (this.m_stBasicInfo.bBAL > 10) {
            str4 = "R" + (this.m_stBasicInfo.bBAL - 10);
        } else if (this.m_stBasicInfo.bBAL < 10) {
            str4 = "L" + (10 - this.m_stBasicInfo.bBAL);
        } else {
            str4 = (this.m_stBasicInfo.bBAL - 10) + "";
        }
        WgtSetText(R.id.item28, str4);
        if (this.m_stBasicInfo.bBASS > 10) {
            str5 = "+" + (this.m_stBasicInfo.bBASS - 10);
        } else if (this.m_stBasicInfo.bBASS < 10) {
            str5 = "-" + (10 - this.m_stBasicInfo.bBASS);
        } else {
            str5 = (this.m_stBasicInfo.bBASS - 10) + "";
        }
        WgtSetText(R.id.item29, str5);
        if (this.m_stBasicInfo.bTREBLE > 10) {
            str6 = "+" + (this.m_stBasicInfo.bTREBLE - 10);
        } else if (this.m_stBasicInfo.bTREBLE < 10) {
            str6 = "-" + (10 - this.m_stBasicInfo.bTREBLE);
        } else {
            str6 = (this.m_stBasicInfo.bTREBLE - 10) + "";
        }
        WgtSetText(R.id.item30, str6);
        if (this.m_stBasicInfo.bMIDDLE > 10) {
            str7 = "+" + (this.m_stBasicInfo.bMIDDLE - 10);
        } else if (this.m_stBasicInfo.bMIDDLE < 10) {
            str7 = "-" + (10 - this.m_stBasicInfo.bMIDDLE);
        } else {
            str7 = (this.m_stBasicInfo.bMIDDLE - 10) + "";
        }
        WgtSetText(R.id.item31, str7);
        if (this.m_stBasicInfo.bSurroundVolume == 1) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item32, string11);
        if (this.m_stBasicInfo.bSpeedCompensatedVolume == 0) {
            string12 = getString(R.string.lb_off);
        } else {
            string12 = this.m_stBasicInfo.bSpeedCompensatedVolume + "";
        }
        WgtSetText(R.id.item33, string12);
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
