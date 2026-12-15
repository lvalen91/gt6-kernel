package com.szchoiceway.eventcenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Matrix;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;
import com.robinhood.ticker.TickerView;
import com.szchoiceway.camera.CameraManager;
import com.szchoiceway.camera.CameraUtils;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.camera.MipiCameraUtil;
import com.szchoiceway.eventcenter.backcarset.BackcarSet;
import com.szchoiceway.eventcenter.backcarset.ColorAdjustmentItem;
import com.szchoiceway.eventcenter.backcarset_land.BaseView;
import com.szchoiceway.eventcenter.backcarset_land.ColorCarSetView;
import com.szchoiceway.eventcenter.backcarset_land.SignalView;
import com.szchoiceway.eventcenter.backcarset_land.ThresholdView;
import com.szchoiceway.eventcenter.backcarset_land.TrajectoriesView;
import com.szchoiceway.eventcenter.carcoolbackcar.CarcoolBackCarTouchListenner;
import com.szchoiceway.eventcenter.utils.ChUIUtil;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.view.CalibrationView;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.RadarViewDown;
import com.szchoiceway.view.RadarViewUp;
import com.szchoiceway.view.ReverseCarTrackParameterControl;
import com.szchoiceway.view.ReverseCarTrackView;
import com.szchoiceway.view.SelectStateTextView;
import com.szchoiceway.view.VerticalSeekBar;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class BackcarEvent implements View.OnTouchListener, View.OnClickListener, SeekBar.OnSeekBarChangeListener, CalibrationView.CalibrationCallBack, View.OnLongClickListener {
    private static final int BACKCAR_WND_TYPE_FULL = 2;
    private static final int BACKCAR_WND_TYPE_FULL_WIDTH = 1;
    private static final int EVENT_AUTO_HIDE_GPS_VOL_WND = 506;
    private static final int EVENT_CAMERA_FRAME_COUNT_EVT = 513;
    private static final int EVENT_CHANGE_360 = 522;
    private static final int EVENT_CHECK_CAMERA_SINGLE = 512;
    private static final int EVENT_CHECK_VOL_CHANGE = 507;
    public static final int EVENT_CLOSE_CAMERA_EVT = 514;
    private static final int EVENT_HIDE_GPS_VOL = 511;
    private static final int EVENT_HIDE_SYS_VOL = 509;
    public static final int EVENT_OPEN_CAMERA_EVT = 515;
    private static final int EVENT_REFRESH_CAMERA_BLACK = 5099;
    private static final int EVENT_REFRESH_RADAR_STATE = 5100;
    private static final int EVENT_SHOW_GPS_VOL = 510;
    private static final int EVENT_SHOW_SYS_VOL = 508;
    private static final int EVENT_TIME_OUT = 516;
    private static int MAX_CHECK_COUNT = 3;
    private static int MAX_ERROR_COUNT = 3;
    private static final int SIGNAL_AHD_1080P_25HZ = 0;
    private static final int SIGNAL_AHD_720P_25HZ = 0;
    private static final int SIGNAL_NOSIGNAL = 0;
    private static final int SIGNAL_NTSC_25HZ = 0;
    private static final int SIGNAL_PAL_25HZ = 0;
    private static final String TAG = "BackcarService";
    public static final int WHAT_READ_LT8918_STATUS_EVT = 16391;
    private static final Object mCameraBoject = new Object();
    private View btnxx;
    private int carInforId;
    private ColorCarSetView colorCarSetView;
    private LinearLayout frag;
    private boolean isAnttenuateWhenReverse;
    private boolean isMuteWhenReverse;
    private ImageView iv_track;
    Animator mAnimation;
    private BackcarSet mBackcarSet;
    private int mBackcarVideoSettings;
    private EventUtils.LongClickThread mBtnDelLongClick;
    private CalibrationView mCalibrationView;
    private CameraManager mCameraManager;
    private View mCanbusView;
    private EventService mContext;
    private int mCustomerType;
    private int mNavBarHeight;
    private SysProviderOpt mProvider;
    private RadarViewDown mRadarViewDown;
    private RadarViewUp mRadarViewUp;
    private ReverseCarTrackParameterControl mReverseCarTrackParameterControl;
    private ReverseCarTrackView mReverseCarTrackView;
    private FrameLayout mSetDetailedInfoContainer;
    private View mSetView;
    private boolean mShowTrackLine;
    private SurfaceView mSurfaceView;
    private int mSystemTitleHeight;
    private TextureView mTextureView;
    private int mUINumber;
    private VerticalSeekBar mVerticalVolume;
    View pa;
    private ReverseCarTrackView rctv;
    private TrajectoriesView rctvView;
    private SignalView signalView;
    private TextView textSignal;
    private ThresholdView thresholdView;
    private TrajectoriesView trajectoriesView;
    private View tvGui;
    private boolean mInBackcarMode = false;
    private ViewGroup mRootView = null;
    private ImageView mvwBackTrack = null;
    private ImageView mImgRadarQian = null;
    private ImageView mImgRadarHou = null;
    private WindowManager.LayoutParams wmParams = new WindowManager.LayoutParams();
    private WindowManager wm = null;
    private WindowManager.LayoutParams wmBKParams = new WindowManager.LayoutParams();
    private View mBKView = null;
    private ImageView mvwBackcarBK = null;
    private WindowManager.LayoutParams wmVolParams = new WindowManager.LayoutParams();
    private View mVolView = null;
    private boolean mIsVolShow = false;
    private ImageButton mBtnMute = null;
    private ImageView mIconMute = null;
    private SeekBar mSbVolume = null;
    private TickerView mTvVolume = null;
    private WindowManager.LayoutParams wmBlackScrParams = new WindowManager.LayoutParams();
    private View mBlackScrView = null;
    private boolean mIsBlackScreenMode = false;
    private WindowManager.LayoutParams wmStandyScrParams = new WindowManager.LayoutParams();
    private View mStandyScrView = null;
    private boolean mIsStandyMode = false;
    private View.OnTouchListener mOnBlkScrTouchListener = null;
    private WindowManager.LayoutParams wmScreenOrien = new WindowManager.LayoutParams(0, 0, 2005, 8, -3);
    private View mScreenOrienView = null;
    private boolean mBackcarBackgroundIsShow = false;
    private WindowManager.LayoutParams wmNavParams = new WindowManager.LayoutParams();
    private View mNavView = null;
    private View mTopView = null;
    private View mBottomView = null;
    private View mTwLoadingPane = null;
    private boolean mNavIsShow = false;
    private boolean mNavShowInTop = false;
    private boolean mOldBlackScrState = false;
    private boolean mOldStandbyState = false;
    private boolean mCameraIsOpen = false;
    private int mNoSignalCount = 0;
    private View mlytNosignalPane = null;
    private View mlytNosignalText = null;
    private View imgBackRadaTitle = null;
    private boolean mIsOpenCamera = false;
    private View mvwBackgroud = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private boolean mMuteState = false;
    private int mSysVolume = 0;
    private int mOldVolume = 0;
    private int mCarMaxVolume = 0;
    private int mGPSVolume = 35;
    private int mOldGPSVolume = 35;
    private boolean mTrackMode = true;
    private int mChangeVol = 0;
    private boolean mIsVolChange = false;
    private CamerasSignalDetection mCameraDetection = null;
    private FrameLayout mPreViewLayout = null;
    private FrameLayout mCameraPreview = null;
    private boolean mTextureViewHasAvilable = false;
    private int mSignal = 0;
    private int check_count = 0;
    private int mStep = 0;
    private int check_error_count = 0;
    private int iBackCamType = 1;
    private int backcarWindowType = 1;
    private long check_frame_error_count = 0;
    public int iLT8918ErrorStateCount = 0;
    private boolean mShowParameter = false;
    private boolean cc = false;
    private boolean mShowBackcar = false;
    int dd = 19;
    boolean gg = true;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.eventcenter.BackcarEvent.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 111) {
                Random random = new Random();
                BackcarEvent.this.mRadarViewUp.setRadar(random.nextInt(161), random.nextInt(161), random.nextInt(161), random.nextInt(161));
                BackcarEvent.this.mRadarViewDown.setRadar(random.nextInt(161), random.nextInt(161), random.nextInt(161), random.nextInt(161));
                if (BackcarEvent.this.dd > 19) {
                    BackcarEvent.this.gg = true;
                } else if (BackcarEvent.this.dd < -19) {
                    BackcarEvent.this.gg = false;
                }
                if (BackcarEvent.this.gg) {
                    BackcarEvent.this.dd--;
                } else {
                    BackcarEvent.this.dd++;
                }
                BackcarEvent.this.mReverseCarTrackView.setCarAngle(BackcarEvent.this.dd);
                BackcarEvent.this.mhandler.sendEmptyMessageDelayed(111, 2000L);
            }
            if (i == BackcarEvent.EVENT_TIME_OUT) {
                Log.i(BackcarEvent.TAG, "handleMessage: -----EVENT_TIME_OUT-----");
                BackcarEvent.this.mhandler.sendEmptyMessage(BackcarEvent.EVENT_SHOW_SYS_VOL);
                return;
            }
            if (i == BackcarEvent.EVENT_CHANGE_360) {
                BackcarEvent.this.mhandler.sendEmptyMessageDelayed(BackcarEvent.EVENT_CHANGE_360, 500L);
                return;
            }
            if (i == BackcarEvent.EVENT_REFRESH_CAMERA_BLACK) {
                BackcarEvent.this.showCameraBlack(false);
                return;
            }
            switch (i) {
                case BackcarEvent.EVENT_CHECK_VOL_CHANGE /* 507 */:
                    BackcarEvent.this.checkVolChange();
                    if (BackcarEvent.this.isVolumeShow()) {
                        sendEmptyMessageDelayed(BackcarEvent.EVENT_CHECK_VOL_CHANGE, 200L);
                    } else {
                        sendEmptyMessageDelayed(BackcarEvent.EVENT_CHECK_VOL_CHANGE, 2000L);
                    }
                    break;
                case BackcarEvent.EVENT_SHOW_SYS_VOL /* 508 */:
                    if (BackcarEvent.this.mVolView != null) {
                        Log.i(BackcarEvent.TAG, "handleMessage: mMuteState = " + BackcarEvent.this.mMuteState + ", mSysVolume = " + BackcarEvent.this.mSysVolume);
                        if (BackcarEvent.this.mTvVolume != null) {
                            Locale locale = Locale.CHINA;
                            String str = BackcarEvent.this.mMuteState ? "%2d" : TimeModel.ZERO_LEADING_NUMBER_FORMAT;
                            Object[] objArr = new Object[1];
                            objArr[0] = Integer.valueOf(BackcarEvent.this.mMuteState ? 0 : BackcarEvent.this.mSysVolume);
                            String str2 = String.format(locale, str, objArr);
                            String text = BackcarEvent.this.mTvVolume.getText();
                            Log.i(BackcarEvent.TAG, "handleMessage: strVol = " + str2 + ", text = " + text);
                            if (BackcarEvent.this.mAnimation != null && BackcarEvent.this.mAnimation.isRunning() && !str2.equals(text)) {
                                BackcarEvent.this.mAnimation.cancel();
                            }
                            BackcarEvent.this.mTvVolume.setText(str2);
                        }
                        if (BackcarEvent.this.mCustomerType == 53 && BackcarEvent.this.mIconMute != null) {
                            BackcarEvent.this.mIconMute.setVisibility(BackcarEvent.this.mMuteState ? 0 : 8);
                        }
                        if (BackcarEvent.this.mSbVolume != null) {
                            if (BackcarEvent.this.mCarMaxVolume > 0) {
                                BackcarEvent.this.mSbVolume.setMax(BackcarEvent.this.mCarMaxVolume);
                            }
                            Log.i(BackcarEvent.TAG, "handleMessage: mIsVolChange = " + BackcarEvent.this.mIsVolChange);
                            if (!BackcarEvent.this.mIsVolChange) {
                                BackcarEvent.this.mSbVolume.setProgress(BackcarEvent.this.mMuteState ? 0 : BackcarEvent.this.mSysVolume);
                            }
                        }
                        if (BackcarEvent.this.mVerticalVolume != null && !BackcarEvent.this.mIsVolChange) {
                            BackcarEvent.this.mVerticalVolume.setProgress(BackcarEvent.this.mMuteState ? 0 : BackcarEvent.this.mSysVolume);
                        }
                    }
                    if (!BackcarEvent.this.mIsVolShow) {
                        if (BackcarEvent.this.wm != null && BackcarEvent.this.mVolView != null) {
                            BackcarEvent.this.wm.addView(BackcarEvent.this.mVolView, BackcarEvent.this.wmVolParams);
                        }
                        BackcarEvent.this.mIsVolShow = true;
                    }
                    break;
                case BackcarEvent.EVENT_HIDE_SYS_VOL /* 509 */:
                    if (BackcarEvent.this.mIsVolShow) {
                        if (BackcarEvent.this.wm != null && BackcarEvent.this.mVolView != null) {
                            BackcarEvent.this.wm.removeView(BackcarEvent.this.mVolView);
                        }
                        if (BackcarEvent.this.mSbVolume != null) {
                            BackcarEvent.this.mSbVolume.cancelPendingInputEvents();
                        }
                        BackcarEvent.this.mIsVolShow = false;
                    }
                    if (BackcarEvent.this.mNeedReinit && BackcarEvent.this.mVolView != null) {
                        BackcarEvent.this.mVolView = null;
                        BackcarEvent.this.initVolWnd();
                    }
                    BackcarEvent.this.mNeedReinit = false;
                    break;
            }
        }
    };
    public CameraManager.SurfaceCallbackListener surfaceCallback = new CameraManager.SurfaceCallbackListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.5
        @Override // com.szchoiceway.camera.CameraManager.SurfaceCallbackListener
        public void onSurfaceTextureAvailable(Surface surface) {
            Log.i(BackcarEvent.TAG, "onSurfaceTextureAvailable surface: " + surface);
            BackcarEvent.this.mSurfaceNew = surface;
            if (BackcarEvent.this.mContext.mIsXS9922BCamera || BackcarEvent.this.mContext.getLT9211Camera() || Build.VERSION.SDK_INT > 33) {
                if ((!BackcarEvent.this.mContext.getLT9211Camera() || BackcarEvent.this.getLT9211YimiAndWydBackCar() || Build.VERSION.SDK_INT > 33) && BackcarEvent.this.mCameraHandler != null) {
                    BackcarEvent.this.mCameraHandler.removeMessages(515);
                    BackcarEvent.this.mCameraHandler.sendEmptyMessageDelayed(515, 0L);
                }
            }
        }

        @Override // com.szchoiceway.camera.CameraManager.SurfaceCallbackListener
        public void onSurfaceTextureSizeChanged() {
            Log.i(BackcarEvent.TAG, "onSurfaceTextureSizeChanged: ");
        }

        @Override // com.szchoiceway.camera.CameraManager.SurfaceCallbackListener
        public void onSurfaceTextureDestroyed() {
            Log.i(BackcarEvent.TAG, "onSurfaceTextureDestroyed: ");
        }
    };
    private String mCameraChannel = "0";
    protected Handler mCameraHandler = null;
    private CamerasSignalDetection.OnCameraStatusChangedListener mSignalListener = new CamerasSignalDetection.OnCameraStatusChangedListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.7
        @Override // com.szchoiceway.camera.CamerasSignalDetection.OnCameraStatusChangedListener
        public void OnCameraStatusChanged(int i) throws Throwable {
            if (BackcarEvent.this.mContext.mIsXS9922BCamera || BackcarEvent.this.mContext.getLT9211Camera() || Build.VERSION.SDK_INT > 33) {
                if (!BackcarEvent.this.mContext.getLT9211Camera() || BackcarEvent.this.getLT9211YimiAndWydBackCar() || Build.VERSION.SDK_INT > 33) {
                    BackcarEvent.this.onCheckXS9922BSignal(i);
                    return;
                } else {
                    BackcarEvent.this.onCheckPR2000Signal(i);
                    return;
                }
            }
            BackcarEvent.this.onCheckPR2000Signal(i);
        }
    };
    private MipiCameraUtil.onOpenCameraStatusChangedListener mOpenCameraStatusListener = new MipiCameraUtil.onOpenCameraStatusChangedListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.8
        @Override // com.szchoiceway.camera.MipiCameraUtil.onOpenCameraStatusChangedListener
        public void onOpenCameraStatusChanged(int i) {
            Log.i(BackcarEvent.TAG, "onOpenCameraStatusChanged status: " + i + ", mSignal: " + BackcarEvent.this.mSignal + ", mStep: " + BackcarEvent.this.mStep);
            if (i == 0) {
                BackcarEvent.this.startCameraDetection();
                BackcarEvent.this.initColorSet();
                BackcarEvent.this.mhandler.removeMessages(BackcarEvent.EVENT_REFRESH_CAMERA_BLACK);
                BackcarEvent.this.mhandler.sendEmptyMessageDelayed(BackcarEvent.EVENT_REFRESH_CAMERA_BLACK, 450L);
                if (BackcarEvent.this.mCameraHandler != null) {
                    BackcarEvent.this.mCameraHandler.removeMessages(513);
                    BackcarEvent.this.mCameraHandler.sendEmptyMessageDelayed(513, 2000L);
                }
            }
        }
    };
    boolean mNeedReinit = false;
    private boolean isCalibrationShown = false;
    private int mMcuSet = 84;
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.10
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btnGuji /* 1879638146 */:
                    if (BackcarEvent.this.mUINumber == 108) {
                        BackcarEvent backcarEvent = BackcarEvent.this;
                        backcarEvent.mShowTrackLine = true ^ backcarEvent.mShowTrackLine;
                        ((DayNightImageBtnDrawable) BackcarEvent.this.mRootView.findViewById(R.id.btnGuji)).onBtnSelect(BackcarEvent.this.mShowTrackLine);
                        BackcarEvent.this.mContext.changeSetup(SysProviderOpt.SET_BACK_TRACK_KEY, BackcarEvent.this.mShowTrackLine ? "1" : "0");
                        BackcarEvent.this.mReverseCarTrackView.setVisibility(BackcarEvent.this.mShowTrackLine ? 0 : 8);
                    } else {
                        BackcarEvent backcarEvent2 = BackcarEvent.this;
                        backcarEvent2.mShowTrackLine = true ^ backcarEvent2.mShowTrackLine;
                        ((DayNightImageBtnDrawable) BackcarEvent.this.mRootView.findViewById(R.id.btnGuji)).onBtnSelect(BackcarEvent.this.mShowTrackLine);
                        BackcarEvent.this.mReverseCarTrackView.initData();
                        BackcarEvent.this.mContext.changeSetup(SysProviderOpt.SET_BACK_TRACK_KEY, BackcarEvent.this.mShowTrackLine ? "1" : "0");
                        BackcarEvent.this.refreshReverseCarTrackView();
                        BackcarEvent.this.mReverseCarTrackView.setVisibility(BackcarEvent.this.mShowTrackLine ? 0 : 8);
                    }
                    break;
                case R.id.btnShengyin /* 1879638168 */:
                    BackcarEvent backcarEvent3 = BackcarEvent.this;
                    backcarEvent3.isMuteWhenReverse = true ^ backcarEvent3.isMuteWhenReverse;
                    BackcarEvent.this.mProvider.updateRecord(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, BackcarEvent.this.isMuteWhenReverse ? "1" : "0");
                    if (BackcarEvent.this.isMuteWhenReverse) {
                        BackcarEvent.access$4376(BackcarEvent.this, 32);
                    } else {
                        BackcarEvent.access$4372(BackcarEvent.this, EventUtils.CARTYPE_LKSS_GS300);
                    }
                    BackcarEvent.access$4376(BackcarEvent.this, 64);
                    BackcarEvent.access$4372(BackcarEvent.this, 255);
                    BackcarEvent.this.mContext.changeSetup(SysProviderOpt.SYS_MCU_SET_KEY, "" + BackcarEvent.this.mMcuSet);
                    ((DayNightImageBtnDrawable) BackcarEvent.this.mRootView.findViewById(R.id.btnShengyin)).onBtnSelect(BackcarEvent.this.isMuteWhenReverse);
                    Intent intent = new Intent(EventUtils.ACTION_BACKCAR_MEDIA2);
                    intent.putExtra("isAnttenuateWhenReverse", false);
                    BackcarEvent.this.mContext.sendBroadcast(intent);
                    break;
                case R.id.btnquan /* 1879638177 */:
                    BackcarEvent.this.openScreen();
                    break;
                case R.id.ivOFFFull /* 1879638354 */:
                    BackcarEvent.this.closeScreen();
                    break;
                case R.id.tvColor /* 1879638641 */:
                    BackcarEvent.this.mRootView.findViewById(R.id.view).setVisibility(0);
                    BackcarEvent.this.refreshText(R.id.tvColor);
                    BackcarEvent backcarEvent4 = BackcarEvent.this;
                    backcarEvent4.showView(backcarEvent4.colorCarSetView);
                    break;
                case R.id.tvGui /* 1879638644 */:
                    BackcarEvent.this.mRootView.findViewById(R.id.view).setVisibility(0);
                    BackcarEvent backcarEvent5 = BackcarEvent.this;
                    backcarEvent5.showView(backcarEvent5.trajectoriesView);
                    BackcarEvent.this.trajectoriesView.refreshText();
                    BackcarEvent.this.tvGui.setSelected(true);
                    break;
                case R.id.tvSignal /* 1879638649 */:
                    BackcarEvent.this.mRootView.findViewById(R.id.view).setVisibility(0);
                    BackcarEvent.this.refreshText(R.id.tvSignal);
                    BackcarEvent backcarEvent6 = BackcarEvent.this;
                    backcarEvent6.showView(backcarEvent6.signalView);
                    break;
                case R.id.tvThreshold /* 1879638650 */:
                    BackcarEvent.this.mRootView.findViewById(R.id.view).setVisibility(0);
                    BackcarEvent.this.refreshText(R.id.tvThreshold);
                    BackcarEvent backcarEvent7 = BackcarEvent.this;
                    backcarEvent7.showView(backcarEvent7.thresholdView);
                    break;
                case R.id.tvTrajectory /* 1879638652 */:
                    BackcarEvent.this.mRootView.findViewById(R.id.view).setVisibility(0);
                    BackcarEvent.this.refreshText(R.id.tvTrajectory);
                    BackcarEvent backcarEvent8 = BackcarEvent.this;
                    backcarEvent8.showView(backcarEvent8.trajectoriesView);
                    BackcarEvent.this.trajectoriesView.refreshText();
                    break;
            }
        }
    };
    private Surface mSurfaceNew = null;

    private void showStatusBarInBackcar() {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    static /* synthetic */ int access$4372(BackcarEvent backcarEvent, int i) {
        int i2 = i & backcarEvent.mMcuSet;
        backcarEvent.mMcuSet = i2;
        return i2;
    }

    static /* synthetic */ int access$4376(BackcarEvent backcarEvent, int i) {
        int i2 = i | backcarEvent.mMcuSet;
        backcarEvent.mMcuSet = i2;
        return i2;
    }

    public void refreshBackcarEvent() {
        this.mMcuSet = this.mProvider.getRecordInteger(SysProviderOpt.SYS_MCU_SET_KEY, this.mMcuSet) & 255;
        this.isMuteWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, false);
        this.isAnttenuateWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REVERSING_SOUND_ATTENUATION, true);
        refreshViewBackcar();
    }

    private void refreshViewBackcar() {
        ((DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.btnShengyin)).onBtnSelect(this.isMuteWhenReverse);
    }

    public BackcarEvent(EventService eventService) {
        this.mContext = null;
        this.mSystemTitleHeight = 154;
        this.mNavBarHeight = 134;
        this.mUINumber = 0;
        this.mCustomerType = 0;
        this.carInforId = 0;
        this.mBackcarVideoSettings = 0;
        this.mContext = eventService;
        this.colorCarSetView = ColorCarSetView.getInstance(eventService);
        this.signalView = SignalView.getInstance(this.mContext);
        this.thresholdView = ThresholdView.getInstance(this.mContext);
        this.trajectoriesView = TrajectoriesView.getInstance(this.mContext);
        this.rctvView = TrajectoriesView.getInstance(this.mContext);
        this.mProvider = SysProviderOpt.createInstantProvider(eventService);
        this.mUINumber = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, this.mUINumber);
        this.mCustomerType = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_CUSTOMER_TYPE_KEY, this.mCustomerType);
        this.carInforId = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_CARINFOR_ID, 0);
        this.mBackcarVideoSettings = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        this.mSystemTitleHeight = getStatusBarHeight();
        this.mNavBarHeight = getNavigationBarHeight();
        initStandyScrWnd();
        initBlackScrWnd();
        initBackcarWnd();
        initVolWnd();
        initCameraDetection();
        startBackcarStateThread();
        ReverseCarTrackParameterControl reverseCarTrackParameterControl = new ReverseCarTrackParameterControl();
        this.mReverseCarTrackParameterControl = reverseCarTrackParameterControl;
        this.pa = reverseCarTrackParameterControl.getParameterView(this.mContext, this.mReverseCarTrackView);
        initColorSet();
    }

    private void initCameraDetection() {
        if (this.mCameraDetection == null) {
            this.mCameraDetection = new CamerasSignalDetection(this.mSignalListener, this.mContext.mIsXS9922BCamera, this.iBackCamType, this.mCustomerType, this.mContext.getLT9211Camera());
        }
        if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
            MipiCameraUtil.getInstance().init(this.mContext, this.iBackCamType);
            MipiCameraUtil.getInstance().openCameraStatusListener(this.mOpenCameraStatusListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initColorSet() {
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SET_Customized_Color_Set, false)) {
            ColorAdjustmentItem.SetCon_bri_hue((this.mProvider.getRecordLong(SysProviderOpt.SYS_CONTRAST_SET, 128L) << 24) + (this.mProvider.getRecordLong(SysProviderOpt.SYS_BRIGHT_SET, 128L) << 16) + (this.mProvider.getRecordLong(SysProviderOpt.SYS_MSATURATION_SET, 144L) << 8) + this.mProvider.getRecordLong(SysProviderOpt.SYS_HUE_SET, 128L));
        }
    }

    public boolean startBackcar() {
        CameraManager cameraManager;
        if (this.mInBackcarMode) {
            return false;
        }
        startBackcarStandbyStatus();
        this.mInBackcarMode = true;
        if (this.mContext.getCustomerType() == 4 && this.mContext.getCanCarType() == 224) {
            SystemClock.sleep(100L);
        }
        this.check_frame_error_count = 0L;
        setCameraChannel("0");
        if (this.mContext.mIsXS9922BCamera || this.mContext.getLT9211Camera() || Build.VERSION.SDK_INT > 33) {
            if (this.mContext.getLT9211Camera() && !getLT9211YimiAndWydBackCar() && Build.VERSION.SDK_INT <= 33) {
                startCameraDetection();
            }
        } else {
            startCameraDetection();
        }
        int i = this.mUINumber;
        if ((i == 44 || i == 138) && this.iBackCamType != 0) {
            SystemClock.sleep(100L);
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BACKCAR_CAMERA_MIRRORING, false) && (cameraManager = this.mCameraManager) != null) {
            cameraManager.mirrorLeftRight(true);
        }
        showStatusBarInBackcar();
        showBackcarWnd();
        Log.d(TAG, "startBackcar  " + this.mContext.getBackTrackState());
        this.mRadarViewUp = (RadarViewUp) this.mRootView.findViewById(R.id.topRadar);
        this.mRadarViewDown = (RadarViewDown) this.mRootView.findViewById(R.id.dowRadar);
        ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
        if (reverseCarTrackView != null) {
            reverseCarTrackView.setVisibility(this.mContext.getBackTrackState() ? 0 : 8);
        }
        int i2 = this.mUINumber;
        if (i2 == 44 || i2 == 138) {
            ReverseCarTrackView reverseCarTrackView2 = this.mReverseCarTrackView;
            if (reverseCarTrackView2 != null) {
                reverseCarTrackView2.setVisibility(8);
            }
            ImageView imageView = this.iv_track;
            if (imageView != null) {
                imageView.setVisibility(this.mContext.getBackTrackState() ? 0 : 8);
            }
        }
        int i3 = this.mUINumber;
        if (i3 == 108 || i3 == 127 || i3 == 126) {
            initLandscape(this.mRootView);
        }
        int i4 = this.mUINumber;
        if (i4 == 44 || i4 == 138) {
            initCarcoolRootView(this.mRootView);
        }
        return true;
    }

    public boolean isBackcarMode() {
        return this.mInBackcarMode;
    }

    public void setTrackLineMode(boolean z) {
        this.mTrackMode = z;
    }

    public boolean endBackcar() {
        this.mNoSignalCount = 0;
        this.iLT8918ErrorStateCount = 0;
        Handler handler = this.mCameraHandler;
        if (handler != null) {
            handler.removeMessages(512);
            this.check_error_count = 0;
        }
        if (!this.mInBackcarMode) {
            return false;
        }
        endBackcarStandbyStatus(false);
        this.mInBackcarMode = false;
        stopCameraDetection();
        hideBackcarWnd();
        Log.i(TAG, "endBackcar");
        this.mhandler.removeMessages(111);
        CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.mirrorLeftRight(false);
        }
        showCameraBlack(true);
        return true;
    }

    public boolean isHorizontal() {
        return this.mContext.getResources().getConfiguration().orientation == 2;
    }

    private int getStatusBarHeight() {
        Resources resources = this.mContext.getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    private int getNavigationBarHeight() {
        Resources resources = this.mContext.getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height_landscape", "dimen", "android"));
    }

    private void updateBackcarWindow() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.wmParams.type = 2021;
        this.wmParams.format = 1;
        this.wmParams.flags = 2312;
        this.wmParams.gravity = 51;
        this.wmParams.y = 0;
        int i = this.mUINumber;
        if (i == 108 || i == 127 || i == 126) {
            if (this.mWidth == 1600 && displayMetrics.heightPixels == 720) {
                this.wmParams.x = 120;
                this.wmParams.width = this.mWidth - 240;
            } else {
                this.wmParams.x = 0;
                this.wmParams.width = this.mWidth;
            }
        } else {
            this.wmParams.x = 0;
            this.wmParams.width = this.mWidth;
        }
        this.wmParams.height = this.mHeight;
        int i2 = this.mUINumber;
        if (i2 == 44 || i2 == 138) {
            this.wmParams.height -= 120;
        }
        int i3 = this.mUINumber;
        if (i3 == 126 || i3 == 127 || i3 == 44 || i3 == 138) {
            this.wmParams.height = this.mHeight - getNavigationBarHeight();
        }
        Log.i(TAG, "updateBackcarWindow: " + this.wmParams.height);
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup == null || viewGroup.getParent() == null) {
            return;
        }
        this.wm.updateViewLayout(this.mRootView, this.wmParams);
    }

    private void initBackcarWnd() {
        TextView textView;
        ReverseCarTrackView reverseCarTrackView;
        int i;
        View viewFindViewById;
        Resources resources = this.mContext.getResources();
        this.mContext.getEvtApp();
        MultipleUtils.setCustomDensity(null, resources, EventApp.getOrientation());
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels;
        Log.i(TAG, "initBackcarWnd mHeight = " + this.mHeight + ", navbar = " + getNavigationBarHeight());
        Log.i(TAG, "initBackcarWnd dm.heightPixels = " + displayMetrics.heightPixels);
        this.iBackCamType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 1);
        this.mShowTrackLine = this.mContext.getBackTrackState();
        int i2 = this.mUINumber;
        if (i2 == 127) {
            ViewGroup viewGroup = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_landscape1600x720, null);
            this.mRootView = viewGroup;
            initLandscape(viewGroup);
        } else if (i2 == 126) {
            ViewGroup viewGroup2 = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_landscape_nav, null);
            this.mRootView = viewGroup2;
            initLandscape(viewGroup2);
        } else if (i2 == 108) {
            Log.i(TAG, "initBackcarWnd============ dm.heightPixels = " + displayMetrics.heightPixels);
            ViewGroup viewGroup3 = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_landscape, null);
            this.mRootView = viewGroup3;
            initLandscape(viewGroup3);
        } else if (i2 == 44 || i2 == 138) {
            if (this.mWidth == 1024 && this.mHeight == 600) {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_landscape_carcool_1024_600, null);
            } else {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_landscape_carcool, null);
            }
            initCarcoolRootView(this.mRootView);
        } else {
            if (this.iBackCamType == 0 && this.mContext.getCanCarType() == 341) {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_mclaren_gt_xc, null);
            } else if (this.mUINumber == 326) {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_kld, null);
            } else if (this.mCustomerType == 4 && ((this.mContext.getLogoType() == 349 || this.mContext.getLogoType() == 353) && this.mWidth == 1440 && this.mHeight == 1920)) {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_silverado_22, null);
            } else {
                this.mRootView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_backcar_buick, null);
            }
            int i3 = this.mCustomerType;
            if (i3 == 53 || i3 == 4) {
                if ((i3 == 53 || i3 == 4) && (textView = (TextView) this.mRootView.findViewById(R.id.textMode)) != null) {
                    textView.setText("");
                }
                View viewFindViewById2 = this.mRootView.findViewById(R.id.car);
                if (getPikaLogoType()) {
                    viewFindViewById2.setBackgroundResource(R.drawable.pika);
                } else if (getJeepLogoType()) {
                    viewFindViewById2.setBackgroundResource(R.drawable.mumaren);
                } else if (this.mContext.getLogoType() == 45 || this.mContext.getLogoType() == 46) {
                    viewFindViewById2.setBackgroundResource(R.drawable.paoche);
                }
            }
        }
        if (getLT9211YimiAndWydBackCar() && (viewFindViewById = this.mRootView.findViewById(R.id.vwTopLt9211Black)) != null) {
            viewFindViewById.setVisibility(0);
        }
        FrameLayout frameLayout = (FrameLayout) this.mRootView.findViewById(R.id.camera_preview);
        this.mCameraPreview = frameLayout;
        if (frameLayout != null) {
            if (onTextureViewSupport()) {
                initCreateTextureView();
            } else {
                initCreateSurfaceView();
            }
        }
        int i4 = this.mUINumber;
        if (i4 == 108 || i4 == 127 || i4 == 126) {
            Log.e("backcarWindowType", "backcarWindowType: " + this.backcarWindowType);
            if (this.backcarWindowType == 2) {
                openScreen();
            } else {
                closeScreen();
            }
        }
        if (this.iBackCamType == 0 && this.mContext.getCanCarType() == 341) {
            if (this.mTextureView != null) {
                EventService eventService = this.mContext;
                this.mCameraManager = new CameraManager(eventService, this.mTextureView, this.iBackCamType, this.mCustomerType, this.mUINumber, eventService.getCanCarType(), this.mContext.mIsXS9922BCamera);
            }
            CameraManager cameraManager = this.mCameraManager;
            if (cameraManager != null) {
                cameraManager.setSurfaceCallBackListener(this.surfaceCallback);
            }
            int statusBarHeight = (this.mHeight - getStatusBarHeight()) - 40;
            Log.i(TAG, "initCameraManager mWidth: " + this.mWidth + ", iHeight: " + statusBarHeight);
            float f = this.mWidth / 2.0f;
            float f2 = statusBarHeight;
            float f3 = f2 / 2.0f;
            Matrix matrix = new Matrix();
            matrix.postRotate(270.0f, f, f3);
            int i5 = this.mWidth;
            matrix.postScale(i5 / f2, f2 / i5, f, f3);
            this.mTextureView.setTransform(matrix);
        } else {
            if (this.mSurfaceView != null) {
                EventService eventService2 = this.mContext;
                this.mCameraManager = new CameraManager(eventService2, this.mSurfaceView, this.iBackCamType, this.mCustomerType, this.mUINumber, eventService2.getCanCarType(), this.mContext.mIsXS9922BCamera);
            } else if (this.mTextureView != null) {
                EventService eventService3 = this.mContext;
                this.mCameraManager = new CameraManager(eventService3, this.mTextureView, this.iBackCamType, this.mCustomerType, this.mUINumber, eventService3.getCanCarType(), this.mContext.mIsXS9922BCamera);
            }
            CameraManager cameraManager2 = this.mCameraManager;
            if (cameraManager2 != null) {
                cameraManager2.setSurfaceCallBackListener(this.surfaceCallback);
            }
        }
        View viewFindViewById3 = this.mRootView.findViewById(R.id.topView);
        this.mTopView = viewFindViewById3;
        if (viewFindViewById3 != null && ((i = this.mUINumber) != 108 || i == 127 || i == 126)) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById3.getLayoutParams();
            layoutParams.height = getStatusBarHeight();
            Log.i(TAG, "initBackcarWnd: " + layoutParams.height);
            this.mTopView.setLayoutParams(layoutParams);
        }
        updateBackcarWindow();
        createBackCarCanbusView(this.mRootView);
        this.textSignal = (TextView) this.mRootView.findViewById(R.id.textSignal);
        this.mReverseCarTrackView = (ReverseCarTrackView) this.mRootView.findViewById(R.id.trackLine);
        FrameLayout frameLayout2 = this.mSetDetailedInfoContainer;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
        }
        this.mSetDetailedInfoContainer = (FrameLayout) this.mRootView.findViewById(R.id.setDetailedInfoContainer);
        if (this.mBackcarSet == null) {
            this.mBackcarSet = new BackcarSet();
        }
        refreshReverseCarTrackParmeter();
        BackcarSet backcarSet = this.mBackcarSet;
        if (backcarSet != null && (reverseCarTrackView = this.mReverseCarTrackView) != null) {
            backcarSet.setmReverseCarTrackView(reverseCarTrackView);
        }
        this.mSetView = this.mBackcarSet.getSetView(this.mContext);
        ReverseCarTrackView reverseCarTrackView2 = this.mReverseCarTrackView;
        if (reverseCarTrackView2 != null) {
            reverseCarTrackView2.setVisibility(this.mContext.getBackTrackState() ? 0 : 8);
        }
        View view = this.mSetView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.mSetView);
            }
            FrameLayout frameLayout3 = this.mSetDetailedInfoContainer;
            if (frameLayout3 != null) {
                frameLayout3.addView(this.mSetView);
            }
        }
        View viewFindViewById4 = this.mRootView.findViewById(R.id.btnxx);
        this.btnxx = viewFindViewById4;
        if (viewFindViewById4 != null && viewFindViewById4.getVisibility() == 0) {
            this.btnxx.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    BackcarEvent.this.mReverseCarTrackView.setCarAngle(BackcarEvent.this.cc ? 0 : 19);
                    BackcarEvent backcarEvent = BackcarEvent.this;
                    backcarEvent.cc = !backcarEvent.cc;
                }
            });
        }
        View viewFindViewById5 = this.mRootView.findViewById(R.id.btnSetTrackLineParameter);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    BackcarEvent backcarEvent = BackcarEvent.this;
                    backcarEvent.mShowParameter = !backcarEvent.mShowParameter;
                    if (BackcarEvent.this.mShowParameter) {
                        BackcarEvent.this.mRootView.addView(BackcarEvent.this.pa);
                    } else {
                        BackcarEvent.this.mRootView.removeView(BackcarEvent.this.pa);
                    }
                }
            });
        }
    }

    private void initCreateSurfaceView() {
        SurfaceView surfaceView = this.mSurfaceView;
        if (surfaceView != null) {
            FrameLayout frameLayout = this.mCameraPreview;
            if (frameLayout != null && frameLayout.indexOfChild(surfaceView) != -1) {
                this.mCameraPreview.removeView(this.mSurfaceView);
            }
            this.mSurfaceView = null;
        }
        if (this.mSurfaceView == null) {
            this.mSurfaceView = new SurfaceView(this.mContext);
        }
        this.mSurfaceView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = this.mCameraPreview;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.mSurfaceView);
        }
    }

    private void initCreateTextureView() {
        TextureView textureView = this.mTextureView;
        if (textureView != null) {
            FrameLayout frameLayout = this.mCameraPreview;
            if (frameLayout != null && frameLayout.indexOfChild(textureView) != -1) {
                this.mCameraPreview.removeView(this.mTextureView);
            }
            this.mTextureView = null;
        }
        if (this.mTextureView == null) {
            this.mTextureView = new TextureView(this.mContext);
        }
        this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = this.mCameraPreview;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.mTextureView);
        }
    }

    private boolean onTextureViewSupport() {
        return this.iBackCamType != 0;
    }

    private void initCarcoolRootView(ViewGroup viewGroup) {
        viewGroup.findViewById(R.id.vwBack).setVisibility(8);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 0);
        this.mProvider.getRecordInteger(SysProviderOpt.SYS_ASTL_UI_SETTING, 0);
        View viewFindViewById = viewGroup.findViewById(R.id.ibtn_pcamera);
        View viewFindViewById2 = viewGroup.findViewById(R.id.btnGuji);
        View viewFindViewById3 = viewGroup.findViewById(R.id.view_line);
        View viewFindViewById4 = viewGroup.findViewById(R.id.view_line2);
        View viewFindViewById5 = viewGroup.findViewById(R.id.backRight);
        View viewFindViewById6 = viewGroup.findViewById(R.id.backLeft);
        this.iv_track = (ImageView) viewGroup.findViewById(R.id.iv_track);
        RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(R.id.rl_car);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(R.id.rlMenu);
        Log.e("initCarcoolRootView", "recordInteger = " + recordInteger);
        if (recordInteger == 0) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            viewFindViewById3.setVisibility(8);
            viewFindViewById5.setVisibility(0);
            viewFindViewById6.setVisibility(0);
            relativeLayout.setVisibility(8);
            relativeLayout2.setVisibility(4);
        } else {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(0);
            viewFindViewById4.setVisibility(0);
            viewFindViewById3.setVisibility(0);
            viewFindViewById5.setVisibility(8);
            viewFindViewById6.setVisibility(8);
            relativeLayout.setVisibility(0);
            relativeLayout2.setVisibility(0);
        }
        if (recordInteger == 0) {
            relativeLayout2.setVisibility(8);
            RelativeLayout relativeLayout3 = (RelativeLayout) viewGroup.findViewById(R.id.cl_camera);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout3.getLayoutParams();
            layoutParams.width = -1;
            relativeLayout3.setLayoutParams(layoutParams);
            viewGroup.findViewById(R.id.vwBack).setVisibility(0);
        }
        viewGroup.findViewById(R.id.vwBack).setOnTouchListener(new CarcoolBackCarTouchListenner(this.mContext));
    }

    private void showBackcarWnd() {
        ViewGroup viewGroup;
        if (this.wm == null || (viewGroup = this.mRootView) == null || viewGroup.getParent() != null || this.mShowBackcar) {
            return;
        }
        int i = this.mUINumber;
        if (i == 44 || i == 138) {
            this.wmParams.flags = 3846;
            RelativeLayout relativeLayout = (RelativeLayout) this.mRootView.findViewById(R.id.rl_car);
            RelativeLayout relativeLayout2 = (RelativeLayout) this.mRootView.findViewById(R.id.cl_camera);
            if (this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 0) == 0) {
                relativeLayout.setVisibility(8);
                if (this.mWidth != 1024 || this.mHeight != 600) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
                    layoutParams.width = EventUtils.CARTYPE_Langdong_LO_2015;
                    layoutParams.height = -1;
                    relativeLayout2.setLayoutParams(layoutParams);
                }
            } else {
                relativeLayout.setVisibility(0);
                Log.i(TAG, "showBackcarWnd mWidth: " + this.mWidth + ", mHeight: " + this.mHeight);
                if (this.mWidth != 1024 || this.mHeight != 600) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
                    layoutParams2.width = EventUtils.CARTYPE_RONGWEIRX5_HI;
                    layoutParams2.height = 675;
                    relativeLayout2.setLayoutParams(layoutParams2);
                }
            }
        }
        this.wm.addView(this.mRootView, this.wmParams);
        this.mShowBackcar = true;
        if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
            MipiCameraUtil.getInstance().onShowBackcar(this.mShowBackcar);
        }
    }

    private void hideBackcarWnd() {
        ViewGroup viewGroup;
        closeCamera();
        if (this.wm == null || (viewGroup = this.mRootView) == null || viewGroup.getParent() == null || !this.mShowBackcar) {
            return;
        }
        BackcarSet backcarSet = this.mBackcarSet;
        if (backcarSet != null) {
            backcarSet.animate(false, 0);
        }
        this.wm.removeView(this.mRootView);
        this.mShowBackcar = false;
        if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
            MipiCameraUtil.getInstance().onShowBackcar(this.mShowBackcar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initVolWnd() {
        Resources resources = this.mContext.getResources();
        this.mContext.getEvtApp();
        MultipleUtils.setCustomDensity(null, resources, EventApp.getOrientation());
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        int i = this.mUINumber;
        if (i != 108 && i != 127 && i != 126) {
            this.mVolView = View.inflate(this.mContext, R.layout.layout_vol, null);
        } else if (i == 127 || i == 126) {
            this.mVolView = View.inflate(this.mContext, R.layout.layout_vol_chwy_ui4_nav, null);
        } else {
            this.mVolView = View.inflate(this.mContext, R.layout.layout_vol_chwy_ui4, null);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = (displayMetrics.heightPixels - getStatusBarHeight()) - getNavigationBarHeight();
        View view = this.mVolView;
        if (view != null) {
            this.mBtnMute = (ImageButton) view.findViewById(R.id.btnMuteState);
            this.mIconMute = (ImageView) this.mVolView.findViewById(R.id.iconMute);
            ImageButton imageButton = this.mBtnMute;
            if (imageButton != null) {
                imageButton.setOnClickListener(this);
            }
            SeekBar seekBar = (SeekBar) this.mVolView.findViewById(R.id.sbVolume);
            this.mSbVolume = seekBar;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            TickerView tickerView = (TickerView) this.mVolView.findViewById(R.id.tvVolume);
            this.mTvVolume = tickerView;
            tickerView.setAnimationInterpolator(new OvershootInterpolator());
            this.mTvVolume.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.szchoiceway.eventcenter.BackcarEvent.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    BackcarEvent.this.mAnimation = animator;
                }
            });
            View viewFindViewById = this.mVolView.findViewById(R.id.btnHideVolWnd);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
            View viewFindViewById2 = this.mVolView.findViewById(R.id.layout_content);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
            View viewFindViewById3 = this.mVolView.findViewById(R.id.btnVolAdd);
            View viewFindViewById4 = this.mVolView.findViewById(R.id.btnVolSub);
            DisplayMetrics displayMetrics2 = this.mContext.getResources().getDisplayMetrics();
            if (viewFindViewById3 != null && viewFindViewById4 != null) {
                if (displayMetrics2.widthPixels == 1920 && displayMetrics2.heightPixels == 1080 && getLKSSCarType()) {
                    viewFindViewById4.setVisibility(0);
                    viewFindViewById3.setVisibility(0);
                } else {
                    viewFindViewById4.setVisibility(8);
                    viewFindViewById3.setVisibility(8);
                }
                viewFindViewById3.setOnTouchListener(this);
                viewFindViewById3.setOnClickListener(this);
                viewFindViewById4.setOnTouchListener(this);
                viewFindViewById4.setOnClickListener(this);
            }
            this.mVerticalVolume = (VerticalSeekBar) this.mVolView.findViewById(R.id.VerticalVolume);
        }
        int i2 = this.mUINumber;
        if (i2 == 108 || i2 == 127 || i2 == 126) {
            this.wmVolParams.type = 2021;
        } else {
            this.wmVolParams.type = 2003;
        }
        this.wmVolParams.format = 1;
        this.wmVolParams.flags = EventUtils.MSG_CHECK_ACTIVITY;
        int i3 = this.mUINumber;
        if (i3 == 108 || i3 == 127) {
            this.wmVolParams.gravity = 85;
        } else {
            this.wmVolParams.gravity = 51;
            this.wmVolParams.x = 0;
            this.wmVolParams.y = 0;
        }
        this.wmVolParams.width = this.mWidth;
        this.wmVolParams.height = this.mHeight;
    }

    public void showVolWnd(boolean z, int i) {
        if (this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_ORIGINAL_WITH_AMP, false) && this.mCustomerType == 58) {
            return;
        }
        this.mMuteState = z;
        this.mSysVolume = i;
        this.mhandler.removeMessages(EVENT_HIDE_SYS_VOL);
        this.mhandler.removeMessages(EVENT_SHOW_SYS_VOL);
        this.mhandler.sendEmptyMessage(EVENT_SHOW_SYS_VOL);
    }

    public void showVolWnd(boolean z, int i, int i2) {
        this.mCarMaxVolume = i2;
        showVolWnd(z, i);
    }

    public boolean isVolumeShow() {
        return this.mIsVolShow;
    }

    public void hideVolWnd() {
        this.mhandler.removeMessages(EVENT_SHOW_SYS_VOL);
        this.mhandler.sendEmptyMessage(EVENT_HIDE_SYS_VOL);
    }

    public void setTrackData(byte b, int i) {
        int i2;
        if (this.mContext.getBackTrackState()) {
            int i3 = 0;
            boolean z = (b & EventUtils.CMD_FREQ_SEL) > 0;
            int i4 = b & EventUtils.CMD_UPGRADE_ACK;
            if (i4 >= 0) {
                i3 = i4 > 38 ? 38 : i4;
            }
            if (z) {
                i2 = i3 / 2;
            } else {
                i2 = (-i3) / 2;
            }
            Log.i(TAG, "setTrackData:resIndex   " + i2);
            ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
            if (reverseCarTrackView != null) {
                reverseCarTrackView.setCarAngle(i2);
            }
            ImageView imageView = this.iv_track;
            if (imageView != null) {
                if (z) {
                    imageView.setImageResource(R.drawable.wheel_left_info);
                } else {
                    imageView.setImageResource(R.drawable.wheel_right_info);
                }
                Log.e("TAG=====", "resIndex=" + i2);
                this.iv_track.setImageLevel(Math.abs(i2));
            }
        }
    }

    public void setRadarData(byte[] bArr) {
        Log.i(TAG, "setRadarData data = " + EventUtils.bytesToHexString(bArr));
        if (bArr.length > 8) {
            RadarViewUp radarViewUp = this.mRadarViewUp;
            int i = 0;
            if (radarViewUp != null) {
                radarViewUp.setRadar(((bArr[1] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[1] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[1] & EventUtils.CAR_AIR_KEY_NONE, ((bArr[2] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[2] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[2] & EventUtils.CAR_AIR_KEY_NONE, ((bArr[3] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[3] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[3] & EventUtils.CAR_AIR_KEY_NONE, ((bArr[4] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[4] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[4] & EventUtils.CAR_AIR_KEY_NONE);
            }
            RadarViewDown radarViewDown = this.mRadarViewDown;
            if (radarViewDown != null) {
                int i2 = ((bArr[5] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[5] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[5] & EventUtils.CAR_AIR_KEY_NONE;
                int i3 = ((bArr[6] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[6] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[6] & EventUtils.CAR_AIR_KEY_NONE;
                int i4 = ((bArr[7] & EventUtils.CAR_AIR_KEY_NONE) == 0 || (bArr[7] & EventUtils.CAR_AIR_KEY_NONE) > 160) ? 0 : bArr[7] & EventUtils.CAR_AIR_KEY_NONE;
                if ((bArr[8] & EventUtils.CAR_AIR_KEY_NONE) != 0 && (bArr[8] & EventUtils.CAR_AIR_KEY_NONE) <= 160) {
                    i = bArr[8] & EventUtils.CAR_AIR_KEY_NONE;
                }
                radarViewDown.setRadar(i2, i3, i4, i);
            }
        }
    }

    public boolean isBlackScreenMode() {
        return this.mIsBlackScreenMode;
    }

    public void enableBlackScreen(boolean z) {
        if (z != this.mIsBlackScreenMode) {
            if (z) {
                showBlackScreenWnd();
            } else {
                hideBlackScreenWnd();
            }
            this.mContext.sendBlackScreen(this.mIsBlackScreenMode);
        }
    }

    public boolean isStandyMode() {
        return this.mIsStandyMode;
    }

    public void enableStandyMode(boolean z) {
        if (z != this.mIsStandyMode) {
            if (z) {
                showStandyModeWnd();
            } else {
                hideStandyModeWnd();
            }
        }
    }

    private void initStandyScrWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        View viewInflate = View.inflate(this.mContext, R.layout.layout_standby_screen, null);
        this.mStandyScrView = viewInflate;
        if (viewInflate != null) {
            View viewFindViewById = viewInflate.findViewById(R.id.lytRoot);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
            View viewFindViewById2 = this.mStandyScrView.findViewById(R.id.btnExitStandby);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        this.wmStandyScrParams.type = 2021;
        this.wmStandyScrParams.width = this.wm.getDefaultDisplay().getWidth();
        this.wmStandyScrParams.height = this.wm.getDefaultDisplay().getHeight() + getNavigationBarHeight();
        this.wmStandyScrParams.format = 1;
        this.wmStandyScrParams.flags = EventUtils.CARTYPE_MITSUBISHI_L200;
        this.wmStandyScrParams.gravity = 51;
        this.wmStandyScrParams.x = 0;
        this.wmStandyScrParams.y = 0;
    }

    private void showStandyModeWnd() {
        View view;
        if (this.mIsStandyMode || this.wm == null || (view = this.mStandyScrView) == null) {
            return;
        }
        if (view.getParent() == null) {
            Log.i(TAG, "showStandyModeWnd: mStandyScrView addView = " + this.mStandyScrView);
            this.wm.addView(this.mStandyScrView, this.wmStandyScrParams);
            Log.i(TAG, "showStandyModeWnd: mStandyScrView endView = " + this.mStandyScrView);
        }
        this.mIsStandyMode = true;
    }

    private void hideStandyModeWnd() {
        View view;
        if (!this.mIsStandyMode || this.wm == null || (view = this.mStandyScrView) == null) {
            return;
        }
        if (view.getParent() != null) {
            Log.i(TAG, "hideStandyModeWnd: mStandyScrView removeView = " + this.mStandyScrView);
            this.wm.removeView(this.mStandyScrView);
            Log.i(TAG, "hideStandyModeWnd: mStandyScrView endremoveView = " + this.mStandyScrView);
        }
        this.mIsStandyMode = false;
    }

    private void initBlackScrWnd() {
        View viewFindViewById;
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        View viewInflate = View.inflate(this.mContext, R.layout.layout_black_screen, null);
        this.mBlackScrView = viewInflate;
        if (viewInflate != null && (viewFindViewById = viewInflate.findViewById(R.id.lytRoot)) != null) {
            viewFindViewById.setOnTouchListener(this);
        }
        this.wmBlackScrParams.type = 2021;
        this.wmBlackScrParams.width = this.wm.getDefaultDisplay().getWidth();
        this.wmBlackScrParams.height = this.wm.getDefaultDisplay().getHeight() + getNavigationBarHeight();
        this.wmBlackScrParams.format = 1;
        this.wmBlackScrParams.flags = EventUtils.CARTYPE_MITSUBISHI_L200;
        this.wmBlackScrParams.gravity = 51;
        this.wmBlackScrParams.x = 0;
        this.wmBlackScrParams.y = 0;
    }

    private void showBlackScreenWnd() {
        View view;
        if (this.mIsBlackScreenMode || this.wm == null || (view = this.mBlackScrView) == null) {
            return;
        }
        if (view.getParent() == null) {
            this.wm.addView(this.mBlackScrView, this.wmBlackScrParams);
        }
        this.mIsBlackScreenMode = true;
    }

    private void hideBlackScreenWnd() {
        View view;
        if (!this.mIsBlackScreenMode || this.wm == null || (view = this.mBlackScrView) == null) {
            return;
        }
        if (view.getParent() != null) {
            this.wm.removeView(this.mBlackScrView);
        }
        this.mIsBlackScreenMode = false;
    }

    public void setBlackScreenTouchListener(View.OnTouchListener onTouchListener) {
        this.mOnBlkScrTouchListener = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        DebugLog.i(TAG, "onTouch: " + motionEvent.getAction());
        if (this.mOnBlkScrTouchListener != null && view.getId() == R.id.lytRoot) {
            return this.mOnBlkScrTouchListener.onTouch(view, motionEvent);
        }
        if (view.getId() != R.id.btnVolAdd && view.getId() != R.id.btnVolSub) {
            return false;
        }
        DayNightImageButton dayNightImageButton = (DayNightImageButton) view;
        dayNightImageButton.onBtnPressed(true);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                dayNightImageButton.onBtnPressed(false);
            } else {
                EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
                if (longClickThread != null) {
                    return longClickThread.dispatchTouchEvent(motionEvent);
                }
            }
            return false;
        }
        EventUtils.LongClickThread longClickThread2 = this.mBtnDelLongClick;
        if (longClickThread2 != null) {
            longClickThread2.exitThread();
            this.mBtnDelLongClick = null;
        }
        EventUtils.LongClickThread longClickThread3 = new EventUtils.LongClickThread();
        this.mBtnDelLongClick = longClickThread3;
        longClickThread3.setView(view, this, this);
        this.mBtnDelLongClick.start();
        this.mBtnDelLongClick.dispatchTouchEvent(motionEvent);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.btnExitStandby /* 1879638145 */:
                this.mContext.setSysStandyMode(false);
                break;
            case R.id.btnHideVolWnd /* 1879638147 */:
                hideVolWnd();
                break;
            case R.id.btnMuteState /* 1879638150 */:
                EventService eventService = this.mContext;
                if (eventService != null) {
                    eventService.sendSystemKey(12);
                }
                break;
            case R.id.btnVolAdd /* 1879638174 */:
                sendMessageToServer(SocketUtils.getOnClickFormatedSockeString(SocketUtils.VIEW_BUTTON_VOL_ADD, false));
                break;
            case R.id.btnVolSub /* 1879638175 */:
                sendMessageToServer(SocketUtils.getOnClickFormatedSockeString(SocketUtils.VIEW_BUTTON_VOL_SUB, false));
                break;
        }
    }

    public void sendMessageToServer(String str) {
        try {
            this.mContext.sendMessageToServer(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z && seekBar.getId() == R.id.sbVolume) {
            this.mIsVolChange = true;
            this.mChangeVol = i;
            EventService eventService = this.mContext;
            if (eventService != null) {
                eventService.sendVolState(this.mMuteState, i);
            }
            this.mhandler.removeMessages(EVENT_TIME_OUT);
            this.mhandler.sendEmptyMessageDelayed(EVENT_TIME_OUT, 150L);
        }
    }

    public void checkVolChange() {
        if ((this.mContext.mConfig == null || this.mContext.mConfig.getCarSoundType() != 2) && this.mIsVolChange) {
            showVolWnd(this.mMuteState, this.mChangeVol);
            int i = this.mChangeVol;
            this.mSysVolume = i;
            EventService eventService = this.mContext;
            if (eventService != null) {
                eventService.sendVolState(this.mMuteState, i);
            }
            this.mIsVolChange = false;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.mIsVolChange = false;
    }

    public void onLocalChange() {
        if (this.mInBackcarMode || this.mIsStandyMode || this.mIsBlackScreenMode) {
            return;
        }
        hideBackcarWnd();
        initBackcarWnd();
    }

    public void SendCmdLstToCanbus(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        int length = bArr.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < bArr.length) {
            int i2 = i + 1;
            bArr2[i2] = bArr[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < bArr.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[bArr.length + 1] = (byte) (b ^ EventUtils.CAR_AIR_KEY_NONE);
        byte[] bArr3 = new byte[length + 2];
        bArr3[0] = 13;
        bArr3[1] = 8;
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        EventService eventService = this.mContext;
        if (eventService != null) {
            eventService.sendCanbusData(bArr3);
        }
    }

    public void startCameraDetection() {
        synchronized (this) {
            CamerasSignalDetection camerasSignalDetection = this.mCameraDetection;
            if (camerasSignalDetection != null) {
                camerasSignalDetection.startDetection();
            }
        }
    }

    public void stopCameraDetection() {
        synchronized (this) {
            if (this.mInBackcarMode) {
                return;
            }
            CamerasSignalDetection camerasSignalDetection = this.mCameraDetection;
            if (camerasSignalDetection != null) {
                camerasSignalDetection.stopDetection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openCamera(int i) {
        int i2;
        int i3;
        Handler handler;
        int i4;
        int iOpenCamera;
        synchronized (mCameraBoject) {
            if (isBackcarMode() && this.mContext.IsBackCarConneted()) {
                Log.d(TAG, "mIsOpenCamera " + this.mIsOpenCamera);
                if (this.mIsOpenCamera) {
                    return false;
                }
                this.mIsOpenCamera = true;
                if (Build.VERSION.SDK_INT <= 33) {
                    setLT8918State();
                }
                CamerasSignalDetection camerasSignalDetection = this.mCameraDetection;
                if (camerasSignalDetection != null) {
                    camerasSignalDetection.setOpenCameraStart();
                }
                if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
                    if (this.mContext.mIsXS9922BCamera) {
                        i2 = 1;
                        i3 = 0;
                    } else if ((EventApp.mLT8918Status || this.mContext.getLT9211Camera()) && this.iBackCamType == 0) {
                        i2 = 0;
                        i3 = 0;
                    } else {
                        i3 = 1;
                        i2 = 0;
                    }
                    openCamera(this.mSurfaceNew, i2, i3, 0);
                } else {
                    int i5 = this.mCustomerType;
                    if ((i5 == 4 || i5 == 61 || i5 == 54 || i5 == 65) && this.iBackCamType == 0) {
                        if (!this.mContext.getLT9211Camera()) {
                            CameraUtils.setSensorOutputFmt(1);
                        }
                        iOpenCamera = CameraUtils.openCamera(0);
                    } else {
                        iOpenCamera = CameraUtils.openCamera(1);
                    }
                    Log.i(TAG, "openCamera cameraStatus: " + iOpenCamera);
                }
                CamerasSignalDetection camerasSignalDetection2 = this.mCameraDetection;
                if (camerasSignalDetection2 != null) {
                    camerasSignalDetection2.setOpenCameraEnd();
                }
                if (!this.mContext.getLT9211Camera() && !this.mContext.mIsXS9922BCamera && Build.VERSION.SDK_INT <= 33) {
                    if (this.iBackCamType == 0 && ((i4 = this.mCustomerType) == 61 || i4 == 4 || i4 == 54 || i4 == 65)) {
                        Handler handler2 = this.mCameraHandler;
                        if (handler2 != null) {
                            handler2.removeMessages(WHAT_READ_LT8918_STATUS_EVT);
                            this.mCameraHandler.sendEmptyMessageDelayed(WHAT_READ_LT8918_STATUS_EVT, 1500L);
                        }
                    } else {
                        Handler handler3 = this.mCameraHandler;
                        if (handler3 != null) {
                            handler3.removeMessages(513);
                            this.mCameraHandler.sendEmptyMessageDelayed(513, 1000L);
                        }
                    }
                } else if (this.iBackCamType == 0 && EventApp.mLT8918Status) {
                    Handler handler4 = this.mCameraHandler;
                    if (handler4 != null) {
                        handler4.removeMessages(WHAT_READ_LT8918_STATUS_EVT);
                        this.mCameraHandler.sendEmptyMessageDelayed(WHAT_READ_LT8918_STATUS_EVT, 1500L);
                    }
                } else if (!getLT9211YimiAndWydBackCar() && Build.VERSION.SDK_INT <= 33 && (handler = this.mCameraHandler) != null) {
                    handler.removeMessages(513);
                    this.mCameraHandler.sendEmptyMessageDelayed(513, 1000L);
                }
                Log.i(TAG, "openCamera EVENT_REFRESH_CAMERA_BLACK start: ");
                this.mhandler.removeMessages(EVENT_REFRESH_CAMERA_BLACK);
                if (!this.mContext.mIsXS9922BCamera && Build.VERSION.SDK_INT <= 33) {
                    int i6 = this.mUINumber;
                    if ((i6 == 44 || i6 == 138) && this.iBackCamType == 0) {
                        this.mhandler.sendEmptyMessageDelayed(EVENT_REFRESH_CAMERA_BLACK, 10L);
                    } else {
                        this.mhandler.sendEmptyMessageDelayed(EVENT_REFRESH_CAMERA_BLACK, 320L);
                    }
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean closeCamera() {
        synchronized (mCameraBoject) {
            Handler handler = this.mCameraHandler;
            if (handler != null) {
                handler.removeMessages(513);
                this.mCameraHandler.removeMessages(WHAT_READ_LT8918_STATUS_EVT);
            }
            this.mSignal = 0;
            this.mStep = 0;
            if (!this.mIsOpenCamera) {
                return false;
            }
            Log.i(TAG, "start closeCamera");
            CamerasSignalDetection camerasSignalDetection = this.mCameraDetection;
            if (camerasSignalDetection != null) {
                camerasSignalDetection.setCloseCameraStart();
            }
            if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
                closeCamera(this.mContext.mIsXS9922BCamera ? 1 : 0, 0);
            } else {
                CameraUtils.closeCamera();
            }
            CamerasSignalDetection camerasSignalDetection2 = this.mCameraDetection;
            if (camerasSignalDetection2 != null) {
                camerasSignalDetection2.setCloseCameraEnd();
            }
            Log.i(TAG, "end closeCamera");
            this.mIsOpenCamera = false;
            CamerasSignalDetection camerasSignalDetection3 = this.mCameraDetection;
            if (camerasSignalDetection3 != null) {
                camerasSignalDetection3.initCameraFrameCount();
            }
            return true;
        }
    }

    public boolean setCameraChannel(String str) throws Throwable {
        int i;
        String str2;
        Log.i(TAG, "setCameraChannel: channel = " + str);
        if (this.mCameraDetection == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT <= 33) {
            SystemProperties.set("sys.pr2000.writable", "1");
        }
        this.mCameraChannel = str;
        if (this.mContext.getLT9211Camera() && ("6".equals(str) || (("0".equals(str) && this.iBackCamType == 0) || ("2".equals(str) && this.iBackCamType == 0)))) {
            int i2 = this.mCustomerType;
            if (i2 == 2) {
                str2 = "800,480,40,88,128,9,30,2,0,0,0,33789952,2,9,0";
            } else if (i2 == 4 || i2 == 61) {
                str2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_LT9211_ORIGINAL_CAR_CAMERA_KEY, 0) == 1 ? "1024,720,24,70,60,33,10,2,0,1,1,27035100,1,12,0,5,1,0,1,0,10,1,2,1,0,1,6" : "1024,720,24,3,3,33,10,2,0,1,1,24189300,1,12,0,5,1,0,1,0,10,1,2,1,0,1,6";
            } else {
                str2 = "v1";
            }
            this.mCameraDetection.setLT9211SignalState(str2);
            return true;
        }
        if (this.mContext.mIsXS9922BCamera) {
            if ("1".equals(str) || "8".equals(str) || "6".equals(str)) {
                CamerasSignalDetection.setXS9922BCameraType(2, 0);
            } else if ("9".equals(str)) {
                CamerasSignalDetection.setXS9922BCameraType(0, 0);
            } else if ("10".equals(str)) {
                CamerasSignalDetection.setXS9922BCameraType(3, 0);
            } else if ("2".equals(str)) {
                int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
                this.mBackcarVideoSettings = recordInteger;
                CamerasSignalDetection.setXS9922BCameraType(1, recordInteger);
            } else {
                int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
                this.mBackcarVideoSettings = recordInteger2;
                CamerasSignalDetection.setXS9922BCameraType(1, recordInteger2);
            }
            return true;
        }
        if (this.mContext.getLT9211Camera() && (i = this.mCustomerType) != 4 && i != 61) {
            return true;
        }
        if ("1".equals(str) || "8".equals(str) || "9".equals(str) || "10".equals(str)) {
            if (Build.VERSION.SDK_INT > 33) {
                this.mCameraDetection.setPR2000CameraChannel_A14(1);
                this.mCameraDetection.setPR2000CameraSignalState_A14(0);
            } else {
                this.mCameraDetection.setSignalState("c1");
                this.mCameraDetection.setSignalState("v0");
            }
        } else if ("2".equals(str)) {
            this.mBackcarVideoSettings = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
            if (Build.VERSION.SDK_INT > 33) {
                this.mCameraDetection.setPR2000CameraChannel_A14(0);
                this.mCameraDetection.setPR2000CameraSignalState_A14(this.mBackcarVideoSettings);
            } else {
                this.mCameraDetection.setSignalState("c0");
                this.mCameraDetection.setSignalState("v" + this.mBackcarVideoSettings);
            }
        } else {
            this.mBackcarVideoSettings = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
            if (this.mCustomerType == 13 && this.iBackCamType == 0) {
                this.mCameraDetection.setSignalState("c1");
                this.mCameraDetection.setSignalState("v0");
            } else if (Build.VERSION.SDK_INT > 33) {
                this.mCameraDetection.setPR2000CameraChannel_A14(0);
                this.mCameraDetection.setPR2000CameraSignalState_A14(this.mBackcarVideoSettings);
            } else {
                this.mCameraDetection.setSignalState("c0");
                this.mCameraDetection.setSignalState("v" + this.mBackcarVideoSettings);
            }
        }
        return true;
    }

    public void startBackcarStateThread() {
        if (this.mCameraHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.BackcarEvent.6
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    BackcarEvent.this.mCameraHandler = new Handler(Looper.myLooper()) { // from class: com.szchoiceway.eventcenter.BackcarEvent.6.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) throws Throwable {
                            if (message.what == 256) {
                                Looper.myLooper().quit();
                                BackcarEvent.this.mCameraHandler = null;
                                return;
                            }
                            int i = message.what;
                            if (i != 16391) {
                                switch (i) {
                                    case 512:
                                        BackcarEvent.this.mStep = 0;
                                        BackcarEvent.this.check_error_count = 0;
                                        break;
                                    case 513:
                                        Log.i(BackcarEvent.TAG, "handleMessage EVENT_CAMERA_FRAME_COUNT_EVT mSignal: " + BackcarEvent.this.mSignal);
                                        if (BackcarEvent.this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
                                            if (BackcarEvent.this.mSignal > 0) {
                                                BackcarEvent.this.onCheckFrameCount();
                                            } else {
                                                sendEmptyMessageDelayed(513, 2000L);
                                            }
                                        } else {
                                            BackcarEvent.this.onCheckFrameCount();
                                        }
                                        break;
                                    case 514:
                                        BackcarEvent.this.closeCamera();
                                        break;
                                    case 515:
                                        BackcarEvent.this.openCamera(0);
                                        BackcarEvent.this.mContext.getLT9211Camera();
                                        break;
                                }
                                return;
                            }
                            if (BackcarEvent.this.mCameraDetection != null) {
                                CamerasSignalDetection unused = BackcarEvent.this.mCameraDetection;
                                if (CamerasSignalDetection.getLT8918SignalState() == 0) {
                                    Log.i(BackcarEvent.TAG, "handleMessage getLT8918SignalState 0: ");
                                    BackcarEvent.this.mCameraDetection.stopDetection();
                                    BackcarEvent.this.closeCamera();
                                    SystemClock.sleep(50L);
                                    SystemProperties.set("zxw.app.lt8918.state.para", "");
                                    BackcarEvent.this.setCameraChannel("0");
                                    BackcarEvent.this.mCameraDetection.startDetection();
                                    BackcarEvent.this.iLT8918ErrorStateCount++;
                                    return;
                                }
                                if (BackcarEvent.this.iLT8918ErrorStateCount <= 20) {
                                    sendEmptyMessageDelayed(BackcarEvent.WHAT_READ_LT8918_STATUS_EVT, 2000L);
                                }
                            }
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    public void stopBackcarStateThread() {
        Handler handler = this.mCameraHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
            Log.i(TAG, "stopBackcarStateThread: CameraManager");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCheckFrameCount() throws Throwable {
        if (!this.mCameraDetection.isSignalOK()) {
            if ((this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) && this.check_frame_error_count >= 1) {
                return;
            }
            this.mCameraDetection.stopDetection();
            closeCamera();
            if (Build.VERSION.SDK_INT <= 33) {
                this.mCameraDetection.setSignalState("r");
            }
            SystemClock.sleep(50L);
            SystemProperties.set("zxw.app.lt8918.state.para", "");
            setCameraChannel("0");
            if (this.mContext.mIsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
                Handler handler = this.mCameraHandler;
                if (handler != null) {
                    handler.sendEmptyMessage(515);
                }
                this.check_frame_error_count++;
                return;
            }
            this.mCameraDetection.startDetection();
            return;
        }
        Handler handler2 = this.mCameraHandler;
        if (handler2 != null) {
            handler2.sendEmptyMessageDelayed(513, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCheckXS9922BSignal(int i) throws Throwable {
        try {
            if (isBackcarMode() && "0".equals(this.mCameraChannel)) {
                onCheckLT9211Error102Signal(i);
                int i2 = this.mStep;
                if (i2 == 0) {
                    int i3 = this.check_count;
                    if (i3 > 3) {
                        showSignal(true, this.mContext.getString(R.string.lbl_nosignal));
                    } else {
                        this.check_count = i3 + 1;
                    }
                    if (i > 0) {
                        this.mStep = 1;
                        this.mSignal = i;
                        this.check_count = 0;
                        return;
                    }
                    return;
                }
                if (i2 == 1) {
                    if (i == this.mSignal) {
                        this.check_count = 0;
                        this.mStep = 2;
                        showSignal(false, "");
                        return;
                    }
                    this.mStep = 0;
                    return;
                }
                if (i2 == 2 && this.mSignal != i) {
                    Log.i(TAG, "handleMessage:camera signal=== 信号发生变化  " + i);
                    showSignal(false, "信号发生变化== " + i);
                    this.mStep = 0;
                }
            }
        } catch (Exception e) {
            this.mStep = 0;
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCheckPR2000Signal(int i) {
        try {
            if (this.iBackCamType == 0) {
                if (EventApp.mLT8918Status) {
                    i = 4;
                }
            } else {
                int i2 = this.mUINumber;
                if (i2 == 44 || i2 == 138) {
                    i = 4;
                }
            }
            if (isBackcarMode() && "0".equals(this.mCameraChannel)) {
                int i3 = this.mStep;
                if (i3 == 0) {
                    int i4 = this.check_count;
                    if (i4 > 35) {
                        showSignal(true, this.mContext.getString(R.string.lbl_nosignal));
                    } else {
                        this.check_count = i4 + 1;
                    }
                    if (i > 0) {
                        this.mStep = 1;
                        this.mSignal = i;
                        this.check_count = 0;
                        return;
                    }
                    return;
                }
                if (i3 == 1) {
                    if (i == this.mSignal) {
                        int i5 = this.check_count + 1;
                        this.check_count = i5;
                        if (i5 <= MAX_CHECK_COUNT || !openCamera(i) || this.check_error_count > MAX_ERROR_COUNT) {
                            return;
                        }
                        this.check_count = 0;
                        this.mStep = 2;
                        showSignal(false, "");
                        return;
                    }
                    this.mStep = 0;
                    return;
                }
                if (i3 == 2 && this.mSignal != i) {
                    Log.i(TAG, "handleMessage:camera signal=== 信号发生变化  " + i);
                    showSignal(false, "信号发生变化== " + i);
                    closeCamera();
                    if (i == 101) {
                        this.check_error_count++;
                        Log.i(TAG, "OnCameraStatusChanged check_error_count: " + this.check_error_count);
                        if (this.check_error_count > MAX_ERROR_COUNT) {
                            this.mCameraDetection.stopDetection();
                            showSignal(true, this.mContext.getString(R.string.lbl_camera_signal_type_not_match));
                            Handler handler = this.mCameraHandler;
                            if (handler != null) {
                                handler.removeMessages(512);
                                this.mCameraHandler.sendEmptyMessageDelayed(512, 10000L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.mStep = 0;
                }
            }
        } catch (Exception e) {
            this.mStep = 0;
            e.printStackTrace();
        }
    }

    private void onCheckLT9211Error102Signal(int i) throws Throwable {
        Log.i(TAG, "onCheckLT9211Error102Signal signal: " + i);
        if (i == 102 && this.mContext.getLT9211Camera() && this.iBackCamType == 0) {
            stopCameraDetection();
            closeCamera();
            this.mStep = 0;
            setCameraChannel("0");
            Handler handler = this.mCameraHandler;
            if (handler != null) {
                handler.removeMessages(515);
                this.mCameraHandler.sendEmptyMessageDelayed(515, 250L);
            }
        }
    }

    private void showSignal(final boolean z, final String str) {
        this.mhandler.post(new Runnable() { // from class: com.szchoiceway.eventcenter.BackcarEvent.9
            @Override // java.lang.Runnable
            public void run() {
                if (BackcarEvent.this.textSignal != null) {
                    BackcarEvent.this.textSignal.setVisibility(z ? 0 : 8);
                    BackcarEvent.this.textSignal.setText(str);
                }
            }
        });
    }

    public void updateVolLayout(boolean z) {
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(this.mContext.getResources().getConfiguration());
        Log.i(TAG, "updateVolLayout: " + this.mIsVolShow + ",isNightMode=" + zCurUIModeNight);
        this.mNeedReinit = z;
        int i = this.mUINumber;
        if (i == 108 || i == 127 || i == 126) {
            if (zCurUIModeNight) {
                updateNightLayout();
            } else {
                updateDayLayout();
            }
        }
    }

    public void showCalibrationWnd() {
        if (this.isCalibrationShown) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1);
        layoutParams.type = 2021;
        layoutParams.flags = 1288;
        layoutParams.format = 1;
        CalibrationView calibrationView = new CalibrationView(this.mContext);
        this.mCalibrationView = calibrationView;
        calibrationView.setCallBack(this);
        this.wm.addView(this.mCalibrationView, layoutParams);
        this.isCalibrationShown = true;
    }

    @Override // com.szchoiceway.view.CalibrationView.CalibrationCallBack
    public void exitProgram() {
        hideCalibrationView();
    }

    public void hideCalibrationView() {
        CalibrationView calibrationView;
        if (!this.isCalibrationShown || (calibrationView = this.mCalibrationView) == null || calibrationView.getParent() == null) {
            return;
        }
        this.wm.removeView(this.mCalibrationView);
        this.isCalibrationShown = false;
    }

    private void createBackCarCanbusView(View view) {
        try {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.zxw_backcar_canbus_view);
            View remoteCanbusView = getRemoteCanbusView();
            if (remoteCanbusView != null) {
                frameLayout.setVisibility(0);
                frameLayout.removeAllViews();
                frameLayout.addView(remoteCanbusView);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected View getRemoteCanbusView() {
        Object systemService;
        XmlResourceParser layout;
        try {
            Context contextCreatePackageContext = this.mContext.createPackageContext(EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME, 3);
            if (contextCreatePackageContext != null && (systemService = contextCreatePackageContext.getSystemService("layout_inflater")) != null) {
                LayoutInflater layoutInflater = (LayoutInflater) systemService;
                Resources resources = contextCreatePackageContext.getResources();
                int identifier = resources.getIdentifier("layout_backcar_canbus_view_zxw", "layout", EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME);
                if (this.mCustomerType == 58) {
                    boolean recordBoolean = this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_ORIGINAL_360_ENABLE, false);
                    boolean recordBoolean2 = this.mContext.getSysProviderOpt().getRecordBoolean("360_interface_direction", true);
                    if (recordBoolean) {
                        identifier = recordBoolean2 ? resources.getIdentifier("jly_backcar_360_page_view", "layout", EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME) : resources.getIdentifier("jly_backcar_360_page_view_rtl", "layout", EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME);
                    }
                }
                Log.e("getRemoteCanbusView", "mUINumber=" + this.mUINumber + ",resId=" + identifier);
                if (identifier != 0 && (layout = resources.getLayout(identifier)) != null) {
                    this.mCanbusView = layoutInflater.inflate(layout, (ViewGroup) null);
                }
            }
        } catch (Exception e) {
            this.mCanbusView = null;
            e.printStackTrace();
        }
        return this.mCanbusView;
    }

    private void refreshReverseCarTrackParmeter() {
        ReverseCarTrackView reverseCarTrackView;
        try {
            SysProviderOpt sysProviderOpt = this.mProvider;
            if (sysProviderOpt == null || this.mReverseCarTrackView == null || !sysProviderOpt.getRecordBoolean(SysProviderOpt.SET_CUSTOMER_TRACK_LINE_PARMETER_Set, false)) {
                return;
            }
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_TRACK_LINE_Angle_Set, this.mReverseCarTrackView.getmCameraAngle());
            float recordFloat = this.mProvider.getRecordFloat(SysProviderOpt.SET_TRACK_LINE_CalculateOffset_Set, this.mReverseCarTrackView.getCc());
            float recordFloat2 = this.mProvider.getRecordFloat(SysProviderOpt.SET_TRACK_LINE_DrawOffset_Set, this.mReverseCarTrackView.getDd());
            int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, this.mReverseCarTrackView.getxOffset());
            int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SET_TRACK_LINE_CanvasRotation_Set, this.mReverseCarTrackView.getCanvasRotate());
            int recordInteger4 = this.mProvider.getRecordInteger(SysProviderOpt.SET_TRACK_LINE_RedLineAdjustment_Set, this.mReverseCarTrackView.getFirstP());
            this.mReverseCarTrackView.setmCameraAngle(recordInteger);
            this.mReverseCarTrackView.setCc(recordFloat);
            this.mReverseCarTrackView.setDd(recordFloat2);
            this.mReverseCarTrackView.setxOffset(recordInteger2);
            int i = -recordInteger2;
            this.mReverseCarTrackView.setxOffsetR(i);
            this.mReverseCarTrackView.setCanvasRotate(recordInteger3);
            this.mReverseCarTrackView.setFirstP(recordInteger4);
            this.mReverseCarTrackView.postInvalidate();
            if (this.mUINumber != 126 || (reverseCarTrackView = this.rctv) == null || reverseCarTrackView == null) {
                return;
            }
            reverseCarTrackView.setmCameraAngle(recordInteger);
            this.rctv.setCc(recordFloat);
            this.rctv.setDd(recordFloat2);
            this.rctv.setxOffset(recordInteger2);
            this.rctv.setxOffsetR(i);
            this.rctv.setCanvasRotate(recordInteger3);
            this.rctv.setFirstP(recordInteger4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshText(int i) {
        int[] iArr = {R.id.tvColor, R.id.tvTrajectory, R.id.tvSignal, R.id.tvThreshold};
        for (int i2 = 0; i2 < 4; i2++) {
            View viewFindViewById = this.mRootView.findViewById(iArr[i2]);
            if (viewFindViewById != null) {
                if (i == iArr[i2]) {
                    viewFindViewById.setSelected(true);
                } else {
                    viewFindViewById.setSelected(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showView(BaseView baseView) {
        FrameLayout frameLayout = (FrameLayout) this.mRootView.findViewById(R.id.setDetailedInfo);
        frameLayout.setVisibility(0);
        for (int i = 0; i < frameLayout.getChildCount(); i++) {
            frameLayout.getChildAt(i).setVisibility(8);
        }
        frameLayout.findViewById(baseView.getViewId()).setVisibility(0);
    }

    private void initLandscape(final ViewGroup viewGroup) {
        this.isMuteWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, false);
        this.mShowTrackLine = this.mContext.getBackTrackState();
        this.isMuteWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, false);
        this.isAnttenuateWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REVERSING_SOUND_ATTENUATION, true);
        this.backcarWindowType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_WINDOW_TYPE, 2);
        View viewFindViewById = viewGroup.findViewById(R.id.tvColor);
        View viewFindViewById2 = viewGroup.findViewById(R.id.tvTrajectory);
        View viewFindViewById3 = viewGroup.findViewById(R.id.tvSignal);
        View viewFindViewById4 = viewGroup.findViewById(R.id.tvThreshold);
        if (viewFindViewById != null && viewFindViewById2 != null && viewFindViewById3 != null && viewFindViewById4 != null) {
            viewFindViewById.setSelected(false);
            viewFindViewById2.setSelected(false);
            viewFindViewById3.setSelected(false);
            viewFindViewById4.setSelected(false);
            viewFindViewById.setOnClickListener(this.mOnClickListener);
            viewFindViewById2.setOnClickListener(this.mOnClickListener);
            viewFindViewById3.setOnClickListener(this.mOnClickListener);
            viewFindViewById4.setOnClickListener(this.mOnClickListener);
        }
        View viewFindViewById5 = viewGroup.findViewById(R.id.btnShengyin);
        View viewFindViewById6 = viewGroup.findViewById(R.id.btnGuji);
        View viewFindViewById7 = viewGroup.findViewById(R.id.btnquan);
        if (viewFindViewById5 != null && viewFindViewById6 != null && viewFindViewById7 != null) {
            viewFindViewById5.setOnClickListener(this.mOnClickListener);
            viewFindViewById6.setOnClickListener(this.mOnClickListener);
            viewFindViewById7.setOnClickListener(this.mOnClickListener);
        }
        this.rctv = (ReverseCarTrackView) viewGroup.findViewById(R.id.rctv);
        this.tvGui = viewGroup.findViewById(R.id.tvGui);
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.frag);
        this.frag = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        View view = this.tvGui;
        if (view != null) {
            LinearLayout linearLayout2 = this.frag;
            if (linearLayout2 != null) {
                view.setSelected(linearLayout2.getVisibility() == 0);
            }
            this.tvGui.setOnClickListener(this.mOnClickListener);
        }
        View viewFindViewById8 = viewGroup.findViewById(R.id.guan2);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(this.mOnClickListener);
        }
        View viewFindViewById9 = viewGroup.findViewById(R.id.ivOFFFull);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(this.mOnClickListener);
        }
        ReverseCarTrackView reverseCarTrackView = (ReverseCarTrackView) viewGroup.findViewById(R.id.trackLine);
        this.mReverseCarTrackView = reverseCarTrackView;
        if (reverseCarTrackView != null) {
            reverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.trajectoriesView.setmReverseCarTrackView(this.mReverseCarTrackView);
            if (this.mUINumber == 108) {
                try {
                    WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
                    Point point = new Point();
                    windowManager.getDefaultDisplay().getRealSize(point);
                    View viewFindViewById10 = viewGroup.findViewById(R.id.camera_preview);
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById10.getLayoutParams();
                    layoutParams.dimensionRatio = point.x + ":" + point.y;
                    viewFindViewById10.setLayoutParams(layoutParams);
                    ChUIUtil.initTrackLineParmeter(this.mContext);
                    reSetChwyUI4TracklineSize();
                    setChwyUI4TrackLineDefaultParmeter();
                } catch (Exception e) {
                    Log.e(TAG, "initLandscape: trackLine size init fail!!!!!", e);
                }
            } else {
                this.mReverseCarTrackView.initData();
                ReverseCarTrackView reverseCarTrackView2 = this.rctv;
                if (reverseCarTrackView2 != null) {
                    reverseCarTrackView2.initData2();
                }
            }
        }
        TrajectoriesView trajectoriesView = this.rctvView;
        if (trajectoriesView != null && this.frag != null) {
            trajectoriesView.setmReverseCarTrackView(this.rctv);
            TrajectoriesView trajectoriesView2 = this.rctvView;
            trajectoriesView2.setView(this.frag.findViewById(trajectoriesView2.getViewId()));
        }
        refreshReverseCarTrackParmeter();
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(R.id.setDetailedInfo);
        ColorCarSetView colorCarSetView = this.colorCarSetView;
        if (colorCarSetView != null && this.thresholdView != null && this.signalView != null && this.trajectoriesView != null && frameLayout != null) {
            colorCarSetView.setView(frameLayout.findViewById(colorCarSetView.getViewId()));
            ThresholdView thresholdView = this.thresholdView;
            thresholdView.setView(frameLayout.findViewById(thresholdView.getViewId()));
            SignalView signalView = this.signalView;
            signalView.setView(frameLayout.findViewById(signalView.getViewId()));
            TrajectoriesView trajectoriesView3 = this.trajectoriesView;
            trajectoriesView3.setView(frameLayout.findViewById(trajectoriesView3.getViewId()));
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) viewGroup.findViewById(R.id.btnGuji);
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(this.mShowTrackLine);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) viewGroup.findViewById(R.id.btnShengyin);
        if (dayNightImageBtnDrawable2 != null) {
            dayNightImageBtnDrawable2.onBtnSelect(this.isMuteWhenReverse);
        }
        refreshReverseCarTrackView();
        View viewFindViewById11 = viewGroup.findViewById(R.id.guan);
        if (viewFindViewById11 != null) {
            viewFindViewById11.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.BackcarEvent.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    viewGroup.findViewById(R.id.view).setVisibility(8);
                    SelectStateTextView selectStateTextView = (SelectStateTextView) viewGroup.findViewById(R.id.tvColor);
                    if (selectStateTextView != null) {
                        selectStateTextView.setSelected(false);
                    }
                    SelectStateTextView selectStateTextView2 = (SelectStateTextView) viewGroup.findViewById(R.id.tvTrajectory);
                    if (selectStateTextView2 != null) {
                        selectStateTextView2.setSelected(false);
                    }
                    SelectStateTextView selectStateTextView3 = (SelectStateTextView) viewGroup.findViewById(R.id.tvSignal);
                    if (selectStateTextView3 != null) {
                        selectStateTextView3.setSelected(false);
                    }
                    SelectStateTextView selectStateTextView4 = (SelectStateTextView) viewGroup.findViewById(R.id.tvThreshold);
                    if (selectStateTextView4 != null) {
                        selectStateTextView4.setSelected(false);
                    }
                    BackcarEvent.this.tvGui = viewGroup.findViewById(R.id.tvGui);
                    if (BackcarEvent.this.tvGui != null) {
                        BackcarEvent.this.tvGui.setSelected(false);
                    }
                }
            });
        }
        View viewFindViewById12 = viewGroup.findViewById(R.id.view);
        if (viewFindViewById12 != null) {
            viewFindViewById12.setVisibility(8);
        }
        if (MultipleUtils.curUIModeNight(this.mContext.getResources().getConfiguration())) {
            updateNightLayout();
        } else {
            updateDayLayout();
        }
    }

    private void setChwyUI4TrackLineDefaultParmeter() {
        ChUIUtil.TrackLineBean defaultTrackLineParmeter = ChUIUtil.getDefaultTrackLineParmeter();
        if (defaultTrackLineParmeter != null) {
            int i = defaultTrackLineParmeter.angle;
            float f = defaultTrackLineParmeter.calculateOffsetValue;
            float f2 = defaultTrackLineParmeter.drawOffsetValue;
            int i2 = defaultTrackLineParmeter.translationOffsetValue;
            int i3 = defaultTrackLineParmeter.canvasRotationValue;
            int i4 = defaultTrackLineParmeter.redLineAdjustmentValue;
            ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
            if (reverseCarTrackView != null) {
                reverseCarTrackView.setmCameraAngle(i);
                this.mReverseCarTrackView.setCc(f);
                this.mReverseCarTrackView.setDd(f2);
                this.mReverseCarTrackView.setxOffset(i2);
                this.mReverseCarTrackView.setxOffsetR(-i2);
                this.mReverseCarTrackView.setCanvasRotate(i3);
                this.mReverseCarTrackView.setFirstP(i4);
                this.mReverseCarTrackView.postInvalidate();
            }
        }
    }

    private void reSetChwyUI4TracklineSize() {
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        if (this.mReverseCarTrackView != null) {
            int i = (int) (point.x * 0.7f);
            if (this.backcarWindowType == 1) {
                i = (int) (((point.x * 0.7f) * 2.5f) / 3.5f);
            }
            Log.i(TAG, "initLandscape:chwyUI4 camera screen Width= " + i);
            this.mReverseCarTrackView.mScreenWidth = i;
            this.mReverseCarTrackView.mScreenHeight = (int) (i * 0.9f);
            this.mReverseCarTrackView.initData();
            this.mReverseCarTrackView.postInvalidate();
            Log.i(TAG, "initLandscape: " + this.mReverseCarTrackView.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshReverseCarTrackView() {
        ReverseCarTrackView reverseCarTrackView;
        if (this.mUINumber == 108) {
            return;
        }
        Resources resources = this.mContext.getResources();
        int integer = resources.getInteger(R.integer.backcar_layout_trackline_camera_angle);
        float f = Build.VERSION.SDK_INT >= 29 ? resources.getFloat(R.dimen.backcar_layout_trackline_calculation_offset) : 0.0f;
        float f2 = Build.VERSION.SDK_INT >= 29 ? resources.getFloat(R.dimen.backcar_layout_trackline_draw_offset) : 0.0f;
        int integer2 = resources.getInteger(R.integer.backcar_layout_trackline_translate_offset);
        int integer3 = resources.getInteger(R.integer.backcar_layout_trackline_rotate_offset);
        int integer4 = resources.getInteger(R.integer.backcar_layout_trackline_first_point);
        int i = this.mUINumber;
        if (i == 127 || i == 126) {
            integer4 = 10;
        }
        ReverseCarTrackView reverseCarTrackView2 = this.mReverseCarTrackView;
        if (reverseCarTrackView2 != null) {
            reverseCarTrackView2.setmCameraAngle(integer);
            this.mReverseCarTrackView.setCc(f);
            this.mReverseCarTrackView.setDd(f2);
            this.mReverseCarTrackView.setxOffset(integer2);
            this.mReverseCarTrackView.setxOffsetR(-integer2);
            this.mReverseCarTrackView.setCanvasRotate(integer3);
            this.mReverseCarTrackView.setFirstP(integer4);
            this.mReverseCarTrackView.postInvalidate();
        }
        if (this.mUINumber != 126 || (reverseCarTrackView = this.rctv) == null) {
            return;
        }
        reverseCarTrackView.setmCameraAngle(integer);
        this.rctv.setCc(f);
        this.rctv.setDd(f2);
        int i2 = integer2 + 65;
        this.rctv.setxOffset(i2);
        this.rctv.setxOffsetR(-i2);
        this.rctv.setCanvasRotate(integer3);
        this.rctv.setFirstP(integer4);
        this.rctv.postInvalidate();
    }

    private void updateNightLayout() {
        this.mShowTrackLine = this.mContext.getBackTrackState();
        this.isMuteWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, false);
        this.isAnttenuateWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REVERSING_SOUND_ATTENUATION, true);
        if (this.backcarWindowType == 2) {
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            ReverseCarTrackView reverseCarTrackView = this.rctv;
            if (reverseCarTrackView != null) {
                reverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            }
        } else {
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            ReverseCarTrackView reverseCarTrackView2 = this.rctv;
            if (reverseCarTrackView2 != null) {
                reverseCarTrackView2.setVisibility(8);
            }
        }
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            ((DayNightImageBtnDrawable) viewGroup.findViewById(R.id.btnGuji)).onBtnSelect(this.mShowTrackLine);
            ((DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.btnShengyin)).onBtnSelect(this.isMuteWhenReverse);
            ((SelectStateTextView) this.mRootView.findViewById(R.id.tvColor)).setTextColor(-1);
            ((SelectStateTextView) this.mRootView.findViewById(R.id.tvTrajectory)).setTextColor(-1);
            ((SelectStateTextView) this.mRootView.findViewById(R.id.tvSignal)).setTextColor(-1);
            ((DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.btnquan)).setImageResource(R.drawable.chwy_ui4_quanping_night_n);
            ((SelectStateTextView) this.mRootView.findViewById(R.id.tvThreshold)).setTextColor(-1);
            this.mRootView.setBackgroundColor(this.mContext.getColor(R.color.night_bg));
            LinearLayout linearLayout = this.frag;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(this.mContext.getColor(R.color.night_bg));
            }
            TextView textView = (TextView) this.mRootView.findViewById(R.id.textMode);
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.guan2);
            if (dayNightImageBtnDrawable != null) {
                dayNightImageBtnDrawable.setImageResource(R.drawable.chwy_ui4_guanbi_night);
            }
            DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.guan);
            if (dayNightImageBtnDrawable2 != null) {
                dayNightImageBtnDrawable2.setImageResource(R.drawable.chwy_ui4_guanbi_night);
            }
            this.mRootView.findViewById(R.id.view).setBackgroundColor(this.mContext.getColor(R.color.night_bg));
            textView.setTextColor(-1);
            this.colorCarSetView.updateNightLayout();
            this.signalView.updateNightLayout();
            this.thresholdView.updateNightLayout();
            this.trajectoriesView.updateNightLayout();
            this.rctvView.updateNightLayout();
        }
    }

    private void updateDayLayout() {
        this.mShowTrackLine = this.mContext.getBackTrackState();
        this.isMuteWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_SOUND_WHEN_REVERSING, false);
        this.isAnttenuateWhenReverse = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REVERSING_SOUND_ATTENUATION, true);
        if (this.backcarWindowType == 2) {
            ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
            if (reverseCarTrackView != null && this.rctv != null) {
                reverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
                this.rctv.setVisibility(this.mShowTrackLine ? 0 : 8);
            }
        } else {
            ReverseCarTrackView reverseCarTrackView2 = this.mReverseCarTrackView;
            if (reverseCarTrackView2 != null && this.rctv != null) {
                reverseCarTrackView2.setVisibility(this.mShowTrackLine ? 0 : 8);
                this.rctv.setVisibility(8);
            }
        }
        ViewGroup viewGroup = this.mRootView;
        if (viewGroup != null) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) viewGroup.findViewById(R.id.btnGuji);
            DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.btnShengyin);
            View viewFindViewById = this.mRootView.findViewById(R.id.tvColor);
            View viewFindViewById2 = this.mRootView.findViewById(R.id.tvTrajectory);
            View viewFindViewById3 = this.mRootView.findViewById(R.id.tvSignal);
            DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.btnquan);
            View viewFindViewById4 = this.mRootView.findViewById(R.id.tvThreshold);
            DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.guan);
            DayNightImageBtnDrawable dayNightImageBtnDrawable5 = (DayNightImageBtnDrawable) this.mRootView.findViewById(R.id.guan2);
            TextView textView = (TextView) this.mRootView.findViewById(R.id.textMode);
            View viewFindViewById5 = this.mRootView.findViewById(R.id.view);
            if (dayNightImageBtnDrawable != null) {
                dayNightImageBtnDrawable.onBtnSelect(this.mShowTrackLine);
            }
            if (dayNightImageBtnDrawable2 != null) {
                dayNightImageBtnDrawable2.onBtnSelect(this.isMuteWhenReverse);
            }
            if (viewFindViewById != null && (viewFindViewById instanceof TextView)) {
                ((TextView) viewFindViewById).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
            if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                ((TextView) viewFindViewById2).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
            if (viewFindViewById3 != null && (viewFindViewById3 instanceof TextView)) {
                ((TextView) viewFindViewById3).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
            if (dayNightImageBtnDrawable3 != null) {
                dayNightImageBtnDrawable3.setImageResource(R.drawable.chwy_ui4_quanping_day_n);
            }
            if (viewFindViewById4 != null && (viewFindViewById4 instanceof TextView)) {
                ((TextView) viewFindViewById4).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
            if (dayNightImageBtnDrawable4 != null) {
                dayNightImageBtnDrawable4.setImageResource(R.drawable.chwy_ui4_guanbi_day);
            }
            if (dayNightImageBtnDrawable5 != null) {
                dayNightImageBtnDrawable5.setImageResource(R.drawable.chwy_ui4_guanbi_day);
            }
            this.mRootView.setBackgroundColor(this.mContext.getColor(R.color.day_bg));
            LinearLayout linearLayout = this.frag;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(this.mContext.getColor(R.color.day_bg));
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setBackgroundColor(this.mContext.getColor(R.color.day_bg));
            }
            if (textView != null) {
                textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
    }

    public void closeScreen() {
        this.backcarWindowType = 1;
        this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_WINDOW_TYPE, "1");
        int i = this.mUINumber;
        if (i == 108) {
            reSetChwyUI4TracklineSize();
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.tvGui.setVisibility(8);
            this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_WINDOW_TYPE, "1");
            this.backcarWindowType = 1;
            showHideView(this.mRootView, R.id.rlLeft, true);
            showHideView(this.mRootView, R.id.rlMenu, true);
            showHideView(this.mRootView, R.id.rlIconMenu, true);
            showHideView(this.mRootView, R.id.fragment, true);
            showHideView(this.mRootView, R.id.ivOFFFull, false);
            showHideView(this.mRootView, R.id.view, false);
            return;
        }
        if (i == 126) {
            this.mRootView.findViewById(R.id.rlLeft).setVisibility(0);
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.mRootView.findViewById(R.id.rlIconMenu).setVisibility(0);
            this.mRootView.findViewById(R.id.rlMenu).setVisibility(0);
            this.tvGui.setVisibility(8);
            this.rctv.setVisibility(8);
            SurfaceView surfaceView = (SurfaceView) this.mRootView.findViewById(R.id.camera_preview);
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            layoutParams.height = 550;
            surfaceView.setLayoutParams(layoutParams);
            this.mRootView.findViewById(R.id.zxw_backcar_canbus_view).setLayoutParams(layoutParams);
            this.mRootView.findViewById(R.id.ivOFFFull).setVisibility(8);
            return;
        }
        if (i == 127) {
            this.rctv.setVisibility(8);
            this.mRootView.findViewById(R.id.rlLeft).setVisibility(0);
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.mRootView.findViewById(R.id.rlIconMenu).setVisibility(0);
            this.mRootView.findViewById(R.id.rlMenu).setVisibility(0);
            this.tvGui.setVisibility(8);
            this.mRootView.findViewById(R.id.ivOFFFull).setVisibility(8);
            SurfaceView surfaceView2 = (SurfaceView) this.mRootView.findViewById(R.id.camera_preview);
            ViewGroup.LayoutParams layoutParams2 = surfaceView2.getLayoutParams();
            layoutParams2.height = 460;
            surfaceView2.setLayoutParams(layoutParams2);
            this.mRootView.findViewById(R.id.zxw_backcar_canbus_view).setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openScreen() {
        this.backcarWindowType = 2;
        this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_WINDOW_TYPE, "2");
        int i = this.mUINumber;
        if (i == 108) {
            reSetChwyUI4TracklineSize();
            this.mReverseCarTrackView.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.tvGui.setVisibility(0);
            this.tvGui.setSelected(false);
            showHideView(this.mRootView, R.id.rlLeft, false);
            showHideView(this.mRootView, R.id.rlMenu, false);
            showHideView(this.mRootView, R.id.rlIconMenu, false);
            showHideView(this.mRootView, R.id.fragment, false);
            showHideView(this.mRootView, R.id.ivOFFFull, true);
            showHideView(this.mRootView, R.id.view, false);
            return;
        }
        if (i == 126) {
            this.mRootView.findViewById(R.id.rlLeft).setVisibility(8);
            this.mReverseCarTrackView.setVisibility(8);
            this.mRootView.findViewById(R.id.rlIconMenu).setVisibility(8);
            this.mRootView.findViewById(R.id.rlMenu).setVisibility(8);
            this.tvGui.setVisibility(0);
            this.rctv.setVisibility(this.mShowTrackLine ? 0 : 8);
            SurfaceView surfaceView = (SurfaceView) this.mRootView.findViewById(R.id.camera_preview);
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            layoutParams.height = -1;
            surfaceView.setLayoutParams(layoutParams);
            this.mRootView.findViewById(R.id.zxw_backcar_canbus_view).setLayoutParams(layoutParams);
            this.mRootView.findViewById(R.id.ivOFFFull).setVisibility(0);
            return;
        }
        if (i == 127) {
            this.rctv.setVisibility(this.mShowTrackLine ? 0 : 8);
            this.mRootView.findViewById(R.id.rlLeft).setVisibility(8);
            this.mReverseCarTrackView.setVisibility(8);
            this.mRootView.findViewById(R.id.rlIconMenu).setVisibility(8);
            this.mRootView.findViewById(R.id.rlMenu).setVisibility(8);
            this.tvGui.setVisibility(0);
            this.mRootView.findViewById(R.id.ivOFFFull).setVisibility(0);
            SurfaceView surfaceView2 = (SurfaceView) this.mRootView.findViewById(R.id.camera_preview);
            ViewGroup.LayoutParams layoutParams2 = surfaceView2.getLayoutParams();
            layoutParams2.height = -1;
            surfaceView2.setLayoutParams(layoutParams2);
            this.mRootView.findViewById(R.id.zxw_backcar_canbus_view).setLayoutParams(layoutParams2);
        }
    }

    private void showHideView(View view, int i, boolean z) {
        View viewFindViewById;
        if (view == null || (viewFindViewById = view.findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        switch (view.getId()) {
            case R.id.btnVolAdd /* 1879638174 */:
                sendMessageToServer(SocketUtils.getOnClickFormatedSockeString(SocketUtils.VIEW_BUTTON_VOL_ADD, false));
                return false;
            case R.id.btnVolSub /* 1879638175 */:
                sendMessageToServer(SocketUtils.getOnClickFormatedSockeString(SocketUtils.VIEW_BUTTON_VOL_SUB, false));
                return false;
            default:
                return false;
        }
    }

    public boolean getLKSSCarType() {
        return this.mContext.getLogoType() == 278 || this.mContext.getLogoType() == 253 || this.mContext.getLogoType() == 164 || this.mContext.getLogoType() == 165 || this.mContext.getLogoType() == 189 || this.mContext.getLogoType() == 223 || this.mContext.getLogoType() == 231 || this.mContext.getLogoType() == 246 || this.mContext.getLogoType() == 255 || this.mContext.getLogoType() == 285 || this.mContext.getLogoType() == 272;
    }

    public boolean getPikaLogoType() {
        return this.mContext.getLogoType() == 162 || this.mContext.getLogoType() == 161 || this.mContext.getLogoType() == 250 || this.mContext.getLogoType() == 220 || this.mContext.getLogoType() == 349 || this.mContext.getLogoType() == 353 || this.mContext.getLogoType() == 210 || this.mContext.getLogoType() == 211 || this.mContext.getLogoType() == 212 || this.mContext.getLogoType() == 213 || this.mContext.getLogoType() == 137 || this.mContext.getLogoType() == 138 || this.mContext.getLogoType() == 136 || this.mContext.getLogoType() == 277;
    }

    public boolean getJeepLogoType() {
        return this.mContext.getLogoType() == 282;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCameraBlack(boolean z) {
        this.mhandler.removeMessages(EVENT_REFRESH_CAMERA_BLACK);
        View viewFindViewById = this.mRootView.findViewById(R.id.vwCameraBlack);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public void startBackcarStandbyStatus() {
        boolean z = this.mIsStandyMode;
        this.mOldStandbyState = z;
        this.mOldBlackScrState = this.mIsBlackScreenMode;
        if (z) {
            SystemProperties.set("sys.hdmi_state", "1");
            enableStandyMode(false);
        }
        if (this.mIsBlackScreenMode) {
            enableBlackScreen(false);
        }
    }

    public void endBackcarStandbyStatus(boolean z) {
        if (this.mOldStandbyState) {
            SystemProperties.set("sys.hdmi_state", "0");
            enableStandyMode(true);
        }
        if (!this.mOldBlackScrState || z) {
            return;
        }
        enableBlackScreen(true);
    }

    public void openCamera(Surface surface, int i, int i2, int i3) {
        Log.i(TAG, "openCamera surface: " + surface + ", surfaceIndex: " + i + ", cameraId: " + i2 + ", CameraChannel: " + i3);
        MipiCameraUtil.getInstance().openCamera(surface, i, i2, i3);
    }

    public void closeCamera(int i, int i2) {
        Log.i(TAG, "closeCamera surfaceIndex: " + i + ", CameraChannel: " + i2);
        MipiCameraUtil.getInstance().closeCamera(i, i2);
    }

    public int getFrameCount(int i) {
        return MipiCameraUtil.getInstance().getFrameCount(i);
    }

    public int getOpenCameraStatusChanged(int i) {
        return MipiCameraUtil.getInstance().getOpenCameraStatusChanged(i);
    }

    public boolean getLT9211YimiAndWydBackCar() {
        if (!this.mContext.getLT9211Camera() || this.iBackCamType != 0) {
            return false;
        }
        int i = this.mCustomerType;
        return i == 4 || i == 61;
    }

    public void setLT8918State() {
        String str;
        if (EventApp.mLT8918Status) {
            if ((this.mContext.getLogoType() == 35 || this.mContext.getLogoType() == 33 || this.mContext.getLogoType() == 34) && this.mContext.getCarYear() == 4) {
                str = "hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=2,vbp=2,vact=480,rd_dly=536";
            } else {
                int i = this.mUINumber;
                if (i == 44 || i == 138) {
                    int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 0);
                    int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CARCOOL_TDCVS_SIGLE, 3);
                    Log.i(TAG, recordInteger2 + "=======cameraSigle=======" + recordInteger);
                    if (recordInteger == 0) {
                        SystemProperties.set("sys.lt8918.video", "28");
                        if ("hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552,video=28".equals(SystemProperties.get("zxw.app.lt8918.state.para", ""))) {
                            return;
                        }
                        CamerasSignalDetection.setLT8918State("hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552,video=28");
                        SystemProperties.set("zxw.app.lt8918.state.para", "hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552,video=28");
                        return;
                    }
                    Log.e(TAG, EventApp.bOpenPr2000New + "");
                    if (EventApp.bOpenPr2000New) {
                        if (recordInteger2 == 5) {
                            SystemProperties.set("sys.lt8918.video", "5");
                            str = "hfp=110,hs=0,hbp=1,hact=1280,vfp=5,vs=5,vbp=2,vact=720,rd_dly=564,video=5";
                        } else if (recordInteger2 == 2) {
                            SystemProperties.set("sys.lt8918.video", "2");
                            str = "hfp=88,hs=2,hbp=2,hact=1920,vfp=4,vs=5,vbp=2,vact=1080,rd_dly=552,video=2";
                        } else if (recordInteger2 == 3) {
                            SystemProperties.set("sys.lt8918.video", "3");
                            str = "hfp=88,hs=0,hbp=0,hact=1920,vfp=4,vs=5,vbp=36,vact=1080,rd_dly=552,video=3";
                        } else if (recordInteger2 == 7) {
                            SystemProperties.set("sys.lt8918.video", "7");
                            str = "hfp=20,hs=0,hbp=0,hact=960,vfp=6,vs=8,vbp=9,vact=240,rd_dly=552,video=7";
                        } else {
                            SystemProperties.set("sys.lt8918.video", "28");
                            str = "hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552,video=28";
                        }
                    } else if (recordInteger2 == 5) {
                        SystemProperties.set("sys.lt8918.video", "5");
                        str = "hfp=110,hs=40,hbp=1,hact=1280,vfp=5,vs=5,vbp=2,vact=720,rd_dly=564,video=5";
                    } else if (recordInteger2 == 2) {
                        SystemProperties.set("sys.lt8918.video", "2");
                        str = "hfp=88,hs=44,hbp=40,hact=1920,vfp=4,vs=5,vbp=2,vact=1080,rd_dly=552,video=2";
                    } else if (recordInteger2 == 3) {
                        SystemProperties.set("sys.lt8918.video", "3");
                        str = "hfp=88,hs=44,hbp=40,hact=1920,vfp=4,vs=5,vbp=36,vact=1080,rd_dly=552,video=3";
                    } else if (recordInteger2 == 7) {
                        SystemProperties.set("sys.lt8918.video", "7");
                        str = "hfp=20,hs=4,hbp=436,hact=960,vfp=6,vs=8,vbp=9,vact=240,rd_dly=552,video=7";
                    } else {
                        SystemProperties.set("sys.lt8918.video", "28");
                        str = "hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552,video=28";
                    }
                } else {
                    str = "hfp=20,hs=4,hbp=3,hact=800,vfp=6,vs=8,vbp=8,vact=480,rd_dly=552";
                }
            }
            if (Build.VERSION.SDK_INT > 33) {
                CamerasSignalDetection.setLT8918State(str);
            } else {
                if (str.equals(SystemProperties.get("zxw.app.lt8918.state.para", ""))) {
                    return;
                }
                CamerasSignalDetection.setLT8918State(str);
                SystemProperties.set("zxw.app.lt8918.state.para", str);
            }
        }
    }
}
