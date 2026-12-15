package com.szchoiceway.view;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.ThreadUtil;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class LogoWindowView extends Fragment implements View.OnClickListener {
    private static final String TAG = "LogoWindowView";
    private static LogoWindowView instance;
    private EventService mContext;
    private SysProviderOpt mProvider;
    private WindowManager wm = null;
    private WindowManager.LayoutParams wmParams = new WindowManager.LayoutParams();
    private View mLogoView = null;
    private boolean mIsLogoMode = false;
    private int mWidth = 0;
    private int mHeight = 0;
    private ImageView mImgCarLogo = null;
    private final Runnable mRunnable = new Runnable() { // from class: com.szchoiceway.view.LogoWindowView$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.hideLogoWnd();
        }
    };

    public LogoWindowView(EventService eventService) {
        this.mContext = null;
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        initLogoWnd();
    }

    public static LogoWindowView getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (LogoWindowView.class) {
                if (instance == null) {
                    instance = new LogoWindowView(eventService);
                }
            }
        }
        return instance;
    }

    public void initLogoWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels;
        Log.i(TAG, "initLogoWnd mHeight: " + this.mHeight);
        this.wmParams.type = 2021;
        this.wmParams.flags = 1288;
        this.wmParams.format = 1;
        this.wmParams.gravity = 17;
        this.wmParams.width = -1;
        this.wmParams.height = -1;
        this.mLogoView = View.inflate(this.mContext, R.layout.layout_logo_view, null);
        initView();
    }

    private void initView() {
        if (this.mLogoView == null) {
            return;
        }
        int[] iArr = {R.id.imgCarLogo};
        for (int i = 0; i < 1; i++) {
            View viewFindViewById = this.mLogoView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        onRefreshView();
    }

    public void showLogoWnd() {
        View view;
        Log.i(TAG, "showLogoWnd mIsLogoMode: " + this.mIsLogoMode);
        Log.i(TAG, "showLogoWnd mLogoView: " + this.mLogoView);
        if (!this.mIsLogoMode && this.wm != null && (view = this.mLogoView) != null) {
            if (view.getParent() == null) {
                this.wm.addView(this.mLogoView, this.wmParams);
            }
            this.mIsLogoMode = true;
        }
        ThreadUtil.get().removeCallbacks(this.mRunnable);
        if (this.mContext.getCustomerType() == 4 || this.mContext.getCustomerType() == 61) {
            ThreadUtil.runInUiThread(this.mRunnable, 5000L);
        } else {
            ThreadUtil.runInUiThread(this.mRunnable, 3000L);
        }
    }

    public void hideLogoWnd() {
        View view;
        if (!this.mIsLogoMode || this.wm == null || (view = this.mLogoView) == null) {
            return;
        }
        if (view.getParent() != null) {
            this.wm.removeView(this.mLogoView);
        }
        this.mIsLogoMode = false;
    }

    private void onRefreshView() {
        View view = this.mLogoView;
        if (view == null) {
            return;
        }
        this.mImgCarLogo = (ImageView) view.findViewById(R.id.imgCarLogo);
        String str = Environment.getExternalStorageDirectory() + File.separator + "zxwlogo.png";
        Log.i(TAG, "Environment path = " + str);
        Bitmap loacalBitmap = getLoacalBitmap(str);
        Log.e(TAG, "bitmap.exists() == " + loacalBitmap);
        if (loacalBitmap != null) {
            ImageView imageView = this.mImgCarLogo;
            if (imageView != null) {
                imageView.setImageBitmap(loacalBitmap);
                return;
            }
            return;
        }
        if (this.mContext.getUINumber() == 44 || this.mContext.getUINumber() == 138) {
            if ((this.mContext.getCarYear() >= 19 && this.mContext.getCarYear() <= 24) || this.mContext.getCarYear() == 32) {
                ImageView imageView2 = this.mImgCarLogo;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.cheku_jaguar_logo);
                }
            } else {
                ImageView imageView3 = this.mImgCarLogo;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.cheku_landrover_logo);
                }
            }
        }
        if (this.mContext.getCustomerType() == 4 || this.mContext.getCustomerType() == 61) {
            Log.i(TAG, "onRefreshView getCanCarType(): " + this.mContext.getCanCarType() + ", getLogoType(): " + this.mContext.getLogoType());
            if (this.mContext.getLogoType() == 210 || this.mContext.getLogoType() == 211 || this.mContext.getLogoType() == 212 || this.mContext.getLogoType() == 213) {
                ImageView imageView4 = this.mImgCarLogo;
                if (imageView4 != null) {
                    imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    this.mImgCarLogo.setImageResource(R.drawable.yimi_gongyang_logo);
                    return;
                }
                return;
            }
            if (this.mContext.getCanCarType() == 15 || this.mContext.getCanCarType() == 16 || this.mContext.getCanCarType() == 17 || this.mContext.getCanCarType() == 18) {
                ImageView imageView5 = this.mImgCarLogo;
                if (imageView5 != null) {
                    imageView5.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    this.mImgCarLogo.setImageResource(R.drawable.yimi_gmc_logo);
                    return;
                }
                return;
            }
            if (this.mContext.getCanCarType() == 11 || this.mContext.getCanCarType() == 12 || this.mContext.getCanCarType() == 14 || this.mContext.getCanCarType() == 90 || this.mContext.getCanCarType() == 91 || this.mContext.getCanCarType() == 184 || this.mContext.getCanCarType() == 185 || this.mContext.getCanCarType() == 289 || this.mContext.getCanCarType() == 45 || this.mContext.getCanCarType() == 46 || this.mContext.getCanCarType() == 162 || this.mContext.getCanCarType() == 161 || this.mContext.getCanCarType() == 3 || this.mContext.getCanCarType() == 4 || this.mContext.getCanCarType() == 291) {
                ImageView imageView6 = this.mImgCarLogo;
                if (imageView6 != null) {
                    imageView6.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    this.mImgCarLogo.setImageResource(R.drawable.yimi_ford_logo);
                    return;
                }
                return;
            }
            View viewFindViewById = this.mLogoView.findViewById(R.id.vwCslLogoMain);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(null);
            }
        }
    }

    public Bitmap getLoacalBitmap(String str) {
        if (str == null) {
            return null;
        }
        if (new File(str).exists()) {
            Log.e(TAG, "mFile.exists()");
            return BitmapFactory.decodeFile(str);
        }
        Log.e(TAG, "mFile not exists()");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.imgCarLogo) {
            return;
        }
        hideLogoWnd();
    }
}
