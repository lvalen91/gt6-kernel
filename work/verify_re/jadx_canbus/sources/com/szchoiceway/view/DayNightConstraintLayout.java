package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewOverlay;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightConstraintLayout extends ConstraintLayout {
    private Drawable mDayDrawable;
    boolean mInNightMode;
    private Drawable mNightDrawable;

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public DayNightConstraintLayout(Context context) {
        super(context);
        this.mDayDrawable = null;
        this.mNightDrawable = null;
        this.mInNightMode = false;
    }

    public DayNightConstraintLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDayDrawable = null;
        this.mNightDrawable = null;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightConstraintLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mDayDrawable = null;
        this.mNightDrawable = null;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightConstraintLayout);
        this.mDayDrawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mNightDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        setBackground(z ? this.mNightDrawable : this.mDayDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mInNightMode) {
            this.mInNightMode = z;
            setBackground(z ? this.mNightDrawable : this.mDayDrawable);
            invalidate();
        }
    }
}
