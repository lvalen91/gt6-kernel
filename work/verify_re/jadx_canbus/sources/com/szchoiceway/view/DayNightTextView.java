package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightTextView extends AppCompatTextView {
    private int mBackgroundDrawableDay;
    private int mBackgroundDrawableNight;
    private Context mContext;
    private int mDayColor;
    private int mDaySelectColor;
    boolean mInNightMode;
    private boolean mIsSelect;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private float mMiddleTextSize;
    private int mNightColor;
    private int mNightSelectColor;
    private float mTextSize;

    public DayNightTextView(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNightColor = -1;
        this.mDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mDaySelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mNightSelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mIsSelect = false;
        this.mTextSize = 0.0f;
        this.mMiddleTextSize = 0.0f;
        this.mInNightMode = false;
    }

    public DayNightTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNightColor = -1;
        this.mDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mDaySelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mNightSelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mIsSelect = false;
        this.mTextSize = 0.0f;
        this.mMiddleTextSize = 0.0f;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNightColor = -1;
        this.mDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mDaySelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mNightSelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mIsSelect = false;
        this.mTextSize = 0.0f;
        this.mMiddleTextSize = 0.0f;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        int i;
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightTextView);
        this.mDayColor = typedArrayObtainStyledAttributes.getColor(0, this.mDayColor);
        this.mNightColor = typedArrayObtainStyledAttributes.getColor(3, this.mNightColor);
        this.mDaySelectColor = typedArrayObtainStyledAttributes.getColor(2, this.mDaySelectColor);
        this.mNightSelectColor = typedArrayObtainStyledAttributes.getColor(5, this.mNightSelectColor);
        this.mBackgroundDrawableDay = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mBackgroundDrawableNight = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setTextColor(zCurUIModeNight ? this.mNightColor : this.mDayColor);
        float textSize = getTextSize();
        this.mTextSize = textSize;
        this.mMiddleTextSize = textSize;
        int i2 = this.mBackgroundDrawableNight;
        if (i2 != 0 && (i = this.mBackgroundDrawableDay) != 0) {
            if (!this.mInNightMode) {
                i2 = i;
            }
            setBackgroundResource(i2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        int i;
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            int i2 = this.mBackgroundDrawableNight;
            if (i2 != 0 && (i = this.mBackgroundDrawableDay) != 0) {
                if (!zCurUIModeNight) {
                    i2 = i;
                }
                setBackgroundResource(i2);
            }
            setSelect(this.mIsSelect);
        }
    }

    private void restoreDefaultsColor() {
        setTextColor(this.mInNightMode ? this.mNightColor : this.mDayColor);
    }

    public void setSelect(boolean isSelect) {
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(getContext().getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        this.mIsSelect = isSelect;
        if (isSelect) {
            setTextColor(zCurUIModeNight ? this.mNightSelectColor : this.mDaySelectColor);
        } else {
            restoreDefaultsColor();
        }
    }
}
