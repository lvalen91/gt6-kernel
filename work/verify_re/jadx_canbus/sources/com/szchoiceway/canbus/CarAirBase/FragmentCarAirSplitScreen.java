package com.szchoiceway.canbus.CarAirBase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.szchoiceway.canbus.Base.AirButtonMap;
import com.szchoiceway.canbus.Base.AirButtonTag;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCarAirSplitScreen extends FragmentCanBase implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener {
    private static final int MSG_REFRESH_COMPASS = 4167;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    public static final String TAG = "FragmentCarAirSplitScreen";
    public static final int WHAT_AIR_DATA = 4096;
    public static final int WHAT_AIR_REAR_DATA = 4103;
    public static final int WHAT_AUTO_EXIT = 4097;
    public static final int WHAT_BT_STATE = 4102;
    public static final int WHAT_CAN_DOOR_EVT = 4146;
    public static final int WHAT_CHECK_ACTIVITY = 4100;
    public static final int WHAT_HIDE_DOOR_WND = 4145;
    public static final int WHAT_LOCAL_CHANGED = 4101;
    public static final int WHAT_SEND_BTN_UP = 4098;
    public static final int WHAT_SHOW_WND = 4099;
    private AirButtonMap mAirButtonMap;
    public boolean mNightMode;
    private SVGAImageView mSvgaCarAirBlow;
    public View mCarAirView = null;
    protected SysInforModule mModel = new SysInforModule();
    public CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    public EventUtils.LongClickThread mBtnDelLongClick = null;
    protected MyHandler mHandler = null;
    public ImageView mimgCarAirAmin = null;
    public ImageView mimgCarAirBlowAmin = null;
    public AnimationDrawable mAnimCarDrawable = null;
    public AnimationDrawable mAnimAirBlowDrawable = null;
    public int iCarAirDuration = 0;
    public boolean bAccAnimStatus = true;
    public boolean bFunHeadOld = false;
    public boolean bFunLevelOld = false;
    public boolean bFunFootOld = false;
    private SVGAParser mSvgaParser = null;
    private SVGADrawable mSvgaDrawable = null;
    public View mlytHighLanderRearAir = null;
    public Map<Integer, AirButtonTag> mRefreshTypeMap = new HashMap();

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mHandler = new MyHandler(this);
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        MyHandler myHandler = this.mHandler;
        if (myHandler != null) {
            myHandler.removeCallbacksAndMessages(null);
        }
        Log.i(TAG, "onDestroy()");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
        this.mHandler.removeMessages(4168);
        this.mHandler.removeMessages(4169);
        AnimationDrawable animationDrawable = this.mAnimCarDrawable;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.mAnimCarDrawable.stop();
        }
        this.mHandler.removeMessages(4170);
        this.mHandler.sendEmptyMessageDelayed(4170, 0L);
        this.mHandler.removeMessages(4100);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
        if (this.bAccAnimStatus) {
            this.mHandler.removeMessages(4168);
            this.mHandler.sendEmptyMessageDelayed(4168, 600L);
        }
        AnimationDrawable animationDrawable = this.mAnimAirBlowDrawable;
        if (animationDrawable == null || animationDrawable.isRunning() || this.bAccAnimStatus) {
            return;
        }
        setAirWindModeAnimStart(600);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 2, 97, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        MultipleUtils.setCustomDensity(null, this.mApp);
        View viewInflate = inflater.inflate(getAirLayoutId(), (ViewGroup) null, false);
        this.mCarAirView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern();
    }

    public int getAirLayoutId() {
        return !getActivity().isInMultiWindowMode() ? R.layout.activity_air_camry_low : R.layout.layout_fragment_air_split_screen;
    }

    public void bindViewListern() {
        if (this.mCarAirView == null) {
            return;
        }
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "bindViewListern: mNightMode = " + this.mNightMode);
        this.mlytHighLanderRearAir = this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnManIcon, R.id.btnFWndDefrost, R.id.btnFanMid, R.id.btnFanDown, R.id.btnRearAir, R.id.btnAC, R.id.btnFWndMaxDefrost, R.id.btnHuafen, R.id.btnRWnd, R.id.btnAuto, R.id.btnDual, R.id.btnCarInnerLoop, R.id.btnRearLock, R.id.btnION, R.id.btnFWndWiperHeat, R.id.btnPower, R.id.btnNanoe, R.id.btnBaiDong, R.id.btnRearManIcon, R.id.btnRearFanMid, R.id.btnRearFanDown, R.id.btnExitRearAir, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub, R.id.btnRearAuto, R.id.btnRearPower, R.id.btnDownMid, R.id.btnDownUp, R.id.btnRearFWndDefrost, R.id.btnWheelHot, R.id.btnRearRearLock, R.id.btnLeftSeatBackHot, R.id.btnRightSeatBackHot, R.id.btnAQS, R.id.btnModeAdd, R.id.btnModeSub, R.id.btnRUpWnd, R.id.btnACMax, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnLeftSeatHot, R.id.btnRightSeatHot, R.id.btnRightPower, R.id.btnManIconSub, R.id.btnRightAuto, R.id.btnFanDownSub, R.id.btnFanMidSub, R.id.btnFWndDefrostSub, R.id.btnRightFanAdd, R.id.btnRightFanSub, R.id.btnSync, R.id.imgLeftSeatHot, R.id.imgRightSeatHot, R.id.btnAutoStartStop, R.id.btnAntiSlip, R.id.btnParkAssist, R.id.btnSteepSlope, R.id.btnAutoParking, R.id.btnPOff, R.id.btnLaneDeparture, R.id.btnECO, R.id.btnSportMode, R.id.btnESP, R.id.btnPCS};
        int[] iArr2 = {R.id.btnFanAdd, R.id.btnFanSub, R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub};
        for (int i = 0; i < 64; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this);
            }
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        this.mimgCarAirAmin = imageView;
        if (imageView != null && this.bYouTai) {
            this.mimgCarAirAmin.setScaleX(-1.0f);
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
        this.mimgCarAirBlowAmin = imageView2;
        if (imageView2 != null) {
            imageView2.clearAnimation();
            this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
            this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
        }
        SVGAImageView sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
        this.mSvgaCarAirBlow = sVGAImageView;
        if (sVGAImageView != null) {
            sVGAImageView.setClearsAfterStop(true);
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.lytTopAirShow);
        if (SplitScreenRatioDetector.isThreeSplit(getActivity())) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        } else if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        checkSplitScreenRatio();
    }

    private void checkSplitScreenRatio() {
        if (getActivity() == null) {
            return;
        }
        Log.i(TAG, "checkSplitScreenRatio status: " + ("当前分屏比例: " + (SplitScreenRatioDetector.getSplitScreenRatio(getActivity()) * 100.0f) + "%\n是否为3:7分屏: " + (SplitScreenRatioDetector.isThreeSevenSplit(getActivity()) ? "是" : "否")));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
        if (longClickThread != null ? longClickThread.isLongClickExecute() : false) {
            EventUtils.LongClickThread longClickThread2 = this.mBtnDelLongClick;
            if (longClickThread2 != null) {
                longClickThread2.clearLongClickState();
                return;
            }
            return;
        }
        Log.i(TAG, "v.getId()=" + Integer.toHexString(id));
        if (id == R.id.btnExitRearAir || id == R.id.btnRearAir) {
            View view2 = this.mlytHighLanderRearAir;
            if (view2 != null) {
                if (view2.getVisibility() == 8) {
                    WgtSetShowHide(R.id.btnRearAir, false);
                    WgtSetShowHide(R.id.layFrontFanShow, false);
                    WgtSetShowHide(R.id.tvFrontSeatControl, false);
                    this.mlytHighLanderRearAir.setVisibility(0);
                    return;
                }
                WgtSetShowHide(R.id.btnRearAir, true);
                WgtSetShowHide(R.id.layFrontFanShow, true);
                WgtSetShowHide(R.id.tvFrontSeatControl, true);
                this.mlytHighLanderRearAir.setVisibility(8);
                return;
            }
            return;
        }
        if (id == R.id.btnFanAdd) {
            setRotateAnimStart(R.id.btnFanAdd);
        } else if (id == R.id.btnFanSub) {
            setRotateAnimStart(R.id.btnFanSub);
        } else if (id == R.id.btnRearFanAdd) {
            setRotateAnimStart(R.id.btnRearFanAdd);
        } else if (id == R.id.btnRearFanSub) {
            setRotateAnimStart(R.id.btnRearFanSub);
        } else if (id == R.id.btnRightFanAdd) {
            setRotateAnimStart(R.id.btnRightFanAdd);
        } else if (id == R.id.btnRightFanSub) {
            setRotateAnimStart(R.id.btnRightFanSub);
        }
        btnClickEvent(getKeyByBtnId(id));
    }

    public void btnClickEvent(int key) {
        Log.i(TAG, "btnClickEvent key: " + key);
        EventUtils.sendCarAirKey(getContext(), key);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, null, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return false;
        }
        EventUtils.LongClickThread longClickThread3 = this.mBtnDelLongClick;
        if (longClickThread3 != null) {
            return longClickThread3.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        int id = v.getId();
        Log.i(TAG, "onLongClick: " + Integer.toHexString(id));
        btnClickEvent(getKeyByBtnId(id));
        return false;
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        if (getActivity() != null) {
            getActivity().registerReceiver(this.mModel, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getActivity() != null) {
            getActivity().unregisterReceiver(this.mModel);
        }
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT)) {
                FragmentCarAirSplitScreen.this.mCarAirState = (CarAirState) intent.getParcelableExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO);
                Log.i(FragmentCarAirSplitScreen.TAG, "onReceive mCarAirState: " + FragmentCarAirSplitScreen.this.mCarAirState);
                FragmentCarAirSplitScreen.this.mHandler.sendEmptyMessage(4096);
            }
        }
    }

    public static class MyHandler extends Handler {
        private WeakReference<FragmentCarAirSplitScreen> CarAirWeakReference;

        public MyHandler(FragmentCarAirSplitScreen CarAir) {
            this.CarAirWeakReference = new WeakReference<>(CarAir);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (this.CarAirWeakReference.get() != null) {
                this.CarAirWeakReference.get().handleMessage(msg);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected boolean handleMessage(Message msg) {
        int i = msg.what;
        if (i == 4096) {
            refreshAirUI();
        } else {
            switch (i) {
                case 4168:
                    AnimationDrawable animationDrawable = this.mAnimCarDrawable;
                    if (animationDrawable != null && !animationDrawable.isRunning() && this.bAccAnimStatus) {
                        this.bAccAnimStatus = false;
                        this.mAnimCarDrawable.start();
                        setAirWindModeAnimStart(this.iCarAirDuration);
                    }
                    break;
                case 4169:
                    AnimationDrawable animationDrawable2 = this.mAnimCarDrawable;
                    if (animationDrawable2 != null && animationDrawable2.isRunning()) {
                        this.mAnimCarDrawable.stop();
                    }
                    if (this.mCarAirState.bFunDirectLevel || this.mCarAirState.bFunDirectHead || this.mCarAirState.bFunDirectFoot || this.mCarAirState.bFunDirectLevel_Right || this.mCarAirState.bFunDirectHead_Right || this.mCarAirState.bFunDirectFoot_Right) {
                        ImageView imageView = this.mimgCarAirBlowAmin;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        AnimationDrawable animationDrawable3 = this.mAnimAirBlowDrawable;
                        if (animationDrawable3 != null && !animationDrawable3.isRunning()) {
                            this.mAnimAirBlowDrawable.start();
                        }
                        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
                        if (sVGAImageView != null) {
                            sVGAImageView.setVisibility(0);
                        }
                        controlAni(true);
                    } else {
                        ImageView imageView2 = this.mimgCarAirBlowAmin;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        SVGAImageView sVGAImageView2 = this.mSvgaCarAirBlow;
                        if (sVGAImageView2 != null) {
                            sVGAImageView2.setVisibility(8);
                        }
                        controlAni(false);
                    }
                    this.mHandler.removeMessages(4170);
                    this.mHandler.sendEmptyMessageDelayed(4170, 3000L);
                    break;
                case 4170:
                    AnimationDrawable animationDrawable4 = this.mAnimAirBlowDrawable;
                    if (animationDrawable4 != null && animationDrawable4.isRunning()) {
                        this.mAnimAirBlowDrawable.stop();
                    }
                    break;
            }
        }
        return true;
    }

    private void initSVGA() {
        if (this.mSvgaCarAirBlow == null || getContext() == null) {
            return;
        }
        if (this.mSvgaParser == null) {
            SVGAParser sVGAParser = new SVGAParser(getContext());
            this.mSvgaParser = sVGAParser;
            sVGAParser.decodeFromAssets("carair_blow.svga", new SVGAParser.ParseCompletion() { // from class: com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen.1
                @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                public void onComplete(SVGAVideoEntity videoItem) {
                    Log.i(FragmentCarAirSplitScreen.TAG, "onComplete: ");
                    FragmentCarAirSplitScreen.this.mSvgaDrawable = new SVGADrawable(videoItem);
                    FragmentCarAirSplitScreen.this.mSvgaCarAirBlow.setImageDrawable(FragmentCarAirSplitScreen.this.mSvgaDrawable);
                    FragmentCarAirSplitScreen.this.mSvgaCarAirBlow.startAnimation();
                }

                @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                public void onError() {
                    Log.i(FragmentCarAirSplitScreen.TAG, "onError: ");
                }
            });
        } else {
            SVGADrawable sVGADrawable = this.mSvgaDrawable;
            if (sVGADrawable != null) {
                this.mSvgaCarAirBlow.setImageDrawable(sVGADrawable);
            }
        }
    }

    private void controlAni(boolean start) {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (start) {
                initSVGA();
                this.mSvgaCarAirBlow.startAnimation();
            } else {
                sVGAImageView.stopAnimation(true);
            }
        }
    }

    public void refreshAirUI() {
        if (this.mCarAirView == null) {
            return;
        }
        Log.i(TAG, "refreshAirUI mCarAirState: " + this.mCarAirState);
        AirUISplitScreenRefresh.getInstance().OnRefreshCanAirInfo(this.mCarAirState, this);
    }

    public void displayView(int key, boolean needDisplay) {
        View viewFindViewById;
        if (this.mAirButtonMap == null) {
            this.mAirButtonMap = new AirButtonMap();
        }
        int btnIdByKey = this.mAirButtonMap.getBtnIdByKey(key);
        View view = this.mCarAirView;
        if (view == null || (viewFindViewById = view.findViewById(btnIdByKey)) == null) {
            return;
        }
        viewFindViewById.setVisibility(needDisplay ? 0 : 8);
    }

    public int getKeyByBtnId(int id) {
        if (this.mAirButtonMap == null) {
            this.mAirButtonMap = new AirButtonMap();
        }
        return this.mAirButtonMap.getKeyByBtnId(id);
    }

    public int getRefreshTypeTagByKey(int key) {
        AirButtonTag airButtonTag = this.mRefreshTypeMap.get(Integer.valueOf(key));
        if (airButtonTag != null) {
            return airButtonTag.getRefreshTypeTag();
        }
        return 0;
    }

    public View getCarAirView() {
        return this.mCarAirView;
    }

    public void setAirWindModeAnimStart(int delaytime) {
        this.mHandler.removeMessages(4169);
        this.mHandler.sendEmptyMessageDelayed(4169, delaytime);
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        View view = this.mCarAirView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void setRotateAnimStart(int id) {
        ImageButton imageButton;
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        Object drawable = imageButton.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
            animatable.start();
        }
    }

    private void setRotateAnimStop(int id) {
        ImageButton imageButton;
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        Object drawable = imageButton.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
    }

    public void setAirBtnColor(int id, boolean bBtnSelect) {
        ImageButton imageButton;
        if (this.mCarAirView == null || getContext() == null || (imageButton = (ImageButton) this.mCarAirView.findViewById(id)) == null) {
            return;
        }
        if (imageButton instanceof DayNightImageBtnDrawable) {
            ((DayNightImageBtnDrawable) imageButton).onBtnSelect(bBtnSelect);
            return;
        }
        int color = ContextCompat.getColor(getContext(), getThemeColors(bBtnSelect));
        if (this.mCustomerType == 53 && id == R.id.btnWheelHot && bBtnSelect) {
            boolean z = this.mNightMode;
            color = ContextCompat.getColor(getContext(), R.color.color_airBtn_select_orange);
        }
        setImageButtonColor(imageButton, color);
    }

    private void setImageButtonColor(ImageButton btn, int color) {
        Drawable drawable;
        if ((btn instanceof DayNightImageBtnDrawable) || (drawable = btn.getDrawable()) == null) {
            return;
        }
        btn.setImageDrawable(tintDrawable(drawable, ColorStateList.valueOf(color)));
    }

    public Drawable tintDrawable(Drawable drawable, ColorStateList colors) {
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTintList(drawableWrap, colors);
        return drawableWrap;
    }

    public int getThemeColors(boolean bSelect) {
        if (this.mCustomerType != 53) {
            if (bSelect) {
                return this.mNightMode ? R.color.color_airBtn_select_night : R.color.color_airBtn_select;
            }
            return this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal;
        }
        if (bSelect) {
            if (this.mUINumber == 137) {
                return R.color.color_airBtn_select_siyi_ui4;
            }
            boolean z = this.mNightMode;
            return R.color.color_airBtn_select_siyi;
        }
        boolean z2 = this.mNightMode;
        return R.color.color_airBtn_normal_siyi;
    }
}
