package com.szchoiceway.canbus.Base;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.szchoiceway.CarAirClickWithVoice;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.manager.SplitscreenManage;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.MediaInfoView;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BaseCan extends View implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, CanbusRecDataService.OnCanProcessCmd {
    private static final int MSG_CLEAR_SHOW_PRINTOUT_EVENT = 4171;
    private static final int MSG_REFRESH_DATA_EVENT = 4172;
    private static final int MSG_START_ANIM_CAR_EVENT = 4168;
    private static final int MSG_START_ANIM_EVENT = 4169;
    private static final int MSG_STOP_ANIM_EVENT = 4170;
    protected static final String TAG = "BaseCan";
    private static final int WHAT_AIR_DATA = 4096;
    public static final int WHAT_AUTO_EXIT = 4097;
    private static final int WHAT_BT_STATE = 4102;
    public static final int WHAT_CAN_DOOR_EVT = 4146;
    private static final int WHAT_CHECK_ACTIVITY = 4100;
    public static final int WHAT_HIDE_DOOR_WND = 4145;
    private static final int WHAT_SEND_BTN_UP = 4098;
    private static final int WHAT_SHOW_WND = 4099;
    public static boolean bFirstRecAir = true;
    public static int g_byKeyVal;
    public static int iCAN_RECE_BUTTON_FLAG;
    public static int iCanCar_button;
    public static CanApp mApp;
    public static int m_iWheelTrackData;
    public static byte[] m_stBackRadarInfoOld;
    public static byte[] m_stHeadRadarInfoOld;
    public static byte mbyDoorData;
    public static byte mbyDoorDataOld;
    public static int receive_can_key_time;
    public boolean bAccAnimStatus;
    public boolean bFirstPowerOn;
    public boolean bFunFootOld;
    public boolean bFunFootRightOld;
    public boolean bFunHeadOld;
    public boolean bFunHeadRightOld;
    public boolean bFunLevelOld;
    public boolean bFunLevelRightOld;
    public boolean bRearDoorSet;
    private int bShowPrintOut;
    public boolean bYouTai;
    public ByteBuffer bufArray;
    public byte byEngineSpeedH;
    public byte byEngineSpeedL;
    ArrayList<String> dataStrList;
    private int i;
    public int iCarAirDuration;
    public int iCarSpeed;
    public int iWheelTrackTmp;
    public int mAirSupplierID;
    public AnimationDrawable mAnimAirBlowDrawable;
    public AnimationDrawable mAnimCarDrawable;
    public int mBTConnectState;
    public Handler mBaseHandler;
    public EventUtils.LongClickThread mBtnDelLongClick;
    public CarAirClickWithVoice mCarAirClickWithVoice;
    public CarAirState mCarAirState;
    public View mCarAirView;
    public int mCarType;
    public int mCarYear;
    public boolean mChangeAirButtonOrder;
    public Configuration mConfiguration;
    private float mCurPosX;
    private float mCurPosY;
    public int mCustomerType;
    public int mHeight;
    public int mHeightPixels;
    public boolean mIsCarAirShow;
    public boolean mIsPrintOutAirShow;
    public int mLogoType;
    private View.OnTouchListener mMyTouchEvt;
    public boolean mNightMode;
    private float mPosX;
    private float mPosY;
    private View mPrintPageView;
    public Handler mProcessHandler;
    public SysProviderOpt mProvider;
    private SVGAImageView mSvgaCarAirBlow;
    private SVGADrawable mSvgaDrawable;
    private SVGAParser mSvgaParser;
    public int mSystemTitleHeight;
    public String mTopActClassName;
    private TextView mTvData;
    public int mUINumber;
    private MediaInfoView mVwMediaInfo;
    public int mWidth;
    public int mWidthPixels;
    public boolean mbChangeAirUI;
    public boolean mbTmpUnitC;
    public ImageView mimgCarAirAmin;
    public ImageView mimgCarAirBlowAmin;
    StringBuffer sbf;
    private String str;
    private String strData;
    public WindowManager wm;
    public WindowManager.LayoutParams wmCarAirParams;
    private WindowManager wmPrint;
    private WindowManager.LayoutParams wmPrintPageParams;
    public static byte[] m_stBackRadarInfo = new byte[4];
    public static byte[] m_stHeadRadarInfo = new byte[4];

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

    public boolean onLongClick(View v) {
        return false;
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onStartActivity(int iMode) {
    }

    public void processCmd(byte[] bydata) {
    }

    public int read_bit(int Data, int pos) {
        int i = 1 << pos;
        return (Data & i) == i ? 1 : 0;
    }

    public void setAccSleepStatus(int iStatus) {
    }

    public BaseCan(Context context) {
        super(context);
        this.mProvider = null;
        this.mCarType = 0;
        this.mLogoType = 0;
        this.mAirSupplierID = 0;
        this.mbTmpUnitC = true;
        this.mCarYear = 0;
        this.mUINumber = 0;
        this.bYouTai = false;
        this.bRearDoorSet = false;
        this.mChangeAirButtonOrder = false;
        this.mTopActClassName = "";
        this.mBTConnectState = 0;
        this.mCustomerType = 0;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.wmCarAirParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mCarAirView = null;
        this.mIsCarAirShow = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mSystemTitleHeight = 70;
        this.mBtnDelLongClick = null;
        this.iWheelTrackTmp = 0;
        this.bFirstPowerOn = true;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.bufArray = ByteBuffer.wrap(new byte[512]);
        this.mProcessHandler = null;
        this.mimgCarAirAmin = null;
        this.mimgCarAirBlowAmin = null;
        this.mAnimCarDrawable = null;
        this.mAnimAirBlowDrawable = null;
        this.iCarAirDuration = 0;
        this.bAccAnimStatus = true;
        this.bFunHeadOld = false;
        this.bFunLevelOld = false;
        this.bFunFootOld = false;
        this.bFunHeadRightOld = false;
        this.bFunLevelRightOld = false;
        this.bFunFootRightOld = false;
        this.mPosX = 0.0f;
        this.mPosY = 0.0f;
        this.mCurPosX = 0.0f;
        this.mCurPosY = 0.0f;
        this.mbChangeAirUI = false;
        this.mVwMediaInfo = null;
        this.mPrintPageView = null;
        this.wmPrintPageParams = new WindowManager.LayoutParams();
        this.wmPrint = null;
        this.mIsPrintOutAirShow = false;
        this.bShowPrintOut = 0;
        this.mTvData = null;
        this.sbf = new StringBuffer();
        this.dataStrList = new ArrayList<>();
        this.mSvgaParser = null;
        this.mSvgaDrawable = null;
        this.mWidthPixels = 0;
        this.mHeightPixels = 0;
        this.mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.Base.BaseCan.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                int action = event.getAction();
                if (action == 0) {
                    BaseCan.this.mPosX = event.getX();
                    BaseCan.this.mPosY = event.getY();
                    return false;
                }
                if (action != 1) {
                    if (action != 2) {
                        return false;
                    }
                    BaseCan.this.mCurPosX = event.getX();
                    BaseCan.this.mCurPosY = event.getY();
                    return false;
                }
                BaseCan.this.mCurPosX = event.getX();
                BaseCan.this.mCurPosY = event.getY();
                Log.i(BaseCan.TAG, "mCarAirView mCurPosX = " + BaseCan.this.mCurPosX + ", mCurPosY = " + BaseCan.this.mCurPosY);
                if (BaseCan.this.mCurPosY - BaseCan.this.mPosY > 0.0f && Math.abs(BaseCan.this.mCurPosY - BaseCan.this.mPosY) > 250.0f) {
                    Log.i(BaseCan.TAG, "向下滑動");
                    if (BaseCan.this.mIsCarAirShow) {
                        BaseCan.this.mBaseHandler.removeMessages(4097);
                        BaseCan.this.mBaseHandler.sendEmptyMessageDelayed(4097, 0L);
                    }
                } else if (BaseCan.this.mCurPosY - BaseCan.this.mPosY < 0.0f && Math.abs(BaseCan.this.mCurPosY - BaseCan.this.mPosY) > 250.0f) {
                    Log.i(BaseCan.TAG, "向上滑动");
                } else if (BaseCan.this.mCurPosX - BaseCan.this.mPosX > 0.0f && Math.abs(BaseCan.this.mCurPosX - BaseCan.this.mPosX) > 250.0f) {
                    Log.i(BaseCan.TAG, "向右滑动");
                } else if (BaseCan.this.mCurPosX - BaseCan.this.mPosX < 0.0f && Math.abs(BaseCan.this.mCurPosX - BaseCan.this.mPosX) > 250.0f) {
                    Log.i(BaseCan.TAG, "向左滑动");
                }
                if (BaseCan.this.mCurPosX <= 0.0f || BaseCan.this.mCurPosY <= 0.0f || BaseCan.this.mCurPosY >= 400.0f) {
                    return false;
                }
                BaseCan.this.bShowPrintOut++;
                Log.i(BaseCan.TAG, "onClick: bShowPrintOut = " + BaseCan.this.bShowPrintOut);
                if (BaseCan.this.bShowPrintOut >= 15) {
                    BaseCan.this.initCarAirPrintOutWnd();
                }
                BaseCan.this.mBaseHandler.removeMessages(BaseCan.MSG_CLEAR_SHOW_PRINTOUT_EVENT);
                BaseCan.this.mBaseHandler.sendEmptyMessageDelayed(BaseCan.MSG_CLEAR_SHOW_PRINTOUT_EVENT, 1500L);
                return false;
            }
        };
        this.mBaseHandler = new Handler() { // from class: com.szchoiceway.canbus.Base.BaseCan.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 4097) {
                    Log.i(BaseCan.TAG, "WHAT_AUTO_EXIT");
                    BaseCan.this.hideCarAirWnd();
                }
                if (i == 4102) {
                    BaseCan.this.updateCarAirWnd();
                    return;
                }
                if (i == 4099) {
                    BaseCan.this.showCarAirWnd();
                    return;
                }
                if (i == 4100) {
                    BaseCan.this.checkTopActivtyChange();
                    return;
                }
                switch (i) {
                    case 4168:
                        if (BaseCan.this.mAnimCarDrawable != null && !BaseCan.this.mAnimCarDrawable.isRunning() && BaseCan.this.bAccAnimStatus) {
                            BaseCan.this.bAccAnimStatus = false;
                            BaseCan.this.mAnimCarDrawable.start();
                            BaseCan baseCan = BaseCan.this;
                            baseCan.setAirWindModeAnimStart(baseCan.iCarAirDuration);
                            break;
                        }
                        break;
                    case 4169:
                        if (BaseCan.this.mAnimCarDrawable != null && BaseCan.this.mAnimCarDrawable.isRunning()) {
                            BaseCan.this.mAnimCarDrawable.stop();
                        }
                        if (BaseCan.this.mCarAirState.bFunDirectLevel || BaseCan.this.mCarAirState.bFunDirectHead || BaseCan.this.mCarAirState.bFunDirectFoot || BaseCan.this.mCarAirState.bFunDirectLevel_Right || BaseCan.this.mCarAirState.bFunDirectHead_Right || BaseCan.this.mCarAirState.bFunDirectFoot_Right) {
                            if (BaseCan.this.mimgCarAirBlowAmin != null) {
                                BaseCan.this.mimgCarAirBlowAmin.setVisibility(0);
                            }
                            if (BaseCan.this.mAnimAirBlowDrawable != null && !BaseCan.this.mAnimAirBlowDrawable.isRunning()) {
                                BaseCan.this.mAnimAirBlowDrawable.start();
                            }
                            if (BaseCan.this.mSvgaCarAirBlow != null) {
                                BaseCan.this.mSvgaCarAirBlow.setVisibility(0);
                            }
                            BaseCan.this.controlAni(true);
                        } else {
                            if (BaseCan.this.mimgCarAirBlowAmin != null) {
                                BaseCan.this.mimgCarAirBlowAmin.setVisibility(8);
                            }
                            if (BaseCan.this.mSvgaCarAirBlow != null) {
                                BaseCan.this.mSvgaCarAirBlow.setVisibility(8);
                            }
                            BaseCan.this.controlAni(false);
                        }
                        removeMessages(4170);
                        sendEmptyMessageDelayed(4170, 3000L);
                        break;
                    case 4170:
                        if (BaseCan.this.mAnimAirBlowDrawable != null && BaseCan.this.mAnimAirBlowDrawable.isRunning()) {
                            BaseCan.this.mAnimAirBlowDrawable.stop();
                            break;
                        }
                        break;
                    case BaseCan.MSG_CLEAR_SHOW_PRINTOUT_EVENT /* 4171 */:
                        BaseCan.this.bShowPrintOut = 0;
                        break;
                    case BaseCan.MSG_REFRESH_DATA_EVENT /* 4172 */:
                        if (BaseCan.this.sbf != null && BaseCan.this.sbf.length() > 0) {
                            BaseCan.this.sbf.delete(0, BaseCan.this.sbf.length() - 1);
                        }
                        for (int i2 = 0; i2 < BaseCan.this.dataStrList.size(); i2++) {
                            BaseCan.this.sbf.append(BaseCan.this.dataStrList.get(i2));
                            BaseCan.this.sbf.append("\n");
                        }
                        if (BaseCan.this.mTvData != null) {
                            BaseCan.this.mTvData.setText(BaseCan.this.sbf.toString());
                        }
                        break;
                }
            }
        };
        this.i = 0;
        this.str = "";
        this.strData = "";
        CanApp canApp = (CanApp) this.mContext.getApplicationContext();
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mbTmpUnitC = this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", this.mbTmpUnitC);
        this.mLogoType = mApp.getLogoType();
        this.mCarYear = mApp.getCarYear();
        this.mUINumber = mApp.getmUINumber();
        this.mCustomerType = mApp.getmCustomerType();
        this.bYouTai = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", false);
        this.bRearDoorSet = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_DOOR_TIP_SET, false);
        this.mChangeAirButtonOrder = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_BUTTON_ORDER_KEY, this.mChangeAirButtonOrder);
        this.mCarAirClickWithVoice = new CarAirClickWithVoice(this.mContext);
        this.mConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
        this.mbChangeAirUI = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_CHANGE_AIR_UI_KEY, this.mbChangeAirUI);
        CanbusRecDataService.setOnCanProcessCmd(this);
        Log.i(TAG, "***BaseCan****");
    }

    public void onDestroy() {
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.unregisterReceiver();
        }
        MediaInfoView mediaInfoView = this.mVwMediaInfo;
        if (mediaInfoView != null) {
            mediaInfoView.stopMediaInfo();
        }
        Log.i(TAG, "onDestroy");
    }

    @Override // android.view.View, com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
    }

    public View setCarAirWnd(int resource) {
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "setCarAirWnd: mNightMode = " + this.mNightMode);
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidthPixels = displayMetrics.widthPixels;
        this.mHeightPixels = displayMetrics.heightPixels;
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        Log.i(TAG, "mSystemTitleHeight = " + this.mSystemTitleHeight);
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarAirParams.type = 2038;
        this.wmCarAirParams.format = 1;
        this.wmCarAirParams.flags = EventUtils.CARTYPE_MASERATI_LEVANTE;
        this.wmCarAirParams.gravity = 51;
        this.wmCarAirParams.x = 0;
        this.wmCarAirParams.width = this.mWidth;
        this.wmCarAirParams.height = this.mHeight;
        this.wmCarAirParams.y = this.mSystemTitleHeight;
        this.wmCarAirParams.windowAnimations = R.style.sec_down;
        View viewInflate = View.inflate(this.mContext, resource, null);
        this.mCarAirView = viewInflate;
        viewInflate.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(new View.OnKeyListener() { // from class: com.szchoiceway.canbus.Base.BaseCan.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode != 4) {
                    return true;
                }
                BaseCan.this.mBaseHandler.sendEmptyMessage(4097);
                return true;
            }
        });
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
        CarAirClickWithVoice carAirClickWithVoice = this.mCarAirClickWithVoice;
        if (carAirClickWithVoice != null) {
            carAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        initView();
        return this.mCarAirView;
    }

    private void initCarAirSplitScreenView() {
        this.mCarAirView = View.inflate(this.mContext, getAirSplitScreenLayoutId(), null);
    }

    public int getAirSplitScreenLayoutId() {
        boolean inMultiWindowMode = Build.VERSION.SDK_INT >= 29 ? SplitscreenManage.getInstance(this.mContext).getInMultiWindowMode() : false;
        Log.i(TAG, "showCarAirWnd mInMultiWindowMode: " + inMultiWindowMode);
        return !inMultiWindowMode ? R.layout.activity_air_camry_low : R.layout.layout_fragment_air_split_screen;
    }

    private void initView() {
        Log.i(TAG, "initView");
        View view = this.mCarAirView;
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.vwTouchHook);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setOnTouchListener(this);
        }
        ImageView imageView = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        this.mimgCarAirAmin = imageView;
        if (imageView != null) {
            if (this.bYouTai) {
                imageView.setScaleX(-1.0f);
            }
            this.mimgCarAirAmin.clearAnimation();
        }
        ImageView imageView2 = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
        this.mimgCarAirBlowAmin = imageView2;
        if (imageView2 != null) {
            imageView2.clearAnimation();
            this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
            this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
        }
        MediaInfoView mediaInfoView = (MediaInfoView) this.mCarAirView.findViewById(R.id.vwMediaInfo);
        this.mVwMediaInfo = mediaInfoView;
        if (mediaInfoView != null) {
            mediaInfoView.startMediaInfo(mApp);
        }
        SVGAImageView sVGAImageView = (SVGAImageView) this.mCarAirView.findViewById(R.id.Svga_CarAirBlow);
        this.mSvgaCarAirBlow = sVGAImageView;
        if (sVGAImageView != null) {
            sVGAImageView.setClearsAfterStop(true);
        }
    }

    public boolean onTouch(View v, MotionEvent event) {
        Log.i(TAG, "vwTouchHook onTouch");
        if (v.getId() == R.id.vwTouchHook) {
            Log.i(TAG, "vwTouchHook onTouch");
            if (this.mCustomerType == 53) {
                setAirDelayTimeOut();
            } else {
                this.mBaseHandler.removeMessages(4097);
                this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
            }
            return false;
        }
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, this, this);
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

    public void onClick(View v) {
        Log.i(TAG, "v.getId()=" + v.getId());
    }

    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false) && "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT".equals(action) && (iExtraData == 3 || iExtraData == 2 || iExtraData == 6)) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, byte[] iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendMessage(int iMessage, boolean bDelay, long iDelayTime) {
        if (bDelay) {
            this.mBaseHandler.sendEmptyMessageDelayed(iMessage, iDelayTime);
        } else {
            this.mBaseHandler.sendEmptyMessage(iMessage);
        }
    }

    public void showCarAirWnd() {
        View view;
        if (!this.mIsCarAirShow) {
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 1);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
            ComponentName componentName = null;
            if (runningTasks != null && runningTasks.size() > 0) {
                componentName = runningTasks.get(0).topActivity;
            }
            if (componentName != null) {
                this.mTopActClassName = componentName.getClassName();
            } else {
                this.mTopActClassName = "";
            }
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.addView(view, this.wmCarAirParams);
            }
            this.mIsCarAirShow = true;
            if (this.bAccAnimStatus) {
                this.mBaseHandler.sendEmptyMessageDelayed(4168, 600L);
            }
            AnimationDrawable animationDrawable = this.mAnimAirBlowDrawable;
            if (animationDrawable != null && !animationDrawable.isRunning() && !this.bAccAnimStatus) {
                setAirWindModeAnimStart(600);
            }
        }
        if (this.mCustomerType == 53) {
            setAirDelayTimeOut();
        } else {
            this.mBaseHandler.removeMessages(4097);
            this.mBaseHandler.sendEmptyMessageDelayed(4097, 10000L);
        }
    }

    public void updateCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            WindowManager windowManager = this.wm;
            if (windowManager == null || (view = this.mCarAirView) == null) {
                return;
            }
            windowManager.updateViewLayout(view, this.wmCarAirParams);
        }
    }

    public void hideCarAirWnd() {
        View view;
        if (this.mIsCarAirShow) {
            this.mBaseHandler.removeMessages(4168);
            this.mBaseHandler.removeMessages(4169);
            AnimationDrawable animationDrawable = this.mAnimCarDrawable;
            if (animationDrawable != null && animationDrawable.isRunning()) {
                this.mAnimCarDrawable.stop();
            }
            this.mBaseHandler.removeMessages(4170);
            this.mBaseHandler.sendEmptyMessageDelayed(4170, 0L);
            this.mBaseHandler.removeMessages(4100);
            this.mBaseHandler.removeMessages(4097);
            WindowManager windowManager = this.wm;
            if (windowManager != null && (view = this.mCarAirView) != null) {
                windowManager.removeView(view);
            }
            this.mIsCarAirShow = false;
            EventUtils.sendShowCarAirWndBroadcast(this.mContext, 0);
        }
    }

    public void checkTopActivtyChange() {
        int i;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningTasks(1);
        String className = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
        if (!this.mTopActClassName.equals(className)) {
            if (className.startsWith("com.szchoiceway") || className.startsWith("com.choiceway")) {
                this.mTopActClassName = className;
            } else {
                hideCarAirWnd();
            }
        }
        if (className != null && (i = this.mCarType) != 1 && i != 2 && className.startsWith("com.android.atslcarconsole.MainActivity")) {
            hideCarAirWnd();
        }
        this.mBaseHandler.sendEmptyMessageDelayed(4100, 400L);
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

    public void SendAck() {
        byte[] bArr = {-1};
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = {13, 8, 0};
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, 1);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public int getSecFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i2;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            int i6 = (position / 60000) % 60;
            return i5;
        }
        return (position / 1000) % 60;
    }

    public int getMinFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            int i4 = (position / 3600000) % 24;
            return i3;
        }
        if (i / 1000 > 0) {
            int i5 = (position / 1000) % 60;
            return (position / 60000) % 60;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

    public int getHourFromPosition(int position) {
        int i = position / 60;
        if ((i / 60) / 1000 > 0) {
            int i2 = (position / 1000) % 60;
            int i3 = (position / 60000) % 60;
            return (position / 3600000) % 24;
        }
        if (i / 1000 > 0) {
            int i4 = (position / 1000) % 60;
            int i5 = (position / 60000) % 60;
            return 0;
        }
        int i6 = (position / 1000) % 60;
        return 0;
    }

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
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr2);
            Log.e(TAG, "sendCanbusData：" + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void SendAirCmdToCanbus(byte[] czData) {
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
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
            mApp.getEvtService().sendCanbusData(bArr2);
            mApp.setOutputData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setAirWindModeAnimStart(int delaytime) {
        this.mBaseHandler.removeMessages(4169);
        this.mBaseHandler.sendEmptyMessageDelayed(4169, delaytime);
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
        View view = this.mCarAirView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(id)) == null) {
            return;
        }
        if (imageButton instanceof DayNightImageBtnDrawable) {
            ((DayNightImageBtnDrawable) imageButton).onBtnSelect(bBtnSelect);
            return;
        }
        int color = ContextCompat.getColor(this.mContext, getThemeColors(bBtnSelect));
        if (this.mCustomerType == 53 && id == R.id.btnWheelHot && bBtnSelect) {
            boolean z = this.mNightMode;
            color = ContextCompat.getColor(this.mContext, R.color.color_airBtn_select_orange);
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

    private void initSVGA() {
        SVGAImageView sVGAImageView = this.mSvgaCarAirBlow;
        if (sVGAImageView != null) {
            if (this.mSvgaParser == null) {
                SVGAParser sVGAParser = new SVGAParser(this.mContext);
                this.mSvgaParser = sVGAParser;
                sVGAParser.decodeFromAssets("carair_blow.svga", new SVGAParser.ParseCompletion() { // from class: com.szchoiceway.canbus.Base.BaseCan.4
                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onComplete(SVGAVideoEntity videoItem) {
                        Log.i(BaseCan.TAG, "onComplete: ");
                        BaseCan.this.mSvgaDrawable = new SVGADrawable(videoItem);
                        BaseCan.this.mSvgaCarAirBlow.setImageDrawable(BaseCan.this.mSvgaDrawable);
                        BaseCan.this.mSvgaCarAirBlow.startAnimation();
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.ParseCompletion
                    public void onError() {
                        Log.i(BaseCan.TAG, "onError: ");
                    }
                });
            } else {
                SVGADrawable sVGADrawable = this.mSvgaDrawable;
                if (sVGADrawable != null) {
                    sVGAImageView.setImageDrawable(sVGADrawable);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void controlAni(boolean start) {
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

    public void initCarAirPrintOutWnd() {
        View view;
        WindowManager windowManager;
        this.wmPrint = (WindowManager) this.mContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wmPrint.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        if (this.mPrintPageView == null) {
            this.mPrintPageView = View.inflate(this.mContext, R.layout.activity_car_air_print_out, null);
        }
        this.wmPrintPageParams.type = 2021;
        this.wmPrintPageParams.format = 1;
        this.wmPrintPageParams.flags = 1288;
        this.wmPrintPageParams.gravity = 51;
        this.wmPrintPageParams.x = 0;
        this.wmPrintPageParams.y = this.mSystemTitleHeight;
        this.wmPrintPageParams.width = displayMetrics.widthPixels;
        this.wmPrintPageParams.height = this.mContext.getResources().getDimensionPixelSize(R.dimen.img_carair_amin_height) - 150;
        Log.i(TAG, "initCarAirPrintOut: wmPrintPageParams.height = " + this.wmPrintPageParams.height);
        if (!this.mIsPrintOutAirShow && (view = this.mPrintPageView) != null && (windowManager = this.wmPrint) != null) {
            windowManager.addView(view, this.wmPrintPageParams);
            this.mIsPrintOutAirShow = true;
        }
        View viewFindViewById = this.mPrintPageView.findViewById(R.id.btnExitPrint);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.Base.BaseCan.5
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    BaseCan.this.hideCarAirPrintOutWnd();
                }
            });
        }
        View view2 = this.mPrintPageView;
        if (view2 != null) {
            this.mTvData = (TextView) view2.findViewById(R.id.tvData);
        }
    }

    public void hideCarAirPrintOutWnd() {
        View view;
        WindowManager windowManager;
        if (!this.mIsPrintOutAirShow || (view = this.mPrintPageView) == null || (windowManager = this.wmPrint) == null) {
            return;
        }
        windowManager.removeView(view);
        this.mIsPrintOutAirShow = false;
    }

    public void printOutAirData(byte[] bybuf) {
        if (bybuf == null || !this.mIsPrintOutAirShow) {
            return;
        }
        Log.i(TAG, "printOutAirData  ==== " + EventUtils.bytesToHexString(bybuf));
        int size = this.dataStrList.size();
        this.i = size;
        if (size > 12) {
            this.dataStrList.remove(0);
        }
        this.strData = EventUtils.bytesToHexStringN(bybuf);
        if (TextUtils.isEmpty(this.str) || this.strData.contains(this.str)) {
            this.dataStrList.add(getCurTime() + this.strData);
        }
        this.mBaseHandler.sendEmptyMessage(MSG_REFRESH_DATA_EVENT);
    }

    public String getCurTime() {
        return "[" + new SimpleDateFormat("HH:mm:ss:SSS").format(new Date(System.currentTimeMillis())) + "]";
    }

    public void setAirDelayTimeOut() {
        this.mBaseHandler.removeMessages(4097);
        int delayTimeOut = getDelayTimeOut();
        Log.i(TAG, "setAirDelayTimeOut iDelayTime: " + delayTimeOut);
        if (delayTimeOut != 0) {
            this.mBaseHandler.sendEmptyMessageDelayed(4097, delayTimeOut);
        }
    }

    public int getDelayTimeOut() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CLIMATE_TIME_OUT_KEY, 1);
        if (recordInteger == 1) {
            return 10000;
        }
        if (recordInteger == 2) {
            return 15000;
        }
        if (recordInteger == 3) {
            return 20000;
        }
        return recordInteger == 4 ? 30000 : 0;
    }
}
