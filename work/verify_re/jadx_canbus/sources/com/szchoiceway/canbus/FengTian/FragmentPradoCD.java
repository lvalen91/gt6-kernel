package com.szchoiceway.canbus.FengTian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.szchoiceway.camera.CameraManager;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightImageButton;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class FragmentPradoCD extends FragmentCanBase implements View.OnClickListener, View.OnTouchListener, RadioGroup.OnCheckedChangeListener {
    private static final int EVENT_AUTO_FULLSCREEN = 507;
    private static final int EVENT_OPEN_AVIN = 503;
    public static final String TAG = "FragmentPradoCD";
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    private static final Object mCameraBoject = new Object();
    private static int mSignalCount;
    private CameraManager mCameraManager;
    private boolean mNightMode;
    private View mView = null;
    private View mlytBottomPane = null;
    private View mvwBackgroud = null;
    private boolean mIsResume = false;
    private boolean mCameraIsOpen = false;
    private View mlytNosignalPane = null;
    private boolean mIsOpenCamera = false;
    private boolean mInitVar = false;
    private boolean mInFullScrMode = false;
    private consoleModule mModule = new consoleModule();
    private RadioButton mRbDie1 = null;
    private RadioButton mRbDie2 = null;
    private RadioButton mRbDie3 = null;
    private RadioButton mRbDie4 = null;
    private RadioButton mRbDie5 = null;
    private RadioButton mRbDie6 = null;
    private boolean mIsNeedSendDisc = false;
    private int die = 0;
    private int iDvdType = 0;
    private View ViewCDInfo = null;
    private View ViewDiscInfo = null;
    private View DVDVideoFangxiang = null;
    private byte[] mDVDTypeData = new byte[6];
    private boolean mIsResumed = false;
    private boolean isCameraOpened = false;
    boolean mBackEvent = false;
    private CamerasSignalDetection mCameraDetection = null;
    private SurfaceView mCameraPreview = null;
    private int mNoSignalCount = 0;
    private View mlytNosignalText = null;
    private AudioManager mAudioManager = null;
    private final Object mFocusLock = new Object();
    private boolean mPlaybackDelayed = false;
    private boolean mAndroidAudioMngStandard = true;
    private boolean isDestroyed = false;
    private AudioManager.OnAudioFocusChangeListener mNewVerAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.szchoiceway.canbus.FengTian.FragmentPradoCD.2
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Log.i(FragmentPradoCD.TAG, "mNewVerAudioFocusListener onAudioFocusChange = " + focusChange);
            if (focusChange == -2) {
                if (FragmentPradoCD.this.getActivity() != null) {
                    FragmentPradoCD.this.getActivity().finish();
                }
            } else {
                if (focusChange != -1) {
                    if (focusChange == 1 && FragmentPradoCD.this.mPlaybackDelayed) {
                        FragmentPradoCD.this.startConnectService();
                        return;
                    }
                    return;
                }
                if (FragmentPradoCD.this.getActivity() != null) {
                    FragmentPradoCD.this.getActivity().finish();
                }
            }
        }
    };
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentPradoCD.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == FragmentPradoCD.EVENT_OPEN_AVIN) {
                if (Build.VERSION.SDK_INT >= 25) {
                    if (FragmentPradoCD.this.mIsResume) {
                        FragmentPradoCD.this.mCameraDetection.startDetection();
                    }
                    try {
                        if (FragmentPradoCD.this.mApp == null || FragmentPradoCD.this.mApp.getEvtService() == null) {
                            return;
                        }
                        FragmentPradoCD.this.mApp.getEvtService().setCameraChannel("100");
                        return;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (FragmentPradoCD.this.mIsResume) {
                    FragmentPradoCD.this.setVehicle(true);
                    return;
                }
                return;
            }
            if (i == FragmentPradoCD.EVENT_AUTO_FULLSCREEN) {
                if (FragmentPradoCD.this.mlytBottomPane != null) {
                    FragmentPradoCD.this.mlytBottomPane.setVisibility(8);
                    return;
                }
                return;
            }
            if (i != 4352) {
                switch (i) {
                    case 4096:
                        FragmentPradoCD.this.OnRefreshCarSetInofo((byte[]) msg.obj);
                        break;
                    case 4097:
                        if (FragmentPradoCD.this.iDvdType == 1) {
                            if (Build.VERSION.SDK_INT >= 25) {
                                FragmentPradoCD.this.closeCamera();
                            } else {
                                FragmentPradoCD.this.setVehicle(false);
                            }
                        }
                        if (FragmentPradoCD.this.getActivity() != null) {
                            FragmentPradoCD.this.getActivity().finish();
                        }
                        break;
                    case 4098:
                        FragmentPradoCD.this.OnKeyEvent((byte) (msg.arg1 & 255));
                        break;
                    case 4099:
                        FragmentPradoCD.this.closeCamera();
                        break;
                    case 4100:
                        try {
                            if (FragmentPradoCD.this.isResumed()) {
                                FragmentPradoCD.this.mhandler.sendEmptyMessageDelayed(FragmentPradoCD.EVENT_OPEN_AVIN, 500L);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                        break;
                    case 4101:
                        if (msg.arg1 != 1) {
                            int i2 = msg.arg1;
                            break;
                        }
                        break;
                }
                return;
            }
            FragmentPradoCD.this.OnRefreshCarSetInofo2((byte[]) msg.obj);
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.FengTian.FragmentPradoCD.4
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            switch (iEvtMsgid) {
                case 4097:
                    FragmentPradoCD.this.mhandler.sendEmptyMessage(iEvtMsgid);
                    break;
                case 4098:
                    Message messageObtainMessage = FragmentPradoCD.this.mhandler.obtainMessage();
                    messageObtainMessage.what = 4098;
                    messageObtainMessage.arg1 = lParam;
                    FragmentPradoCD.this.mhandler.sendMessage(messageObtainMessage);
                    break;
                case 4099:
                    if (FragmentPradoCD.this.iDvdType == 1) {
                        if (Build.VERSION.SDK_INT < 25) {
                            FragmentPradoCD.this.setVehicle(false);
                        } else {
                            FragmentPradoCD.this.mBackEvent = true;
                            FragmentPradoCD.this.mhandler.removeMessages(FragmentPradoCD.EVENT_OPEN_AVIN);
                            FragmentPradoCD.this.mCameraDetection.stopDetection();
                            FragmentPradoCD.this.mhandler.sendEmptyMessage(4099);
                        }
                    }
                    break;
                case 4100:
                    if (FragmentPradoCD.this.mIsResume && FragmentPradoCD.this.iDvdType == 1) {
                        if (FragmentPradoCD.this.mApp != null && FragmentPradoCD.this.mApp.getEvtService() != null) {
                            FragmentPradoCD.this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                        }
                        if (Build.VERSION.SDK_INT >= 25) {
                            FragmentPradoCD.this.mhandler.sendEmptyMessage(4100);
                            FragmentPradoCD.this.mBackEvent = false;
                        } else {
                            FragmentPradoCD.this.setVehicle(true);
                        }
                        break;
                    }
                    break;
                case 4101:
                case 4102:
                    Message messageObtainMessage2 = FragmentPradoCD.this.mhandler.obtainMessage();
                    messageObtainMessage2.what = iEvtMsgid;
                    messageObtainMessage2.arg1 = wParam;
                    messageObtainMessage2.arg2 = lParam;
                    FragmentPradoCD.this.mhandler.sendMessage(messageObtainMessage2);
                    break;
            }
        }
    };
    private int mStep = 0;
    private int mOpenFailedCount = 0;
    private int mCameraStatus = 0;
    private CamerasSignalDetection.OnCameraStatusChangedListener mSignalListener = new CamerasSignalDetection.OnCameraStatusChangedListener() { // from class: com.szchoiceway.canbus.FengTian.FragmentPradoCD.5
        @Override // com.szchoiceway.camera.CamerasSignalDetection.OnCameraStatusChangedListener
        public void OnCameraStatusChanged(int status) {
            if (FragmentPradoCD.this.mBackEvent || !FragmentPradoCD.this.mIsResumed || FragmentPradoCD.this.mApp == null || FragmentPradoCD.this.mApp.getEvtService() == null) {
                return;
            }
            try {
                if (FragmentPradoCD.this.mApp.getEvtService().IsBackCarConneted()) {
                    return;
                }
                int i = FragmentPradoCD.this.mStep;
                if (i == 0) {
                    if (status != 0) {
                        FragmentPradoCD.this.mStep = 1;
                        FragmentPradoCD.this.mOpenFailedCount = 0;
                        FragmentPradoCD.this.mNoSignalCount = 0;
                        int unused = FragmentPradoCD.mSignalCount = 0;
                        return;
                    }
                    if (FragmentPradoCD.this.mNoSignalCount >= 20) {
                        if (FragmentPradoCD.this.mNoSignalCount != 20 || FragmentPradoCD.this.mlytNosignalText == null) {
                            return;
                        }
                        FragmentPradoCD.this.mlytNosignalText.setVisibility(0);
                        return;
                    }
                    FragmentPradoCD.access$2208(FragmentPradoCD.this);
                    int unused2 = FragmentPradoCD.this.mNoSignalCount;
                    return;
                }
                if (i != 1) {
                    if (i == 2 && status != FragmentPradoCD.this.mCameraStatus) {
                        if (status == 0 && FragmentPradoCD.this.mlytNosignalText != null) {
                            FragmentPradoCD.this.mlytNosignalText.setVisibility(0);
                        }
                        FragmentPradoCD.this.closeCamera();
                        FragmentPradoCD.this.mStep = 0;
                        return;
                    }
                    return;
                }
                if (status == 0) {
                    FragmentPradoCD.this.mStep = 0;
                    return;
                }
                FragmentPradoCD.access$2308();
                if (FragmentPradoCD.mSignalCount >= 3) {
                    if (FragmentPradoCD.this.openCamera(status)) {
                        FragmentPradoCD.this.mCameraStatus = 0;
                        FragmentPradoCD.this.mStep = 2;
                        if (FragmentPradoCD.this.mlytNosignalText != null) {
                            FragmentPradoCD.this.mlytNosignalText.setVisibility(8);
                        }
                        FragmentPradoCD.this.mCameraStatus = status;
                        return;
                    }
                    FragmentPradoCD.access$2108(FragmentPradoCD.this);
                }
            } catch (RemoteException e) {
                FragmentPradoCD.this.mStep = 0;
                e.printStackTrace();
            }
        }
    };

    static /* synthetic */ int access$2108(FragmentPradoCD fragmentPradoCD) {
        int i = fragmentPradoCD.mOpenFailedCount;
        fragmentPradoCD.mOpenFailedCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$2208(FragmentPradoCD fragmentPradoCD) {
        int i = fragmentPradoCD.mNoSignalCount;
        fragmentPradoCD.mNoSignalCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$2308() {
        int i = mSignalCount;
        mSignalCount = i + 1;
        return i;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
        this.mAudioManager = (AudioManager) getActivity().getSystemService(FragmentJeep.FRAGMENT_TAG_AUDIO);
        if (this.mCameraDetection == null) {
            this.mCameraDetection = new CamerasSignalDetection(this.mSignalListener);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        SendCmdLstToCanbus(new byte[]{-124, 2, 48, 5});
        SendCmdLstToCanbus(new byte[]{-29, 1, 0});
        abandonAudioFocus();
        this.mhandler.removeCallbacksAndMessages(null);
        if (this.iDvdType == 1) {
            this.mCameraDetection.stopDetection();
        }
        if (this.mApp != null && this.mApp.getEvtService() != null) {
            try {
                if (this.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_NULL.getIntValue(), false);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        unregisterReceiver();
        stopConntectService();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.FragmentPradoCD.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentPradoCD.TAG, "Thread run");
                    FragmentPradoCD.this.requestAudioFocus(500);
                    FragmentPradoCD.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        } else {
            try {
                if (this.mApp != null && this.mApp.getEvtService() != null) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                    if (this.iDvdType == 1) {
                        this.mhandler.sendEmptyMessage(EVENT_OPEN_AVIN);
                    }
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        SendCmdLstToCanbus(new byte[]{-124, 2, 48, 4});
        SendCmdLstToCanbus(new byte[]{-112, 2, 97, 0});
        SendCmdLstToCanbus(new byte[]{-112, 2, 98, 0});
        SendCmdLstToCanbus(new byte[]{-29, 1, 1});
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Log.i(TAG, "onStop()");
        this.mIsResume = false;
        if (Build.VERSION.SDK_INT >= 25) {
            if (this.iDvdType == 1) {
                closeCamera();
                if (getActivity() != null && getActivity().isFinishing()) {
                    destroy();
                }
            }
        } else if (this.iDvdType == 1) {
            setVehicle(false);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        this.mIsResume = false;
        if (this.iDvdType == 1) {
            if (Build.VERSION.SDK_INT >= 25) {
                closeCamera();
            } else {
                setVehicle(false);
            }
        }
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
            if (this.iDvdType == 1) {
                this.mhandler.sendEmptyMessage(EVENT_OPEN_AVIN);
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_prado_cd, (ViewGroup) null, false);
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
        this.mRbDie1 = (RadioButton) view.findViewById(R.id.die1);
        this.mRbDie2 = (RadioButton) view.findViewById(R.id.die2);
        this.mRbDie3 = (RadioButton) view.findViewById(R.id.die3);
        this.mRbDie4 = (RadioButton) view.findViewById(R.id.die4);
        this.mRbDie5 = (RadioButton) view.findViewById(R.id.die5);
        this.mRbDie6 = (RadioButton) view.findViewById(R.id.die6);
        RadioButton radioButton = this.mRbDie1;
        if (radioButton != null) {
            radioButton.setOnTouchListener(this);
        }
        RadioButton radioButton2 = this.mRbDie2;
        if (radioButton2 != null) {
            radioButton2.setOnTouchListener(this);
        }
        RadioButton radioButton3 = this.mRbDie3;
        if (radioButton3 != null) {
            radioButton3.setOnTouchListener(this);
        }
        RadioButton radioButton4 = this.mRbDie4;
        if (radioButton4 != null) {
            radioButton4.setOnTouchListener(this);
        }
        RadioButton radioButton5 = this.mRbDie5;
        if (radioButton5 != null) {
            radioButton5.setOnTouchListener(this);
        }
        RadioButton radioButton6 = this.mRbDie6;
        if (radioButton6 != null) {
            radioButton6.setOnTouchListener(this);
        }
        int[] iArr = {R.id.BtnRandomMode, R.id.BtnLoopMode, R.id.BtnPlayPause, R.id.BtnNext, R.id.BtnPrev, R.id.btnStop, R.id.ChkPlay, R.id.ChkPause, R.id.btnPre, R.id.btnNext, R.id.btnSubTitle, R.id.btnShowNumPane, R.id.btnLeft, R.id.btnRight, R.id.btnDVDOK, R.id.btnUp, R.id.btnDown, R.id.btnAudio, R.id.ImgBtnDVD, R.id.BtnScan};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.kuaitui);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnTouchListener(this);
        }
        View viewFindViewById3 = view.findViewById(R.id.kuaijin);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnTouchListener(this);
        }
        View viewFindViewById4 = view.findViewById(R.id.ViewCDInfo);
        this.ViewCDInfo = viewFindViewById4;
        if (viewFindViewById4 != null) {
            if (this.iDvdType == 1) {
                viewFindViewById4.setVisibility(8);
            } else {
                viewFindViewById4.setVisibility(0);
            }
        }
        View viewFindViewById5 = view.findViewById(R.id.ViewDiscInfo);
        this.ViewDiscInfo = viewFindViewById5;
        if (viewFindViewById5 != null && this.iDvdType != 1) {
            viewFindViewById5.setVisibility(8);
        }
        View viewFindViewById6 = view.findViewById(R.id.DVDVideoFangxiang);
        this.DVDVideoFangxiang = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(8);
        }
        View viewFindViewById7 = view.findViewById(R.id.vwBackgroud);
        this.mvwBackgroud = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnTouchListener(this);
        }
        this.mlytNosignalPane = view.findViewById(R.id.lytNosignalPane);
        View viewFindViewById8 = view.findViewById(R.id.lytBottomPane);
        this.mlytBottomPane = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(0);
        }
        if (this.mLogoType == 166) {
            ShowWgt(R.id.ImgBtnDVD, false);
        }
        if (this.mAirSupplierID == 5 && this.mLogoType == 167) {
            ShowWgt(R.id.ImgBtnDVD, false);
        }
        if (this.mCarType == 269) {
            ShowWgt(R.id.ImgBtnDVD, false);
        }
    }

    void ShowWgt(int resID, boolean bShow) {
        View view;
        View viewFindViewById;
        if (getActivity() == null || (view = this.mView) == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void destroy() {
        if (this.isDestroyed) {
            return;
        }
        if (this.iDvdType == 1) {
            this.mCameraDetection.stopDetection();
        }
        if (this.mApp != null && this.mApp.getEvtService() != null) {
            try {
                if (this.mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue()) {
                    this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_NULL.getIntValue(), false);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        unregisterReceiver();
        stopConntectService();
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
        if (this.mAndroidAudioMngStandard) {
            int iRequestAudioFocus = this.mAudioManager.requestAudioFocus(this.mNewVerAudioFocusListener, 3, 1);
            Log.i(TAG, "status = " + iRequestAudioFocus);
            if (iRequestAudioFocus == 0) {
                if (getActivity() != null) {
                    getActivity().finish();
                    return;
                }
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

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        int recordInteger = this.mProvider.getRecordInteger("die_num", 0);
        Log.i(TAG, "onCheckedChanged: " + recordInteger + " | " + this.die);
        if (recordInteger != this.die) {
            byte[] bArr = {-124, 2, 23, 1};
            switch (checkedId) {
                case R.id.die1 /* -1609954070 */:
                    bArr[3] = 1;
                    break;
                case R.id.die2 /* -1609954069 */:
                    bArr[3] = 2;
                    break;
                case R.id.die3 /* -1609954068 */:
                    bArr[3] = 3;
                    break;
                case R.id.die4 /* -1609954067 */:
                    bArr[3] = 4;
                    break;
                case R.id.die5 /* -1609954066 */:
                    bArr[3] = 5;
                    break;
                case R.id.die6 /* -1609954065 */:
                    bArr[3] = 6;
                    break;
            }
            SendCmdLstToCanbus(bArr);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int id = v.getId();
        if (id != R.id.vwBackgroud) {
            switch (id) {
                case R.id.die1 /* -1609954070 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 1});
                    this.mProvider.updateRecord("die_num", AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                    break;
                case R.id.die2 /* -1609954069 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 2});
                    this.mProvider.updateRecord("die_num", AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                    break;
                case R.id.die3 /* -1609954068 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 3});
                    this.mProvider.updateRecord("die_num", "3");
                    break;
                case R.id.die4 /* -1609954067 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 4});
                    this.mProvider.updateRecord("die_num", "4");
                    break;
                case R.id.die5 /* -1609954066 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 5});
                    this.mProvider.updateRecord("die_num", "5");
                    break;
                case R.id.die6 /* -1609954065 */:
                    SendCmdLstToCanbus(new byte[]{-124, 2, 23, 6});
                    this.mProvider.updateRecord("die_num", "6");
                    break;
                default:
                    switch (id) {
                        case R.id.kuaijin /* -1609953618 */:
                            byte[] bArr = {-124, 2, 24, 1};
                            if (event.getAction() == 0) {
                                bArr[3] = 1;
                                SendCmdLstToCanbus(bArr);
                            } else if (event.getAction() == 1) {
                                bArr[3] = 0;
                                SendCmdLstToCanbus(bArr);
                            }
                            break;
                        case R.id.kuaitui /* -1609953617 */:
                            byte[] bArr2 = {-124, 2, 25, 1};
                            if (event.getAction() == 0) {
                                bArr2[3] = 1;
                                SendCmdLstToCanbus(bArr2);
                            } else if (event.getAction() == 1) {
                                bArr2[3] = 0;
                                SendCmdLstToCanbus(bArr2);
                            }
                            break;
                    }
                    break;
            }
        } else {
            Log.i(TAG, "R.id.vwBackgroud");
            View view = this.mlytBottomPane;
            if (view != null) {
                if (view.getVisibility() == 8) {
                    this.mlytBottomPane.setVisibility(0);
                    createAutoFullScreenTimer();
                } else {
                    this.mlytBottomPane.setVisibility(8);
                    killAutoFullScreenTimer();
                }
            }
        }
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
                SendCmdLstToCanbus(new byte[]{-124, 2, 17, 0});
                break;
            case R.id.BtnNext /* -1609957318 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 19, 0});
                break;
            case R.id.BtnPlayPause /* -1609956845 */:
                byte[] bArr = {-96, 3, 2, 0, 0};
                bArr[2] = 19;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnPrev /* -1609956842 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 20, 0});
                break;
            case R.id.BtnRandomMode /* -1609956379 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 16, 0});
                break;
            case R.id.BtnScan /* -1609956363 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 26, 0});
                break;
            case R.id.ChkPause /* -1609956302 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 65, 0});
                break;
            case R.id.ChkPlay /* -1609956301 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 64, 0});
                break;
            case R.id.ImgBtnDVD /* -1609956223 */:
                int recordInteger = this.mProvider.getRecordInteger("die_num", 0);
                if (recordInteger <= 0) {
                    recordInteger = 1;
                }
                if (recordInteger > 6) {
                    recordInteger = 6;
                }
                if (this.mDVDTypeData[recordInteger - 1] == 1) {
                    this.iDvdType = 1;
                    View view = this.ViewCDInfo;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = this.ViewDiscInfo;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    this.mhandler.sendEmptyMessage(EVENT_OPEN_AVIN);
                } else {
                    this.iDvdType = 0;
                }
                break;
            case R.id.btnAudio /* -1609955034 */:
                this.iDvdType = 0;
                View view3 = this.ViewCDInfo;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.ViewDiscInfo;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                if (Build.VERSION.SDK_INT >= 25) {
                    closeCamera();
                } else {
                    setVehicle(false);
                }
                break;
            case R.id.btnDVDOK /* -1609954859 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 71, 0});
                break;
            case R.id.btnDown /* -1609954848 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 68, 0});
                break;
            case R.id.btnLeft /* -1609954742 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 69, 0});
                break;
            case R.id.btnNext /* -1609954687 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 74, 0});
                break;
            case R.id.btnPre /* -1609954622 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 73, 0});
                break;
            case R.id.btnRight /* -1609954487 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 70, 0});
                break;
            case R.id.btnShowNumPane /* -1609954438 */:
                View view5 = this.DVDVideoFangxiang;
                if (view5 != null) {
                    if (view5.getVisibility() == 8) {
                        this.DVDVideoFangxiang.setVisibility(0);
                    } else {
                        this.DVDVideoFangxiang.setVisibility(8);
                    }
                    createAutoFullScreenTimer();
                }
                break;
            case R.id.btnStop /* -1609954421 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 66, 0});
                break;
            case R.id.btnSubTitle /* -1609954420 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 72, 0});
                break;
            case R.id.btnUp /* -1609954390 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 67, 0});
                break;
        }
    }

    public void OnKeyEvent(byte key) {
        switch (key) {
            case 1:
                SendCmdLstToCanbus(new byte[]{-124, 2, 48, 5});
                if (getActivity() != null) {
                    getActivity().finish();
                }
                break;
            case 2:
                if (this.iDvdType == 1) {
                    SendCmdLstToCanbus(new byte[]{-124, 2, 74, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-124, 2, 19, 0});
                }
                break;
            case 3:
                if (this.iDvdType == 1) {
                    SendCmdLstToCanbus(new byte[]{-124, 2, 73, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{-124, 2, 20, 0});
                }
                break;
            case 4:
            case 5:
            case 6:
                if (this.iDvdType == 1) {
                    SendCmdLstToCanbus(new byte[]{-124, 2, 64, 0});
                }
                break;
        }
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
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("badao_disc_info1");
        intentFilter.addAction("badao_disc_info2");
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT");
        if (getActivity() != null) {
            getActivity().registerReceiver(this.mModule, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getActivity() != null) {
            getActivity().unregisterReceiver(this.mModule);
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("badao_disc_info1")) {
                Message messageObtainMessage = FragmentPradoCD.this.mhandler.obtainMessage(4096);
                messageObtainMessage.obj = intent.getByteArrayExtra("info1");
                FragmentPradoCD.this.mhandler.sendMessage(messageObtainMessage);
            } else if (action.equals("badao_disc_info2")) {
                Message messageObtainMessage2 = FragmentPradoCD.this.mhandler.obtainMessage(CanUtils.WHAT_REFRESH_UI2);
                messageObtainMessage2.obj = intent.getByteArrayExtra("info2");
                FragmentPradoCD.this.mhandler.sendMessage(messageObtainMessage2);
            } else if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT")) {
                Log.i(FragmentPradoCD.TAG, "onReceive:ZXW_CAN_KEY_EVT_EXTRA " + intent.getIntExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 0));
            }
        }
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

    public void OnRefreshCarSetInofo(byte[] b) {
        String string;
        if (this.mView == null || getActivity() == null || b == null || b.length < 3) {
            return;
        }
        Log.i(TAG, "OnRefreshCarSetInofo: " + EventUtils.bytesToHexString(b));
        if ((b[3] & 1) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie1.setEnabled(false);
                    this.mRbDie1.setClickable(false);
                }
            }
        }
        if ((b[3] & 2) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie2.setEnabled(false);
                    this.mRbDie2.setClickable(false);
                }
            }
        }
        if ((b[3] & 4) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie3.setEnabled(false);
                    this.mRbDie3.setClickable(false);
                }
            }
        }
        if ((b[3] & 8) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie4.setEnabled(false);
                    this.mRbDie4.setClickable(false);
                }
            }
        }
        if ((b[3] & 16) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie5.setEnabled(false);
                    this.mRbDie5.setClickable(false);
                }
            }
        }
        if ((b[3] & 32) > 0) {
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
                if (this.mAirSupplierID != 18 || (this.mCarType != 231 && this.mCarType != 246 && this.mLogoType != 214 && this.mLogoType != 253)) {
                    this.mRbDie6.setEnabled(false);
                    this.mRbDie6.setClickable(false);
                }
            }
        }
        int i = (b[4] >> 4) & 15;
        if (i != 15) {
            switch (i) {
                case 0:
                    string = getString(R.string.lb_idle_state);
                    break;
                case 1:
                    string = getString(R.string.lb_load_state);
                    break;
                case 2:
                    string = getString(R.string.lb_wait_state);
                    break;
                case 3:
                    string = getString(R.string.lb_disc_reading_state);
                    break;
                case 4:
                    string = getString(R.string.lb_plady_state);
                    break;
                case 5:
                    string = getString(R.string.lb_eject_state);
                    break;
                case 6:
                    string = getString(R.string.lb_pause_state);
                    break;
                case 7:
                    string = getString(R.string.lb_stop_state);
                    break;
                default:
                    string = "";
                    break;
            }
        } else {
            string = getString(R.string.lb_error_state);
        }
        WgtSetText(R.id.TvCurDiscPlayStatus, string);
        WgtSetText(R.id.TvCurCDPlayStatus, string);
        DayNightImageButton dayNightImageButton = (DayNightImageButton) this.mView.findViewById(R.id.BtnScan);
        if ((b[5] & 16) > 0) {
            if (dayNightImageButton != null) {
                dayNightImageButton.onBtnSelect(true);
            }
        } else if (dayNightImageButton != null) {
            dayNightImageButton.onBtnSelect(false);
        }
        if ((b[6] & 1) > 0) {
            this.mDVDTypeData[0] = 1;
            WgtSetText(R.id.die1, getString(R.string.lb_disc1) + "-DVD");
        } else {
            this.mDVDTypeData[0] = 0;
            WgtSetText(R.id.die1, getString(R.string.lb_disc1) + "-CD");
        }
        if ((b[6] & 2) > 0) {
            this.mDVDTypeData[1] = 1;
            WgtSetText(R.id.die2, getString(R.string.lb_disc2) + "-DVD");
        } else {
            this.mDVDTypeData[1] = 0;
            WgtSetText(R.id.die2, getString(R.string.lb_disc2) + "-CD");
        }
        if ((b[6] & 4) > 0) {
            this.mDVDTypeData[2] = 1;
            WgtSetText(R.id.die3, getString(R.string.lb_disc3) + "-DVD");
        } else {
            this.mDVDTypeData[2] = 0;
            WgtSetText(R.id.die3, getString(R.string.lb_disc3) + "-CD");
        }
        if ((b[6] & 8) > 0) {
            this.mDVDTypeData[3] = 1;
            WgtSetText(R.id.die4, getString(R.string.lb_disc4) + "-DVD");
        } else {
            this.mDVDTypeData[3] = 0;
            WgtSetText(R.id.die4, getString(R.string.lb_disc4) + "-CD");
        }
        if ((b[6] & 16) > 0) {
            this.mDVDTypeData[4] = 1;
            WgtSetText(R.id.die5, getString(R.string.lb_disc5) + "-DVD");
        } else {
            this.mDVDTypeData[4] = 0;
            WgtSetText(R.id.die5, getString(R.string.lb_disc5) + "-CD");
        }
        if ((b[6] & 32) > 0) {
            this.mDVDTypeData[5] = 1;
            WgtSetText(R.id.die6, getString(R.string.lb_disc6) + "-DVD");
        } else {
            this.mDVDTypeData[5] = 0;
            WgtSetText(R.id.die6, getString(R.string.lb_disc6) + "-CD");
        }
    }

    public void OnRefreshCarSetInofo2(byte[] b) {
        if (b == null || b.length < 16) {
            return;
        }
        Log.i(TAG, "OnRefreshCarSetInofo2: " + EventUtils.bytesToHexString(b));
        int i = b[5] & 15;
        this.die = i;
        switch (i) {
            case 1:
                RadioButton radioButton = this.mRbDie1;
                if (radioButton != null) {
                    radioButton.setChecked(true);
                }
                break;
            case 2:
                RadioButton radioButton2 = this.mRbDie2;
                if (radioButton2 != null) {
                    radioButton2.setChecked(true);
                }
                break;
            case 3:
                RadioButton radioButton3 = this.mRbDie3;
                if (radioButton3 != null) {
                    radioButton3.setChecked(true);
                }
                break;
            case 4:
                RadioButton radioButton4 = this.mRbDie4;
                if (radioButton4 != null) {
                    radioButton4.setChecked(true);
                }
                break;
            case 5:
                RadioButton radioButton5 = this.mRbDie5;
                if (radioButton5 != null) {
                    radioButton5.setChecked(true);
                }
                break;
            case 6:
                RadioButton radioButton6 = this.mRbDie6;
                if (radioButton6 != null) {
                    radioButton6.setChecked(true);
                }
                break;
        }
        onRefreshDisc(this.die);
        this.mProvider.updateRecord("die_num", "" + this.die);
        int i2 = (b[6] >> 4) & 15;
        if (i2 == 0) {
            WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_loop_off));
        } else if (i2 == 1) {
            WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_loop_disc));
        } else if (i2 == 2) {
            WgtSetText(R.id.TvPlayStatus, getString(R.string.lb_single_loop));
        }
        int i3 = b[6] & 15;
        if (i3 == 0) {
            WgtSetText(R.id.TvPlayMode, getString(R.string.lb_order_play));
        } else if (i3 == 1) {
            WgtSetText(R.id.TvPlayMode, getString(R.string.lb_out_of_order_play));
        }
        int i4 = ((b[10] & 255) * 256) + (b[9] & 255);
        if (i4 == 255) {
            i4 = 0;
        }
        if ((b[9] & 255) == 255) {
            WgtSetText(R.id.TvCurPlayTrack, getString(R.string.lbl_current_track) + " ----");
            WgtSetText(R.id.TvCurDiscPlayTrack, getString(R.string.lbl_current_track) + " ----");
        } else {
            WgtSetText(R.id.TvCurPlayTrack, getString(R.string.lbl_current_track) + i4);
            WgtSetText(R.id.TvCurDiscPlayTrack, getString(R.string.lbl_current_track) + i4);
        }
        StringBuffer stringBuffer = new StringBuffer();
        if ((b[14] & 255) == 255) {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_NAV);
        } else if ((b[14] & 255) >= 10) {
            stringBuffer.append("" + (b[14] & 255));
        } else {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE + (b[14] & 255));
        }
        stringBuffer.append(" : ");
        if ((b[15] & 255) == 255) {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_NAV);
        } else if ((b[15] & 255) >= 10) {
            stringBuffer.append("" + (b[15] & 255));
        } else {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE + (b[15] & 255));
        }
        stringBuffer.append(" : ");
        if ((b[16] & 255) == 255) {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_NAV);
        } else if ((b[16] & 255) >= 10) {
            stringBuffer.append("" + (b[16] & 255));
        } else {
            stringBuffer.append(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE + (b[16] & 255));
        }
        WgtSetText(R.id.TvCurrTime, stringBuffer.toString());
        WgtSetText(R.id.TvCurrDiscTime, stringBuffer.toString());
    }

    private void onRefreshDisc(int idie) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.die1, R.id.die2, R.id.die3, R.id.die4, R.id.die5, R.id.die6};
        for (int i = 0; i < 6; i++) {
            RadioButton radioButton = (RadioButton) this.mView.findViewById(iArr[i]);
            if (radioButton != null) {
                if (idie < 1 || idie > 6) {
                    radioButton.setChecked(false);
                } else if (idie - 1 == i) {
                    radioButton.setChecked(true);
                } else {
                    radioButton.setChecked(false);
                }
            }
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

    void createAutoFullScreenTimer() {
        this.mhandler.removeMessages(EVENT_AUTO_FULLSCREEN);
        this.mhandler.sendEmptyMessageDelayed(EVENT_AUTO_FULLSCREEN, 8000L);
    }

    void killAutoFullScreenTimer() {
        this.mhandler.removeMessages(EVENT_AUTO_FULLSCREEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVehicle(boolean bOn) {
        if (bOn) {
            this.mCameraDetection.startDetection();
        } else {
            this.mCameraDetection.stopDetection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openCamera(int signal) {
        synchronized (mCameraBoject) {
            if (this.isCameraOpened || this.mBackEvent || this.mApp == null || this.mApp.getEvtService() == null) {
                return false;
            }
            try {
                if (this.mApp.getEvtService().IsBackCarConneted()) {
                    return false;
                }
                this.mApp.getEvtService().setCameraChannel(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                this.isCameraOpened = true;
                CameraManager cameraManager = this.mCameraManager;
                if (cameraManager != null) {
                    cameraManager.openCamera(signal);
                }
                Log.d(TAG, "=================openCAMCamera=====================");
                return true;
            } catch (RemoteException e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeCamera() {
        synchronized (mCameraBoject) {
            mSignalCount = 0;
            this.mOpenFailedCount = 0;
            this.mStep = 0;
            if (this.isCameraOpened) {
                this.isCameraOpened = false;
                CameraManager cameraManager = this.mCameraManager;
                if (cameraManager != null) {
                    cameraManager.closeCamera();
                }
                try {
                    if (this.mApp != null && this.mApp.getEvtService() != null) {
                        this.mApp.getEvtService().setCameraChannel(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                String str = TAG;
                Log.d(str, "=================closeCAMCamera=====================");
                Log.d(str, "=================closeCamera=====================");
            }
        }
    }
}
