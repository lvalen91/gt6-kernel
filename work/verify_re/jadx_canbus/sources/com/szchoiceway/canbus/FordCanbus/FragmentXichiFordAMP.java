package com.szchoiceway.canbus.FordCanbus;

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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiFordAMP extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiFordAMP";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentXichiFordAMP.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXichiFordAMP.this.GetstBasicInfoInfo();
            FragmentXichiFordAMP.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 112);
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
        View viewInflate = inflater.inflate(R.layout.fragment_ford_amp_set_xinchi, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_distance_unit, R.id.BtnNext_distance_unit, R.id.BtnPrev_lan_setting, R.id.BtnNext_lan_setting, R.id.BtnPrev_temperature_unit, R.id.BtnNext_temperature_unit};
        for (int i = 0; i < 28; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                m_stBasicInfo.iAmpVol++;
                if (m_stBasicInfo.iAmpVol > 30) {
                    m_stBasicInfo.iAmpVol = 30;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                m_stBasicInfo.iBASS++;
                if (m_stBasicInfo.iBASS > 17) {
                    m_stBasicInfo.iBASS = 17;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                m_stBasicInfo.bResetEffect = true;
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                m_stBasicInfo.iMID++;
                if (m_stBasicInfo.iMID > 17) {
                    m_stBasicInfo.iMID = 17;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                m_stBasicInfo.iTRE++;
                if (m_stBasicInfo.iTRE > 17) {
                    m_stBasicInfo.iTRE = 17;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                m_stBasicInfo.iBAL++;
                if (m_stBasicInfo.iBAL > 17) {
                    m_stBasicInfo.iBAL = 17;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                m_stBasicInfo.iFAD++;
                if (m_stBasicInfo.iFAD > 17) {
                    m_stBasicInfo.iFAD = 17;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                m_stBasicInfo.iAdaptiveSpeed++;
                if (m_stBasicInfo.iAdaptiveSpeed > 3) {
                    m_stBasicInfo.iAdaptiveSpeed = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                m_stBasicInfo.iSoundEffect++;
                if (m_stBasicInfo.iSoundEffect > 1) {
                    m_stBasicInfo.iSoundEffect = 1;
                }
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                m_stBasicInfo.bAmpMute = true;
                sendAmpInfo();
                break;
            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                m_stBasicInfo.bResetAll = true;
                sendAmpInfo();
                break;
            case R.id.BtnNext_distance_unit /* -1609956849 */:
                sendCarSet(82, 1);
                break;
            case R.id.BtnNext_lan_setting /* -1609956848 */:
                sendCarSet(83, 8);
                break;
            case R.id.BtnNext_temperature_unit /* -1609956847 */:
                sendCarSet(84, 1);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                m_stBasicInfo.iAmpVol--;
                if (m_stBasicInfo.iAmpVol < 0) {
                    m_stBasicInfo.iAmpVol = 0;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                m_stBasicInfo.iBASS--;
                if (m_stBasicInfo.iBASS < 3) {
                    m_stBasicInfo.iBASS = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                m_stBasicInfo.bResetEffect = false;
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                m_stBasicInfo.iMID--;
                if (m_stBasicInfo.iMID < 3) {
                    m_stBasicInfo.iMID = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                m_stBasicInfo.iTRE--;
                if (m_stBasicInfo.iTRE < 3) {
                    m_stBasicInfo.iTRE = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                m_stBasicInfo.iBAL--;
                if (m_stBasicInfo.iBAL < 3) {
                    m_stBasicInfo.iBAL = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                m_stBasicInfo.iFAD--;
                if (m_stBasicInfo.iFAD < 3) {
                    m_stBasicInfo.iFAD = 3;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                m_stBasicInfo.iAdaptiveSpeed--;
                if (m_stBasicInfo.iAdaptiveSpeed < 0) {
                    m_stBasicInfo.iAdaptiveSpeed = 0;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                m_stBasicInfo.iSoundEffect--;
                if (m_stBasicInfo.iSoundEffect < 0) {
                    m_stBasicInfo.iSoundEffect = 0;
                }
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                m_stBasicInfo.bAmpMute = false;
                sendAmpInfo();
                break;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                m_stBasicInfo.bResetAll = false;
                sendAmpInfo();
                break;
            case R.id.BtnPrev_distance_unit /* -1609956384 */:
                sendCarSet(82, 0);
                break;
            case R.id.BtnPrev_lan_setting /* -1609956383 */:
                sendCarSet(83, 1);
                break;
            case R.id.BtnPrev_temperature_unit /* -1609956382 */:
                sendCarSet(84, 0);
                break;
        }
        OnRefreshCarSetInofo();
    }

    private void sendCarSet(int key, int value) {
        byte[] bArr = {-105, 2, 0, 0};
        bArr[2] = (byte) key;
        bArr[3] = (byte) value;
        SendCmdLstToCanbus(bArr);
    }

    private void sendAmpInfo() {
        byte[] bArr = {-109, 7, 0, 0, 0, 0, 0, 0, 0};
        bArr[2] = (byte) m_stBasicInfo.iAmpVol;
        if (m_stBasicInfo.bAmpMute) {
            bArr[2] = (byte) (bArr[2] | 128);
        }
        bArr[3] = (byte) m_stBasicInfo.iBAL;
        bArr[4] = (byte) m_stBasicInfo.iFAD;
        bArr[5] = (byte) m_stBasicInfo.iBASS;
        bArr[6] = (byte) m_stBasicInfo.iMID;
        bArr[7] = (byte) m_stBasicInfo.iTRE;
        bArr[8] = (byte) m_stBasicInfo.iAdaptiveSpeed;
        bArr[8] = (byte) (bArr[8] | (m_stBasicInfo.iSoundEffect << 2));
        if (m_stBasicInfo.bResetEffect) {
            bArr[8] = (byte) (bArr[8] | 64);
        }
        if (m_stBasicInfo.bResetAll) {
            bArr[8] = (byte) (bArr[8] | 128);
        }
        SendCmdLstToCanbus(bArr);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = XinChiFordCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String string;
        String string2;
        if (getActivity() == null && this.mView == null) {
            return;
        }
        WgtSetText(R.id.Tvdistance_unit, m_stBasicInfo.bMileUnit ? "mile" : "Km");
        WgtSetText(R.id.Tvlan_setting, m_stBasicInfo.iLanguage == 8 ? "简体中文" : "English");
        WgtSetText(R.id.Tvtemperature_unit, m_stBasicInfo.bTempUnit ? "°F" : "°C");
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iAmpVol + "");
        WgtSetText(R.id.ZhongkongSet1, (m_stBasicInfo.iBASS - 10) + "");
        WgtSetText(R.id.ZhongkongSet2, (m_stBasicInfo.iMID - 10) + "");
        WgtSetText(R.id.ZhongkongSet3, (m_stBasicInfo.iTRE - 10) + "");
        int i = m_stBasicInfo.iBAL - 10;
        if (i > 0) {
            str = "R" + i;
        } else if (i < 0) {
            str = "L" + Math.abs(i);
        } else {
            str = i + "";
        }
        WgtSetText(R.id.ZhongkongSet4, str);
        int i2 = m_stBasicInfo.iFAD - 10;
        if (i2 > 0) {
            str2 = "F" + i2;
        } else if (i2 < 0) {
            str2 = "R" + Math.abs(i2);
        } else {
            str2 = i2 + "";
        }
        WgtSetText(R.id.ZhongkongSet5, str2);
        int i3 = m_stBasicInfo.iAdaptiveSpeed;
        if (i3 == 1) {
            string = getString(R.string.lbl_lo);
        } else if (i3 != 2) {
            string = i3 != 3 ? "OFF" : getString(R.string.lbl_hi);
        } else {
            string = getString(R.string.lbl_mi);
        }
        WgtSetText(R.id.ZhongkongSet6, string);
        if (m_stBasicInfo.iSoundEffect == 1) {
            string2 = getString(R.string.lbl_surround_sound);
        } else {
            string2 = getString(R.string.lbl_stereo);
        }
        WgtSetText(R.id.ZhongkongSet7, string2);
        WgtSetText(R.id.ZhongkongSet8, m_stBasicInfo.bAmpMute ? getString(R.string.lbl_on) : getString(R.string.lbl_Off));
        WgtSetText(R.id.ZhongkongSet9, m_stBasicInfo.bResetAll ? getString(R.string.lbl_on) : getString(R.string.lbl_Off));
        WgtSetText(R.id.ZhongkongSet10, m_stBasicInfo.bResetEffect ? getString(R.string.lbl_on) : getString(R.string.lbl_Off));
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
