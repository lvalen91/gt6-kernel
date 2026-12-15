package com.szchoiceway.canbus.Bentley;

import android.content.res.Configuration;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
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
public class FragmentBentleyCD extends FragmentCanBase implements View.OnClickListener, View.OnTouchListener {
    public static final String TAG = "FragmentBentleyCD";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private boolean mNightMode;
    private View mView = null;
    private RadioButton mRbDie1 = null;
    private RadioButton mRbDie2 = null;
    private RadioButton mRbDie3 = null;
    private RadioButton mRbDie4 = null;
    private RadioButton mRbDie5 = null;
    private RadioButton mRbDie6 = null;
    private View mLayRearMedia = null;
    private boolean bRearMedia = false;
    private boolean mInitVar = false;
    private AudioManager mAudioManager = null;
    private final Object mFocusLock = new Object();
    private boolean mPlaybackDelayed = false;
    private boolean mAndroidAudioMngStandard = false;
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyCD.2
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentBentleyCD.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentBentleyCD.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentBentleyCD.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid != 4101) {
                return;
            }
            Message messageObtainMessage2 = FragmentBentleyCD.this.mhandler.obtainMessage();
            messageObtainMessage2.what = iEvtMsgid;
            messageObtainMessage2.arg1 = wParam;
            messageObtainMessage2.arg2 = lParam;
            FragmentBentleyCD.this.mhandler.sendMessage(messageObtainMessage2);
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyCD.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 4096:
                    FragmentBentleyCD.this.GetstBasicInfo();
                    FragmentBentleyCD.this.OnRefreshCarSetInofo();
                    break;
                case 4097:
                    if (FragmentBentleyCD.this.getActivity() != null) {
                        FragmentBentleyCD.this.getActivity().finish();
                    }
                    break;
                case 4098:
                    FragmentBentleyCD.this.OnKeyEvent((byte) (msg.arg1 & 255));
                    break;
            }
        }
    };
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyCD.4
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentBentleyCD.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                if (FragmentBentleyCD.this.getActivity() != null) {
                    FragmentBentleyCD.this.getActivity().finish();
                }
            } else {
                if (focusChange != -1) {
                    if (focusChange == 1 && FragmentBentleyCD.this.mPlaybackDelayed) {
                        FragmentBentleyCD.this.startConnectService();
                        return;
                    }
                    return;
                }
                if (FragmentBentleyCD.this.getActivity() != null) {
                    FragmentBentleyCD.this.getActivity().finish();
                }
            }
        }
    };

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        return false;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
        this.mAudioManager = (AudioManager) getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        abandonAudioFocus();
        if (this.mApp != null && this.mApp.getEvtService() != null) {
            try {
                if (this.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_NULL.getIntValue(), false);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        stopConntectService();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed() bRearMedia = " + this.bRearMedia);
        if (!this.bRearMedia) {
            return true;
        }
        View view = this.mLayRearMedia;
        if (view == null) {
            return false;
        }
        view.setVisibility(8);
        return false;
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyCD.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentBentleyCD.TAG, "Thread run");
                    FragmentBentleyCD.this.requestAudioFocus(500);
                    FragmentBentleyCD.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        } else {
            try {
                if (this.mApp != null && this.mApp.getEvtService() != null) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        sendQToCan((byte) 86);
        sendQToCan((byte) 87);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
            sendCarSrc(this.bRearMedia);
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

    private void sendCarSrc(boolean bRearMedia) {
        byte[] bArr = {-64, 8, 48, 0, 0, 0, 0, 0, 0, 0};
        if (bRearMedia) {
            bArr[2] = 49;
        }
        SendCmdLstToCanbus(bArr);
    }

    public void OnKeyEvent(byte key) {
        if (key == 2) {
            sendCDCmd(2, 1);
            return;
        }
        if (key == 3) {
            sendCDCmd(2, 0);
            return;
        }
        if (key == 4 || key == 5 || key == 6) {
            if (m_stBasicInfo.iPlayStatus == 5) {
                sendCDCmd(1, 0);
            } else {
                sendCDCmd(1, 1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_bentley_cd, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        initView(view);
    }

    private void initView(View view) {
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        int[] iArr = {R.id.BtnPlayPause, R.id.BtnPrev, R.id.kuaitui, R.id.kuaijin, R.id.BtnNext, R.id.BtnScan, R.id.BtnShuffle, R.id.BtnRpt, R.id.btnRearMedia, R.id.btnRearSrc, R.id.btnCarCDMedia};
        for (int i = 0; i < 11; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mRbDie1 = (RadioButton) view.findViewById(R.id.die1);
        this.mRbDie2 = (RadioButton) view.findViewById(R.id.die2);
        this.mRbDie3 = (RadioButton) view.findViewById(R.id.die3);
        this.mRbDie4 = (RadioButton) view.findViewById(R.id.die4);
        this.mRbDie5 = (RadioButton) view.findViewById(R.id.die5);
        this.mRbDie6 = (RadioButton) view.findViewById(R.id.die6);
        int[] iArr2 = {R.id.die1, R.id.die2, R.id.die3, R.id.die4, R.id.die5, R.id.die6};
        for (int i2 = 0; i2 < 6; i2++) {
            RadioButton radioButton = (RadioButton) view.findViewById(iArr2[i2]);
            if (radioButton != null && m_stBasicInfo.iCurPlayDisc - 1 >= 0 && m_stBasicInfo.iCurPlayDisc - 1 < 6) {
                if (m_stBasicInfo.iCurPlayDisc - 1 == i2) {
                    radioButton.setChecked(true);
                } else {
                    radioButton.setChecked(false);
                }
            }
        }
        RadioButton radioButton2 = this.mRbDie1;
        if (radioButton2 != null) {
            radioButton2.setOnClickListener(this);
        }
        RadioButton radioButton3 = this.mRbDie2;
        if (radioButton3 != null) {
            radioButton3.setOnClickListener(this);
        }
        RadioButton radioButton4 = this.mRbDie3;
        if (radioButton4 != null) {
            radioButton4.setOnClickListener(this);
        }
        RadioButton radioButton5 = this.mRbDie4;
        if (radioButton5 != null) {
            radioButton5.setOnClickListener(this);
        }
        RadioButton radioButton6 = this.mRbDie5;
        if (radioButton6 != null) {
            radioButton6.setOnClickListener(this);
        }
        RadioButton radioButton7 = this.mRbDie6;
        if (radioButton7 != null) {
            radioButton7.setOnClickListener(this);
        }
        this.mLayRearMedia = view.findViewById(R.id.layRearMedia);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext /* -1609957318 */:
                sendCDCmd(2, 1);
                break;
            case R.id.BtnPlayPause /* -1609956845 */:
                if (m_stBasicInfo.iPlayStatus == 5) {
                    sendCDCmd(1, 0);
                } else {
                    sendCDCmd(1, 1);
                }
                break;
            case R.id.BtnPrev /* -1609956842 */:
                sendCDCmd(2, 0);
                break;
            case R.id.BtnRpt /* -1609956364 */:
                sendCDCmd(3, 1);
                break;
            case R.id.BtnScan /* -1609956363 */:
                sendCDCmd(3, 2);
                break;
            case R.id.BtnShuffle /* -1609956359 */:
                sendCDCmd(3, 0);
                break;
            case R.id.btnCarCDMedia /* -1609954996 */:
            case R.id.btnRearMedia /* -1609954519 */:
                View view2 = this.mLayRearMedia;
                if (view2 != null) {
                    if (view2.getVisibility() == 8) {
                        this.mLayRearMedia.setVisibility(0);
                        WgtSetShowHide(R.id.btnRearMedia, false);
                        this.bRearMedia = true;
                    } else {
                        this.mLayRearMedia.setVisibility(8);
                        WgtSetShowHide(R.id.btnRearMedia, true);
                        this.bRearMedia = false;
                    }
                    sendCarSrc(this.bRearMedia);
                }
                break;
            case R.id.btnRearSrc /* -1609954503 */:
                SendCmdLstToCanbus(new byte[]{-41, 1, 1});
                break;
            case R.id.die1 /* -1609954070 */:
                sendCDCmd(4, 1);
                break;
            case R.id.die2 /* -1609954069 */:
                sendCDCmd(4, 2);
                break;
            case R.id.die3 /* -1609954068 */:
                sendCDCmd(4, 3);
                break;
            case R.id.die4 /* -1609954067 */:
                sendCDCmd(4, 4);
                break;
            case R.id.die5 /* -1609954066 */:
                sendCDCmd(4, 5);
                break;
            case R.id.die6 /* -1609954065 */:
                sendCDCmd(4, 6);
                break;
            case R.id.kuaijin /* -1609953618 */:
                sendCDCmd(2, 2);
                break;
            case R.id.kuaitui /* -1609953617 */:
                sendCDCmd(2, 3);
                break;
        }
    }

    private void sendCDCmd(int cmd, int data) {
        Log.i(TAG, "sendCDCmd: cmd = " + cmd + ", data = " + data);
        SendCmdLstToCanbus(new byte[]{-42, 2, (byte) cmd, (byte) data});
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String str;
        String string3;
        if (this.mView == null || getContext() == null || getActivity() == null) {
            return;
        }
        switch (m_stBasicInfo.iPlayStatus) {
            case 1:
                string = getString(R.string.lbl_no_disc);
                break;
            case 2:
                string = getString(R.string.lbl_reading_disc);
                break;
            case 3:
                string = getString(R.string.lbl_error_disc);
                break;
            case 4:
                string = getString(R.string.lb_plady_state);
                break;
            case 5:
                string = getString(R.string.lb_pause_state);
                break;
            case 6:
                string = getString(R.string.lbl_out_disc);
                break;
            default:
                string = getString(R.string.lb_stop_state);
                break;
        }
        WgtSetText(R.id.tvPlayStatus, string);
        switch (m_stBasicInfo.iCurPlayDisc) {
            case 1:
                string2 = getString(R.string.lb_disc1);
                break;
            case 2:
                string2 = getString(R.string.lb_disc2);
                break;
            case 3:
                string2 = getString(R.string.lb_disc3);
                break;
            case 4:
                string2 = getString(R.string.lb_disc4);
                break;
            case 5:
                string2 = getString(R.string.lb_disc5);
                break;
            case 6:
                string2 = getString(R.string.lb_disc6);
                break;
            default:
                string2 = getString(R.string.lbl_no_disc);
                break;
        }
        WgtSetText(R.id.tvCurPlayDisc, string2);
        if (m_stBasicInfo.bDisc1) {
            RadioButton radioButton = this.mRbDie1;
            if (radioButton != null) {
                radioButton.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie1.setEnabled(true);
                this.mRbDie1.setClickable(true);
            }
        } else {
            RadioButton radioButton2 = this.mRbDie1;
            if (radioButton2 != null) {
                if (this.mNightMode) {
                    radioButton2.setTextColor(-1);
                } else {
                    radioButton2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        if (m_stBasicInfo.bDisc2) {
            RadioButton radioButton3 = this.mRbDie2;
            if (radioButton3 != null) {
                radioButton3.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie2.setEnabled(true);
                this.mRbDie2.setClickable(true);
            }
        } else {
            RadioButton radioButton4 = this.mRbDie2;
            if (radioButton4 != null) {
                if (this.mNightMode) {
                    radioButton4.setTextColor(-1);
                } else {
                    radioButton4.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        if (m_stBasicInfo.bDisc3) {
            RadioButton radioButton5 = this.mRbDie3;
            if (radioButton5 != null) {
                radioButton5.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie3.setEnabled(true);
                this.mRbDie3.setClickable(true);
            }
        } else {
            RadioButton radioButton6 = this.mRbDie3;
            if (radioButton6 != null) {
                if (this.mNightMode) {
                    radioButton6.setTextColor(-1);
                } else {
                    radioButton6.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        if (m_stBasicInfo.bDisc4) {
            RadioButton radioButton7 = this.mRbDie4;
            if (radioButton7 != null) {
                radioButton7.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie4.setEnabled(true);
                this.mRbDie4.setClickable(true);
            }
        } else {
            RadioButton radioButton8 = this.mRbDie4;
            if (radioButton8 != null) {
                if (this.mNightMode) {
                    radioButton8.setTextColor(-1);
                } else {
                    radioButton8.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        if (m_stBasicInfo.bDisc5) {
            RadioButton radioButton9 = this.mRbDie5;
            if (radioButton9 != null) {
                radioButton9.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie5.setEnabled(true);
                this.mRbDie5.setClickable(true);
            }
        } else {
            RadioButton radioButton10 = this.mRbDie5;
            if (radioButton10 != null) {
                if (this.mNightMode) {
                    radioButton10.setTextColor(-1);
                } else {
                    radioButton10.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        if (m_stBasicInfo.bDisc6) {
            RadioButton radioButton11 = this.mRbDie6;
            if (radioButton11 != null) {
                radioButton11.setTextColor(Color.parseColor("#2782FF"));
                this.mRbDie6.setEnabled(true);
                this.mRbDie6.setClickable(true);
            }
        } else {
            RadioButton radioButton12 = this.mRbDie6;
            if (radioButton12 != null) {
                if (this.mNightMode) {
                    radioButton12.setTextColor(-1);
                } else {
                    radioButton12.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        String string4 = "";
        WgtSetText(R.id.tvCurTrack, m_stBasicInfo.bPlayTrackNumber + "");
        int i = m_stBasicInfo.bPlayTime % 60;
        int i2 = (m_stBasicInfo.bPlayTime / 60) % 60;
        int i3 = (m_stBasicInfo.bPlayTime / EventUtils.CARTYPE_JiLi_EC7) % 24;
        if (i3 > 0) {
            str = String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(i));
        } else {
            str = String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i));
        }
        WgtSetText(R.id.tvCurTime, str);
        ShowWgt(R.id.tvScan, m_stBasicInfo.bDiscScan);
        ShowWgt(R.id.tvShuffle, m_stBasicInfo.bDiscShuffle);
        if (m_stBasicInfo.bDiscRpt == 1) {
            ShowWgt(R.id.tvRpt, true);
            string4 = getString(R.string.lbl_file);
        } else if (m_stBasicInfo.bDiscRpt == 2) {
            ShowWgt(R.id.tvRpt, true);
            string4 = "CD";
        } else {
            ShowWgt(R.id.tvRpt, false);
        }
        WgtSetText(R.id.tvRpt, string4);
        onRefreshDisc();
        if (m_stBasicInfo.iRearPlaysource == 1) {
            string3 = getString(R.string.lbl_rear_media) + ": RADIO";
        } else if (m_stBasicInfo.iRearPlaysource == 2) {
            string3 = getString(R.string.lbl_rear_media) + ": USB";
        } else if (m_stBasicInfo.iRearPlaysource == 3) {
            string3 = getString(R.string.lbl_rear_media) + ": HDMI";
        } else if (m_stBasicInfo.iRearPlaysource == 4) {
            string3 = getString(R.string.lbl_rear_media) + ": AUX";
        } else {
            string3 = getString(R.string.lbl_rear_media);
        }
        WgtSetText(R.id.tvRearMediaInfo, string3);
    }

    private void onRefreshDisc() {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.die1, R.id.die2, R.id.die3, R.id.die4, R.id.die5, R.id.die6};
        for (int i = 0; i < 6; i++) {
            RadioButton radioButton = (RadioButton) this.mView.findViewById(iArr[i]);
            if (radioButton != null) {
                if (m_stBasicInfo.iCurPlayDisc - 1 >= 0 && m_stBasicInfo.iCurPlayDisc - 1 < 6) {
                    if (m_stBasicInfo.iCurPlayDisc - 1 == i) {
                        radioButton.setChecked(true);
                    } else {
                        radioButton.setChecked(false);
                    }
                } else {
                    radioButton.setChecked(false);
                }
            }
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

    private void ShowWgt(int resID, boolean bShow) {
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

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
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

    public boolean isLunarSetting() {
        String languageEnv = getLanguageEnv();
        if (languageEnv != null) {
            return languageEnv.trim().equals("zh-CN") || languageEnv.trim().equals("zh-TW");
        }
        return false;
    }

    private String getLanguageEnv() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String lowerCase = locale.getCountry().toLowerCase();
        if ("zh".equals(language)) {
            if ("cn".equals(lowerCase)) {
                return "zh-CN";
            }
            return "tw".equals(lowerCase) ? "zh-TW" : language;
        }
        if (!"pt".equals(language)) {
            return language;
        }
        if ("br".equals(lowerCase)) {
            return "pt-BR";
        }
        return "pt".equals(lowerCase) ? "pt-PT" : language;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        String str = TAG;
        Log.d(str, "onConfigurationChanged" + newConfig);
        Log.d(str, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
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
