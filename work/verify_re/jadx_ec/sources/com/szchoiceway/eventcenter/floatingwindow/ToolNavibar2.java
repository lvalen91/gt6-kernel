package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.base.BaseWindow;

/* JADX INFO: loaded from: classes.dex */
public class ToolNavibar2 extends BaseWindow {
    private static final String TAG = "ToolNavibar";
    private boolean bBackcarConnectedOld;
    private boolean mBackcarConnected;
    private View mToolNavibar;

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected String inflateLayout() {
        return "layout_tool_navi_bar_zxw2";
    }

    public ToolNavibar2(Context context) {
        super(context);
        this.mBackcarConnected = false;
        this.bBackcarConnectedOld = false;
        if (EventApp.getOrientation() == 1) {
            this.mLayoutParams.width = -2;
            this.mLayoutParams.gravity = 8388627;
        } else {
            this.mLayoutParams.height = -1;
            this.mLayoutParams.gravity = 8388627;
        }
        this.mLayoutParams.windowAnimations = R.style.sec_right;
        Log.i(TAG, "*****ToolNavibar******");
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected void initView(View view) {
        super.initView(view);
        this.mToolNavibar = view;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void showView() {
        if (this.mService != null) {
            this.mBackcarConnected = this.mService.IsBackCarConneted();
        }
        if (this.bBackcarConnectedOld != this.mBackcarConnected) {
            hideView();
            if (this.mBackcarConnected) {
                this.mLayoutParams.type = 2021;
            } else {
                this.mLayoutParams.type = 2038;
            }
            this.bBackcarConnectedOld = this.mBackcarConnected;
        }
        super.showView();
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void hideView() {
        Log.i(TAG, "hideView: mToolNavibar = " + this.mToolNavibar);
        super.hideView();
    }

    public void cancleTouch() {
        if (this.mLayoutParams != null) {
            this.mLayoutParams.flags |= 16;
        }
    }
}
