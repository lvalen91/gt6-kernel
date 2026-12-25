package com.szchoiceway.eventcenter.base;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.android.material.badge.BadgeDrawable;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.eventcenter.utils.ThreadUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseWindow {
    private static final String TAG = "BaseWindow";
    protected Context mContext;
    protected WindowManager.LayoutParams mLayoutParams;
    protected boolean mRtl;
    protected EventService mService;
    public View mView;
    public Context remouteContext;
    protected int screenHeight;
    protected int screenWidth;
    protected WindowManager wm;
    protected boolean isAdd = false;
    private boolean mAutoHide = false;
    private long time = 8000;
    private final Runnable mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.base.BaseWindow$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.removeView();
        }
    };
    private final Runnable mRunnableContent = new Runnable() { // from class: com.szchoiceway.eventcenter.base.BaseWindow$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.hindContentView();
        }
    };
    public View mBaseView = null;

    protected BaseWindow(Context context) {
        if (context instanceof EventService) {
            this.mService = (EventService) context;
        }
        SysProviderOpt sysProviderOpt = this.mService.getSysProviderOpt();
        this.mContext = context;
        this.wm = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.screenWidth = displayMetrics.widthPixels;
        this.screenHeight = displayMetrics.heightPixels;
        Log.i(TAG, "BaseWindow: screenWidth = " + this.screenWidth + ", screenHeight = " + this.screenHeight);
        this.mRtl = sysProviderOpt.getRecordBoolean(SysProviderOpt.SYS_YOUTAI_CAR_SET, false);
        initLayoutParams();
        initView();
    }

    protected void addView() {
        if (!this.isAdd && this.wm != null && this.mView != null && this.mLayoutParams != null) {
            Log.e(TAG, "control addView isAdd = " + this.isAdd);
            this.wm.addView(this.mView, this.mLayoutParams);
            this.isAdd = true;
        }
        if (this.mAutoHide) {
            ThreadUtil.get().removeCallbacks(this.mRunnable);
            ThreadUtil.runInUiThread(this.mRunnable, this.time);
            ThreadUtil.get().removeCallbacks(this.mRunnableContent);
            Runnable runnable = this.mRunnableContent;
            long j = this.time;
            ThreadUtil.runInUiThread(runnable, j - 3000 >= 1000 ? j - 3000 : 1000L);
        }
    }

    public void configChanged() {
        initView();
    }

    protected View getRemoteBaseView() {
        Object systemService;
        XmlResourceParser layout;
        try {
            Context contextCreatePackageContext = this.mContext.createPackageContext("com.szchoiceway.customerui", 3);
            this.remouteContext = contextCreatePackageContext;
            if (contextCreatePackageContext != null && (systemService = contextCreatePackageContext.getSystemService("layout_inflater")) != null) {
                LayoutInflater layoutInflater = (LayoutInflater) systemService;
                Resources resources = this.remouteContext.getResources();
                int identifier = resources.getIdentifier(inflateLayout(), "layout", "com.szchoiceway.customerui");
                if (identifier != 0 && (layout = resources.getLayout(identifier)) != null) {
                    this.mBaseView = layoutInflater.inflate(layout, (ViewGroup) null);
                }
            }
        } catch (Exception e) {
            this.mBaseView = null;
            e.printStackTrace();
        }
        return this.mBaseView;
    }

    public void hideView() {
        removeView();
    }

    protected void hindContentView() {
    }

    protected abstract String inflateLayout();

    protected void initEvent(View view) {
    }

    protected void initLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mLayoutParams = layoutParams;
        layoutParams.type = 2038;
        this.mLayoutParams.format = 1;
        this.mLayoutParams.flags = 808;
        if (this.mRtl) {
            this.mLayoutParams.gravity = BadgeDrawable.TOP_END;
        } else {
            this.mLayoutParams.gravity = BadgeDrawable.TOP_START;
        }
        this.mLayoutParams.width = -2;
        this.mLayoutParams.height = -2;
    }

    protected void initView() {
        MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
        View remoteBaseView = getRemoteBaseView();
        this.mView = remoteBaseView;
        initView(remoteBaseView);
        initEvent(this.mView);
    }

    protected void initView(View view) {
    }

    protected void removeView() {
        WindowManager windowManager;
        View view;
        if (this.isAdd && (windowManager = this.wm) != null && (view = this.mView) != null) {
            windowManager.removeView(view);
            this.isAdd = false;
        }
        if (this.mAutoHide) {
            ThreadUtil.get().removeCallbacks(this.mRunnable);
        }
    }

    public void setAutoHide(boolean z) {
        this.mAutoHide = z;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void showView() {
        addView();
    }

    public void updateView() {
        View view;
        WindowManager.LayoutParams layoutParams;
        WindowManager windowManager = this.wm;
        if (windowManager == null || (view = this.mView) == null || (layoutParams = this.mLayoutParams) == null) {
            return;
        }
        windowManager.updateViewLayout(view, layoutParams);
    }
}
