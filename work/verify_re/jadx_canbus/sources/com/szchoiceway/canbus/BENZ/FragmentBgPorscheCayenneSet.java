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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBgPorscheCayenneSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentBgPorscheCayenneSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = true;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentBgPorscheCayenneSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBgPorscheCayenneSet.this.GetstBasicInfoInfo();
            FragmentBgPorscheCayenneSet.this.LoadCanSndSet();
            FragmentBgPorscheCayenneSet.this.OnRefreshCarSetInofo();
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.FragmentBgPorscheCayenneSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentBgPorscheCayenneSet.TAG, "Thread run");
                    FragmentBgPorscheCayenneSet.this.LoadCanSndSet();
                    FragmentBgPorscheCayenneSet.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
            return;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_bg_porschecayenne_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                m_stBasicInfo.iMainVol++;
                if (m_stBasicInfo.iMainVol > 40) {
                    m_stBasicInfo.iMainVol = 40;
                }
                byte[] bArr = {-123, 2, 1, 0};
                bArr[3] = (byte) m_stBasicInfo.iMainVol;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                m_stBasicInfo.iBALVol++;
                if (m_stBasicInfo.iBALVol > 6) {
                    m_stBasicInfo.iBALVol = 6;
                }
                byte[] bArr2 = {-123, 2, 4, 0};
                bArr2[3] = (byte) m_stBasicInfo.iBALVol;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                m_stBasicInfo.iFADVol++;
                if (m_stBasicInfo.iFADVol > 6) {
                    m_stBasicInfo.iFADVol = 6;
                }
                byte[] bArr3 = {-123, 2, 5, 0};
                bArr3[3] = (byte) m_stBasicInfo.iFADVol;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                m_stBasicInfo.iBassVol++;
                if (m_stBasicInfo.iBassVol > 6) {
                    m_stBasicInfo.iBassVol = 6;
                }
                byte[] bArr4 = {-123, 2, 2, 0};
                bArr4[3] = (byte) m_stBasicInfo.iBassVol;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                m_stBasicInfo.iTrebleVol++;
                if (m_stBasicInfo.iTrebleVol > 6) {
                    m_stBasicInfo.iTrebleVol = 6;
                }
                byte[] bArr5 = {-123, 2, 3, 0};
                bArr5[3] = (byte) m_stBasicInfo.iBassVol;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                m_stBasicInfo.byMuteOn++;
                if (m_stBasicInfo.byMuteOn > 1) {
                    m_stBasicInfo.byMuteOn = 1;
                }
                byte[] bArr6 = {-123, 2, 6, 0};
                bArr6[3] = (byte) (m_stBasicInfo.byMuteOn == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                m_stBasicInfo.byLoopbacksoundVal++;
                if (m_stBasicInfo.byLoopbacksoundVal > 1) {
                    m_stBasicInfo.byLoopbacksoundVal = 1;
                }
                byte[] bArr7 = {-123, 2, 7, 0};
                bArr7[3] = (byte) (m_stBasicInfo.byLoopbacksoundVal == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                m_stBasicInfo.byAudioPilot++;
                if (m_stBasicInfo.byAudioPilot > 1) {
                    m_stBasicInfo.byAudioPilot = 1;
                }
                byte[] bArr8 = {-123, 2, 9, 0};
                bArr8[3] = (byte) (m_stBasicInfo.byAudioPilot == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                m_stBasicInfo.iMainVol--;
                if (m_stBasicInfo.iMainVol < 0) {
                    m_stBasicInfo.iMainVol = 0;
                }
                byte[] bArr9 = {-123, 2, 1, 0};
                bArr9[3] = (byte) m_stBasicInfo.iMainVol;
                SendCmdLstToCanbus(bArr9);
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                m_stBasicInfo.iBALVol--;
                if (m_stBasicInfo.iBALVol < -6) {
                    m_stBasicInfo.iBALVol = -6;
                }
                byte[] bArr10 = {-123, 2, 4, 0};
                bArr10[3] = (byte) m_stBasicInfo.iBALVol;
                SendCmdLstToCanbus(bArr10);
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                m_stBasicInfo.iFADVol--;
                if (m_stBasicInfo.iFADVol < -6) {
                    m_stBasicInfo.iFADVol = -6;
                }
                byte[] bArr11 = {-123, 2, 5, 0};
                bArr11[3] = (byte) m_stBasicInfo.iFADVol;
                SendCmdLstToCanbus(bArr11);
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                m_stBasicInfo.iBassVol--;
                if (m_stBasicInfo.iBassVol < -6) {
                    m_stBasicInfo.iBassVol = -6;
                }
                byte[] bArr12 = {-123, 2, 2, 0};
                bArr12[3] = (byte) m_stBasicInfo.iBassVol;
                SendCmdLstToCanbus(bArr12);
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                m_stBasicInfo.iTrebleVol--;
                if (m_stBasicInfo.iTrebleVol < -6) {
                    m_stBasicInfo.iTrebleVol = -6;
                }
                byte[] bArr13 = {-123, 2, 3, 0};
                bArr13[3] = (byte) m_stBasicInfo.iBassVol;
                SendCmdLstToCanbus(bArr13);
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                m_stBasicInfo.byMuteOn--;
                if (m_stBasicInfo.byMuteOn < 0) {
                    m_stBasicInfo.byMuteOn = 0;
                }
                byte[] bArr14 = {-123, 2, 6, 0};
                bArr14[3] = (byte) (m_stBasicInfo.byMuteOn == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr14);
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                m_stBasicInfo.byLoopbacksoundVal--;
                if (m_stBasicInfo.byLoopbacksoundVal < 0) {
                    m_stBasicInfo.byLoopbacksoundVal = 0;
                }
                byte[] bArr15 = {-123, 2, 7, 0};
                bArr15[3] = (byte) (m_stBasicInfo.byLoopbacksoundVal == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr15);
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                m_stBasicInfo.byAudioPilot--;
                if (m_stBasicInfo.byAudioPilot < 0) {
                    m_stBasicInfo.byAudioPilot = 0;
                }
                byte[] bArr16 = {-123, 2, 9, 0};
                bArr16[3] = (byte) (m_stBasicInfo.byAudioPilot == 1 ? 1 : 0);
                SendCmdLstToCanbus(bArr16);
                break;
        }
        SaveCanSndSet();
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        WgtSetText(R.id.TvRechargeMileage, m_stBasicInfo.iOilMile + "KM");
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iMainVol + "");
        WgtSetText(R.id.ZhongkongSet1, m_stBasicInfo.iBALVol + "");
        WgtSetText(R.id.ZhongkongSet2, m_stBasicInfo.iFADVol + "");
        WgtSetText(R.id.ZhongkongSet3, m_stBasicInfo.iBassVol + "");
        WgtSetText(R.id.ZhongkongSet4, m_stBasicInfo.iTrebleVol + "");
        if (m_stBasicInfo.byMuteOn == 1) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet5, string);
        if (m_stBasicInfo.byLoopbacksoundVal == 1) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet6, string2);
        if (m_stBasicInfo.byAudioPilot == 1) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet7, string3);
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = BgPorscheCayenneCan.GetstBasicInfo();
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

    void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + m_stBasicInfo.iMainVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + m_stBasicInfo.iBALVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + m_stBasicInfo.iFADVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + m_stBasicInfo.iBassVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + m_stBasicInfo.iTrebleVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_MUTE_ON_CAN, "" + m_stBasicInfo.byMuteOn);
            this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, "" + m_stBasicInfo.byLoopbacksoundVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_AUDIO_PILOT_CAN, "" + m_stBasicInfo.byAudioPilot);
        }
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 10);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 0);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 0);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 0);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 0);
            m_stBasicInfo.byMuteOn = this.mProvider.getRecordInteger(SysProviderOpt.SET_MUTE_ON_CAN, 0);
            m_stBasicInfo.byLoopbacksoundVal = this.mProvider.getRecordInteger(SysProviderOpt.SET_SURROUND_SOUND_CAN, 1);
            m_stBasicInfo.byAudioPilot = this.mProvider.getRecordInteger(SysProviderOpt.SET_AUDIO_PILOT_CAN, 1);
        }
    }
}
