package com.szchoiceway.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BackcarView extends BaseUIView implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
    public static final int EVENT_CHANGE_360 = 509;
    private static final int EVENT_REFRESH_RADAR_STATE = 5099;
    public static final int REFRESH_360INFO = 508;
    public static final int REFRESH_HIWORLD_QIJUN19_360_SWITCH_INFO = 602;
    public static final int REFRESH_SIMPLE_360_SWITCH_INFO = 601;
    public static final int REFRESH_XFY_TULE_360INFO = 600;
    private static final String TAG = "BackcarView";
    public byte[] CameraDataInfo;
    private boolean bRadarStatus;
    private boolean bRegister;
    private int iBenzMLCamera;
    private int iCS95AvmStatus;
    int[] infiTipImg;
    int infiTipNum;
    private View mBackcarView;
    private int mCS75NotifyRemain;
    private int mCS75TrackMoe;
    private CheckBox mChkAUXView;
    private CheckBox mChkAdd;
    private CheckBox mChkAddRight;
    private CheckBox mChkCS75TrackMode;
    private CheckBox mChkCarGoView;
    private CheckBox mChkExit;
    private CheckBox mChkFrontAUXView;
    private CheckBox mChkFrontAddRight;
    private CheckBox mChkFrontCarGoView;
    private CheckBox mChkFrontLeftRightView;
    private CheckBox mChkFrontView;
    private CheckBox mChkFrontViewAndAllView;
    private CheckBox mChkLeft;
    private CheckBox mChkLeftRightTurnView;
    private CheckBox mChkLeftRightView;
    private CheckBox mChkRearBottomView;
    private CheckBox mChkRearLeftRightView;
    private CheckBox mChkRearView;
    private CheckBox mChkRearViewAndAllView;
    private CheckBox mChkRight;
    private CheckBox mChkSub;
    private CheckBox mChkWheelTurn;
    Button mIBtnEnd;
    CheckBox mIBtnMangqu;
    Button mIBtnParkingGuide;
    CheckBox mIBtnParkingH;
    CheckBox mIBtnParkingMode;
    Button mIBtnRet;
    Button mIBtnStart;
    Button mIBtnSwitch;
    Button mIBtnTip;
    Button mIBtnXia;
    private int mIX45set1;
    private int mIX45set2;
    private ImageView mImgBlueLeft1;
    private ImageView mImgBlueLeft2;
    private ImageView mImgBlueRight1;
    private ImageView mImgBlueRight2;
    private ImageView mImgCheLeft;
    private ImageView mImgCheRight;
    private ImageView mImgLineLeft1;
    private ImageView mImgLineLeft2;
    private ImageView mImgLineRight1;
    private ImageView mImgLineRight2;
    private ImageView mImgTip1;
    private ImageView mImgTip2;
    private ImageView mImgWarn;
    private boolean mInCarGo;
    private boolean mInFrontViewF150;
    private boolean mInRearViewF150;
    ImageView mInfiTip;
    private LinearLayout mLiBoche1;
    private LinearLayout mLiBoche2;
    private LinearLayout mLiBoche3;
    private LinearLayout mLiBoche4;
    private LinearLayout mLiFront;
    private LinearLayout mLiFrontAdd;
    private LinearLayout mLiFrontFull;
    private LinearLayout mLiFrontView;
    private LinearLayout mLiRear;
    private LinearLayout mLiRearAdd;
    private LinearLayout mLiRearFull;
    private LinearLayout mLiRearView;
    private LinearLayout mLiTipPage1;
    private ReceModule mModule;
    private boolean mNightMode;
    LinearLayout mR1;
    RelativeLayout mR2;
    LinearLayout mR3;
    RelativeLayout mR4;
    private ImageView mRadarLeft;
    private ImageView mRadarRight;
    CheckBox mRadarSwitch;
    private RelativeLayout mRe360Set;
    private RelativeLayout mReBoche1;
    private RelativeLayout mReBoche2;
    private RelativeLayout mReBoche3;
    private RelativeLayout mReF150;
    private RelativeLayout mReIX45_awm;
    private RelativeLayout mReWarn;
    private ImageView mTvAngle;
    private TextView mTvBoche1;
    private TextView mTvBoche2;
    private TextView mTvBoche3;
    private TextView mTvBoche4;
    private TextView mTvTip1;
    private TextView mTvTip2;
    private TextView mTvTip3;
    private TextView mTvWarn;
    private ImageButton m_btnRadarOff_daqie;
    private Handler mhandler;

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public BackcarView(Context context) {
        this(context, null, 0, 0);
    }

    public BackcarView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public BackcarView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public BackcarView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mTvAngle = null;
        this.mRadarSwitch = null;
        this.mR1 = null;
        this.mR2 = null;
        this.mR3 = null;
        this.mR4 = null;
        this.mInfiTip = null;
        this.mIBtnSwitch = null;
        this.mIBtnParkingGuide = null;
        this.mIBtnStart = null;
        this.mIBtnEnd = null;
        this.mIBtnTip = null;
        this.mIBtnRet = null;
        this.mIBtnXia = null;
        this.mIBtnMangqu = null;
        this.mIBtnParkingMode = null;
        this.mIBtnParkingH = null;
        this.infiTipImg = new int[]{R.drawable.infi1, R.drawable.infi2, R.drawable.infi3, R.drawable.infi4};
        this.infiTipNum = 0;
        this.CameraDataInfo = new byte[5];
        this.mIX45set1 = 0;
        this.mIX45set2 = 0;
        this.bRadarStatus = false;
        this.mReF150 = null;
        this.mLiRearView = null;
        this.mChkAddRight = null;
        this.mLiRearAdd = null;
        this.mChkRearViewAndAllView = null;
        this.mChkRearView = null;
        this.mChkRearLeftRightView = null;
        this.mChkCarGoView = null;
        this.mChkAUXView = null;
        this.mChkLeftRightView = null;
        this.mLiFrontView = null;
        this.mChkFrontAddRight = null;
        this.mLiFrontAdd = null;
        this.mChkFrontViewAndAllView = null;
        this.mChkFrontView = null;
        this.mChkFrontLeftRightView = null;
        this.mChkFrontCarGoView = null;
        this.mChkFrontAUXView = null;
        this.mChkExit = null;
        this.mChkAdd = null;
        this.mChkSub = null;
        this.mChkLeftRightTurnView = null;
        this.mChkRearBottomView = null;
        this.mChkLeft = null;
        this.mChkRight = null;
        this.mChkWheelTurn = null;
        this.iCS95AvmStatus = 0;
        this.mLiTipPage1 = null;
        this.mLiBoche1 = null;
        this.mLiBoche2 = null;
        this.mLiBoche3 = null;
        this.mLiBoche4 = null;
        this.mReBoche1 = null;
        this.mReBoche2 = null;
        this.mReBoche3 = null;
        this.mReWarn = null;
        this.mTvTip1 = null;
        this.mTvTip2 = null;
        this.mTvTip3 = null;
        this.mTvWarn = null;
        this.mImgTip1 = null;
        this.mImgTip2 = null;
        this.mImgWarn = null;
        this.mImgBlueLeft1 = null;
        this.mImgBlueLeft2 = null;
        this.mImgBlueRight1 = null;
        this.mImgBlueRight2 = null;
        this.mImgLineLeft1 = null;
        this.mImgLineLeft2 = null;
        this.mImgLineRight1 = null;
        this.mImgLineRight2 = null;
        this.mImgCheLeft = null;
        this.mRadarLeft = null;
        this.mImgCheRight = null;
        this.mRadarRight = null;
        this.mTvBoche1 = null;
        this.mTvBoche2 = null;
        this.mTvBoche3 = null;
        this.mTvBoche4 = null;
        this.mChkCS75TrackMode = null;
        this.mCS75TrackMoe = 1;
        this.mCS75NotifyRemain = 0;
        this.mInRearViewF150 = false;
        this.mInFrontViewF150 = false;
        this.mInCarGo = false;
        this.iBenzMLCamera = 0;
        this.m_btnRadarOff_daqie = null;
        this.mModule = new ReceModule();
        this.bRegister = false;
        this.mhandler = new Handler() { // from class: com.szchoiceway.view.BackcarView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 508) {
                    BackcarView.this.refreshInfi360Info((byte[]) msg.obj);
                    return;
                }
                if (i == 509) {
                    BackcarView backcarView = BackcarView.this;
                    backcarView.sendTouchPosBroadcast(backcarView.mX, BackcarView.this.mY, BackcarView.this.mScreenWidth, BackcarView.this.mScreenHeight, 2);
                    BackcarView.this.mhandler.sendEmptyMessageDelayed(509, 500L);
                    return;
                }
                if (i != BackcarView.EVENT_REFRESH_RADAR_STATE) {
                    switch (i) {
                        case 600:
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr != null) {
                                BackcarView.this.refreshXFYTule360(bArr);
                                break;
                            }
                            break;
                        case 601:
                            byte[] bArr2 = (byte[]) msg.obj;
                            if (bArr2 != null) {
                                BackcarView.this.refreshF150Car360(bArr2);
                                break;
                            }
                            break;
                        case BackcarView.REFRESH_HIWORLD_QIJUN19_360_SWITCH_INFO /* 602 */:
                            byte[] bArr3 = (byte[]) msg.obj;
                            if (bArr3 != null) {
                                BackcarView.this.refreshHiworldQijun19Car360(bArr3);
                                break;
                            }
                            break;
                    }
                    return;
                }
                Boolean bool = (Boolean) msg.obj;
                if (BackcarView.this.mRadarSwitch != null) {
                    BackcarView.this.mRadarSwitch.setChecked(bool.booleanValue());
                }
                if (BackcarView.this.m_btnRadarOff_daqie == null || !(BackcarView.this.m_btnRadarOff_daqie instanceof DayNightImageButton)) {
                    return;
                }
                ((DayNightImageButton) BackcarView.this.m_btnRadarOff_daqie).onBtnSelect(bool.booleanValue());
            }
        };
        init(context);
    }

    @Override // com.szchoiceway.view.BaseUIView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.d(TAG, "onAttachedToWindow");
        super.onAttachedToWindow();
    }

    @Override // com.szchoiceway.view.BaseUIView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d(TAG, "onDetachedFromWindow");
    }

    protected void init(Context context) {
        Log.i(TAG, "init: ");
        registerReceiver(this.mContext, this.mModule);
        if (this.mLogoType == 32 || this.mCarType == 31 || this.mLogoType == 40 || this.mLogoType == 35 || this.mLogoType == 33 || this.mLogoType == 36 || this.mLogoType == 37) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_q50l, this);
        } else if (this.mCarType == 251) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_path_finder_oudi, this);
        } else if ((this.mAirSupplierID == 12 || this.mAirSupplierID == 1 || this.mAirSupplierID == 18) && (this.mLogoType == 203 || this.mLogoType == 204)) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_ix45, this);
        } else if (this.mAirSupplierID == 17 && (this.mLogoType == 190 || this.mLogoType == 191)) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_benz_ml, this);
        } else if ((this.mAirSupplierID == 1 || this.mAirSupplierID == 2 || this.mAirSupplierID == 18) && ((this.mLogoType == 335 || this.mLogoType == 332) && this.mCarYear == 1)) {
            Log.i(TAG, "init CARTYPE_CS95: ");
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_cs95, this);
        } else if (!isFord() && this.mCustomerType == 53) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_usb, this);
        } else {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view, this);
        }
        bindViewListenr();
    }

    private void bindViewListenr() {
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.mBackcarView;
        if (view == null) {
            return;
        }
        View viewFindViewById3 = view.findViewById(R.id.viewTouch);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnTouchListener(this);
        }
        if ((this.mCarType == 9 || this.mCarType == 56 || this.mCarType == 86 || this.mCarType == 87 || this.mCarType == 323 || this.mCarType == 337 || this.mCarType == 325 || this.mCarType == 326) && (viewFindViewById = this.mBackcarView.findViewById(R.id.ViewSwitchMode)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.mLogoType == 32 || this.mCarType == 31 || this.mLogoType == 40) {
            if (this.mLogoType == 35 || this.mLogoType == 33 || this.mLogoType == 34 || this.mLogoType == 36 || this.mLogoType == 37 || (this.mLogoType == 40 && this.mCarYear == 0)) {
                if (this.mLogoType == 35 || this.mLogoType == 33 || this.mLogoType == 36 || this.mLogoType == 37 || this.mLogoType == 40) {
                    ImageView imageView = (ImageView) this.mBackcarView.findViewById(R.id.infiTip);
                    this.mInfiTip = imageView;
                    if (imageView != null) {
                        imageView.setImageResource(this.infiTipImg[0]);
                    }
                    this.mR1 = (LinearLayout) this.mBackcarView.findViewById(R.id.r1);
                    this.mR2 = (RelativeLayout) this.mBackcarView.findViewById(R.id.r2);
                    this.mR3 = (LinearLayout) this.mBackcarView.findViewById(R.id.r3);
                    this.mR4 = (RelativeLayout) this.mBackcarView.findViewById(R.id.r4);
                    this.mIBtnSwitch = (Button) this.mBackcarView.findViewById(R.id.ibtn_swith);
                    this.mIBtnParkingGuide = (Button) this.mBackcarView.findViewById(R.id.ibtn_parking_guide);
                    this.mIBtnStart = (Button) this.mBackcarView.findViewById(R.id.ibtn_start);
                    this.mIBtnEnd = (Button) this.mBackcarView.findViewById(R.id.ibtn_end);
                    this.mIBtnTip = (Button) this.mBackcarView.findViewById(R.id.ibtn_tip);
                    this.mIBtnRet = (Button) this.mBackcarView.findViewById(R.id.ibtn_zaiyindao);
                    this.mIBtnXia = (Button) this.mBackcarView.findViewById(R.id.ibtn_xiaxiao);
                    this.mIBtnMangqu = (CheckBox) this.mBackcarView.findViewById(R.id.ibtn_mangqu);
                    this.mIBtnParkingMode = (CheckBox) this.mBackcarView.findViewById(R.id.ibtn_parking_mode);
                    this.mIBtnParkingH = (CheckBox) this.mBackcarView.findViewById(R.id.ibtn_parkingH);
                    RelativeLayout relativeLayout = this.mR2;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(0);
                    }
                } else if (this.mAirSupplierID == 0 && (this.mLogoType == 33 || this.mLogoType == 36)) {
                    CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.radar_switch);
                    this.mRadarSwitch = checkBox;
                    if (checkBox != null) {
                        checkBox.setVisibility(0);
                    }
                }
            } else {
                this.mTvAngle = (ImageView) this.mBackcarView.findViewById(R.id.tvAngle);
                Button button = (Button) this.mBackcarView.findViewById(R.id.btnAngle);
                Button button2 = (Button) this.mBackcarView.findViewById(R.id.btnCamOff);
                Button button3 = (Button) this.mBackcarView.findViewById(R.id.btnMod);
                ImageView imageView2 = this.mTvAngle;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                if (button != null) {
                    button.setVisibility(0);
                }
                if (button2 != null) {
                    button2.setVisibility(0);
                }
                Log.i(TAG, "bindViewListenr: btnMod = " + button3);
                if (this.mLogoType == 31 && button3 != null) {
                    button3.setVisibility(0);
                }
            }
        } else if ((this.mCarType == 276 || this.mCarType == 41 || this.mCarType == 265 || this.mCarType == 271) && this.mAirSupplierID == 18) {
            View viewFindViewById4 = this.mBackcarView.findViewById(R.id.btn360Camera);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(this);
                viewFindViewById4.setVisibility(0);
            }
        } else if ((this.mAirSupplierID == 12 || this.mAirSupplierID == 1 || this.mAirSupplierID == 18) && (this.mLogoType == 203 || this.mLogoType == 204)) {
            LinearLayout linearLayout = (LinearLayout) this.mBackcarView.findViewById(R.id.liRearFull);
            this.mLiRearFull = linearLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = (LinearLayout) this.mBackcarView.findViewById(R.id.liRear);
            this.mLiRear = linearLayout2;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = (LinearLayout) this.mBackcarView.findViewById(R.id.liFrontFull);
            this.mLiFrontFull = linearLayout3;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = (LinearLayout) this.mBackcarView.findViewById(R.id.liFront);
            this.mLiFront = linearLayout4;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) this.mBackcarView.findViewById(R.id.re360Set);
            this.mRe360Set = relativeLayout2;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            int[] iArr = {R.id.BtnRear360, R.id.BtnRearView, R.id.BtnRearLeftView, R.id.BtnRearRightView, R.id.BtnRear360Set, R.id.BtnRear360_small, R.id.BtnRearView_small, R.id.BtnRearLeftView_small, R.id.BtnRearRightView_small, R.id.BtnRear360Set_small, R.id.BtnFront360, R.id.BtnFrontView, R.id.BtnFrontLeftView, R.id.BtnFrontRightView, R.id.BtnFront360Set, R.id.BtnFront360_small, R.id.BtnFrontView_small, R.id.BtnFrontLeftView_small, R.id.BtnFrontRightView_small, R.id.BtnFront360Set_small, R.id.BtnPrev_ZhongkongSet0_ix45, R.id.BtnNext_ZhongkongSet0_ix45, R.id.BtnPrev_ZhongkongSet1_ix45, R.id.BtnNext_ZhongkongSet1_ix45, R.id.BtnPrev_ZhongkongSet2_ix45, R.id.BtnNext_ZhongkongSet2_ix45, R.id.BtnPrev_ZhongkongSet3_ix45, R.id.BtnNext_ZhongkongSet3_ix45, R.id.btnExit_set_ix45};
            int i = 0;
            for (int i2 = 29; i < i2; i2 = 29) {
                View viewFindViewById5 = this.mBackcarView.findViewById(iArr[i]);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setOnClickListener(this);
                }
                i++;
            }
            byte[] bArr = {-112, 1, 80};
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                bArr[2] = 107;
            }
            SendCmdLstToCanbus(bArr);
        } else if (this.mAirSupplierID == 17 && (this.mCarType == 190 || this.mCarType == 191)) {
            int[] iArr2 = {R.id.btnPrev_BenzML, R.id.btnNext_BenzML, R.id.chkRearView_BenzML, R.id.chkRearViewZoom_BenzML, R.id.chkRearLeftRight_BenzML, R.id.chkFrontLeftRight_BenzML, R.id.chkFrontViewZoom_BenzML, R.id.chkFrontView_BenzML, R.id.btnCameraExitBenzML, R.id.btnFullCameraBenzML, R.id.chkRearFullScreen_BenzML, R.id.chkFrontFullScreen_BenzML, R.id.btnFullCameraExitBenzML, R.id.btn360CameraBenzML};
            int i3 = 0;
            for (int i4 = 14; i3 < i4; i4 = 14) {
                View viewFindViewById6 = this.mBackcarView.findViewById(iArr2[i3]);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setOnClickListener(this);
                }
                i3++;
            }
        } else if (this.mAirSupplierID == 4 && this.mCarYear == 1 && (this.mCarType == 162 || this.mCarType == 161)) {
            RelativeLayout relativeLayout3 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reF150);
            this.mReF150 = relativeLayout3;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            View viewFindViewById7 = this.mBackcarView.findViewById(R.id.lytSimple360Pane);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(8);
            }
            this.mLiRearView = (LinearLayout) this.mBackcarView.findViewById(R.id.liRearView);
            this.mChkAddRight = (CheckBox) this.mBackcarView.findViewById(R.id.chkAddRight);
            this.mLiRearAdd = (LinearLayout) this.mBackcarView.findViewById(R.id.liRearAdd);
            this.mChkRearViewAndAllView = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearViewAndAllView);
            this.mChkRearView = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearView);
            this.mChkRearLeftRightView = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearLeftRightView);
            this.mChkCarGoView = (CheckBox) this.mBackcarView.findViewById(R.id.chkCarGoView);
            this.mChkAUXView = (CheckBox) this.mBackcarView.findViewById(R.id.chkAUXView);
            this.mChkLeftRightView = (CheckBox) this.mBackcarView.findViewById(R.id.chkLeftRightView);
            this.mLiFrontView = (LinearLayout) this.mBackcarView.findViewById(R.id.liFrontView);
            this.mChkFrontAddRight = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontAddRight);
            this.mLiFrontAdd = (LinearLayout) this.mBackcarView.findViewById(R.id.liFrontAdd);
            this.mChkFrontViewAndAllView = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontViewAndAllView);
            this.mChkFrontView = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontView);
            this.mChkFrontLeftRightView = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontLeftRightView);
            this.mChkFrontCarGoView = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontCarGoView);
            this.mChkFrontAUXView = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontAUXView);
            this.mChkExit = (CheckBox) this.mBackcarView.findViewById(R.id.chkExit);
            this.mChkAdd = (CheckBox) this.mBackcarView.findViewById(R.id.chkAdd);
            this.mChkSub = (CheckBox) this.mBackcarView.findViewById(R.id.chkSub);
            this.mChkLeftRightTurnView = (CheckBox) this.mBackcarView.findViewById(R.id.chkLeftRightTurnView);
            this.mChkRearBottomView = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearBottomView);
            this.mChkLeft = (CheckBox) this.mBackcarView.findViewById(R.id.chkLeft);
            this.mChkRight = (CheckBox) this.mBackcarView.findViewById(R.id.chkRight);
            this.mChkWheelTurn = (CheckBox) this.mBackcarView.findViewById(R.id.chkWheelTurn);
        } else if (this.mCustomerType == 53 && this.b360Enable && this.mCarYear == 1 && this.mLogoType == 211) {
            sendUsbData(new byte[]{-112, 4, 76, 0, 0, 0});
        }
        if ((this.mAirSupplierID == 1 || this.mAirSupplierID == 18) && this.mCarYear == 1 && this.mLogoType == 335) {
            this.mLiTipPage1 = (LinearLayout) this.mBackcarView.findViewById(R.id.liTipPage1);
            this.mLiBoche1 = (LinearLayout) this.mBackcarView.findViewById(R.id.liBoche1);
            this.mLiBoche2 = (LinearLayout) this.mBackcarView.findViewById(R.id.liBoche2);
            this.mLiBoche3 = (LinearLayout) this.mBackcarView.findViewById(R.id.liBoche3);
            this.mLiBoche4 = (LinearLayout) this.mBackcarView.findViewById(R.id.liBoche4);
            this.mReBoche1 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reBoche1);
            this.mReBoche2 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reBoche2);
            this.mReBoche3 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reBoche3);
            this.mReWarn = (RelativeLayout) this.mBackcarView.findViewById(R.id.reWarn);
            this.mTvTip1 = (TextView) this.mBackcarView.findViewById(R.id.tvTip1);
            this.mTvTip2 = (TextView) this.mBackcarView.findViewById(R.id.tvTip2);
            this.mTvTip3 = (TextView) this.mBackcarView.findViewById(R.id.tvTip3);
            this.mTvWarn = (TextView) this.mBackcarView.findViewById(R.id.tvWarn);
            this.mImgTip1 = (ImageView) this.mBackcarView.findViewById(R.id.imgTip1);
            this.mImgTip2 = (ImageView) this.mBackcarView.findViewById(R.id.imgTip2);
            this.mImgWarn = (ImageView) this.mBackcarView.findViewById(R.id.imgWarn);
            this.mImgBlueLeft1 = (ImageView) this.mBackcarView.findViewById(R.id.imgBlueLeft1);
            this.mImgBlueLeft2 = (ImageView) this.mBackcarView.findViewById(R.id.imgBlueLeft2);
            this.mImgBlueRight1 = (ImageView) this.mBackcarView.findViewById(R.id.imgBlueRight1);
            this.mImgBlueRight2 = (ImageView) this.mBackcarView.findViewById(R.id.imgBlueRight2);
            this.mImgLineLeft1 = (ImageView) this.mBackcarView.findViewById(R.id.imgLineLeft1);
            this.mImgLineLeft2 = (ImageView) this.mBackcarView.findViewById(R.id.imgLineLeft2);
            this.mImgLineRight1 = (ImageView) this.mBackcarView.findViewById(R.id.imgLineRight1);
            this.mImgLineRight2 = (ImageView) this.mBackcarView.findViewById(R.id.imgLineRight2);
            this.mImgCheLeft = (ImageView) this.mBackcarView.findViewById(R.id.imgCheLeft);
            this.mRadarLeft = (ImageView) this.mBackcarView.findViewById(R.id.radarLeft);
            this.mImgCheRight = (ImageView) this.mBackcarView.findViewById(R.id.imgCheRight);
            this.mRadarRight = (ImageView) this.mBackcarView.findViewById(R.id.radarRight);
            this.mTvBoche1 = (TextView) this.mBackcarView.findViewById(R.id.tvBoche1);
            this.mTvBoche2 = (TextView) this.mBackcarView.findViewById(R.id.tvBoche2);
            this.mTvBoche3 = (TextView) this.mBackcarView.findViewById(R.id.tvBoche3);
            this.mTvBoche4 = (TextView) this.mBackcarView.findViewById(R.id.tvBoche4);
        }
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.ChkCS75TrackMode);
        this.mChkCS75TrackMode = checkBox2;
        if (checkBox2 != null) {
            checkBox2.setOnClickListener(this);
        }
        if (this.mLogoType == 332) {
            CheckBox checkBox3 = this.mChkCS75TrackMode;
            if (checkBox3 != null) {
                checkBox3.setVisibility(0);
                this.mCS75TrackMoe = this.mProvider.getRecordInteger("Sys_cs75_track_mode", this.mCS75TrackMoe);
                this.mCS75NotifyRemain = this.mProvider.getRecordInteger("Sys_cs75_Notify_remain", this.mCS75NotifyRemain);
                if (this.mContext != null) {
                    int i5 = this.mCS75TrackMoe;
                    if (i5 == 1) {
                        this.mChkCS75TrackMode.setBackgroundResource(R.drawable.chk_cs75_track_mode0);
                    } else if (i5 == 2) {
                        this.mChkCS75TrackMode.setBackgroundResource(R.drawable.chk_cs75_track_mode1);
                    } else if (i5 == 3) {
                        this.mChkCS75TrackMode.setBackgroundResource(R.drawable.chk_cs75_track_mode2);
                    } else if (i5 == 4) {
                        this.mChkCS75TrackMode.setBackgroundResource(R.drawable.chk_cs75_track_mode0);
                    }
                }
            }
        } else {
            CheckBox checkBox4 = this.mChkCS75TrackMode;
            if (checkBox4 != null) {
                checkBox4.setVisibility(8);
            }
        }
        if (this.mAirSupplierID == 5 && this.mCarType == 179 && (viewFindViewById2 = this.mBackcarView.findViewById(R.id.XfyTule360)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
            View viewFindViewById8 = this.mBackcarView.findViewById(R.id.XfyTule360);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(0);
            }
            this.bRadarStatus = this.mProvider.getRecordBoolean("Sys_Tule_XFY_Backcar_state", false);
            Log.i(TAG, "bindViewListenr bRadarStatus = " + this.bRadarStatus);
            byte[] bArr2 = {-58, 3, -97, 3, 0};
            if (this.bRadarStatus) {
                bArr2[3] = 4;
            }
            SendCmdLstToCanbus(bArr2);
            refreshXHTule360();
        }
        if (this.mAirSupplierID == 11 && (this.mCarType == 30 || this.mCarType == 31)) {
            Message messageObtainMessage = this.mhandler.obtainMessage();
            messageObtainMessage.what = 508;
            messageObtainMessage.obj = this.CameraDataInfo;
            this.mhandler.sendMessage(messageObtainMessage);
        }
        Log.e(TAG, "bindViewListenr: " + (this.mCustomerType == 53) + this.bSimple360Switch);
        if (this.mCustomerType == 53 && this.bSimple360Switch) {
            View viewFindViewById9 = this.mBackcarView.findViewById(R.id.lytSimple360Pane);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
            RelativeLayout relativeLayout4 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reF150);
            this.mReF150 = relativeLayout4;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
        }
        if (this.mCustomerType == 4 && (this.mLogoType == 97 || this.mLogoType == 98)) {
            ImageButton imageButton = (ImageButton) this.mBackcarView.findViewById(R.id.btnRadarOff_daqie);
            this.m_btnRadarOff_daqie = imageButton;
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
        }
        int[] iArr3 = {R.id.btnAngle, R.id.btnCamOff, R.id.btnMod, R.id.ibtn_daochezuo, R.id.ibtn_daocheyou, R.id.ibtn_zhongduizuo, R.id.ibtn_zhongduiyou, R.id.ibtn_shang, R.id.ibtn_xia, R.id.ibtn_zuo, R.id.ibtn_you, R.id.ibtn_nishizhen, R.id.ibtn_shunshizhen, R.id.ibtn_tip, R.id.ibtn_swith, R.id.ibtn_parking_guide, R.id.ibtn_mangqu, R.id.ibtn_parkingH, R.id.ibtn_start, R.id.ibtn_end, R.id.ibtn_parking_mode, R.id.ibtn_xiaxiao, R.id.ibtn_zaiyindao, R.id.btnInfileft, R.id.btnInfiRight, R.id.btnExitInfi, R.id.btnChangeViaw, R.id.radar_switch_Tule, R.id.BtnStandard, R.id.BtnWideAngle, R.id.BtnDepressionAngle, R.id.ChkFrontFull, R.id.ChkFrontRight, R.id.ChkRearFull, R.id.ChkHorizontalFull, R.id.ChkVerticalFull, R.id.chkAddRight, R.id.chkRearViewAndAllView, R.id.chkRearView, R.id.chkRearLeftRightView, R.id.chkCarGoView, R.id.chkAUXView, R.id.chkLeftRightView, R.id.chkFrontAddRight, R.id.chkFrontViewAndAllView, R.id.chkFrontView, R.id.chkFrontLeftRightView, R.id.chkFrontCarGoView, R.id.chkFrontAUXView, R.id.chkExit, R.id.chkAdd, R.id.chkSub, R.id.chkLeftRightTurnView, R.id.chkRearBottomView, R.id.chkLeft, R.id.chkRight, R.id.chkWheelTurn, R.id.chkFrontCamera, R.id.chkLeftCamera, R.id.chkRightCamera, R.id.chkRearCamera, R.id.chkCargo, R.id.chkTrailer, R.id.chkAux, R.id.chkCameraXPExit, R.id.chkCamZoom, R.id.chkCamZoomOut, R.id.chkBackupCam, R.id.chkCargoCam, R.id.chkSurroundCam, R.id.chkPA, R.id.btnVerticalParking, R.id.btnSideParking, R.id.btnCancel, R.id.chkStart, R.id.btnBackQijun, R.id.btnShangXia, R.id.chkZuoZhuan, R.id.chkZuoQijun, R.id.chkYouQijun, R.id.chkYouZhuan, R.id.chkShangQijun, R.id.chkXiaQijun, R.id.btnRadarOff_daqie, R.id.BtnExitCS95AVM, R.id.BtnCS95AVMSinal, R.id.tvBoche1, R.id.tvBoche2, R.id.tvBoche3, R.id.tvBoche4};
        for (int i6 = 0; i6 < 90; i6++) {
            View viewFindViewById10 = this.mBackcarView.findViewById(iArr3[i6]);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setOnClickListener(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:465:0x089e  */
    /* JADX WARN: Code duplicated, block: B:575:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:577:0x0abb  */
    /* JADX WARN: Switch 'out' block B:465:0x089e for B:10:0x0038 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:465:0x089e for B:8:0x0032 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:465:0x089e for B:9:0x0035 already processed. Defaulting to fallback option. */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        RelativeLayout relativeLayout;
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = v.getId();
        switch (id) {
            case R.id.BtnCS95AVMSinal /* -1609957361 */:
                int i = this.iCS95AvmStatus;
                if (i == 6 || i == 9) {
                    SendCmdLstToCanbus(new byte[]{-79, 1, 1});
                } else if (i == 5 || i == 8) {
                    SendCmdLstToCanbus(new byte[]{-79, 1, 2});
                }
                break;
            case R.id.BtnFront360 /* -1609957339 */:
            case R.id.BtnFront360_small /* -1609957336 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, 5});
                break;
            case R.id.BtnFront360Set /* -1609957338 */:
            case R.id.BtnFront360Set_small /* -1609957337 */:
                relativeLayout = this.mRe360Set;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                break;
            case R.id.BtnFrontLeftView /* -1609957335 */:
            case R.id.BtnFrontLeftView_small /* -1609957334 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, 7});
                break;
            case R.id.BtnFrontRightView /* -1609957333 */:
            case R.id.BtnFrontRightView_small /* -1609957332 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, 8});
                break;
            case R.id.BtnFrontView /* -1609957331 */:
            case R.id.BtnFrontView_small /* -1609957330 */:
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, 6});
                break;
            case R.id.BtnNext_ZhongkongSet0_ix45 /* -1609956931 */:
                byte[] bArr = {-124, 2, 2, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr = new byte[]{-31, 2, 2, 1};
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet1_ix45 /* -1609956919 */:
                byte[] bArr2 = {-124, 2, 3, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr2 = new byte[]{-31, 2, 3, 1};
                }
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet2_ix45 /* -1609956907 */:
                int i2 = this.mIX45set1 + 1;
                this.mIX45set1 = i2;
                if (i2 > 3) {
                    this.mIX45set1 = 3;
                }
                byte[] bArr3 = {-124, 2, 5, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr3 = new byte[]{-31, 2, 5, 1};
                }
                bArr3[3] = (byte) this.mIX45set1;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_ZhongkongSet3_ix45 /* -1609956895 */:
                int i3 = this.mIX45set2 + 1;
                this.mIX45set2 = i3;
                if (i3 > 3) {
                    this.mIX45set2 = 3;
                }
                byte[] bArr4 = {-124, 2, 4, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr4 = new byte[]{-31, 2, 4, 1};
                }
                bArr4[3] = (byte) this.mIX45set2;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnPrev_ZhongkongSet0_ix45 /* -1609956466 */:
                byte[] bArr5 = {-124, 2, 2, 0};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr5 = new byte[]{-31, 2, 2, 0};
                }
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnPrev_ZhongkongSet1_ix45 /* -1609956454 */:
                byte[] bArr6 = {-124, 2, 3, 0};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr6 = new byte[]{-31, 2, 3, 0};
                }
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnPrev_ZhongkongSet2_ix45 /* -1609956442 */:
                int i4 = this.mIX45set1 - 1;
                this.mIX45set1 = i4;
                if (i4 < 0) {
                    this.mIX45set1 = 0;
                }
                byte[] bArr7 = {-124, 2, 5, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr7 = new byte[]{-31, 2, 5, 1};
                }
                bArr7[3] = (byte) this.mIX45set1;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnPrev_ZhongkongSet3_ix45 /* -1609956430 */:
                int i5 = this.mIX45set2 - 1;
                this.mIX45set2 = i5;
                if (i5 < 0) {
                    this.mIX45set2 = 0;
                }
                byte[] bArr8 = {-124, 2, 4, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr8 = new byte[]{-31, 2, 4, 1};
                }
                bArr8[3] = (byte) this.mIX45set2;
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.BtnStandard /* -1609956358 */:
                if (this.mCarType == 337) {
                    if (this.mAirSupplierID == 1) {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 64, 1});
                    } else {
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 64, 0});
                    }
                } else if ((this.mCarType == 86 || this.mCarType == 87) && this.mAirSupplierID == 11) {
                    SendCmdLstToCanbus(new byte[]{-86, 1, 1});
                } else {
                    SendCmdLstToCanbus(new byte[]{-58, 2, 64, 1});
                    if (this.mCustomerType == 1) {
                        this.mBackCarAnfle = 1;
                        this.mProvider.updateRecord("SYS_BACKCAR_ANGLE", this.mBackCarAnfle + "");
                    }
                }
                break;
            case R.id.BtnWideAngle /* -1609956352 */:
                if (this.mCarType == 337) {
                    if (this.mAirSupplierID == 1) {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 64, 0});
                    } else {
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 64, 1});
                    }
                } else if ((this.mCarType == 86 || this.mCarType == 87) && this.mAirSupplierID == 11) {
                    SendCmdLstToCanbus(new byte[]{-86, 1, 2});
                } else {
                    byte[] bArr9 = {-58, 2, 64, 0};
                    if (this.mCustomerType == 1) {
                        bArr9[3] = 2;
                        this.mBackCarAnfle = 2;
                        this.mProvider.updateRecord("SYS_BACKCAR_ANGLE", this.mBackCarAnfle + "");
                    }
                    SendCmdLstToCanbus(bArr9);
                }
                break;
            case R.id.ChkCS75TrackMode /* -1609956320 */:
                updateTrackMode();
                break;
            case R.id.ChkRearFull /* -1609956298 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 3});
                break;
            case R.id.ChkVerticalFull /* -1609956289 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 5});
                break;
            case R.id.btnAngle /* -1609955041 */:
                send9BCmdLstToCanbusKey(11);
                break;
            case R.id.btnBackQijun /* -1609955016 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(22, 1);
                    send360CameraKey(22, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(70, 1);
                }
                break;
            case R.id.btnCamOff /* -1609955005 */:
                send9BCmdLstToCanbusKey(10);
                break;
            case R.id.btnCameraExitBenzML /* -1609955003 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 0, 0});
                break;
            case R.id.btnCancel /* -1609955000 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(21, 1);
                    send360CameraKey(21, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(68, 1);
                }
                break;
            case R.id.btnChangeViaw /* -1609954873 */:
                if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
                    SendCmdLstToCanbus(new byte[]{-58, 3, -97, 5, 0});
                } else {
                    SendCmdLstToCanbus(new byte[]{57, 1, 3});
                }
                break;
            case R.id.btnExitInfi /* -1609954832 */:
                this.infiTipNum = 0;
                RelativeLayout relativeLayout2 = this.mR4;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
                break;
            case R.id.btnExit_set_ix45 /* -1609954829 */:
                RelativeLayout relativeLayout3 = this.mRe360Set;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(8);
                }
                break;
            case R.id.btnMod /* -1609954700 */:
                send9BCmdLstToCanbusKey(9);
                break;
            case R.id.btnNext_BenzML /* -1609954647 */:
                setViewShow(R.id.LayCamera1BenzML, false);
                setViewShow(R.id.LayCamera2BenzML, true);
                break;
            case R.id.btnPrev_BenzML /* -1609954556 */:
                setViewShow(R.id.LayCamera1BenzML, true);
                setViewShow(R.id.LayCamera2BenzML, false);
                break;
            case R.id.btnRadarOff_daqie /* -1609954542 */:
                SendCmdLstToCanbus(new byte[]{-48, 1, 22});
                break;
            case R.id.btnShangXia /* -1609954449 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(23, 1);
                    send360CameraKey(23, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(71, 1);
                }
                break;
            case R.id.btnSideParking /* -1609954430 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(19, 1);
                    send360CameraKey(19, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(67, 1);
                }
                break;
            case R.id.btnVerticalParking /* -1609954387 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(18, 1);
                    send360CameraKey(18, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(66, 1);
                }
                break;
            case R.id.chkAux /* -1609954263 */:
                byte[] bArr10 = {-47, 2, 1, 7};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr10);
                } else {
                    sendUsbData(bArr10);
                }
                break;
            case R.id.chkBackupCam /* -1609954258 */:
                SendCmdLstToCanbus(new byte[]{-52, 1, 1});
                break;
            case R.id.chkExit /* -1609954238 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 36});
                break;
            case R.id.chkFrontLeftRightView /* -1609954227 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 9});
                break;
            case R.id.chkFrontLeftRight_BenzML /* -1609954226 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 5});
                break;
            case R.id.chkFrontView /* -1609954224 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 8});
                break;
            case R.id.chkFrontViewAndAllView /* -1609954223 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 7});
                break;
            case R.id.chkFrontViewZoom_BenzML /* -1609954222 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 6});
                break;
            case R.id.chkFrontView_BenzML /* -1609954221 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 7});
                break;
            case R.id.chkLeft /* -1609954212 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 34});
                break;
            case R.id.chkLeftCamera /* -1609954211 */:
                byte[] bArr11 = {-47, 2, 1, 3};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr11);
                } else {
                    sendUsbData(bArr11);
                }
                break;
            case R.id.chkLeftRightTurnView /* -1609954208 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 14});
                break;
            case R.id.chkLeftRightView /* -1609954207 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 14});
                break;
            case R.id.chkPA /* -1609954196 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(17, 1);
                    send360CameraKey(17, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(65, 1);
                }
                break;
            case R.id.chkRearBottomView /* -1609954188 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 15});
                break;
            case R.id.chkRearCamera /* -1609954187 */:
                byte[] bArr12 = {-47, 2, 1, 2};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr12);
                } else {
                    sendUsbData(bArr12);
                }
                break;
            case R.id.chkRearLeftRightView /* -1609954181 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 6});
                break;
            case R.id.chkRearLeftRight_BenzML /* -1609954180 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 4});
                break;
            case R.id.chkRearView /* -1609954176 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 5});
                break;
            case R.id.chkRearViewAndAllView /* -1609954175 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 4});
                break;
            case R.id.chkRearViewZoom_BenzML /* -1609954174 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 3});
                break;
            case R.id.chkRearView_BenzML /* -1609954173 */:
                SendCmdLstToCanbus(new byte[]{-123, 2, 1, 1});
                break;
            case R.id.chkRight /* -1609954171 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 35});
                break;
            case R.id.chkRightCamera /* -1609954170 */:
                byte[] bArr13 = {-47, 2, 1, 4};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr13);
                } else {
                    sendUsbData(bArr13);
                }
                break;
            case R.id.chkShangQijun /* -1609954153 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(24, 1);
                    send360CameraKey(24, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(72, 1);
                }
                break;
            case R.id.chkStart /* -1609954149 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(20, 1);
                    send360CameraKey(20, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(69, 1);
                }
                break;
            case R.id.chkSub /* -1609954147 */:
                byte[] bArr14 = {-58, 2, -54, 32};
                if (this.mInRearViewF150) {
                    if (this.mInCarGo) {
                        bArr14[3] = 11;
                    } else {
                        bArr14[3] = 5;
                    }
                }
                SendCmdLstToCanbus(bArr14);
                break;
            case R.id.chkSurroundCam /* -1609954146 */:
                SendCmdLstToCanbus(new byte[]{-52, 1, 3});
                break;
            case R.id.chkTrailer /* -1609954140 */:
                byte[] bArr15 = {-47, 2, 1, 6};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr15);
                } else {
                    sendUsbData(bArr15);
                }
                break;
            case R.id.chkWheelTurn /* -1609954137 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 16});
                break;
            case R.id.chkXiaQijun /* -1609954135 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(25, 1);
                    send360CameraKey(25, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(73, 1);
                }
                break;
            case R.id.chkYouQijun /* -1609954134 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(27, 1);
                    send360CameraKey(27, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(75, 1);
                }
                break;
            case R.id.chkYouZhuan /* -1609954133 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(28, 1);
                    send360CameraKey(28, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(78, 1);
                }
                break;
            case R.id.chkZuoQijun /* -1609954132 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(26, 1);
                    send360CameraKey(26, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(74, 1);
                }
                break;
            case R.id.chkZuoZhuan /* -1609954131 */:
                if (this.mAirSupplierID == 9) {
                    send360CameraKey(29, 1);
                    send360CameraKey(29, 0);
                } else if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
                    sendQijunXP360CameraKey(79, 1);
                }
                break;
            case R.id.ibtn_daocheyou /* -1609953902 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(5);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(5, 1);
                    sendCACmdLstToCanbus(5, 0);
                }
                break;
            case R.id.ibtn_daochezuo /* -1609953901 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(4);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(4, 1);
                    sendCACmdLstToCanbus(4, 0);
                }
                break;
            case R.id.ibtn_end /* -1609953900 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(16);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(16, 1);
                    sendCACmdLstToCanbus(16, 0);
                }
                break;
            case R.id.ibtn_mangqu /* -1609953897 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(20);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(20, 1);
                    sendCACmdLstToCanbus(20, 0);
                }
                break;
            case R.id.ibtn_nishizhen /* -1609953891 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(12);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(12, 1);
                    sendCACmdLstToCanbus(12, 0);
                }
                break;
            case R.id.ibtn_parkingH /* -1609953888 */:
            case R.id.ibtn_parking_mode /* -1609953886 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(1);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(1, 1);
                    sendCACmdLstToCanbus(1, 0);
                }
                break;
            case R.id.ibtn_parking_guide /* -1609953887 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(3);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(3, 1);
                    sendCACmdLstToCanbus(3, 0);
                }
                break;
            case R.id.ibtn_shang /* -1609953878 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(8);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(8, 1);
                    sendCACmdLstToCanbus(8, 0);
                }
                break;
            case R.id.ibtn_shunshizhen /* -1609953877 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(13);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(13, 1);
                    sendCACmdLstToCanbus(13, 0);
                }
                break;
            case R.id.ibtn_start /* -1609953876 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(15);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(15, 1);
                    sendCACmdLstToCanbus(15, 0);
                }
                break;
            case R.id.ibtn_swith /* -1609953875 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(2);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(2, 1);
                    sendCACmdLstToCanbus(2, 0);
                }
                break;
            case R.id.ibtn_tip /* -1609953874 */:
                RelativeLayout relativeLayout4 = this.mR4;
                if (relativeLayout4 != null) {
                    relativeLayout4.setVisibility(0);
                }
                this.mInfiTip.setImageResource(this.infiTipImg[0]);
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(14);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(14, 1);
                    sendCACmdLstToCanbus(14, 0);
                }
                break;
            case R.id.ibtn_xia /* -1609953873 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(9);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(9, 1);
                    sendCACmdLstToCanbus(9, 0);
                }
                break;
            case R.id.ibtn_xiaxiao /* -1609953872 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(19);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(19, 1);
                    sendCACmdLstToCanbus(19, 0);
                }
                break;
            case R.id.ibtn_you /* -1609953871 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(11);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(11, 1);
                    sendCACmdLstToCanbus(11, 0);
                }
                break;
            case R.id.ibtn_zaiyindao /* -1609953870 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(17);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(17, 1);
                    sendCACmdLstToCanbus(17, 0);
                }
                break;
            case R.id.ibtn_zhongduiyou /* -1609953869 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(7);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(7, 1);
                    sendCACmdLstToCanbus(7, 0);
                }
                break;
            case R.id.ibtn_zhongduizuo /* -1609953868 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(6);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(6, 1);
                    sendCACmdLstToCanbus(6, 0);
                }
                break;
            case R.id.ibtn_zuo /* -1609953867 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(10);
                    sendCmdLstToCanbusKey(0);
                } else {
                    sendCACmdLstToCanbus(10, 1);
                    sendCACmdLstToCanbus(10, 0);
                }
                break;
            case R.id.radar_switch_Tule /* -1609953252 */:
                if (this.mAirSupplierID == 5 && this.mCarType == 179) {
                    byte[] bArr16 = {57, 1, 1};
                    if (this.bRadarStatus) {
                        bArr16[2] = 2;
                    }
                    SendCmdLstToCanbus(bArr16);
                }
                if (this.mAirSupplierID == 0 && this.mCustomerType == 5) {
                    if (this.mCarType == 179 || this.mCarType == 178) {
                        boolean z = !this.bRadarStatus;
                        this.bRadarStatus = z;
                        byte[] bArr17 = {-58, 3, -97, 3, 0};
                        if (z) {
                            bArr17[3] = 4;
                        }
                        SendCmdLstToCanbus(bArr17);
                        this.mProvider.updateRecord("Sys_Tule_XFY_Backcar_state", this.bRadarStatus ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        refreshXHTule360();
                    }
                    break;
                }
                break;
            case R.id.tvBoche1 /* -1609952632 */:
                SendCmdLstToCanbus(new byte[]{-78, 1, 1});
                break;
            case R.id.tvBoche2 /* -1609952631 */:
                SendCmdLstToCanbus(new byte[]{-78, 1, 2});
                break;
            case R.id.tvBoche3 /* -1609952630 */:
                SendCmdLstToCanbus(new byte[]{-78, 1, 3});
                break;
            case R.id.tvBoche4 /* -1609952629 */:
                SendCmdLstToCanbus(new byte[]{-78, 1, 4});
                break;
            default:
                switch (id) {
                    case R.id.BtnDepressionAngle /* -1609957345 */:
                        if (this.mCarType == 337) {
                            if (this.mAirSupplierID == 1) {
                                SendCmdLstToCanbus(new byte[]{-58, 2, 64, 2});
                            } else {
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 64, 2});
                            }
                        } else if ((this.mCarType == 86 || this.mCarType == 87) && this.mAirSupplierID == 11) {
                            SendCmdLstToCanbus(new byte[]{-86, 1, 3});
                        } else {
                            byte[] bArr18 = {-58, 2, 64, 2};
                            if (this.mCustomerType == 1) {
                                bArr18[3] = 0;
                                this.mBackCarAnfle = 0;
                                this.mProvider.updateRecord("SYS_BACKCAR_ANGLE", this.mBackCarAnfle + "");
                            }
                            SendCmdLstToCanbus(bArr18);
                        }
                        break;
                    case R.id.BtnExitCS95AVM /* -1609957344 */:
                        SendCmdLstToCanbus(new byte[]{-80, 1, 0});
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnRear360 /* -1609956378 */:
                            case R.id.BtnRear360_small /* -1609956375 */:
                                byte[] bArr19 = {-124, 2, 1, 1};
                                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                                    bArr19 = new byte[]{-31, 2, 1, 0};
                                }
                                SendCmdLstToCanbus(bArr19);
                                break;
                            case R.id.BtnRear360Set /* -1609956377 */:
                            case R.id.BtnRear360Set_small /* -1609956376 */:
                                relativeLayout = this.mRe360Set;
                                if (relativeLayout != null) {
                                    relativeLayout.setVisibility(0);
                                }
                                break;
                            case R.id.BtnRearLeftView /* -1609956374 */:
                            case R.id.BtnRearLeftView_small /* -1609956373 */:
                                byte[] bArr20 = {-124, 2, 1, 3};
                                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                                    bArr20 = new byte[]{-31, 2, 1, 2};
                                }
                                SendCmdLstToCanbus(bArr20);
                                break;
                            case R.id.BtnRearRightView /* -1609956372 */:
                            case R.id.BtnRearRightView_small /* -1609956371 */:
                                byte[] bArr21 = {-124, 2, 1, 4};
                                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                                    bArr21 = new byte[]{-31, 2, 1, 3};
                                }
                                SendCmdLstToCanbus(bArr21);
                                break;
                            case R.id.BtnRearView /* -1609956370 */:
                            case R.id.BtnRearView_small /* -1609956369 */:
                                byte[] bArr22 = {-124, 2, 1, 2};
                                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                                    bArr22 = new byte[]{-31, 2, 1, 1};
                                }
                                SendCmdLstToCanbus(bArr22);
                                break;
                            default:
                                switch (id) {
                                    case R.id.ChkFrontFull /* -1609956317 */:
                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 1});
                                        break;
                                    case R.id.ChkFrontRight /* -1609956316 */:
                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 2});
                                        break;
                                    case R.id.ChkHorizontalFull /* -1609956315 */:
                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_WAKE_UP, 1, 4});
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btn360Camera /* -1609955069 */:
                                                SendCmdLstToCanbus(new byte[]{-28, 2, 36, 0});
                                                break;
                                            case R.id.btn360CameraBenzML /* -1609955068 */:
                                                byte[] bArr23 = {-123, 2, 1, 1};
                                                int i6 = this.iBenzMLCamera;
                                                if (i6 == 2) {
                                                    bArr23[3] = 1;
                                                    SendCmdLstToCanbus(bArr23);
                                                } else if (i6 == 8) {
                                                    bArr23[3] = 7;
                                                    SendCmdLstToCanbus(bArr23);
                                                }
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.btnFullCameraBenzML /* -1609954796 */:
                                                        byte[] bArr24 = {-123, 2, 1, 2};
                                                        int i7 = this.iBenzMLCamera;
                                                        if (i7 == 1) {
                                                            bArr24[3] = 2;
                                                            SendCmdLstToCanbus(bArr24);
                                                        } else if (i7 == 7) {
                                                            bArr24[3] = 8;
                                                            SendCmdLstToCanbus(bArr24);
                                                        }
                                                        break;
                                                    case R.id.btnFullCameraExitBenzML /* -1609954795 */:
                                                        SendCmdLstToCanbus(new byte[]{-123, 2, 0, 0});
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.btnInfiRight /* -1609954765 */:
                                                                int i8 = this.infiTipNum + 1;
                                                                this.infiTipNum = i8;
                                                                if (i8 > 3) {
                                                                    this.infiTipNum = 0;
                                                                }
                                                                this.mInfiTip.setImageResource(this.infiTipImg[this.infiTipNum]);
                                                                break;
                                                            case R.id.btnInfileft /* -1609954764 */:
                                                                int i9 = this.infiTipNum - 1;
                                                                this.infiTipNum = i9;
                                                                if (i9 < 0) {
                                                                    this.infiTipNum = 3;
                                                                }
                                                                this.mInfiTip.setImageResource(this.infiTipImg[this.infiTipNum]);
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.chkAUXView /* -1609954279 */:
                                                                        SendCmdLstToCanbus(new byte[]{-58, 2, -54, 13});
                                                                        break;
                                                                    case R.id.chkAdd /* -1609954278 */:
                                                                        byte[] bArr25 = {-58, 2, -54, 33};
                                                                        if (this.mInRearViewF150) {
                                                                            if (this.mInCarGo) {
                                                                                bArr25[3] = 12;
                                                                            } else {
                                                                                bArr25[3] = 10;
                                                                            }
                                                                        }
                                                                        SendCmdLstToCanbus(bArr25);
                                                                        break;
                                                                    case R.id.chkAddRight /* -1609954277 */:
                                                                        LinearLayout linearLayout = this.mLiRearAdd;
                                                                        if (linearLayout != null) {
                                                                            linearLayout.setVisibility(linearLayout.getVisibility() != 0 ? 0 : 8);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.chkCamZoom /* -1609954256 */:
                                                                                SendCmdLstToCanbus(new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 19});
                                                                                break;
                                                                            case R.id.chkCamZoomOut /* -1609954255 */:
                                                                                SendCmdLstToCanbus(new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 18});
                                                                                break;
                                                                            case R.id.chkCameraXPExit /* -1609954254 */:
                                                                                SendCmdLstToCanbus(new byte[]{-47, 2, 3, 0});
                                                                                break;
                                                                            case R.id.chkCarGoView /* -1609954253 */:
                                                                                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 11});
                                                                                break;
                                                                            case R.id.chkCargo /* -1609954252 */:
                                                                                byte[] bArr26 = {-47, 2, 1, 5};
                                                                                if (isFord()) {
                                                                                    SendCmdLstToCanbus(bArr26);
                                                                                } else {
                                                                                    sendUsbData(bArr26);
                                                                                }
                                                                                break;
                                                                            case R.id.chkCargoCam /* -1609954251 */:
                                                                                SendCmdLstToCanbus(new byte[]{-52, 1, 2});
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.chkFrontAUXView /* -1609954232 */:
                                                                                        SendCmdLstToCanbus(new byte[]{-58, 2, -54, 13});
                                                                                        break;
                                                                                    case R.id.chkFrontAddRight /* -1609954231 */:
                                                                                        LinearLayout linearLayout2 = this.mLiFrontAdd;
                                                                                        if (linearLayout2 != null) {
                                                                                            linearLayout2.setVisibility(linearLayout2.getVisibility() != 0 ? 0 : 8);
                                                                                        }
                                                                                        break;
                                                                                    case R.id.chkFrontCamera /* -1609954230 */:
                                                                                        byte[] bArr27 = {-47, 2, 1, 1};
                                                                                        if (isFord()) {
                                                                                            SendCmdLstToCanbus(bArr27);
                                                                                        } else {
                                                                                            sendUsbData(bArr27);
                                                                                        }
                                                                                        break;
                                                                                    case R.id.chkFrontCarGoView /* -1609954229 */:
                                                                                        SendCmdLstToCanbus(new byte[]{-58, 2, -54, 11});
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.getId() != R.id.viewTouch) {
            return false;
        }
        this.mX = (int) event.getX();
        this.mY = (int) event.getY();
        this.mScreenWidth = v.getWidth();
        this.mScreenHeight = v.getHeight();
        int i = (int) ((this.mX * 4096.0f) / this.mScreenWidth);
        int i2 = (int) ((this.mY * 4096.0f) / this.mScreenHeight);
        int i3 = (int) (((((double) this.mX) * 1.0d) / ((double) this.mScreenWidth)) * 255.0d);
        int i4 = (int) (((((double) this.mY) * 1.0d) / ((double) this.mScreenHeight)) * 255.0d);
        int action = event.getAction();
        if (action == 0) {
            Log.i(TAG, "onTouch: " + this.mX + ", " + this.mY + ", " + this.mScreenWidth + ", " + this.mScreenHeight);
            sendTouchPosBroadcast(this.mX, this.mY, this.mScreenWidth, this.mScreenHeight, 1);
            send360TouchPos(i, i2, 1);
            this.mhandler.sendEmptyMessageDelayed(509, 500L);
            sendIRToMCU(i3, i4);
            sendCarcoolPos(this.mX, this.mY, 1);
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            sendTouchPosBroadcast(this.mX, this.mY, this.mScreenWidth, this.mScreenHeight, 2);
            send360TouchPos(i, i2, 1);
            sendIRToMCU(i3, i4);
            return false;
        }
        this.mhandler.removeMessages(509);
        sendTouchPosBroadcast(this.mX, this.mY, this.mScreenWidth, this.mScreenHeight, 0);
        send360TouchPos(i, i2, 0);
        sendIRToMCU(i3, i4);
        sendCarcoolPos(this.mX, this.mY, 0);
        return false;
    }

    private void sendCarcoolPos(int x, int y, int event) {
        Log.e("sendCarcoolPos", x + "=========" + y);
        int i = (int) (((((double) (x + EventUtils.CARTYPE_ZHIPAO)) * 1.0d) / 1920.0d) * 1280.0d);
        int i2 = (int) (((((double) y) * 1.0d) / 720.0d) * 480.0d);
        byte[] bArr = new byte[10];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -120;
        bArr[3] = 5;
        bArr[4] = (byte) event;
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
        bArr[7] = (byte) ((i2 >> 8) & 255);
        bArr[8] = (byte) (i2 & 255);
        bArr[9] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8]);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void registerReceiver(Context context, BroadcastReceiver rec) {
        Log.i(TAG, "registerReceiver: bRegister = " + this.bRegister);
        if (this.bRegister) {
            return;
        }
        this.bRegister = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ZXW_CAN_XBS_INF_360_EVT);
        intentFilter.addAction(EventUtils.CAR_TULE_XFY360_EVT);
        intentFilter.addAction(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
        intentFilter.addAction(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT);
        intentFilter.addAction(EventUtils.ZXW_ACTION_TULE_360_EVT);
        intentFilter.addAction(EventUtils.CAR_RICHAN_QIJUN19_360_EVT);
        intentFilter.addAction(EventUtils.ZXW_ACTION_CAR_360_EVT);
        intentFilter.addAction(EventUtils.ACTION_CS95_360CAMERA_INFO_EVT);
        intentFilter.addAction("Cs95_boche");
        context.registerReceiver(rec, intentFilter);
    }

    public void unregisterReceiver(Context context, BroadcastReceiver rec) {
        if (this.bRegister) {
            this.bRegister = false;
            context.unregisterReceiver(rec);
        }
    }

    class ReceModule extends BroadcastReceiver {
        ReceModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.ZXW_CAN_XBS_INF_360_EVT)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_AIR_DATA);
                if (byteArrayExtra != null) {
                    ArrayCopyUtil.arraycopy(byteArrayExtra, 0, BackcarView.this.CameraDataInfo, 0, 5);
                }
                Message messageObtainMessage = BackcarView.this.mhandler.obtainMessage();
                messageObtainMessage.what = 508;
                messageObtainMessage.obj = byteArrayExtra;
                BackcarView.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals(EventUtils.CAR_TULE_XFY360_EVT)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA);
                Message messageObtainMessage2 = BackcarView.this.mhandler.obtainMessage();
                messageObtainMessage2.what = 600;
                messageObtainMessage2.obj = byteArrayExtra2;
                BackcarView.this.mhandler.sendMessage(messageObtainMessage2);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_XP_F150_360_EVT)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA);
                Message messageObtainMessage3 = BackcarView.this.mhandler.obtainMessage();
                messageObtainMessage3.what = 601;
                messageObtainMessage3.obj = byteArrayExtra3;
                BackcarView.this.mhandler.sendMessage(messageObtainMessage3);
                return;
            }
            if (action.equals(EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT)) {
                int intExtra = intent.getIntExtra(EventUtils.CAR_RADAR_STATE_EVT_TRA, 0);
                Log.i(BackcarView.TAG, "onReceive iStatus: " + intExtra);
                if (intExtra == 1) {
                    BackcarView.this.setRadarSwitchState(true);
                    return;
                } else {
                    BackcarView.this.setRadarSwitchState(false);
                    return;
                }
            }
            if (action.equals(EventUtils.ZXW_ACTION_TULE_360_EVT)) {
                BackcarView.this.refreshTule360(intent.getByteArrayExtra(EventUtils.ZXW_ACTION_TULE_360_EVT_DATA));
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_CAR_360_EVT)) {
                BackcarView.this.refreshIX45_360(intent.getByteArrayExtra(EventUtils.ZXW_ACTION_CAR_360_EVT_DATA));
                return;
            }
            if (action.equals(EventUtils.CAR_RICHAN_QIJUN19_360_EVT)) {
                byte[] byteArrayExtra4 = intent.getByteArrayExtra(EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA);
                Message messageObtainMessage4 = BackcarView.this.mhandler.obtainMessage();
                messageObtainMessage4.what = BackcarView.REFRESH_HIWORLD_QIJUN19_360_SWITCH_INFO;
                messageObtainMessage4.obj = byteArrayExtra4;
                BackcarView.this.mhandler.sendMessage(messageObtainMessage4);
                return;
            }
            if (action.equals(EventUtils.ACTION_CS95_360CAMERA_INFO_EVT)) {
                BackcarView.this.SetCS95BackCarAVM360Info(intent.getIntExtra(EventUtils.ZXW_CS95_360_CAR_INFO_EVT_EXTRA, 0));
            } else if (action.equals("Cs95_boche")) {
                BackcarView.this.refreshCs95BoChe(intent.getByteArrayExtra("Cs95_boche_data"));
            }
        }
    }

    public void setRadarSwitchState(boolean switchState) {
        this.mhandler.removeMessages(EVENT_REFRESH_RADAR_STATE);
        Message messageObtainMessage = this.mhandler.obtainMessage();
        messageObtainMessage.what = EVENT_REFRESH_RADAR_STATE;
        messageObtainMessage.obj = Boolean.valueOf(switchState);
        this.mhandler.sendMessage(messageObtainMessage);
    }

    public void refreshInfi360Info(byte[] b) {
        if (b == null) {
        }
        Log.i(TAG, "refreshInfi360Info: " + EventUtils.bytesToHexString(b));
        if ((b[3] & 4) > 0) {
            Button button = this.mIBtnXia;
            if (button != null) {
                button.setTextColor(InputDeviceCompat.SOURCE_ANY);
            }
        } else {
            Button button2 = this.mIBtnXia;
            if (button2 != null) {
                button2.setTextColor(-1);
            }
        }
        if ((b[3] & 8) > 0) {
            CheckBox checkBox = this.mIBtnParkingH;
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
            CheckBox checkBox2 = this.mIBtnParkingMode;
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
        } else {
            CheckBox checkBox3 = this.mIBtnParkingH;
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
            CheckBox checkBox4 = this.mIBtnParkingMode;
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        }
        if ((b[3] & 16) > 0) {
            CheckBox checkBox5 = this.mIBtnMangqu;
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
        } else {
            CheckBox checkBox6 = this.mIBtnMangqu;
            if (checkBox6 != null) {
                checkBox6.setChecked(false);
            }
        }
        CheckBox checkBox7 = (CheckBox) findViewById(R.id.ibtn_qianfang);
        if (checkBox7 != null) {
            if ((b[4] & 16) > 0) {
                checkBox7.setChecked(false);
            } else {
                checkBox7.setChecked(true);
            }
        }
        int i = b[4] & 255 & 15;
        Log.i(TAG, "refreshInfi360Info: ");
        switch (i) {
            case 1:
                LinearLayout linearLayout = this.mR1;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                LinearLayout linearLayout2 = this.mR3;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                Button button3 = this.mIBtnSwitch;
                if (button3 != null) {
                    button3.setVisibility(0);
                }
                Button button4 = this.mIBtnParkingGuide;
                if (button4 != null) {
                    button4.setVisibility(0);
                }
                Button button5 = this.mIBtnStart;
                if (button5 != null) {
                    button5.setVisibility(8);
                }
                Button button6 = this.mIBtnEnd;
                if (button6 != null) {
                    button6.setVisibility(8);
                }
                Button button7 = this.mIBtnTip;
                if (button7 != null) {
                    button7.setVisibility(8);
                }
                Button button8 = this.mIBtnRet;
                if (button8 != null) {
                    button8.setVisibility(8);
                }
                Button button9 = this.mIBtnXia;
                if (button9 != null) {
                    button9.setVisibility(8);
                }
                CheckBox checkBox8 = this.mIBtnMangqu;
                if (checkBox8 != null) {
                    checkBox8.setVisibility(8);
                }
                CheckBox checkBox9 = this.mIBtnParkingMode;
                if (checkBox9 != null) {
                    checkBox9.setVisibility(0);
                }
                CheckBox checkBox10 = this.mIBtnParkingH;
                if (checkBox10 != null) {
                    checkBox10.setVisibility(8);
                }
                break;
            case 2:
                LinearLayout linearLayout3 = this.mR1;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                LinearLayout linearLayout4 = this.mR3;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                Button button10 = this.mIBtnSwitch;
                if (button10 != null) {
                    button10.setVisibility(0);
                }
                Button button11 = this.mIBtnParkingGuide;
                if (button11 != null) {
                    button11.setVisibility(8);
                }
                Button button12 = this.mIBtnStart;
                if (button12 != null) {
                    button12.setVisibility(8);
                }
                Button button13 = this.mIBtnEnd;
                if (button13 != null) {
                    button13.setVisibility(8);
                }
                Button button14 = this.mIBtnTip;
                if (button14 != null) {
                    button14.setVisibility(8);
                }
                Button button15 = this.mIBtnRet;
                if (button15 != null) {
                    button15.setVisibility(8);
                }
                Button button16 = this.mIBtnXia;
                if (button16 != null) {
                    button16.setVisibility(8);
                }
                CheckBox checkBox11 = this.mIBtnMangqu;
                if (checkBox11 != null) {
                    checkBox11.setVisibility(0);
                }
                CheckBox checkBox12 = this.mIBtnParkingMode;
                if (checkBox12 != null) {
                    checkBox12.setVisibility(8);
                }
                CheckBox checkBox13 = this.mIBtnParkingH;
                if (checkBox13 != null) {
                    checkBox13.setVisibility(0);
                }
                break;
            case 3:
                LinearLayout linearLayout5 = this.mR1;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                }
                LinearLayout linearLayout6 = this.mR3;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(8);
                }
                Button button17 = this.mIBtnSwitch;
                if (button17 != null) {
                    button17.setVisibility(0);
                }
                Button button18 = this.mIBtnParkingGuide;
                if (button18 != null) {
                    button18.setVisibility(8);
                }
                Button button19 = this.mIBtnStart;
                if (button19 != null) {
                    button19.setVisibility(8);
                }
                Button button20 = this.mIBtnEnd;
                if (button20 != null) {
                    button20.setVisibility(8);
                }
                Button button21 = this.mIBtnTip;
                if (button21 != null) {
                    button21.setVisibility(8);
                }
                Button button22 = this.mIBtnRet;
                if (button22 != null) {
                    button22.setVisibility(8);
                }
                Button button23 = this.mIBtnXia;
                if (button23 != null) {
                    button23.setVisibility(8);
                }
                CheckBox checkBox14 = this.mIBtnMangqu;
                if (checkBox14 != null) {
                    checkBox14.setVisibility(8);
                }
                CheckBox checkBox15 = this.mIBtnParkingMode;
                if (checkBox15 != null) {
                    checkBox15.setVisibility(0);
                }
                CheckBox checkBox16 = this.mIBtnParkingH;
                if (checkBox16 != null) {
                    checkBox16.setVisibility(8);
                }
                break;
            case 4:
                LinearLayout linearLayout7 = this.mR1;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                LinearLayout linearLayout8 = this.mR3;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(8);
                }
                Button button24 = this.mIBtnSwitch;
                if (button24 != null) {
                    button24.setVisibility(0);
                }
                Button button25 = this.mIBtnParkingGuide;
                if (button25 != null) {
                    button25.setVisibility(8);
                }
                Button button26 = this.mIBtnStart;
                if (button26 != null) {
                    button26.setVisibility(8);
                }
                Button button27 = this.mIBtnEnd;
                if (button27 != null) {
                    button27.setVisibility(8);
                }
                Button button28 = this.mIBtnTip;
                if (button28 != null) {
                    button28.setVisibility(8);
                }
                Button button29 = this.mIBtnRet;
                if (button29 != null) {
                    button29.setVisibility(8);
                }
                Button button30 = this.mIBtnXia;
                if (button30 != null) {
                    button30.setVisibility(8);
                }
                CheckBox checkBox17 = this.mIBtnMangqu;
                if (checkBox17 != null) {
                    checkBox17.setVisibility(8);
                }
                CheckBox checkBox18 = this.mIBtnParkingMode;
                if (checkBox18 != null) {
                    checkBox18.setVisibility(0);
                }
                CheckBox checkBox19 = this.mIBtnParkingH;
                if (checkBox19 != null) {
                    checkBox19.setVisibility(8);
                }
                break;
            case 5:
                LinearLayout linearLayout9 = this.mR1;
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(8);
                }
                LinearLayout linearLayout10 = this.mR3;
                if (linearLayout10 != null) {
                    linearLayout10.setVisibility(8);
                }
                Button button31 = this.mIBtnSwitch;
                if (button31 != null) {
                    button31.setVisibility(0);
                }
                Button button32 = this.mIBtnParkingGuide;
                if (button32 != null) {
                    button32.setVisibility(8);
                }
                Button button33 = this.mIBtnStart;
                if (button33 != null) {
                    button33.setVisibility(8);
                }
                Button button34 = this.mIBtnEnd;
                if (button34 != null) {
                    button34.setVisibility(8);
                }
                Button button35 = this.mIBtnTip;
                if (button35 != null) {
                    button35.setVisibility(8);
                }
                Button button36 = this.mIBtnRet;
                if (button36 != null) {
                    button36.setVisibility(8);
                }
                Button button37 = this.mIBtnXia;
                if (button37 != null) {
                    button37.setVisibility(8);
                }
                CheckBox checkBox20 = this.mIBtnMangqu;
                if (checkBox20 != null) {
                    checkBox20.setVisibility(0);
                }
                CheckBox checkBox21 = this.mIBtnParkingMode;
                if (checkBox21 != null) {
                    checkBox21.setVisibility(0);
                }
                CheckBox checkBox22 = this.mIBtnParkingH;
                if (checkBox22 != null) {
                    checkBox22.setVisibility(8);
                }
                break;
            case 6:
                LinearLayout linearLayout11 = this.mR1;
                if (linearLayout11 != null) {
                    linearLayout11.setVisibility(8);
                }
                LinearLayout linearLayout12 = this.mR3;
                if (linearLayout12 != null) {
                    linearLayout12.setVisibility(0);
                }
                Button button38 = this.mIBtnSwitch;
                if (button38 != null) {
                    button38.setVisibility(8);
                }
                Button button39 = this.mIBtnParkingGuide;
                if (button39 != null) {
                    button39.setVisibility(8);
                }
                Button button40 = this.mIBtnStart;
                if (button40 != null) {
                    button40.setVisibility(8);
                }
                Button button41 = this.mIBtnEnd;
                if (button41 != null) {
                    button41.setVisibility(0);
                }
                Button button42 = this.mIBtnTip;
                if (button42 != null) {
                    button42.setVisibility(0);
                }
                Button button43 = this.mIBtnRet;
                if (button43 != null) {
                    button43.setVisibility(8);
                }
                Button button44 = this.mIBtnXia;
                if (button44 != null) {
                    button44.setVisibility(8);
                }
                CheckBox checkBox23 = this.mIBtnMangqu;
                if (checkBox23 != null) {
                    checkBox23.setVisibility(8);
                }
                CheckBox checkBox24 = this.mIBtnParkingMode;
                if (checkBox24 != null) {
                    checkBox24.setVisibility(8);
                }
                CheckBox checkBox25 = this.mIBtnParkingH;
                if (checkBox25 != null) {
                    checkBox25.setVisibility(8);
                }
                break;
            case 7:
                LinearLayout linearLayout13 = this.mR1;
                if (linearLayout13 != null) {
                    linearLayout13.setVisibility(0);
                }
                LinearLayout linearLayout14 = this.mR3;
                if (linearLayout14 != null) {
                    linearLayout14.setVisibility(8);
                }
                Button button45 = this.mIBtnSwitch;
                if (button45 != null) {
                    button45.setVisibility(8);
                }
                Button button46 = this.mIBtnParkingGuide;
                if (button46 != null) {
                    button46.setVisibility(8);
                }
                Button button47 = this.mIBtnStart;
                if (button47 != null) {
                    button47.setVisibility(0);
                }
                Button button48 = this.mIBtnEnd;
                if (button48 != null) {
                    button48.setVisibility(0);
                }
                Button button49 = this.mIBtnTip;
                if (button49 != null) {
                    button49.setVisibility(0);
                }
                Button button50 = this.mIBtnRet;
                if (button50 != null) {
                    button50.setVisibility(8);
                }
                Button button51 = this.mIBtnXia;
                if (button51 != null) {
                    button51.setVisibility(8);
                }
                CheckBox checkBox26 = this.mIBtnMangqu;
                if (checkBox26 != null) {
                    checkBox26.setVisibility(8);
                }
                CheckBox checkBox27 = this.mIBtnParkingMode;
                if (checkBox27 != null) {
                    checkBox27.setVisibility(8);
                }
                CheckBox checkBox28 = this.mIBtnParkingH;
                if (checkBox28 != null) {
                    checkBox28.setVisibility(8);
                }
                break;
            case 8:
                LinearLayout linearLayout15 = this.mR1;
                if (linearLayout15 != null) {
                    linearLayout15.setVisibility(8);
                }
                LinearLayout linearLayout16 = this.mR3;
                if (linearLayout16 != null) {
                    linearLayout16.setVisibility(8);
                }
                Button button52 = this.mIBtnSwitch;
                if (button52 != null) {
                    button52.setVisibility(0);
                }
                Button button53 = this.mIBtnParkingGuide;
                if (button53 != null) {
                    button53.setVisibility(8);
                }
                Button button54 = this.mIBtnStart;
                if (button54 != null) {
                    button54.setVisibility(8);
                }
                Button button55 = this.mIBtnEnd;
                if (button55 != null) {
                    button55.setVisibility(0);
                }
                Button button56 = this.mIBtnTip;
                if (button56 != null) {
                    button56.setVisibility(8);
                }
                Button button57 = this.mIBtnRet;
                if (button57 != null) {
                    button57.setVisibility(0);
                }
                Button button58 = this.mIBtnXia;
                if (button58 != null) {
                    button58.setVisibility(8);
                }
                CheckBox checkBox29 = this.mIBtnMangqu;
                if (checkBox29 != null) {
                    checkBox29.setVisibility(8);
                }
                CheckBox checkBox30 = this.mIBtnParkingMode;
                if (checkBox30 != null) {
                    checkBox30.setVisibility(8);
                }
                CheckBox checkBox31 = this.mIBtnParkingH;
                if (checkBox31 != null) {
                    checkBox31.setVisibility(8);
                }
                break;
        }
    }

    public void refreshF150Car360(byte[] data) {
        CheckBox checkBox;
        CheckBox checkBox2;
        CheckBox checkBox3;
        CheckBox checkBox4;
        if (this.bSimple360Switch) {
            refreshSimple360Switch(data);
        }
        if (data.length < 4) {
            return;
        }
        View[] viewArr = {this.mLiRearView, this.mLiFrontView, this.mChkAdd, this.mChkSub, this.mChkExit, this.mChkRearBottomView, this.mChkLeftRightTurnView, this.mChkLeft, this.mChkRight, this.mChkWheelTurn};
        for (int i = 0; i < 10; i++) {
            if (viewArr[i] != null) {
                viewArr[i].setVisibility(8);
            }
        }
        CheckBox[] checkBoxArr = {this.mChkRearViewAndAllView, this.mChkRearView, this.mChkRearLeftRightView, this.mChkCarGoView, this.mChkAUXView, this.mChkLeftRightView, this.mChkFrontViewAndAllView, this.mChkFrontView, this.mChkFrontLeftRightView, this.mChkFrontCarGoView, this.mChkFrontAUXView, this.mChkExit, this.mChkAdd, this.mChkSub, this.mChkLeftRightTurnView, this.mChkRearBottomView, this.mChkLeft, this.mChkRight, this.mChkWheelTurn};
        for (int i2 = 0; i2 < 19; i2++) {
            if (checkBoxArr[i2] != null) {
                checkBoxArr[i2].setChecked(false);
            }
        }
        switch (data[4] & 255) {
            case 4:
                this.mInCarGo = false;
                this.mInRearViewF150 = true;
                LinearLayout linearLayout = this.mLiRearView;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                CheckBox checkBox5 = this.mChkAdd;
                if (checkBox5 != null) {
                    checkBox5.setVisibility(0);
                }
                CheckBox checkBox6 = this.mChkRearViewAndAllView;
                if (checkBox6 != null) {
                    checkBox6.setChecked(true);
                }
                break;
            case 5:
                this.mInCarGo = false;
                this.mInRearViewF150 = true;
                LinearLayout linearLayout2 = this.mLiRearView;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                CheckBox checkBox7 = this.mChkAdd;
                if (checkBox7 != null) {
                    checkBox7.setVisibility(0);
                }
                CheckBox checkBox8 = this.mChkRearView;
                if (checkBox8 != null) {
                    checkBox8.setChecked(true);
                }
                break;
            case 6:
                this.mInCarGo = false;
                this.mInRearViewF150 = true;
                LinearLayout linearLayout3 = this.mLiRearView;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                CheckBox checkBox9 = this.mChkRearLeftRightView;
                if (checkBox9 != null) {
                    checkBox9.setChecked(true);
                }
                break;
            case 7:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                LinearLayout linearLayout4 = this.mLiFrontView;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                CheckBox checkBox10 = this.mChkFrontViewAndAllView;
                if (checkBox10 != null) {
                    checkBox10.setChecked(true);
                }
                break;
            case 8:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                LinearLayout linearLayout5 = this.mLiFrontView;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                CheckBox checkBox11 = this.mChkFrontView;
                if (checkBox11 != null) {
                    checkBox11.setChecked(true);
                }
                break;
            case 9:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                LinearLayout linearLayout6 = this.mLiFrontView;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                CheckBox checkBox12 = this.mChkFrontLeftRightView;
                if (checkBox12 != null) {
                    checkBox12.setChecked(true);
                }
                break;
            case 10:
                this.mInCarGo = false;
                this.mInRearViewF150 = true;
                LinearLayout linearLayout7 = this.mLiRearView;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(0);
                }
                CheckBox checkBox13 = this.mChkSub;
                if (checkBox13 != null) {
                    checkBox13.setVisibility(0);
                }
                CheckBox checkBox14 = this.mChkRearView;
                if (checkBox14 != null) {
                    checkBox14.setChecked(true);
                }
                break;
            case 11:
                this.mInCarGo = true;
                if (this.mInRearViewF150) {
                    LinearLayout linearLayout8 = this.mLiRearView;
                    if (linearLayout8 != null) {
                        linearLayout8.setVisibility(0);
                    }
                    CheckBox checkBox15 = this.mChkCarGoView;
                    if (checkBox15 != null) {
                        checkBox15.setChecked(true);
                    }
                    CheckBox checkBox16 = this.mChkAdd;
                    if (checkBox16 != null) {
                        checkBox16.setVisibility(0);
                    }
                } else {
                    LinearLayout linearLayout9 = this.mLiFrontView;
                    if (linearLayout9 != null) {
                        linearLayout9.setVisibility(0);
                    }
                    CheckBox checkBox17 = this.mChkFrontCarGoView;
                    if (checkBox17 != null) {
                        checkBox17.setChecked(true);
                    }
                }
                break;
            case 12:
                this.mInCarGo = true;
                if (this.mInRearViewF150) {
                    LinearLayout linearLayout10 = this.mLiRearView;
                    if (linearLayout10 != null) {
                        linearLayout10.setVisibility(0);
                    }
                    CheckBox checkBox18 = this.mChkSub;
                    if (checkBox18 != null) {
                        checkBox18.setVisibility(0);
                    }
                    CheckBox checkBox19 = this.mChkCarGoView;
                    if (checkBox19 != null) {
                        checkBox19.setChecked(true);
                    }
                } else {
                    LinearLayout linearLayout11 = this.mLiFrontView;
                    if (linearLayout11 != null) {
                        linearLayout11.setVisibility(0);
                    }
                    CheckBox checkBox20 = this.mChkFrontCarGoView;
                    if (checkBox20 != null) {
                        checkBox20.setChecked(true);
                    }
                }
                break;
            case 13:
                if (this.mInRearViewF150) {
                    LinearLayout linearLayout12 = this.mLiRearView;
                    if (linearLayout12 != null) {
                        linearLayout12.setVisibility(0);
                    }
                    CheckBox checkBox21 = this.mChkAUXView;
                    if (checkBox21 != null) {
                        checkBox21.setChecked(true);
                    }
                } else {
                    LinearLayout linearLayout13 = this.mLiFrontView;
                    if (linearLayout13 != null) {
                        linearLayout13.setVisibility(0);
                    }
                    CheckBox checkBox22 = this.mChkFrontAUXView;
                    if (checkBox22 != null) {
                        checkBox22.setChecked(true);
                    }
                }
                break;
            case 14:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                CheckBox checkBox23 = this.mChkExit;
                if (checkBox23 != null) {
                    checkBox23.setVisibility(0);
                }
                CheckBox checkBox24 = this.mChkRearBottomView;
                if (checkBox24 != null) {
                    checkBox24.setVisibility(0);
                }
                if ((data[3] & 16) > 0 && (checkBox4 = this.mChkLeft) != null) {
                    checkBox4.setVisibility(0);
                }
                if ((data[3] & 8) > 0 && (checkBox3 = this.mChkRight) != null) {
                    checkBox3.setVisibility(0);
                }
                if ((data[3] & 4) > 0 && (checkBox2 = this.mChkSub) != null) {
                    checkBox2.setVisibility(0);
                }
                if ((data[3] & 2) > 0 && (checkBox = this.mChkAdd) != null) {
                    checkBox.setVisibility(0);
                    break;
                }
                break;
            case 15:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                CheckBox checkBox25 = this.mChkExit;
                if (checkBox25 != null) {
                    checkBox25.setVisibility(0);
                }
                CheckBox checkBox26 = this.mChkLeftRightTurnView;
                if (checkBox26 != null) {
                    checkBox26.setVisibility(0);
                }
                CheckBox checkBox27 = this.mChkWheelTurn;
                if (checkBox27 != null) {
                    checkBox27.setVisibility(0);
                }
                break;
            case 16:
                this.mInCarGo = false;
                this.mInRearViewF150 = false;
                CheckBox checkBox28 = this.mChkExit;
                if (checkBox28 != null) {
                    checkBox28.setVisibility(0);
                }
                CheckBox checkBox29 = this.mChkLeftRightTurnView;
                if (checkBox29 != null) {
                    checkBox29.setVisibility(0);
                }
                CheckBox checkBox30 = this.mChkRearBottomView;
                if (checkBox30 != null) {
                    checkBox30.setVisibility(0);
                }
                break;
        }
    }

    public void refreshXFYTule360(byte[] data) {
        boolean z;
        if (this.mContext == null || this.mBackcarView == null) {
            return;
        }
        if (this.mAirSupplierID == 25 && this.mCarType == 282) {
            return;
        }
        if (this.mCustomerType == 53 && this.b360Enable && this.mCarYear == 1 && this.mLogoType == 211) {
            refreshGongyang19Camera_Siyi(data);
            return;
        }
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.radar_switch_Tule);
        View viewFindViewById = this.mBackcarView.findViewById(R.id.ImgAngle);
        int recordInteger = this.mProvider.getRecordInteger("Sys_Tule_XFY_Backcar_state", 0);
        Log.i(TAG, "iBackCarStatus = " + recordInteger);
        if (recordInteger == 1) {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.houfang);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.drawable.qianfang);
        }
        if (data == null || data.length <= 3 || this.mContext == null) {
            z = false;
        } else if ((data[3] & 64) > 0) {
            this.bRadarStatus = true;
            z = true;
        } else {
            this.bRadarStatus = false;
            z = false;
        }
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
    }

    public void refreshTule360(byte[] data) {
        if ((this.mCarType == 191 || this.mCarType == 190) && this.mAirSupplierID == 17) {
            refreshBenzML360_LZ(data);
            return;
        }
        if (this.mContext == null || this.mBackcarView == null || this.mCarType != 251) {
            return;
        }
        View viewFindViewById = this.mBackcarView.findViewById(R.id.PathFinder360);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.ChkFrontFull);
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.ChkFrontRight);
        CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.ChkRearFull);
        CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.ChkHorizontalFull);
        CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.ChkVerticalFull);
        int i = (data == null || data.length <= 3 || this.mContext == null) ? 0 : data[3] & 255;
        if (checkBox != null) {
            checkBox.setChecked(i == 1);
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(i == 2);
        }
        if (checkBox3 != null) {
            checkBox3.setChecked(i == 3);
        }
        if (checkBox4 != null) {
            checkBox4.setChecked(i == 4);
        }
        if (checkBox5 != null) {
            checkBox5.setChecked(i == 5);
        }
    }

    public void refreshIX45_360(byte[] ix45Data) {
        String string;
        String string2;
        if (this.mBackcarView == null || ix45Data.length < 5) {
            return;
        }
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
            refreshIX45_360_BNR(ix45Data);
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.mBackcarView.findViewById(R.id.reIX45_awm);
        this.mReIX45_awm = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        int[] iArr = {R.id.BtnRear360, R.id.BtnRearView, R.id.BtnRearLeftView, R.id.BtnRearRightView, R.id.BtnRear360Set, R.id.BtnRear360_small, R.id.BtnRearView_small, R.id.BtnRearLeftView_small, R.id.BtnRearRightView_small, R.id.BtnRear360Set_small, R.id.BtnFront360, R.id.BtnFrontView, R.id.BtnFrontLeftView, R.id.BtnFrontRightView, R.id.BtnFront360Set, R.id.BtnFront360_small, R.id.BtnFrontView_small, R.id.BtnFrontLeftView_small, R.id.BtnFrontRightView_small, R.id.BtnFront360Set_small};
        for (int i = 0; i < 20; i++) {
            CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
        }
        View[] viewArr = {this.mLiRearFull, this.mLiRear, this.mLiFront, this.mLiFrontFull};
        for (int i2 = 0; i2 < 4; i2++) {
            if (viewArr[i2] != null) {
                viewArr[i2].setVisibility(8);
            }
        }
        int i3 = ix45Data[3] & 15;
        if ((ix45Data[3] & 64) > 0) {
            if (i3 == 1) {
                LinearLayout linearLayout = this.mLiRear;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRear360_small);
                if (checkBox2 != null) {
                    checkBox2.setChecked(true);
                }
            } else if (i3 == 2) {
                LinearLayout linearLayout2 = this.mLiRearFull;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearView);
                if (checkBox3 != null) {
                    checkBox3.setChecked(true);
                }
            } else if (i3 == 3) {
                LinearLayout linearLayout3 = this.mLiRear;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearLeftView_small);
                if (checkBox4 != null) {
                    checkBox4.setChecked(true);
                }
            } else if (i3 == 4) {
                LinearLayout linearLayout4 = this.mLiRear;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearRightView_small);
                if (checkBox5 != null) {
                    checkBox5.setChecked(true);
                }
            }
        } else if ((ix45Data[3] & 128) > 0) {
            if (i3 == 5) {
                LinearLayout linearLayout5 = this.mLiFront;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                CheckBox checkBox6 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFront360_small);
                if (checkBox6 != null) {
                    checkBox6.setChecked(true);
                }
            } else if (i3 == 6) {
                LinearLayout linearLayout6 = this.mLiFrontFull;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                CheckBox checkBox7 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontView);
                if (checkBox7 != null) {
                    checkBox7.setChecked(true);
                }
            } else if (i3 == 7) {
                LinearLayout linearLayout7 = this.mLiFront;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(0);
                }
                CheckBox checkBox8 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontLeftView_small);
                if (checkBox8 != null) {
                    checkBox8.setChecked(true);
                }
            } else if (i3 == 8) {
                LinearLayout linearLayout8 = this.mLiFront;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(0);
                }
                CheckBox checkBox9 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontRightView_small);
                if (checkBox9 != null) {
                    checkBox9.setChecked(true);
                }
            }
        }
        if ((ix45Data[4] & 128) > 0) {
            string = this.mContext.getString(R.string.lbl_on);
        } else {
            string = this.mContext.getString(R.string.lbl_off);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet0_ix45, string);
        if ((ix45Data[4] & 64) > 0) {
            string2 = this.mContext.getString(R.string.lbl_on);
        } else {
            string2 = this.mContext.getString(R.string.lbl_off);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet1_ix45, string2);
        int i4 = (ix45Data[4] >> 3) & 3;
        this.mIX45set1 = i4;
        if (i4 == 0) {
            string2 = this.mContext.getString(R.string.lbl_all_views);
        } else if (i4 == 1) {
            string2 = this.mContext.getString(R.string.lbl_only_later);
        } else if (i4 == 2) {
            string2 = this.mContext.getString(R.string.lbl_rear_left);
        } else if (i4 == 3) {
            string2 = this.mContext.getString(R.string.lbl_rear_right);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet2_ix45, string2);
        int i5 = ix45Data[4] & 3;
        this.mIX45set2 = i5;
        if (i5 == 0) {
            string2 = this.mContext.getString(R.string.lbl_all_views);
        } else if (i5 == 1) {
            string2 = this.mContext.getString(R.string.lbl_front_only_camera);
        } else if (i5 == 2) {
            string2 = this.mContext.getString(R.string.lbl_front_left);
        } else if (i5 == 3) {
            string2 = this.mContext.getString(R.string.lbl_front_right);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet3_ix45, string2);
    }

    public void refreshIX45_360_BNR(byte[] ix45Data) {
        String string;
        String string2;
        View view = this.mBackcarView;
        if (view == null || ix45Data.length < 5) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.reIX45_awm);
        this.mReIX45_awm = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        int[] iArr = {R.id.BtnRear360, R.id.BtnRearView, R.id.BtnRearLeftView, R.id.BtnRearRightView, R.id.BtnRear360Set, R.id.BtnRear360_small, R.id.BtnRearView_small, R.id.BtnRearLeftView_small, R.id.BtnRearRightView_small, R.id.BtnRear360Set_small, R.id.BtnFront360, R.id.BtnFrontView, R.id.BtnFrontLeftView, R.id.BtnFrontRightView, R.id.BtnFront360Set, R.id.BtnFront360_small, R.id.BtnFrontView_small, R.id.BtnFrontLeftView_small, R.id.BtnFrontRightView_small, R.id.BtnFront360Set_small};
        for (int i = 0; i < 20; i++) {
            CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setChecked(false);
            }
        }
        View[] viewArr = {this.mLiRearFull, this.mLiRear, this.mLiFront, this.mLiFrontFull};
        for (int i2 = 0; i2 < 4; i2++) {
            if (viewArr[i2] != null) {
                viewArr[i2].setVisibility(8);
            }
        }
        int i3 = ix45Data[3] & 3;
        Log.i(TAG, "refreshIX45_360_BNR num: " + i3);
        if ((ix45Data[3] & 128) > 0) {
            if (i3 == 0) {
                LinearLayout linearLayout = this.mLiRear;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRear360_small);
                if (checkBox2 != null) {
                    checkBox2.setChecked(true);
                }
            } else if (i3 == 1) {
                LinearLayout linearLayout2 = this.mLiRearFull;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearView);
                if (checkBox3 != null) {
                    checkBox3.setChecked(true);
                }
            } else if (i3 == 2) {
                LinearLayout linearLayout3 = this.mLiRear;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearLeftView_small);
                if (checkBox4 != null) {
                    checkBox4.setChecked(true);
                }
            } else if (i3 == 3) {
                LinearLayout linearLayout4 = this.mLiRear;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnRearRightView_small);
                if (checkBox5 != null) {
                    checkBox5.setChecked(true);
                }
            }
        }
        if ((ix45Data[4] & 128) > 0) {
            string = this.mContext.getString(R.string.lbl_on);
        } else {
            string = this.mContext.getString(R.string.lbl_off);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet0_ix45, string);
        if ((ix45Data[4] & 64) > 0) {
            string2 = this.mContext.getString(R.string.lbl_on);
        } else {
            string2 = this.mContext.getString(R.string.lbl_off);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet1_ix45, string2);
        this.mIX45set1 = ix45Data[4] & 3;
        Log.i(TAG, "refreshIX45_360_BNR mIX45set1: " + this.mIX45set1);
        int i4 = this.mIX45set1;
        if (i4 == 0) {
            string2 = this.mContext.getString(R.string.lbl_only_later);
        } else if (i4 == 1) {
            string2 = this.mContext.getString(R.string.lbl_rear_left);
        } else if (i4 == 2) {
            string2 = this.mContext.getString(R.string.lbl_rear_right);
        } else if (i4 == 3) {
            string2 = this.mContext.getString(R.string.lbl_all_views);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet2_ix45, string2);
        this.mIX45set2 = (ix45Data[4] >> 2) & 3;
        Log.i(TAG, "refreshIX45_360_BNR mIX45set2: " + this.mIX45set2);
        int i5 = this.mIX45set2;
        if (i5 == 0) {
            string2 = this.mContext.getString(R.string.lbl_front_only_camera);
        } else if (i5 == 1) {
            string2 = this.mContext.getString(R.string.lbl_front_left);
        } else if (i5 == 2) {
            string2 = this.mContext.getString(R.string.lbl_front_right);
        } else if (i5 == 3) {
            string2 = this.mContext.getString(R.string.lbl_all_views);
        }
        refreshTextView(this.mBackcarView, R.id.ZhongkongSet3_ix45, string2);
    }

    public void refreshTextView(View v, int id, String str) {
        TextView textView;
        if (v == null || (textView = (TextView) v.findViewById(id)) == null) {
            return;
        }
        textView.setText(str);
    }

    public void refreshBenzML360_LZ(byte[] data) {
        Log.i(TAG, "refreshBenzML360_LZ: " + EventUtils.bytesToHexString(data));
        if (this.mContext == null || this.mBackcarView == null || data == null || data.length < 3) {
            return;
        }
        setViewShow(R.id.lytBenzMLCamera, true);
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearView_BenzML);
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearViewZoom_BenzML);
        CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearLeftRight_BenzML);
        CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontLeftRight_BenzML);
        CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontViewZoom_BenzML);
        CheckBox checkBox6 = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontView_BenzML);
        CheckBox checkBox7 = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearFullScreen_BenzML);
        CheckBox checkBox8 = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontFullScreen_BenzML);
        Button button = (Button) this.mBackcarView.findViewById(R.id.btnFullCameraBenzML);
        int i = data[3] & 255;
        this.iBenzMLCamera = i;
        if (checkBox != null) {
            checkBox.setChecked(i == 1);
        }
        if (checkBox7 != null) {
            checkBox7.setChecked(i == 2);
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(i == 3);
        }
        if (checkBox3 != null) {
            checkBox3.setChecked(i == 4);
        }
        if (checkBox4 != null) {
            checkBox4.setChecked(i == 5);
        }
        if (checkBox5 != null) {
            checkBox5.setChecked(i == 6);
        }
        if (checkBox6 != null) {
            checkBox6.setChecked(i == 7);
        }
        if (checkBox8 != null) {
            checkBox8.setChecked(i == 8);
        }
        if (i == 2 || i == 8) {
            setViewShow(R.id.layCameraBenzML, false);
            setViewShow(R.id.layCameraFullBenzML, true);
            if (i == 2) {
                setViewShow(R.id.chkRearFullScreen_BenzML, true);
                setViewShow(R.id.chkFrontFullScreen_BenzML, false);
            } else {
                setViewShow(R.id.chkRearFullScreen_BenzML, false);
                setViewShow(R.id.chkFrontFullScreen_BenzML, true);
            }
        } else {
            setViewShow(R.id.layCameraBenzML, true);
            setViewShow(R.id.layCameraFullBenzML, false);
        }
        if (i == 1 || i == 3 || i == 4) {
            setViewShow(R.id.LayCamera1BenzML, true);
            setViewShow(R.id.LayCamera2BenzML, false);
        } else if (i >= 5 && i <= 7) {
            setViewShow(R.id.LayCamera1BenzML, false);
            setViewShow(R.id.LayCamera2BenzML, true);
        }
        if (button != null) {
            if (i == 1 || i == 7) {
                button.setTextColor(R.drawable.clr_menu_btn_blue_white);
            } else {
                button.setTextColor(-7431789);
            }
        }
    }

    public void setViewShow(int ID, boolean bShow) {
        View viewFindViewById;
        View view = this.mBackcarView;
        if (view == null || (viewFindViewById = view.findViewById(ID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(4);
        }
    }

    public void refreshF150CamZoom(byte[] data) {
        Log.i(TAG, "refreshF150CamZoom: " + EventUtils.bytesToHexString(data));
        if (data.length < 7 || this.mContext == null || this.mBackcarView == null || this.bSimple360Switch) {
            return;
        }
        if (this.mCarYear == 1 && (this.mCarType == 162 || this.mCarType == 161)) {
            return;
        }
        View viewFindViewById = this.mBackcarView.findViewById(R.id.reF150_13);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.chkCamZoom);
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.chkCamZoomOut);
        if ((data[6] & 64) > 0) {
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            if (checkBox2 != null) {
                checkBox2.setVisibility(0);
                return;
            }
            return;
        }
        if (checkBox != null) {
            checkBox.setVisibility(0);
        }
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
    }

    public void refreshSimple360Switch(byte[] data) {
        if (data.length < 6 || this.mContext == null || this.mBackcarView == null) {
            return;
        }
        Log.i(TAG, "refreshSimple360Switch: " + EventUtils.bytesToHexString(data));
        View viewFindViewById = this.mBackcarView.findViewById(R.id.lytSimple360Pane);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.mReF150;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.chkFrontCamera);
        if ((data[5] & 255) == 1) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
        } else if (checkBox != null) {
            checkBox.setChecked(false);
        }
        if (isFord()) {
            if ((data[4] & 32) <= 0) {
                if (checkBox != null) {
                    checkBox.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox != null) {
                    checkBox.setClickable(false);
                }
            } else if (checkBox != null) {
                checkBox.setClickable(true);
            }
        }
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.chkLeftCamera);
        if ((data[5] & 255) == 3) {
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
        } else if (checkBox2 != null) {
            checkBox2.setChecked(false);
        }
        if (isFord()) {
            if ((8 & data[4]) <= 0) {
                if (checkBox2 != null) {
                    checkBox2.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox2 != null) {
                    checkBox2.setClickable(false);
                }
            } else if (checkBox2 != null) {
                checkBox2.setClickable(true);
            }
        }
        CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.chkRightCamera);
        if ((data[5] & 255) == 4) {
            if (checkBox3 != null) {
                checkBox3.setChecked(true);
            }
        } else if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        if (isFord()) {
            if ((data[4] & 4) <= 0) {
                if (checkBox3 != null) {
                    checkBox3.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox3 != null) {
                    checkBox3.setClickable(false);
                }
            } else if (checkBox3 != null) {
                checkBox3.setClickable(true);
            }
        }
        CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.chkRearCamera);
        if ((data[5] & 255) == 2) {
            if (checkBox4 != null) {
                checkBox4.setChecked(true);
            }
        } else if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        if (isFord()) {
            if ((data[4] & 16) <= 0) {
                if (checkBox4 != null) {
                    checkBox4.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox4 != null) {
                    checkBox4.setClickable(false);
                }
            } else if (checkBox4 != null) {
                checkBox4.setClickable(true);
            }
        }
        CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.chkCargo);
        if ((data[5] & 255) == 5) {
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
        } else if (checkBox5 != null) {
            checkBox5.setChecked(false);
        }
        if (isFord()) {
            if ((data[4] & 2) <= 0) {
                if (checkBox5 != null) {
                    checkBox5.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox5 != null) {
                    checkBox5.setClickable(false);
                }
            } else if (checkBox5 != null) {
                checkBox5.setClickable(true);
            }
        }
        CheckBox checkBox6 = (CheckBox) this.mBackcarView.findViewById(R.id.chkTrailer);
        if ((data[5] & 255) == 6) {
            if (checkBox6 != null) {
                checkBox6.setChecked(true);
            }
        } else if (checkBox6 != null) {
            checkBox6.setChecked(false);
        }
        if (isFord()) {
            if ((data[4] & 1) <= 0) {
                if (checkBox6 != null) {
                    checkBox6.setTextColor(Color.parseColor("#FF555555"));
                }
                if (checkBox6 != null) {
                    checkBox6.setClickable(false);
                }
            } else if (checkBox6 != null) {
                checkBox6.setClickable(true);
            }
        }
        CheckBox checkBox7 = (CheckBox) this.mBackcarView.findViewById(R.id.chkAux);
        if ((data[5] & 255) == 7) {
            if (checkBox7 != null) {
                checkBox7.setChecked(true);
            }
        } else if (checkBox7 != null) {
            checkBox7.setChecked(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x040d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0416  */
    /* JADX WARN: Code duplicated, block: B:138:0x041d  */
    /* JADX WARN: Code duplicated, block: B:141:0x042a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0431  */
    /* JADX WARN: Code duplicated, block: B:145:0x043d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0444  */
    /* JADX WARN: Code duplicated, block: B:149:0x0450  */
    /* JADX WARN: Code duplicated, block: B:150:0x0457  */
    /* JADX WARN: Code duplicated, block: B:153:0x0463  */
    /* JADX WARN: Code duplicated, block: B:154:0x046a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0476  */
    /* JADX WARN: Code duplicated, block: B:158:0x047d  */
    /* JADX WARN: Code duplicated, block: B:161:0x048a  */
    /* JADX WARN: Code duplicated, block: B:163:0x048e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0492  */
    /* JADX WARN: Code duplicated, block: B:167:0x0496  */
    /* JADX WARN: Code duplicated, block: B:169:0x049a  */
    /* JADX WARN: Code duplicated, block: B:170:0x049d  */
    /* JADX WARN: Code duplicated, block: B:171:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:172:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:174:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:175:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:176:0x04be  */
    /* JADX WARN: Code duplicated, block: B:177:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:178:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:179:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:180:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:181:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:182:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:183:0x0504  */
    /* JADX WARN: Code duplicated, block: B:184:0x050e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0518  */
    /* JADX WARN: Code duplicated, block: B:186:0x0522  */
    /* JADX WARN: Code duplicated, block: B:187:0x052d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0538  */
    /* JADX WARN: Code duplicated, block: B:189:0x0543  */
    /* JADX WARN: Code duplicated, block: B:190:0x054e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0559  */
    /* JADX WARN: Code duplicated, block: B:192:0x0564  */
    /* JADX WARN: Code duplicated, block: B:193:0x056f  */
    /* JADX WARN: Code duplicated, block: B:194:0x057a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0585  */
    /* JADX WARN: Code duplicated, block: B:196:0x0590  */
    /* JADX WARN: Code duplicated, block: B:197:0x059b  */
    /* JADX WARN: Code duplicated, block: B:198:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:199:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:200:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:201:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:202:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:203:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:204:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:205:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:206:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:207:0x0609  */
    /* JADX WARN: Code duplicated, block: B:208:0x0614  */
    /* JADX WARN: Code duplicated, block: B:209:0x061f  */
    /* JADX WARN: Code duplicated, block: B:210:0x062a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0635  */
    /* JADX WARN: Code duplicated, block: B:212:0x0640  */
    /* JADX WARN: Code duplicated, block: B:214:0x064d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0657 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0659  */
    /* JADX WARN: Code duplicated, block: B:219:0x0660 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0662  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    public void refreshHiworldQijun19Car360(byte[] bydata) {
        View view;
        String str;
        byte b;
        String str2;
        String string;
        Log.i(TAG, "refreshHiworldQijun19Car360 = " + EventUtils.bytesToHexString(bydata));
        if (this.mContext == null || (view = this.mBackcarView) == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.RichanQijun360);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = this.mBackcarView.findViewById(R.id.ViewTanhao);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        TextView textView = (TextView) this.mBackcarView.findViewById(R.id.TvParkingText);
        View viewFindViewById3 = this.mBackcarView.findViewById(R.id.ViewQijunAngle);
        String string2 = "";
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
            setViewShow(R.id.chkPA, false);
            setViewShow(R.id.btnCancel, false);
            setViewShow(R.id.chkStart, false);
            setViewShow(R.id.btnBackQijun, false);
            setViewShow(R.id.btnShangXia, false);
            setViewShow(R.id.btnVerticalParking, false);
            setViewShow(R.id.btnSideParking, false);
            setViewShow(R.id.View6NumKey, false);
            TextView textView2 = (TextView) this.mBackcarView.findViewById(R.id.TvFeatures);
            int i = bydata[3] & 255;
            if (i != 0) {
                if (i == 1) {
                    setViewShow(R.id.chkPA, true);
                } else if (i == 2) {
                    setViewShow(R.id.btnCancel, true);
                    setViewShow(R.id.btnVerticalParking, true);
                } else if (i == 3) {
                    setViewShow(R.id.btnCancel, true);
                    setViewShow(R.id.chkStart, true);
                    setViewShow(R.id.btnSideParking, true);
                    setViewShow(R.id.btnShangXia, true);
                } else if (i == 4) {
                    setViewShow(R.id.btnCancel, true);
                    setViewShow(R.id.chkStart, true);
                    setViewShow(R.id.btnBackQijun, true);
                    setViewShow(R.id.View6NumKey, true);
                } else if (i == 5) {
                    setViewShow(R.id.btnCancel, true);
                } else {
                    if (i == 255) {
                        str = "① Position blue box in empty target space\r\n② Red lines show limits of the system\r\n③ Push Start to initiate auto steering\r\n* No obstacle avoidance function,always check surroundings\r\n* Brake manually\r\n* Release steering wheel during auto steer";
                    }
                    if (textView2 != null) {
                        textView2.setText(str);
                    }
                    if ((bydata[4] & 4) > 0) {
                        setCheckBox(R.id.chkZuoZhuan, false);
                    } else {
                        setCheckBox(R.id.chkZuoZhuan, true);
                    }
                    if ((bydata[4] & 8) > 0) {
                        setCheckBox(R.id.chkYouZhuan, false);
                    } else {
                        setCheckBox(R.id.chkYouZhuan, true);
                    }
                    if ((bydata[4] & 16) > 0) {
                        setCheckBox(R.id.chkYouQijun, false);
                    } else {
                        setCheckBox(R.id.chkYouQijun, true);
                    }
                    if ((bydata[4] & 32) > 0) {
                        setCheckBox(R.id.chkZuoQijun, false);
                    } else {
                        setCheckBox(R.id.chkZuoQijun, true);
                    }
                    if ((bydata[4] & 64) > 0) {
                        setCheckBox(R.id.chkXiaQijun, false);
                    } else {
                        setCheckBox(R.id.chkXiaQijun, true);
                    }
                    if ((bydata[4] & 128) > 0) {
                        setCheckBox(R.id.chkShangQijun, false);
                    } else {
                        setCheckBox(R.id.chkShangQijun, true);
                    }
                    b = bydata[5];
                    if (b != 39) {
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x24);
                    } else if (b != 40) {
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x28);
                    } else if (b != 66) {
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x06);
                    } else if (b != 67) {
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x02);
                    } else if (b != 69) {
                        switch (b) {
                            case 0:
                                break;
                            case 1:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x01);
                                break;
                            case 2:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x21);
                                break;
                            case 3:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x30);
                                break;
                            case 4:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x11);
                                break;
                            case 5:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x23);
                                break;
                            case 6:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x05);
                                break;
                            case 7:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0C);
                                break;
                            case 8:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0D);
                                break;
                            case 9:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x2E);
                                break;
                            case 10:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x08);
                                break;
                            case 11:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x03);
                                break;
                            case 12:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x07);
                                break;
                            case 13:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x04);
                                break;
                            case 14:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x20);
                                break;
                            default:
                                switch (b) {
                                    case 18:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x16);
                                        break;
                                    case 19:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x12);
                                        break;
                                    case 20:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x17);
                                        break;
                                    case 21:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x1B);
                                        break;
                                    case 22:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x13);
                                        break;
                                    case 23:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x14);
                                        break;
                                    case 24:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x18);
                                        break;
                                    case 25:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x15);
                                        break;
                                    case 26:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x1C);
                                        break;
                                    case 27:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x1D);
                                        break;
                                    case 28:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x1E);
                                        break;
                                    case 29:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x19);
                                        break;
                                    default:
                                        switch (b) {
                                            case 34:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x26);
                                                break;
                                            case 35:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x22);
                                                break;
                                            case 36:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x27);
                                                break;
                                            case 37:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x2B);
                                                break;
                                            default:
                                                switch (b) {
                                                    case 76:
                                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0E);
                                                        break;
                                                    case 77:
                                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x09);
                                                        break;
                                                    case 78:
                                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0A);
                                                        break;
                                                    case 79:
                                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0F);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0B);
                    }
                    str2 = string2;
                    if (textView != null) {
                        textView.setText(str2);
                    }
                    if ((bydata[6] & 128) > 0) {
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setBackgroundResource(R.drawable.qijun_houfang);
                            return;
                        }
                        return;
                    } else {
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setBackgroundResource(R.drawable.qijun_cheqian);
                            return;
                        }
                        return;
                    }
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            str = "";
            if (textView2 != null) {
                textView2.setText(str);
            }
            if ((bydata[4] & 4) > 0) {
                setCheckBox(R.id.chkZuoZhuan, false);
            } else {
                setCheckBox(R.id.chkZuoZhuan, true);
            }
            if ((bydata[4] & 8) > 0) {
                setCheckBox(R.id.chkYouZhuan, false);
            } else {
                setCheckBox(R.id.chkYouZhuan, true);
            }
            if ((bydata[4] & 16) > 0) {
                setCheckBox(R.id.chkYouQijun, false);
            } else {
                setCheckBox(R.id.chkYouQijun, true);
            }
            if ((bydata[4] & 32) > 0) {
                setCheckBox(R.id.chkZuoQijun, false);
            } else {
                setCheckBox(R.id.chkZuoQijun, true);
            }
            if ((bydata[4] & 64) > 0) {
                setCheckBox(R.id.chkXiaQijun, false);
            } else {
                setCheckBox(R.id.chkXiaQijun, true);
            }
            if ((bydata[4] & 128) > 0) {
                setCheckBox(R.id.chkShangQijun, false);
            } else {
                setCheckBox(R.id.chkShangQijun, true);
            }
            b = bydata[5];
            if (b != 39) {
                string2 = this.mContext.getString(R.string.lbl_19qijun_0x24);
            } else if (b != 40) {
                string2 = this.mContext.getString(R.string.lbl_19qijun_0x28);
            } else if (b != 66) {
                string2 = this.mContext.getString(R.string.lbl_19qijun_0x06);
            } else if (b != 67) {
                string2 = this.mContext.getString(R.string.lbl_19qijun_0x02);
            } else if (b != 69) {
                switch (b) {
                    case 0:
                        break;
                    case 1:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x01);
                        break;
                    case 2:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x21);
                        break;
                    case 3:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x30);
                        break;
                    case 4:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x11);
                        break;
                    case 5:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x23);
                        break;
                    case 6:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x05);
                        break;
                    case 7:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0C);
                        break;
                    case 8:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x0D);
                        break;
                    case 9:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x2E);
                        break;
                    case 10:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x08);
                        break;
                    case 11:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x03);
                        break;
                    case 12:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x07);
                        break;
                    case 13:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x04);
                        break;
                    case 14:
                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x20);
                        break;
                    default:
                        switch (b) {
                            case 18:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x16);
                                break;
                            case 19:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x12);
                                break;
                            case 20:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x17);
                                break;
                            case 21:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x1B);
                                break;
                            case 22:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x13);
                                break;
                            case 23:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x14);
                                break;
                            case 24:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x18);
                                break;
                            case 25:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x15);
                                break;
                            case 26:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x1C);
                                break;
                            case 27:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x1D);
                                break;
                            case 28:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x1E);
                                break;
                            case 29:
                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x19);
                                break;
                            default:
                                switch (b) {
                                    case 34:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x26);
                                        break;
                                    case 35:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x22);
                                        break;
                                    case 36:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x27);
                                        break;
                                    case 37:
                                        string2 = this.mContext.getString(R.string.lbl_19qijun_0x2B);
                                        break;
                                    default:
                                        switch (b) {
                                            case 76:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0E);
                                                break;
                                            case 77:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x09);
                                                break;
                                            case 78:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0A);
                                                break;
                                            case 79:
                                                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0F);
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                string2 = this.mContext.getString(R.string.lbl_19qijun_0x0B);
            }
            str2 = string2;
            if (textView != null) {
                textView.setText(str2);
            }
            if ((bydata[6] & 128) > 0) {
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundResource(R.drawable.qijun_houfang);
                    return;
                }
                return;
            } else {
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundResource(R.drawable.qijun_cheqian);
                    return;
                }
                return;
            }
        }
        switch (bydata[2]) {
            case 0:
            case 16:
            case 26:
            case 31:
            case 37:
            case 41:
            case 42:
            case 44:
            case 45:
            case 47:
            default:
                string = "";
                break;
            case 1:
                string = this.mContext.getString(R.string.lbl_19qijun_0x01);
                break;
            case 2:
                string = this.mContext.getString(R.string.lbl_19qijun_0x02);
                break;
            case 3:
                string = this.mContext.getString(R.string.lbl_19qijun_0x03);
                break;
            case 4:
                string = this.mContext.getString(R.string.lbl_19qijun_0x04);
                break;
            case 5:
                string = this.mContext.getString(R.string.lbl_19qijun_0x05);
                break;
            case 6:
                string = this.mContext.getString(R.string.lbl_19qijun_0x06);
                break;
            case 7:
                string = this.mContext.getString(R.string.lbl_19qijun_0x07);
                break;
            case 8:
                string = this.mContext.getString(R.string.lbl_19qijun_0x08);
                break;
            case 9:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_shang);
                string = this.mContext.getString(R.string.lbl_19qijun_0x09);
                break;
            case 10:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_xia);
                string = this.mContext.getString(R.string.lbl_19qijun_0x0A);
                break;
            case 11:
                string = this.mContext.getString(R.string.lbl_19qijun_0x0B);
                break;
            case 12:
                string = this.mContext.getString(R.string.lbl_19qijun_0x0C);
                break;
            case 13:
                string = this.mContext.getString(R.string.lbl_19qijun_0x0D);
                break;
            case 14:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_stop);
                string = this.mContext.getString(R.string.lbl_19qijun_0x0E);
                break;
            case 15:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_stop);
                string = this.mContext.getString(R.string.lbl_19qijun_0x0F);
                break;
            case 17:
                string = this.mContext.getString(R.string.lbl_19qijun_0x11);
                break;
            case 18:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x12);
                break;
            case 19:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x13);
                break;
            case 20:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x14);
                break;
            case 21:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x15);
                break;
            case 22:
                string = this.mContext.getString(R.string.lbl_19qijun_0x16);
                break;
            case 23:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x17);
                break;
            case 24:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x18);
                break;
            case 25:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x19);
                break;
            case 27:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x1B);
                break;
            case 28:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x1C);
                break;
            case 29:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x1D);
                break;
            case 30:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x1E);
                break;
            case 32:
                string = this.mContext.getString(R.string.lbl_19qijun_0x20);
                break;
            case 33:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x21);
                break;
            case 34:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x22);
                break;
            case 35:
                string = this.mContext.getString(R.string.lbl_19qijun_0x23);
                break;
            case 36:
                string = this.mContext.getString(R.string.lbl_19qijun_0x24);
                break;
            case 38:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x26);
                break;
            case 39:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x27);
                break;
            case 40:
                string = this.mContext.getString(R.string.lbl_19qijun_0x28);
                break;
            case 43:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x2B);
                break;
            case 46:
                string = this.mContext.getString(R.string.lbl_19qijun_0x2E);
                break;
            case 48:
                setIDBackgroundResource(R.id.ViewTanhao, R.drawable.qijun_tanhao);
                string = this.mContext.getString(R.string.lbl_19qijun_0x30);
                break;
        }
        if (textView != null) {
            textView.setText(string);
        }
        setViewShow(R.id.chkPA, false);
        setViewShow(R.id.btnCancel, false);
        setViewShow(R.id.chkStart, false);
        setViewShow(R.id.btnBackQijun, false);
        setViewShow(R.id.btnShangXia, false);
        setViewShow(R.id.btnVerticalParking, false);
        setViewShow(R.id.btnSideParking, false);
        setViewShow(R.id.View6NumKey, false);
        TextView textView3 = (TextView) this.mBackcarView.findViewById(R.id.TvFeatures);
        switch (bydata[6] & 255) {
            case 1:
                setViewShow(R.id.chkPA, true);
                break;
            case 2:
                setViewShow(R.id.btnCancel, true);
                setViewShow(R.id.chkStart, true);
                setViewShow(R.id.btnSideParking, true);
                setViewShow(R.id.btnShangXia, true);
                break;
            case 3:
                setViewShow(R.id.btnCancel, true);
                setViewShow(R.id.btnVerticalParking, true);
                break;
            case 4:
                setViewShow(R.id.btnCancel, true);
                setViewShow(R.id.chkStart, true);
                setViewShow(R.id.btnBackQijun, true);
                setViewShow(R.id.View6NumKey, true);
                break;
            case 5:
                setViewShow(R.id.btnCancel, true);
                break;
            case 6:
                string2 = "① Position blue box in empty target space\r\n② Red lines show limits of the system\r\n③ Push Start to initiate auto steering\r\n* No obstacle avoidance function,always check surroundings\r\n* Brake manually\r\n* Release steering wheel during auto steer";
                break;
        }
        String str3 = string2;
        if (textView3 != null) {
            textView3.setText(str3);
        }
        if ((bydata[7] & 128) > 0) {
            setCheckBox(R.id.chkStart, false);
        } else {
            setCheckBox(R.id.chkStart, true);
        }
        if ((bydata[7] & 64) > 0) {
            setCheckBox(R.id.chkPA, false);
        } else {
            setCheckBox(R.id.chkPA, true);
        }
        if ((bydata[7] & 32) > 0) {
            setCheckBox(R.id.chkZuoZhuan, false);
        } else {
            setCheckBox(R.id.chkZuoZhuan, true);
        }
        if ((bydata[7] & 16) > 0) {
            setCheckBox(R.id.chkYouZhuan, false);
        } else {
            setCheckBox(R.id.chkYouZhuan, true);
        }
        if ((bydata[7] & 8) > 0) {
            setCheckBox(R.id.chkYouQijun, false);
        } else {
            setCheckBox(R.id.chkYouQijun, true);
        }
        if ((bydata[7] & 4) > 0) {
            setCheckBox(R.id.chkZuoQijun, false);
        } else {
            setCheckBox(R.id.chkZuoQijun, true);
        }
        if ((bydata[7] & 2) > 0) {
            setCheckBox(R.id.chkXiaQijun, false);
        } else {
            setCheckBox(R.id.chkXiaQijun, true);
        }
        if ((bydata[7] & 1) > 0) {
            setCheckBox(R.id.chkShangQijun, false);
        } else {
            setCheckBox(R.id.chkShangQijun, true);
        }
        if ((bydata[8] & 255) == 2) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(R.drawable.qijun_cheqian);
            }
        } else if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundResource(R.drawable.qijun_houfang);
        }
    }

    public void setIDBackgroundResource(int ID, int drawable) {
        View viewFindViewById;
        View view = this.mBackcarView;
        if (view == null || (viewFindViewById = view.findViewById(ID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        viewFindViewById.setBackgroundResource(drawable);
    }

    public void setCheckBox(int ID, boolean bShow) {
        CheckBox checkBox;
        View view = this.mBackcarView;
        if (view == null || (checkBox = (CheckBox) view.findViewById(ID)) == null) {
            return;
        }
        if (bShow) {
            checkBox.setChecked(false);
            checkBox.setClickable(true);
        } else {
            checkBox.setChecked(true);
            checkBox.setClickable(false);
        }
    }

    public void send360CameraKey(int ikey, int status) {
        sendVWCanData(new byte[]{-3, (byte) ikey, (byte) status});
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = -86;
        bArr[1] = 85;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = 13;
        bArr2[1] = 8;
        ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
        sendCanbusData(bArr2);
    }

    public void sendQijunXP360CameraKey(int ikey, int status) {
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, (byte) ikey, (byte) status});
    }

    public void sendUsbData(byte[] byData) {
        Log.i(TAG, "sendUsbData: " + EventUtils.bytesToHexString(byData));
        Intent intent = new Intent(EventUtils.ZXW_ACTION_USB_CAMERA);
        intent.putExtra(EventUtils.ZXW_ACTION_USB_CAMERA_DATA, byData);
        if (this.mContext != null) {
            this.mContext.sendBroadcast(intent);
        }
    }

    public void refreshXHTule360() {
        View view;
        if (this.mContext == null || (view = this.mBackcarView) == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.radar_switch_Tule);
        View viewFindViewById = this.mBackcarView.findViewById(R.id.ImgAngle);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (checkBox != null) {
            checkBox.setChecked(this.bRadarStatus);
        }
    }

    private void refreshGongyang19Camera_Siyi(byte[] byData) {
        if (byData == null || byData.length < 4) {
            return;
        }
        boolean z = (byData[3] & 255) == 1;
        boolean z2 = (byData[3] & 255) == 2;
        boolean z3 = (byData[3] & 255) == 3;
        CheckBox checkBox = (CheckBox) this.mBackcarView.findViewById(R.id.chkBackupCam);
        CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.chkCargoCam);
        CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.chkSurroundCam);
        Log.i(TAG, "bBackupCamera = " + z);
        Log.i(TAG, "bCargoCamera = " + z2);
        Log.i(TAG, "bSurroundCamera = " + z3);
        View viewFindViewById = this.mBackcarView.findViewById(R.id.layout_Siyi19Gongyang);
        if (z3) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (checkBox3 != null) {
            checkBox3.setChecked(z3);
        }
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(z2);
        }
    }

    public void SetCS95BackCarAVM360Info(int bydata) {
        Log.i(TAG, "SetCS95BackCarAVM360Info: " + bydata);
        this.iCS95AvmStatus = bydata & 15;
        View view = this.mBackcarView;
        if (view != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.car360);
            View viewFindViewById = this.mBackcarView.findViewById(R.id.layCS95AvmFull);
            Button button = (Button) this.mBackcarView.findViewById(R.id.BtnCS95AVMSinal);
            int i = this.iCS95AvmStatus;
            if (i != 0 && i != 5 && i != 6 && i != 8 && i != 9) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            if (i == 5 || i == 6 || i == 8 || i == 9) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            int i2 = this.iCS95AvmStatus;
            if (i2 == 5 || i2 == 8) {
                if (button != null) {
                    button.setText("120︒C");
                }
            } else if ((i2 == 6 || i2 == 9) && button != null) {
                button.setText("180︒C");
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    public void refreshCs95BoChe(byte[] boCheData) {
        Log.i(TAG, "refreshCs95BoChe: " + EventUtils.bytesToHexString(boCheData));
        View[] viewArr = {this.mLiTipPage1, this.mLiBoche1, this.mLiBoche2, this.mLiBoche3, this.mLiBoche4, this.mReBoche1, this.mReBoche2, this.mReWarn, this.mTvTip1, this.mTvTip2, this.mImgTip1, this.mImgBlueLeft1, this.mImgBlueLeft2, this.mImgBlueRight1, this.mImgBlueRight2, this.mImgLineLeft1, this.mImgLineLeft2, this.mImgLineRight1, this.mImgLineRight2, this.mImgCheLeft, this.mRadarLeft, this.mImgCheRight, this.mRadarRight, this.mReBoche3, this.mTvTip3, this.mImgTip2};
        for (int i = 0; i < 26; i++) {
            if (viewArr[i] != null) {
                viewArr[i].setVisibility(4);
            }
        }
        View[] viewArr2 = {this.mTvBoche1, this.mTvBoche2, this.mTvBoche3, this.mTvBoche4};
        for (int i2 = 0; i2 < 4; i2++) {
            if (viewArr2[i2] != null) {
                viewArr2[i2].setBackground(null);
            }
        }
        if (boCheData == null || boCheData.length < 5) {
            return;
        }
        byte b = boCheData[3];
        if (b == 1) {
            LinearLayout linearLayout = this.mLiTipPage1;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView = this.mTvBoche2;
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.cs95_bc_2_d);
            }
        } else if (b == 2) {
            LinearLayout linearLayout2 = this.mLiTipPage1;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView2 = this.mTvBoche1;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.cs95_bc_1_d);
            }
        } else if (b == 3) {
            LinearLayout linearLayout3 = this.mLiTipPage1;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView3 = this.mTvBoche3;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.cs95_bc_3_d);
            }
        } else {
            LinearLayout linearLayout4 = this.mLiTipPage1;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(4);
            }
        }
        byte b2 = boCheData[4];
        if (b2 == 19) {
            LinearLayout linearLayout5 = this.mLiTipPage1;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
            TextView textView4 = this.mTvTip1;
            if (textView4 != null) {
                textView4.setVisibility(0);
                this.mTvTip1.setText(R.string.lb_parking_space_found);
            }
            TextView textView5 = this.mTvTip2;
            if (textView5 != null) {
                textView5.setVisibility(0);
                this.mTvTip2.setText(R.string.lb_parallel_parking_out);
            }
            ImageView imageView = this.mImgTip1;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_r);
            }
            ImageView imageView2 = this.mImgCheRight;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else if (b2 == 50) {
            LinearLayout linearLayout6 = this.mLiTipPage1;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(4);
            }
            RelativeLayout relativeLayout = this.mReBoche3;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView textView6 = this.mTvTip3;
            if (textView6 != null) {
                textView6.setVisibility(0);
                this.mTvTip3.setText(R.string.lb_please_slow_down);
            }
            ImageView imageView3 = this.mImgTip2;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_man_xiao);
            }
        } else if (b2 != 55) {
            switch (b2) {
                case 1:
                case 5:
                    LinearLayout linearLayout7 = this.mLiTipPage1;
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(0);
                    }
                    TextView textView7 = this.mTvTip1;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_searching_for_the_right_parking_space);
                    }
                    TextView textView8 = this.mTvTip2;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_use_the_steering_signal_to_choose_your_parking_location);
                    }
                    ImageView imageView4 = this.mImgTip1;
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_zuoyou);
                    }
                    RelativeLayout relativeLayout2 = this.mReBoche2;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(0);
                    }
                    LinearLayout linearLayout8 = this.mLiBoche4;
                    if (linearLayout8 != null) {
                        linearLayout8.setVisibility(0);
                    }
                    ImageView imageView5 = this.mImgCheRight;
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    ImageView imageView6 = this.mRadarRight;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                    break;
                case 2:
                case 6:
                    LinearLayout linearLayout9 = this.mLiTipPage1;
                    if (linearLayout9 != null) {
                        linearLayout9.setVisibility(0);
                    }
                    TextView textView9 = this.mTvTip1;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_searching_for_the_left_parking_space);
                    }
                    TextView textView10 = this.mTvTip2;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_use_the_steering_signal_to_choose_your_parking_location);
                    }
                    ImageView imageView7 = this.mImgTip1;
                    if (imageView7 != null) {
                        imageView7.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_zuoyou);
                    }
                    RelativeLayout relativeLayout3 = this.mReBoche1;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setVisibility(0);
                    }
                    LinearLayout linearLayout10 = this.mLiBoche3;
                    if (linearLayout10 != null) {
                        linearLayout10.setVisibility(0);
                    }
                    ImageView imageView8 = this.mImgCheLeft;
                    if (imageView8 != null) {
                        imageView8.setVisibility(0);
                    }
                    ImageView imageView9 = this.mRadarLeft;
                    if (imageView9 != null) {
                        imageView9.setVisibility(0);
                    }
                    break;
                case 3:
                case 7:
                    LinearLayout linearLayout11 = this.mLiTipPage1;
                    if (linearLayout11 != null) {
                        linearLayout11.setVisibility(0);
                    }
                    TextView textView11 = this.mTvTip1;
                    if (textView11 != null) {
                        textView11.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_searching_for_the_right_parking_space);
                    }
                    TextView textView12 = this.mTvTip2;
                    if (textView12 != null) {
                        textView12.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_use_the_steering_signal_to_choose_your_parking_location);
                    }
                    ImageView imageView10 = this.mImgTip1;
                    if (imageView10 != null) {
                        imageView10.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_zuoyou);
                    }
                    RelativeLayout relativeLayout4 = this.mReBoche2;
                    if (relativeLayout4 != null) {
                        relativeLayout4.setVisibility(0);
                    }
                    LinearLayout linearLayout12 = this.mLiBoche2;
                    if (linearLayout12 != null) {
                        linearLayout12.setVisibility(0);
                    }
                    ImageView imageView11 = this.mImgCheRight;
                    if (imageView11 != null) {
                        imageView11.setVisibility(0);
                    }
                    ImageView imageView12 = this.mRadarRight;
                    if (imageView12 != null) {
                        imageView12.setVisibility(0);
                    }
                    break;
                case 4:
                case 8:
                    LinearLayout linearLayout13 = this.mLiTipPage1;
                    if (linearLayout13 != null) {
                        linearLayout13.setVisibility(0);
                    }
                    TextView textView13 = this.mTvTip1;
                    if (textView13 != null) {
                        textView13.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_searching_for_the_left_parking_space);
                    }
                    TextView textView14 = this.mTvTip2;
                    if (textView14 != null) {
                        textView14.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_use_the_steering_signal_to_choose_your_parking_location);
                    }
                    ImageView imageView13 = this.mImgTip1;
                    if (imageView13 != null) {
                        imageView13.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_zuoyou);
                    }
                    RelativeLayout relativeLayout5 = this.mReBoche1;
                    if (relativeLayout5 != null) {
                        relativeLayout5.setVisibility(0);
                    }
                    LinearLayout linearLayout14 = this.mLiBoche1;
                    if (linearLayout14 != null) {
                        linearLayout14.setVisibility(0);
                    }
                    ImageView imageView14 = this.mImgCheLeft;
                    if (imageView14 != null) {
                        imageView14.setVisibility(0);
                    }
                    ImageView imageView15 = this.mRadarLeft;
                    if (imageView15 != null) {
                        imageView15.setVisibility(0);
                    }
                    break;
                case 9:
                    LinearLayout linearLayout15 = this.mLiTipPage1;
                    if (linearLayout15 != null) {
                        linearLayout15.setVisibility(0);
                    }
                    TextView textView15 = this.mTvTip1;
                    if (textView15 != null) {
                        textView15.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView16 = this.mTvTip2;
                    if (textView16 != null) {
                        textView16.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_stop);
                    }
                    ImageView imageView16 = this.mImgTip1;
                    if (imageView16 != null) {
                        imageView16.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_ting);
                    }
                    RelativeLayout relativeLayout6 = this.mReBoche2;
                    if (relativeLayout6 != null) {
                        relativeLayout6.setVisibility(0);
                    }
                    LinearLayout linearLayout16 = this.mLiBoche4;
                    if (linearLayout16 != null) {
                        linearLayout16.setVisibility(0);
                    }
                    ImageView imageView17 = this.mImgCheRight;
                    if (imageView17 != null) {
                        imageView17.setVisibility(0);
                    }
                    ImageView imageView18 = this.mImgBlueRight2;
                    if (imageView18 != null) {
                        imageView18.setVisibility(0);
                    }
                    break;
                case 10:
                    LinearLayout linearLayout17 = this.mLiTipPage1;
                    if (linearLayout17 != null) {
                        linearLayout17.setVisibility(0);
                    }
                    TextView textView17 = this.mTvTip1;
                    if (textView17 != null) {
                        textView17.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView18 = this.mTvTip2;
                    if (textView18 != null) {
                        textView18.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_stop);
                    }
                    ImageView imageView19 = this.mImgTip1;
                    if (imageView19 != null) {
                        imageView19.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_ting);
                    }
                    RelativeLayout relativeLayout7 = this.mReBoche1;
                    if (relativeLayout7 != null) {
                        relativeLayout7.setVisibility(0);
                    }
                    LinearLayout linearLayout18 = this.mLiBoche3;
                    if (linearLayout18 != null) {
                        linearLayout18.setVisibility(0);
                    }
                    ImageView imageView20 = this.mImgCheLeft;
                    if (imageView20 != null) {
                        imageView20.setVisibility(0);
                    }
                    ImageView imageView21 = this.mImgBlueLeft2;
                    if (imageView21 != null) {
                        imageView21.setVisibility(0);
                    }
                    break;
                case 11:
                    LinearLayout linearLayout19 = this.mLiTipPage1;
                    if (linearLayout19 != null) {
                        linearLayout19.setVisibility(0);
                    }
                    TextView textView19 = this.mTvTip1;
                    if (textView19 != null) {
                        textView19.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView20 = this.mTvTip2;
                    if (textView20 != null) {
                        textView20.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_stop);
                    }
                    ImageView imageView22 = this.mImgTip1;
                    if (imageView22 != null) {
                        imageView22.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_ting);
                    }
                    RelativeLayout relativeLayout8 = this.mReBoche2;
                    if (relativeLayout8 != null) {
                        relativeLayout8.setVisibility(0);
                    }
                    LinearLayout linearLayout20 = this.mLiBoche2;
                    if (linearLayout20 != null) {
                        linearLayout20.setVisibility(0);
                    }
                    ImageView imageView23 = this.mImgCheRight;
                    if (imageView23 != null) {
                        imageView23.setVisibility(0);
                    }
                    ImageView imageView24 = this.mImgBlueRight1;
                    if (imageView24 != null) {
                        imageView24.setVisibility(0);
                    }
                    break;
                case 12:
                    LinearLayout linearLayout21 = this.mLiTipPage1;
                    if (linearLayout21 != null) {
                        linearLayout21.setVisibility(0);
                    }
                    TextView textView21 = this.mTvTip1;
                    if (textView21 != null) {
                        textView21.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView22 = this.mTvTip2;
                    if (textView22 != null) {
                        textView22.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_stop);
                    }
                    ImageView imageView25 = this.mImgTip1;
                    if (imageView25 != null) {
                        imageView25.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_ting);
                    }
                    RelativeLayout relativeLayout9 = this.mReBoche1;
                    if (relativeLayout9 != null) {
                        relativeLayout9.setVisibility(0);
                    }
                    LinearLayout linearLayout22 = this.mLiBoche1;
                    if (linearLayout22 != null) {
                        linearLayout22.setVisibility(0);
                    }
                    ImageView imageView26 = this.mImgCheLeft;
                    if (imageView26 != null) {
                        imageView26.setVisibility(0);
                    }
                    ImageView imageView27 = this.mImgBlueLeft1;
                    if (imageView27 != null) {
                        imageView27.setVisibility(0);
                    }
                    break;
                case 13:
                    LinearLayout linearLayout23 = this.mLiTipPage1;
                    if (linearLayout23 != null) {
                        linearLayout23.setVisibility(0);
                    }
                    TextView textView23 = this.mTvTip1;
                    if (textView23 != null) {
                        textView23.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView24 = this.mTvTip2;
                    if (textView24 != null) {
                        textView24.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_please_put_it_in_r_file);
                    }
                    ImageView imageView28 = this.mImgTip1;
                    if (imageView28 != null) {
                        imageView28.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_r);
                    }
                    RelativeLayout relativeLayout10 = this.mReBoche2;
                    if (relativeLayout10 != null) {
                        relativeLayout10.setVisibility(0);
                    }
                    LinearLayout linearLayout24 = this.mLiBoche4;
                    if (linearLayout24 != null) {
                        linearLayout24.setVisibility(0);
                    }
                    ImageView imageView29 = this.mImgCheRight;
                    if (imageView29 != null) {
                        imageView29.setVisibility(0);
                    }
                    ImageView imageView30 = this.mImgBlueRight2;
                    if (imageView30 != null) {
                        imageView30.setVisibility(0);
                    }
                    ImageView imageView31 = this.mImgLineRight2;
                    if (imageView31 != null) {
                        imageView31.setVisibility(0);
                    }
                    break;
                case 14:
                    LinearLayout linearLayout25 = this.mLiTipPage1;
                    if (linearLayout25 != null) {
                        linearLayout25.setVisibility(0);
                    }
                    TextView textView25 = this.mTvTip1;
                    if (textView25 != null) {
                        textView25.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView26 = this.mTvTip2;
                    if (textView26 != null) {
                        textView26.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_please_put_it_in_r_file);
                    }
                    ImageView imageView32 = this.mImgTip1;
                    if (imageView32 != null) {
                        imageView32.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_r);
                    }
                    RelativeLayout relativeLayout11 = this.mReBoche1;
                    if (relativeLayout11 != null) {
                        relativeLayout11.setVisibility(0);
                    }
                    LinearLayout linearLayout26 = this.mLiBoche3;
                    if (linearLayout26 != null) {
                        linearLayout26.setVisibility(0);
                    }
                    ImageView imageView33 = this.mImgCheLeft;
                    if (imageView33 != null) {
                        imageView33.setVisibility(0);
                    }
                    ImageView imageView34 = this.mImgBlueLeft2;
                    if (imageView34 != null) {
                        imageView34.setVisibility(0);
                    }
                    ImageView imageView35 = this.mImgLineLeft2;
                    if (imageView35 != null) {
                        imageView35.setVisibility(0);
                    }
                    break;
                case 15:
                    LinearLayout linearLayout27 = this.mLiTipPage1;
                    if (linearLayout27 != null) {
                        linearLayout27.setVisibility(0);
                    }
                    TextView textView27 = this.mTvTip1;
                    if (textView27 != null) {
                        textView27.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView28 = this.mTvTip2;
                    if (textView28 != null) {
                        textView28.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_please_put_it_in_r_file);
                    }
                    ImageView imageView36 = this.mImgTip1;
                    if (imageView36 != null) {
                        imageView36.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_r);
                    }
                    RelativeLayout relativeLayout12 = this.mReBoche2;
                    if (relativeLayout12 != null) {
                        relativeLayout12.setVisibility(0);
                    }
                    LinearLayout linearLayout28 = this.mLiBoche2;
                    if (linearLayout28 != null) {
                        linearLayout28.setVisibility(0);
                    }
                    ImageView imageView37 = this.mImgCheRight;
                    if (imageView37 != null) {
                        imageView37.setVisibility(0);
                    }
                    ImageView imageView38 = this.mImgBlueRight1;
                    if (imageView38 != null) {
                        imageView38.setVisibility(0);
                    }
                    ImageView imageView39 = this.mImgLineRight1;
                    if (imageView39 != null) {
                        imageView39.setVisibility(0);
                    }
                    break;
                case 16:
                    LinearLayout linearLayout29 = this.mLiTipPage1;
                    if (linearLayout29 != null) {
                        linearLayout29.setVisibility(0);
                    }
                    TextView textView29 = this.mTvTip1;
                    if (textView29 != null) {
                        textView29.setVisibility(0);
                        this.mTvTip1.setText(R.string.lb_parking_space_found);
                    }
                    TextView textView30 = this.mTvTip2;
                    if (textView30 != null) {
                        textView30.setVisibility(0);
                        this.mTvTip2.setText(R.string.lb_please_put_it_in_r_file);
                    }
                    ImageView imageView40 = this.mImgTip1;
                    if (imageView40 != null) {
                        imageView40.setVisibility(0);
                        this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_r);
                    }
                    RelativeLayout relativeLayout13 = this.mReBoche1;
                    if (relativeLayout13 != null) {
                        relativeLayout13.setVisibility(0);
                    }
                    LinearLayout linearLayout30 = this.mLiBoche1;
                    if (linearLayout30 != null) {
                        linearLayout30.setVisibility(0);
                    }
                    ImageView imageView41 = this.mImgCheLeft;
                    if (imageView41 != null) {
                        imageView41.setVisibility(0);
                    }
                    ImageView imageView42 = this.mImgBlueLeft1;
                    if (imageView42 != null) {
                        imageView42.setVisibility(0);
                    }
                    ImageView imageView43 = this.mImgLineLeft1;
                    if (imageView43 != null) {
                        imageView43.setVisibility(0);
                    }
                    break;
                default:
                    switch (b2) {
                        case 21:
                            LinearLayout linearLayout31 = this.mLiTipPage1;
                            if (linearLayout31 != null) {
                                linearLayout31.setVisibility(0);
                            }
                            TextView textView31 = this.mTvTip1;
                            if (textView31 != null) {
                                textView31.setVisibility(0);
                                this.mTvTip1.setText(R.string.lb_parking_space_found);
                            }
                            TextView textView32 = this.mTvTip2;
                            if (textView32 != null) {
                                textView32.setVisibility(0);
                                this.mTvTip2.setText(R.string.lb_use_the_steering_signal_to_choose_your_parking_location);
                            }
                            ImageView imageView44 = this.mImgTip1;
                            if (imageView44 != null) {
                                imageView44.setVisibility(0);
                                this.mImgTip1.setBackgroundResource(R.drawable.cs95_bc_zuoyou);
                            }
                            ImageView imageView45 = this.mImgCheRight;
                            if (imageView45 != null) {
                                imageView45.setVisibility(0);
                            }
                            break;
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                            LinearLayout linearLayout32 = this.mLiTipPage1;
                            if (linearLayout32 != null) {
                                linearLayout32.setVisibility(4);
                            }
                            RelativeLayout relativeLayout14 = this.mReBoche3;
                            if (relativeLayout14 != null) {
                                relativeLayout14.setVisibility(0);
                            }
                            TextView textView33 = this.mTvTip3;
                            if (textView33 != null) {
                                textView33.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_please_back_up_slowly_and_get_ready_to_stop);
                            }
                            ImageView imageView46 = this.mImgTip2;
                            if (imageView46 != null) {
                                imageView46.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_xia);
                            }
                            break;
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                            LinearLayout linearLayout33 = this.mLiTipPage1;
                            if (linearLayout33 != null) {
                                linearLayout33.setVisibility(4);
                            }
                            RelativeLayout relativeLayout15 = this.mReBoche3;
                            if (relativeLayout15 != null) {
                                relativeLayout15.setVisibility(0);
                            }
                            TextView textView34 = this.mTvTip3;
                            if (textView34 != null) {
                                textView34.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_please_move_slowly_and_get_ready_to_stop);
                            }
                            ImageView imageView47 = this.mImgTip2;
                            if (imageView47 != null) {
                                imageView47.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_shang);
                            }
                            break;
                        case 34:
                            LinearLayout linearLayout34 = this.mLiTipPage1;
                            if (linearLayout34 != null) {
                                linearLayout34.setVisibility(4);
                            }
                            RelativeLayout relativeLayout16 = this.mReBoche3;
                            if (relativeLayout16 != null) {
                                relativeLayout16.setVisibility(0);
                            }
                            TextView textView35 = this.mTvTip3;
                            if (textView35 != null) {
                                textView35.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_please_put_it_in_d);
                            }
                            ImageView imageView48 = this.mImgTip2;
                            if (imageView48 != null) {
                                imageView48.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_d_xiao);
                            }
                            break;
                        case 35:
                            LinearLayout linearLayout35 = this.mLiTipPage1;
                            if (linearLayout35 != null) {
                                linearLayout35.setVisibility(4);
                            }
                            RelativeLayout relativeLayout17 = this.mReBoche3;
                            if (relativeLayout17 != null) {
                                relativeLayout17.setVisibility(0);
                            }
                            TextView textView36 = this.mTvTip3;
                            if (textView36 != null) {
                                textView36.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_please_put_it_in_r_file);
                            }
                            ImageView imageView49 = this.mImgTip2;
                            if (imageView49 != null) {
                                imageView49.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_r_xiao);
                            }
                            break;
                        case 36:
                            LinearLayout linearLayout36 = this.mLiTipPage1;
                            if (linearLayout36 != null) {
                                linearLayout36.setVisibility(4);
                            }
                            RelativeLayout relativeLayout18 = this.mReBoche3;
                            if (relativeLayout18 != null) {
                                relativeLayout18.setVisibility(0);
                            }
                            TextView textView37 = this.mTvTip3;
                            if (textView37 != null) {
                                textView37.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_stop);
                            }
                            ImageView imageView50 = this.mImgTip2;
                            if (imageView50 != null) {
                                imageView50.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_ting_xiao);
                            }
                            break;
                        case 37:
                            LinearLayout linearLayout37 = this.mLiTipPage1;
                            if (linearLayout37 != null) {
                                linearLayout37.setVisibility(4);
                            }
                            RelativeLayout relativeLayout19 = this.mReBoche3;
                            if (relativeLayout19 != null) {
                                relativeLayout19.setVisibility(0);
                            }
                            TextView textView38 = this.mTvTip3;
                            if (textView38 != null) {
                                textView38.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_keep_braking_please_wait);
                            }
                            ImageView imageView51 = this.mImgTip2;
                            if (imageView51 != null) {
                                imageView51.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_baochishache);
                            }
                            break;
                        case 38:
                            LinearLayout linearLayout38 = this.mLiTipPage1;
                            if (linearLayout38 != null) {
                                linearLayout38.setVisibility(4);
                            }
                            RelativeLayout relativeLayout20 = this.mReBoche3;
                            if (relativeLayout20 != null) {
                                relativeLayout20.setVisibility(0);
                            }
                            TextView textView39 = this.mTvTip3;
                            if (textView39 != null) {
                                textView39.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_please_slow_down);
                            }
                            ImageView imageView52 = this.mImgTip2;
                            if (imageView52 != null) {
                                imageView52.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_man_xiao);
                            }
                            break;
                        case 39:
                            LinearLayout linearLayout39 = this.mLiTipPage1;
                            if (linearLayout39 != null) {
                                linearLayout39.setVisibility(4);
                            }
                            RelativeLayout relativeLayout21 = this.mReBoche3;
                            if (relativeLayout21 != null) {
                                relativeLayout21.setVisibility(0);
                            }
                            TextView textView40 = this.mTvTip3;
                            if (textView40 != null) {
                                textView40.setVisibility(0);
                                this.mTvTip3.setText(R.string.lb_parking_completed_please_take_over_the_steering_wheel);
                            }
                            ImageView imageView53 = this.mImgTip2;
                            if (imageView53 != null) {
                                imageView53.setVisibility(0);
                                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_wancheng);
                            }
                            break;
                    }
                    break;
            }
        } else {
            LinearLayout linearLayout40 = this.mLiTipPage1;
            if (linearLayout40 != null) {
                linearLayout40.setVisibility(4);
            }
            RelativeLayout relativeLayout22 = this.mReBoche3;
            if (relativeLayout22 != null) {
                relativeLayout22.setVisibility(0);
            }
            TextView textView41 = this.mTvTip3;
            if (textView41 != null) {
                textView41.setVisibility(0);
                this.mTvTip3.setText(R.string.lb_the_path_is_smooth_please_drive_yourself_out);
            }
            ImageView imageView54 = this.mImgTip2;
            if (imageView54 != null) {
                imageView54.setVisibility(0);
                this.mImgTip2.setBackgroundResource(R.drawable.cs95_bc_quxiao_xiao);
            }
        }
        byte b3 = boCheData[5];
        if (b3 == 17) {
            LinearLayout linearLayout41 = this.mLiTipPage1;
            if (linearLayout41 != null) {
                linearLayout41.setVisibility(0);
            }
            RelativeLayout relativeLayout23 = this.mReWarn;
            if (relativeLayout23 != null) {
                relativeLayout23.setVisibility(0);
            }
            TextView textView42 = this.mTvWarn;
            if (textView42 != null) {
                textView42.setText(R.string.lb_please_put_it_in_r_again);
            }
            ImageView imageView55 = this.mImgWarn;
            if (imageView55 != null) {
                imageView55.setBackgroundResource(R.drawable.cs95_bc_r);
            }
            return;
        }
        switch (b3) {
            case 41:
                RelativeLayout relativeLayout24 = this.mReWarn;
                if (relativeLayout24 != null) {
                    relativeLayout24.setVisibility(0);
                }
                TextView textView43 = this.mTvWarn;
                if (textView43 != null) {
                    textView43.setText(R.string.lb_parking_to_cancel);
                }
                ImageView imageView56 = this.mImgWarn;
                if (imageView56 != null) {
                    imageView56.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                }
                break;
            case 42:
                RelativeLayout relativeLayout25 = this.mReWarn;
                if (relativeLayout25 != null) {
                    relativeLayout25.setVisibility(0);
                }
                TextView textView44 = this.mTvWarn;
                if (textView44 != null) {
                    textView44.setText(R.string.lb_the_speed_is_too_highparking_to_cancel);
                }
                ImageView imageView57 = this.mImgWarn;
                if (imageView57 != null) {
                    imageView57.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                }
                break;
            case 43:
                RelativeLayout relativeLayout26 = this.mReWarn;
                if (relativeLayout26 != null) {
                    relativeLayout26.setVisibility(0);
                }
                TextView textView45 = this.mTvWarn;
                if (textView45 != null) {
                    textView45.setText(R.string.lb_manual_takeover_parking_to_cancel);
                }
                ImageView imageView58 = this.mImgWarn;
                if (imageView58 != null) {
                    imageView58.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                }
                break;
            case 44:
            case 45:
            case 46:
                RelativeLayout relativeLayout27 = this.mReWarn;
                if (relativeLayout27 != null) {
                    relativeLayout27.setVisibility(0);
                }
                TextView textView46 = this.mTvWarn;
                if (textView46 != null) {
                    textView46.setText(R.string.lb_parking_to_cancel);
                }
                ImageView imageView59 = this.mImgWarn;
                if (imageView59 != null) {
                    imageView59.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                }
                break;
            case 47:
                RelativeLayout relativeLayout28 = this.mReWarn;
                if (relativeLayout28 != null) {
                    relativeLayout28.setVisibility(0);
                }
                TextView textView47 = this.mTvWarn;
                if (textView47 != null) {
                    textView47.setText(R.string.lb_please_check_the_radar_probe);
                }
                ImageView imageView60 = this.mImgWarn;
                if (imageView60 != null) {
                    imageView60.setBackgroundResource(R.drawable.cs95_bc_tixing);
                }
                break;
            case 48:
                RelativeLayout relativeLayout29 = this.mReWarn;
                if (relativeLayout29 != null) {
                    relativeLayout29.setVisibility(0);
                }
                TextView textView48 = this.mTvWarn;
                if (textView48 != null) {
                    textView48.setText(R.string.lb_automatic_parking_system_is_out_of_order);
                }
                ImageView imageView61 = this.mImgWarn;
                if (imageView61 != null) {
                    imageView61.setBackgroundResource(R.drawable.cs95_bc_tixing);
                }
                break;
            case 49:
                RelativeLayout relativeLayout30 = this.mReWarn;
                if (relativeLayout30 != null) {
                    relativeLayout30.setVisibility(0);
                }
                TextView textView49 = this.mTvWarn;
                if (textView49 != null) {
                    textView49.setText(R.string.lb_system_temporary_interruption);
                }
                ImageView imageView62 = this.mImgWarn;
                if (imageView62 != null) {
                    imageView62.setBackgroundResource(R.drawable.cs95_bc_tixing);
                }
                break;
            default:
                switch (b3) {
                    case 51:
                        RelativeLayout relativeLayout31 = this.mReWarn;
                        if (relativeLayout31 != null) {
                            relativeLayout31.setVisibility(0);
                        }
                        TextView textView50 = this.mTvWarn;
                        if (textView50 != null) {
                            textView50.setText(R.string.lb_timeout_parking_to_cancel);
                        }
                        ImageView imageView63 = this.mImgWarn;
                        if (imageView63 != null) {
                            imageView63.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                        }
                        break;
                    case 52:
                        RelativeLayout relativeLayout32 = this.mReWarn;
                        if (relativeLayout32 != null) {
                            relativeLayout32.setVisibility(0);
                        }
                        TextView textView51 = this.mTvWarn;
                        if (textView51 != null) {
                            textView51.setText(R.string.lb_deviating_from_the_path_parking_to_cancel);
                        }
                        ImageView imageView64 = this.mImgWarn;
                        if (imageView64 != null) {
                            imageView64.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                        }
                        break;
                    case 53:
                    case 54:
                        RelativeLayout relativeLayout33 = this.mReWarn;
                        if (relativeLayout33 != null) {
                            relativeLayout33.setVisibility(0);
                        }
                        TextView textView52 = this.mTvWarn;
                        if (textView52 != null) {
                            textView52.setText(R.string.lb_parking_to_cancel);
                        }
                        ImageView imageView65 = this.mImgWarn;
                        if (imageView65 != null) {
                            imageView65.setBackgroundResource(R.drawable.cs95_bc_quxiao);
                        }
                        break;
                }
                break;
        }
    }

    public void updateTrackMode() {
        this.mCS75TrackMoe = this.mProvider.getRecordInteger("Sys_cs75_track_mode", this.mCS75TrackMoe);
        this.mCS75NotifyRemain = this.mProvider.getRecordInteger("Sys_cs75_Notify_remain", this.mCS75NotifyRemain);
        if (this.mLogoType == 335) {
            int i = this.mCS75TrackMoe;
            if (i == 1) {
                this.mCS75TrackMoe = 3;
            } else if (i == 3) {
                this.mCS75TrackMoe = 1;
            } else {
                this.mCS75TrackMoe = 1;
            }
        } else {
            int i2 = this.mCS75TrackMoe;
            if (i2 == 1) {
                this.mCS75TrackMoe = 2;
            } else if (i2 == 2) {
                this.mCS75TrackMoe = 3;
            } else if (i2 == 3) {
                this.mCS75TrackMoe = 4;
            } else if (i2 == 4) {
                this.mCS75TrackMoe = 1;
            }
        }
        byte[] bArr = {-123, 2, 1, 1};
        bArr[2] = (byte) this.mCS75TrackMoe;
        if (this.mCS75NotifyRemain == 1) {
            bArr[3] = 1;
        } else {
            bArr[3] = 0;
        }
        SendCmdLstToCanbus(bArr);
        this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
        this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
        CheckBox checkBox = this.mChkCS75TrackMode;
        if (checkBox != null) {
            int i3 = this.mCS75TrackMoe;
            if (i3 == 1) {
                checkBox.setBackgroundResource(R.drawable.chk_cs75_track_mode0);
                return;
            }
            if (i3 == 2) {
                checkBox.setBackgroundResource(R.drawable.chk_cs75_track_mode1);
            } else if (i3 == 3) {
                checkBox.setBackgroundResource(R.drawable.chk_cs75_track_mode2);
            } else if (i3 == 4) {
                checkBox.setBackgroundResource(R.drawable.chk_cs75_track_mode0);
            }
        }
    }
}
