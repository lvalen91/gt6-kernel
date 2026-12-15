package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes2.dex */
public class EnergyView extends View {
    private int[] data;
    private Paint dataPaint;
    private RectF drawableRect;
    private float energySpacingAngle;
    private boolean isSemicircle;
    boolean mInNightMode;
    private float markAngle;
    private Paint markPaint;
    private float markSize;
    private float markSpacing;
    private float markSum;
    private int quantity;
    private float radius;

    public EnergyView(Context context) {
        this(context, null);
    }

    public EnergyView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public EnergyView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public EnergyView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mInNightMode = false;
        this.drawableRect = new RectF();
        initView(context, attrs);
    }

    private void initView(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.energyview);
        this.radius = typedArrayObtainStyledAttributes.getDimension(1, 55.0f);
        this.isSemicircle = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.quantity = typedArrayObtainStyledAttributes.getInt(10, 10);
        this.markSize = typedArrayObtainStyledAttributes.getDimension(7, 5.0f);
        this.markSpacing = typedArrayObtainStyledAttributes.getDimension(8, 5.0f);
        this.energySpacingAngle = typedArrayObtainStyledAttributes.getFloat(0, 2.0f);
        this.markSum = typedArrayObtainStyledAttributes.getInt(9, 10);
        int color = typedArrayObtainStyledAttributes.getColor(3, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(4, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(5, -1);
        int color4 = typedArrayObtainStyledAttributes.getColor(6, -1);
        Paint paint = new Paint();
        this.dataPaint = paint;
        if (this.mInNightMode) {
            color = color2;
        }
        paint.setColor(color);
        this.dataPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.markPaint = paint2;
        paint2.setAntiAlias(true);
        this.markPaint.setStrokeWidth(this.markSize);
        this.markPaint.setStyle(Paint.Style.STROKE);
        this.dataPaint.setStrokeWidth(this.markSize);
        this.dataPaint.setStyle(Paint.Style.STROKE);
        Paint paint3 = this.markPaint;
        if (this.mInNightMode) {
            color3 = color4;
        }
        paint3.setColor(color3);
        initArcAngle(this.isSemicircle, this.quantity, this.energySpacingAngle);
    }

    private void initArcAngle(boolean isSemicircle, int quantity, float energySpacingAngle) {
        this.markAngle = ((isSemicircle ? EventUtils.CARTYPE_RAV4 : 360) - ((quantity - 1) * energySpacingAngle)) / quantity;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean zCurUIModeNight = MultipleUtils.curUIModeNight(newConfig);
        if (zCurUIModeNight != this.mInNightMode) {
            this.mInNightMode = zCurUIModeNight;
            postInvalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        canvas.translate(width / 2.0f, height / 2.0f);
        float fMin = (Math.min(width, height) / 2.0f) * 0.85f;
        float f = this.markSize;
        float f2 = this.markSum;
        float f3 = (fMin - (f * f2)) - (this.markSpacing * f2);
        float f4 = -f3;
        this.drawableRect.set(f4, f4, f3, f3);
        if (this.isSemicircle) {
            for (int i = 0; i < this.markSum; i++) {
                for (int i2 = 0; i2 < this.quantity; i2++) {
                    int[] iArr = this.data;
                    if (iArr == null || iArr.length == 0) {
                        RectF rectF = this.drawableRect;
                        float f5 = this.markAngle;
                        float f6 = i2;
                        canvas.drawArc(rectF, (f5 * f6) + (this.energySpacingAngle * f6) + 180.0f, f5, false, this.markPaint);
                    } else {
                        float f7 = this.markSum;
                        if (f7 < iArr[i2] || iArr[i2] < 0) {
                            iArr[i2] = (int) f7;
                        }
                        if (i < iArr[i2]) {
                            RectF rectF2 = this.drawableRect;
                            float f8 = this.markAngle;
                            float f9 = i2;
                            canvas.drawArc(rectF2, (f8 * f9) + (this.energySpacingAngle * f9) + 180.0f, f8, false, this.dataPaint);
                        } else {
                            RectF rectF3 = this.drawableRect;
                            float f10 = this.markAngle;
                            float f11 = i2;
                            canvas.drawArc(rectF3, (f10 * f11) + (this.energySpacingAngle * f11) + 180.0f, f10, false, this.markPaint);
                        }
                    }
                }
                f3 = f3 + this.markSize + this.markSpacing;
                float f12 = -f3;
                this.drawableRect.set(f12, f12, f3, f3);
            }
        }
    }

    public void setValue(int[] data) {
        if (data.length != this.quantity) {
            return;
        }
        this.data = data;
        postInvalidate();
    }
}
