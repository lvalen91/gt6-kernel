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
public class FragmentCrownOldAmp extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentCrownOldAmp";
    private View mView = null;
    private boolean mInitVar = true;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentCrownOldAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentCrownOldAmp.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        m_stBasicInfo.iVolume = 20;
        m_stBasicInfo.iBalance = 10;
        m_stBasicInfo.iFader = 10;
        m_stBasicInfo.iBass = 10;
        m_stBasicInfo.iMiddle = 10;
        m_stBasicInfo.iTreble = 10;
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.FragmentCrownOldAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentCrownOldAmp.TAG, "Thread run");
                    FragmentCrownOldAmp.this.LoadCanSndSet();
                    FragmentCrownOldAmp.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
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
        return inflater.inflate(R.layout.fragment_crown_old_amp, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5};
        for (int i = 0; i < 12; i++) {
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
                m_stBasicInfo.iVolume++;
                if (m_stBasicInfo.iVolume > 63) {
                    m_stBasicInfo.iVolume = 63;
                }
                Log.i(TAG, "onClick: volume" + m_stBasicInfo.iVolume);
                sendOldCrownAmp();
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                m_stBasicInfo.iBalance++;
                if (m_stBasicInfo.iBalance > 14) {
                    m_stBasicInfo.iBalance = 14;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                m_stBasicInfo.iFader++;
                if (m_stBasicInfo.iFader > 14) {
                    m_stBasicInfo.iFader = 14;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                m_stBasicInfo.iBass++;
                if (m_stBasicInfo.iBass > 10) {
                    m_stBasicInfo.iBass = 10;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                m_stBasicInfo.iMiddle++;
                if (m_stBasicInfo.iMiddle > 10) {
                    m_stBasicInfo.iMiddle = 10;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                m_stBasicInfo.iTreble++;
                if (m_stBasicInfo.iTreble > 10) {
                    m_stBasicInfo.iTreble = 10;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                m_stBasicInfo.iVolume--;
                if (m_stBasicInfo.iVolume < 0) {
                    m_stBasicInfo.iVolume = 0;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                m_stBasicInfo.iBalance--;
                if (m_stBasicInfo.iBalance < 0) {
                    m_stBasicInfo.iBalance = 0;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                m_stBasicInfo.iFader--;
                if (m_stBasicInfo.iFader < 0) {
                    m_stBasicInfo.iFader = 0;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                m_stBasicInfo.iBass--;
                if (m_stBasicInfo.iBass < 0) {
                    m_stBasicInfo.iBass = 0;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                m_stBasicInfo.iMiddle--;
                if (m_stBasicInfo.iMiddle < 0) {
                    m_stBasicInfo.iMiddle = 0;
                }
                sendOldCrownAmp();
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                m_stBasicInfo.iTreble--;
                if (m_stBasicInfo.iTreble < 0) {
                    m_stBasicInfo.iTreble = 0;
                }
                sendOldCrownAmp();
                break;
        }
        PostRefreshUI();
    }

    public void PostRefreshUI() {
        Handler handler = this.mhandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(4096, 50L);
        }
    }

    public void sendOldCrownAmp() {
        String str = TAG;
        Log.i(str, "sendOldCrownAmp:");
        byte[] bArr = new byte[11];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -112;
        bArr[3] = 6;
        bArr[4] = (byte) m_stBasicInfo.iVolume;
        bArr[5] = (byte) m_stBasicInfo.iBalance;
        bArr[6] = (byte) m_stBasicInfo.iFader;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        bArr[8] = (byte) m_stBasicInfo.iMiddle;
        bArr[9] = (byte) m_stBasicInfo.iTreble;
        bArr[10] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8] + bArr[9]);
        sendCanbusDataOther(bArr);
        Log.i(str, "sendOldCrownAmp: " + EventUtils.bytesToHexString(bArr));
        SaveCanSndSet();
    }

    public void sendCanbusDataOther(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 1, byData.length);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void OnRefreshCarSetInofo() {
        Log.d(TAG, "****OnRefreshCarSetInofo***");
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iVolume + "");
        WgtSetText(R.id.ZhongkongSet1, (m_stBasicInfo.iBalance - 7) + "");
        WgtSetText(R.id.ZhongkongSet2, (m_stBasicInfo.iFader - 7) + "");
        WgtSetText(R.id.ZhongkongSet3, (m_stBasicInfo.iBass - 5) + "");
        WgtSetText(R.id.ZhongkongSet4, (m_stBasicInfo.iMiddle - 5) + "");
        WgtSetText(R.id.ZhongkongSet5, (m_stBasicInfo.iTreble - 5) + "");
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
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + m_stBasicInfo.iVolume);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + m_stBasicInfo.iBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + m_stBasicInfo.iFader);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + m_stBasicInfo.iBass);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + m_stBasicInfo.iMiddle);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + m_stBasicInfo.iTreble);
        }
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 7);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 7);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 5);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 5);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 5);
        }
    }
}
