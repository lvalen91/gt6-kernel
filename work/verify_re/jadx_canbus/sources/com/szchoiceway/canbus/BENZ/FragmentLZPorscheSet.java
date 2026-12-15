package com.szchoiceway.canbus.BENZ;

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
public class FragmentLZPorscheSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentLZPorscheSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLZPorscheSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLZPorscheSet.this.GetstBasicInfo();
            FragmentLZPorscheSet.this.OnRefreshCarSetInofo();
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
        return inflater.inflate(R.layout.fragment_porsche_set_lz, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrevInteriorLightsOffTime, R.id.BtnNextInteriorLightsOffTime, R.id.BtnPrevLightsAmbient, R.id.BtnNextLightsAmbient, R.id.BtnPrevDaytimeRunningLights, R.id.BtnNextDaytimeRunningLights, R.id.BtnPrevWiperRainSensor, R.id.BtnNextWiperRainSensor, R.id.BtnPrevRearWiper, R.id.BtnNextRearWiper, R.id.BtnPrevReversingOptions, R.id.BtnNextReversingOptions, R.id.BtnPrevDoorUnlock, R.id.BtnNextDoorUnlock, R.id.BtnPrevDoorLock, R.id.BtnNextDoorLock, R.id.BtnPrevComfortEntry, R.id.BtnNextComfortEntry, R.id.BtnPrevAirVentPanel, R.id.BtnNextAirVentPanel, R.id.BtnPrevAutoAirCirc, R.id.BtnNextAutoAirCirc, R.id.BtnPrevClimateStyle, R.id.BtnNextClimateStyle, R.id.BtnPrevExteriorLightsOffTime, R.id.BtnNextExteriorLightsOffTime};
        for (int i = 0; i < 26; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNextAirVentPanel /* -1609957289 */:
            case R.id.BtnPrevAirVentPanel /* -1609956813 */:
                stBasicInfo stbasicinfo = m_stBasicInfo;
                stbasicinfo.bAirVentPanel = !stbasicinfo.bAirVentPanel;
                byte[] bArr = {-58, 2, 9, 0};
                bArr[3] = m_stBasicInfo.bAirVentPanel ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNextAutoAirCirc /* -1609957281 */:
            case R.id.BtnPrevAutoAirCirc /* -1609956805 */:
                stBasicInfo stbasicinfo2 = m_stBasicInfo;
                stbasicinfo2.bAirAutoAirCirc = !stbasicinfo2.bAirAutoAirCirc;
                byte[] bArr2 = {-58, 2, 11, 0};
                bArr2[3] = m_stBasicInfo.bAirAutoAirCirc ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNextClimateStyle /* -1609957262 */:
                int i = m_stBasicInfo.iAirClimateStyle + 1;
                if (i > 2) {
                    i = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 17, (byte) i});
                break;
            case R.id.BtnNextComfortEntry /* -1609957261 */:
            case R.id.BtnPrevComfortEntry /* -1609956786 */:
                stBasicInfo stbasicinfo3 = m_stBasicInfo;
                stbasicinfo3.bComfortEntry = !stbasicinfo3.bComfortEntry;
                byte[] bArr3 = {-58, 2, 10, 0};
                bArr3[3] = m_stBasicInfo.bComfortEntry ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNextDaytimeRunningLights /* -1609957257 */:
            case R.id.BtnPrevDaytimeRunningLights /* -1609956782 */:
                stBasicInfo stbasicinfo4 = m_stBasicInfo;
                stbasicinfo4.bDaytimeRunningLights = !stbasicinfo4.bDaytimeRunningLights;
                byte[] bArr4 = {-58, 2, 0, 1};
                bArr4[3] = m_stBasicInfo.bDaytimeRunningLights ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnNextDoorLock /* -1609957252 */:
                int i2 = m_stBasicInfo.bDoorLock + 1;
                if (i2 > 2) {
                    i2 = 2;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 8, (byte) i2});
                break;
            case R.id.BtnNextDoorUnlock /* -1609957251 */:
            case R.id.BtnPrevDoorUnlock /* -1609956776 */:
                stBasicInfo stbasicinfo5 = m_stBasicInfo;
                stbasicinfo5.bDoorUnlock = !stbasicinfo5.bDoorUnlock;
                byte[] bArr5 = {-58, 2, 7, 0};
                bArr5[3] = m_stBasicInfo.bDoorUnlock ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnNextExteriorLightsOffTime /* -1609957250 */:
                int i3 = m_stBasicInfo.iExteriorLightsOffTime + 1;
                if (i3 > 12) {
                    i3 = 12;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 1, (byte) i3});
                break;
            case R.id.BtnNextInteriorLightsOffTime /* -1609957235 */:
                int i4 = m_stBasicInfo.iInteriorLightsOffTime + 1;
                if (i4 > 30) {
                    i4 = 30;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 2, (byte) i4});
                break;
            case R.id.BtnNextLightsAmbient /* -1609957230 */:
                int i5 = m_stBasicInfo.iLightsAmbient + 1;
                if (i5 > 10) {
                    i5 = 10;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 3, (byte) i5});
                break;
            case R.id.BtnNextRearWiper /* -1609957210 */:
            case R.id.BtnPrevRearWiper /* -1609956737 */:
                stBasicInfo stbasicinfo6 = m_stBasicInfo;
                stbasicinfo6.bRearWiper = !stbasicinfo6.bRearWiper;
                byte[] bArr6 = {-58, 2, 5, 0};
                bArr6[3] = m_stBasicInfo.bRearWiper ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnNextReversingOptions /* -1609957200 */:
            case R.id.BtnPrevReversingOptions /* -1609956728 */:
                stBasicInfo stbasicinfo7 = m_stBasicInfo;
                stbasicinfo7.bReversingOptionsLoweringMirror = !stbasicinfo7.bReversingOptionsLoweringMirror;
                byte[] bArr7 = {-58, 2, 6, 0};
                bArr7[3] = m_stBasicInfo.bReversingOptionsLoweringMirror ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnNextWiperRainSensor /* -1609957180 */:
            case R.id.BtnPrevWiperRainSensor /* -1609956708 */:
                stBasicInfo stbasicinfo8 = m_stBasicInfo;
                stbasicinfo8.bWiperRainSensor = !stbasicinfo8.bWiperRainSensor;
                byte[] bArr8 = {-58, 2, 4, 0};
                bArr8[3] = m_stBasicInfo.bWiperRainSensor ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.BtnPrevClimateStyle /* -1609956787 */:
                int i6 = m_stBasicInfo.iAirClimateStyle - 1;
                if (i6 < 0) {
                    i6 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 17, (byte) i6});
                break;
            case R.id.BtnPrevDoorLock /* -1609956777 */:
                int i7 = m_stBasicInfo.bDoorLock - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 8, (byte) i7});
                break;
            case R.id.BtnPrevExteriorLightsOffTime /* -1609956775 */:
                int i8 = m_stBasicInfo.iExteriorLightsOffTime - 1;
                if (i8 < 1) {
                    i8 = 1;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 1, (byte) i8});
                break;
            case R.id.BtnPrevInteriorLightsOffTime /* -1609956762 */:
                int i9 = m_stBasicInfo.iInteriorLightsOffTime - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 2, (byte) i9});
                break;
            case R.id.BtnPrevLightsAmbient /* -1609956757 */:
                int i10 = m_stBasicInfo.iLightsAmbient - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-58, 2, 3, (byte) i10});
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
        m_stBasicInfo = PorscheLZCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String str = TAG;
        Log.d(str, "****OnRefreshCarSetInofo***");
        WgtSetText(R.id.TvOilMile, m_stBasicInfo.iOilMile + " km");
        WgtSetText(R.id.TvTotalMile, m_stBasicInfo.iTotalMile + " km");
        WgtSetText(R.id.TvInteriorLightsOffTime, String.format(Locale.US, "%1d", Integer.valueOf(m_stBasicInfo.iInteriorLightsOffTime * 10)) + "s");
        WgtSetText(R.id.TvLightsAmbient, String.format(Locale.US, "%1d", Integer.valueOf(m_stBasicInfo.iLightsAmbient * 10)) + "%");
        if (m_stBasicInfo.bDaytimeRunningLights) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDaytimeRunningLights, string);
        if (m_stBasicInfo.bWiperRainSensor) {
            string2 = getString(R.string.lbl_jly_can_item_title25);
        } else {
            string2 = getString(R.string.lbl_auto);
        }
        WgtSetText(R.id.TvWiperRainSensor, string2);
        if (m_stBasicInfo.bRearWiper) {
            string3 = getString(R.string.lbl_jly_can_item_title25);
        } else {
            string3 = getString(R.string.lbl_auto);
        }
        WgtSetText(R.id.TvRearWiper, string3);
        if (m_stBasicInfo.bReversingOptionsLoweringMirror) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvReversingOptions, string4);
        if (m_stBasicInfo.bDoorUnlock) {
            string5 = getString(R.string.lb_driver_door);
        } else {
            string5 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.TvDoorUnlock, string5);
        if (m_stBasicInfo.bDoorLock == 1) {
            string6 = getString(R.string.lbl_jly_can_item_title19);
        } else if (m_stBasicInfo.bDoorLock == 2) {
            string6 = getString(R.string.lbl_jly_can_item_title20);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvDoorLock, string6);
        if (m_stBasicInfo.bComfortEntry) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvComfortEntry, string7);
        if (m_stBasicInfo.bAirVentPanel) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAirVentPanel, string8);
        if (m_stBasicInfo.bAirAutoAirCirc) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvAutoAirCirc, string9);
        if (m_stBasicInfo.iAirClimateStyle == 1) {
            string10 = getString(R.string.lbl_normal);
        } else if (m_stBasicInfo.iAirClimateStyle == 2) {
            string10 = getString(R.string.lbl_jly_can_item_title3);
        } else {
            string10 = getString(R.string.lbl_jly_can_item_title2);
        }
        WgtSetText(R.id.TvClimateStyle, string10);
        Log.i(str, "m_stBasicInfo.iExteriorLightsOffTime = " + m_stBasicInfo.iExteriorLightsOffTime);
        WgtSetText(R.id.TvExteriorLightsOffTime, String.format(Locale.US, "%1d", Integer.valueOf(m_stBasicInfo.iExteriorLightsOffTime * 10)) + "s");
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
}
