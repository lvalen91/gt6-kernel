package com.szchoiceway.eventcenter.backcarset_land;

import android.content.Context;
import android.view.View;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseView {
    protected Context context;
    protected SysProviderOpt mProvider;
    protected View mView;

    public abstract int getViewId();

    protected abstract void initView();

    protected abstract void updateDayLayout();

    protected abstract void updateNightLayout();

    public BaseView(Context context) {
        this.context = context;
        this.mProvider = ((EventService) context).getSysProviderOpt();
    }

    public View getView() {
        return this.mView;
    }

    public void setView(View view) {
        this.mView = view;
        initView();
        if (MultipleUtils.curUIModeNight(this.context.getResources().getConfiguration())) {
            updateNightLayout();
        } else {
            updateDayLayout();
        }
    }
}
