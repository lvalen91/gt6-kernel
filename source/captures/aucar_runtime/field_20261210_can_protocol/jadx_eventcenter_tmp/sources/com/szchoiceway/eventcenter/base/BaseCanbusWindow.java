package com.szchoiceway.eventcenter.base;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseCanbusWindow extends BaseWindow {
    protected BaseCanbusWindow(Context context) {
        super(context);
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected View getRemoteBaseView() {
        Object systemService;
        XmlResourceParser layout;
        try {
            this.remouteContext = this.mContext.createPackageContext(EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME, 3);
            if (this.remouteContext != null && (systemService = this.remouteContext.getSystemService("layout_inflater")) != null) {
                LayoutInflater layoutInflater = (LayoutInflater) systemService;
                Resources resources = this.remouteContext.getResources();
                int identifier = resources.getIdentifier(inflateLayout(), "layout", EventUtils.CRUZE_OLD_CONSOLE_PACKAGE_NAME);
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
}
