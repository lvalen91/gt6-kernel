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
public class DayNightImageBtnDrawable extends AppCompatImageButton implements View.OnTouchListener {
    private Context mContext;
    boolean mInNightMode;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private Drawable mNormalDayBackDrawable;
    private Drawable mNormalDayDrawable;
    private Drawable mNormalNightBackDrawable;
    private Drawable mNormalNightDrawable;
    private Drawable mPressDayDrawable;
    private Drawable mPressNightDrawable;
    private Drawable mSelectDayBackDrawable;
    private Drawable mSelectDayDrawable;
    private Drawable mSelectNightBackDrawable;
    private Drawable mSelectNightDrawable;
    private int mTouchDown;

    public DayNightImageBtnDrawable(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
    }

    public DayNightImageBtnDrawable(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightImageBtnDrawable(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        Drawable drawable;
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightImageBtnDrawable);
        this.mNormalDayDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mNormalNightDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        this.mSelectDayDrawable = typedArrayObtainStyledAttributes.getDrawable(7);
        this.mSelectNightDrawable = typedArrayObtainStyledAttributes.getDrawable(9);
        this.mNormalDayBackDrawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mNormalNightBackDrawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.mSelectDayBackDrawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.mSelectNightBackDrawable = typedArrayObtainStyledAttributes.getDrawable(8);
        this.mPressDayDrawable = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mPressNightDrawable = typedArrayObtainStyledAttributes.getDrawable(5);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        Drawable drawable2 = this.mNormalNightBackDrawable;
        if (drawable2 != null && (drawable = this.mNormalDayBackDrawable) != null) {
            if (!this.mInNightMode) {
                drawable2 = drawable;
            }
            setBackgroundDrawable(drawable2);
        }
        if (this.mPressDayDrawable != null && this.mPressNightDrawable != null) {
            setOnTouchListener(this);
        }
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
        Drawable drawable;
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
            Drawable drawable2 = this.mNormalNightBackDrawable;
            if (drawable2 == null || (drawable = this.mNormalDayBackDrawable) == null) {
                return;
            }
            if (!this.mInNightMode) {
                drawable2 = drawable;
            }
            setBackgroundDrawable(drawable2);
        }
    }

    public void onBtnSelect(boolean bSelect) {
        Drawable drawable;
        Drawable drawable2;
        setSelected(bSelect);
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        if (bSelect) {
            setImageDrawable(z ? this.mSelectNightDrawable : this.mSelectDayDrawable);
            Drawable drawable3 = this.mSelectNightBackDrawable;
            if (drawable3 == null || (drawable2 = this.mSelectDayBackDrawable) == null) {
                return;
            }
            if (!this.mInNightMode) {
                drawable3 = drawable2;
            }
            setBackgroundDrawable(drawable3);
            return;
        }
        setImageDrawable(z ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        Drawable drawable4 = this.mNormalNightBackDrawable;
        if (drawable4 == null || (drawable = this.mNormalDayBackDrawable) == null) {
            return;
        }
        if (!this.mInNightMode) {
            drawable4 = drawable;
        }
        setBackgroundDrawable(drawable4);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        this.mTouchDown = event.getAction();
        int action = event.getAction();
        if (action == 0) {
            onBtnPress(true);
        } else if (action == 1 || action == 3) {
            onBtnPress(false);
        }
        return false;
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
}
