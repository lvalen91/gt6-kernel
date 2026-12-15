package com.szchoiceway.eventcenter.floatingwindow;

import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;

/* JADX INFO: loaded from: classes.dex */
public class ToolTipsWnd {
    private static final String TAG = "ToolTipsWnd";
    private EventService mContext;
    protected WindowManager.LayoutParams mLayoutParams;
    public View mView;
    protected int screenHeight;
    protected int screenWidth;
    protected WindowManager wm;
    protected boolean isAdd = false;
    private TextView mTvTips = null;

    public ToolTipsWnd(EventService eventService) {
        this.mContext = eventService;
        initContext();
        initLayoutParams();
        removeView();
        addView();
    }

    public void initContext() {
        this.wm = (WindowManager) this.mContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = this.wm;
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        this.screenWidth = displayMetrics.widthPixels;
        this.screenHeight = displayMetrics.heightPixels;
        Log.i(TAG, "initContext: screenWidth = " + this.screenWidth + ", screenHeight = " + this.screenHeight);
    }

    protected void initLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mLayoutParams = layoutParams;
        layoutParams.type = 2038;
        this.mLayoutParams.format = 1;
        this.mLayoutParams.flags = 808;
        this.mLayoutParams.gravity = 17;
        this.mLayoutParams.x = 0;
        this.mLayoutParams.y = 0;
        this.mLayoutParams.width = 400;
        this.mLayoutParams.height = 200;
        View viewInflate = View.inflate(this.mContext, R.layout.floating_tool_tips_view, null);
        this.mView = viewInflate;
        this.mTvTips = (TextView) viewInflate.findViewById(R.id.TvTips);
        setToolTipsText(this.mContext.getString(R.string.lbl_loading));
    }

    public void setToolTipsText(String str) {
        TextView textView = this.mTvTips;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void addView() {
        if (this.isAdd || this.wm == null || this.mView == null || this.mLayoutParams == null) {
            return;
        }
        Log.e(TAG, "addView isAdd = " + this.isAdd);
        this.wm.addView(this.mView, this.mLayoutParams);
        this.isAdd = true;
    }

    public void removeView() {
        WindowManager windowManager;
        View view;
        if (!this.isAdd || (windowManager = this.wm) == null || (view = this.mView) == null) {
            return;
        }
        windowManager.removeView(view);
        this.isAdd = false;
    }
}
