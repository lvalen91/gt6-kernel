package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class BackCar360PageRtl extends BackCar360Page {
    public BackCar360PageRtl(Context context) {
        super(context);
    }

    public BackCar360PageRtl(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public BackCar360PageRtl(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BackCar360PageRtl(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // com.szchoiceway.canbus.jly.views.BackCar360Page, com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView(R.layout.jly_backcar_360_page_view_child_rtl);
        this.iBackCar360PagePresenter = new BackCar360PagePresenter(this, getMainHandler());
        initView(view);
        return view;
    }
}
