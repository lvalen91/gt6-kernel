package com.szchoiceway.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightSeekBar extends View {
    float a;
    private ValueAnimator animator;
    boolean hasScanOnce;
    public Bitmap mBackgroundBitmapDay;
    public Bitmap mBackgroundBitmapDayM;
    public Bitmap mBackgroundBitmapNight;
    public Bitmap mBackgroundBitmapNightM;
    public int mBackgroundDrawableDay;
    public int mBackgroundDrawableNight;
    private Context mContext;
    public int mCurProgress;
    boolean mInNightMode;
    public int mMaxProgress;
    public int mMeasureHeight;
    public int mMeasureWidth;
    public boolean mNeedScanOnce;
    float mOldXX;
    public Paint mPaint;
    public Bitmap mProgressBitmapDay;
    public Bitmap mProgressBitmapDayM;
    public Bitmap mProgressBitmapNight;
    public Bitmap mProgressBitmapNightM;
    public int mProgressDrawableDay;
    public int mProgressDrawableNight;
    public OnSeekFreqListener mSeekListener;
    private boolean mSmoothSlide;
    public Bitmap mThumbBitmap;
    public Bitmap mThumbBitmapNight;
    public int mThumbDrawable;
    public int mThumbDrawableNight;
    float mX;
    float mXX;
    boolean refreshByProgress;
    float x;

    public interface OnSeekFreqListener {
        void onSeekStop(float freq);

        void onSeeking(float freq);
    }

    public DayNightSeekBar(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.x = 0.0f;
        this.mX = 0.0f;
        this.mInNightMode = false;
        this.mXX = 3.0f;
        this.mOldXX = 3.0f;
        this.refreshByProgress = false;
        this.a = 0.0f;
    }

    public DayNightSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.x = 0.0f;
        this.mX = 0.0f;
        this.mInNightMode = false;
        this.mXX = 3.0f;
        this.mOldXX = 3.0f;
        this.refreshByProgress = false;
        this.a = 0.0f;
        init(context, attrs);
    }

    public DayNightSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.x = 0.0f;
        this.mX = 0.0f;
        this.mInNightMode = false;
        this.mXX = 3.0f;
        this.mOldXX = 3.0f;
        this.refreshByProgress = false;
        this.a = 0.0f;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightSeekBar);
        this.mProgressDrawableDay = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.mProgressDrawableNight = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.mBackgroundDrawableDay = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.mBackgroundDrawableNight = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mThumbDrawable = typedArrayObtainStyledAttributes.getResourceId(6, 0);
        this.mThumbDrawableNight = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.mNeedScanOnce = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.mSmoothSlide = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.mInNightMode = MultipleUtils.curUIModeNight(context.getResources().getConfiguration());
        this.mProgressBitmapDay = BitmapFactory.decodeResource(context.getResources(), this.mProgressDrawableDay);
        this.mProgressBitmapNight = BitmapFactory.decodeResource(context.getResources(), this.mProgressDrawableNight);
        this.mBackgroundBitmapDay = BitmapFactory.decodeResource(context.getResources(), this.mBackgroundDrawableDay);
        this.mBackgroundBitmapNight = BitmapFactory.decodeResource(context.getResources(), this.mBackgroundDrawableNight);
        this.mThumbBitmap = BitmapFactory.decodeResource(context.getResources(), this.mThumbDrawable);
        this.mThumbBitmapNight = BitmapFactory.decodeResource(context.getResources(), this.mThumbDrawableNight);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.animator.setDuration(350L);
        this.animator.setInterpolator(new AccelerateInterpolator());
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.szchoiceway.view.DayNightSeekBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float animatedFraction = animation.getAnimatedFraction();
                DayNightSeekBar dayNightSeekBar = DayNightSeekBar.this;
                dayNightSeekBar.x = dayNightSeekBar.mOldXX - ((DayNightSeekBar.this.mOldXX - DayNightSeekBar.this.mXX) * animatedFraction);
                DayNightSeekBar.this.postInvalidate();
            }
        });
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.mMeasureWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.mMeasureHeight = size;
        setMeasuredDimension(this.mMeasureWidth, size);
        if (this.mNeedScanOnce) {
            if (!this.hasScanOnce) {
                this.hasScanOnce = true;
            }
        } else {
            this.refreshByProgress = true;
        }
        resetBitmapSize();
    }

    private void resetBitmapSize() {
        this.mBackgroundBitmapNightM = alterSizeBitmap(this.mBackgroundBitmapNight, this.mMeasureWidth, 1);
        this.mBackgroundBitmapDayM = alterSizeBitmap(this.mBackgroundBitmapDay, this.mMeasureWidth, 1);
        this.mProgressBitmapNightM = alterSizeBitmap(this.mProgressBitmapNight, this.mMeasureWidth, 1);
        this.mProgressBitmapDayM = alterSizeBitmap(this.mProgressBitmapDay, this.mMeasureWidth, 1);
    }

    public Bitmap alterSizeBitmap(Bitmap bitmap, int newWidth, int newHeight) {
        float width = newWidth / bitmap.getWidth();
        Matrix matrix = new Matrix();
        matrix.postScale(width, 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = (this.mBackgroundBitmapNight.getHeight() - this.mMeasureHeight) / 2;
        canvas.save();
        canvas.translate(0.0f, -height);
        canvas.drawBitmap(this.mInNightMode ? this.mBackgroundBitmapNightM : this.mBackgroundBitmapDayM, 0.0f, 0.0f, this.mPaint);
        Rect rect = new Rect();
        rect.top = 0;
        rect.left = 0;
        rect.right = (int) this.x;
        rect.bottom = this.mMeasureHeight;
        canvas.drawBitmap(this.mInNightMode ? this.mProgressBitmapNightM : this.mProgressBitmapDayM, rect, rect, this.mPaint);
        Bitmap bitmap = this.mThumbBitmap;
        if (bitmap != null && this.mThumbBitmapNight != null) {
            float f = this.x;
            if (f > 1.0f) {
                if (f < bitmap.getWidth()) {
                    Bitmap bitmap2 = this.mInNightMode ? this.mThumbBitmapNight : this.mThumbBitmap;
                    float width = this.mThumbBitmap.getWidth();
                    float f2 = this.x;
                    canvas.drawBitmap(Bitmap.createBitmap(bitmap2, (int) (width - f2), 0, (int) f2, this.mThumbBitmap.getHeight()), 0.0f, 0.0f, this.mPaint);
                } else {
                    canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNight : this.mThumbBitmap, this.x - this.mThumbBitmap.getWidth(), 0.0f, this.mPaint);
                }
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        OnSeekFreqListener onSeekFreqListener;
        float f;
        int i;
        int action = event.getAction();
        if (action == 0) {
            float x = event.getX();
            this.mX = x;
            if (x < 3.0f) {
                this.mX = 3.0f;
            }
        } else if (action == 1) {
            onSeekFreqListener = this.mSeekListener;
            if (onSeekFreqListener != null) {
                f = this.mX;
                i = this.mMeasureWidth;
                if (f > i) {
                    this.mX = i;
                }
                onSeekFreqListener.onSeekStop(((this.mX * this.mMaxProgress) * 1.0f) / i);
            }
            this.x = this.mX;
            postInvalidate();
        } else if (action == 2) {
            float x2 = event.getX();
            this.mX = x2;
            if (x2 <= this.mMeasureWidth && x2 >= 0.0f) {
                if (x2 < 3.0f) {
                    this.mX = 3.0f;
                }
                this.x = this.mX;
                postInvalidate();
                OnSeekFreqListener onSeekFreqListener2 = this.mSeekListener;
                if (onSeekFreqListener2 != null) {
                    onSeekFreqListener2.onSeeking(((this.mX * this.mMaxProgress) * 1.0f) / this.mMeasureWidth);
                }
            }
        } else if (action == 3) {
            onSeekFreqListener = this.mSeekListener;
            if (onSeekFreqListener != null) {
                f = this.mX;
                i = this.mMeasureWidth;
                if (f > i) {
                    this.mX = i;
                }
                onSeekFreqListener.onSeekStop(((this.mX * this.mMaxProgress) * 1.0f) / i);
            }
            this.x = this.mX;
            postInvalidate();
        }
        return true;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            postInvalidate();
        }
    }

    public void setMax(int maxProgress) {
        this.mMaxProgress = maxProgress;
    }

    public void setProgress(final int curProgress) {
        post(new Runnable() { // from class: com.szchoiceway.view.DayNightSeekBar.2
            @Override // java.lang.Runnable
            public void run() {
                if (curProgress < 0) {
                    return;
                }
                int i = DayNightSeekBar.this.mCurProgress;
                int i2 = curProgress;
                if (i == i2) {
                    return;
                }
                DayNightSeekBar.this.mCurProgress = i2;
                if (DayNightSeekBar.this.refreshByProgress) {
                    if (DayNightSeekBar.this.mSmoothSlide) {
                        DayNightSeekBar dayNightSeekBar = DayNightSeekBar.this;
                        dayNightSeekBar.mXX = ((curProgress * 1.0f) / dayNightSeekBar.mMaxProgress) * DayNightSeekBar.this.mMeasureWidth;
                        if (DayNightSeekBar.this.mXX < 3.0f) {
                            DayNightSeekBar.this.mXX = 3.0f;
                        }
                        DayNightSeekBar dayNightSeekBar2 = DayNightSeekBar.this;
                        dayNightSeekBar2.mOldXX = dayNightSeekBar2.x;
                        if (DayNightSeekBar.this.animator.isRunning()) {
                            DayNightSeekBar.this.animator.cancel();
                        }
                        DayNightSeekBar.this.animator.start();
                        return;
                    }
                    DayNightSeekBar dayNightSeekBar3 = DayNightSeekBar.this;
                    dayNightSeekBar3.x = ((curProgress * 1.0f) / dayNightSeekBar3.mMaxProgress) * DayNightSeekBar.this.mMeasureWidth;
                    if (DayNightSeekBar.this.x < 3.0f) {
                        DayNightSeekBar.this.x = 3.0f;
                    }
                    DayNightSeekBar.this.postInvalidate();
                }
            }
        });
    }

    public void setProgressImmediately(int curProgress) {
        if (curProgress < 0) {
            return;
        }
        this.mCurProgress = curProgress;
        if (this.refreshByProgress) {
            float f = ((curProgress * 1.0f) / this.mMaxProgress) * this.mMeasureWidth;
            this.x = f;
            if (f < 3.0f) {
                this.x = 3.0f;
            }
            postInvalidate();
        }
    }

    public void setOnSeekListener(OnSeekFreqListener listener) {
        this.mSeekListener = listener;
    }

    public void run() {
        final Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.szchoiceway.view.DayNightSeekBar.3
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    DayNightSeekBar.this.a += 1.0f;
                    DayNightSeekBar dayNightSeekBar = DayNightSeekBar.this;
                    dayNightSeekBar.x = dayNightSeekBar.a * DayNightSeekBar.this.a;
                    if (DayNightSeekBar.this.x > DayNightSeekBar.this.mMeasureWidth) {
                        DayNightSeekBar dayNightSeekBar2 = DayNightSeekBar.this;
                        dayNightSeekBar2.x = dayNightSeekBar2.mMeasureWidth;
                    }
                    DayNightSeekBar.this.postInvalidate();
                    if (DayNightSeekBar.this.x >= DayNightSeekBar.this.mMeasureWidth) {
                        DayNightSeekBar.this.refreshByProgress = true;
                        timer.cancel();
                        DayNightSeekBar.this.post(new Runnable() { // from class: com.szchoiceway.view.DayNightSeekBar.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DayNightSeekBar.this.setProgress(DayNightSeekBar.this.mCurProgress);
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 0L, 16L);
    }
}
