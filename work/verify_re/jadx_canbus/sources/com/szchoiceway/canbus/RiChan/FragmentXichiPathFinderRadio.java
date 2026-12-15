package com.szchoiceway.canbus.RiChan;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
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
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiPathFinderRadio extends FragmentCanBase implements View.OnClickListener {
    private static final int EVENT_SEND_KEEPDOWN = 508;
    public static final String TAG = "FragmentXichiPathFinderRadio";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = true;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private AudioManager mAudioManager = null;
    private boolean mPlaybackDelayed = false;
    private boolean mAndroidAudioMngStandard = false;
    private ModeReceiver mModule = new ModeReceiver();
    private int byBandOld = -1;
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio.2
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentXichiPathFinderRadio.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                FragmentXichiPathFinderRadio.this.getActivity().finish();
                return;
            }
            if (focusChange != -1) {
                if (focusChange == 1 && FragmentXichiPathFinderRadio.this.mPlaybackDelayed) {
                    FragmentXichiPathFinderRadio.this.startConnectService();
                    return;
                }
                return;
            }
            FragmentXichiPathFinderRadio.this.getActivity().finish();
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 508) {
                removeMessages(508);
                Message messageObtainMessage = obtainMessage();
                FragmentXichiPathFinderRadio.this.sendRadioKeyToCan((byte) msg.arg1, (byte) 2);
                messageObtainMessage.what = 508;
                messageObtainMessage.arg1 = msg.arg1;
                messageObtainMessage.arg2 = msg.arg2;
                sendMessageDelayed(messageObtainMessage, 200L);
                return;
            }
            if (i == 4096) {
                if (FragmentXichiPathFinderRadio.this.isAdded()) {
                    FragmentXichiPathFinderRadio.this.GetstBasicInfoInfo();
                    FragmentXichiPathFinderRadio.this.refreshRadioInfo();
                    return;
                }
                return;
            }
            if (i == 4097 && (msg.arg1 & 255) != EventUtils.eSrcMode.SRC_IDLE_MODE.getIntValue()) {
                FragmentXichiPathFinderRadio.this.getActivity().finish();
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio.4
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                Message messageObtainMessage = FragmentXichiPathFinderRadio.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = lParam;
                messageObtainMessage.what = 4097;
                FragmentXichiPathFinderRadio.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentXichiPathFinderRadio.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentXichiPathFinderRadio.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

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
        this.mhandler.removeMessages(508);
        unregisterReceiver();
        abandonAudioFocus();
        stopConntectService();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
        this.mhandler.removeMessages(508);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXichiPathFinderRadio.TAG, "Thread run");
                    FragmentXichiPathFinderRadio.this.mAndroidAudioMngStandard = true;
                    if (FragmentXichiPathFinderRadio.this.mAndroidAudioMngStandard) {
                        FragmentXichiPathFinderRadio fragmentXichiPathFinderRadio = FragmentXichiPathFinderRadio.this;
                        fragmentXichiPathFinderRadio.mAudioManager = (AudioManager) fragmentXichiPathFinderRadio.getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
                    }
                    FragmentXichiPathFinderRadio.this.requestAudioFocus(500);
                    FragmentXichiPathFinderRadio.this.sendQToCan((byte) 3);
                    FragmentXichiPathFinderRadio.this.sendQToCan((byte) 4);
                    FragmentXichiPathFinderRadio.this.sendQToCan((byte) 5);
                    FragmentXichiPathFinderRadio.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mInitVar) {
            return;
        }
        sendQToCan((byte) 3);
        sendQToCan((byte) 4);
        sendQToCan((byte) 5);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-1, 1, 21};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void sendRadioKeyToCan(byte key, byte pressState) {
        byte[] bArr = {-123, 2, 51, 1};
        bArr[2] = key;
        bArr[3] = pressState;
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAudioFocus(int delayMs) {
        if (this.mAndroidAudioMngStandard) {
            int iRequestAudioFocus = this.mAudioManager.requestAudioFocus(this.mNewVerAudioFocusListener, 3, 1);
            Log.i(TAG, "status = " + iRequestAudioFocus);
            if (iRequestAudioFocus == 0) {
                getActivity().finish();
                return;
            } else if (iRequestAudioFocus == 2) {
                this.mPlaybackDelayed = true;
                return;
            } else {
                if (iRequestAudioFocus == 1) {
                    startConnectService();
                    return;
                }
                return;
            }
        }
        startConnectService();
    }

    private void abandonAudioFocus() {
        AudioManager audioManager;
        if (!this.mAndroidAudioMngStandard || (audioManager = this.mAudioManager) == null) {
            return;
        }
        audioManager.abandonAudioFocus(this.mNewVerAudioFocusListener);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_pathfinder_radio_xc, (ViewGroup) null, false);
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
        registerReceiver();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mhandler.removeMessages(508);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        getActivity().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getActivity().unregisterReceiver(this.mModule);
    }

    class ModeReceiver extends BroadcastReceiver {
        ModeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                int intExtra = intent.getIntExtra("ACC_Status", 0);
                Log.i(FragmentXichiPathFinderRadio.TAG, "iAccSleepStatus = " + intExtra);
                if (intExtra == 1) {
                    return;
                }
                Message messageObtainMessage = FragmentXichiPathFinderRadio.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = 0;
                messageObtainMessage.what = 4097;
                FragmentXichiPathFinderRadio.this.mhandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 21) {
            m_stBasicInfo = OudiPathFinderCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = XCPathFinderCan.GetstBasicInfo();
        }
    }

    public void refreshRadioInfo() {
        String str;
        String str2;
        String str3;
        int i = m_stBasicInfo.byBand;
        if (i == 1) {
            str = "AM";
        } else if (i == 2) {
            str = "AMAP";
        } else if (i == 3) {
            str = "FM1";
        } else if (i != 4) {
            str = i != 5 ? "" : "FMAP";
        } else {
            str = "FM2";
        }
        WgtSetText(R.id.TvRadioBand, str);
        if (m_stBasicInfo.byBand == 1 || m_stBasicInfo.byBand == 2) {
            if ((m_stBasicInfo.iFrequency & 32768) > 0) {
                str2 = (((m_stBasicInfo.iFrequency - 1) * 10) + 530) + "";
            } else {
                str2 = (((m_stBasicInfo.iFrequency - 1) * 9) + 531) + "";
            }
        } else {
            str2 = String.format(Locale.CHINA, "%.2f", Double.valueOf((((double) (m_stBasicInfo.iFrequency - 1)) * 0.05d) + 87.5d));
        }
        WgtSetText(R.id.tvRadioTemp, str2);
        int i2 = m_stBasicInfo.byBand;
        WgtSetText(R.id.tvRadioUnit, (i2 == 3 || i2 == 4 || i2 == 5) ? "MHz" : "KHz");
        if (m_stBasicInfo.byBand == 1 || m_stBasicInfo.byBand == 2) {
            if ((m_stBasicInfo.iFrequency & 32768) > 0) {
                str3 = (((m_stBasicInfo.iFrequency - 1) * 10) + 530) + "";
            } else {
                str3 = (((m_stBasicInfo.iFrequency - 1) * 9) + 531) + "";
            }
        } else {
            str3 = String.format(Locale.CHINA, "%.2f", Double.valueOf((((double) (m_stBasicInfo.iFrequency - 1)) * 0.05d) + 87.5d));
        }
        if (m_stBasicInfo.iPresetStation == 1) {
            WgtSetText(R.id.tvRadioTemp1, "P1 " + str3);
        }
        if (m_stBasicInfo.iPresetStation == 2) {
            WgtSetText(R.id.tvRadioTemp2, "P2 " + str3);
        }
        if (m_stBasicInfo.iPresetStation == 3) {
            WgtSetText(R.id.tvRadioTemp3, "P3 " + str3);
        }
        if (m_stBasicInfo.iPresetStation == 4) {
            WgtSetText(R.id.tvRadioTemp4, "P4 " + str3);
        }
        if (m_stBasicInfo.iPresetStation == 5) {
            WgtSetText(R.id.tvRadioTemp5, "P5 " + str3);
        }
        if (m_stBasicInfo.iPresetStation == 6) {
            WgtSetText(R.id.tvRadioTemp6, "P6 " + str3);
        }
        if (this.byBandOld != m_stBasicInfo.byBand) {
            this.byBandOld = m_stBasicInfo.byBand;
            WgtSetText(R.id.tvRadioTemp1, "");
            WgtSetText(R.id.tvRadioTemp2, "");
            WgtSetText(R.id.tvRadioTemp3, "");
            WgtSetText(R.id.tvRadioTemp4, "");
            WgtSetText(R.id.tvRadioTemp5, "");
            WgtSetText(R.id.tvRadioTemp6, "");
        }
        if (m_stBasicInfo.bRadioTxtShow) {
            WgtSetText(R.id.TvRadioText, m_stBasicInfo.mStrRadioText);
        } else {
            WgtSetText(R.id.TvRadioText, "");
        }
        ShowWgt(R.id.TvRdsStatus, m_stBasicInfo.bRds);
        ShowWgt(R.id.TvScanStatus, m_stBasicInfo.bRadioScan);
        ShowWgt(R.id.TvSTStatus, m_stBasicInfo.bSt);
        ShowWgt(R.id.TvAutoPStatus, m_stBasicInfo.bAutoP);
    }

    public void ShowWgt(int resID, boolean bShow) {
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
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                this.mApp.getEvtService().sendCanbusData(bArr2);
            } else {
                this.mApp.getEvtService().sendCanbusData(bArr);
            }
            Log.i(TAG, "SendCmdLstToCanbus = " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_RADIO.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
        } catch (Exception e) {
            Log.e(TAG, "startConnectService error " + e.toString());
        }
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_RADIO.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }
}
