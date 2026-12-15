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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentRX5Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentRX5Set";
    private View mView = null;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentRX5Set.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentRX5Set.this.GetstBasicInfo();
            FragmentRX5Set.this.OnRefreshCarSetInofo();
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
        if (this.mAirSupplierID == 1) {
            SendCmdLstToCanbus(new byte[]{-112, 1, 102});
        } else {
            sendQToCan((byte) 38, (byte) 0);
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_rwrx5_console_item, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.btnTpmsCalibration};
        for (int i = 0; i < 13; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mAirSupplierID == 1) {
            WgtSetShowHide(R.id.TvSet4, true);
            WgtSetShowHide(R.id.BtnPrev_ZhongkongSet4, true);
            WgtSetShowHide(R.id.ZhongkongSet4, true);
            WgtSetShowHide(R.id.BtnNext_ZhongkongSet4, true);
            WgtSetShowHide(R.id.TvSet5, true);
            WgtSetShowHide(R.id.BtnPrev_ZhongkongSet5, true);
            WgtSetShowHide(R.id.ZhongkongSet5, true);
            WgtSetShowHide(R.id.BtnNext_ZhongkongSet5, true);
            return;
        }
        WgtSetShowHide(R.id.TvSet4, false);
        WgtSetShowHide(R.id.BtnPrev_ZhongkongSet4, false);
        WgtSetShowHide(R.id.ZhongkongSet4, false);
        WgtSetShowHide(R.id.BtnNext_ZhongkongSet4, false);
        WgtSetShowHide(R.id.TvSet5, false);
        WgtSetShowHide(R.id.BtnPrev_ZhongkongSet5, false);
        WgtSetShowHide(R.id.ZhongkongSet5, false);
        WgtSetShowHide(R.id.BtnNext_ZhongkongSet5, false);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                m_stBasicInfo.bFollowGohome = !m_stBasicInfo.bFollowGohome;
                boolean z = m_stBasicInfo.bFollowGohome;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 0, z ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, z ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                m_stBasicInfo.bSearchCarIndi = !m_stBasicInfo.bSearchCarIndi;
                boolean z2 = m_stBasicInfo.bSearchCarIndi;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 1, z2 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, z2 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                m_stBasicInfo.bRemoteUnlockMode = !m_stBasicInfo.bRemoteUnlockMode;
                boolean z3 = m_stBasicInfo.bRemoteUnlockMode;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 2, z3 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, z3 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                m_stBasicInfo.bSmartUnlockNear = !m_stBasicInfo.bSmartUnlockNear;
                boolean z4 = m_stBasicInfo.bSmartUnlockNear;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 3, z4 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, z4 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                m_stBasicInfo.bEconomicdriving = !m_stBasicInfo.bEconomicdriving;
                byte[] bArr = {-120, 2, 4, 0};
                bArr[3] = m_stBasicInfo.bEconomicdriving ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                m_stBasicInfo.bSystemtone = !m_stBasicInfo.bSystemtone;
                byte[] bArr2 = {-120, 2, 6, 0};
                bArr2[3] = m_stBasicInfo.bSystemtone ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                m_stBasicInfo.bFollowGohome = !m_stBasicInfo.bFollowGohome;
                boolean z5 = m_stBasicInfo.bFollowGohome;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 0, z5 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, z5 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                m_stBasicInfo.bSearchCarIndi = !m_stBasicInfo.bSearchCarIndi;
                boolean z6 = m_stBasicInfo.bSearchCarIndi;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 1, z6 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, z6 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                m_stBasicInfo.bRemoteUnlockMode = !m_stBasicInfo.bRemoteUnlockMode;
                boolean z7 = m_stBasicInfo.bRemoteUnlockMode;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 2, z7 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, z7 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                m_stBasicInfo.bSmartUnlockNear = !m_stBasicInfo.bSmartUnlockNear;
                boolean z8 = m_stBasicInfo.bSmartUnlockNear;
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 3, z8 ? (byte) 1 : (byte) 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, z8 ? (byte) 1 : (byte) 0});
                }
                break;
            case R.id.btnTpmsCalibration /* -1609954401 */:
                if (this.mAirSupplierID == 1) {
                    SendCmdLstToCanbus(new byte[]{-120, 2, 5, 1});
                } else {
                    SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, 1});
                }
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
        String string2;
        String string3;
        getString(R.string.lb_off);
        if (m_stBasicInfo.bFollowGohome) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        String str = m_stBasicInfo.bSearchCarIndi ? "灯光和喇叭" : "仅灯光";
        Log.i(TAG, "m_stBasicInfo.bSearchCarIndi: " + m_stBasicInfo.bSearchCarIndi);
        WgtSetText(R.id.ZhongkongSet1, str);
        String str2 = "仅驾驶席";
        WgtSetText(R.id.ZhongkongSet2, (this.mAirSupplierID != 1 ? !m_stBasicInfo.bRemoteUnlockMode : m_stBasicInfo.bRemoteUnlockMode) ? "所有门" : "仅驾驶席");
        if (this.mAirSupplierID != 1 ? !m_stBasicInfo.bSmartUnlockNear : m_stBasicInfo.bSmartUnlockNear) {
            str2 = "所有门";
        }
        WgtSetText(R.id.ZhongkongSet3, str2);
        if (m_stBasicInfo.bEconomicdriving) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet4, string2);
        if (m_stBasicInfo.bSystemtone) {
            string3 = getString(R.string.lbl_big);
        } else {
            string3 = getString(R.string.lbl_small);
        }
        WgtSetText(R.id.ZhongkongSet5, string3);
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
        if (czData == null || czData.length == 0 || this.mLogoType == 136) {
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

    public void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + m_stBasicInfo.iMainVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + m_stBasicInfo.iBALVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + m_stBasicInfo.iFADVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + m_stBasicInfo.iBassVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + m_stBasicInfo.iMiddleVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + m_stBasicInfo.iTrebleVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + m_stBasicInfo.byASLVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_P_SEL_STATE_KEY, "" + m_stBasicInfo.pselState);
            this.mProvider.updateRecord(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, "" + m_stBasicInfo.byLoopbacksoundVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_MUTE_ON_CAN, "" + m_stBasicInfo.byMuteOn);
            this.mProvider.updateRecord(SysProviderOpt.SET_AMPPWRONOFF_CAN, "" + m_stBasicInfo.byAMPPwrOnoff);
        }
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.byASLVal = this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            m_stBasicInfo.pselState = this.mProvider.getRecordInteger(SysProviderOpt.SET_P_SEL_STATE_KEY, 0);
            m_stBasicInfo.byLoopbacksoundVal = this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
            m_stBasicInfo.byMuteOn = this.mProvider.getRecordInteger(SysProviderOpt.SET_MUTE_ON_CAN, 0);
            m_stBasicInfo.byAMPPwrOnoff = this.mProvider.getRecordInteger(SysProviderOpt.SET_AMPPWRONOFF_CAN, 0);
        }
    }

    public boolean needSaveAmpInfo() {
        if (this.mCustomerType == 13 || this.mCustomerType == 60 || this.mCustomerType == 52) {
            return this.mLogoType == 23 || this.mLogoType == 21 || this.mLogoType == 22 || this.mLogoType == 170 || this.mLogoType == 169 || this.mLogoType == 168 || this.mLogoType == 167 || this.mLogoType == 166 || this.mLogoType == 25 || this.mLogoType == 24 || this.mLogoType == 43 || this.mLogoType == 42 || this.mLogoType == 74 || this.mLogoType == 73 || this.mLogoType == 75 || this.mLogoType == 255 || this.mLogoType == 239 || this.mLogoType == 174 || this.mLogoType == 175 || this.mLogoType == 226 || this.mLogoType == 227 || this.mLogoType == 84 || this.mLogoType == 85 || this.mLogoType == 44 || this.mLogoType == 234 || this.mLogoType == 233;
        }
        return false;
    }
}
