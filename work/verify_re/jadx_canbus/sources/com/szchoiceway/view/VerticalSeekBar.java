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
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsSeekBar;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.szchoiceway.canbus.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalSeekBar extends AppCompatSeekBar {
    private static final String TAG = "VerticalSeekBar";
    private boolean bDrawStrHide;
    private boolean bTextLeftRight;
    private Rect dst;
    private int iHeight;
    Bitmap mBmpProgress;
    Bitmap mBmpProgressBk;
    private Bitmap mBmpThumb;
    private String mDrawStr;
    private boolean mNightMode;
    private View.OnClickListener mOnClickListener;
    private SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener;
    private Paint mPaint;
    private Drawable mThumb;
    private Rect src;
    private int xOffset;
    private int xStart;
    private int yOffset;
    private int yStart;

    public VerticalSeekBar(Context context, AttributeSet attrs, int defStyle) {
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
        this.bTextLeftRight = false;
        this.iHeight = 0;
        init(context, attrs);
    }

    public VerticalSeekBar(Context context, AttributeSet attrs) {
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
        this.bTextLeftRight = false;
        this.iHeight = 0;
        init(context, attrs);
    }

    public VerticalSeekBar(Context context) {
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
        this.bTextLeftRight = false;
        this.iHeight = 0;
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
        this.bTextLeftRight = typedArrayObtainStyledAttributes.getBoolean(3, this.bTextLeftRight);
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
        Bitmap bitmap = this.mBmpProgressBk;
        if (bitmap != null) {
            this.iHeight = bitmap.getHeight();
        }
        if (this.mBmpProgressBk != null) {
            this.yOffset = this.iHeight;
        }
        if (this.bTextLeftRight) {
            if (displayMetrics.widthPixels == 1080 && displayMetrics.heightPixels == 1920) {
                this.xOffset = 15;
                this.mPaint.setTextSize(34.0f);
                return;
            } else {
                this.xOffset = 15;
                this.mPaint.setTextSize(18.0f);
                return;
            }
        }
        if (displayMetrics.widthPixels == 1080 && displayMetrics.heightPixels == 1920) {
            this.xOffset = 25;
            this.mPaint.setTextSize(34.0f);
        } else {
            this.xOffset = 25;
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
        Bitmap bitmap = this.mBmpProgress;
        if (bitmap != null) {
            int height = (bitmap.getHeight() * (getMax() - getProgress())) / getMax();
            this.src.left = this.xStart;
            this.src.right = this.mBmpProgress.getWidth();
            this.src.top = height;
            this.src.bottom = this.mBmpProgress.getHeight();
            this.dst.left = this.xStart;
            this.dst.right = this.mBmpProgress.getWidth();
            this.dst.top = height;
            this.dst.bottom = this.mBmpProgress.getHeight();
            canvas.drawBitmap(this.mBmpProgress, this.src, this.dst, (Paint) null);
        }
        if (this.mBmpThumb != null && this.mBmpProgress != null) {
            this.src.left = 0;
            this.src.right = this.mBmpThumb.getWidth();
            this.src.top = 0;
            this.src.bottom = this.mBmpThumb.getHeight();
            this.dst.left = 0;
            Rect rect2 = this.dst;
            rect2.right = rect2.left + this.mBmpThumb.getWidth();
            this.dst.top = (getProgress() * (this.mBmpProgress.getHeight() - this.mBmpThumb.getHeight())) / getMax();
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
            if (!this.bDrawStrHide) {
                canvas.drawText(str, this.xOffset, this.yOffset, this.mPaint);
            }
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

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!isEnabled()) {
            return false;
        }
        Log.i(TAG, "onTouchEvent event.getAction(): " + event.getAction());
        if (event.getAction() == 1) {
            View.OnClickListener onClickListener = this.mOnClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            }
            if (isFocusableInTouchMode()) {
                setProgress(getMax() - ((int) ((getMax() * event.getY()) / getHeight())));
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, getProgress(), true);
                }
            }
        }
        return true;
    }
}
