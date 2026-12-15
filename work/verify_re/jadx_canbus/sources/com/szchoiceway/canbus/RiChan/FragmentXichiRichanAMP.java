package com.szchoiceway.canbus.RiChan;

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
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiRichanAMP extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiRichanAMP";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiRichanAMP.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXichiRichanAMP.this.GetstBasicInfoInfo();
            FragmentXichiRichanAMP.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 19);
        sendQToCan((byte) 48);
        sendQToCan((byte) 51);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-15, 1, 1};
        bArr[2] = byItem;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_teana_amp_set_xinchi, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_AutoInteriorIllumination, R.id.BtnNext_AutoInteriorIllumination, R.id.BtnPrev_LightSensitivity, R.id.BtnNext_LightSensitivity, R.id.BtnPrev_SpeedSensingWiperInterval, R.id.BtnNext_SpeedSensingWiperInterval, R.id.BtnPrev_IntelligentKeyLockUnlock, R.id.BtnNext_IntelligentKeyLockUnlock, R.id.BtnPrev_LightOffdelay, R.id.BtnNext_LightOffdelay, R.id.BtnNext_Reset};
        for (int i = 0; i < 29; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_AutoInteriorIllumination /* -1609957151 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 2, 1});
                break;
            case R.id.BtnNext_IntelligentKeyLockUnlock /* -1609957053 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 7, 1});
                break;
            case R.id.BtnNext_LightOffdelay /* -1609957033 */:
                int i = m_stBasicInfo.iLightOffdelay + 1;
                if (i > 7) {
                    i = 7;
                }
                SendCmdLstToCanbus(new byte[]{-105, 2, 4, (byte) i});
                break;
            case R.id.BtnNext_LightSensitivity /* -1609957032 */:
                int i2 = m_stBasicInfo.iLightSensitivity + 1;
                if (i2 > 3) {
                    i2 = 3;
                }
                SendCmdLstToCanbus(new byte[]{-105, 2, 3, (byte) i2});
                break;
            case R.id.BtnNext_Reset /* -1609956983 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 8, 1});
                break;
            case R.id.BtnNext_SpeedSensingWiperInterval /* -1609956967 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 5, 1});
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 1, 0});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 3, 0});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 5, 0});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 7, 0});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 9, 0});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 11, 0});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 15, 0});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 13, 0});
                break;
            case R.id.BtnPrev_AutoInteriorIllumination /* -1609956680 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 2, 0});
                break;
            case R.id.BtnPrev_IntelligentKeyLockUnlock /* -1609956587 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 7, 0});
                break;
            case R.id.BtnPrev_LightOffdelay /* -1609956567 */:
                int i3 = m_stBasicInfo.iLightOffdelay - 1;
                if (i3 < 0) {
                    i3 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-105, 2, 4, (byte) i3});
                break;
            case R.id.BtnPrev_LightSensitivity /* -1609956566 */:
                int i4 = m_stBasicInfo.iLightSensitivity - 1;
                if (i4 < 0) {
                    i4 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-105, 2, 3, (byte) i4});
                break;
            case R.id.BtnPrev_SpeedSensingWiperInterval /* -1609956501 */:
                SendCmdLstToCanbus(new byte[]{-105, 2, 5, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 2, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 4, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 6, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 8, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 10, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 12, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 15, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                SendCmdLstToCanbus(new byte[]{M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 2, 14, 0});
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = XCRichanTEANACan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String str;
        String string4;
        WgtSetText(R.id.TvMileagemay, m_stBasicInfo.iMileagemay + " KM");
        if (m_stBasicInfo.bAutoInteriorIllumination) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoInteriorIllumination, string);
        if (m_stBasicInfo.bSpeedSensingWiperInterval) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvSpeedSensingWiperInterval, string2);
        if (m_stBasicInfo.bIntelligentKeyLockUnlock) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvIntelligentKeyLockUnlock, string3);
        WgtSetText(R.id.TvLightSensitivity, m_stBasicInfo.iLightSensitivity + "");
        if (m_stBasicInfo.iLightOffdelay == 1) {
            str = "30 S";
        } else if (m_stBasicInfo.iLightOffdelay == 2) {
            str = "45 S";
        } else if (m_stBasicInfo.iLightOffdelay == 3) {
            str = "60 S";
        } else if (m_stBasicInfo.iLightOffdelay == 4) {
            str = "90 S";
        } else if (m_stBasicInfo.iLightOffdelay == 5) {
            str = "120 S";
        } else if (m_stBasicInfo.iLightOffdelay == 6) {
            str = "150 S";
        } else {
            str = m_stBasicInfo.iLightOffdelay == 7 ? "180 S" : "0 S";
        }
        WgtSetText(R.id.TvLightOffdelay, str);
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.bVOLUME + "");
        WgtSetText(R.id.ZhongkongSet1, m_stBasicInfo.bBASS + "");
        WgtSetText(R.id.ZhongkongSet2, m_stBasicInfo.bTREBLE + "");
        WgtSetText(R.id.ZhongkongSet3, m_stBasicInfo.bBAL + "");
        WgtSetText(R.id.ZhongkongSet4, m_stBasicInfo.bFAD + "");
        WgtSetText(R.id.ZhongkongSet5, m_stBasicInfo.bSpeedCompensatedVolume + "");
        if (m_stBasicInfo.bBOSECenterpoint) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet6, string4);
        WgtSetText(R.id.ZhongkongSet7, m_stBasicInfo.bSurroundVolume + "");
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
