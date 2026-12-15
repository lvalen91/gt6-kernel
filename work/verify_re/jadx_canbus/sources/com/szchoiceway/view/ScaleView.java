package com.szchoiceway.view;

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
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleView extends View {
    Rect dst;
    private int height;
    private Bitmap mBackgroud;
    Paint mPaint;
    private int mScaleCurValue;
    private int mScaleMaxValue;
    Rect src;
    private int width;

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

    public ScaleView(Context context) {
        super(context);
        this.mScaleMaxValue = 10;
        this.mScaleCurValue = 5;
        this.width = 0;
        this.height = 0;
        this.mBackgroud = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mPaint = null;
        init();
    }

    public ScaleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mScaleMaxValue = 10;
        this.mScaleCurValue = 5;
        this.width = 0;
        this.height = 0;
        this.mBackgroud = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mPaint = null;
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ScaleStyle);
        this.mBackgroud = drawable2Bitmap(typedArrayObtainStyledAttributes.getDrawable(2));
        this.mScaleMaxValue = typedArrayObtainStyledAttributes.getInteger(1, this.mScaleMaxValue);
        this.mScaleCurValue = typedArrayObtainStyledAttributes.getInteger(0, this.mScaleCurValue);
    }

    public ScaleView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mScaleMaxValue = 10;
        this.mScaleCurValue = 5;
        this.width = 0;
        this.height = 0;
        this.mBackgroud = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mPaint = null;
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ScaleStyle);
        this.mBackgroud = drawable2Bitmap(typedArrayObtainStyledAttributes.getDrawable(2));
        this.mScaleMaxValue = typedArrayObtainStyledAttributes.getInteger(1, this.mScaleMaxValue);
        this.mScaleCurValue = typedArrayObtainStyledAttributes.getInteger(0, this.mScaleCurValue);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init() {
        this.mPaint = new Paint();
    }

    public void setScaleMaxValue(int max) {
        this.mScaleMaxValue = max;
        if (this.mScaleCurValue > max) {
            this.mScaleCurValue = max;
        }
        invalidate();
    }

    public void setScaleCurValue(int cur) {
        this.mScaleCurValue = cur;
        int i = this.mScaleMaxValue;
        if (cur > i) {
            this.mScaleCurValue = i;
        } else if (cur < 0) {
            this.mScaleCurValue = 0;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mBackgroud != null) {
            this.width = getWidth();
            this.height = getHeight();
            this.src.left = 0;
            this.src.top = 0;
            this.src.right = (int) (((((double) this.mBackgroud.getWidth()) * 1.0d) / ((double) this.mScaleMaxValue)) * ((double) this.mScaleCurValue));
            this.src.bottom = this.mBackgroud.getHeight();
            this.dst.left = 0;
            this.dst.top = 0;
            this.dst.right = (int) (((((double) this.width) * 1.0d) / ((double) this.mScaleMaxValue)) * ((double) this.mScaleCurValue));
            this.dst.bottom = this.height;
            canvas.drawBitmap(this.mBackgroud, this.src, this.dst, this.mPaint);
        }
    }
}
