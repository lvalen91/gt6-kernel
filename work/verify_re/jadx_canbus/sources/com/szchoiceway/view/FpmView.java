package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class FpmView extends View {
    private Paint fpmTextPaint;
    private Paint indictorPaint;
    private Point mCentralPoint;
    private Paint markPaint;
    private double value;

    public FpmView(Context context) {
        this(context, null);
    }

    public FpmView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FpmView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FpmView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mCentralPoint = new Point();
        this.value = 1000.0d;
        initAttrs(context, attrs);
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FpmView);
        int color = typedArrayObtainStyledAttributes.getColor(2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(0, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.markPaint = paint;
        paint.setStrokeWidth(3.0f);
        this.markPaint.setAntiAlias(true);
        this.markPaint.setColor(color);
        Paint paint2 = new Paint();
        this.indictorPaint = paint2;
        paint2.setStrokeWidth(4.0f);
        this.indictorPaint.setAntiAlias(true);
        this.indictorPaint.setColor(color3);
        Paint paint3 = new Paint();
        this.fpmTextPaint = paint3;
        paint3.setTextSize(40.0f);
        this.fpmTextPaint.setAntiAlias(true);
        this.fpmTextPaint.setColor(color2);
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
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) * 0.96f;
        for (int i = 0; i <= 6000; i++) {
            if (i % 500 == 0) {
                double d = (((double) (i * 0.045f)) * 3.141592653589793d) / 180.0d;
                double d2 = fMin;
                double d3 = 0.95d * d2;
                canvas.drawLine(Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d) * d3)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d3 * Math.sin(d))).floatValue(), Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d) * d2)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d2 * Math.sin(d))).floatValue(), this.markPaint);
            }
        }
        for (int i2 = 0; i2 <= 6000; i2++) {
            Double dValueOf = Double.valueOf(((double) fMin) * 0.85d);
            Double dValueOf2 = Double.valueOf((((double) (i2 * 0.045f)) * 3.141592653589793d) / 180.0d);
            Double dValueOf3 = Double.valueOf((((double) this.mCentralPoint.x) + (dValueOf.doubleValue() * Math.cos(dValueOf2.doubleValue()))) - 10.0d);
            Double dValueOf4 = Double.valueOf(((double) (this.mCentralPoint.y + 10)) - (dValueOf.doubleValue() * Math.sin(dValueOf2.doubleValue())));
            int i3 = 6000 - i2;
            if (i2 % 1000 == 0) {
                canvas.drawText((i3 / 1000) + "", dValueOf3.floatValue(), dValueOf4.floatValue(), this.fpmTextPaint);
            }
        }
        Double dValueOf5 = Double.valueOf((((6000.0d - this.value) * 0.045d) * 3.141592653589793d) / 180.0d);
        double d4 = 0.84f * fMin;
        double d5 = fMin * 0.45f;
        canvas.drawLine(Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(dValueOf5.doubleValue()) * d5)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d5 * Math.sin(dValueOf5.doubleValue()))).floatValue(), Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(dValueOf5.doubleValue()) * d4)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d4 * Math.sin(dValueOf5.doubleValue()))).floatValue(), this.indictorPaint);
    }

    public void setValue(double value) {
        this.value = value;
        postInvalidate();
    }
}
