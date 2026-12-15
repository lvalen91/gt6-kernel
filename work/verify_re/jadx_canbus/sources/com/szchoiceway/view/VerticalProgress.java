package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalProgress extends View {
    private int mBorderColorResId;
    private boolean mBorderEnable;
    private int mBorderWidth;
    private int mEndResId;
    private boolean mGradientEnable;
    private int mHeight;
    private Paint mPaint;
    private int mProgress;
    private int mProgressBgColorId;
    private int mRadius;
    private RectF mRectF;
    private int mStartResId;
    private int mWidth;
    private int max;

    public VerticalProgress(Context context) {
        super(context);
        this.mProgress = 10;
        this.max = 100;
        init(context, null);
    }

    public VerticalProgress(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mProgress = 10;
        this.max = 100;
        init(context, attrs);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mWidth = getMeasuredWidth() - 1;
        this.mHeight = getMeasuredHeight() - 1;
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes;
        if (attrs != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.verticalProgress);
            this.mRadius = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.mBorderEnable = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.mGradientEnable = typedArrayObtainStyledAttributes.getBoolean(4, true);
            this.mStartResId = typedArrayObtainStyledAttributes.getResourceId(7, R.color.colorPrimary);
            this.mProgressBgColorId = typedArrayObtainStyledAttributes.getResourceId(6, R.color.white);
            this.mEndResId = typedArrayObtainStyledAttributes.getResourceId(3, R.color.color_4EA6FD);
            this.mBorderColorResId = typedArrayObtainStyledAttributes.getResourceId(0, R.color.color_4EA6FD);
            this.mBorderWidth = typedArrayObtainStyledAttributes.getResourceId(2, 10);
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mRectF = new RectF();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mRadius == 0) {
            this.mRadius = this.mWidth / 2;
        }
        if (this.mBorderEnable) {
            this.mRectF.set(0.0f, 0.0f, this.mWidth, this.mHeight);
            this.mPaint.setColor(getResources().getColor(this.mBorderColorResId));
            RectF rectF = this.mRectF;
            int i = this.mRadius;
            canvas.drawRoundRect(rectF, i, i, this.mPaint);
            this.mPaint.setColor(getResources().getColor(this.mProgressBgColorId));
            RectF rectF2 = this.mRectF;
            int i2 = this.mBorderWidth;
            rectF2.set(i2, i2, this.mWidth - i2, this.mHeight - i2);
            RectF rectF3 = this.mRectF;
            int i3 = this.mRadius;
            canvas.drawRoundRect(rectF3, i3, i3, this.mPaint);
        }
        int i4 = this.mProgress;
        if (i4 == 0) {
            return;
        }
        float f = i4 / this.max;
        RectF rectF4 = this.mRectF;
        int i5 = this.mHeight;
        rectF4.set(8.0f, (i5 - ((i4 / 100.0f) * i5)) + 10.0f, this.mWidth - 8, i5 - 8);
        if (this.mGradientEnable) {
            this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, this.mWidth * f, this.mHeight, getResources().getColor(this.mStartResId), getResources().getColor(this.mEndResId), Shader.TileMode.CLAMP));
        }
        RectF rectF5 = this.mRectF;
        int i6 = this.mRadius;
        canvas.drawRoundRect(rectF5, i6, i6, this.mPaint);
        this.mPaint.setShader(null);
    }

    public void setProgress(int currentCount) {
        int i = this.max;
        if (currentCount > i) {
            currentCount = i;
        }
        this.mProgress = currentCount;
        postInvalidate();
    }
}
