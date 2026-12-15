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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiPathFinderCD extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiPathFinderCD";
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
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD.2
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentXichiPathFinderCD.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                FragmentXichiPathFinderCD.this.getActivity().finish();
                return;
            }
            if (focusChange != -1) {
                if (focusChange == 1 && FragmentXichiPathFinderCD.this.mPlaybackDelayed) {
                    FragmentXichiPathFinderCD.this.startConnectService();
                    return;
                }
                return;
            }
            FragmentXichiPathFinderCD.this.getActivity().finish();
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                if (FragmentXichiPathFinderCD.this.isAdded()) {
                    FragmentXichiPathFinderCD.this.GetstBasicInfoInfo();
                    FragmentXichiPathFinderCD.this.OnRefreshCarSetInofo();
                    return;
                }
                return;
            }
            if (i == 4097 && (msg.arg1 & 255) != EventUtils.eSrcMode.SRC_IDLE_MODE.getIntValue()) {
                FragmentXichiPathFinderCD.this.getActivity().finish();
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD.4
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                Message messageObtainMessage = FragmentXichiPathFinderCD.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = lParam;
                messageObtainMessage.what = 4097;
                FragmentXichiPathFinderCD.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentXichiPathFinderCD.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentXichiPathFinderCD.this.mhandler.sendMessage(messageObtainMessage2);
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
        unregisterReceiver();
        abandonAudioFocus();
        stopConntectService();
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
        if (this.mInitVar) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentXichiPathFinderCD.TAG, "Thread run");
                    FragmentXichiPathFinderCD.this.mAndroidAudioMngStandard = true;
                    if (FragmentXichiPathFinderCD.this.mAndroidAudioMngStandard) {
                        FragmentXichiPathFinderCD fragmentXichiPathFinderCD = FragmentXichiPathFinderCD.this;
                        fragmentXichiPathFinderCD.mAudioManager = (AudioManager) fragmentXichiPathFinderCD.getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
                    }
                    FragmentXichiPathFinderCD.this.requestAudioFocus(500);
                    FragmentXichiPathFinderCD.this.SendCmdLstToCanbus(new byte[]{-1, 1, 6});
                    FragmentXichiPathFinderCD.this.SendCmdLstToCanbus(new byte[]{-1, 1, 7});
                    FragmentXichiPathFinderCD.this.SendCmdLstToCanbus(new byte[]{-1, 1, 8});
                    FragmentXichiPathFinderCD.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mInitVar) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{-1, 1, 6});
        SendCmdLstToCanbus(new byte[]{-1, 1, 7});
        SendCmdLstToCanbus(new byte[]{-1, 1, 8});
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
        View viewInflate = inflater.inflate(R.layout.fragment_pathfinder_cd_xc, (ViewGroup) null, false);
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
                Log.i(FragmentXichiPathFinderCD.TAG, "iAccSleepStatus = " + intExtra);
                if (intExtra == 1) {
                    return;
                }
                Message messageObtainMessage = FragmentXichiPathFinderCD.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = 0;
                messageObtainMessage.what = 4097;
                FragmentXichiPathFinderCD.this.mhandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = XCPathFinderCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        WgtSetText(R.id.tvCurDiscNum, "Disc-" + m_stBasicInfo.iCurDiscNum);
        WgtSetText(R.id.tvMusicName, "Track-" + bcdToStr(m_stBasicInfo.iCurTrackNum));
        WgtSetText(R.id.tvMusicPlayTime, bcdToStr(m_stBasicInfo.iCurMin) + ":" + bcdToStr(m_stBasicInfo.iCurSec));
        switch (m_stBasicInfo.iCDPlayState) {
            case 1:
                str = "Read Disc";
                break;
            case 2:
                str = "Loading Disc";
                break;
            case 3:
                str = "Insert Disc";
                break;
            case 4:
                str = "Busy";
                break;
            case 5:
                str = "Eject Disc";
                break;
            case 6:
                str = "Select Disc to Load";
                break;
            case 7:
                str = "Select Disc to Eject";
                break;
            case 8:
                str = "Disc Error";
                break;
            default:
                str = "Play";
                break;
        }
        WgtSetText(R.id.tvCDState, str);
        String str2 = "";
        WgtSetText(R.id.tvCDText, m_stBasicInfo.bCDTxtShow ? m_stBasicInfo.mStrCDText : "");
        ShowWgt(R.id.TvFolderStatus, m_stBasicInfo.bFolder);
        ShowWgt(R.id.TvWmaStatus, m_stBasicInfo.bWma);
        ShowWgt(R.id.TvMp3Status, m_stBasicInfo.bMp3);
        ShowWgt(R.id.TvCDScanStatus, m_stBasicInfo.bCDScan);
        switch (m_stBasicInfo.iPlayMode) {
            case 1:
                str2 = "1 DISC RPT";
                break;
            case 2:
                str2 = "1 TRACK RPT";
                break;
            case 3:
                str2 = "1 DISC RDM";
                break;
            case 4:
                str2 = "ALL DISC RDM";
                break;
            case 5:
                str2 = "RDM FOLDER";
                break;
            case 6:
                str2 = "RPT FOLDER";
                break;
            case 7:
                break;
            default:
                str2 = "ALL DISC RPT";
                break;
        }
        WgtSetText(R.id.TvPlayMode, str2);
        if (m_stBasicInfo.iDisc1Status == 1) {
            string = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc1Status == 2) {
            string = getString(R.string.lbl_disc_in_out);
        } else {
            string = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc1Status, string);
        if (m_stBasicInfo.iDisc2Status == 1) {
            string2 = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc2Status == 2) {
            string2 = getString(R.string.lbl_disc_in_out);
        } else {
            string2 = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc2Status, string2);
        if (m_stBasicInfo.iDisc3Status == 1) {
            string3 = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc3Status == 2) {
            string3 = getString(R.string.lbl_disc_in_out);
        } else {
            string3 = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc3Status, string3);
        if (m_stBasicInfo.iDisc4Status == 1) {
            string4 = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc4Status == 2) {
            string4 = getString(R.string.lbl_disc_in_out);
        } else {
            string4 = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc4Status, string4);
        if (m_stBasicInfo.iDisc5Status == 1) {
            string5 = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc5Status == 2) {
            string5 = getString(R.string.lbl_disc_in_out);
        } else {
            string5 = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc5Status, string5);
        if (m_stBasicInfo.iDisc6Status == 1) {
            string6 = getString(R.string.lbl_have_disc);
        } else if (m_stBasicInfo.iDisc6Status == 2) {
            string6 = getString(R.string.lbl_disc_in_out);
        } else {
            string6 = getString(R.string.lbl_no_disc);
        }
        WgtSetText(R.id.TvDisc6Status, string6);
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
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_VMCD.getIntValue(), this.mModeCallback);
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
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_VMCD.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }

    public String bcdToStr(int bytes) {
        StringBuilder sb = new StringBuilder("");
        String hexString = Integer.toHexString(bytes & 255);
        if (hexString.length() < 2) {
            sb.append(0);
        }
        sb.append(hexString);
        return sb.toString();
    }
}
