package com.szchoiceway.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightVerticalSeekBar extends View {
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
    float mOldYY;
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
    public Bitmap mThumbBitmapM;
    public Bitmap mThumbBitmapNight;
    public Bitmap mThumbBitmapNightM;
    public int mThumbDrawable;
    public int mThumbDrawableNight;
    float mY;
    float mYX;
    boolean refreshByProgress;
    float y;

    public interface OnSeekFreqListener {
        void onSeekStop(View v, float freq);

        void onSeeking(View v, float freq);
    }

    public Bitmap alterSizeBitmap(Bitmap bitmap, int newWidth, int newHeight, boolean scaleByWidth) {
        return bitmap;
    }

    public DayNightVerticalSeekBar(Context context) {
        super(context);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.y = 0.0f;
        this.mY = 0.0f;
        this.mInNightMode = false;
        this.mYX = 3.0f;
        this.mOldYY = 3.0f;
        this.refreshByProgress = false;
        this.a = 0.0f;
    }

    public DayNightVerticalSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.y = 0.0f;
        this.mY = 0.0f;
        this.mInNightMode = false;
        this.mYX = 3.0f;
        this.mOldYY = 3.0f;
        this.refreshByProgress = false;
        this.a = 0.0f;
        init(context, attrs);
    }

    public DayNightVerticalSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
        this.mNeedScanOnce = false;
        this.mSmoothSlide = true;
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.hasScanOnce = false;
        this.y = 0.0f;
        this.mY = 0.0f;
        this.mInNightMode = false;
        this.mYX = 3.0f;
        this.mOldYY = 3.0f;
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
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.szchoiceway.view.DayNightVerticalSeekBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                float animatedFraction = animation.getAnimatedFraction();
                DayNightVerticalSeekBar dayNightVerticalSeekBar = DayNightVerticalSeekBar.this;
                dayNightVerticalSeekBar.y = dayNightVerticalSeekBar.mOldYY - ((DayNightVerticalSeekBar.this.mOldYY - DayNightVerticalSeekBar.this.mYX) * animatedFraction);
                DayNightVerticalSeekBar.this.postInvalidate();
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
        this.mBackgroundBitmapNightM = alterSizeBitmap(this.mBackgroundBitmapNight, this.mMeasureWidth, this.mMeasureHeight, false);
        this.mBackgroundBitmapDayM = alterSizeBitmap(this.mBackgroundBitmapDay, this.mMeasureWidth, this.mMeasureHeight, false);
        this.mProgressBitmapNightM = alterSizeBitmap(this.mProgressBitmapNight, this.mMeasureWidth, this.mMeasureHeight, false);
        this.mProgressBitmapDayM = alterSizeBitmap(this.mProgressBitmapDay, this.mMeasureWidth, this.mMeasureHeight, false);
        this.mThumbBitmapM = alterSizeBitmap(this.mThumbBitmap, this.mMeasureWidth, 1, true);
        this.mThumbBitmapNightM = alterSizeBitmap(this.mThumbBitmapNight, this.mMeasureWidth, 1, true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = (this.mBackgroundBitmapNight.getHeight() - this.mMeasureHeight) / 2;
        canvas.save();
        Rect rect = new Rect();
        rect.top = 0;
        rect.left = 0;
        rect.right = this.mBackgroundBitmapNightM.getWidth();
        rect.bottom = this.mBackgroundBitmapNightM.getHeight();
        Rect rect2 = new Rect();
        rect2.top = 0;
        rect2.left = 0;
        rect2.right = this.mMeasureWidth;
        rect2.bottom = this.mMeasureHeight;
        canvas.drawBitmap(this.mInNightMode ? this.mBackgroundBitmapNightM : this.mBackgroundBitmapDayM, rect, rect2, this.mPaint);
        Rect rect3 = new Rect();
        rect3.top = (((int) (this.mMeasureHeight - this.y)) * this.mProgressBitmapNightM.getHeight()) / this.mMeasureHeight;
        rect3.left = 0;
        rect3.right = this.mProgressBitmapNightM.getWidth();
        rect3.bottom = this.mProgressBitmapNightM.getHeight();
        Rect rect4 = new Rect();
        rect4.top = (int) (this.mMeasureHeight - this.y);
        rect4.left = 0;
        rect4.right = this.mMeasureWidth;
        rect4.bottom = this.mMeasureHeight;
        canvas.drawBitmap(this.mInNightMode ? this.mProgressBitmapNightM : this.mProgressBitmapDayM, rect3, rect4, this.mPaint);
        if (this.mThumbBitmap != null && this.mThumbBitmapNight != null && this.y > 1.0f) {
            int height2 = this.mThumbBitmapM.getHeight();
            int width = this.mThumbBitmapM.getWidth();
            Log.i("TAG", "onDrawsdgwg: " + this.y + " |  " + height2);
            Rect rect5 = new Rect();
            rect5.top = 0;
            rect5.left = 0;
            rect5.right = width;
            rect5.bottom = height2;
            Rect rect6 = new Rect();
            rect6.left = 0;
            rect6.right = this.mMeasureWidth;
            int i = (this.mMeasureWidth * height2) / width;
            float f = this.y;
            float f2 = height2;
            if (f < f2) {
                int i2 = this.mMeasureHeight - height2;
                rect6.top = i2;
                rect6.bottom = i + i2;
                canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNightM : this.mThumbBitmapM, rect5, rect6, this.mPaint);
            } else if (f >= this.mMeasureHeight) {
                rect6.top = 0;
                rect6.bottom = i + 0;
                canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNightM : this.mThumbBitmapM, rect5, rect6, this.mPaint);
            } else {
                float f3 = rect4.top - (f2 * 0.5f);
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                rect6.top = (int) f3;
                rect6.bottom = (int) (i + f3);
                canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNightM : this.mThumbBitmapM, rect5, rect6, this.mPaint);
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        OnSeekFreqListener onSeekFreqListener;
        float f;
        int i;
        int action = event.getAction();
        if (action == 0) {
            float y = this.mMeasureHeight - event.getY();
            this.mY = y;
            if (y < 3.0f) {
                this.mY = 3.0f;
            }
        } else if (action == 1) {
            onSeekFreqListener = this.mSeekListener;
            if (onSeekFreqListener != null) {
                f = this.mY;
                i = this.mMeasureHeight;
                if (f > i) {
                    this.mY = i;
                }
                if (this.mY < 3.0f) {
                    this.mY = 3.0f;
                }
                float f2 = ((this.mY * this.mMaxProgress) * 1.0f) / i;
                onSeekFreqListener.onSeekStop(this, f2);
                this.mCurProgress = (int) f2;
            }
            this.y = this.mY;
            postInvalidate();
        } else if (action == 2) {
            this.mY = this.mMeasureHeight - event.getY();
            Log.i("gegoe", "onTouchEvent--onSeekStop ---  :------------- " + this.mY);
            float f3 = this.mY;
            if (f3 <= this.mMeasureHeight && f3 >= 0.0f) {
                if (f3 < 3.0f) {
                    this.mY = 3.0f;
                }
                this.y = this.mY;
                postInvalidate();
                OnSeekFreqListener onSeekFreqListener2 = this.mSeekListener;
                if (onSeekFreqListener2 != null) {
                    float f4 = ((this.mY * this.mMaxProgress) * 1.0f) / this.mMeasureHeight;
                    onSeekFreqListener2.onSeeking(this, f4);
                    this.mCurProgress = (int) f4;
                }
            }
        } else if (action == 3) {
            onSeekFreqListener = this.mSeekListener;
            if (onSeekFreqListener != null) {
                f = this.mY;
                i = this.mMeasureHeight;
                if (f > i) {
                    this.mY = i;
                }
                if (this.mY < 3.0f) {
                    this.mY = 3.0f;
                }
                float f5 = ((this.mY * this.mMaxProgress) * 1.0f) / i;
                onSeekFreqListener.onSeekStop(this, f5);
                this.mCurProgress = (int) f5;
            }
            this.y = this.mY;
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

    public void setProgress(int curProgress) {
        if (curProgress >= 0 && this.mCurProgress != curProgress) {
            this.mCurProgress = curProgress;
            if (this.refreshByProgress) {
                if (this.mSmoothSlide) {
                    float f = ((curProgress * 1.0f) / this.mMaxProgress) * this.mMeasureHeight;
                    this.mYX = f;
                    if (f < 3.0f) {
                        this.mYX = 3.0f;
                    }
                    this.mOldYY = this.y;
                    if (this.animator.isRunning()) {
                        this.animator.cancel();
                    }
                    this.animator.start();
                    return;
                }
                float f2 = ((curProgress * 1.0f) / this.mMaxProgress) * this.mMeasureHeight;
                this.y = f2;
                if (f2 < 3.0f) {
                    this.y = 3.0f;
                }
                Log.i("TAG", "setProgress: " + this.y + "  |  " + this.mMaxProgress + "  |  " + curProgress);
                postInvalidate();
            }
        }
    }

    public void setProgressImmediately(int curProgress) {
        if (curProgress < 0) {
            return;
        }
        this.mCurProgress = curProgress;
        if (this.refreshByProgress) {
            float f = ((curProgress * 1.0f) / this.mMaxProgress) * this.mMeasureHeight;
            this.y = f;
            if (f < 3.0f) {
                this.y = 3.0f;
            }
            postInvalidate();
        }
    }

    public void setOnSeekListener(OnSeekFreqListener listener) {
        this.mSeekListener = listener;
    }

    public void run() {
        final Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.szchoiceway.view.DayNightVerticalSeekBar.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    DayNightVerticalSeekBar.this.a += 1.0f;
                    DayNightVerticalSeekBar dayNightVerticalSeekBar = DayNightVerticalSeekBar.this;
                    dayNightVerticalSeekBar.y = dayNightVerticalSeekBar.a * DayNightVerticalSeekBar.this.a;
                    if (DayNightVerticalSeekBar.this.y > DayNightVerticalSeekBar.this.mMeasureHeight) {
                        DayNightVerticalSeekBar dayNightVerticalSeekBar2 = DayNightVerticalSeekBar.this;
                        dayNightVerticalSeekBar2.y = dayNightVerticalSeekBar2.mMeasureHeight;
                    }
                    DayNightVerticalSeekBar.this.postInvalidate();
                    if (DayNightVerticalSeekBar.this.y >= DayNightVerticalSeekBar.this.mMeasureHeight) {
                        DayNightVerticalSeekBar.this.refreshByProgress = true;
                        timer.cancel();
                        DayNightVerticalSeekBar.this.post(new Runnable() { // from class: com.szchoiceway.view.DayNightVerticalSeekBar.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DayNightVerticalSeekBar.this.setProgress(DayNightVerticalSeekBar.this.mCurProgress);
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
