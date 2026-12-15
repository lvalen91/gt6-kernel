package com.szchoiceway.canbus.FocusCanbus;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class HeadlightMsg_5 implements View.OnClickListener {
    private static final int EVENT_CHECK_HLMsg_VALID = 507;
    private static final int EVENT_HIDE_MSG = 6280;
    private static final String TAG = "HeadlightMsg_5";
    private static CanApp mApp;
    private static byte[] mNotiyData = new byte[4];
    private static byte[] mNotiyDataold = new byte[4];
    private Context mContext;
    private boolean mInBackcarMode = false;
    private WindowManager wm = null;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private WindowManager.LayoutParams wmHLMsgParams = new WindowManager.LayoutParams();
    private View mHLMsgView = null;
    private boolean mIsHLMsgShow = false;
    private boolean mbFirstPowerOn = true;
    private byte mModeData = 0;
    private byte mModeDataOld = 0;
    private ImageView mLeftBkImg1 = null;
    private ImageView mLeftBkImg2 = null;
    private ImageView mLeftChe1 = null;
    private ImageView mLeftChe2 = null;
    private ImageView mLeftChe3 = null;
    private ImageView mLeftChe4 = null;
    private ImageView mLeftChe5 = null;
    private ImageView mLeftWarningLine1 = null;
    private ImageView mLeftWarningLine2 = null;
    private ImageView mLeftTip1 = null;
    private ImageView mLeftRadar = null;
    private ImageView mLeftLine1 = null;
    private ImageView mLeftLine2 = null;
    private ImageView mLeftLine3 = null;
    private ImageView mLeftLine4 = null;
    private ImageView mRightBkImg1 = null;
    private ImageView mRightBkImg2 = null;
    private ImageView mRightChe1 = null;
    private ImageView mRightChe2 = null;
    private ImageView mRightChe3 = null;
    private ImageView mRightChe4 = null;
    private ImageView mRightChe5 = null;
    private ImageView mRightWarningLine1 = null;
    private ImageView mRightWarningLine2 = null;
    private ImageView mRightTip1 = null;
    private ImageView mRightRadar = null;
    private ImageView mRightLine1 = null;
    private ImageView mRightLine2 = null;
    private ImageView mRightLine3 = null;
    private ImageView mRightLine4 = null;
    private TextView mText1 = null;
    private TextView mText2 = null;
    private TextView mText3 = null;
    private ImageView mImg1 = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.HeadlightMsg_5.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != HeadlightMsg_5.EVENT_HIDE_MSG) {
                return;
            }
            HeadlightMsg_5.this.hideHLMsgWnd();
        }
    };

    private void RefreshMsgCtrl() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    public HeadlightMsg_5(Context context) {
        this.mContext = null;
        this.mContext = context;
        mApp = (CanApp) context.getApplicationContext();
        initHLMsgWnd();
        this.mhandler.sendEmptyMessageDelayed(EVENT_CHECK_HLMsg_VALID, 1000L);
    }

    public void startBackcar() {
        if (this.mInBackcarMode) {
            return;
        }
        Log.i(TAG, "startBackcar");
    }

    public boolean isBackcarMode() {
        return this.mInBackcarMode;
    }

    public void endBackcar() {
        if (this.mInBackcarMode) {
            this.mInBackcarMode = false;
            Log.i(TAG, "endBackcar");
        }
    }

    private void initHLMsgWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mHLMsgView = View.inflate(this.mContext, R.layout.headlight_msg_5, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 51;
        this.wmHLMsgParams.x = 104;
        this.wmHLMsgParams.width = 542;
        this.wmHLMsgParams.y = EventUtils.CARTYPE_LEXUS_GX;
        this.wmHLMsgParams.height = 256;
        InitHLMsgView();
    }

    private void InitHLMsgView() {
        View view = this.mHLMsgView;
        if (view != null) {
            this.mLeftBkImg1 = (ImageView) view.findViewById(R.id.leftBkImg1);
            this.mLeftBkImg2 = (ImageView) this.mHLMsgView.findViewById(R.id.leftBkImg2);
            this.mLeftChe1 = (ImageView) this.mHLMsgView.findViewById(R.id.leftChe1);
            this.mLeftChe2 = (ImageView) this.mHLMsgView.findViewById(R.id.leftChe2);
            this.mLeftChe3 = (ImageView) this.mHLMsgView.findViewById(R.id.leftChe3);
            this.mLeftChe4 = (ImageView) this.mHLMsgView.findViewById(R.id.leftChe4);
            this.mLeftChe5 = (ImageView) this.mHLMsgView.findViewById(R.id.leftChe5);
            this.mLeftWarningLine1 = (ImageView) this.mHLMsgView.findViewById(R.id.leftWarningLine1);
            this.mLeftWarningLine2 = (ImageView) this.mHLMsgView.findViewById(R.id.leftWarningLine2);
            this.mLeftTip1 = (ImageView) this.mHLMsgView.findViewById(R.id.leftTip1);
            this.mLeftRadar = (ImageView) this.mHLMsgView.findViewById(R.id.leftRadar);
            this.mLeftLine1 = (ImageView) this.mHLMsgView.findViewById(R.id.leftLine1);
            this.mLeftLine2 = (ImageView) this.mHLMsgView.findViewById(R.id.leftLine2);
            this.mLeftLine3 = (ImageView) this.mHLMsgView.findViewById(R.id.leftLine3);
            this.mLeftLine4 = (ImageView) this.mHLMsgView.findViewById(R.id.leftLine4);
            this.mRightBkImg1 = (ImageView) this.mHLMsgView.findViewById(R.id.RightBkImg1);
            this.mRightBkImg2 = (ImageView) this.mHLMsgView.findViewById(R.id.RightBkImg2);
            this.mRightChe1 = (ImageView) this.mHLMsgView.findViewById(R.id.RightChe1);
            this.mRightChe2 = (ImageView) this.mHLMsgView.findViewById(R.id.RightChe2);
            this.mRightChe3 = (ImageView) this.mHLMsgView.findViewById(R.id.RightChe3);
            this.mRightChe4 = (ImageView) this.mHLMsgView.findViewById(R.id.RightChe4);
            this.mRightChe5 = (ImageView) this.mHLMsgView.findViewById(R.id.RightChe5);
            this.mRightWarningLine1 = (ImageView) this.mHLMsgView.findViewById(R.id.RightWarningLine1);
            this.mRightWarningLine2 = (ImageView) this.mHLMsgView.findViewById(R.id.RightWarningLine2);
            this.mRightTip1 = (ImageView) this.mHLMsgView.findViewById(R.id.RightTip1);
            this.mRightRadar = (ImageView) this.mHLMsgView.findViewById(R.id.RightRadar);
            this.mRightLine1 = (ImageView) this.mHLMsgView.findViewById(R.id.RightLine1);
            this.mRightLine2 = (ImageView) this.mHLMsgView.findViewById(R.id.RightLine2);
            this.mRightLine3 = (ImageView) this.mHLMsgView.findViewById(R.id.RightLine3);
            this.mRightLine4 = (ImageView) this.mHLMsgView.findViewById(R.id.RightLine4);
            this.mText1 = (TextView) this.mHLMsgView.findViewById(R.id.text1);
            this.mText2 = (TextView) this.mHLMsgView.findViewById(R.id.text2);
            this.mText3 = (TextView) this.mHLMsgView.findViewById(R.id.text3);
            this.mImg1 = (ImageView) this.mHLMsgView.findViewById(R.id.img1);
        }
    }

    private void showHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.addView(view, this.wmHLMsgParams);
        this.mIsHLMsgShow = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (!this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.removeView(view);
        this.mIsHLMsgShow = false;
    }

    public boolean isHLMsgShowMode() {
        return this.mIsHLMsgShow;
    }

    private boolean checkHLMsgDataIsValid(byte[] data) {
        if (this.mInBackcarMode) {
            return true;
        }
        if ((data[0] & 1) == 0) {
            return false;
        }
        for (int i = 1; i < data.length; i++) {
            if ((data[i] & 255) < 80) {
                return true;
            }
        }
        return false;
    }

    public void setNotiyData(byte[] data2) {
        boolean z;
        Log.i(TAG, "setNotiyData: " + EventUtils.bytesToHexString(data2));
        if (this.mHLMsgView == null || data2 == null || data2.length < 4) {
            return;
        }
        CanApp canApp = mApp;
        if (canApp != null && canApp.getEvtService() != null) {
            try {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    hideHLMsgWnd();
                    return;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (this.mHLMsgView != null) {
            View[] viewArr = {this.mLeftBkImg1, this.mLeftBkImg2, this.mLeftChe1, this.mLeftChe2, this.mLeftChe3, this.mLeftChe4, this.mLeftChe5, this.mLeftWarningLine1, this.mLeftWarningLine2, this.mLeftTip1, this.mLeftRadar, this.mLeftLine1, this.mLeftLine2, this.mLeftLine3, this.mLeftLine4, this.mRightBkImg1, this.mRightBkImg2, this.mRightChe1, this.mRightChe2, this.mRightChe3, this.mRightChe4, this.mRightChe5, this.mRightWarningLine1, this.mRightWarningLine2, this.mRightTip1, this.mRightRadar, this.mRightLine1, this.mRightLine2, this.mRightLine3, this.mRightLine4, this.mText1, this.mText2, this.mText3, this.mImg1};
            for (int i = 0; i < 34; i++) {
                if (viewArr[i] != null) {
                    viewArr[i].setVisibility(4);
                }
            }
            switch (data2[4]) {
                case 2:
                    TextView textView = this.mText1;
                    if (textView != null) {
                        textView.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView2 = this.mText3;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_slow_down));
                    }
                    ImageView imageView = this.mRightBkImg1;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    ImageView imageView2 = this.mRightChe1;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    z = true;
                    break;
                case 3:
                default:
                    z = false;
                    break;
                case 4:
                    TextView textView3 = this.mText1;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView4 = this.mText2;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_searching));
                    }
                    TextView textView5 = this.mText3;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_parking_space));
                    }
                    ImageView imageView3 = this.mRightBkImg1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    ImageView imageView4 = this.mRightChe1;
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                    }
                    ImageView imageView5 = this.mRightRadar;
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    z = true;
                    break;
                case 5:
                    TextView textView6 = this.mText1;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView7 = this.mText2;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_searching));
                    }
                    TextView textView8 = this.mText3;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_parking_space));
                    }
                    ImageView imageView6 = this.mLeftBkImg1;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                    ImageView imageView7 = this.mLeftChe1;
                    if (imageView7 != null) {
                        imageView7.setVisibility(0);
                    }
                    ImageView imageView8 = this.mLeftRadar;
                    if (imageView8 != null) {
                        imageView8.setVisibility(0);
                    }
                    z = true;
                    break;
                case 6:
                    TextView textView9 = this.mText1;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView10 = this.mText2;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_malfunction));
                    }
                    z = true;
                    break;
                case 7:
                    TextView textView11 = this.mText1;
                    if (textView11 != null) {
                        textView11.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView12 = this.mText2;
                    if (textView12 != null) {
                        textView12.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_succeed_in_finding));
                    }
                    TextView textView13 = this.mText3;
                    if (textView13 != null) {
                        textView13.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_parking_space));
                    }
                    ImageView imageView9 = this.mLeftBkImg2;
                    if (imageView9 != null) {
                        imageView9.setVisibility(0);
                    }
                    ImageView imageView10 = this.mLeftChe1;
                    if (imageView10 != null) {
                        imageView10.setVisibility(0);
                    }
                    ImageView imageView11 = this.mLeftTip1;
                    if (imageView11 != null) {
                        imageView11.setVisibility(0);
                    }
                    z = true;
                    break;
                case 8:
                    TextView textView14 = this.mText1;
                    if (textView14 != null) {
                        textView14.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView15 = this.mText2;
                    if (textView15 != null) {
                        textView15.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_succeed_in_finding));
                    }
                    TextView textView16 = this.mText3;
                    if (textView16 != null) {
                        textView16.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_parking_space));
                    }
                    ImageView imageView12 = this.mRightBkImg2;
                    if (imageView12 != null) {
                        imageView12.setVisibility(0);
                    }
                    ImageView imageView13 = this.mRightChe1;
                    if (imageView13 != null) {
                        imageView13.setVisibility(0);
                    }
                    ImageView imageView14 = this.mRightTip1;
                    if (imageView14 != null) {
                        imageView14.setVisibility(0);
                    }
                    z = true;
                    break;
                case 9:
                    TextView textView17 = this.mText1;
                    if (textView17 != null) {
                        textView17.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView15 = this.mImg1;
                    if (imageView15 != null) {
                        imageView15.setVisibility(0);
                    }
                    TextView textView18 = this.mText3;
                    if (textView18 != null) {
                        textView18.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView16 = this.mLeftBkImg2;
                    if (imageView16 != null) {
                        imageView16.setVisibility(0);
                    }
                    ImageView imageView17 = this.mLeftChe1;
                    if (imageView17 != null) {
                        imageView17.setVisibility(0);
                    }
                    ImageView imageView18 = this.mLeftLine2;
                    if (imageView18 != null) {
                        imageView18.setVisibility(0);
                    }
                    z = true;
                    break;
                case 10:
                    TextView textView19 = this.mText1;
                    if (textView19 != null) {
                        textView19.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView19 = this.mImg1;
                    if (imageView19 != null) {
                        imageView19.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_qianjin);
                    }
                    TextView textView20 = this.mText3;
                    if (textView20 != null) {
                        textView20.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView20 = this.mRightBkImg2;
                    if (imageView20 != null) {
                        imageView20.setVisibility(0);
                    }
                    ImageView imageView21 = this.mRightChe1;
                    if (imageView21 != null) {
                        imageView21.setVisibility(0);
                    }
                    ImageView imageView22 = this.mRightLine2;
                    if (imageView22 != null) {
                        imageView22.setVisibility(0);
                    }
                    z = true;
                    break;
                case 11:
                case 13:
                    TextView textView21 = this.mText1;
                    if (textView21 != null) {
                        textView21.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView23 = this.mImg1;
                    if (imageView23 != null) {
                        imageView23.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView22 = this.mText2;
                    if (textView22 != null) {
                        textView22.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_release_the_wheel));
                    }
                    TextView textView23 = this.mText3;
                    if (textView23 != null) {
                        textView23.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_r_into_the_file));
                    }
                    ImageView imageView24 = this.mLeftBkImg2;
                    if (imageView24 != null) {
                        imageView24.setVisibility(0);
                    }
                    ImageView imageView25 = this.mLeftChe4;
                    if (imageView25 != null) {
                        imageView25.setVisibility(0);
                    }
                    z = true;
                    break;
                case 12:
                case 14:
                    TextView textView24 = this.mText1;
                    if (textView24 != null) {
                        textView24.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView26 = this.mImg1;
                    if (imageView26 != null) {
                        imageView26.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView25 = this.mText2;
                    if (textView25 != null) {
                        textView25.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_release_the_wheel));
                    }
                    TextView textView26 = this.mText3;
                    if (textView26 != null) {
                        textView26.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_r_into_the_file));
                    }
                    ImageView imageView27 = this.mRightBkImg2;
                    if (imageView27 != null) {
                        imageView27.setVisibility(0);
                    }
                    ImageView imageView28 = this.mRightChe4;
                    if (imageView28 != null) {
                        imageView28.setVisibility(0);
                    }
                    z = true;
                    break;
                case 15:
                case 17:
                    TextView textView27 = this.mText1;
                    if (textView27 != null) {
                        textView27.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView29 = this.mImg1;
                    if (imageView29 != null) {
                        imageView29.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView28 = this.mText2;
                    if (textView28 != null) {
                        textView28.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_look_around));
                    }
                    TextView textView29 = this.mText3;
                    if (textView29 != null) {
                        textView29.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView30 = this.mLeftBkImg2;
                    if (imageView30 != null) {
                        imageView30.setVisibility(0);
                    }
                    ImageView imageView31 = this.mLeftChe4;
                    if (imageView31 != null) {
                        imageView31.setVisibility(0);
                    }
                    ImageView imageView32 = this.mLeftLine1;
                    if (imageView32 != null) {
                        imageView32.setVisibility(0);
                    }
                    z = true;
                    break;
                case 16:
                case 18:
                    TextView textView30 = this.mText1;
                    if (textView30 != null) {
                        textView30.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView33 = this.mImg1;
                    if (imageView33 != null) {
                        imageView33.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView31 = this.mText2;
                    if (textView31 != null) {
                        textView31.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_look_around));
                    }
                    TextView textView32 = this.mText3;
                    if (textView32 != null) {
                        textView32.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView34 = this.mRightBkImg2;
                    if (imageView34 != null) {
                        imageView34.setVisibility(0);
                    }
                    ImageView imageView35 = this.mRightChe4;
                    if (imageView35 != null) {
                        imageView35.setVisibility(0);
                    }
                    ImageView imageView36 = this.mRightLine1;
                    if (imageView36 != null) {
                        imageView36.setVisibility(0);
                    }
                    z = true;
                    break;
                case 19:
                    TextView textView33 = this.mText1;
                    if (textView33 != null) {
                        textView33.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView37 = this.mImg1;
                    if (imageView37 != null) {
                        imageView37.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView34 = this.mText3;
                    if (textView34 != null) {
                        textView34.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView38 = this.mLeftBkImg2;
                    if (imageView38 != null) {
                        imageView38.setVisibility(0);
                    }
                    ImageView imageView39 = this.mLeftChe3;
                    if (imageView39 != null) {
                        imageView39.setVisibility(0);
                    }
                    ImageView imageView40 = this.mLeftWarningLine2;
                    if (imageView40 != null) {
                        imageView40.setVisibility(0);
                    }
                    z = true;
                    break;
                case 20:
                    TextView textView35 = this.mText1;
                    if (textView35 != null) {
                        textView35.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView41 = this.mImg1;
                    if (imageView41 != null) {
                        imageView41.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView36 = this.mText3;
                    if (textView36 != null) {
                        textView36.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView42 = this.mRightBkImg2;
                    if (imageView42 != null) {
                        imageView42.setVisibility(0);
                    }
                    ImageView imageView43 = this.mRightChe3;
                    if (imageView43 != null) {
                        imageView43.setVisibility(0);
                    }
                    ImageView imageView44 = this.mRightWarningLine2;
                    if (imageView44 != null) {
                        imageView44.setVisibility(0);
                    }
                    z = true;
                    break;
                case 21:
                    TextView textView37 = this.mText1;
                    if (textView37 != null) {
                        textView37.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView45 = this.mImg1;
                    if (imageView45 != null) {
                        imageView45.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_qianjin);
                    }
                    TextView textView38 = this.mText3;
                    if (textView38 != null) {
                        textView38.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView46 = this.mLeftBkImg2;
                    if (imageView46 != null) {
                        imageView46.setVisibility(0);
                    }
                    ImageView imageView47 = this.mLeftChe3;
                    if (imageView47 != null) {
                        imageView47.setVisibility(0);
                    }
                    ImageView imageView48 = this.mLeftLine3;
                    if (imageView48 != null) {
                        imageView48.setVisibility(0);
                    }
                    z = true;
                    break;
                case 22:
                    TextView textView39 = this.mText1;
                    if (textView39 != null) {
                        textView39.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView49 = this.mImg1;
                    if (imageView49 != null) {
                        imageView49.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_qianjin);
                    }
                    TextView textView40 = this.mText3;
                    if (textView40 != null) {
                        textView40.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView50 = this.mRightBkImg2;
                    if (imageView50 != null) {
                        imageView50.setVisibility(0);
                    }
                    ImageView imageView51 = this.mRightChe3;
                    if (imageView51 != null) {
                        imageView51.setVisibility(0);
                    }
                    ImageView imageView52 = this.mRightLine3;
                    if (imageView52 != null) {
                        imageView52.setVisibility(0);
                    }
                    z = true;
                    break;
                case 23:
                    TextView textView41 = this.mText1;
                    if (textView41 != null) {
                        textView41.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView53 = this.mImg1;
                    if (imageView53 != null) {
                        imageView53.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView42 = this.mText3;
                    if (textView42 != null) {
                        textView42.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView54 = this.mLeftBkImg2;
                    if (imageView54 != null) {
                        imageView54.setVisibility(0);
                    }
                    ImageView imageView55 = this.mLeftChe2;
                    if (imageView55 != null) {
                        imageView55.setVisibility(0);
                    }
                    ImageView imageView56 = this.mLeftWarningLine1;
                    if (imageView56 != null) {
                        imageView56.setVisibility(0);
                    }
                    z = true;
                    break;
                case 24:
                    TextView textView43 = this.mText1;
                    if (textView43 != null) {
                        textView43.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView57 = this.mImg1;
                    if (imageView57 != null) {
                        imageView57.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_stop);
                    }
                    TextView textView44 = this.mText3;
                    if (textView44 != null) {
                        textView44.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView58 = this.mRightBkImg2;
                    if (imageView58 != null) {
                        imageView58.setVisibility(0);
                    }
                    ImageView imageView59 = this.mRightChe2;
                    if (imageView59 != null) {
                        imageView59.setVisibility(0);
                    }
                    ImageView imageView60 = this.mRightWarningLine1;
                    if (imageView60 != null) {
                        imageView60.setVisibility(0);
                    }
                    z = true;
                    break;
                case 25:
                    TextView textView45 = this.mText1;
                    if (textView45 != null) {
                        textView45.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView61 = this.mImg1;
                    if (imageView61 != null) {
                        imageView61.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView46 = this.mText3;
                    if (textView46 != null) {
                        textView46.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView62 = this.mLeftBkImg2;
                    if (imageView62 != null) {
                        imageView62.setVisibility(0);
                    }
                    ImageView imageView63 = this.mLeftChe2;
                    if (imageView63 != null) {
                        imageView63.setVisibility(0);
                    }
                    ImageView imageView64 = this.mLeftLine4;
                    if (imageView64 != null) {
                        imageView64.setVisibility(0);
                    }
                    z = true;
                    break;
                case 26:
                    TextView textView47 = this.mText1;
                    if (textView47 != null) {
                        textView47.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView65 = this.mImg1;
                    if (imageView65 != null) {
                        imageView65.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView48 = this.mText3;
                    if (textView48 != null) {
                        textView48.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView66 = this.mRightBkImg2;
                    if (imageView66 != null) {
                        imageView66.setVisibility(0);
                    }
                    ImageView imageView67 = this.mRightChe2;
                    if (imageView67 != null) {
                        imageView67.setVisibility(0);
                    }
                    ImageView imageView68 = this.mRightLine4;
                    if (imageView68 != null) {
                        imageView68.setVisibility(0);
                    }
                    z = true;
                    break;
                case 27:
                    TextView textView49 = this.mText1;
                    if (textView49 != null) {
                        textView49.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView69 = this.mImg1;
                    if (imageView69 != null) {
                        imageView69.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_duigou);
                    }
                    TextView textView50 = this.mText2;
                    if (textView50 != null) {
                        textView50.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_complete));
                    }
                    ImageView imageView70 = this.mRightBkImg2;
                    if (imageView70 != null) {
                        imageView70.setVisibility(0);
                    }
                    ImageView imageView71 = this.mRightChe5;
                    if (imageView71 != null) {
                        imageView71.setVisibility(0);
                    }
                    z = true;
                    break;
                case 28:
                    TextView textView51 = this.mText1;
                    if (textView51 != null) {
                        textView51.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView52 = this.mText2;
                    if (textView52 != null) {
                        textView52.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_can_be_restored));
                    }
                    z = true;
                    break;
                case 29:
                    TextView textView53 = this.mText1;
                    if (textView53 != null) {
                        textView53.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView54 = this.mText2;
                    if (textView54 != null) {
                        textView54.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_cancelled));
                    }
                    z = true;
                    break;
                case 30:
                    TextView textView55 = this.mText1;
                    if (textView55 != null) {
                        textView55.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView56 = this.mText2;
                    if (textView56 != null) {
                        textView56.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_due_to_acceleration));
                    }
                    TextView textView57 = this.mText3;
                    if (textView57 != null) {
                        textView57.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_active_parking_has_been_canceled));
                    }
                    z = true;
                    break;
                case 31:
                    TextView textView58 = this.mText1;
                    if (textView58 != null) {
                        textView58.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView59 = this.mText2;
                    if (textView59 != null) {
                        textView59.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_thanks_to_the_steering_wheel));
                    }
                    TextView textView60 = this.mText3;
                    if (textView60 != null) {
                        textView60.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_active_parking_has_been_canceled));
                    }
                    z = true;
                    break;
                case 32:
                    TextView textView61 = this.mText1;
                    if (textView61 != null) {
                        textView61.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView62 = this.mText2;
                    if (textView62 != null) {
                        textView62.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_unavailable));
                    }
                    z = true;
                    break;
                case 33:
                    TextView textView63 = this.mText1;
                    if (textView63 != null) {
                        textView63.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView64 = this.mText2;
                    if (textView64 != null) {
                        textView64.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_due_to_esc_event));
                    }
                    TextView textView65 = this.mText3;
                    if (textView65 != null) {
                        textView65.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_active_parking_has_been_canceled));
                    }
                    z = true;
                    break;
                case 34:
                    TextView textView66 = this.mText1;
                    if (textView66 != null) {
                        textView66.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView67 = this.mText2;
                    if (textView67 != null) {
                        textView67.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_due_to_abs_event));
                    }
                    TextView textView68 = this.mText3;
                    if (textView68 != null) {
                        textView68.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_active_parking_has_been_canceled));
                    }
                    z = true;
                    break;
                case 35:
                    TextView textView69 = this.mText1;
                    if (textView69 != null) {
                        textView69.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView72 = this.mImg1;
                    if (imageView72 != null) {
                        imageView72.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_qianjin);
                    }
                    TextView textView70 = this.mText2;
                    if (textView70 != null) {
                        textView70.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_please_continue));
                    }
                    TextView textView71 = this.mText3;
                    if (textView71 != null) {
                        textView71.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView73 = this.mLeftBkImg2;
                    if (imageView73 != null) {
                        imageView73.setVisibility(0);
                    }
                    ImageView imageView74 = this.mLeftChe3;
                    if (imageView74 != null) {
                        imageView74.setVisibility(0);
                    }
                    ImageView imageView75 = this.mLeftLine3;
                    if (imageView75 != null) {
                        imageView75.setVisibility(0);
                    }
                    z = true;
                    break;
                case 36:
                    TextView textView72 = this.mText1;
                    if (textView72 != null) {
                        textView72.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView76 = this.mImg1;
                    if (imageView76 != null) {
                        imageView76.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_qianjin);
                    }
                    TextView textView73 = this.mText2;
                    if (textView73 != null) {
                        textView73.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_please_continue));
                    }
                    TextView textView74 = this.mText3;
                    if (textView74 != null) {
                        textView74.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_go_ahead));
                    }
                    ImageView imageView77 = this.mRightBkImg2;
                    if (imageView77 != null) {
                        imageView77.setVisibility(0);
                    }
                    ImageView imageView78 = this.mRightChe3;
                    if (imageView78 != null) {
                        imageView78.setVisibility(0);
                    }
                    ImageView imageView79 = this.mRightLine3;
                    if (imageView79 != null) {
                        imageView79.setVisibility(0);
                    }
                    z = true;
                    break;
                case 37:
                    TextView textView75 = this.mText1;
                    if (textView75 != null) {
                        textView75.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView80 = this.mImg1;
                    if (imageView80 != null) {
                        imageView80.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView76 = this.mText2;
                    if (textView76 != null) {
                        textView76.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_please_continue));
                    }
                    TextView textView77 = this.mText3;
                    if (textView77 != null) {
                        textView77.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView81 = this.mLeftBkImg2;
                    if (imageView81 != null) {
                        imageView81.setVisibility(0);
                    }
                    ImageView imageView82 = this.mLeftChe2;
                    if (imageView82 != null) {
                        imageView82.setVisibility(0);
                    }
                    ImageView imageView83 = this.mLeftLine4;
                    if (imageView83 != null) {
                        imageView83.setVisibility(0);
                    }
                    z = true;
                    break;
                case 38:
                    TextView textView78 = this.mText1;
                    if (textView78 != null) {
                        textView78.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    ImageView imageView84 = this.mImg1;
                    if (imageView84 != null) {
                        imageView84.setVisibility(0);
                        this.mImg1.setBackgroundResource(R.drawable.zidongboche_houtui);
                    }
                    TextView textView79 = this.mText2;
                    if (textView79 != null) {
                        textView79.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_please_continue));
                    }
                    TextView textView80 = this.mText3;
                    if (textView80 != null) {
                        textView80.setVisibility(0);
                        this.mText3.setText(this.mContext.getString(R.string.lbl_reversing));
                    }
                    ImageView imageView85 = this.mRightBkImg2;
                    if (imageView85 != null) {
                        imageView85.setVisibility(0);
                    }
                    ImageView imageView86 = this.mRightChe2;
                    if (imageView86 != null) {
                        imageView86.setVisibility(0);
                    }
                    ImageView imageView87 = this.mRightLine4;
                    if (imageView87 != null) {
                        imageView87.setVisibility(0);
                    }
                    z = true;
                    break;
                case 39:
                    TextView textView81 = this.mText1;
                    if (textView81 != null) {
                        textView81.setVisibility(0);
                        this.mText1.setText(this.mContext.getString(R.string.lbl_active_parking));
                    }
                    TextView textView82 = this.mText2;
                    if (textView82 != null) {
                        textView82.setVisibility(0);
                        this.mText2.setText(this.mContext.getString(R.string.lbl_cancelled));
                    }
                    z = true;
                    break;
            }
            if ((data2[3] & 1) != 0 ? z : false) {
                if (this.mIsHLMsgShow) {
                    return;
                }
                showHLMsgWnd();
                return;
            }
            hideHLMsgWnd();
        }
    }
}
