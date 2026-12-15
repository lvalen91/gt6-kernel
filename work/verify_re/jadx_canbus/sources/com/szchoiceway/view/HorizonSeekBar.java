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
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.widget.AbsSeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.szchoiceway.canbus.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class HorizonSeekBar extends AppCompatSeekBar {
    private static final String TAG = "HorizonSeekBar";
    private boolean bDrawStrHide;
    private Rect dst;
    Bitmap mBmpProgress;
    Bitmap mBmpProgressBk;
    private Bitmap mBmpThumb;
    private String mDrawStr;
    private boolean mNightMode;
    private Paint mPaint;
    private Drawable mThumb;
    private Rect src;
    private int xOffset;
    private int xStart;
    private int yOffset;
    private int yStart;

    public HorizonSeekBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mThumb = null;
        this.mBmpThumb = null;
        this.xStart = 0;
        this.yStart = 0;
        this.bDrawStrHide = true;
        init(context, attrs);
    }

    public HorizonSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mThumb = null;
        this.mBmpThumb = null;
        this.xStart = 0;
        this.yStart = 0;
        this.bDrawStrHide = true;
        init(context, attrs);
    }

    public HorizonSeekBar(Context context) {
        super(context);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
        this.mThumb = null;
        this.mBmpThumb = null;
        this.xStart = 0;
        this.yStart = 0;
        this.bDrawStrHide = true;
    }

    protected void init(Context context, AttributeSet attrs) {
        this.mNightMode = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "init mNightMode = " + this.mNightMode);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.HorizentalSeekBar);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mThumb = typedArrayObtainStyledAttributes.getDrawable(4);
        this.bDrawStrHide = typedArrayObtainStyledAttributes.getBoolean(0, this.bDrawStrHide);
        this.xStart = typedArrayObtainStyledAttributes.getInteger(5, this.xStart);
        this.yStart = typedArrayObtainStyledAttributes.getInteger(6, this.yStart);
        if (drawable2 != null) {
            this.mBmpProgressBk = getBitmapFromDrawable(drawable);
        }
        if (drawable2 != null) {
            this.mBmpProgress = getBitmapFromDrawable(drawable2);
        }
        Drawable drawable3 = this.mThumb;
        if (drawable3 != null) {
            this.mBmpThumb = getBitmapFromDrawable(drawable3);
        }
        typedArrayObtainStyledAttributes.recycle();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        if (this.mNightMode) {
            this.mPaint.setColor(-1);
        } else {
            this.mPaint.setColor(-10850433);
        }
        this.xOffset = 5;
        this.yOffset = 20;
        if ((displayMetrics.widthPixels == 1080 && displayMetrics.heightPixels == 1920) || (displayMetrics.widthPixels == 1440 && displayMetrics.heightPixels == 1920)) {
            this.xOffset = 10;
            this.yOffset = 30;
            this.mPaint.setTextSize(34.0f);
        } else {
            if (displayMetrics.widthPixels == 1200 && displayMetrics.heightPixels == 1600) {
                this.xOffset = 12;
                this.yOffset = 40;
                this.mPaint.setTextSize(45.0f);
                return;
            }
            this.mPaint.setTextSize(18.0f);
        }
    }

    private Bitmap getBitmapFromDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof VectorDrawable) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        }
        if (!(drawable instanceof NinePatchDrawable)) {
            return null;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas2);
        return bitmapCreateBitmap2;
    }

    public void setDrawText(String str) {
        this.mDrawStr = str;
        invalidate();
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

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint.FontMetricsInt fontMetricsInt = this.mPaint.getFontMetricsInt();
        if (this.mBmpProgressBk != null) {
            this.src.left = 0;
            this.src.right = this.mBmpProgressBk.getWidth();
            this.src.top = 0;
            this.src.bottom = this.mBmpProgressBk.getHeight();
            this.dst.left = 0;
            Rect rect = this.dst;
            rect.right = rect.left + this.mBmpProgressBk.getWidth();
            this.dst.top = this.yStart + 0;
            this.dst.bottom = this.mBmpProgressBk.getHeight() + this.yStart;
            canvas.drawBitmap(this.mBmpProgressBk, this.src, this.dst, (Paint) null);
        }
        if (this.mBmpProgress != null) {
            this.src.left = this.xStart;
            this.src.right = (getProgress() * ((this.mBmpProgress.getWidth() - (this.xStart * 2)) / getMax())) + this.xStart;
            this.src.top = 0;
            this.src.bottom = this.mBmpProgress.getHeight();
            this.dst.left = this.xStart;
            this.dst.right = (getProgress() * ((this.mBmpProgress.getWidth() - (this.xStart * 2)) / getMax())) + this.xStart;
            this.dst.top = this.yStart + 0;
            this.dst.bottom = this.mBmpProgress.getHeight() + this.yStart;
            canvas.drawBitmap(this.mBmpProgress, this.src, this.dst, (Paint) null);
        }
        if (this.mBmpThumb != null && this.mBmpProgress != null) {
            this.src.left = 0;
            this.src.right = this.mBmpThumb.getWidth();
            this.src.top = 0;
            this.src.bottom = this.mBmpThumb.getHeight();
            this.dst.left = (getProgress() * (this.mBmpProgress.getWidth() - this.mBmpThumb.getWidth())) / getMax();
            Rect rect2 = this.dst;
            rect2.right = rect2.left + this.mBmpThumb.getWidth();
            this.dst.top = 0;
            this.dst.bottom = this.mBmpThumb.getHeight();
            canvas.drawBitmap(this.mBmpThumb, this.src, this.dst, (Paint) null);
        }
        String str = this.mDrawStr;
        if (str == null || str.length() == 0) {
            str = "" + getProgress();
        }
        if (this.mThumb != null && str != null && str.length() > 0) {
            Rect bounds = this.mThumb.getBounds();
            float fCenterY = (float) (((double) bounds.centerY()) - ((((double) fontMetricsInt.bottom) / 2.0d) + (((double) fontMetricsInt.top) / 2.0d)));
            Log.i(TAG, "mThumb mStr = " + str);
            if (!this.bDrawStrHide) {
                canvas.drawText(str, bounds.centerX() + this.xOffset, fCenterY + this.yOffset, this.mPaint);
            }
        } else if (this.mThumb == null && str != null && str.length() > 0) {
            Log.i(TAG, "mStr = " + str);
            canvas.drawText(str, this.xOffset, this.yOffset, this.mPaint);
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
}
