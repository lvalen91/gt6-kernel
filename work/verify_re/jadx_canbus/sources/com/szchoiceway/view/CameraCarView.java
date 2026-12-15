package com.szchoiceway.view;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes2.dex */
public class CameraCarView extends BaseUIView implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
    public static final int EVENT_CHANGE_360 = 509;
    public static final int REFRESH_360INFO = 508;
    public static final int REFRESH_SIMPLE_360_SWITCH_INFO = 601;
    public static final int REFRESH_XFY_TULE_360INFO = 600;
    private static final String TAG = "CameraCarView";
    public byte[] CameraDataInfo;
    private boolean bRadarStatus;
    private boolean bRegister;
    int[] infiTipImg;
    int infiTipNum;
    private Activity mActivity;
    private View mBackcarView;
    private CheckBox mChkAUXView;
    private CheckBox mChkAdd;
    private CheckBox mChkAddRight;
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
    private boolean mInCarGo;
    private boolean mInFrontViewF150;
    private boolean mInRearViewF150;
    ImageView mInfiTip;
    private LinearLayout mLiFront;
    private LinearLayout mLiFrontAdd;
    private LinearLayout mLiFrontFull;
    private LinearLayout mLiFrontView;
    private LinearLayout mLiRear;
    private LinearLayout mLiRearAdd;
    private LinearLayout mLiRearFull;
    private LinearLayout mLiRearView;
    private ReceModule mModule;
    private boolean mNightMode;
    LinearLayout mR1;
    RelativeLayout mR2;
    LinearLayout mR3;
    RelativeLayout mR4;
    CheckBox mRadarSwitch;
    private RelativeLayout mRe360Set;
    private RelativeLayout mReF150;
    private RelativeLayout mReIX45_awm;
    private ImageView mTvAngle;
    private Handler mhandler;

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        return false;
    }

    public CameraCarView(Context context) {
        this(context, null, 0, 0);
    }

    public CameraCarView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public CameraCarView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public CameraCarView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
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
        this.mInRearViewF150 = false;
        this.mInFrontViewF150 = false;
        this.mInCarGo = false;
        this.mModule = new ReceModule();
        this.mActivity = null;
        this.bRegister = false;
        this.mhandler = new Handler() { // from class: com.szchoiceway.view.CameraCarView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                byte[] bArr;
                int i = msg.what;
                if (i == 508) {
                    CameraCarView.this.refreshInfi360Info((byte[]) msg.obj);
                    return;
                }
                if (i == 509) {
                    CameraCarView cameraCarView = CameraCarView.this;
                    cameraCarView.sendTouchPosBroadcast(cameraCarView.mX, CameraCarView.this.mY, CameraCarView.this.mScreenWidth, CameraCarView.this.mScreenHeight, 2);
                    CameraCarView.this.mhandler.sendEmptyMessageDelayed(509, 500L);
                } else {
                    if (i != 600) {
                        if (i == 601 && (bArr = (byte[]) msg.obj) != null) {
                            CameraCarView.this.refreshF150Car360(bArr);
                            return;
                        }
                        return;
                    }
                    byte[] bArr2 = (byte[]) msg.obj;
                    if (bArr2 == null) {
                        return;
                    }
                    CameraCarView.this.refreshXFYTule360(bArr2);
                }
            }
        };
        init(context);
    }

    @Override // com.szchoiceway.view.BaseUIView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.d(TAG, "onAttachedToWindow");
        super.onAttachedToWindow();
        this.mActivity = getActivity();
    }

    @Override // com.szchoiceway.view.BaseUIView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d(TAG, "onDetachedFromWindow");
        unregisterReceiver(this.mContext, this.mModule);
    }

    private Activity getActivity() {
        View view = this;
        do {
            Context context = view.getContext();
            Log.d(TAG, "view: " + view + ", context: " + context);
            if (context != null && (context instanceof Activity)) {
                return (Activity) context;
            }
            view = (View) view.getParent();
        } while (view != null);
        return null;
    }

    protected void init(Context context) {
        Log.i(TAG, "init: ");
        registerReceiver(this.mContext, this.mModule);
        if (this.mLogoType == 32 || this.mCarType == 31 || this.mLogoType == 40 || this.mLogoType == 35 || this.mLogoType == 33 || this.mLogoType == 36 || this.mLogoType == 37) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_q50l, this);
        } else if ((this.mAirSupplierID == 12 || this.mAirSupplierID == 1 || this.mAirSupplierID == 18) && (this.mLogoType == 203 || this.mLogoType == 204)) {
            this.mBackcarView = View.inflate(this.mContext, R.layout.layout_backcar_view_ix45, this);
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
        Log.i(TAG, "bindViewListenr: " + this.mAirSupplierID + ", " + this.mCarType + ", " + this.mCarYear);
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
            for (int i = 0; i < 29; i++) {
                View viewFindViewById5 = this.mBackcarView.findViewById(iArr[i]);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setOnClickListener(this);
                }
            }
            byte[] bArr = {-112, 1, 80};
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                bArr[2] = 107;
            }
            SendCmdLstToCanbus(bArr);
        } else if (this.mAirSupplierID == 4 && this.mCarYear == 1 && (this.mCarType == 162 || this.mCarType == 161)) {
            RelativeLayout relativeLayout3 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reF150);
            this.mReF150 = relativeLayout3;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            View viewFindViewById6 = this.mBackcarView.findViewById(R.id.lytSimple360Pane);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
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
        if (this.mAirSupplierID == 5 && this.mCarType == 179 && (viewFindViewById2 = this.mBackcarView.findViewById(R.id.XfyTule360)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if ((this.mCarType == 91 || this.mCarType == 90 || this.mCarType == 184 || this.mCarType == 185) && (viewFindViewById = findViewById(R.id.btnCamSwitch)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.mAirSupplierID == 11 && (this.mCarType == 30 || this.mCarType == 31)) {
            Message messageObtainMessage = this.mhandler.obtainMessage();
            messageObtainMessage.what = 508;
            messageObtainMessage.obj = this.CameraDataInfo;
            this.mhandler.sendMessage(messageObtainMessage);
        }
        if (this.mCustomerType == 53 && this.bSimple360Switch) {
            View viewFindViewById7 = this.mBackcarView.findViewById(R.id.lytSimple360Pane);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
            RelativeLayout relativeLayout4 = (RelativeLayout) this.mBackcarView.findViewById(R.id.reF150);
            this.mReF150 = relativeLayout4;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
            View viewFindViewById8 = this.mBackcarView.findViewById(R.id.btnExit);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(0);
            }
            if (!isFord()) {
                sendUsbData(new byte[]{-112, 1, 96});
                sendUsbData(new byte[]{-47, 2, 3, 1});
            } else {
                SendCmdLstToCanbus(new byte[]{-112, 2, 96, 0});
                SendCmdLstToCanbus(new byte[]{-47, 2, 3, 1});
            }
        }
        int[] iArr2 = {R.id.btnAngle, R.id.btnCamOff, R.id.btnMod, R.id.ibtn_daochezuo, R.id.ibtn_daocheyou, R.id.ibtn_zhongduizuo, R.id.ibtn_zhongduiyou, R.id.ibtn_shang, R.id.ibtn_xia, R.id.ibtn_zuo, R.id.ibtn_you, R.id.ibtn_nishizhen, R.id.ibtn_shunshizhen, R.id.ibtn_tip, R.id.ibtn_swith, R.id.ibtn_parking_guide, R.id.ibtn_mangqu, R.id.ibtn_parkingH, R.id.ibtn_start, R.id.ibtn_end, R.id.ibtn_parking_mode, R.id.ibtn_xiaxiao, R.id.ibtn_zaiyindao, R.id.btnInfileft, R.id.btnInfiRight, R.id.btnExitInfi, R.id.btnChangeViaw, R.id.radar_switch_Tule, R.id.btnCamSwitch, R.id.chkAddRight, R.id.chkRearViewAndAllView, R.id.chkRearView, R.id.chkRearLeftRightView, R.id.chkCarGoView, R.id.chkAUXView, R.id.chkLeftRightView, R.id.chkFrontAddRight, R.id.chkFrontViewAndAllView, R.id.chkFrontView, R.id.chkFrontLeftRightView, R.id.chkFrontCarGoView, R.id.chkFrontAUXView, R.id.chkExit, R.id.chkAdd, R.id.chkSub, R.id.chkLeftRightTurnView, R.id.chkRearBottomView, R.id.chkLeft, R.id.chkRight, R.id.chkWheelTurn, R.id.chkFrontCamera, R.id.chkLeftCamera, R.id.chkRightCamera, R.id.chkRearCamera, R.id.chkCargo, R.id.chkTrailer, R.id.chkAux, R.id.chkCameraXPExit, R.id.chkCamZoom, R.id.chkCamZoomOut, R.id.btnExit, R.id.chkBackupCam, R.id.chkCargoCam, R.id.chkSurroundCam};
        for (int i2 = 0; i2 < 64; i2++) {
            View viewFindViewById9 = this.mBackcarView.findViewById(iArr2[i2]);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = v.getId();
        switch (id) {
            case R.id.BtnFront360 /* -1609957339 */:
            case R.id.BtnFront360_small /* -1609957336 */:
                byte[] bArr = {-124, 2, 1, 5};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr = new byte[]{-31, 2, 1, 0};
                }
                SendCmdLstToCanbus(bArr);
                return;
            case R.id.BtnFront360Set /* -1609957338 */:
            case R.id.BtnFront360Set_small /* -1609957337 */:
                break;
            case R.id.BtnFrontLeftView /* -1609957335 */:
            case R.id.BtnFrontLeftView_small /* -1609957334 */:
                byte[] bArr2 = {-124, 2, 1, 7};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr2 = new byte[]{-31, 2, 1, 2};
                }
                SendCmdLstToCanbus(bArr2);
                return;
            case R.id.BtnFrontRightView /* -1609957333 */:
            case R.id.BtnFrontRightView_small /* -1609957332 */:
                byte[] bArr3 = {-124, 2, 1, 8};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr3 = new byte[]{-31, 2, 1, 3};
                }
                SendCmdLstToCanbus(bArr3);
                return;
            case R.id.BtnFrontView /* -1609957331 */:
            case R.id.BtnFrontView_small /* -1609957330 */:
                byte[] bArr4 = {-124, 2, 1, 6};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr4 = new byte[]{-31, 2, 1, 1};
                }
                SendCmdLstToCanbus(bArr4);
                return;
            case R.id.BtnNext_ZhongkongSet0_ix45 /* -1609956931 */:
                byte[] bArr5 = {-124, 2, 2, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr5 = new byte[]{-31, 2, 2, 1};
                }
                SendCmdLstToCanbus(bArr5);
                return;
            case R.id.BtnNext_ZhongkongSet1_ix45 /* -1609956919 */:
                byte[] bArr6 = {-124, 2, 3, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr6 = new byte[]{-31, 2, 3, 1};
                }
                SendCmdLstToCanbus(bArr6);
                return;
            case R.id.BtnNext_ZhongkongSet2_ix45 /* -1609956907 */:
                int i = this.mIX45set1 + 1;
                this.mIX45set1 = i;
                if (i > 3) {
                    this.mIX45set1 = 3;
                }
                byte[] bArr7 = {-124, 2, 5, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr7 = new byte[]{-31, 2, 5, 1};
                }
                bArr7[3] = (byte) this.mIX45set1;
                SendCmdLstToCanbus(bArr7);
                return;
            case R.id.BtnNext_ZhongkongSet3_ix45 /* -1609956895 */:
                int i2 = this.mIX45set2 + 1;
                this.mIX45set2 = i2;
                if (i2 > 3) {
                    this.mIX45set2 = 3;
                }
                byte[] bArr8 = {-124, 2, 4, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr8 = new byte[]{-31, 2, 4, 1};
                }
                bArr8[3] = (byte) this.mIX45set2;
                SendCmdLstToCanbus(bArr8);
                return;
            case R.id.BtnPrev_ZhongkongSet0_ix45 /* -1609956466 */:
                byte[] bArr9 = {-124, 2, 2, 0};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr9 = new byte[]{-31, 2, 2, 0};
                }
                SendCmdLstToCanbus(bArr9);
                return;
            case R.id.BtnPrev_ZhongkongSet1_ix45 /* -1609956454 */:
                byte[] bArr10 = {-124, 2, 3, 0};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr10 = new byte[]{-31, 2, 3, 0};
                }
                SendCmdLstToCanbus(bArr10);
                return;
            case R.id.BtnPrev_ZhongkongSet2_ix45 /* -1609956442 */:
                int i3 = this.mIX45set1 - 1;
                this.mIX45set1 = i3;
                if (i3 < 0) {
                    this.mIX45set1 = 0;
                }
                byte[] bArr11 = {-124, 2, 5, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr11 = new byte[]{-31, 2, 5, 1};
                }
                bArr11[3] = (byte) this.mIX45set1;
                SendCmdLstToCanbus(bArr11);
                return;
            case R.id.BtnPrev_ZhongkongSet3_ix45 /* -1609956430 */:
                int i4 = this.mIX45set2 - 1;
                this.mIX45set2 = i4;
                if (i4 < 0) {
                    this.mIX45set2 = 0;
                }
                byte[] bArr12 = {-124, 2, 4, 1};
                if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
                    bArr12 = new byte[]{-31, 2, 4, 1};
                }
                bArr12[3] = (byte) this.mIX45set2;
                SendCmdLstToCanbus(bArr12);
                return;
            case R.id.btn360Camera /* -1609955069 */:
                SendCmdLstToCanbus(new byte[]{-28, 2, 36, 0});
                return;
            case R.id.btnAngle /* -1609955041 */:
                send9BCmdLstToCanbusKey(11);
                return;
            case R.id.btnChangeViaw /* -1609954873 */:
                SendCmdLstToCanbus(new byte[]{57, 1, 3});
                return;
            case R.id.btnExit_set_ix45 /* -1609954829 */:
                RelativeLayout relativeLayout = this.mRe360Set;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                    return;
                }
                return;
            case R.id.btnMod /* -1609954700 */:
                send9BCmdLstToCanbusKey(9);
                return;
            case R.id.chkAux /* -1609954263 */:
                byte[] bArr13 = {-47, 2, 1, 7};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr13);
                    return;
                } else {
                    sendUsbData(bArr13);
                    return;
                }
            case R.id.chkBackupCam /* -1609954258 */:
                SendCmdLstToCanbus(new byte[]{-52, 1, 1});
                return;
            case R.id.chkExit /* -1609954238 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 36});
                return;
            case R.id.chkFrontLeftRightView /* -1609954227 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 9});
                return;
            case R.id.chkLeftRightTurnView /* -1609954208 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 14});
                return;
            case R.id.chkLeftRightView /* -1609954207 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 14});
                return;
            case R.id.chkRearBottomView /* -1609954188 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 15});
                return;
            case R.id.chkRearCamera /* -1609954187 */:
                byte[] bArr14 = {-47, 2, 1, 2};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr14);
                    return;
                } else {
                    sendUsbData(bArr14);
                    return;
                }
            case R.id.chkRearLeftRightView /* -1609954181 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 6});
                return;
            case R.id.chkRearView /* -1609954176 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 5});
                return;
            case R.id.chkRearViewAndAllView /* -1609954175 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 4});
                return;
            case R.id.chkRight /* -1609954171 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 35});
                return;
            case R.id.chkRightCamera /* -1609954170 */:
                byte[] bArr15 = {-47, 2, 1, 4};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr15);
                    return;
                } else {
                    sendUsbData(bArr15);
                    return;
                }
            case R.id.chkSub /* -1609954147 */:
                byte[] bArr16 = {-58, 2, -54, 32};
                if (this.mInRearViewF150) {
                    if (this.mInCarGo) {
                        bArr16[3] = 11;
                    } else {
                        bArr16[3] = 5;
                    }
                }
                SendCmdLstToCanbus(bArr16);
                return;
            case R.id.chkSurroundCam /* -1609954146 */:
                SendCmdLstToCanbus(new byte[]{-52, 1, 3});
                return;
            case R.id.chkTrailer /* -1609954140 */:
                byte[] bArr17 = {-47, 2, 1, 6};
                if (isFord()) {
                    SendCmdLstToCanbus(bArr17);
                    return;
                } else {
                    sendUsbData(bArr17);
                    return;
                }
            case R.id.chkWheelTurn /* -1609954137 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 16});
                return;
            case R.id.ibtn_daocheyou /* -1609953902 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(5);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(5, 1);
                    sendCACmdLstToCanbus(5, 0);
                    return;
                }
            case R.id.ibtn_daochezuo /* -1609953901 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(4);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(4, 1);
                    sendCACmdLstToCanbus(4, 0);
                    return;
                }
            case R.id.ibtn_end /* -1609953900 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(16);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(16, 1);
                    sendCACmdLstToCanbus(16, 0);
                    return;
                }
            case R.id.ibtn_mangqu /* -1609953897 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(20);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(20, 1);
                    sendCACmdLstToCanbus(20, 0);
                    return;
                }
            case R.id.ibtn_nishizhen /* -1609953891 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(12);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(12, 1);
                    sendCACmdLstToCanbus(12, 0);
                    return;
                }
            case R.id.ibtn_parkingH /* -1609953888 */:
            case R.id.ibtn_parking_mode /* -1609953886 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(1);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(1, 1);
                    sendCACmdLstToCanbus(1, 0);
                    return;
                }
            case R.id.ibtn_parking_guide /* -1609953887 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(3);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(3, 1);
                    sendCACmdLstToCanbus(3, 0);
                    return;
                }
            case R.id.ibtn_shang /* -1609953878 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(8);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(8, 1);
                    sendCACmdLstToCanbus(8, 0);
                    return;
                }
            case R.id.ibtn_shunshizhen /* -1609953877 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(13);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(13, 1);
                    sendCACmdLstToCanbus(13, 0);
                    return;
                }
            case R.id.ibtn_start /* -1609953876 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(15);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(15, 1);
                    sendCACmdLstToCanbus(15, 0);
                    return;
                }
            case R.id.ibtn_swith /* -1609953875 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(2);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(2, 1);
                    sendCACmdLstToCanbus(2, 0);
                    return;
                }
            case R.id.ibtn_tip /* -1609953874 */:
                RelativeLayout relativeLayout2 = this.mR4;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                this.mInfiTip.setImageResource(this.infiTipImg[0]);
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(14);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(14, 1);
                    sendCACmdLstToCanbus(14, 0);
                    return;
                }
            case R.id.ibtn_xia /* -1609953873 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(9);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(9, 1);
                    sendCACmdLstToCanbus(9, 0);
                    return;
                }
            case R.id.ibtn_xiaxiao /* -1609953872 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(19);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(19, 1);
                    sendCACmdLstToCanbus(19, 0);
                    return;
                }
            case R.id.ibtn_you /* -1609953871 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(11);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(11, 1);
                    sendCACmdLstToCanbus(11, 0);
                    return;
                }
            case R.id.ibtn_zaiyindao /* -1609953870 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(17);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(17, 1);
                    sendCACmdLstToCanbus(17, 0);
                    return;
                }
            case R.id.ibtn_zhongduiyou /* -1609953869 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(7);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(7, 1);
                    sendCACmdLstToCanbus(7, 0);
                    return;
                }
            case R.id.ibtn_zhongduizuo /* -1609953868 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(6);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(6, 1);
                    sendCACmdLstToCanbus(6, 0);
                    return;
                }
            case R.id.ibtn_zuo /* -1609953867 */:
                if (this.mAirSupplierID == 0 && (this.mCarType == 30 || this.mCarType == 31)) {
                    sendCmdLstToCanbusKey(10);
                    sendCmdLstToCanbusKey(0);
                    return;
                } else {
                    sendCACmdLstToCanbus(10, 1);
                    sendCACmdLstToCanbus(10, 0);
                    return;
                }
            case R.id.radar_switch_Tule /* -1609953252 */:
                if (this.mAirSupplierID == 5 && this.mCarType == 179) {
                    byte[] bArr18 = {57, 1, 1};
                    if (this.bRadarStatus) {
                        bArr18[2] = 2;
                    }
                    SendCmdLstToCanbus(bArr18);
                    return;
                }
                return;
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
                            case R.id.btnCamOff /* -1609955005 */:
                                send9BCmdLstToCanbusKey(10);
                                break;
                            case R.id.btnCamSwitch /* -1609955004 */:
                                if (this.mAirSupplierID == 12) {
                                    SendCmdLstToCanbus(new byte[]{-58, 2, M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD, 20});
                                } else {
                                    sendCarKey(34);
                                    try {
                                        Thread.sleep(100L);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                    sendCarKey(0);
                                }
                                break;
                            default:
                                switch (id) {
                                    case R.id.btnExit /* -1609954833 */:
                                        Activity activity = this.mActivity;
                                        if (activity != null) {
                                            activity.finish();
                                        }
                                        break;
                                    case R.id.btnExitInfi /* -1609954832 */:
                                        this.infiTipNum = 0;
                                        RelativeLayout relativeLayout3 = this.mR4;
                                        if (relativeLayout3 != null) {
                                            relativeLayout3.setVisibility(8);
                                        }
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnInfiRight /* -1609954765 */:
                                                int i5 = this.infiTipNum + 1;
                                                this.infiTipNum = i5;
                                                if (i5 > 3) {
                                                    this.infiTipNum = 0;
                                                }
                                                this.mInfiTip.setImageResource(this.infiTipImg[this.infiTipNum]);
                                                break;
                                            case R.id.btnInfileft /* -1609954764 */:
                                                int i6 = this.infiTipNum - 1;
                                                this.infiTipNum = i6;
                                                if (i6 < 0) {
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
                                                        byte[] bArr23 = {-58, 2, -54, 33};
                                                        if (this.mInRearViewF150) {
                                                            if (this.mInCarGo) {
                                                                bArr23[3] = 12;
                                                            } else {
                                                                bArr23[3] = 10;
                                                            }
                                                        }
                                                        SendCmdLstToCanbus(bArr23);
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
                                                                byte[] bArr24 = {-47, 2, 1, 5};
                                                                if (isFord()) {
                                                                    SendCmdLstToCanbus(bArr24);
                                                                } else {
                                                                    sendUsbData(bArr24);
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
                                                                        byte[] bArr25 = {-47, 2, 1, 1};
                                                                        if (isFord()) {
                                                                            SendCmdLstToCanbus(bArr25);
                                                                        } else {
                                                                            sendUsbData(bArr25);
                                                                        }
                                                                        break;
                                                                    case R.id.chkFrontCarGoView /* -1609954229 */:
                                                                        SendCmdLstToCanbus(new byte[]{-58, 2, -54, 11});
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.chkFrontView /* -1609954224 */:
                                                                                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 8});
                                                                                break;
                                                                            case R.id.chkFrontViewAndAllView /* -1609954223 */:
                                                                                SendCmdLstToCanbus(new byte[]{-58, 2, -54, 7});
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.chkLeft /* -1609954212 */:
                                                                                        SendCmdLstToCanbus(new byte[]{-58, 2, -54, 34});
                                                                                        break;
                                                                                    case R.id.chkLeftCamera /* -1609954211 */:
                                                                                        byte[] bArr26 = {-47, 2, 1, 3};
                                                                                        if (isFord()) {
                                                                                            SendCmdLstToCanbus(bArr26);
                                                                                        } else {
                                                                                            sendUsbData(bArr26);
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
                return;
        }
        RelativeLayout relativeLayout4 = this.mRe360Set;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(0);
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
            return true;
        }
        if (action == 1) {
            this.mhandler.removeMessages(509);
            sendTouchPosBroadcast(this.mX, this.mY, this.mScreenWidth, this.mScreenHeight, 0);
            send360TouchPos(i, i2, 0);
            sendIRToMCU(i3, i4);
            return false;
        }
        if (action != 2) {
            return false;
        }
        sendTouchPosBroadcast(this.mX, this.mY, this.mScreenWidth, this.mScreenHeight, 2);
        send360TouchPos(i, i2, 1);
        sendIRToMCU(i3, i4);
        return false;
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
        intentFilter.addAction(EventUtils.ZXW_ACTION_CAR_360_EVT);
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
                    ArrayCopyUtil.arraycopy(byteArrayExtra, 0, CameraCarView.this.CameraDataInfo, 0, 5);
                }
                Message messageObtainMessage = CameraCarView.this.mhandler.obtainMessage();
                messageObtainMessage.what = 508;
                messageObtainMessage.obj = byteArrayExtra;
                CameraCarView.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals(EventUtils.CAR_TULE_XFY360_EVT)) {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_TULE_XFY360_EVT_TRA);
                Message messageObtainMessage2 = CameraCarView.this.mhandler.obtainMessage();
                messageObtainMessage2.what = 600;
                messageObtainMessage2.obj = byteArrayExtra2;
                CameraCarView.this.mhandler.sendMessage(messageObtainMessage2);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_XP_F150_360_EVT)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA);
                Message messageObtainMessage3 = CameraCarView.this.mhandler.obtainMessage();
                messageObtainMessage3.what = 601;
                messageObtainMessage3.obj = byteArrayExtra3;
                CameraCarView.this.mhandler.sendMessage(messageObtainMessage3);
                return;
            }
            if (action.equals(EventUtils.ZXW_ACTION_CAR_360_EVT)) {
                CameraCarView.this.refreshIX45_360(intent.getByteArrayExtra(EventUtils.ZXW_ACTION_CAR_360_EVT_DATA));
            }
        }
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

    private void sendUsbData(byte[] data) {
        Log.i(TAG, "sendUsbData: " + EventUtils.bytesToHexString(data));
        Intent intent = new Intent(EventUtils.ZXW_ACTION_USB_CAMERA);
        intent.putExtra(EventUtils.ZXW_ACTION_USB_CAMERA_DATA, data);
        if (this.mContext != null) {
            this.mContext.sendBroadcast(intent);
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

    public void refreshIX45_360(byte[] ix45Data) {
        if (this.mBackcarView == null || ix45Data.length < 5) {
            return;
        }
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18) {
            refreshIX45_360_BNR(ix45Data);
        }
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
                LinearLayout linearLayout = this.mLiFront;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                CheckBox checkBox2 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFront360_small);
                if (checkBox2 != null) {
                    checkBox2.setChecked(true);
                }
            } else if (i3 == 1) {
                LinearLayout linearLayout2 = this.mLiFrontFull;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                CheckBox checkBox3 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontView);
                if (checkBox3 != null) {
                    checkBox3.setChecked(true);
                }
            } else if (i3 == 2) {
                LinearLayout linearLayout3 = this.mLiFront;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(0);
                }
                CheckBox checkBox4 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontLeftView_small);
                if (checkBox4 != null) {
                    checkBox4.setChecked(true);
                }
            } else if (i3 == 3) {
                LinearLayout linearLayout4 = this.mLiFront;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                CheckBox checkBox5 = (CheckBox) this.mBackcarView.findViewById(R.id.BtnFrontRightView_small);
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
}
