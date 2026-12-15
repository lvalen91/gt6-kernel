package com.szchoiceway.view;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightSeekBar2 extends DayNightSeekBar {
    private Context mContext;

    public DayNightSeekBar2(Context context) {
        super(context);
        this.mContext = context;
    }

    public DayNightSeekBar2(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
    }

    public DayNightSeekBar2(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
    }

    @Override // com.szchoiceway.view.DayNightSeekBar, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        if (isLayoutRtl()) {
            canvas.scale(-1.0f, 1.0f, getWidth() / 2, 0.0f);
        }
        int i = getImageWidthHeight(this.mProgressDrawableDay)[1];
        float f = (this.mMeasureHeight - i) * 0.5f;
        canvas.drawBitmap(this.mInNightMode ? this.mBackgroundBitmapNightM : this.mBackgroundBitmapDayM, 0.0f, f, this.mPaint);
        Rect rect = new Rect();
        rect.top = 0;
        rect.left = 0;
        rect.right = (int) this.x;
        rect.bottom = i;
        Rect rect2 = new Rect();
        rect2.top = (int) f;
        rect2.left = 0;
        rect2.right = (int) this.x;
        rect2.bottom = rect2.top + i;
        canvas.drawBitmap(this.mInNightMode ? this.mProgressBitmapNightM : this.mProgressBitmapDayM, rect, rect2, this.mPaint);
        if (this.mThumbBitmap != null && this.mThumbBitmapNight != null && this.x > 1.0f) {
            if (this.x < this.mThumbBitmap.getWidth()) {
                canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNight : this.mThumbBitmap, 0.0f, 0.0f, this.mPaint);
            } else {
                canvas.drawBitmap(this.mInNightMode ? this.mThumbBitmapNight : this.mThumbBitmap, this.x - this.mThumbBitmap.getWidth(), 0.0f, this.mPaint);
            }
        }
        canvas.restore();
    }

    public int[] getImageWidthHeight(int id) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(this.mContext.getResources(), id, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    @Override // com.szchoiceway.view.DayNightSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            if (isLayoutRtl()) {
                this.mX = getWidth() - event.getX();
            } else {
                this.mX = event.getX();
            }
            if (this.mX < 3.0f) {
                this.mX = 3.0f;
            }
        } else if (action == 1) {
            if (this.mSeekListener != null) {
                if (this.mX > this.mMeasureWidth) {
                    this.mX = this.mMeasureWidth;
                }
                this.mSeekListener.onSeekStop(((this.mX * this.mMaxProgress) * 1.0f) / this.mMeasureWidth);
            }
            this.x = this.mX;
            postInvalidate();
        } else if (action == 2) {
            if (isLayoutRtl()) {
                this.mX = getWidth() - event.getX();
            } else {
                this.mX = event.getX();
            }
            if (this.mX <= this.mMeasureWidth && this.mX >= 0.0f) {
                if (this.mX < 3.0f) {
                    this.mX = 3.0f;
                }
                this.x = this.mX;
                invalidate();
                if (this.mSeekListener != null) {
                    this.mSeekListener.onSeeking(((this.mX * this.mMaxProgress) * 1.0f) / this.mMeasureWidth);
                }
            }
        } else if (action == 3) {
            if (this.mSeekListener != null) {
                if (this.mX > this.mMeasureWidth) {
                    this.mX = this.mMeasureWidth;
                }
                this.mSeekListener.onSeekStop(((this.mX * this.mMaxProgress) * 1.0f) / this.mMeasureWidth);
            }
            this.x = this.mX;
            postInvalidate();
        }
        return true;
    }
}
