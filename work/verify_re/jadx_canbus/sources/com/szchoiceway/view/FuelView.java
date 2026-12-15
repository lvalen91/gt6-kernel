package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes2.dex */
public class FuelView extends View {
    private int fuelUnitValue;
    private double fuelValue;
    private Paint lowPaint;
    private Point mCentralPoint;
    private Paint markPaint;
    private int maxFuelValue;
    private Paint peripheryPaint;

    public FuelView(Context context) {
        this(context, null);
    }

    public FuelView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FuelView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FuelView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mCentralPoint = new Point();
        this.fuelValue = 0.0d;
        this.maxFuelValue = EventUtils.CARTYPE_Polo2016_HI;
        this.fuelUnitValue = 30;
        initView(context, attrs);
    }

    private void initView(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FuelView);
        int color = typedArrayObtainStyledAttributes.getColor(2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(0, SupportMenu.CATEGORY_MASK);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.peripheryPaint = paint;
        paint.setStrokeWidth(2.0f);
        this.peripheryPaint.setAntiAlias(true);
        this.peripheryPaint.setColor(color);
        this.peripheryPaint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.markPaint = paint2;
        paint2.setStrokeWidth(3.0f);
        this.markPaint.setAntiAlias(true);
        this.markPaint.setColor(color2);
        this.markPaint.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.lowPaint = paint3;
        paint3.setStrokeWidth(3.0f);
        this.lowPaint.setAntiAlias(true);
        this.lowPaint.setColor(color3);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mCentralPoint.x = View.MeasureSpec.getSize(widthMeasureSpec) / 2;
        this.mCentralPoint.y = View.MeasureSpec.getSize(heightMeasureSpec) / 2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        double dMin = ((double) Math.min(getWidth(), getHeight())) / 2.0d;
        int i = 0;
        while (true) {
            int i2 = this.maxFuelValue;
            if (i < i2) {
                double d = (((double) (((90.0f / i2) * i) + 275.0f)) * 3.141592653589793d) / 180.0d;
                double d2 = 0.9d * dMin;
                Double dValueOf = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d) * d2));
                Double dValueOf2 = Double.valueOf(((double) this.mCentralPoint.y) - (d2 * Math.sin(d)));
                Double dValueOf3 = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d) * dMin));
                Double dValueOf4 = Double.valueOf(((double) this.mCentralPoint.y) - (Math.sin(d) * dMin));
                int i3 = this.fuelUnitValue;
                if (i % i3 == 0) {
                    if (i < i3 * 2) {
                        canvas.drawLine(dValueOf.floatValue(), dValueOf2.floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.lowPaint);
                    } else {
                        canvas.drawLine(dValueOf.floatValue(), dValueOf2.floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.markPaint);
                    }
                }
                if (i < this.maxFuelValue - 20) {
                    canvas.drawPoint(dValueOf.floatValue(), dValueOf2.floatValue(), this.peripheryPaint);
                    canvas.drawPoint(dValueOf3.floatValue(), dValueOf4.floatValue(), this.peripheryPaint);
                }
                i++;
            } else {
                Double dValueOf5 = Double.valueOf((((((double) (90.0f / i2)) * this.fuelValue) + 275.0d) * 3.141592653589793d) / 180.0d);
                Double dValueOf6 = Double.valueOf(0.8500000238418579d * dMin);
                Double dValueOf7 = Double.valueOf(((double) this.mCentralPoint.x) + (dValueOf6.doubleValue() * Math.cos(dValueOf5.doubleValue())));
                Double dValueOf8 = Double.valueOf(((double) this.mCentralPoint.y) - (dValueOf6.doubleValue() * Math.sin(dValueOf5.doubleValue())));
                Double dValueOf9 = Double.valueOf(dMin * 0.75d);
                canvas.drawLine(Double.valueOf(((double) this.mCentralPoint.x) + (dValueOf9.doubleValue() * Math.cos(dValueOf5.doubleValue()))).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (dValueOf9.doubleValue() * Math.sin(dValueOf5.doubleValue()))).floatValue(), dValueOf7.floatValue(), dValueOf8.floatValue(), this.markPaint);
                return;
            }
        }
    }

    public void setMaxFuelValue(int maxFuelValue) {
        this.maxFuelValue = maxFuelValue;
    }

    public void setFuelValue(double fuelValue) {
        this.fuelValue = fuelValue;
        postInvalidate();
    }
}
