package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class BalanceSelector extends View {
    private static final String TAG = "BalanceSelector";
    int bal;
    Drawable bmpCenter;
    Drawable bmpH;
    Drawable bmpPos;
    Drawable bmpV;
    Rect dst;
    int fad;
    private OnBalanceChangeListener mListener;
    Paint mPaint;
    int maxVal;

    public interface OnBalanceChangeListener {
        void onBalanceChange(int bal, int fad);
    }

    public BalanceSelector(Context context) {
        this(context, null, 0);
    }

    public BalanceSelector(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.maxVal = 14;
        this.dst = new Rect();
        init();
    }

    Bitmap drawable2Bitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (!(drawable instanceof NinePatchDrawable)) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public BalanceSelector(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BalanceSelector);
        this.bmpPos = typedArrayObtainStyledAttributes.getDrawable(0);
        this.bmpCenter = typedArrayObtainStyledAttributes.getDrawable(1);
        this.bmpH = typedArrayObtainStyledAttributes.getDrawable(2);
        this.bmpV = typedArrayObtainStyledAttributes.getDrawable(3);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.bal = 7;
        this.fad = 7;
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
        Log.d(TAG, "setBalanceValue bal " + bal + " fad " + fad);
        this.bal = bal;
        this.fad = fad;
        int i = this.maxVal;
        invalidate();
    }

    public void setBalanceValueCustom(int bal, int fad) {
        Log.d(TAG, "setBalanceValue bal " + bal + " fad " + fad);
        this.bal = bal;
        this.fad = fad;
        int i = this.maxVal;
        invalidate();
        notifyBalanceChange();
    }

    public void setOnBalanceChangeListener(OnBalanceChangeListener l) {
        this.mListener = l;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.bmpCenter != null) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int intrinsicWidth = width - (this.bmpCenter.getIntrinsicWidth() / 2);
            int intrinsicHeight = height - (this.bmpCenter.getIntrinsicHeight() / 2);
            this.dst.left = intrinsicWidth;
            this.dst.top = intrinsicHeight;
            this.dst.right = intrinsicWidth + this.bmpCenter.getIntrinsicWidth();
            this.dst.bottom = intrinsicHeight + this.bmpCenter.getIntrinsicHeight();
            this.bmpCenter.setBounds(this.dst);
            this.bmpCenter.draw(canvas);
        }
        if (this.bmpPos != null) {
            int width2 = getWidth() - this.bmpPos.getIntrinsicWidth();
            int height2 = getHeight() - this.bmpPos.getIntrinsicHeight();
            int i = width2 * this.bal;
            int i2 = this.maxVal;
            int i3 = i / i2;
            int i4 = (height2 * this.fad) / i2;
            this.dst.left = i3;
            this.dst.top = i4;
            this.dst.right = this.bmpPos.getIntrinsicWidth() + i3;
            this.dst.bottom = this.bmpPos.getIntrinsicHeight() + i4;
            this.bmpPos.setBounds(this.dst);
            this.bmpPos.draw(canvas);
            if (this.bmpH != null) {
                this.dst.left = 0;
                this.dst.top = i4 + (this.bmpPos.getIntrinsicHeight() / 2);
                Rect rect = this.dst;
                rect.right = rect.left + this.bmpH.getIntrinsicWidth();
                Rect rect2 = this.dst;
                rect2.bottom = rect2.top + this.bmpH.getIntrinsicHeight();
                this.bmpH.setBounds(this.dst);
                this.bmpH.draw(canvas);
            }
            if (this.bmpV != null) {
                this.dst.left = i3 + (this.bmpPos.getIntrinsicWidth() / 2);
                this.dst.top = 0;
                Rect rect3 = this.dst;
                rect3.right = rect3.left + this.bmpV.getIntrinsicWidth();
                Rect rect4 = this.dst;
                rect4.bottom = rect4.top + this.bmpV.getIntrinsicHeight();
                this.bmpV.setBounds(this.dst);
                this.bmpV.draw(canvas);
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
        Drawable drawable = this.bmpPos;
        if (drawable != null) {
            if (x < drawable.getIntrinsicWidth() / 2) {
                this.bal = 0;
            } else if (x > getWidth() - (this.bmpPos.getIntrinsicWidth() / 2)) {
                this.bal = this.maxVal;
            } else {
                this.bal = (int) ((x - (this.bmpPos.getIntrinsicWidth() / 2.0f)) / (((getWidth() - this.bmpPos.getIntrinsicWidth()) * 1.0f) / this.maxVal));
            }
            if (y < this.bmpPos.getIntrinsicHeight() / 2) {
                this.fad = 0;
            } else if (y > getHeight() - (this.bmpPos.getIntrinsicHeight() / 2)) {
                this.fad = this.maxVal;
            } else {
                this.fad = (int) ((y - (this.bmpPos.getIntrinsicHeight() / 2.0f)) / (((getHeight() - this.bmpPos.getIntrinsicHeight()) * 1.0f) / this.maxVal));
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
