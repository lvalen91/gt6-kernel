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
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuleRearDisplay extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTuleRearDisplay";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleRearDisplay.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                FragmentTuleRearDisplay.this.GetstBasicInfo();
                FragmentTuleRearDisplay.this.OnRefreshCarSetInofo();
            } else if (i == 4097) {
                FragmentTuleRearDisplay.this.onBackPressed();
            } else if (i == 4101 && msg.arg1 != 1) {
                int i2 = msg.arg1;
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleRearDisplay.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentTuleRearDisplay.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentTuleRearDisplay.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentTuleRearDisplay.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentTuleRearDisplay.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentTuleRearDisplay.this.mhandler.sendMessage(messageObtainMessage2);
            }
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
        StartPlayCarMedia(false);
        stopConntectService();
        StopPlayCarMedia();
        StopPlayCarMedia();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleRearDisplay.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentTuleRearDisplay.TAG, "Thread run");
                    FragmentTuleRearDisplay.this.startConnectService();
                    FragmentTuleRearDisplay.this.StartPlayCarMedia(true);
                    FragmentTuleRearDisplay.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_rear_display, (ViewGroup) null, false);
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
        int[] iArr = {R.id.ChkPlayPause, R.id.BtnNext, R.id.BtnPrev, R.id.BtnSwitchScreen, R.id.BtnStop};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext /* -1609957318 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 10, 0});
                break;
            case R.id.BtnPrev /* -1609956842 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 9, 0});
                break;
            case R.id.BtnStop /* -1609956354 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 12, 0});
                break;
            case R.id.BtnSwitchScreen /* -1609956353 */:
                if (m_stBasicInfo.bLeftOrRearDisplsy) {
                    SendCmdLstToCanbus(new byte[]{56, 2, 13, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{56, 2, 13, 1});
                }
                break;
            case R.id.ChkPlayPause /* -1609956300 */:
                SendCmdLstToCanbus(new byte[]{56, 2, 11, 0});
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void StartPlayCarMedia(boolean bPlay) {
        byte[] bArr = {56, 2, 7, 0};
        if (bPlay) {
            bArr[3] = 1;
        } else {
            bArr[3] = 0;
        }
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_AUX.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_AUX.getIntValue(), true);
        } catch (Exception e) {
            Log.e(TAG, "startConnectService error " + e.toString());
        }
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_AUX.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }

    public void OnKeyEvent(byte key) {
        switch (key) {
            case 1:
                onBackPressed();
                break;
            case 2:
                SendCmdLstToCanbus(new byte[]{-59, 2, 4, 0});
                break;
            case 3:
                SendCmdLstToCanbus(new byte[]{-59, 2, 3, 0});
                break;
            case 4:
            case 5:
            case 6:
                SendCmdLstToCanbus(new byte[]{-59, 2, 2, 0});
                break;
        }
    }

    public void StopPlayCarMedia() {
        SendCmdLstToCanbus(new byte[]{-96, 3, 0, 0, 0});
    }

    public void PlayPauseCarMedia(boolean bPlay) {
        byte[] bArr = {-96, 3, 0, 0, 0};
        if (bPlay) {
            bArr[2] = 19;
        } else {
            bArr[2] = 20;
        }
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    public void OnRefreshCarSetInofo() {
        String str = m_stBasicInfo.bLeftOrRearDisplsy ? "Right Rear Display" : "Left Rear Display";
        WgtSetText(R.id.curPlayMode, str);
        if (m_stBasicInfo.bLeftOrRearDisplsy) {
            int i = m_stBasicInfo.bRightReardisplaySource;
            if (i == 0) {
                str = "DVD";
            } else if (i == 1) {
                str = "USB";
            } else if (i == 2) {
                str = "HDMI";
            }
        } else {
            int i2 = m_stBasicInfo.bLeftReardisplaySource;
            if (i2 == 0) {
                str = "DVD";
            } else if (i2 == 1) {
                str = "USB";
            } else if (i2 == 2) {
                str = "HDMI";
            }
        }
        WgtSetText(R.id.curPlaySource, str);
        WgtSetText(R.id.artistName, m_stBasicInfo.bArtistName);
        WgtSetText(R.id.albumName, m_stBasicInfo.bAlbumName);
        WgtSetText(R.id.songName, m_stBasicInfo.bSongName);
        WgtSetText(R.id.curTime, m_stBasicInfo.bPlayTime);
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
