package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightImageDrawable extends AppCompatImageButton {
    private Context mContext;
    boolean mInNightMode;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private Drawable mNormalDayDrawable;
    private Drawable mNormalNightDrawable;
    private Drawable mPressDayDrawable;
    private Drawable mPressNightDrawable;
    private Drawable mSelectDayDrawable;
    private Drawable mSelectNightDrawable;
    private int mTouchDown;
    private View.OnClickListener onClickListener;

    public DayNightImageDrawable(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
    }

    public DayNightImageDrawable(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightImageDrawable(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightImageDrawable);
        this.mNormalDayDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mNormalNightDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        this.mSelectDayDrawable = typedArrayObtainStyledAttributes.getDrawable(7);
        this.mSelectNightDrawable = typedArrayObtainStyledAttributes.getDrawable(9);
        this.mPressDayDrawable = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mPressNightDrawable = typedArrayObtainStyledAttributes.getDrawable(5);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mMeasureWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.mMeasureHeight = size;
        setMeasuredDimension(this.mMeasureWidth, size);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        }
    }

    public void onBtnSelect(boolean bSelect) {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bSelect) {
            setImageDrawable(z ? this.mSelectNightDrawable : this.mSelectDayDrawable);
        } else {
            setImageDrawable(z ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        }
    }

    public void setDayNormalResource(int resId) {
        this.mNormalDayDrawable = getResources().getDrawable(resId);
    }

    public void setNightNormalResource(int resId) {
        this.mNormalNightDrawable = getResources().getDrawable(resId);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        this.mTouchDown = event.getAction();
        int action = event.getAction();
        if (action == 0) {
            onBtnPress(true);
        } else if (action == 1 || action == 3) {
            onBtnPress(false);
            View.OnClickListener onClickListener = this.onClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            }
        }
        return super.dispatchTouchEvent(event);
    }

    private void onBtnPress(boolean pressed) {
        if (this.mPressNightDrawable == null || this.mPressDayDrawable == null) {
            return;
        }
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (pressed) {
            setImageDrawable(z ? this.mPressNightDrawable : this.mPressDayDrawable);
        } else {
            setImageDrawable(z ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
}
