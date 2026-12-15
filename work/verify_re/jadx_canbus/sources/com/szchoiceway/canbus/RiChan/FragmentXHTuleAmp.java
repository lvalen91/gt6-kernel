package com.szchoiceway.canbus.RiChan;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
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
public class FragmentXHTuleAmp extends FragmentCanBase implements View.OnClickListener {
    private static final String TAG = "FragmentXHTuleAmp";
    private TextView mTvBass;
    private TextView mTvBoseCenterpoint;
    private TextView mTvCarSpeedLink;
    private TextView mTvDriversSoundField;
    private TextView mTvSoundFieldFR;
    private TextView mTvSoundFieldLR;
    private TextView mTvSurroundVolume;
    private TextView mTvTreble;
    private TextView mTvVolume;
    private View mView = null;
    View mViewSurroundVolume = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXHTuleAmp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXHTuleAmp.this.GetstBasicInfo();
            FragmentXHTuleAmp.this.OnRefreshCarSetInofo();
        }
    };
    private static final int[] sResID = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField};
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_tule_amp, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        bindViewListern(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = RichanXHCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        this.mTvVolume.setText(String.valueOf(m_stBasicInfo.bVOLUME != 0 ? m_stBasicInfo.bVOLUME : 0));
        this.mTvBass.setText(String.valueOf(m_stBasicInfo.bBASS != 0 ? m_stBasicInfo.bBASS : 0));
        this.mTvTreble.setText(String.valueOf(m_stBasicInfo.bTREBLE != 0 ? m_stBasicInfo.bTREBLE : 0));
        this.mTvSoundFieldFR.setText(String.valueOf(m_stBasicInfo.bFAD != 0 ? m_stBasicInfo.bFAD : 0));
        this.mTvSoundFieldLR.setText(String.valueOf(m_stBasicInfo.bBAL != 0 ? m_stBasicInfo.bBAL : 0));
        this.mTvCarSpeedLink.setText(String.valueOf(m_stBasicInfo.bSpeedCompensatedVolume != 0 ? m_stBasicInfo.bSpeedCompensatedVolume : 0));
        this.mTvSurroundVolume.setText(String.valueOf(m_stBasicInfo.bSurroundVolume != 0 ? m_stBasicInfo.bSurroundVolume : 0));
        if (m_stBasicInfo.bBOSECenterpoint) {
            this.mTvBoseCenterpoint.setText(getString(R.string.lb_on));
        } else {
            this.mTvBoseCenterpoint.setText(getString(R.string.lb_off));
        }
        if (m_stBasicInfo.bDriverSeatSoundField) {
            this.mTvDriversSoundField.setText(getString(R.string.lb_on));
        } else {
            this.mTvDriversSoundField.setText(getString(R.string.lb_off));
        }
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        for (int i : sResID) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mTvVolume = (TextView) view.findViewById(R.id.tvVolume);
        this.mTvBass = (TextView) view.findViewById(R.id.tvBass);
        this.mTvTreble = (TextView) view.findViewById(R.id.tvTreble);
        this.mTvSoundFieldFR = (TextView) view.findViewById(R.id.tvSoundFieldFR);
        this.mTvSoundFieldLR = (TextView) view.findViewById(R.id.tvSoundFieldLR);
        this.mTvCarSpeedLink = (TextView) view.findViewById(R.id.tvSpeedLink);
        this.mTvBoseCenterpoint = (TextView) view.findViewById(R.id.tvBoseCenterpoint);
        this.mTvSurroundVolume = (TextView) view.findViewById(R.id.tvSurroundVolume);
        this.mTvDriversSoundField = (TextView) view.findViewById(R.id.tvDriversSoundField);
        this.mViewSurroundVolume = view.findViewById(R.id.viewSurroundVolume);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id != R.id.btnChangeNextDriversSoundField && id != R.id.btnChangePrevDriversSoundField) {
            switch (id) {
                case R.id.btnChangeNextBass /* -1609954944 */:
                    sendKeyAmp(5);
                    SystemClock.sleep(30L);
                    sendKeyAmp(0);
                    return;
                case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                    break;
                default:
                    switch (id) {
                        case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                            sendKeyAmp(9);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                            sendKeyAmp(7);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                            sendKeyAmp(11);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                            sendKeyAmp(14);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        case R.id.btnChangeNextTreble /* -1609954930 */:
                            sendKeyAmp(3);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        case R.id.btnChangeNextVolume /* -1609954929 */:
                            sendKeyAmp(1);
                            SystemClock.sleep(30L);
                            sendKeyAmp(0);
                            return;
                        default:
                            switch (id) {
                                case R.id.btnChangePrevBass /* -1609954889 */:
                                    sendKeyAmp(6);
                                    SystemClock.sleep(30L);
                                    sendKeyAmp(0);
                                    break;
                                case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                                            sendKeyAmp(10);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                        case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                                            sendKeyAmp(8);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                        case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                                            sendKeyAmp(12);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                        case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                                            sendKeyAmp(13);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                        case R.id.btnChangePrevTreble /* -1609954875 */:
                                            sendKeyAmp(4);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                        case R.id.btnChangePrevVolume /* -1609954874 */:
                                            sendKeyAmp(2);
                                            SystemClock.sleep(30L);
                                            sendKeyAmp(0);
                                            break;
                                    }
                                    break;
                            }
                    }
            }
            sendKeyAmp(15);
            SystemClock.sleep(30L);
            sendKeyAmp(0);
            return;
        }
        sendKeyAmp(16);
        SystemClock.sleep(30L);
        sendKeyAmp(0);
    }

    public void sendKeyAmp(int key) {
        SendCmdLstToCanbus(new byte[]{-61, 1, (byte) key});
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
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
