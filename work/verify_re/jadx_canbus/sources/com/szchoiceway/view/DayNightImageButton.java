package com.szchoiceway.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightImageButton extends AppCompatImageButton implements View.OnTouchListener {
    private Context mContext;
    boolean mInNightMode;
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
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
    }

    public DayNightImageButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightImageButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mNormalNightColor = -1;
        this.mNormalDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightImageButton);
        this.mNormalDayColor = typedArrayObtainStyledAttributes.getColor(0, this.mNormalDayColor);
        this.mNormalNightColor = typedArrayObtainStyledAttributes.getColor(1, this.mNormalNightColor);
        this.mSelectDayColor = typedArrayObtainStyledAttributes.getColor(5, 0);
        this.mSelectNightColor = typedArrayObtainStyledAttributes.getColor(7, 0);
        this.mPressedDayColor = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.mPressedNightColor = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.mSelectDayBackground = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mSelectNightBackground = typedArrayObtainStyledAttributes.getDrawable(6);
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        setImageTintList(ColorStateList.valueOf(z ? this.mNormalNightColor : this.mNormalDayColor));
        if (this.mPressedDayColor != 0 && this.mPressedNightColor != 0) {
            setOnTouchListener(this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mInNightMode) {
            this.mInNightMode = z;
            setImageTintList(ColorStateList.valueOf(z ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    public void onBtnSelect(boolean bSelect) {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bSelect) {
            setImageTintList(ColorStateList.valueOf(z ? this.mSelectNightColor : this.mSelectDayColor));
        } else {
            setImageTintList(ColorStateList.valueOf(z ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    public void onBtnSelectBackground(boolean bSelect) {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bSelect) {
            setBackgroundDrawable(z ? this.mSelectNightBackground : this.mSelectDayBackground);
        } else {
            setBackgroundDrawable(null);
        }
    }

    public void onBtnPressed(boolean bPressed) {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bPressed) {
            setImageTintList(ColorStateList.valueOf(z ? this.mPressedNightColor : this.mPressedDayColor));
        } else {
            setImageTintList(ColorStateList.valueOf(z ? this.mNormalNightColor : this.mNormalDayColor));
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        this.mTouchDown = event.getAction();
        int action = event.getAction();
        if (action == 0) {
            onBtnPressed(true);
        } else if (action == 1) {
            onBtnPressed(false);
        }
        return false;
    }
}
