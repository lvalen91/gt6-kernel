package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import com.google.android.material.badge.BadgeDrawable;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.base.BaseWindow;

/* JADX INFO: loaded from: classes.dex */
public class ToolCKRightViews extends BaseWindow {
    private boolean bBackcarConnectedOld;
    private boolean mBackcarConnected;

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected String inflateLayout() {
        return "layout_ck_right_view";
    }

    public ToolCKRightViews(Context context) {
        super(context);
        this.mBackcarConnected = false;
        this.bBackcarConnectedOld = false;
        SysProviderOpt.createInstantProvider(context).getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
        if (EventApp.getOrientation() == 1) {
            this.mLayoutParams.width = -2;
            this.mLayoutParams.gravity = BadgeDrawable.TOP_END;
        } else {
            this.mLayoutParams.height = -2;
            this.mLayoutParams.gravity = BadgeDrawable.TOP_END;
        }
        this.mLayoutParams.height = -2;
        this.mLayoutParams.type = 2999;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void showView() {
        if (this.mService != null) {
            this.mBackcarConnected = this.mService.IsBackCarConneted();
        }
        if (this.bBackcarConnectedOld != this.mBackcarConnected) {
            hideView();
            if (this.mBackcarConnected) {
                this.mLayoutParams.type = 2999;
            } else {
                this.mLayoutParams.type = 2999;
            }
            this.bBackcarConnectedOld = this.mBackcarConnected;
        }
        super.showView();
    }
}
