package com.szchoiceway.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class DayNightImageButton extends AppCompatImageButton implements View.OnTouchListener {
    private Context mContext;
    boolean mInNightMode;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private int mNormalDayColor;
    private int mNormalNightColor;
    private int mPressedDayColor;
    private int mPressedNightColor;
    private Drawable mSelectDayBackground;
    private int mSelectDayColor;
    private Drawable mSelectNightBackground;
    private int mSelectNightColor;
    private int mTouchDown;

    public DayNightImageButton(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
    }

    public DayNightImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attributeSet);
    }

    public DayNightImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DayNightImageButton);
        this.mNormalDayColor = typedArrayObtainStyledAttributes.getColor(0, this.mNormalDayColor);
        this.mNormalNightColor = typedArrayObtainStyledAttributes.getColor(1, this.mNormalNightColor);
        this.mSelectDayColor = typedArrayObtainStyledAttributes.getColor(5, 0);
        this.mSelectNightColor = typedArrayObtainStyledAttributes.getColor(7, 0);
        this.mPressedDayColor = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.mPressedNightColor = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.mSelectDayBackground = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mSelectNightBackground = typedArrayObtainStyledAttributes.getDrawable(6);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setImageTintList(ColorStateList.valueOf(zCurUIModeNight ? this.mNormalNightColor : this.mNormalDayColor));
        if (this.mPressedDayColor != 0 && this.mPressedNightColor != 0) {
            Log.i("DayNightImageButton", "mPressedDayColor: " + this.mPressedDayColor);
            Log.i("DayNightImageButton", "mPressedNightColor: " + this.mPressedNightColor);
            setOnTouchListener(this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void onBtnPressed(boolean z) {
        this.mInNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i("DayNightImageButton", "onBtnPressed bPressed: " + z);
        if (z) {
            setImageTintList(ColorStateList.valueOf(this.mInNightMode ? this.mPressedNightColor : this.mPressedDayColor));
        } else {
            setImageTintList(ColorStateList.valueOf(this.mInNightMode ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    public void onBtnSelect(boolean z) {
        boolean z2 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z2;
        if (z) {
            setImageTintList(ColorStateList.valueOf(z2 ? this.mSelectNightColor : this.mSelectDayColor));
        } else {
            setImageTintList(ColorStateList.valueOf(z2 ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    public void onBtnSelectBackground(boolean z) {
        boolean z2 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z2;
        if (z) {
            setBackgroundDrawable(z2 ? this.mSelectNightBackground : this.mSelectDayBackground);
        } else {
            setBackgroundDrawable(null);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(configuration);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setImageTintList(ColorStateList.valueOf(zCurUIModeNight ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mMeasureWidth = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.mMeasureHeight = size;
        setMeasuredDimension(this.mMeasureWidth, size);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.mTouchDown = motionEvent.getAction();
        int action = motionEvent.getAction();
        if (action == 0) {
            onBtnPressed(true);
        } else if (action == 1 || action == 3) {
            onBtnPressed(false);
        }
        return false;
    }
}
