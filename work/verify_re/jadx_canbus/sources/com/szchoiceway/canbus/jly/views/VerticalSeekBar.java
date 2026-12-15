package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.AbsSeekBar;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class VerticalSeekBar extends SeekBar {
    private String mDrawStr;
    private SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener;
    private Paint mPaint;
    private int xOffset;
    private int yOffset;

    public VerticalSeekBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mDrawStr = null;
        init();
    }

    public VerticalSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDrawStr = null;
        init();
    }

    public VerticalSeekBar(Context context) {
        super(context);
        this.mDrawStr = null;
        init();
    }

    protected void init() {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mPaint.setTextSize(0.0f);
        this.xOffset = 0;
        this.yOffset = 0;
    }

    public void setDrawText(String str) {
        this.mDrawStr = str;
    }

    public void setDrawTextOffset(int x, int y) {
        this.xOffset = x;
        this.yOffset = y;
    }

    public void setDrawTextColor(int color) {
        this.mPaint.setColor(color);
    }

    public void setDrawTextSize(float textSize) {
        this.mPaint.setTextSize(textSize);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(h, w, oldh, oldw);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(heightMeasureSpec, widthMeasureSpec);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        canvas.rotate(-90.0f);
        canvas.translate(-getHeight(), 0.0f);
        super.onDraw(canvas);
        Paint.FontMetricsInt fontMetricsInt = this.mPaint.getFontMetricsInt();
        Drawable drawable = (Drawable) get(this, "mThumb");
        String str = this.mDrawStr;
        if (str == null || str.length() == 0) {
            str = "" + getProgress();
        }
        if (drawable != null && str != null && str.length() > 0) {
            Rect bounds = drawable.getBounds();
            canvas.translate(bounds.left + (getPaddingLeft() - getThumbOffset()), bounds.top + getPaddingTop());
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -(((getWidth() - bounds.width()) / 2) + bounds.width()));
            canvas.drawText(str, (bounds.height() / 2) + this.xOffset, ((float) ((((double) bounds.width()) / 2.0d) - ((((double) fontMetricsInt.bottom) / 2.0d) + (((double) fontMetricsInt.top) / 2.0d)))) + this.yOffset, this.mPaint);
        }
    }

    public static Object get(Object instance, String variableName) {
        Class<? super Object> superclass = instance.getClass().getSuperclass().getSuperclass();
        AbsSeekBar absSeekBar = (AbsSeekBar) superclass.cast(instance);
        try {
            Field declaredField = superclass.getDeclaredField(variableName);
            declaredField.setAccessible(true);
            return declaredField.get(absSeekBar);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener l) {
        super.setOnSeekBarChangeListener(l);
        this.mOnSeekBarChangeListener = l;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int progress) {
        super.setProgress(progress);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(this, getProgress(), false);
        }
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!isEnabled()) {
            return false;
        }
        int action = event.getAction();
        if (action == 0 || action == 1 || action == 2) {
            setProgress(getMax() - ((int) ((getMax() * event.getY()) / getHeight())));
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, getProgress(), true);
            }
        }
        return true;
    }
}
