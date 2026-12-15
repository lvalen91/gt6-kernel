package com.szchoiceway.canbus.CanParase;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class PlugInRadar {
    private static final int EVENT_CHECK_RADAR_VALID = 507;
    private static final String TAG = "PlugInRadar";
    private static CanApp mApp;
    private boolean bFrontRadarShow;
    private int mCarType;
    private Context mContext;
    private int mCustomerType;
    private int mLogoType;
    private SysProviderOpt mProvider;
    private boolean mSpecialEdition;
    private static int[] iRadarFLRes = {R.drawable.f1_1, R.drawable.f1_2, R.drawable.f1_3, R.drawable.f1_4, R.drawable.f1_5, R.drawable.f1_6, R.drawable.f1_7, R.drawable.f1_8, R.drawable.f1_9, R.drawable.f1_10};
    private static int[] iRadarFLCRes = {R.drawable.f2_1, R.drawable.f2_2, R.drawable.f2_3, R.drawable.f2_4, R.drawable.f2_5, R.drawable.f2_6, R.drawable.f2_7, R.drawable.f2_8, R.drawable.f2_9, R.drawable.f2_10};
    private static int[] iRadarFRCRes = {R.drawable.f3_1, R.drawable.f3_2, R.drawable.f3_3, R.drawable.f3_4, R.drawable.f3_5, R.drawable.f3_6, R.drawable.f3_7, R.drawable.f3_8, R.drawable.f3_9, R.drawable.f3_10};
    private static int[] iRadarFRRes = {R.drawable.f4_1, R.drawable.f4_2, R.drawable.f4_3, R.drawable.f4_4, R.drawable.f4_5, R.drawable.f4_6, R.drawable.f4_7, R.drawable.f4_8, R.drawable.f4_9, R.drawable.f4_10};
    private static int[] iRadarRLRes = {R.drawable.r1_1, R.drawable.r1_2, R.drawable.r1_3, R.drawable.r1_4, R.drawable.r1_5, R.drawable.r1_6, R.drawable.r1_7, R.drawable.r1_8, R.drawable.r1_9, R.drawable.r1_10};
    private static int[] iRadarRLCRes = {R.drawable.r2_1, R.drawable.r2_2, R.drawable.r2_3, R.drawable.r2_4, R.drawable.r2_5, R.drawable.r2_6, R.drawable.r2_7, R.drawable.r2_8, R.drawable.r2_9, R.drawable.r2_10};
    private static int[] iRadarRRCRes = {R.drawable.r3_1, R.drawable.r3_2, R.drawable.r3_3, R.drawable.r3_4, R.drawable.r3_5, R.drawable.r3_6, R.drawable.r3_7, R.drawable.r3_8, R.drawable.r3_9, R.drawable.r3_10};
    private static int[] iRadarRRRes = {R.drawable.r4_1, R.drawable.r4_2, R.drawable.r4_3, R.drawable.r4_4, R.drawable.r4_5, R.drawable.r4_6, R.drawable.r4_7, R.drawable.r4_8, R.drawable.r4_9, R.drawable.r4_10};
    private static int[] iRadarLeftFRes = {R.drawable.plug_radar_zuo_12, R.drawable.plug_radar_zuo_12, R.drawable.plug_radar_zuo_12, R.drawable.plug_radar_zuo_12, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11};
    private static int[] iRadarLeftFMRes = {R.drawable.plug_radar_zuo_22, R.drawable.plug_radar_zuo_22, R.drawable.plug_radar_zuo_22, R.drawable.plug_radar_zuo_22, R.drawable.plug_radar_zuo_21, R.drawable.plug_radar_zuo_21, R.drawable.plug_radar_zuo_21, R.drawable.plug_radar_zuo_21, R.drawable.plug_radar_zuo_21, R.drawable.plug_radar_zuo_21};
    private static int[] iRadarLeftRMRes = {R.drawable.plug_radar_zuo_32, R.drawable.plug_radar_zuo_32, R.drawable.plug_radar_zuo_32, R.drawable.plug_radar_zuo_32, R.drawable.plug_radar_zuo_31, R.drawable.plug_radar_zuo_31, R.drawable.plug_radar_zuo_31, R.drawable.plug_radar_zuo_31, R.drawable.plug_radar_zuo_31, R.drawable.plug_radar_zuo_31};
    private static int[] iRadarLeftRRes = {R.drawable.plug_radar_zuo_42, R.drawable.plug_radar_zuo_42, R.drawable.plug_radar_zuo_42, R.drawable.plug_radar_zuo_42, R.drawable.plug_radar_zuo_41, R.drawable.plug_radar_zuo_41, R.drawable.plug_radar_zuo_41, R.drawable.plug_radar_zuo_41, R.drawable.plug_radar_zuo_41, R.drawable.plug_radar_zuo_41};
    private static int[] iRadarRightFRes = {R.drawable.plug_radar_you_12, R.drawable.plug_radar_you_12, R.drawable.plug_radar_you_12, R.drawable.plug_radar_you_12, R.drawable.plug_radar_you_11, R.drawable.plug_radar_you_11, R.drawable.plug_radar_you_11, R.drawable.plug_radar_you_11, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_zuo_11};
    private static int[] iRadarRightFMRes = {R.drawable.plug_radar_you_22, R.drawable.plug_radar_you_22, R.drawable.plug_radar_you_22, R.drawable.plug_radar_you_22, R.drawable.plug_radar_you_21, R.drawable.plug_radar_you_21, R.drawable.plug_radar_you_21, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_you_21, R.drawable.plug_radar_zuo_11};
    private static int[] iRadarRightRMRes = {R.drawable.plug_radar_you_32, R.drawable.plug_radar_you_32, R.drawable.plug_radar_you_32, R.drawable.plug_radar_you_32, R.drawable.plug_radar_you_31, R.drawable.plug_radar_you_31, R.drawable.plug_radar_you_31, R.drawable.plug_radar_you_31, R.drawable.plug_radar_you_31, R.drawable.plug_radar_you_31};
    private static int[] iRadarRightRRes = {R.drawable.plug_radar_you_42, R.drawable.plug_radar_you_42, R.drawable.plug_radar_you_42, R.drawable.plug_radar_you_42, R.drawable.plug_radar_you_41, R.drawable.plug_radar_you_41, R.drawable.plug_radar_zuo_11, R.drawable.plug_radar_you_41, R.drawable.plug_radar_you_41, R.drawable.plug_radar_you_41};
    private boolean mInBackcarMode = false;
    private WindowManager wm = null;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private WindowManager.LayoutParams wmRadarParams = new WindowManager.LayoutParams();
    private View mRadarView = null;
    private boolean mIsRadarShow = false;
    private ImageView mImageRadarFL = null;
    private ImageView mImageRadarFLC = null;
    private ImageView mImageRadarFRC = null;
    private ImageView mImageRadarFR = null;
    private ImageView mImageRadarRL = null;
    private ImageView mImageRadarRLC = null;
    private ImageView mImageRadarRRC = null;
    private ImageView mImageRadarRR = null;
    private ImageView mImageRadarLeftF = null;
    private ImageView mImageRadarLeftFM = null;
    private ImageView mImageRadarLeftRM = null;
    private ImageView mImageRadarLeftR = null;
    private ImageView mImageRadarRightF = null;
    private ImageView mImageRadarRightFM = null;
    private ImageView mImageRadarRightRM = null;
    private ImageView mImageRadarRightR = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.PlugInRadar.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    };

    public PlugInRadar(Context context) {
        this.mContext = null;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.mProvider = null;
        this.mCarType = 0;
        this.mSpecialEdition = false;
        this.bFrontRadarShow = true;
        this.mContext = context;
        CanApp canApp = (CanApp) context.getApplicationContext();
        mApp = canApp;
        if (canApp != null) {
            SysProviderOpt provider = canApp.getProvider();
            this.mProvider = provider;
            this.mSpecialEdition = provider.getRecordBoolean(SysProviderOpt.SET_SPECIAL_EDITION_KEY, this.mSpecialEdition);
            this.mCarType = mApp.getCanCarType();
            this.mLogoType = mApp.getLogoType();
            this.mCustomerType = mApp.getmCustomerType();
            this.bFrontRadarShow = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_FRONT_RADAR_SHOW_SET, false);
        }
        initRadarWnd();
        this.mhandler.sendEmptyMessageDelayed(EVENT_CHECK_RADAR_VALID, 1000L);
    }

    public void startBackcar() {
        if (this.mInBackcarMode) {
            return;
        }
        Log.i(TAG, "startBackcar");
    }

    public boolean isBackcarMode() {
        try {
            CanApp canApp = mApp;
            if (canApp != null && canApp.getEvtService() != null) {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    this.mInBackcarMode = true;
                } else {
                    this.mInBackcarMode = false;
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return this.mInBackcarMode;
    }

    public void endBackcar() {
        if (this.mInBackcarMode) {
            this.mInBackcarMode = false;
            Log.i(TAG, "endBackcar");
        }
    }

    private void initRadarWnd() {
        if (Build.VERSION.SDK_INT >= 27) {
            this.mSystemTitleHeight = mApp.getStatusBarHeight();
        }
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mRadarView = View.inflate(this.mContext, R.layout.carradar_layout, null);
        this.wmRadarParams.type = 2021;
        this.wmRadarParams.format = 1;
        this.wmRadarParams.flags = EventUtils.CARTYPE_HavalH2_LO;
        this.wmRadarParams.gravity = 51;
        this.wmRadarParams.x = 0;
        this.wmRadarParams.y = this.mSystemTitleHeight;
        this.wmRadarParams.width = this.mWidth;
        this.wmRadarParams.height = this.mHeight;
        InitRadarView();
    }

    private void InitRadarView() {
        ImageView imageView;
        this.mImageRadarFL = (ImageView) this.mRadarView.findViewById(R.id.CarF1_1);
        this.mImageRadarFLC = (ImageView) this.mRadarView.findViewById(R.id.CarF2_1);
        this.mImageRadarFRC = (ImageView) this.mRadarView.findViewById(R.id.CarF3_1);
        this.mImageRadarFR = (ImageView) this.mRadarView.findViewById(R.id.CarF4_1);
        ImageView imageView2 = this.mImageRadarFL;
        if (imageView2 != null) {
            imageView2.setBackground(null);
        }
        ImageView imageView3 = this.mImageRadarFLC;
        if (imageView3 != null) {
            imageView3.setBackground(null);
        }
        ImageView imageView4 = this.mImageRadarFRC;
        if (imageView4 != null) {
            imageView4.setBackground(null);
        }
        ImageView imageView5 = this.mImageRadarFR;
        if (imageView5 != null) {
            imageView5.setBackground(null);
        }
        this.mImageRadarRL = (ImageView) this.mRadarView.findViewById(R.id.CarR1_1);
        this.mImageRadarRLC = (ImageView) this.mRadarView.findViewById(R.id.CarR2_1);
        this.mImageRadarRRC = (ImageView) this.mRadarView.findViewById(R.id.CarR3_1);
        this.mImageRadarRR = (ImageView) this.mRadarView.findViewById(R.id.CarR4_1);
        ImageView imageView6 = this.mImageRadarRL;
        if (imageView6 != null) {
            imageView6.setBackground(null);
        }
        ImageView imageView7 = this.mImageRadarRLC;
        if (imageView7 != null) {
            imageView7.setBackground(null);
        }
        ImageView imageView8 = this.mImageRadarRRC;
        if (imageView8 != null) {
            imageView8.setBackground(null);
        }
        ImageView imageView9 = this.mImageRadarRR;
        if (imageView9 != null) {
            imageView9.setBackground(null);
        }
        this.mImageRadarLeftF = (ImageView) this.mRadarView.findViewById(R.id.CarLeft1_1);
        this.mImageRadarLeftFM = (ImageView) this.mRadarView.findViewById(R.id.CarLeft2_1);
        this.mImageRadarLeftRM = (ImageView) this.mRadarView.findViewById(R.id.CarLeft3_1);
        this.mImageRadarLeftR = (ImageView) this.mRadarView.findViewById(R.id.CarLeft4_1);
        ImageView imageView10 = this.mImageRadarLeftF;
        if (imageView10 != null) {
            imageView10.setBackground(null);
        }
        ImageView imageView11 = this.mImageRadarLeftFM;
        if (imageView11 != null) {
            imageView11.setBackground(null);
        }
        ImageView imageView12 = this.mImageRadarLeftRM;
        if (imageView12 != null) {
            imageView12.setBackground(null);
        }
        ImageView imageView13 = this.mImageRadarLeftR;
        if (imageView13 != null) {
            imageView13.setBackground(null);
        }
        this.mImageRadarRightF = (ImageView) this.mRadarView.findViewById(R.id.CarRight1_1);
        this.mImageRadarRightFM = (ImageView) this.mRadarView.findViewById(R.id.CarRight2_1);
        this.mImageRadarRightRM = (ImageView) this.mRadarView.findViewById(R.id.CarRight3_1);
        this.mImageRadarRightR = (ImageView) this.mRadarView.findViewById(R.id.CarRight4_1);
        ImageView imageView14 = this.mImageRadarRightF;
        if (imageView14 != null) {
            imageView14.setBackground(null);
        }
        ImageView imageView15 = this.mImageRadarRightFM;
        if (imageView15 != null) {
            imageView15.setBackground(null);
        }
        ImageView imageView16 = this.mImageRadarRightRM;
        if (imageView16 != null) {
            imageView16.setBackground(null);
        }
        ImageView imageView17 = this.mImageRadarRightR;
        if (imageView17 != null) {
            imageView17.setBackground(null);
        }
        if (!suvCar() || (imageView = (ImageView) this.mRadarView.findViewById(R.id.plugRadarCar)) == null) {
            return;
        }
        imageView.setBackgroundResource(R.drawable.car2_suv);
    }

    private void showRadarWnd() {
        WindowManager windowManager;
        View view;
        if (this.mIsRadarShow || (windowManager = this.wm) == null || (view = this.mRadarView) == null) {
            return;
        }
        windowManager.addView(view, this.wmRadarParams);
        this.mIsRadarShow = true;
    }

    public void hideRadarWnd() {
        WindowManager windowManager;
        View view;
        if (!this.mIsRadarShow || (windowManager = this.wm) == null || (view = this.mRadarView) == null) {
            return;
        }
        windowManager.removeView(view);
        this.mIsRadarShow = false;
    }

    public boolean isRadarShowMode() {
        return this.mIsRadarShow;
    }

    private boolean checkRadarDataIsValid(byte[] data) {
        if (isBackcarMode()) {
            return true;
        }
        if ((data[0] & 1) == 0) {
            return false;
        }
        for (int i = 1; i < data.length; i++) {
            if ((data[i] & 255) < 160) {
                return true;
            }
        }
        return false;
    }

    public void setRadarData(byte[] data) {
        setRadarData(data, false);
    }

    public void setRadarData(byte[] data, boolean bBackCarRadarShow) {
        int i;
        if (this.mRadarView == null || data == null || data.length < 9) {
            return;
        }
        Log.i(TAG, "setRadarData = " + EventUtils.bytesToHexString(data));
        if (isBackcarMode() && !bBackCarRadarShow) {
            hideRadarWnd();
            return;
        }
        if (!checkRadarDataIsValid(data)) {
            hideRadarWnd();
            return;
        }
        if (!this.bFrontRadarShow && mApp.isHorizontal() && !bBackCarRadarShow) {
            hideRadarWnd();
            return;
        }
        if (!this.mIsRadarShow) {
            showRadarWnd();
        }
        int i2 = 0;
        while (i2 < data.length - 1) {
            int i3 = this.mCarType;
            if (i3 == 142 || i3 == 141) {
                int i4 = i2 + 1;
                if ((data[i4] & 255) < 255) {
                    data[i4] = (byte) ((data[i4] & 255) / 2);
                }
            } else if (i3 == 52 || i3 == 1240 || (((i = this.mCustomerType) == 3 && (i3 == 73 || i3 == 74 || i3 == 75)) || ((!this.mSpecialEdition && i == 2 && i3 == 162) || i3 == 202))) {
                int i5 = i2 + 1;
                if ((data[i5] & 255) < 255) {
                    data[i5] = (byte) ((data[i5] & 255) / 2);
                }
            }
            i2++;
            if ((data[i2] & 255) >= 255) {
                data[i2] = 0;
            } else if ((data[i2] & 255) >= 0 && (data[i2] & 255) <= 10) {
                data[i2] = 1;
            } else if ((data[i2] & 255) >= 11 && (data[i2] & 255) <= 20) {
                data[i2] = 2;
            } else if ((data[i2] & 255) >= 21 && (data[i2] & 255) <= 30) {
                data[i2] = 3;
            } else if ((data[i2] & 255) >= 31 && (data[i2] & 255) <= 40) {
                data[i2] = 4;
            } else if ((data[i2] & 255) >= 41 && (data[i2] & 255) <= 50) {
                data[i2] = 5;
            } else if ((data[i2] & 255) >= 51 && (data[i2] & 255) <= 60) {
                data[i2] = 6;
            } else if ((data[i2] & 255) >= 61 && (data[i2] & 255) <= 70) {
                data[i2] = 7;
            } else if ((data[i2] & 255) >= 71 && (data[i2] & 255) <= 100) {
                data[i2] = 8;
            } else if ((data[i2] & 255) >= 101 && (data[i2] & 255) <= 159) {
                data[i2] = 9;
            } else {
                data[i2] = -1;
            }
        }
        Log.i(TAG, "setRadarData: data" + EventUtils.bytesToHexString(data));
        ImageView imageView = this.mImageRadarFL;
        if (imageView != null) {
            if ((data[1] & 255) == 0 || (data[1] & 255) > 10) {
                imageView.setBackground(null);
            } else if (data[1] > 0 && data[1] <= 10) {
                imageView.setBackgroundResource(iRadarFLRes[data[1] - 1]);
            }
        }
        ImageView imageView2 = this.mImageRadarFLC;
        if (imageView2 != null) {
            if ((data[2] & 255) == 0 || (data[2] & 255) > 10) {
                imageView2.setBackground(null);
            } else if (data[2] > 0 && data[2] <= 10) {
                imageView2.setBackgroundResource(iRadarFLCRes[data[2] - 1]);
            }
        }
        ImageView imageView3 = this.mImageRadarFRC;
        if (imageView3 != null) {
            if ((data[3] & 255) == 0 || (data[3] & 255) > 10) {
                imageView3.setBackground(null);
            } else if (data[3] > 0 && data[3] <= 10) {
                imageView3.setBackgroundResource(iRadarFRCRes[data[3] - 1]);
            }
        }
        ImageView imageView4 = this.mImageRadarFR;
        if (imageView4 != null) {
            if ((data[4] & 255) == 0 || (data[4] & 255) > 10) {
                imageView4.setBackground(null);
            } else if (data[4] > 0 && data[4] <= 10) {
                imageView4.setBackgroundResource(iRadarFRRes[data[4] - 1]);
            }
        }
        ImageView imageView5 = this.mImageRadarRL;
        if (imageView5 != null) {
            if ((data[5] & 255) == 0 || (data[5] & 255) > 10) {
                imageView5.setBackground(null);
            } else if (data[5] > 0 && data[5] <= 10) {
                imageView5.setBackgroundResource(iRadarRLRes[data[5] - 1]);
            }
        }
        ImageView imageView6 = this.mImageRadarRLC;
        if (imageView6 != null) {
            if ((data[6] & 255) == 0 || (data[6] & 255) > 10) {
                imageView6.setBackground(null);
            } else if (data[6] > 0 && data[6] <= 10) {
                imageView6.setBackgroundResource(iRadarRLCRes[data[6] - 1]);
            }
        }
        ImageView imageView7 = this.mImageRadarRRC;
        if (imageView7 != null) {
            if ((data[7] & 255) == 0 || (data[7] & 255) > 10) {
                imageView7.setBackground(null);
            } else if (data[7] > 0 && data[7] <= 10) {
                imageView7.setBackgroundResource(iRadarRRCRes[data[7] - 1]);
            }
        }
        ImageView imageView8 = this.mImageRadarRR;
        if (imageView8 != null) {
            if ((data[8] & 255) == 0 || (data[8] & 255) > 10) {
                imageView8.setBackground(null);
            } else if (data[8] > 0 && data[8] <= 10) {
                imageView8.setBackgroundResource(iRadarRRRes[data[8] - 1]);
            }
        }
        if (data.length > 16) {
            ImageView imageView9 = this.mImageRadarLeftF;
            if (imageView9 != null) {
                if ((data[9] & 255) == 0 || (data[9] & 255) > 10) {
                    imageView9.setBackground(null);
                } else if (data[9] > 0 && data[9] <= 10) {
                    imageView9.setBackgroundResource(iRadarLeftFRes[data[9] - 1]);
                }
            }
            ImageView imageView10 = this.mImageRadarLeftFM;
            if (imageView10 != null) {
                if ((data[10] & 255) == 0 || (data[10] & 255) > 10) {
                    imageView10.setBackground(null);
                } else if (data[10] > 0 && data[10] <= 10) {
                    imageView10.setBackgroundResource(iRadarLeftFMRes[data[10] - 1]);
                }
            }
            ImageView imageView11 = this.mImageRadarLeftRM;
            if (imageView11 != null) {
                if ((data[11] & 255) == 0 || (data[11] & 255) > 10) {
                    imageView11.setBackground(null);
                } else if (data[11] > 0 && data[11] <= 10) {
                    imageView11.setBackgroundResource(iRadarLeftRMRes[data[11] - 1]);
                }
            }
            ImageView imageView12 = this.mImageRadarLeftR;
            if (imageView12 != null) {
                if ((data[12] & 255) == 0 || (data[12] & 255) > 10) {
                    imageView12.setBackground(null);
                } else if (data[12] > 0 && data[12] <= 10) {
                    imageView12.setBackgroundResource(iRadarLeftRRes[data[12] - 1]);
                }
            }
            ImageView imageView13 = this.mImageRadarRightF;
            if (imageView13 != null) {
                if ((data[13] & 255) == 0 || (data[13] & 255) > 10) {
                    imageView13.setBackground(null);
                } else if (data[13] > 0 && data[13] <= 10) {
                    imageView13.setBackgroundResource(iRadarRightFRes[data[13] - 1]);
                }
            }
            ImageView imageView14 = this.mImageRadarRightFM;
            if (imageView14 != null) {
                if ((data[14] & 255) == 0 || (data[14] & 255) > 10) {
                    imageView14.setBackground(null);
                } else if (data[14] > 0 && data[14] <= 10) {
                    imageView14.setBackgroundResource(iRadarRightFMRes[data[14] - 1]);
                }
            }
            ImageView imageView15 = this.mImageRadarRightRM;
            if (imageView15 != null) {
                if ((data[15] & 255) == 0 || (data[15] & 255) > 10) {
                    imageView15.setBackground(null);
                } else if (data[15] > 0 && data[15] <= 10) {
                    imageView15.setBackgroundResource(iRadarRightRMRes[data[15] - 1]);
                }
            }
            ImageView imageView16 = this.mImageRadarRightR;
            if (imageView16 != null) {
                if ((data[16] & 255) == 0 || (data[16] & 255) > 10) {
                    imageView16.setBackground(null);
                } else {
                    if (data[16] <= 0 || data[16] > 10) {
                        return;
                    }
                    imageView16.setBackgroundResource(iRadarRightRRes[data[16] - 1]);
                }
            }
        }
    }

    public boolean suvCar() {
        int i;
        int i2 = this.mLogoType;
        return i2 == 127 || i2 == 126 || i2 == 198 || i2 == 199 || i2 == 192 || i2 == 193 || i2 == 74 || i2 == 73 || i2 == 75 || i2 == 214 || i2 == 255 || i2 == 253 || i2 == 21 || i2 == 22 || i2 == 23 || i2 == 168 || i2 == 169 || i2 == 167 || i2 == 166 || i2 == 25 || i2 == 24 || i2 == 241 || i2 == 240 || (i = this.mCarType) == 180 || i == 297;
    }
}
