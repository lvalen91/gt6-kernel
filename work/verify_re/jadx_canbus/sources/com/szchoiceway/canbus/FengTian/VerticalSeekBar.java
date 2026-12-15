package com.szchoiceway.canbus.FengTian;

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
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class VerticalSeekBar extends AppCompatSeekBar {
    private Rect dst;
    Bitmap mBmpProgress;
    Bitmap mBmpProgressBk;
    private String mDrawStr;
    private View.OnClickListener mOnClickListener;
    private SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener;
    private Paint mPaint;
    private Rect src;
    private int xOffset;
    private int yOffset;

    public VerticalSeekBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
        init(context, attrs);
    }

    public VerticalSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
        init(context, attrs);
    }

    public VerticalSeekBar(Context context) {
        super(context);
        this.mDrawStr = null;
        this.mBmpProgress = null;
        this.mBmpProgressBk = null;
        this.src = new Rect();
        this.dst = new Rect();
    }

    protected void init(Context context, AttributeSet attrs) {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mPaint.setTextSize(0.0f);
        this.xOffset = 0;
        this.yOffset = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.HorizentalSeekBar);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
        if (drawable2 != null) {
            this.mBmpProgressBk = getBitmapFromDrawable(drawable);
        }
        if (drawable2 != null) {
            this.mBmpProgress = getBitmapFromDrawable(drawable2);
        }
        typedArrayObtainStyledAttributes.recycle();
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

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.getFontMetricsInt();
        if (this.mBmpProgressBk != null) {
            this.src.left = 0;
            this.src.right = this.mBmpProgressBk.getWidth();
            this.src.top = 0;
            this.src.bottom = getHeight();
            this.dst.left = 0;
            Rect rect = this.dst;
            rect.right = rect.left + this.mBmpProgressBk.getWidth();
            this.dst.top = 0;
            this.dst.bottom = getHeight();
            canvas.drawBitmap(this.mBmpProgressBk, this.src, this.dst, (Paint) null);
        }
        if (this.mBmpProgress != null) {
            this.src.left = 0;
            this.src.right = this.mBmpProgress.getWidth();
            this.src.top = 0;
            this.src.bottom = getHeight();
            this.dst.left = 0;
            this.dst.right = this.mBmpProgress.getWidth();
            this.dst.top = (getHeight() * (getMax() - getProgress())) / getMax();
            this.dst.bottom = getHeight();
            canvas.drawBitmap(this.mBmpProgress, this.src, this.dst, (Paint) null);
        }
        String str = this.mDrawStr;
        if (str == null || str.length() == 0) {
            String str2 = "" + getProgress();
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
        int action = event.getAction();
        if (action == 0 || action == 1 || action == 2) {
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
