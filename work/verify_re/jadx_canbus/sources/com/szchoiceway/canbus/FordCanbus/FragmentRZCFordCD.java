package com.szchoiceway.canbus.FordCanbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Jeep.stJeepCDInfo;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.view.DayNightImageButton;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class FragmentRZCFordCD extends FragmentCanBase implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
    private static final int EVENT_SEND_KEEPDOWN = 508;
    public static final String TAG = "FragmentRZCFordCD";
    public static com.szchoiceway.canbus.FocusCanbus.stBasicInfo m_stBasicInfo = new com.szchoiceway.canbus.FocusCanbus.stBasicInfo();
    private View mView = null;
    private consoleModule mModule = new consoleModule();
    private boolean mInitVar = false;
    private FreqRecAdapter mFileLstAdapter = null;
    private ListView mLvFreqRecLst = null;
    private Vector<stJeepCDInfo.CDInforListHolder> mvtFreqRec = null;
    private ImageButton mBtnPlayPause = null;
    private DayNightImageButton mBtnMusicRandom = null;
    private DayNightImageButton mBtnLoopMode = null;
    private View mRlMusicList = null;
    private long mCurTick = 0;
    private AudioManager mAudioManager = null;
    private final Object mFocusLock = new Object();
    private boolean mPlaybackDelayed = false;
    private View.OnKeyListener mMyKeyEvt = new View.OnKeyListener() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.1
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            Log.i(FragmentRZCFordCD.TAG, "onKey: keyCode = " + keyCode);
            if (keyCode != 4 || FragmentRZCFordCD.this.mRlMusicList == null || FragmentRZCFordCD.this.mRlMusicList.getVisibility() != 0) {
                return false;
            }
            FragmentRZCFordCD.this.mRlMusicList.setVisibility(8);
            return true;
        }
    };
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.3
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentRZCFordCD.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                if (FragmentRZCFordCD.this.getActivity() != null) {
                    FragmentRZCFordCD.this.getActivity().finish();
                }
            } else {
                if (focusChange != -1) {
                    if (focusChange == 1 && FragmentRZCFordCD.this.mPlaybackDelayed) {
                        FragmentRZCFordCD.this.startConnectService();
                        return;
                    }
                    return;
                }
                if (FragmentRZCFordCD.this.getActivity() != null) {
                    FragmentRZCFordCD.this.getActivity().finish();
                }
            }
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 508) {
                removeMessages(508);
                Message messageObtainMessage = obtainMessage();
                int i2 = msg.arg1 == 33 ? 42 : 0;
                if (msg.arg1 == 34) {
                    i2 = 43;
                }
                FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, (byte) i2, 0});
                messageObtainMessage.what = 508;
                messageObtainMessage.arg1 = msg.arg1;
                messageObtainMessage.arg2 = msg.arg2;
                sendMessageDelayed(messageObtainMessage, 200L);
                return;
            }
            if (i != 4101) {
                switch (i) {
                    case 4096:
                        FragmentRZCFordCD.this.GetstBasicInfoInfo();
                        FragmentRZCFordCD.this.OnRefreshCarSetInofo();
                        break;
                    case 4097:
                        if ((msg.arg1 & 255) != EventUtils.eSrcMode.SRC_IDLE_MODE.getIntValue() && FragmentRZCFordCD.this.getActivity() != null) {
                            FragmentRZCFordCD.this.getActivity().finish();
                        }
                        break;
                    case 4098:
                        FragmentRZCFordCD.this.OnKeyEvent((byte) (msg.arg1 & 255));
                        break;
                }
                return;
            }
            if (msg.arg1 == 1) {
                return;
            }
            int i3 = msg.arg1;
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.5
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                Message messageObtainMessage = FragmentRZCFordCD.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = lParam;
                messageObtainMessage.what = 4097;
                FragmentRZCFordCD.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage2 = FragmentRZCFordCD.this.mhandler.obtainMessage();
                messageObtainMessage2.what = 4098;
                messageObtainMessage2.arg1 = lParam;
                FragmentRZCFordCD.this.mhandler.sendMessage(messageObtainMessage2);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage3 = FragmentRZCFordCD.this.mhandler.obtainMessage();
                messageObtainMessage3.what = iEvtMsgid;
                messageObtainMessage3.arg1 = wParam;
                messageObtainMessage3.arg2 = lParam;
                FragmentRZCFordCD.this.mhandler.sendMessage(messageObtainMessage3);
            }
        }
    };
    private Handler mhander = new FreqListHandler(this);
    AdapterView.OnItemClickListener mMyListOnItemClick = new AdapterView.OnItemClickListener() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.6
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
            FragmentRZCFordCD.this.mFileLstAdapter.setSelectedPosition(arg2);
            FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 45, (byte) arg2});
            FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
            FragmentRZCFordCD.this.mFileLstAdapter.notifyDataSetChanged();
        }
    };

    public void OnKeyEvent(byte key) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        this.mAudioManager = (AudioManager) getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.mApp != null && this.mApp.getEvtService() != null) {
            int validMode = 0;
            try {
                validMode = this.mApp.getEvtService().getValidMode();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (validMode != EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue() && validMode != EventUtils.eSrcMode.SRC_RADIO.getIntValue() && validMode != EventUtils.eSrcMode.SRC_SXM.getIntValue()) {
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 1, 1});
            }
        }
        abandonAudioFocus();
        unregisterReceiver();
        stopConntectService();
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed()");
        View view = this.mRlMusicList;
        if (view == null || view.getVisibility() != 0) {
            return true;
        }
        this.mRlMusicList.setVisibility(8);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
        this.mhandler.removeMessages(508);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        View view = this.mRlMusicList;
        if (view != null && view.getVisibility() == 0) {
            this.mRlMusicList.setVisibility(8);
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentRZCFordCD.TAG, "Thread run");
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 32, 0});
                    FragmentRZCFordCD.this.requestAudioFocus(500);
                    FragmentRZCFordCD.this.registerReceiver();
                    FragmentRZCFordCD.this.GetstBasicInfoInfo();
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 1, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-112, 2, 101, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-112, 2, 102, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-112, 2, 103, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-112, 2, 104, 0});
                    FragmentRZCFordCD.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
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
        if (this.mInitVar) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 1, 0});
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_cd_rzc, (ViewGroup) null, false);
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
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(this.mMyKeyEvt);
        int[] iArr = {R.id.BtnRandomMode, R.id.BtnLoopMode, R.id.BtnPlayPause, R.id.BtnNext, R.id.BtnPrev, R.id.BtnMusicList};
        for (int i = 0; i < 6; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.BtnNext, R.id.BtnPrev};
        for (int i2 = 0; i2 < 2; i2++) {
            View viewFindViewById2 = view.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this);
            }
        }
        this.mBtnPlayPause = (ImageButton) view.findViewById(R.id.BtnPlayPause);
        this.mBtnMusicRandom = (DayNightImageButton) view.findViewById(R.id.BtnRandomMode);
        this.mBtnLoopMode = (DayNightImageButton) view.findViewById(R.id.BtnLoopMode);
        this.mRlMusicList = view.findViewById(R.id.rlMusicList);
        ListView listView = (ListView) view.findViewById(R.id.rvMusicList);
        this.mLvFreqRecLst = listView;
        if (listView != null) {
            this.mvtFreqRec = this.mApp.getCDLstRecord();
            FreqRecAdapter freqRecAdapter = new FreqRecAdapter();
            this.mFileLstAdapter = freqRecAdapter;
            this.mLvFreqRecLst.setAdapter((ListAdapter) freqRecAdapter);
            this.mLvFreqRecLst.setOnItemClickListener(this.mMyListOnItemClick);
            this.mhander.sendEmptyMessage(0);
        }
        View view2 = this.mRlMusicList;
        if (view2 != null) {
            view2.setVisibility(8);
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

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int i;
        int id = v.getId();
        if (id == R.id.BtnNext) {
            m_stBasicInfo.bUSBArtistName = "";
            m_stBasicInfo.bUSBalbumName = "";
            i = 34;
        } else {
            if (id != R.id.BtnPrev) {
                return false;
            }
            m_stBasicInfo.bUSBArtistName = "";
            m_stBasicInfo.bUSBalbumName = "";
            i = 33;
        }
        if (event.getAction() == 0) {
            this.mhandler.removeMessages(508);
            if (i > 0) {
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, (byte) i, 0});
                Message messageObtainMessage = this.mhandler.obtainMessage();
                messageObtainMessage.what = 508;
                messageObtainMessage.arg1 = i;
                messageObtainMessage.arg2 = 1;
                this.mhandler.sendMessageDelayed(messageObtainMessage, 400L);
            }
        } else if (event.getAction() == 1) {
            this.mhandler.removeMessages(508);
            if (i > 0) {
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        int id = v.getId();
        if (id == R.id.BtnNext) {
            SendCmdLstToCanbus(new byte[]{-58, 3, -87, 43, 0});
            SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
            return false;
        }
        if (id != R.id.BtnPrev) {
            return false;
        }
        SendCmdLstToCanbus(new byte[]{-58, 3, -87, 42, 0});
        SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (v.getId()) {
            case R.id.BtnLoopMode /* -1609957324 */:
                byte[] bArr = {-58, 3, -87, 40, 0};
                if (m_stBasicInfo.bRepeatStatus == 1) {
                    bArr[3] = 39;
                }
                SendCmdLstToCanbus(bArr);
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                break;
            case R.id.BtnMusicList /* -1609957319 */:
                SendCmdLstToCanbus(new byte[]{-112, 2, 103, 0});
                View view = this.mRlMusicList;
                if (view != null) {
                    view.setVisibility(view.getVisibility() == 0 ? 8 : 0);
                }
                break;
            case R.id.BtnNext /* -1609957318 */:
                m_stBasicInfo.bUSBArtistName = "";
                m_stBasicInfo.bUSBalbumName = "";
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 34, 0});
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                break;
            case R.id.BtnPlayPause /* -1609956845 */:
                byte[] bArr2 = {-58, 3, -87, 36, 0};
                if (m_stBasicInfo.bPlayPauseStatus) {
                    bArr2[3] = 35;
                }
                SendCmdLstToCanbus(bArr2);
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                break;
            case R.id.BtnPrev /* -1609956842 */:
                m_stBasicInfo.bUSBArtistName = "";
                m_stBasicInfo.bUSBalbumName = "";
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 33, 0});
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                break;
            case R.id.BtnRandomMode /* -1609956379 */:
                byte[] bArr3 = {-58, 3, -87, 38, 0};
                if (m_stBasicInfo.bRandomStatus == 1) {
                    bArr3[3] = 37;
                }
                SendCmdLstToCanbus(bArr3);
                SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                break;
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT");
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        if (getContext() != null) {
            getContext().registerReceiver(this.mModule, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModule);
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentRZCFordCD.this.mhandler.sendMessage(FragmentRZCFordCD.this.mhandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT")) {
                int intExtra = intent.getIntExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 0);
                if (intExtra == 2) {
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 34, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                    return;
                }
                if (intExtra == 3) {
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 33, 0});
                    FragmentRZCFordCD.this.SendCmdLstToCanbus(new byte[]{-58, 3, -87, 0, 0});
                    return;
                }
                return;
            }
            if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
                int intExtra2 = intent.getIntExtra("ACC_Status", 0);
                Log.i(FragmentRZCFordCD.TAG, "iAccSleepStatus = " + intExtra2);
                if (intExtra2 == 1) {
                    return;
                }
                Message messageObtainMessage = FragmentRZCFordCD.this.mhandler.obtainMessage();
                messageObtainMessage.arg1 = 0;
                messageObtainMessage.what = 4097;
                FragmentRZCFordCD.this.mhandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = RZCFordCan.GetstBasicInfo();
    }

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtChkSetValue(int iResID, boolean bChk) {
        CheckBox checkBox;
        if (this.mView == null || getActivity() == null || (checkBox = (CheckBox) this.mView.findViewById(iResID)) == null) {
            return;
        }
        checkBox.setChecked(bChk);
    }

    public void OnRefreshCarSetInofo() {
        String str;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        int i = m_stBasicInfo.bCDStatus;
        if (i == 1) {
            str = "CD: " + getString(R.string.lb_no_dish);
        } else if (i == 2) {
            str = "CD: " + getString(R.string.lb_loading);
        } else if (i == 3) {
            str = "CD: " + getString(R.string.lb_dish_out);
        } else {
            str = i != 255 ? "" : "CD: " + getString(R.string.lb_error);
        }
        WgtSetText(R.id.TvPlayStatus, str);
        if (m_stBasicInfo.bPlayPauseStatus) {
            ImageButton imageButton = this.mBtnPlayPause;
            if (imageButton != null) {
                imageButton.setImageLevel(1);
            }
        } else {
            ImageButton imageButton2 = this.mBtnPlayPause;
            if (imageButton2 != null) {
                imageButton2.setImageLevel(0);
            }
        }
        if (m_stBasicInfo.bRandomStatus == 0) {
            DayNightImageButton dayNightImageButton = this.mBtnMusicRandom;
            if (dayNightImageButton != null) {
                dayNightImageButton.onBtnSelect(false);
            }
        } else {
            DayNightImageButton dayNightImageButton2 = this.mBtnMusicRandom;
            if (dayNightImageButton2 != null) {
                dayNightImageButton2.onBtnSelect(true);
            }
        }
        if (m_stBasicInfo.bRepeatStatus == 0) {
            DayNightImageButton dayNightImageButton3 = this.mBtnLoopMode;
            if (dayNightImageButton3 != null) {
                dayNightImageButton3.onBtnSelect(false);
            }
        } else {
            DayNightImageButton dayNightImageButton4 = this.mBtnLoopMode;
            if (dayNightImageButton4 != null) {
                dayNightImageButton4.onBtnSelect(true);
            }
        }
        WgtSetText(R.id.tvMusicName, getString(R.string.lb_tracks) + m_stBasicInfo.bCurTracksNum);
        WgtSetText(R.id.TvCurrTime, String.format("%02d:%02d:%02d", Integer.valueOf(getHourFromPosition(m_stBasicInfo.bCurTime)), Integer.valueOf(getMinFromPosition(m_stBasicInfo.bCurTime)), Integer.valueOf(getSecFromPosition(m_stBasicInfo.bCurTime))));
        WgtSetText(R.id.TvTotTime, String.format("%02d:%02d:%02d", Integer.valueOf(getHourFromPosition(m_stBasicInfo.bTotalTime)), Integer.valueOf(getMinFromPosition(m_stBasicInfo.bTotalTime)), Integer.valueOf(getSecFromPosition(m_stBasicInfo.bTotalTime))));
        WgtSetText(R.id.tvTrackInfor, m_stBasicInfo.bMusicName);
        WgtSetText(R.id.tvArtistInfor, m_stBasicInfo.bArtistName);
        WgtSetText(R.id.tvAlbumInfor, m_stBasicInfo.balbumName);
        SeekBar seekBar = (SeekBar) this.mView.findViewById(R.id.SkBarProgress);
        if (seekBar != null) {
            seekBar.setMax(m_stBasicInfo.bTotalTime);
            seekBar.setProgress(m_stBasicInfo.bCurTime);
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

    private static class FreqListHandler extends Handler {
        WeakReference<FragmentRZCFordCD> base;

        public FreqListHandler(FragmentRZCFordCD page) {
            this.base = new WeakReference<>(page);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            FragmentRZCFordCD fragmentRZCFordCD = this.base.get();
            if (fragmentRZCFordCD == null) {
                sendEmptyMessageDelayed(0, 200L);
                return;
            }
            if (fragmentRZCFordCD.getActivity() == null) {
                return;
            }
            CanApp canApp = (CanApp) fragmentRZCFordCD.getActivity().getApplication();
            if (canApp == null) {
                sendEmptyMessageDelayed(0, 200L);
                return;
            }
            if (msg.what == 0) {
                if (fragmentRZCFordCD.mvtFreqRec != null || canApp.getCDLstRecCount() <= 0) {
                    if (fragmentRZCFordCD.mvtFreqRec != null && fragmentRZCFordCD.mvtFreqRec.size() != canApp.getCDLstRecCount()) {
                        fragmentRZCFordCD.mvtFreqRec.clear();
                        fragmentRZCFordCD.mvtFreqRec = null;
                        fragmentRZCFordCD.mvtFreqRec = canApp.getCDLstRecord();
                        if (fragmentRZCFordCD.mFileLstAdapter != null) {
                            fragmentRZCFordCD.mFileLstAdapter.notifyDataSetChanged();
                        }
                    }
                } else {
                    fragmentRZCFordCD.mvtFreqRec = canApp.getCDLstRecord();
                    if (fragmentRZCFordCD.mFileLstAdapter != null) {
                        fragmentRZCFordCD.mFileLstAdapter.notifyDataSetChanged();
                    }
                }
                sendEmptyMessageDelayed(0, 200L);
            }
        }
    }

    private class FreqRecAdapter extends BaseAdapter {
        private int selectedPosition;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private FreqRecAdapter() {
            this.selectedPosition = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FragmentRZCFordCD.this.mvtFreqRec == null) {
                return 0;
            }
            return FragmentRZCFordCD.this.mvtFreqRec.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FragmentRZCFordCD.this.mvtFreqRec == null || position < 0 || position >= FragmentRZCFordCD.this.mvtFreqRec.size()) {
                return null;
            }
            return FragmentRZCFordCD.this.mvtFreqRec.get(position);
        }

        public void setSelectedPosition(int position) {
            this.selectedPosition = position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FragmentRZCFordCD.this.getLayoutInflater().inflate(R.layout.bentian_car_freq_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvFreqCurrentNum);
            TextView textView2 = (TextView) convertView.findViewById(R.id.TvFrequency);
            if (FragmentRZCFordCD.this.mvtFreqRec != null && position >= 0 && position < FragmentRZCFordCD.this.mvtFreqRec.size()) {
                stJeepCDInfo.CDInforListHolder cDInforListHolder = (stJeepCDInfo.CDInforListHolder) FragmentRZCFordCD.this.mvtFreqRec.get(position);
                if (textView != null) {
                    textView.setVisibility(8);
                    textView.setText("");
                }
                if (textView2 != null) {
                    textView2.setText(cDInforListHolder.mTrackName);
                }
            }
            if (this.selectedPosition == position) {
                convertView.setBackgroundColor(-12303292);
            } else {
                convertView.setBackgroundColor(0);
            }
            return convertView;
        }
    }
}
