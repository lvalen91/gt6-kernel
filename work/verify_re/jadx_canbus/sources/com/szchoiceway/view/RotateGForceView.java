package com.szchoiceway.view;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class RotateGForceView extends View {
    private static final String TAG = "RotateGForceView";
    private boolean bIsUser;
    int backgroundDrawable;
    private BitmapDrawable mBitmapDrawable;
    private OnChangeListener mListener;
    private Paint mPaint;
    private Bitmap mScaleCurrBmp;
    private float mScaleDegree;
    float mScaleDegreeOld;
    private Bitmap mScaleNormalBmp;
    private Bitmap mScaleRotateBmp;
    int pointerDrawable;
    private int xCenter;
    private int yCenter;

    public interface OnChangeListener {
        void onSelectChange(float angle, int idres, boolean bIsUser);
    }

    public RotateGForceView(Context context) {
        this(context, null);
    }

    public RotateGForceView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RotateGForceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.xCenter = 0;
        this.yCenter = 0;
        this.mScaleRotateBmp = null;
        this.mScaleNormalBmp = null;
        this.mScaleCurrBmp = null;
        this.mScaleDegree = 0.0f;
        this.bIsUser = false;
        this.mScaleDegreeOld = 0.0f;
        this.mListener = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RotateGForceView);
        this.backgroundDrawable = typedArrayObtainStyledAttributes.getResourceId(0, this.backgroundDrawable);
        this.pointerDrawable = typedArrayObtainStyledAttributes.getResourceId(1, this.pointerDrawable);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    protected void init() {
        this.mScaleRotateBmp = BitmapFactory.decodeResource(getResources(), this.pointerDrawable);
        this.mScaleNormalBmp = BitmapFactory.decodeResource(getResources(), this.backgroundDrawable);
        Log.i(TAG, "onSizeChanged: getWidth1() = " + this.mScaleNormalBmp.getWidth());
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(h, w, oldh, oldw);
        Log.i(TAG, "onSizeChanged: getWidth() = " + getWidth());
        this.xCenter = getWidth() / 2;
        this.yCenter = getHeight() / 2;
    }

    @Override // android.view.View
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(heightMeasureSpec, widthMeasureSpec);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        this.xCenter = getWidth() / 2;
        this.yCenter = getHeight() / 2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.drawBitmap(this.mScaleNormalBmp, 0.0f, 0.0f, this.mPaint);
        Bitmap bitmap = this.mScaleRotateBmp;
        canvas.drawBitmap(bitmap, this.xCenter - (bitmap.getWidth() / 2), (this.yCenter - (this.mScaleRotateBmp.getHeight() / 2)) + this.mScaleDegree, this.mPaint);
        this.mScaleDegreeOld = this.mScaleDegree;
    }

    public void setScaleValue(float scaleVale) {
        if ((scaleVale + "").equals("NaN")) {
            scaleVale = 0.0f;
        }
        Log.i(TAG, "setScaleValue: scaleVale = " + scaleVale);
        this.mScaleDegree = scaleVale;
        setAnimation();
    }

    public void setAnimation() {
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("Y", this.mScaleDegreeOld, this.mScaleDegree));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.szchoiceway.view.-$$Lambda$RotateGForceView$l7Ow1p58dG6HuNOE6O_jPr0CMxU
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$setAnimation$0$RotateGForceView(valueAnimator);
            }
        });
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(800L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public /* synthetic */ void lambda$setAnimation$0$RotateGForceView(ValueAnimator animation) {
        this.mScaleDegree = ((Float) animation.getAnimatedValue("Y")).floatValue();
        invalidate();
    }

    public void setChangeListener(OnChangeListener listener) {
        this.mListener = listener;
    }
}
