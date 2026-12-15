package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class DayNightView extends View {
    private Drawable mDayDrawable;
    boolean mInNightMode;
    private Drawable mNightDrawable;

    public DayNightView(Context context) {
        this(context, null);
    }

    public DayNightView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DayNightView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDayDrawable = null;
        this.mNightDrawable = null;
        this.mInNightMode = false;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DayNightView);
        this.mDayDrawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mNightDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mInNightMode = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        typedArrayObtainStyledAttributes.recycle();
        setBackground(this.mInNightMode ? this.mNightDrawable : this.mDayDrawable);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(configuration);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setBackground(zCurUIModeNight ? this.mNightDrawable : this.mDayDrawable);
        }
    }

    public void setBackground(int i, int i2) {
        if (this.mInNightMode) {
            i = i2;
        }
        setBackgroundResource(i);
    }
}
