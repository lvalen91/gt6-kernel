package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedBoardView extends View {
    private Paint bigTextPaint;
    private Paint greyPaint;
    private Paint indictorPaint;
    private boolean isFlag;
    private Point mCentralPoint;
    private Paint mallPaint;
    private Paint markPaint;
    private double maxSpeed;
    private Paint radiusPaint;
    private Paint small2Paint;
    private double speed;
    private Paint speedInPaint;

    public SpeedBoardView(Context context) {
        this(context, null);
    }

    public SpeedBoardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SpeedBoardView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public SpeedBoardView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mCentralPoint = new Point();
        this.speed = 0.0d;
        this.maxSpeed = 320.0d;
        this.isFlag = true;
        initParams(context, attrs);
    }

    private void initParams(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SpeedBoardView);
        int color = typedArrayObtainStyledAttributes.getColor(2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(4, -7829368);
        int color4 = typedArrayObtainStyledAttributes.getColor(0, -1);
        int color5 = typedArrayObtainStyledAttributes.getColor(5, -1);
        int color6 = typedArrayObtainStyledAttributes.getColor(3, -7829368);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.markPaint = paint;
        paint.setStrokeWidth(3.0f);
        this.markPaint.setColor(color);
        this.markPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.indictorPaint = paint2;
        paint2.setStrokeWidth(3.0f);
        this.indictorPaint.setColor(color2);
        this.indictorPaint.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.radiusPaint = paint3;
        paint3.setStrokeWidth(3.0f);
        this.radiusPaint.setColor(color2);
        this.radiusPaint.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.greyPaint = paint4;
        paint4.setStrokeWidth(3.0f);
        this.greyPaint.setColor(color3);
        this.greyPaint.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.bigTextPaint = paint5;
        paint5.setColor(color4);
        this.bigTextPaint.setTextSize(30.0f);
        this.bigTextPaint.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.small2Paint = paint6;
        paint6.setColor(color6);
        this.small2Paint.setTextSize(25.0f);
        this.small2Paint.setAntiAlias(true);
        Paint paint7 = new Paint();
        this.speedInPaint = paint7;
        paint7.setColor(color5);
        this.speedInPaint.setStrokeWidth(5.0f);
        this.speedInPaint.setAntiAlias(true);
        Paint paint8 = new Paint();
        this.mallPaint = paint8;
        paint8.setAntiAlias(true);
        this.mallPaint.setStrokeWidth(5.0f);
    }

    public void setSpeed(double speed) {
        this.speed = speed;
        postInvalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.mCentralPoint.x = View.MeasureSpec.getSize(widthMeasureSpec) / 2;
        this.mCentralPoint.y = View.MeasureSpec.getSize(heightMeasureSpec) / 2;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        double d;
        double d2;
        super.onDraw(canvas);
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) * 0.97f;
        int i = 0;
        while (true) {
            double d3 = i;
            double d4 = this.maxSpeed;
            d = 180.0d;
            d2 = 3.141592653589793d;
            if (d3 >= d4) {
                break;
            }
            double d5 = (((270.0d / d4) * d3) * 3.141592653589793d) / 180.0d;
            double d6 = fMin;
            double d7 = 0.95d * d6;
            if (i > 100 ? i % 20 == 0 : i % 30 == 0) {
                d7 = d6 * 0.9d;
            }
            Double dValueOf = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d5) * d7));
            Double dValueOf2 = Double.valueOf(((double) this.mCentralPoint.y) - (d7 * Math.sin(d5)));
            Double dValueOf3 = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d5) * d6));
            Double dValueOf4 = Double.valueOf(((double) this.mCentralPoint.y) - (d6 * Math.sin(d5)));
            if (i >= 120) {
                if (i % 5 == 0) {
                    if (i % 10 == 0) {
                        canvas.drawLine(dValueOf.floatValue(), dValueOf2.floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.markPaint);
                    } else {
                        canvas.drawLine(dValueOf.floatValue(), dValueOf2.floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.greyPaint);
                    }
                }
            } else if (i % 10 == 0) {
                canvas.drawLine(dValueOf.floatValue(), dValueOf2.floatValue(), dValueOf3.floatValue(), dValueOf4.floatValue(), this.markPaint);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            double d8 = i2;
            double d9 = this.maxSpeed;
            if (d8 >= d9) {
                break;
            }
            double d10 = (270.0d / d9) * d8;
            Double dValueOf5 = Double.valueOf(((double) fMin) * 0.8d);
            Double dValueOf6 = Double.valueOf((d10 * 3.141592653589793d) / d);
            Double dValueOf7 = Double.valueOf((((double) this.mCentralPoint.x) + (dValueOf5.doubleValue() * Math.cos(dValueOf6.doubleValue()))) - 20.0d);
            Double dValueOf8 = Double.valueOf(((double) (this.mCentralPoint.y + 10)) - (dValueOf5.doubleValue() * Math.sin(dValueOf6.doubleValue())));
            int i3 = 320 - i2;
            if (i3 == 290 || i3 == this.maxSpeed) {
                dValueOf7 = Double.valueOf(dValueOf7.doubleValue() - 10.0d);
            }
            if (i3 <= 200) {
                if (i3 % 20 == 0 && i3 != 0) {
                    this.isFlag = !this.isFlag;
                    canvas.drawText(i3 + "", dValueOf7.floatValue(), dValueOf8.floatValue(), this.isFlag ? this.bigTextPaint : this.small2Paint);
                }
            } else if (i2 % 30 == 0) {
                this.isFlag = !this.isFlag;
                canvas.drawText(i3 + "", dValueOf7.floatValue(), dValueOf8.floatValue(), this.isFlag ? this.bigTextPaint : this.small2Paint);
            }
            i2++;
            d = 180.0d;
        }
        int i4 = 0;
        while (true) {
            double d11 = i4;
            double d12 = this.speed;
            if (d11 <= d12) {
                double d13 = this.maxSpeed;
                double d14 = (((270.0d / d13) * (d13 - d11)) * d2) / 180.0d;
                double d15 = fMin;
                Double dValueOf9 = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d14) * d15));
                Double dValueOf10 = Double.valueOf(((double) this.mCentralPoint.y) - (d15 * Math.sin(d14)));
                double d16 = 0.6f * fMin;
                Double dValueOf11 = Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(d14) * d16));
                Double dValueOf12 = Double.valueOf(((double) this.mCentralPoint.y) - (d16 * Math.sin(d14)));
                this.mallPaint.setShader(new LinearGradient(dValueOf9.floatValue(), dValueOf10.floatValue(), dValueOf11.floatValue(), dValueOf12.floatValue(), new int[]{Color.parseColor("#77FF00FF"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#77FF00FF")}, (float[]) null, Shader.TileMode.CLAMP));
                canvas.drawLine(dValueOf11.floatValue(), dValueOf12.floatValue(), dValueOf9.floatValue(), dValueOf10.floatValue(), this.mallPaint);
                i4++;
                d2 = 3.141592653589793d;
            } else {
                double d17 = this.maxSpeed;
                Double dValueOf13 = Double.valueOf((((270.0d / d17) * (d17 - d12)) * 3.141592653589793d) / 180.0d);
                double d18 = 0.8f * fMin;
                double d19 = fMin * 0.6f;
                canvas.drawLine(Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(dValueOf13.doubleValue()) * d19)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d19 * Math.sin(dValueOf13.doubleValue()))).floatValue(), Double.valueOf(((double) this.mCentralPoint.x) + (Math.cos(dValueOf13.doubleValue()) * d18)).floatValue(), Double.valueOf(((double) this.mCentralPoint.y) - (d18 * Math.sin(dValueOf13.doubleValue()))).floatValue(), this.speedInPaint);
                return;
            }
        }
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }
}
