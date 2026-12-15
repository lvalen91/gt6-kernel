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
import android.util.Log;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class ImageTempView extends TempView {
    private static final String TAG = "ImageTempView";
    boolean isOutSideTemp;
    private int leftInterval;
    private Bitmap mDot;
    private String mDrawText;
    private Bitmap mDrawableHI;
    private Bitmap mDrawableLO;
    private Bitmap mNumDot0;
    private Bitmap mNumDot5;
    Bitmap[] mNumDrawLst;
    private Paint mPaint;
    private boolean mShowDecimal;
    private Bitmap mUnitC;
    private Bitmap mUnitT;
    private boolean showUnitT;
    private Rect targetRect;

    public ImageTempView(Context context) {
        super(context);
        this.isOutSideTemp = false;
        this.mShowDecimal = true;
        this.mNumDrawLst = new Bitmap[10];
        this.targetRect = new Rect(0, 0, 0, 0);
        this.leftInterval = 5;
        this.showUnitT = false;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
    }

    public ImageTempView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isOutSideTemp = false;
        this.mShowDecimal = true;
        this.mNumDrawLst = new Bitmap[10];
        this.targetRect = new Rect(0, 0, 0, 0);
        this.leftInterval = 5;
        this.showUnitT = false;
        init(context, attrs);
    }

    public ImageTempView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.isOutSideTemp = false;
        this.mShowDecimal = true;
        this.mNumDrawLst = new Bitmap[10];
        this.targetRect = new Rect(0, 0, 0, 0);
        this.leftInterval = 5;
        this.showUnitT = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mPaint.setTextSize(getTextSize());
        this.mPaint.setColor(getCurrentTextColor());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DrawTempTxtStyle);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(2);
        Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(3);
        Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(4);
        Drawable drawable6 = typedArrayObtainStyledAttributes.getDrawable(5);
        Drawable drawable7 = typedArrayObtainStyledAttributes.getDrawable(6);
        Drawable drawable8 = typedArrayObtainStyledAttributes.getDrawable(7);
        Drawable drawable9 = typedArrayObtainStyledAttributes.getDrawable(8);
        Drawable drawable10 = typedArrayObtainStyledAttributes.getDrawable(9);
        Drawable drawable11 = typedArrayObtainStyledAttributes.getDrawable(12);
        Drawable drawable12 = typedArrayObtainStyledAttributes.getDrawable(13);
        Drawable drawable13 = typedArrayObtainStyledAttributes.getDrawable(14);
        Drawable drawable14 = typedArrayObtainStyledAttributes.getDrawable(18);
        Drawable drawable15 = typedArrayObtainStyledAttributes.getDrawable(16);
        Drawable drawable16 = typedArrayObtainStyledAttributes.getDrawable(10);
        Drawable drawable17 = typedArrayObtainStyledAttributes.getDrawable(11);
        this.leftInterval = (int) typedArrayObtainStyledAttributes.getDimension(20, 5.0f);
        this.mNumDrawLst[0] = getBitmapFromDrawable(drawable);
        this.mNumDrawLst[1] = getBitmapFromDrawable(drawable2);
        this.mNumDrawLst[2] = getBitmapFromDrawable(drawable3);
        this.mNumDrawLst[3] = getBitmapFromDrawable(drawable4);
        this.mNumDrawLst[4] = getBitmapFromDrawable(drawable5);
        this.mNumDrawLst[5] = getBitmapFromDrawable(drawable6);
        this.mNumDrawLst[6] = getBitmapFromDrawable(drawable7);
        this.mNumDrawLst[7] = getBitmapFromDrawable(drawable8);
        this.mNumDrawLst[8] = getBitmapFromDrawable(drawable9);
        this.mNumDrawLst[9] = getBitmapFromDrawable(drawable10);
        this.mDot = getBitmapFromDrawable(drawable11);
        this.mDrawableHI = getBitmapFromDrawable(drawable12);
        this.mDrawableLO = getBitmapFromDrawable(drawable13);
        this.mUnitT = getBitmapFromDrawable(drawable14);
        this.mUnitC = getBitmapFromDrawable(drawable15);
        this.mNumDot0 = getBitmapFromDrawable(drawable16);
        this.mNumDot5 = getBitmapFromDrawable(drawable17);
        this.mShowDecimal = typedArrayObtainStyledAttributes.getBoolean(15, true);
        String string = getText().toString();
        this.mDrawText = string;
        if (string != null) {
            try {
                if (string.length() > 0) {
                    this.mTemperature = Float.valueOf(this.mDrawText).floatValue();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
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

    public void setText(String showTxt, boolean isOutSideTemp) {
        this.isOutSideTemp = isOutSideTemp;
        if (isTextValidDecimal(showTxt)) {
            this.showUnitT = getUnitT(showTxt);
            showTxt = getFloatFromTemperatureString(showTxt);
            try {
                if (isOutSideTemp) {
                    this.mTemperature = Math.abs(Float.valueOf(showTxt).floatValue());
                } else {
                    this.mTemperature = Float.valueOf(showTxt).floatValue();
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                showTxt = "";
            }
        }
        this.mDrawText = showTxt;
        invalidate();
    }

    @Override // com.szchoiceway.view.TempView
    public void setText(String showTxt) {
        Log.i(TAG, "showTxt = " + showTxt);
        if (isTextValidDecimal(showTxt)) {
            this.showUnitT = getUnitT(showTxt);
            Log.i(TAG, "showUnitT = " + this.showUnitT);
            showTxt = getFloatFromTemperatureString(showTxt);
            try {
                this.mTemperature = Float.valueOf(showTxt).floatValue();
            } catch (NumberFormatException e) {
                e.printStackTrace();
                showTxt = "";
            }
        }
        this.mDrawText = showTxt;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        boolean z;
        Bitmap bitmap;
        int height;
        int height2;
        Bitmap bitmap2;
        Bitmap bitmap3;
        String str = this.mDrawText;
        if (str == null || str.length() == 0) {
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = this.mPaint.getFontMetricsInt();
        int i = (int) this.mTemperature;
        int height3 = getHeight();
        int width = getWidth();
        float width2 = 0.0f;
        if (this.isOutSideTemp) {
            if (this.mDrawText.equals("")) {
                return;
            }
            if (Float.valueOf(this.mDrawText).floatValue() < 0.0f) {
                Bitmap bitmap4 = this.mNumDrawLst[0];
                canvas.drawBitmap(bitmap4, 0.0f, height3 - bitmap4.getHeight(), this.mPaint);
                width2 = 0.0f + bitmap4.getWidth();
            }
            Bitmap bitmap5 = this.mNumDrawLst[(i % 100) / 10];
            canvas.drawBitmap(bitmap5, width2, height3 - bitmap5.getHeight(), this.mPaint);
            float width3 = width2 + bitmap5.getWidth();
            Bitmap bitmap6 = this.mNumDrawLst[i % 10];
            canvas.drawBitmap(bitmap6, width3, height3 - bitmap6.getHeight(), this.mPaint);
            float width4 = width3 + bitmap6.getWidth();
            Bitmap bitmap7 = this.mDot;
            canvas.drawBitmap(bitmap7, width4, height3 - bitmap7.getHeight(), this.mPaint);
            int i2 = (int) (this.mTemperature * 10.0f);
            float width5 = width4 + bitmap7.getWidth();
            if (i2 % 10 >= 5) {
                bitmap2 = this.mNumDrawLst[5];
            } else {
                bitmap2 = this.mNumDrawLst[0];
            }
            canvas.drawBitmap(bitmap2, width5, height3 - bitmap2.getHeight(), this.mPaint);
            float width6 = width5 + bitmap2.getWidth();
            if (!this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", false)) {
                bitmap3 = this.mUnitT;
            } else {
                bitmap3 = this.mUnitC;
            }
            canvas.drawBitmap(bitmap3, width6, (height3 - bitmap3.getHeight()) / 2, this.mPaint);
            return;
        }
        if (this.mDrawText.equals(this.mContext.getText(R.string.lbl_lo))) {
            Bitmap bitmap8 = this.mDrawableLO;
            if (bitmap8 == null) {
                this.targetRect.left = 0;
                Rect rect = this.targetRect;
                rect.right = rect.left + width;
                this.targetRect.top = 0;
                this.targetRect.bottom = height3;
                canvas.drawText(this.mDrawText, this.targetRect.centerX(), (this.targetRect.top + ((((this.targetRect.bottom - this.targetRect.top) - fontMetricsInt.bottom) + fontMetricsInt.top) / 2)) - fontMetricsInt.top, this.mPaint);
                return;
            }
            canvas.drawBitmap(bitmap8, (width - bitmap8.getWidth()) / 2, height3 - bitmap8.getHeight(), this.mPaint);
            return;
        }
        if (this.mDrawText.equals(this.mContext.getText(R.string.lbl_hi))) {
            Bitmap bitmap9 = this.mDrawableHI;
            if (bitmap9 == null) {
                this.targetRect.left = 0;
                Rect rect2 = this.targetRect;
                rect2.right = rect2.left + width;
                this.targetRect.top = 0;
                this.targetRect.bottom = height3;
                canvas.drawText(this.mDrawText, this.targetRect.centerX(), (this.targetRect.top + ((((this.targetRect.bottom - this.targetRect.top) - fontMetricsInt.bottom) + fontMetricsInt.top) / 2)) - fontMetricsInt.top, this.mPaint);
                return;
            }
            canvas.drawBitmap(bitmap9, (width - bitmap9.getWidth()) / 2, height3 - bitmap9.getHeight(), this.mPaint);
            return;
        }
        if (this.mDrawText.equals("") || this.mDrawText.equals(this.mContext.getText(R.string.lbl_auto)) || this.mDrawText.equals("--") || this.mDrawText.equals("--.-")) {
            this.targetRect.left = 0;
            Rect rect3 = this.targetRect;
            rect3.right = rect3.left + width;
            this.targetRect.top = 0;
            this.targetRect.bottom = height3;
            canvas.drawText(this.mDrawText, this.targetRect.centerX(), (this.targetRect.top + ((((this.targetRect.bottom - this.targetRect.top) - fontMetricsInt.bottom) + fontMetricsInt.top) / 2)) - fontMetricsInt.top, this.mPaint);
            return;
        }
        if (i >= 100) {
            Bitmap[] bitmapArr = this.mNumDrawLst;
            Bitmap bitmap10 = bitmapArr[(i % 1000) / 100];
            Bitmap bitmap11 = bitmapArr[(i % 100) / 10];
            Bitmap bitmap12 = bitmapArr[i % 10];
            if (this.mDot != null && this.mNumDot0 != null) {
                width2 = (width - (((((bitmap10.getWidth() + bitmap11.getWidth()) + bitmap12.getWidth()) + this.mDot.getWidth()) + this.mNumDot0.getWidth()) + (this.leftInterval * 2))) / 3;
            }
            if (this.showUnitT && this.mUnitT != null) {
                width2 = (width - ((((bitmap10.getWidth() + bitmap11.getWidth()) + bitmap12.getWidth()) + this.mUnitT.getWidth()) + (this.leftInterval * 2))) / 3;
            }
            canvas.drawBitmap(bitmap10, width2, (height3 - bitmap10.getHeight()) / 2, this.mPaint);
            width2 += bitmap10.getWidth() + this.leftInterval;
            z = true;
        } else {
            z = false;
        }
        Bitmap[] bitmapArr2 = this.mNumDrawLst;
        Bitmap bitmap13 = bitmapArr2[(i % 100) / 10];
        int i3 = i % 10;
        Bitmap bitmap14 = bitmapArr2[i3];
        if (this.mDot != null && this.mNumDot0 != null && !z) {
            width2 = (width - ((((bitmap13.getWidth() + bitmap14.getWidth()) + this.mDot.getWidth()) + this.mNumDot0.getWidth()) + (this.leftInterval * 3))) / 2;
        }
        if (this.showUnitT && this.mUnitT != null && !z) {
            width2 = (width - (((bitmap13.getWidth() + bitmap14.getWidth()) + this.mUnitT.getWidth()) + (this.leftInterval * 2))) / 2;
        }
        canvas.drawBitmap(bitmap13, width2, (height3 - bitmap13.getHeight()) / 2, this.mPaint);
        float width7 = width2 + bitmap13.getWidth() + this.leftInterval;
        Bitmap bitmap15 = this.mNumDrawLst[i3];
        float height4 = (height3 - bitmap15.getHeight()) / 2;
        canvas.drawBitmap(bitmap15, width7, height4, this.mPaint);
        if (this.mShowDecimal && !this.showUnitT) {
            int height5 = bitmap15.getHeight();
            float width8 = width7 + bitmap15.getWidth() + this.leftInterval;
            Bitmap bitmap16 = this.mDot;
            canvas.drawBitmap(bitmap16, width8, (height5 - bitmap16.getHeight()) + height4, this.mPaint);
            int i4 = (int) (this.mTemperature * 10.0f);
            width7 = width8 + bitmap16.getWidth() + this.leftInterval;
            if (i4 % 10 >= 5) {
                bitmap15 = this.mNumDot5;
                if (bitmap15 != null) {
                    height2 = bitmap15.getHeight();
                    height4 += height5 - height2;
                } else {
                    bitmap15 = this.mNumDrawLst[5];
                    height = (height3 - bitmap15.getHeight()) / 2;
                    height4 = height;
                }
            } else {
                bitmap15 = this.mNumDot0;
                if (bitmap15 != null) {
                    height2 = bitmap15.getHeight();
                    height4 += height5 - height2;
                } else {
                    bitmap15 = this.mNumDrawLst[0];
                    height = (height3 - bitmap15.getHeight()) / 2;
                    height4 = height;
                }
            }
            canvas.drawBitmap(bitmap15, width7, height4, this.mPaint);
        }
        if (this.showUnitT) {
            width7 += bitmap15.getWidth() + this.leftInterval;
            bitmap = this.mUnitT;
        } else {
            bitmap = this.mUnitC;
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, width7, (height4 / 2.0f) - 3.0f, this.mPaint);
        }
    }
}
