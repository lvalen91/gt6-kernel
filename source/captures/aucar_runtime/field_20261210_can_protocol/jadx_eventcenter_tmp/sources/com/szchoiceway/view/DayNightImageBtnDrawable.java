package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class DayNightImageBtnDrawable extends AppCompatImageButton implements View.OnTouchListener {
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

    public DayNightImageBtnDrawable(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
    }

    public DayNightImageBtnDrawable(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attributeSet);
    }

    public DayNightImageBtnDrawable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mTouchDown = -1;
        this.mInNightMode = false;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DayNightImageBtnDrawable);
        this.mNormalDayDrawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mNormalNightDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mSelectDayDrawable = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mSelectNightDrawable = typedArrayObtainStyledAttributes.getDrawable(5);
        this.mPressDayDrawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.mPressNightDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Log.e("onTouch", "============");
            onBtnPress(true);
        } else if (action == 1 || action == 3) {
            Log.e("onTouch", "++++++++++++++");
            onBtnPress(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onBtnPress(boolean z) {
        if (this.mPressNightDrawable == null || this.mPressDayDrawable == null) {
            return;
        }
        boolean z2 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z2;
        if (z) {
            setImageDrawable(z2 ? this.mPressNightDrawable : this.mPressDayDrawable);
        } else {
            setImageDrawable(z2 ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        }
    }

    public void onBtnSelect(boolean z) {
        boolean z2 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z2;
        if (z) {
            setImageDrawable(z2 ? this.mSelectNightDrawable : this.mSelectDayDrawable);
        } else {
            setImageDrawable(z2 ? this.mNormalNightDrawable : this.mNormalDayDrawable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(configuration);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            setImageDrawable(zCurUIModeNight ? this.mNormalNightDrawable : this.mNormalDayDrawable);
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
            Log.e("onTouch", "============");
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        Log.e("onTouch", "++++++++++++++");
        return false;
    }
}
