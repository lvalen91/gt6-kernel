package com.szchoiceway.canbus.XianDai;

import android.content.Intent;
import android.os.Build;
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
public class FragmentSonataAmpXP extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentSonataAmpXP";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.XianDai.FragmentSonataAmpXP.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSonataAmpXP.this.OnRefreshCarSetInofo();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.XianDai.FragmentSonataAmpXP.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSonataAmpXP.TAG, "Thread run");
                    FragmentSonataAmpXP.this.LoadCanSndSet();
                    FragmentSonataAmpXP.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_sonata_amp, (ViewGroup) null, false);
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
        m_stBasicInfo.iVolume = 20;
        m_stBasicInfo.iBalance = 7;
        m_stBasicInfo.iFader = 7;
        m_stBasicInfo.iBass = 10;
        m_stBasicInfo.iMiddle = 10;
        m_stBasicInfo.iTreble = 10;
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5};
        for (int i = 0; i < 12; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {5, 5, 1};
        byte[] bArr2 = {6, 7, 0, 0};
        byte[] bArr3 = {7, 8, 0, 0, 0};
        switch (v.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                m_stBasicInfo.iVolume++;
                if (this.mAirSupplierID == 12) {
                    if (this.mLogoType == 203 || this.mLogoType == 204) {
                        if (m_stBasicInfo.iVolume > 45) {
                            m_stBasicInfo.iVolume = 45;
                        }
                    } else if (m_stBasicInfo.iVolume > 35) {
                        m_stBasicInfo.iVolume = 35;
                    }
                    sendOldCrownAmp();
                } else {
                    if (m_stBasicInfo.iVolume > 35) {
                        m_stBasicInfo.iVolume = 35;
                    }
                    bArr[2] = (byte) m_stBasicInfo.iVolume;
                    SendCmdLstToCanbus(bArr);
                }
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                m_stBasicInfo.iBalance++;
                if (this.mAirSupplierID == 12) {
                    if (m_stBasicInfo.iBalance > 20) {
                        m_stBasicInfo.iBalance = 20;
                    }
                    sendOldCrownAmp();
                } else {
                    if (m_stBasicInfo.iBalance > 14) {
                        m_stBasicInfo.iBalance = 14;
                    }
                    bArr2[2] = (byte) m_stBasicInfo.iFader;
                    bArr2[3] = (byte) m_stBasicInfo.iBalance;
                    SendCmdLstToCanbus(bArr2);
                }
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                m_stBasicInfo.iFader++;
                if (this.mAirSupplierID == 12) {
                    if (m_stBasicInfo.iFader > 20) {
                        m_stBasicInfo.iFader = 20;
                    }
                    sendOldCrownAmp();
                } else {
                    if (m_stBasicInfo.iFader > 14) {
                        m_stBasicInfo.iFader = 14;
                    }
                    bArr2[2] = (byte) m_stBasicInfo.iFader;
                    bArr2[3] = (byte) m_stBasicInfo.iBalance;
                    SendCmdLstToCanbus(bArr2);
                }
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                m_stBasicInfo.iBass++;
                if (m_stBasicInfo.iBass > 20) {
                    m_stBasicInfo.iBass = 20;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                m_stBasicInfo.iMiddle++;
                if (m_stBasicInfo.iMiddle > 20) {
                    m_stBasicInfo.iMiddle = 20;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                m_stBasicInfo.iTreble++;
                if (m_stBasicInfo.iTreble > 20) {
                    m_stBasicInfo.iTreble = 20;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                m_stBasicInfo.iVolume--;
                if (m_stBasicInfo.iVolume < 0) {
                    m_stBasicInfo.iVolume = 0;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr[2] = (byte) m_stBasicInfo.iVolume;
                    SendCmdLstToCanbus(bArr);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                m_stBasicInfo.iBalance--;
                if (m_stBasicInfo.iBalance < 0) {
                    m_stBasicInfo.iBalance = 0;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr2[2] = (byte) m_stBasicInfo.iFader;
                    bArr2[3] = (byte) m_stBasicInfo.iBalance;
                    SendCmdLstToCanbus(bArr2);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                m_stBasicInfo.iFader--;
                if (m_stBasicInfo.iFader < 0) {
                    m_stBasicInfo.iFader = 0;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr2[2] = (byte) m_stBasicInfo.iFader;
                    bArr2[3] = (byte) m_stBasicInfo.iBalance;
                    SendCmdLstToCanbus(bArr2);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                m_stBasicInfo.iBass--;
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    if (m_stBasicInfo.iBass < 0) {
                        m_stBasicInfo.iBass = 0;
                    }
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                m_stBasicInfo.iMiddle--;
                if (m_stBasicInfo.iMiddle < 0) {
                    m_stBasicInfo.iMiddle = 0;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                m_stBasicInfo.iTreble--;
                if (m_stBasicInfo.iTreble < 0) {
                    m_stBasicInfo.iTreble = 0;
                }
                if (this.mAirSupplierID == 12) {
                    sendOldCrownAmp();
                } else {
                    bArr3[2] = (byte) m_stBasicInfo.iBass;
                    bArr3[3] = (byte) m_stBasicInfo.iMiddle;
                    bArr3[4] = (byte) m_stBasicInfo.iTreble;
                    SendCmdLstToCanbus(bArr3);
                }
                break;
        }
        SaveCanSndSet();
        PostRefreshUI();
    }

    public void PostRefreshUI() {
        Handler handler = this.mhandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(4096, 50L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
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
        this.mApp.getApplicationContext().sendBroadcast(intent);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        if (this.mAirSupplierID == 12) {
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
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        int length2 = czData.length + 3;
        byte[] bArr3 = new byte[length2];
        bArr3[0] = -3;
        int i4 = 0;
        while (i4 < czData.length) {
            int i5 = i4 + 1;
            bArr3[i5] = czData[i4];
            i4 = i5;
        }
        byte b2 = 0;
        for (int i6 = 1; i6 < czData.length + 1; i6++) {
            b2 = (byte) (b2 + bArr3[i6]);
        }
        bArr3[czData.length + 1] = (byte) (b2 << 8);
        bArr3[czData.length + 2] = b2;
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr4 = new byte[length2 + 2];
                bArr4[0] = 13;
                bArr4[1] = 8;
                for (int i7 = 0; i7 < length2; i7++) {
                    bArr4[i7 + 2] = bArr3[i7];
                }
                this.mApp.getEvtService().sendCanbusData(bArr4);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr3);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void OnRefreshCarSetInofo() {
        Log.d(TAG, "****OnRefreshCarSetInofo***");
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iVolume + "");
        WgtSetText(R.id.ZhongkongSet1, (m_stBasicInfo.iBalance - 10) + "");
        WgtSetText(R.id.ZhongkongSet2, (m_stBasicInfo.iFader - 10) + "");
        WgtSetText(R.id.ZhongkongSet3, (m_stBasicInfo.iBass - 10) + "");
        WgtSetText(R.id.ZhongkongSet4, (m_stBasicInfo.iMiddle - 10) + "");
        WgtSetText(R.id.ZhongkongSet5, (m_stBasicInfo.iTreble - 10) + "");
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
            m_stBasicInfo.iBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFader = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 10);
            m_stBasicInfo.iMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 10);
            m_stBasicInfo.iTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 10);
        }
    }

    public void sendOldCrownAmp() {
        Log.i(TAG, "sendOldCrownAmp:");
        byte[] bArr = {EventUtils.MCU_KEY_WAKE_UP, 6, 0, 10, 10, 10, 10, 10};
        if (m_stBasicInfo.bAmplifier) {
            bArr[2] = 0;
        } else {
            bArr[2] = 0;
        }
        bArr[3] = (byte) m_stBasicInfo.iFader;
        bArr[4] = (byte) m_stBasicInfo.iBalance;
        bArr[5] = (byte) m_stBasicInfo.iTreble;
        bArr[6] = (byte) m_stBasicInfo.iMiddle;
        bArr[7] = (byte) m_stBasicInfo.iBass;
        SendCmdLstToCanbus(bArr);
        byte[] bArr2 = {-60, 1, 0};
        if (m_stBasicInfo.iVolume == 0) {
            bArr2[2] = -128;
        } else {
            bArr2[2] = (byte) m_stBasicInfo.iVolume;
        }
        SendCmdLstToCanbus(bArr2);
        SaveCanSndSet();
    }
}
