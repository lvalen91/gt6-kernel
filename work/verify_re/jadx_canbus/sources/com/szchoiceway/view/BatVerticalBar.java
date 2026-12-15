package com.szchoiceway.view;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.AbsSeekBar;

/* JADX INFO: loaded from: classes2.dex */
public class BatVerticalBar extends AbsSeekBar {
    private int Sreenheight;
    private int height;
    private OnSeekBarChangeListener mOnSeekBarChangeListener;
    private Drawable mThumb;
    private int width;

    public interface OnSeekBarChangeListener {
        void onProgressChanged(BatVerticalBar VerticalSeekBar, int progress, boolean fromUser);

        void onStartTrackingTouch(BatVerticalBar VerticalSeekBar);

        void onStopTrackingTouch(BatVerticalBar VerticalSeekBar);
    }

    public BatVerticalBar(Context context) {
        this(context, null);
    }

    public BatVerticalBar(Context context, AttributeSet attrs) {
        this(context, attrs, R.attr.seekBarStyle);
    }

    public BatVerticalBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i("BatVerticalBar", "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        if (displayMetrics.heightPixels == 1920 || displayMetrics.widthPixels == 1920 || displayMetrics.heightPixels == 1600 || displayMetrics.widthPixels == 1600 || displayMetrics.widthPixels == 1280) {
            this.Sreenheight = 107;
        } else {
            this.Sreenheight = 80;
        }
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener l) {
        this.mOnSeekBarChangeListener = l;
    }

    void onStartTrackingTouch() {
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(this);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
    }

    void onStopTrackingTouch() {
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    void onProgressRefresh(float scale, boolean fromUser) {
        Drawable drawable = this.mThumb;
        if (drawable != null) {
            setThumbPos(getHeight(), drawable, scale, Integer.MIN_VALUE);
            invalidate();
        }
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(this, getProgress(), fromUser);
        }
    }

    private void setThumbPos(int w, Drawable thumb, float scale, int gap) {
        int i;
        int paddingLeft = (w - getPaddingLeft()) - getPaddingRight();
        int intrinsicWidth = thumb.getIntrinsicWidth();
        int intrinsicHeight = thumb.getIntrinsicHeight();
        int i2 = (int) (scale * paddingLeft);
        if (gap == Integer.MIN_VALUE) {
            Rect bounds = thumb.getBounds();
            gap = bounds.top;
            i = bounds.bottom;
        } else {
            i = gap + intrinsicHeight;
        }
        thumb.setBounds(i2, gap, intrinsicWidth + i2, i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(Canvas c) {
        c.rotate(-90.0f);
        c.translate(-this.height, 0.0f);
        super.onDraw(c);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.height = this.Sreenheight + (getPaddingLeft() * 2);
        Drawable drawable = this.mThumb;
        if (drawable != null) {
            setMeasuredDimension(drawable.getIntrinsicHeight(), this.height);
        }
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable thumb) {
        this.mThumb = thumb;
        super.setThumb(thumb);
    }

    @Override // android.widget.ProgressBar
    public synchronized int getProgress() {
        return super.getProgress();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int progress) {
        super.setProgress(progress);
    }

    @Override // android.widget.AbsSeekBar
    public void setThumbOffset(int thumbOffset) {
        if (this.mThumb == null) {
            return;
        }
        System.out.println("thumbOffset=" + thumbOffset);
        System.out.println("getPaddingLeft=" + getPaddingLeft());
        System.out.println("mThumb.getIntrinsicWidth()/2=" + (this.mThumb.getIntrinsicWidth() / 2));
        int paddingLeft = (thumbOffset - getPaddingLeft()) + (this.mThumb.getIntrinsicWidth() / 2);
        System.out.println("thumbOffset=" + paddingLeft);
        super.setThumbOffset(paddingLeft);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(h, w, oldw, oldh);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!isEnabled()) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            setPressed(true);
            onStartTrackingTouch();
            trackTouchEvent(event);
        } else if (action == 1) {
            trackTouchEvent(event);
            onStopTrackingTouch();
            setPressed(false);
        } else if (action == 2) {
            trackTouchEvent(event);
            attemptClaimDrag();
        } else if (action == 3) {
            onStopTrackingTouch();
            setPressed(false);
        }
        return true;
    }

    private void trackTouchEvent(MotionEvent event) {
        float paddingLeft;
        int height = getHeight();
        int paddingLeft2 = (height - getPaddingLeft()) - getPaddingRight();
        int y = (int) event.getY();
        if (y > height - getPaddingRight()) {
            paddingLeft = 0.0f;
        } else {
            paddingLeft = y < getPaddingLeft() ? 1.0f : ((height - y) - getPaddingLeft()) / paddingLeft2;
        }
        setProgress((int) (paddingLeft * getMax()));
    }

    private void attemptClaimDrag() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        KeyEvent keyEvent;
        if (event.getAction() != 0) {
            return false;
        }
        switch (event.getKeyCode()) {
            case 19:
                keyEvent = new KeyEvent(0, 22);
                break;
            case 20:
                keyEvent = new KeyEvent(0, 21);
                break;
            case 21:
                keyEvent = new KeyEvent(0, 20);
                break;
            case 22:
                keyEvent = new KeyEvent(0, 19);
                break;
            default:
                keyEvent = new KeyEvent(0, event.getKeyCode());
                break;
        }
        return keyEvent.dispatch(this);
    }
}
