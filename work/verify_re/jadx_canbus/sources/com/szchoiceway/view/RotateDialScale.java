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
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class RotateDialScale extends View {
    private static final String TAG = "RotateDialScale";
    private boolean bIsUser;
    int backgroundDrawable;
    private BitmapDrawable mBitmapDrawable;
    protected float mCurFocusDegree;
    private OnChangeListener mListener;
    private Paint mPaint;
    private Bitmap mScaleCurrBmp;
    private float mScaleDegree;
    float mScaleDegreeOld;
    private Bitmap mScaleNormalBmp;
    private Bitmap mScaleRotateBmp;
    private float mScaleStartDegree;
    private Bitmap mTargetBitmap;
    private Canvas mTargetCanvas;
    private Paint mTargetPaint;
    int processCurDrawable;
    private int processNormalDrawable;
    private RectF rectF;
    private float setScale;
    private float startAngle;
    private int xCenter;
    private int yCenter;

    public interface OnChangeListener {
        void onSelectChange(float angle, int idres, boolean bIsUser);
    }

    public RotateDialScale(Context context) {
        this(context, null);
    }

    public RotateDialScale(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public RotateDialScale(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.xCenter = 0;
        this.yCenter = 0;
        this.mScaleRotateBmp = null;
        this.mScaleNormalBmp = null;
        this.mScaleCurrBmp = null;
        this.mCurFocusDegree = 495.0f;
        this.mScaleStartDegree = 130.0f;
        this.mScaleDegree = 260.0f;
        this.bIsUser = false;
        this.processNormalDrawable = R.drawable.gtr_biaopan_coolant_temp;
        this.mScaleDegreeOld = 0.0f;
        this.setScale = 0.0f;
        this.startAngle = 0.0f;
        this.mListener = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RotateDialScale);
        this.backgroundDrawable = typedArrayObtainStyledAttributes.getResourceId(0, this.backgroundDrawable);
        this.processNormalDrawable = typedArrayObtainStyledAttributes.getResourceId(3, this.processNormalDrawable);
        this.processCurDrawable = typedArrayObtainStyledAttributes.getResourceId(2, this.processCurDrawable);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    protected void init() {
        this.mBitmapDrawable = new BitmapDrawable(this.mScaleRotateBmp);
        this.mScaleNormalBmp = BitmapFactory.decodeResource(getResources(), this.processNormalDrawable);
        this.mScaleCurrBmp = BitmapFactory.decodeResource(getResources(), this.processCurDrawable);
        this.mTargetPaint = new Paint(1);
        this.mPaint = new Paint(1);
        this.mTargetPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.mTargetBitmap = Bitmap.createBitmap(this.mScaleCurrBmp.getWidth(), this.mScaleCurrBmp.getHeight(), Bitmap.Config.ARGB_8888);
        this.mTargetCanvas = new Canvas(this.mTargetBitmap);
        this.rectF = new RectF(0.0f, 0.0f, this.mScaleCurrBmp.getWidth(), this.mScaleCurrBmp.getHeight());
        Log.i(TAG, "onSizeChanged: getWidth1() = " + this.mScaleCurrBmp.getWidth());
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
        canvas.drawBitmap(this.mScaleNormalBmp, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        canvas.rotate(this.mCurFocusDegree, this.xCenter, this.yCenter);
        this.mBitmapDrawable.setBounds(0, 0, getWidth(), getHeight());
        this.mBitmapDrawable.draw(canvas);
        canvas.restore();
        float f = this.mScaleDegree;
        if (f > 0.0f && f <= this.setScale) {
            this.mTargetCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            this.mTargetCanvas.drawArc(this.rectF, this.startAngle, this.mScaleDegree, true, this.mPaint);
            this.mTargetCanvas.drawBitmap(this.mScaleCurrBmp, 0.0f, 0.0f, this.mTargetPaint);
            canvas.drawBitmap(this.mTargetBitmap, 0.0f, 0.0f, this.mPaint);
        }
        this.mScaleDegreeOld = this.mScaleDegree;
    }

    private void attemptClaimDrag() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public void setMaxSpeed(int maxScale) {
        float f = maxScale;
        this.mScaleDegree = f;
        this.setScale = f;
        this.mScaleStartDegree = f / 2.0f;
        if (f == 240.0f) {
            this.startAngle = 150.0f;
            return;
        }
        if (f == 180.0f) {
            this.startAngle = 180.0f;
            return;
        }
        if (f == 250.0f) {
            this.startAngle = 145.0f;
        } else if (f == 244.0f) {
            this.startAngle = 148.0f;
        } else if (f == 230.0f) {
            this.startAngle = 155.0f;
        }
    }

    public void setScaleValue(float scaleVale) {
        if ((scaleVale + "").equals("NaN")) {
            scaleVale = 0.0f;
        }
        Log.i(TAG, "setScaleValue: scaleVale = " + scaleVale);
        if (scaleVale < 0.0f) {
            this.mScaleDegree = 0.0f;
        } else {
            float f = this.setScale;
            if (scaleVale > f) {
                this.mScaleDegree = f;
            } else {
                this.mScaleDegree = scaleVale;
            }
        }
        float f2 = this.mScaleDegree;
        float f3 = this.mScaleStartDegree;
        if (f2 < f3) {
            this.mCurFocusDegree = (360.0f - f3) + f2;
        } else {
            this.mCurFocusDegree = f2 - f3;
        }
        setAnimation();
    }

    public void setAnimation() {
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("rotation", this.mScaleDegreeOld, this.mScaleDegree));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.szchoiceway.view.-$$Lambda$RotateDialScale$hYIP13lX8mDlwEIaKBa3S4uPy5Q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$setAnimation$0$RotateDialScale(valueAnimator);
            }
        });
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(800L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public /* synthetic */ void lambda$setAnimation$0$RotateDialScale(ValueAnimator animation) {
        this.mScaleDegree = ((Float) animation.getAnimatedValue("rotation")).floatValue();
        invalidate();
    }

    public void setProcessNormalDrawable(int processNormalDrawable) {
        this.processNormalDrawable = processNormalDrawable;
        this.mScaleNormalBmp = BitmapFactory.decodeResource(getResources(), processNormalDrawable);
        invalidate();
    }

    public void setChangeListener(OnChangeListener listener) {
        this.mListener = listener;
    }
}
