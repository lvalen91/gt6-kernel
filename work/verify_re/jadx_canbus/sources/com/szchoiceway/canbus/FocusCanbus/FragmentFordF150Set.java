package com.szchoiceway.canbus.FocusCanbus;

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
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordF150Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentFordF150Set";
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean bWheelHot = false;
    private boolean bSeatHot = false;
    private boolean bSeatCold = false;
    private int bAirBag = 1;
    private boolean bPassengerAirbag = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentFordF150Set.this.GetstBasicInfoInfo();
            FragmentFordF150Set.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mhandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFordF150Set.TAG, "Thread run");
                    FragmentFordF150Set.this.SendCmdLstToCanbus(new byte[]{-112, 2, 72, 0});
                    FragmentFordF150Set.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mCustomerType == 53) {
            this.mView = inflater.inflate(R.layout.fragment_f150_console_set_siyi, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_f150_console_set, (ViewGroup) null, false);
        }
        return this.mView;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        View viewFindViewById;
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.btnChangePrev0, R.id.btnChangePrev1, R.id.btnChangePrev2, R.id.btnChangePrev3, R.id.btnChangePrev4, R.id.btnChangePrev5, R.id.btnChangePrev6, R.id.btnChangeNext0, R.id.btnChangeNext1, R.id.btnChangeNext2, R.id.btnChangeNext3, R.id.btnChangeNext4, R.id.btnChangeNext5, R.id.btnChangeNext6, R.id.btnAirWheelHotOnPrev, R.id.btnAirWheelHotOnNext, R.id.btnAirSeatColdOnPrev, R.id.btnAirSeatColdOnNext, R.id.btnAirSeatHotOnPrev, R.id.btnAirSeatHotOnNext, R.id.btnCarFrontCameraPrev, R.id.btnCarFrontCameraNext, R.id.btnPrevAirBag, R.id.btnNextAirBag, R.id.btnPrevRadarAssistState, R.id.btnNextRadarAssistState, R.id.btnPassengerAirbagPrev, R.id.btnPassengerAirbagNext};
        for (int i = 0; i < 28; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        this.bWheelHot = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, false);
        this.bSeatHot = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, false);
        this.bSeatCold = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, false);
        this.bAirBag = this.mProvider.getRecordInteger(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag);
        this.bPassengerAirbag = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_PASSENGER_AIRBAG_LIGHT_AIR_PANEL_KEY, this.bPassengerAirbag);
        if (this.mApp.getmCustomerType() == 53 && this.mCarType == 161 && (viewFindViewById = view.findViewById(R.id.F150AirSetting)) != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnAirSeatColdOnNext /* -1609955054 */:
            case R.id.btnAirSeatColdOnPrev /* -1609955053 */:
                this.bSeatCold = !this.bSeatCold;
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_SEAT_COLD_KEY, (this.bSeatCold ? 1 : 0) + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnAirSeatHotOnNext /* -1609955052 */:
            case R.id.btnAirSeatHotOnPrev /* -1609955051 */:
                this.bSeatHot = !this.bSeatHot;
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_SEAT_HOT_KEY, (this.bSeatHot ? 1 : 0) + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnAirWheelHotOnNext /* -1609955049 */:
            case R.id.btnAirWheelHotOnPrev /* -1609955048 */:
                this.bWheelHot = !this.bWheelHot;
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_WHEEL_HOT_KEY, (this.bWheelHot ? 1 : 0) + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnCarFrontCameraNext /* -1609954995 */:
            case R.id.btnCarFrontCameraPrev /* -1609954994 */:
                stBasicInfo stbasicinfo = this.m_stBasicInfo;
                stbasicinfo.bFrontCameraDevStatus = !stbasicinfo.bFrontCameraDevStatus;
                sendConsoleCmd(EventUtils.CARTYPE_BENZ_ML_LO, this.m_stBasicInfo.bFrontCameraDevStatus ? 1 : 0);
                break;
            case R.id.btnChangeNext0 /* -1609954983 */:
                int i = this.m_stBasicInfo.bBASS + 1;
                sendConsoleCmd(EventUtils.CARTYPE_CHEVROLET_KEPAQI_LO, i <= 14 ? i : 14);
                break;
            case R.id.btnChangeNext1 /* -1609954982 */:
                int i2 = this.m_stBasicInfo.bMIDDLE + 1;
                sendConsoleCmd(EventUtils.CARTYPE_TOYOTA_FORTUNE_HI, i2 <= 14 ? i2 : 14);
                break;
            case R.id.btnChangeNext2 /* -1609954971 */:
                int i3 = this.m_stBasicInfo.bTREBLE + 1;
                sendConsoleCmd(EventUtils.CARTYPE_TOYOTA_FORTUNE_LO, i3 <= 14 ? i3 : 14);
                break;
            case R.id.btnChangeNext3 /* -1609954960 */:
                int i4 = this.m_stBasicInfo.bFAD + 1;
                sendConsoleCmd(EventUtils.CARTYPE_CHEVROLET_KEPAQI_HI, i4 <= 14 ? i4 : 14);
                break;
            case R.id.btnChangeNext4 /* -1609954951 */:
                int i5 = this.m_stBasicInfo.bBAL + 1;
                sendConsoleCmd(EventUtils.CARTYPE_OLD_TEANA_LO, i5 <= 14 ? i5 : 14);
                break;
            case R.id.btnChangeNext5 /* -1609954950 */:
                int i6 = this.m_stBasicInfo.bSpeedCompensatedVolume + 1 + 1;
                sendConsoleCmd(EventUtils.CARTYPE_OLD_TEANA_HI, i6 <= 4 ? i6 : 4);
                break;
            case R.id.btnChangeNext6 /* -1609954949 */:
                int i7 = this.m_stBasicInfo.bSoundMode + 1 + 1;
                sendConsoleCmd(EventUtils.CARTYPE_PAJIELUO_SPORT, i7 <= 2 ? i7 : 2);
                break;
            case R.id.btnChangePrev0 /* -1609954928 */:
                int i8 = this.m_stBasicInfo.bBASS - 1;
                sendConsoleCmd(EventUtils.CARTYPE_CHEVROLET_KEPAQI_LO, i8 >= 0 ? i8 : 0);
                break;
            case R.id.btnChangePrev1 /* -1609954927 */:
                int i9 = this.m_stBasicInfo.bMIDDLE - 1;
                sendConsoleCmd(EventUtils.CARTYPE_TOYOTA_FORTUNE_HI, i9 >= 0 ? i9 : 0);
                break;
            case R.id.btnChangePrev2 /* -1609954916 */:
                int i10 = this.m_stBasicInfo.bTREBLE - 1;
                sendConsoleCmd(EventUtils.CARTYPE_TOYOTA_FORTUNE_LO, i10 >= 0 ? i10 : 0);
                break;
            case R.id.btnChangePrev3 /* -1609954905 */:
                int i11 = this.m_stBasicInfo.bFAD - 1;
                sendConsoleCmd(EventUtils.CARTYPE_CHEVROLET_KEPAQI_HI, i11 >= 0 ? i11 : 0);
                break;
            case R.id.btnChangePrev4 /* -1609954896 */:
                int i12 = this.m_stBasicInfo.bBAL - 1;
                sendConsoleCmd(EventUtils.CARTYPE_OLD_TEANA_LO, i12 >= 0 ? i12 : 0);
                break;
            case R.id.btnChangePrev5 /* -1609954895 */:
                int i13 = (this.m_stBasicInfo.bSpeedCompensatedVolume + 1) - 1;
                sendConsoleCmd(EventUtils.CARTYPE_OLD_TEANA_HI, i13 >= 1 ? i13 : 1);
                break;
            case R.id.btnChangePrev6 /* -1609954894 */:
                int i14 = (this.m_stBasicInfo.bSoundMode + 1) - 1;
                sendConsoleCmd(EventUtils.CARTYPE_PAJIELUO_SPORT, i14 >= 1 ? i14 : 1);
                break;
            case R.id.btnNextAirBag /* -1609954684 */:
                int i15 = this.bAirBag + 1;
                this.bAirBag = i15;
                if (i15 > 2) {
                    this.bAirBag = 2;
                }
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnNextRadarAssistState /* -1609954662 */:
            case R.id.btnPrevRadarAssistState /* -1609954571 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 21});
                break;
            case R.id.btnPassengerAirbagNext /* -1609954635 */:
            case R.id.btnPassengerAirbagPrev /* -1609954634 */:
                this.bPassengerAirbag = !this.bPassengerAirbag;
                this.mProvider.updateRecord(SysProviderOpt.SYS_PASSENGER_AIRBAG_LIGHT_AIR_PANEL_KEY, (this.bPassengerAirbag ? 1 : 0) + "");
                OnRefreshCarSetInofo();
                break;
            case R.id.btnPrevAirBag /* -1609954593 */:
                int i16 = this.bAirBag - 1;
                this.bAirBag = i16;
                if (i16 < 0) {
                    this.bAirBag = 0;
                }
                this.mProvider.updateRecord(SysProviderOpt.SYS_AIR_BAG_LIGHT_KEY, this.bAirBag + "");
                OnRefreshCarSetInofo();
                break;
        }
    }

    public void sendConsoleCmd(int cmd, int val) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) val});
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        getContext().sendBroadcast(intent);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentFordF150Set.this.mhandler.sendMessage(FragmentFordF150Set.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 3 || this.mCarType == 4 || this.mCarType == 238 || this.mCarType == 237 || this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185)) {
            this.m_stBasicInfo = FordXPCan.GetstBasicInfo();
        } else {
            this.m_stBasicInfo = FordF150Can.GetstBasicInfoInfo();
        }
    }

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if ((getActivity() == null && this.mView == null) || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        if (getActivity() == null && this.mView == null) {
            return;
        }
        if (this.m_stBasicInfo.bBASS < 7) {
            str = (this.m_stBasicInfo.bBASS - 7) + "";
        } else {
            str = "+" + (this.m_stBasicInfo.bBASS - 7);
        }
        WgtSetText(R.id.tvItemName0, str);
        if (this.m_stBasicInfo.bMIDDLE < 7) {
            str2 = (this.m_stBasicInfo.bMIDDLE - 7) + "";
        } else {
            str2 = "+" + (this.m_stBasicInfo.bMIDDLE - 7);
        }
        WgtSetText(R.id.tvItemName1, str2);
        if (this.m_stBasicInfo.bTREBLE < 7) {
            str3 = (this.m_stBasicInfo.bTREBLE - 7) + "";
        } else {
            str3 = "+" + (this.m_stBasicInfo.bTREBLE - 7);
        }
        WgtSetText(R.id.tvItemName2, str3);
        if (this.m_stBasicInfo.bFAD < 7) {
            str4 = (this.m_stBasicInfo.bFAD - 7) + "";
        } else {
            str4 = "+" + (this.m_stBasicInfo.bFAD - 7);
        }
        WgtSetText(R.id.tvItemName3, str4);
        if (this.m_stBasicInfo.bBAL < 7) {
            str5 = (this.m_stBasicInfo.bBAL - 7) + "";
        } else {
            str5 = "+" + (this.m_stBasicInfo.bBAL - 7);
        }
        WgtSetText(R.id.tvItemName4, str5);
        int i = this.m_stBasicInfo.bSpeedCompensatedVolume;
        if (i == 1) {
            str6 = "low";
        } else if (i != 2) {
            str6 = i != 3 ? "off" : "high";
        } else {
            str6 = "medium";
        }
        WgtSetText(R.id.tvItemName5, str6);
        WgtSetText(R.id.tvItemName6, this.m_stBasicInfo.bSoundMode != 1 ? "stereo" : "surround");
        if (this.m_stBasicInfo.bFrontCameraDevStatus) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvCarFrontCamera, string);
        if (this.bWheelHot) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAirWheelHotOn, string2);
        if (this.bSeatCold) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAirSeatColdOn, string3);
        if (this.bSeatHot) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAirSeatHotOn, string4);
        int i2 = this.bAirBag;
        if (i2 == 1) {
            string5 = getString(R.string.lbl_airbag) + "-1";
        } else if (i2 == 2) {
            string5 = getString(R.string.lbl_airbag) + "-2";
        } else {
            string5 = getString(R.string.lbl_Invalid);
        }
        WgtSetText(R.id.TvAirBag, string5);
        if (this.m_stBasicInfo.bRadarAssistDisabledState) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvRadarAssistState, string6);
        if (this.bPassengerAirbag) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvPassengerAirbag, string7);
    }
}
