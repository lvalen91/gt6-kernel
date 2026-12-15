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
public class WaterIndictorView extends View {
    private double currentWater;
    private Point mCentralPoint;
    private Paint mPaint;
    private double maxWater;

    public WaterIndictorView(Context context) {
        this(context, null);
    }

    public WaterIndictorView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public WaterIndictorView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public WaterIndictorView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.maxWater = 90.0d;
        this.currentWater = 90.0d;
        this.mCentralPoint = new Point();
        initAttrs(context, attrs);
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.WaterIndictorView);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStrokeWidth(3.0f);
        this.mPaint.setColor(color);
    }

    public void setCurrentWater(double currentWater) {
        this.currentWater = currentWater;
        postInvalidate();
    }

    public void setMaxWater(double maxWater) {
        this.maxWater = maxWater;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.mCentralPoint.x = View.MeasureSpec.getSize(widthMeasureSpec) / 2;
        this.mCentralPoint.y = View.MeasureSpec.getSize(heightMeasureSpec) / 2;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        double dMin = ((double) Math.min(getWidth(), getHeight())) / 2.0d;
        Double dValueOf = Double.valueOf(((((90.0d / this.maxWater) * this.currentWater) + 275.0d) * 3.141592653589793d) / 180.0d);
        Double dValueOf2 = Double.valueOf(0.8500000238418579d * dMin);
        Double dValueOf3 = Double.valueOf(((double) this.mCentralPoint.x) + (dValueOf2.doubleValue() * Math.cos(dValueOf.doubleValue())));
        Double dValueOf4 = Double.valueOf((((double) this.mCentralPoint.y) - (dValueOf2.doubleValue() * Math.sin(dValueOf.doubleValue()))) + 10.0d);
        Double dValueOf5 = Double.valueOf(dMin * 0.75d);
        canvas.drawLine(Double.valueOf(((double) this.mCentralPoint.x) + (dValueOf5.doubleValue() * Math.cos(dValueOf.doubleValue()))).floatValue(), Double.valueOf((((double) this.mCentralPoint.y) - (dValueOf5.doubleValue() * Math.sin(dValueOf.doubleValue()))) + 10.0d).floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.mPaint);
    }
}
