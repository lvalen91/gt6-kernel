package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightImageView extends AppCompatImageView {
    private Drawable mImgDrawable;
    private int mImgDrawableColorDay;
    private int mImgDrawableColorNight;
    private int mImgDrawableColorSelectedDay;
    private int mImgDrawableColorSelectedNight;
    private int mImgDrawableSelectColorDay;
    private int mImgDrawableSelectColorNight;
    boolean mInNightMode;

    public DayNightImageView(Context context) {
        this(context, null);
    }

    public DayNightImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mImgDrawableColorDay = ViewCompat.MEASURED_STATE_MASK;
        this.mImgDrawableColorNight = -16776961;
        this.mImgDrawableColorSelectedDay = -1;
        this.mImgDrawableColorSelectedNight = -1;
        this.mImgDrawableSelectColorDay = ViewCompat.MEASURED_STATE_MASK;
        this.mImgDrawableSelectColorNight = -16776961;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mImgDrawableColorDay = ViewCompat.MEASURED_STATE_MASK;
        this.mImgDrawableColorNight = -16776961;
        this.mImgDrawableColorSelectedDay = -1;
        this.mImgDrawableColorSelectedNight = -1;
        this.mImgDrawableSelectColorDay = ViewCompat.MEASURED_STATE_MASK;
        this.mImgDrawableSelectColorNight = -16776961;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightImageView);
        this.mImgDrawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mImgDrawableColorDay = typedArrayObtainStyledAttributes.getColor(1, this.mImgDrawableColorDay);
        this.mImgDrawableColorNight = typedArrayObtainStyledAttributes.getColor(2, this.mImgDrawableColorNight);
        this.mImgDrawableColorSelectedDay = typedArrayObtainStyledAttributes.getColor(3, this.mImgDrawableColorSelectedDay);
        this.mImgDrawableColorSelectedNight = typedArrayObtainStyledAttributes.getColor(4, this.mImgDrawableColorSelectedNight);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setDrawableColor(zCurUIModeNight ? this.mImgDrawableColorNight : this.mImgDrawableColorDay);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void onBtnSelect(boolean bSelect) {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bSelect) {
            setDrawableColor(z ? this.mImgDrawableColorSelectedNight : this.mImgDrawableColorSelectedDay);
        } else {
            setDrawableColor(z ? this.mImgDrawableColorNight : this.mImgDrawableColorDay);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setDrawableColor(zCurUIModeNight ? this.mImgDrawableColorNight : this.mImgDrawableColorDay);
        }
    }

    public void setLevel(int level) {
        this.mImgDrawable.setLevel(level);
        resetDrawable();
    }

    private void setDrawableColor(int pressedColor) {
        Drawable drawableMutate = DrawableCompat.wrap(this.mImgDrawable).mutate();
        drawableMutate.setTint(pressedColor);
        this.mImgDrawable = drawableMutate;
        resetDrawable();
    }

    private void resetDrawable() {
        setBackground(this.mImgDrawable);
    }
}
