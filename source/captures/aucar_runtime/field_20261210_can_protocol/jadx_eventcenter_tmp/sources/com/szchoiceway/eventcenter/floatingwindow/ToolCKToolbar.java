package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.base.BaseWindow;

/* JADX INFO: loaded from: classes.dex */
public class ToolCKToolbar extends BaseWindow {
    private boolean bBackcarConnectedOld;
    private boolean isShow;
    private boolean mBackcarConnected;

    public ToolCKToolbar(Context context) {
        super(context);
        this.mBackcarConnected = false;
        this.bBackcarConnectedOld = false;
        this.isShow = true;
        if (EventApp.getOrientation() == 1) {
            this.mLayoutParams.width = -2;
            this.mLayoutParams.gravity = 48;
        } else {
            this.mLayoutParams.height = -2;
            this.mLayoutParams.gravity = 48;
        }
        this.mLayoutParams.width = -1;
        this.mLayoutParams.windowAnimations = R.style.sec_top;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void hideView() {
        super.hideView();
        this.isShow = false;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected String inflateLayout() {
        return "layout_tool_bar_cklandrover_zxw";
    }

    public boolean isShow() {
        return this.isShow;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void showView() {
        this.isShow = true;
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
}
