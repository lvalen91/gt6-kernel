package com.szchoiceway.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes2.dex */
public class SelectStateTextView extends AppCompatTextView {
    private int animDurition;
    private ValueAnimator animator;
    private int linePaintWidth;
    private Paint mBKPaint;
    private int mBkColor;
    private int mBkColorNight;
    private int mBkStyle;
    private int mColor;
    private int mColorNight;
    private int mDayColor;
    private int mDaySelectColor;
    boolean mInNightMode;
    private boolean mIsSelect;
    private Paint mLinePaint;
    private int mNightColor;
    private int mNightSelectColor;
    private Paint mPaint;
    private float mRadius;
    private boolean mSelected;
    private int mTouchDown;
    private float mX;
    private float mY;

    public SelectStateTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mX = 0.0f;
        this.mY = 0.0f;
        this.mRadius = 0.0f;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.mPaint = new Paint();
        this.mLinePaint = new Paint();
        this.mBKPaint = new Paint();
        this.mColor = SupportMenu.CATEGORY_MASK;
        this.mBkColor = -16776961;
        this.mColorNight = SupportMenu.CATEGORY_MASK;
        this.mBkColorNight = -16776961;
        this.mSelected = false;
        this.animDurition = 200;
        this.linePaintWidth = 1;
        this.mTouchDown = -1;
        this.mBkStyle = 0;
        this.mNightColor = -1;
        this.mDayColor = ViewCompat.MEASURED_STATE_MASK;
        this.mDaySelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mNightSelectColor = ViewCompat.MEASURED_STATE_MASK;
        this.mIsSelect = false;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SelectStateTextView);
        this.mColor = typedArrayObtainStyledAttributes.getColor(4, this.mColor);
        this.mBkColor = typedArrayObtainStyledAttributes.getColor(1, this.mBkColor);
        this.mColorNight = typedArrayObtainStyledAttributes.getColor(5, this.mColorNight);
        this.mBkColorNight = typedArrayObtainStyledAttributes.getColor(2, this.mBkColorNight);
        this.animDurition = typedArrayObtainStyledAttributes.getInt(0, this.animDurition);
        this.mBkStyle = typedArrayObtainStyledAttributes.getInt(3, this.mBkStyle);
        this.mDayColor = typedArrayObtainStyledAttributes.getColor(6, this.mDayColor);
        this.mNightColor = typedArrayObtainStyledAttributes.getColor(8, this.mNightColor);
        this.mDaySelectColor = typedArrayObtainStyledAttributes.getColor(7, this.mDaySelectColor);
        this.mNightSelectColor = typedArrayObtainStyledAttributes.getColor(9, this.mNightSelectColor);
        typedArrayObtainStyledAttributes.recycle();
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(getResources().getConfiguration());
        this.mInNightMode = zCurUIModeNight;
        setTextColor(zCurUIModeNight ? this.mNightColor : this.mDayColor);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setFilterBitmap(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(this.mInNightMode ? this.mColorNight : this.mColor);
        this.mBKPaint.setAntiAlias(true);
        this.mBKPaint.setFilterBitmap(true);
        this.mBKPaint.setStyle(Paint.Style.FILL);
        this.mBKPaint.setColor(this.mInNightMode ? this.mBkColorNight : this.mBkColor);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setFilterBitmap(true);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mLinePaint.setStrokeWidth(this.linePaintWidth);
        this.mLinePaint.setColor(this.mInNightMode ? this.mColorNight : this.mColor);
        this.animator.setDuration(this.animDurition);
        this.animator.setInterpolator(new AccelerateInterpolator());
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.szchoiceway.view.SelectStateTextView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                SelectStateTextView.this.mRadius = animation.getAnimatedFraction() * Math.max(SelectStateTextView.this.getHeight(), SelectStateTextView.this.getWidth());
                SelectStateTextView.this.invalidate();
            }
        });
    }

    private ColorStateList getColorStateList(int resId) {
        if (resId != 0) {
            return this.mContext.getColorStateList(resId);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mTouchDown == 0) {
            canvas.save();
            int height = getHeight();
            int width = getWidth();
            Path path = new Path();
            if (this.mBkStyle != 1) {
                int i = height / 2;
                float f = i;
                path.moveTo(f, 0.0f);
                float f2 = height;
                path.arcTo(0.0f, 0.0f, f2, f2, 270.0f, -180.0f, true);
                path.lineTo(width - i, f2);
                path.arcTo(width - height, 0.0f, width, f2, 90.0f, -180.0f, false);
                path.lineTo(f, 0.0f);
                canvas.clipPath(path);
            }
            canvas.drawColor(this.mInNightMode ? this.mBkColorNight : this.mBkColor);
            canvas.restore();
            canvas.save();
            Path path2 = new Path();
            if (this.mBkStyle == 1) {
                int i2 = this.linePaintWidth;
                path2.moveTo(i2, i2);
                int i3 = this.linePaintWidth;
                path2.lineTo(i3, height - i3);
                int i4 = this.linePaintWidth;
                path2.lineTo(width - i4, height - i4);
                int i5 = this.linePaintWidth;
                path2.lineTo(width - i5, i5);
                int i6 = this.linePaintWidth;
                path2.lineTo(i6, i6);
            } else {
                int i7 = height / 2;
                float f3 = i7;
                path2.moveTo(f3, this.linePaintWidth);
                int i8 = this.linePaintWidth;
                path2.arcTo(i8, i8, height - i8, height - i8, 270.0f, -180.0f, true);
                int i9 = this.linePaintWidth;
                path2.lineTo((width - i7) - i9, height - i9);
                int i10 = this.linePaintWidth;
                path2.arcTo((width - height) - i10, i10, width - i10, height - i10, 90.0f, -180.0f, false);
                path2.lineTo(f3, this.linePaintWidth);
            }
            this.mLinePaint.setColor(this.mInNightMode ? this.mColorNight : this.mColor);
            canvas.drawPath(path2, this.mLinePaint);
            canvas.restore();
        } else if (!this.mSelected) {
            canvas.drawColor(0);
        } else {
            canvas.save();
            int height2 = getHeight();
            int width2 = getWidth();
            Path path3 = new Path();
            this.mPaint.setColor(this.mInNightMode ? this.mColorNight : this.mColor);
            if (this.mBkStyle == 1) {
                if (this.mRadius >= Math.max(height2, width2)) {
                    canvas.drawColor(this.mInNightMode ? this.mColorNight : this.mColor);
                } else {
                    this.mPaint.setColor(this.mInNightMode ? this.mColorNight : this.mColor);
                    canvas.drawCircle(this.mX, this.mY, this.mRadius, this.mPaint);
                }
            } else {
                int i11 = height2 / 2;
                float f4 = i11;
                path3.moveTo(f4, 0.0f);
                float f5 = height2;
                path3.arcTo(0.0f, 0.0f, f5, f5, 270.0f, -180.0f, true);
                path3.lineTo(width2 - i11, f5);
                path3.arcTo(width2 - height2, 0.0f, width2, f5, 90.0f, -180.0f, false);
                path3.lineTo(f4, 0.0f);
                if (this.mRadius >= Math.max(height2, width2)) {
                    canvas.drawPath(path3, this.mPaint);
                } else {
                    canvas.clipPath(path3);
                    canvas.drawCircle(this.mX, this.mY, this.mRadius, this.mPaint);
                }
            }
            canvas.restore();
            canvas.save();
            Path path4 = new Path();
            if (this.mBkStyle == 1) {
                int i12 = this.linePaintWidth;
                path4.moveTo(i12, i12);
                int i13 = this.linePaintWidth;
                path4.lineTo(i13, height2 - i13);
                int i14 = this.linePaintWidth;
                path4.lineTo(width2 - i14, height2 - i14);
                int i15 = this.linePaintWidth;
                path4.lineTo(width2 - i15, i15);
                int i16 = this.linePaintWidth;
                path4.lineTo(i16, i16);
            } else {
                int i17 = height2 / 2;
                float f6 = i17;
                path4.moveTo(f6, this.linePaintWidth);
                int i18 = this.linePaintWidth;
                path4.arcTo(i18, i18, height2 - i18, height2 - i18, 270.0f, -180.0f, true);
                int i19 = this.linePaintWidth;
                path4.lineTo((width2 - i17) - i19, height2 - i19);
                int i20 = this.linePaintWidth;
                path4.arcTo((width2 - height2) - i20, i20, width2 - i20, height2 - i20, 90.0f, -180.0f, false);
                path4.lineTo(f6, this.linePaintWidth);
            }
            canvas.drawPath(path4, this.mLinePaint);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.mTouchDown = event.getAction();
        int action = event.getAction();
        if (action == 0) {
            this.mX = event.getX();
            this.mY = event.getY();
            invalidate();
        } else if (action == 1) {
            if (new Rect(0, 0, getWidth(), getHeight()).contains((int) event.getX(), (int) event.getY())) {
                performClick();
            }
            invalidate();
        } else if (action == 3) {
            invalidate();
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        if (this.mSelected != selected) {
            this.mTouchDown = 1;
            this.mSelected = selected;
            if (selected) {
                post(new Runnable() { // from class: com.szchoiceway.view.SelectStateTextView.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (new Rect(0, 0, SelectStateTextView.this.getWidth(), SelectStateTextView.this.getHeight()).contains((int) SelectStateTextView.this.mX, (int) SelectStateTextView.this.mY)) {
                            if (SelectStateTextView.this.animator.isRunning()) {
                                SelectStateTextView.this.animator.cancel();
                            }
                            SelectStateTextView.this.animator.start();
                        }
                    }
                });
            } else {
                postInvalidate();
            }
            setSelect(this.mSelected);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            postInvalidate();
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
