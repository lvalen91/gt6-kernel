package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.base.BaseWindow;

/* JADX INFO: loaded from: classes.dex */
public class ToolCKToolbar2 extends BaseWindow {
    private boolean bBackcarConnectedOld;
    private boolean mBackcarConnected;

    public ToolCKToolbar2(Context context) {
        super(context);
        this.mBackcarConnected = false;
        this.bBackcarConnectedOld = false;
        if (EventApp.getOrientation() == 1) {
            this.mLayoutParams.gravity = 80;
        } else {
            this.mLayoutParams.gravity = 80;
        }
        this.mLayoutParams.height = 40;
        this.mLayoutParams.width = 1300;
        this.mLayoutParams.windowAnimations = R.style.sec_bottom;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected String inflateLayout() {
        return "layout_tool_bar_cklandrover_zxw2";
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
}
