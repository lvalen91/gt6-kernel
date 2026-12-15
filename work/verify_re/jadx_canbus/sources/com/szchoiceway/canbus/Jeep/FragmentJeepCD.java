package com.szchoiceway.canbus.Jeep;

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
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepCD extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentJeepCD";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private FreqRecAdapter mFileLstAdapter = null;
    private ListView mLvFreqRecLst = null;
    private Vector<stJeepCDInfo.CDInforListHolder> mvtFreqRec = null;
    private RelativeLayout mViewRadioStationLst = null;
    private boolean mInitVar = false;
    private AudioManager mAudioManager = null;
    private final Object mFocusLock = new Object();
    private boolean mPlaybackDelayed = false;
    private boolean mAndroidAudioMngStandard = false;
    private consoleModule mModule = new consoleModule();
    private View.OnKeyListener mMyKeyEvt = new View.OnKeyListener() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.1
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            Log.i(FragmentJeepCD.TAG, "onKey: keyCode = " + keyCode);
            if (keyCode != 4 || FragmentJeepCD.this.mViewRadioStationLst == null || FragmentJeepCD.this.mViewRadioStationLst.getVisibility() != 0) {
                return false;
            }
            FragmentJeepCD.this.mViewRadioStationLst.setVisibility(8);
            return true;
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 4101) {
                switch (i) {
                    case 4096:
                        FragmentJeepCD.this.GetstBasicInfoInfo();
                        FragmentJeepCD.this.OnRefreshCarSetInofo();
                        break;
                    case 4097:
                        if (FragmentJeepCD.this.getActivity() != null) {
                            FragmentJeepCD.this.getActivity().finish();
                        }
                        break;
                    case 4098:
                        FragmentJeepCD.this.OnKeyEvent((byte) (msg.arg1 & 255));
                        break;
                }
            }
            if (msg.arg1 == 1) {
                return;
            }
            int i2 = msg.arg1;
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.4
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentJeepCD.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentJeepCD.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentJeepCD.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentJeepCD.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentJeepCD.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };
    private Handler mhander = new FreqListHandler(this);
    AdapterView.OnItemClickListener mMyListOnItemClick = new AdapterView.OnItemClickListener() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.5
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
            FragmentJeepCD.this.mFileLstAdapter.setSelectedPosition(arg2);
            int i = arg2 + 1;
            if (FragmentJeepCD.this.mAirSupplierID == 12 || FragmentJeepCD.this.mAirSupplierID == 25 || FragmentJeepCD.this.mAirSupplierID == 4) {
                byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 2, 16, 0};
                bArr[3] = (byte) (((byte) i) & 255);
                FragmentJeepCD.this.SendCmdLstToCanbus(bArr);
            } else {
                byte[] bArr2 = {-96, 3, 15, 0, 0};
                bArr2[3] = (byte) ((i >> 8) & 255);
                bArr2[4] = (byte) (((byte) i) & 255);
                FragmentJeepCD.this.SendCmdLstToCanbus(bArr2);
            }
            FragmentJeepCD.this.mFileLstAdapter.notifyDataSetChanged();
        }
    };
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.6
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentJeepCD.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                if (FragmentJeepCD.this.getActivity() != null) {
                    FragmentJeepCD.this.getActivity().finish();
                }
            } else {
                if (focusChange != -1) {
                    if (focusChange == 1 && FragmentJeepCD.this.mPlaybackDelayed) {
                        FragmentJeepCD.this.startConnectService();
                        return;
                    }
                    return;
                }
                if (FragmentJeepCD.this.getActivity() != null) {
                    FragmentJeepCD.this.getActivity().finish();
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
        unregisterReceiver();
        stopConntectService();
        super.onDestroy();
        StopPlayCarMedia();
        StopPlayCarMedia();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed()");
        RelativeLayout relativeLayout = this.mViewRadioStationLst;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return true;
        }
        this.mViewRadioStationLst.setVisibility(8);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepCD.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentJeepCD.TAG, "Thread run");
                    FragmentJeepCD.this.registerReceiver();
                    FragmentJeepCD.this.requestAudioFocus(500);
                    FragmentJeepCD.this.SendCmdLstToCanbus(new byte[]{-15, 1, 16});
                    FragmentJeepCD.this.PlayPauseCarMedia(true);
                    FragmentJeepCD.this.startConnectService();
                    FragmentJeepCD.this.GetstBasicInfoInfo();
                    FragmentJeepCD.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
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
        View viewInflate = inflater.inflate(R.layout.fragment_jeep_xp_cd, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnRandomMode, R.id.BtnLoopMode, R.id.BtnPlayPause, R.id.BtnNext, R.id.BtnPrev, R.id.BtnStationLst, R.id.kuaitui, R.id.kuaijin};
        for (int i = 0; i < 8; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        ListView listView = (ListView) view.findViewById(R.id.LvStationLst);
        this.mLvFreqRecLst = listView;
        if (listView != null) {
            this.mvtFreqRec = this.mApp.getCDLstRecord();
            FreqRecAdapter freqRecAdapter = new FreqRecAdapter();
            this.mFileLstAdapter = freqRecAdapter;
            this.mLvFreqRecLst.setAdapter((ListAdapter) freqRecAdapter);
            this.mLvFreqRecLst.setOnItemClickListener(this.mMyListOnItemClick);
            this.mhander.sendEmptyMessage(0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.ViewRadioStationLst);
        this.mViewRadioStationLst = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnLoopMode /* -1609957324 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    byte[] bArr = {EventUtils.MCU_KEY_RAIDO_BND, 2, 14, 0};
                    if (m_stBasicInfo.byPlayMode == 0) {
                        bArr[2] = 15;
                    } else {
                        bArr[2] = 14;
                    }
                    SendCmdLstToCanbus(bArr);
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 17, 0, 0});
                }
                break;
            case R.id.BtnNext /* -1609957318 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 4, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 1, 0, 0});
                }
                break;
            case R.id.BtnPlayPause /* -1609956845 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    byte[] bArr2 = {EventUtils.MCU_KEY_RAIDO_BND, 2, 1, 0};
                    if (m_stBasicInfo.byPlayState == 3) {
                        bArr2[2] = 1;
                    } else {
                        bArr2[2] = 2;
                    }
                    SendCmdLstToCanbus(bArr2);
                } else {
                    byte[] bArr3 = {-96, 3, 2, 0, 0};
                    if (m_stBasicInfo.byPlayState == 1) {
                        bArr3[2] = 20;
                    } else {
                        bArr3[2] = 19;
                    }
                    SendCmdLstToCanbus(bArr3);
                }
                break;
            case R.id.BtnPrev /* -1609956842 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 3, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 2, 0, 0});
                    try {
                        Thread.sleep(30L);
                        break;
                    } catch (InterruptedException unused) {
                    }
                    SendCmdLstToCanbus(new byte[]{-15, 1, 16});
                }
                break;
            case R.id.BtnRandomMode /* -1609956379 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    byte[] bArr4 = {EventUtils.MCU_KEY_RAIDO_BND, 2, 9, 0};
                    if (m_stBasicInfo.byPlayMode == 1) {
                        bArr4[2] = 10;
                    } else {
                        bArr4[2] = 9;
                    }
                    SendCmdLstToCanbus(bArr4);
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 8, 0, 0});
                }
                break;
            case R.id.BtnStationLst /* -1609956355 */:
                RelativeLayout relativeLayout = this.mViewRadioStationLst;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                break;
            case R.id.kuaijin /* -1609953618 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 5, 0});
                }
                break;
            case R.id.kuaitui /* -1609953617 */:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 6, 0});
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
                if (Build.VERSION.SDK_INT < 25 && this.mCustomerType == 4) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CMMB.getIntValue(), true);
                } else {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                }
            }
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
                byte[] bArr = {-112, 31, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                ArrayCopyUtil.arraycopy(stringToUnicode("AUDIO OFF"), 0, bArr, 3, 18);
                SendCmdLstToCanbus(bArr);
                if (getActivity() != null) {
                    getActivity().finish();
                }
                break;
            case 2:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 4, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 1, 0, 0});
                }
                break;
            case 3:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 3, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-96, 3, 2, 0, 0});
                    SendCmdLstToCanbus(new byte[]{-15, 1, 16});
                }
                break;
            case 4:
            case 5:
            case 6:
                byte[] bArr2 = {-96, 3, 2, 0, 0};
                if (m_stBasicInfo.byPlayState == 1) {
                    bArr2[2] = 20;
                } else {
                    bArr2[2] = 19;
                }
                SendCmdLstToCanbus(bArr2);
                break;
        }
    }

    public void sendConsoleCmd(byte cmd, byte val) {
        SendCmdLstToCanbus(new byte[]{-58, 2, cmd, val});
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
                for (int i4 = 0; i4 < length; i4++) {
                    bArr2[i4 + 2] = bArr[i4];
                }
                this.mApp.getEvtService().sendCanbusData(bArr2);
                Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepCD.this.mhandler.sendMessage(FragmentJeepCD.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        if (this.mAirSupplierID == 3 || this.mAirSupplierID == 7) {
            m_stBasicInfo = BGJeepCan.GetstBasicInfo();
        } else if (this.mAirSupplierID == 4 || this.mAirSupplierID == 12 || this.mAirSupplierID == 25) {
            m_stBasicInfo = SPJeepCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = JeepCan.GetstBasicInfo();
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

    private String size2string(long size, float f) {
        return new DecimalFormat("0.0").format(size * f);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void WgtChkSetValue(int iResID, boolean bChk) {
        CheckBox checkBox;
        View view = this.mView;
        if (view == null || (checkBox = (CheckBox) view.findViewById(iResID)) == null) {
            return;
        }
        checkBox.setChecked(bChk);
    }

    public void OnRefreshCarSetInofo() {
        if (getActivity() == null || this.mView == null) {
            return;
        }
        switch (m_stBasicInfo.byPlayState) {
            case 0:
                WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_no_dish));
                break;
            case 1:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_loading));
                } else {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_playing));
                    WgtChkSetValue(R.id.ChkPlayPause, true);
                }
                break;
            case 2:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_read));
                } else {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_loading));
                }
                break;
            case 3:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_playing));
                    WgtChkSetValue(R.id.ChkPlayPause, true);
                } else {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_read));
                }
                break;
            case 4:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_pause));
                    WgtChkSetValue(R.id.ChkPlayPause, false);
                } else {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_dish_out));
                }
                break;
            case 5:
                if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_dish_out));
                } else {
                    WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_pause));
                    WgtChkSetValue(R.id.ChkPlayPause, false);
                }
                break;
            case 6:
                WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_stop));
                break;
            case 8:
                WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_for_music));
                break;
            case 9:
                WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_error));
                break;
        }
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 25 || this.mAirSupplierID == 4) {
            byte b = m_stBasicInfo.byPlayMode;
            if (b == 0) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_loop));
            } else if (b == 1) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_random));
            } else if (b == 2) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_normal_mode));
            }
        } else {
            if (m_stBasicInfo.byPlayState == 1) {
                WgtChkSetValue(R.id.ChkPlayPause, true);
            } else {
                WgtChkSetValue(R.id.ChkPlayPause, false);
            }
            byte b2 = m_stBasicInfo.byPlayMode;
            if (b2 == 0) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_normal_mode));
            } else if (b2 == 1) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_random));
            } else if (b2 == 2) {
                WgtSetText(R.id.TvPlayMode, getString(R.string.lb_loop));
            }
        }
        WgtSetText(R.id.TvCurPlayTrack, String.format("T-%03d", Integer.valueOf(m_stBasicInfo.iCurrentTotal)));
        Log.e(TAG, "m_stBasicInfo.iCurrentTotal = " + m_stBasicInfo.iCurrentTotal);
        SeekBar seekBar = (SeekBar) this.mView.findViewById(R.id.SkBarProgress);
        if (seekBar != null) {
            seekBar.setMax(m_stBasicInfo.iCurrTotalTimer);
            seekBar.setProgress((m_stBasicInfo.iCurrentHour * 60 * 60) + (m_stBasicInfo.iCurrentMin * 60) + m_stBasicInfo.iCurrentSec);
        }
        int secFromPosition = getSecFromPosition(m_stBasicInfo.iCurrTotalTimer);
        int minFromPosition = getMinFromPosition(m_stBasicInfo.iCurrTotalTimer);
        int hourFromPosition = getHourFromPosition(m_stBasicInfo.iCurrTotalTimer);
        WgtSetText(R.id.TvCurrTime, String.format("%02d:%02d:%02d", Integer.valueOf(m_stBasicInfo.iCurrentHour), Integer.valueOf(m_stBasicInfo.iCurrentMin), Integer.valueOf(m_stBasicInfo.iCurrentSec)));
        WgtSetText(R.id.TvTotTime, String.format("%02d:%02d:%02d", Integer.valueOf(hourFromPosition), Integer.valueOf(minFromPosition), Integer.valueOf(secFromPosition)));
        WgtSetText(R.id.tvTrackInfor, "");
        WgtSetText(R.id.tvAlbumInfor, "");
        WgtSetText(R.id.tvArtistInfor, "");
        WgtSetText(R.id.tvTrackInfor, m_stBasicInfo.strSongInfort);
        WgtSetText(R.id.tvAlbumInfor, m_stBasicInfo.strAlbumInfort);
        WgtSetText(R.id.tvArtistInfor, m_stBasicInfo.strsingerInfort);
        if (this.mFileLstAdapter != null) {
            this.mhander.sendEmptyMessage(0);
            this.mFileLstAdapter.notifyDataSetChanged();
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

    private static class FreqListHandler extends Handler {
        WeakReference<FragmentJeepCD> base;

        public FreqListHandler(FragmentJeepCD page) {
            this.base = new WeakReference<>(page);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            FragmentJeepCD fragmentJeepCD = this.base.get();
            if (fragmentJeepCD == null) {
                sendEmptyMessageDelayed(0, 200L);
                return;
            }
            if (fragmentJeepCD.getActivity() == null) {
                return;
            }
            CanApp canApp = (CanApp) fragmentJeepCD.getActivity().getApplication();
            if (canApp == null) {
                sendEmptyMessageDelayed(0, 200L);
                return;
            }
            if (msg.what == 0) {
                if (fragmentJeepCD.mvtFreqRec != null || canApp.getCDLstRecCount() <= 0) {
                    if (fragmentJeepCD.mvtFreqRec != null && fragmentJeepCD.mvtFreqRec.size() != canApp.getCDLstRecCount()) {
                        fragmentJeepCD.mvtFreqRec.clear();
                        fragmentJeepCD.mvtFreqRec = null;
                        fragmentJeepCD.mvtFreqRec = canApp.getCDLstRecord();
                        if (fragmentJeepCD.mFileLstAdapter != null) {
                            fragmentJeepCD.mFileLstAdapter.notifyDataSetChanged();
                        }
                    }
                } else {
                    fragmentJeepCD.mvtFreqRec = canApp.getCDLstRecord();
                    if (fragmentJeepCD.mFileLstAdapter != null) {
                        fragmentJeepCD.mFileLstAdapter.notifyDataSetChanged();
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
            if (FragmentJeepCD.this.mvtFreqRec == null) {
                return 0;
            }
            return FragmentJeepCD.this.mvtFreqRec.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FragmentJeepCD.this.mvtFreqRec == null || position < 0 || position >= FragmentJeepCD.this.mvtFreqRec.size()) {
                return null;
            }
            return FragmentJeepCD.this.mvtFreqRec.get(position);
        }

        public void setSelectedPosition(int position) {
            this.selectedPosition = position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FragmentJeepCD.this.getLayoutInflater().inflate(R.layout.bentian_car_freq_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvFreqCurrentNum);
            TextView textView2 = (TextView) convertView.findViewById(R.id.TvFrequency);
            if (FragmentJeepCD.this.mvtFreqRec != null && position >= 0 && position < FragmentJeepCD.this.mvtFreqRec.size()) {
                stJeepCDInfo.CDInforListHolder cDInforListHolder = (stJeepCDInfo.CDInforListHolder) FragmentJeepCD.this.mvtFreqRec.get(position);
                if (textView != null) {
                    textView.setText(cDInforListHolder.miCurrTrackNum);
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
