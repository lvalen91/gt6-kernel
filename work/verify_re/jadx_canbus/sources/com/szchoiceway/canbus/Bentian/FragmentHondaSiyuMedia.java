package com.szchoiceway.canbus.Bentian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class FragmentHondaSiyuMedia extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentHondaSiyuMedia";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private AudioManager mAudioManager = null;
    private consoleModule mModule = new consoleModule();
    private boolean mPlaybackDelayed = false;
    private boolean mInitVar = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuMedia.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 4101) {
                switch (i) {
                    case 4096:
                        FragmentHondaSiyuMedia.this.GetstBasicInfoInfo();
                        FragmentHondaSiyuMedia.this.OnRefreshCarSetInofo();
                        break;
                    case 4097:
                        if (FragmentHondaSiyuMedia.this.getActivity() != null) {
                            FragmentHondaSiyuMedia.this.getActivity().finish();
                        }
                        break;
                    case 4098:
                        FragmentHondaSiyuMedia.this.OnKeyEvent((byte) (msg.arg1 & 255));
                        break;
                }
            }
            if (msg.arg1 == 1) {
                return;
            }
            int i2 = msg.arg1;
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuMedia.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentHondaSiyuMedia.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentHondaSiyuMedia.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentHondaSiyuMedia.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentHondaSiyuMedia.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentHondaSiyuMedia.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuMedia.4
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentHondaSiyuMedia.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                if (FragmentHondaSiyuMedia.this.getActivity() != null) {
                    FragmentHondaSiyuMedia.this.getActivity().finish();
                }
            } else {
                if (focusChange != -1) {
                    if (focusChange == 1 && FragmentHondaSiyuMedia.this.mPlaybackDelayed) {
                        FragmentHondaSiyuMedia.this.startConnectService();
                        return;
                    }
                    return;
                }
                if (FragmentHondaSiyuMedia.this.getActivity() != null) {
                    FragmentHondaSiyuMedia.this.getActivity().finish();
                }
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        this.mAudioManager = (AudioManager) getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        abandonAudioFocus();
        StartPlayCarMedia(false);
        unregisterReceiver();
        stopConntectService();
        super.onDestroy();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuMedia.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentHondaSiyuMedia.TAG, "Thread run");
                    FragmentHondaSiyuMedia.this.requestAudioFocus(500);
                    FragmentHondaSiyuMedia.this.registerReceiver();
                    FragmentHondaSiyuMedia.this.StartPlayCarMedia(true);
                    FragmentHondaSiyuMedia.this.getCenterConsoleInfor();
                    FragmentHondaSiyuMedia.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
            return;
        }
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_siyu_main, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListener(view);
    }

    private void bindViewListener(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPlayPause, R.id.BtnNext, R.id.BtnPrev};
        for (int i = 0; i < 3; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCenterConsoleInfor() {
        byte[] bArr = new byte[5];
        bArr[0] = 46;
        bArr[1] = -15;
        bArr[2] = 1;
        bArr[3] = 3;
        bArr[4] = (byte) (bArr[1] + bArr[2] + bArr[3]);
        sendCanbusData(bArr);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.BtnNext) {
            SendCmdLstToCanbus(new byte[]{-59, 2, 4, 0});
            return;
        }
        if (id != R.id.BtnPlayPause) {
            if (id != R.id.BtnPrev) {
                return;
            }
            SendCmdLstToCanbus(new byte[]{-59, 2, 3, 0});
        } else {
            byte[] bArr = {-59, 2, 2, 0};
            if (m_stBasicInfo.m_byCanDeviceStatus == 4) {
                bArr[2] = 2;
            } else {
                bArr[2] = 1;
            }
            SendCmdLstToCanbus(bArr);
        }
    }

    public void StartPlayCarMedia(boolean bPlay) {
        byte[] bArr = {-59, 2, 2, 0};
        if (bPlay) {
            bArr[2] = 1;
        } else {
            bArr[2] = 2;
        }
        SendCmdLstToCanbus(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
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
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }

    public void OnKeyEvent(byte key) {
        switch (key) {
            case 1:
                if (getActivity() != null) {
                    getActivity().finish();
                }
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
                byte[] bArr = {-59, 2, 2, 0};
                if (m_stBasicInfo.m_byCanDeviceStatus == 4) {
                    bArr[2] = 2;
                } else {
                    bArr[2] = 1;
                }
                SendCmdLstToCanbus(bArr);
                break;
        }
    }

    public void sendConsoleCmd(byte cmd, byte val) {
        SendCmdLstToCanbus(new byte[]{-58, 2, cmd, val});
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
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentHondaSiyuMedia.this.mhandler.sendMessage(FragmentHondaSiyuMedia.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = SiyuCan.GetstBasicInfo();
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

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtChkSetValue(int iResID, boolean bChk) {
        View view;
        CheckBox checkBox;
        if (getActivity() == null || (view = this.mView) == null || (checkBox = (CheckBox) view.findViewById(iResID)) == null) {
            return;
        }
        checkBox.setChecked(bChk);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        if (getActivity() == null || this.mView == null) {
            return;
        }
        switch (m_stBasicInfo.m_byCanDeviceStatus) {
            case 0:
                string = getString(R.string.lb_off_state);
                break;
            case 1:
                string = getString(R.string.lb_loading);
                break;
            case 2:
                string = getString(R.string.lb_not_usb_devices);
                break;
            case 3:
                string = getString(R.string.lb_devices_connected);
                break;
            case 4:
                string = getString(R.string.lb_play);
                break;
            case 5:
                string = getString(R.string.lb_pause);
                break;
            case 6:
                string = getString(R.string.lb_other_states);
                break;
            default:
                string = "OFF";
                break;
        }
        int i = m_stBasicInfo.m_byCanDeviceStatus;
        WgtSetText(R.id.TvPlayStatus, string);
        WgtSetText(R.id.TvCurrTime, String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.m_bySiYuMin)) + ":" + String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(m_stBasicInfo.m_bySiYuSec)));
        WgtSetText(R.id.CurrTrackIndex, m_stBasicInfo.m_iSiYuCurTrack + "");
        WgtSetText(R.id.TotalTrack, m_stBasicInfo.m_iSiYuTotTrack + "");
        String string2 = m_stBasicInfo.m_bySiYuFolder + "";
        WgtSetText(R.id.FolderNum, string2);
        int i2 = m_stBasicInfo.m_byCanDeviceStyte;
        if (i2 == 0) {
            string2 = getString(R.string.lb_no_media_information);
        } else if (i2 == 1) {
            string2 = "IPOD";
        } else if (i2 == 2) {
            string2 = "USB";
        }
        WgtSetText(R.id.ImgCarDeviceTitle, string2);
        SeekBar seekBar = (SeekBar) this.mView.findViewById(R.id.SkBarProgress);
        if (seekBar != null) {
            seekBar.setProgress(m_stBasicInfo.m_bySiYuPlayPercent);
        }
    }

    public int getSecFromPosition(int position) {
        int i = position / 60;
        if (i / 60 > 0) {
            int i2 = i % 60;
            int i3 = (i * 60) % 24;
            return position % 60;
        }
        if (i > 0) {
            int i4 = i % 60;
            return position % 60;
        }
        int i5 = position % 60;
        Log.i(TAG, "iSecond = " + i5);
        return i5;
    }

    public int getMinFromPosition(int position) {
        int i = position / 60;
        if (i / 60 > 0) {
            int i2 = position % 60;
            int i3 = i % 60;
            int i4 = (i * 60) % 24;
            return i3;
        }
        if (i > 0) {
            int i5 = position % 60;
            return i % 60;
        }
        int i6 = position % 60;
        return 0;
    }

    public int getHourFromPosition(int position) {
        int i = position / 60;
        int i2 = i / 60;
        if (i2 > 0) {
            int i3 = position % 60;
            int i4 = i % 60;
            return i2 % 24;
        }
        if (i > 0) {
            int i5 = position % 60;
            int i6 = i % 60;
            return 0;
        }
        int i7 = position % 60;
        return 0;
    }

    public static byte[] stringToUnicode(String s) {
        byte[] bArr = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            int i2 = i * 2;
            bArr[i2] = (byte) ((cCharAt >> '\b') & 255);
            bArr[i2 + 1] = (byte) (cCharAt & 255);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAudioFocus(int delayMs) {
        int iRequestAudioFocus = this.mAudioManager.requestAudioFocus(this.mNewVerAudioFocusListener, 3, 1);
        Log.i(TAG, "status = " + iRequestAudioFocus);
        if (iRequestAudioFocus == 0) {
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else if (iRequestAudioFocus == 2) {
            this.mPlaybackDelayed = true;
        } else if (iRequestAudioFocus == 1) {
            startConnectService();
        }
    }

    private void abandonAudioFocus() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.mNewVerAudioFocusListener);
        }
    }
}
