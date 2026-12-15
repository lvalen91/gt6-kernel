package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseView extends RelativeLayout {
    public static String TAG = "BaseView";
    private Handler mMainHandler;

    protected abstract View onViewCreated();

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public BaseView(Context context) {
        this(context, null, 0, 0);
    }

    public BaseView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public BaseView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public BaseView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    public Handler getMainHandler() {
        return this.mMainHandler;
    }

    protected void init() {
        Log.e(TAG, "===initinit========");
        if (this.mMainHandler == null) {
            this.mMainHandler = new Handler();
        }
        removeAllViews();
        addView(onViewCreated());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Log.e(TAG, "====onDetachedFromWindow========");
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.e(TAG, "====onAttachedToWindow========");
        super.onAttachedToWindow();
    }

    protected View getView(int resLayoutID) {
        View viewInflate = View.inflate(this.mContext, resLayoutID, null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return viewInflate;
    }
}
