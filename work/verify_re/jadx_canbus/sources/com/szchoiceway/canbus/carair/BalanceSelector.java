package com.szchoiceway.canbus.carair;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class BalanceSelector extends View {
    private static final String TAG = "BalanceSelector";
    int bal;
    Bitmap bmpCenter;
    Bitmap bmpH;
    Bitmap bmpPos;
    Bitmap bmpV;
    Rect dst;
    int fad;
    private OnBalanceChangeListener mListener;
    Paint mPaint;
    int maxVal;
    Rect src;

    public interface OnBalanceChangeListener {
        void onBalanceChange(int bal, int fad);
    }

    public BalanceSelector(Context context) {
        super(context);
        this.maxVal = 14;
        this.src = new Rect();
        this.dst = new Rect();
    }

    public BalanceSelector(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.maxVal = 14;
        this.src = new Rect();
        this.dst = new Rect();
        init();
    }

    public BalanceSelector(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.maxVal = 14;
        this.src = new Rect();
        this.dst = new Rect();
        init();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.bmpH = null;
        this.bmpV = null;
        this.bmpCenter = null;
        this.bmpPos = null;
        this.bal = 7;
        this.fad = 7;
    }

    public void setBitmapRes(int idBmpH, int idBmpV, int idBmpCenter, int idBmpPos) {
        if (idBmpH != 0) {
            try {
                this.bmpH = ((BitmapDrawable) getResources().getDrawable(idBmpH)).getBitmap();
            } catch (Exception e) {
                Log.i(TAG, e.toString());
                return;
            }
        }
        if (idBmpV != 0) {
            this.bmpV = ((BitmapDrawable) getResources().getDrawable(idBmpV)).getBitmap();
        }
        if (idBmpCenter != 0) {
            this.bmpCenter = ((BitmapDrawable) getResources().getDrawable(idBmpCenter)).getBitmap();
        }
        if (idBmpPos != 0) {
            this.bmpPos = ((BitmapDrawable) getResources().getDrawable(idBmpPos)).getBitmap();
        }
    }

    public void setMaxValue(int max) {
        if (max <= 0) {
            return;
        }
        this.maxVal = max;
        if (this.bal > max) {
            this.bal = max;
        }
        if (this.fad > max) {
            this.fad = max;
        }
        invalidate();
    }

    public void setBalanceValue(int bal, int fad) {
        this.bal = bal;
        this.fad = fad;
        int i = this.maxVal;
        invalidate();
    }

    public void setOnBalanceChangeListener(OnBalanceChangeListener l) {
        this.mListener = l;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.bmpCenter != null) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int width2 = width - (this.bmpCenter.getWidth() / 2);
            int height2 = height - (this.bmpCenter.getHeight() / 2);
            this.src.left = 0;
            this.src.top = 0;
            this.src.bottom = this.bmpCenter.getHeight();
            this.src.right = this.bmpCenter.getWidth();
            this.dst.left = width2;
            this.dst.top = height2;
            this.dst.right = width2 + this.bmpCenter.getWidth();
            this.dst.bottom = height2 + this.bmpCenter.getHeight();
            canvas.drawBitmap(this.bmpCenter, this.src, this.dst, this.mPaint);
        }
        if (this.bmpPos != null) {
            int width3 = getWidth() - this.bmpPos.getWidth();
            int height3 = getHeight() - this.bmpPos.getHeight();
            this.src.left = 0;
            this.src.top = 0;
            this.src.bottom = this.bmpPos.getHeight();
            this.src.right = this.bmpPos.getWidth();
            int i = width3 * this.bal;
            int i2 = this.maxVal;
            int i3 = i / i2;
            int i4 = (height3 * this.fad) / i2;
            this.dst.left = i3;
            this.dst.top = i4;
            this.dst.right = this.bmpPos.getWidth() + i3;
            this.dst.bottom = this.bmpPos.getHeight() + i4;
            canvas.drawBitmap(this.bmpPos, this.src, this.dst, this.mPaint);
            Bitmap bitmap = this.bmpH;
            if (bitmap != null) {
                this.src.bottom = bitmap.getHeight();
                this.src.right = this.bmpH.getWidth();
                this.dst.left = 0;
                this.dst.top = i4 + (this.bmpPos.getHeight() / 2);
                Rect rect = this.dst;
                rect.right = rect.left + this.bmpH.getWidth();
                Rect rect2 = this.dst;
                rect2.bottom = rect2.top + this.bmpH.getHeight();
                canvas.drawBitmap(this.bmpH, this.src, this.dst, this.mPaint);
            }
            Bitmap bitmap2 = this.bmpV;
            if (bitmap2 != null) {
                this.src.bottom = bitmap2.getHeight();
                this.src.right = this.bmpV.getWidth();
                this.dst.left = i3 + (this.bmpPos.getWidth() / 2);
                this.dst.top = 0;
                Rect rect3 = this.dst;
                rect3.right = rect3.left + this.bmpV.getWidth();
                Rect rect4 = this.dst;
                rect4.bottom = rect4.top + this.bmpV.getHeight();
                canvas.drawBitmap(this.bmpV, this.src, this.dst, this.mPaint);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int x = (int) event.getX();
        int y = (int) event.getY();
        Log.i(TAG, "onTouchEvent x = " + x + " y =" + y);
        int action = event.getAction();
        if (action != 0 && action != 2) {
            return true;
        }
        converEventPos(x, y);
        return true;
    }

    private void converEventPos(int x, int y) {
        Bitmap bitmap = this.bmpPos;
        if (bitmap != null) {
            if (x < bitmap.getWidth() / 2) {
                this.bal = 0;
            } else if (x > getWidth() - (this.bmpPos.getWidth() / 2)) {
                this.bal = this.maxVal;
            } else {
                this.bal = (int) ((x - (this.bmpPos.getWidth() / 2.0f)) / (((getWidth() - this.bmpPos.getWidth()) * 1.0f) / this.maxVal));
            }
            if (y < this.bmpPos.getHeight() / 2) {
                this.fad = 0;
            } else if (y > getHeight() - (this.bmpPos.getHeight() / 2)) {
                this.fad = this.maxVal;
            } else {
                this.fad = (int) ((y - (this.bmpPos.getHeight() / 2.0f)) / (((getHeight() - this.bmpPos.getHeight()) * 1.0f) / this.maxVal));
            }
        }
        notifyBalanceChange();
        invalidate();
    }

    private void notifyBalanceChange() {
        Log.i(TAG, "bal=" + this.bal + " fad=" + this.fad);
        OnBalanceChangeListener onBalanceChangeListener = this.mListener;
        if (onBalanceChangeListener != null) {
            onBalanceChangeListener.onBalanceChange(this.bal, this.fad);
        }
    }
}
