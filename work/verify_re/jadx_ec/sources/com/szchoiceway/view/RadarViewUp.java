package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.szchoiceway.eventcenter.R;

/* JADX INFO: loaded from: classes.dex */
public class RadarViewUp extends View {
    public float a1;
    public float a2;
    public float a3;
    public float a4;
    public int b1;
    public int b2;
    public int b3;
    public int b4;
    public Paint mCurveLine;
    private int mCurvelineStrokeWidth;
    public int mLongAxis;
    private int mMaxRadarProgress;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private int mOffset;
    private float mScale;
    public int mShortAxis;
    public Paint mStraightLinePaint;
    private int mlineStrokeWidth;
    public int radar1;
    public int radar2;
    public int radar3;
    public int radar4;
    public int x;

    public float getY(float f, int i, float f2) {
        return (f * f2) + i;
    }

    public RadarViewUp(Context context) {
        super(context);
        this.mLongAxis = 80;
        this.mShortAxis = 50;
        this.mMaxRadarProgress = 160;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = 70;
        this.x = 160;
        this.a1 = 0.53f;
        this.a2 = 2.0f;
        this.a3 = 3.0f;
        this.a4 = 2.0f;
        this.b1 = -35;
        this.b2 = -75;
        this.b3 = -300;
        this.b4 = -20;
        this.radar1 = 160;
        this.radar2 = 160;
        this.radar3 = 160;
        this.radar4 = 160;
    }

    public RadarViewUp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLongAxis = 80;
        this.mShortAxis = 50;
        this.mMaxRadarProgress = 160;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = 70;
        this.x = 160;
        this.a1 = 0.53f;
        this.a2 = 2.0f;
        this.a3 = 3.0f;
        this.a4 = 2.0f;
        this.b1 = -35;
        this.b2 = -75;
        this.b3 = -300;
        this.b4 = -20;
        this.radar1 = 160;
        this.radar2 = 160;
        this.radar3 = 160;
        this.radar4 = 160;
        init(context, attributeSet);
    }

    public RadarViewUp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLongAxis = 80;
        this.mShortAxis = 50;
        this.mMaxRadarProgress = 160;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = 70;
        this.x = 160;
        this.a1 = 0.53f;
        this.a2 = 2.0f;
        this.a3 = 3.0f;
        this.a4 = 2.0f;
        this.b1 = -35;
        this.b2 = -75;
        this.b3 = -300;
        this.b4 = -20;
        this.radar1 = 160;
        this.radar2 = 160;
        this.radar3 = 160;
        this.radar4 = 160;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RadarViewUp);
        this.mScale = typedArrayObtainStyledAttributes.getFloat(9, this.mScale);
        this.mLongAxis = typedArrayObtainStyledAttributes.getInt(8, this.mLongAxis);
        this.mShortAxis = typedArrayObtainStyledAttributes.getInt(10, this.mShortAxis);
        this.mlineStrokeWidth = typedArrayObtainStyledAttributes.getInt(7, this.mlineStrokeWidth);
        this.mCurvelineStrokeWidth = typedArrayObtainStyledAttributes.getInt(6, this.mCurvelineStrokeWidth);
        this.a1 = typedArrayObtainStyledAttributes.getFloat(0, this.a1);
        this.a2 = typedArrayObtainStyledAttributes.getFloat(1, this.a2);
        this.a3 = typedArrayObtainStyledAttributes.getFloat(2, this.a3);
        this.b1 = typedArrayObtainStyledAttributes.getInteger(3, this.b1);
        this.b2 = typedArrayObtainStyledAttributes.getInteger(4, this.b2);
        this.b3 = typedArrayObtainStyledAttributes.getInteger(5, this.b3);
        this.mOffset = typedArrayObtainStyledAttributes.getInteger(11, this.mOffset);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.mStraightLinePaint = paint;
        paint.setAntiAlias(true);
        this.mStraightLinePaint.setColor(getResources().getColor(R.color.colorLine));
        this.mStraightLinePaint.setStyle(Paint.Style.STROKE);
        this.mStraightLinePaint.setStrokeWidth(this.mlineStrokeWidth);
        Paint paint2 = new Paint();
        this.mCurveLine = paint2;
        paint2.setAntiAlias(true);
        this.mCurveLine.setColor(SupportMenu.CATEGORY_MASK);
        this.mCurveLine.setStyle(Paint.Style.STROKE);
        this.mCurveLine.setStrokeWidth(this.mCurvelineStrokeWidth);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.mMeasureWidth, this.mMeasureHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight / 2);
        float f = this.mScale;
        canvas.scale(f, -f);
        float f2 = this.a1;
        int i = this.b1;
        int i2 = this.mLongAxis;
        int i3 = this.radar4;
        float ovalX = getOvalX(f2, i, i2 + ((i3 * 150) / 160), this.mShortAxis + ((i3 * 110) / 160));
        float y = getY(this.a1, this.b1, ovalX);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float f3 = this.a2;
        int i4 = this.b2;
        int i5 = this.mLongAxis;
        int i6 = this.radar4;
        float ovalX2 = getOvalX(f3, i4, i5 + ((i6 * 150) / 160), this.mShortAxis + ((i6 * 110) / 160));
        float y2 = getY(this.a2, this.b2, ovalX2);
        Path path = new Path();
        path.moveTo(ovalX2, y2);
        int i7 = (int) ovalX2;
        while (true) {
            float f4 = i7;
            if (f4 >= ovalX) {
                break;
            }
            int i8 = this.mLongAxis;
            int i9 = this.radar4;
            path.lineTo(f4, getOvalY(i8 + ((i9 * 150) / 160), this.mShortAxis + ((i9 * 110) / 160), f4));
            i7++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar4));
        canvas.drawPath(path, this.mCurveLine);
        float f5 = this.a2;
        int i10 = this.b2;
        int i11 = this.mLongAxis;
        int i12 = this.radar3;
        float ovalX3 = getOvalX(f5, i10, i11 + ((i12 * 150) / 160), this.mShortAxis + ((i12 * 110) / 160));
        float y3 = getY(this.a2, this.b2, ovalX3);
        int i13 = this.mLongAxis;
        int i14 = this.radar3;
        float ovalY = getOvalY(i13 + ((i14 * 150) / 160), this.mShortAxis + ((i14 * 110) / 160), 0.0f);
        Path path2 = new Path();
        path2.moveTo(0.0f, ovalY);
        int i15 = 1;
        while (true) {
            float f6 = i15;
            if (f6 >= ovalX3) {
                break;
            }
            int i16 = this.mLongAxis;
            int i17 = this.radar3;
            path2.lineTo(f6, getOvalY(i16 + ((i17 * 150) / 160), this.mShortAxis + ((i17 * 110) / 160), f6));
            i15++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar3));
        canvas.drawPath(path2, this.mCurveLine);
        canvas.drawLine(ovalX2, y2, ovalX3, y3, this.mStraightLinePaint);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#11233D"), Shader.TileMode.MIRROR));
        canvas.drawLine(0.0f, this.b1, ovalX, y, this.mStraightLinePaint);
        canvas.restore();
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight / 2);
        float f7 = this.mScale;
        canvas.scale(-f7, -f7);
        float f8 = this.a1;
        int i18 = this.b1;
        int i19 = this.mLongAxis;
        int i20 = this.radar1;
        float ovalX4 = getOvalX(f8, i18, i19 + ((i20 * 150) / 160), this.mShortAxis + ((i20 * 110) / 160));
        float y4 = getY(this.a1, this.b1, ovalX4);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float f9 = this.a2;
        int i21 = this.b2;
        int i22 = this.mLongAxis;
        int i23 = this.radar1;
        float ovalX5 = getOvalX(f9, i21, i22 + ((i23 * 150) / 160), this.mShortAxis + ((i23 * 110) / 160));
        float y5 = getY(this.a2, this.b2, ovalX5);
        Path path3 = new Path();
        path3.moveTo(ovalX5, y5);
        int i24 = (int) ovalX5;
        while (true) {
            float f10 = i24;
            if (f10 >= ovalX4) {
                break;
            }
            int i25 = this.mLongAxis;
            int i26 = this.radar1;
            path3.lineTo(f10, getOvalY(i25 + ((i26 * 150) / 160), this.mShortAxis + ((i26 * 110) / 160), f10));
            i24++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar1));
        canvas.drawPath(path3, this.mCurveLine);
        float f11 = this.a2;
        int i27 = this.b2;
        int i28 = this.mLongAxis;
        int i29 = this.radar2;
        float ovalX6 = getOvalX(f11, i27, i28 + ((i29 * 150) / 160), this.mShortAxis + ((i29 * 110) / 160));
        float y6 = getY(this.a2, this.b2, ovalX6);
        int i30 = this.mLongAxis;
        int i31 = this.radar2;
        float ovalY2 = getOvalY(i30 + ((i31 * 150) / 160), this.mShortAxis + ((i31 * 110) / 160), 0.0f);
        Path path4 = new Path();
        path4.moveTo(0.0f, ovalY2);
        int i32 = 1;
        while (true) {
            float f12 = i32;
            if (f12 < ovalX6) {
                int i33 = this.mLongAxis;
                int i34 = this.radar2;
                path4.lineTo(f12, getOvalY(i33 + ((i34 * 150) / 160), this.mShortAxis + ((i34 * 110) / 160), f12));
                i32++;
            } else {
                this.mCurveLine.setColor(getPaintColor(this.radar2));
                canvas.drawPath(path4, this.mCurveLine);
                canvas.drawLine(ovalX5, y5, ovalX6, y6, this.mStraightLinePaint);
                canvas.drawLine(0.0f, ovalY, 0.0f, ovalY2, this.mStraightLinePaint);
                this.mStraightLinePaint.setShader(new LinearGradient(ovalX4, y4, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#11233D"), Shader.TileMode.MIRROR));
                canvas.drawLine(0.0f, this.b1, ovalX4, y4, this.mStraightLinePaint);
                canvas.restore();
                return;
            }
        }
    }

    public int getPaintColor(int i) {
        this.mCurveLine.setStrokeWidth(this.mCurvelineStrokeWidth);
        if (i <= 32) {
            return SupportMenu.CATEGORY_MASK;
        }
        if (i > 32 && i <= 64) {
            return getResources().getColor(R.color.colorLineO);
        }
        if (i > 64 && i <= 96) {
            return getResources().getColor(R.color.colorLiney);
        }
        if (i > 96 && i <= 128) {
            return getResources().getColor(R.color.colorLiney);
        }
        if (i > 128 && i < 160) {
            return getResources().getColor(R.color.colorLiney);
        }
        this.mCurveLine.setStrokeWidth(this.mlineStrokeWidth);
        return getResources().getColor(R.color.colorLine);
    }

    public void setRadar(int i, int i2, int i3, int i4) {
        this.radar1 = i;
        this.radar2 = i2;
        this.radar3 = i3;
        this.radar4 = i4;
        postInvalidate();
    }

    public float getOvalX(float f, int i, int i2, int i3) {
        double d = i2;
        double dPow = ((double) (i * f)) * Math.pow(d, 2.0d);
        double d2 = i3;
        double dPow2 = Math.pow(d2, 2.0d) + (Math.pow(f, 2.0d) * Math.pow(d, 2.0d));
        double d3 = dPow / dPow2;
        return (float) (Math.abs(Math.sqrt((((Math.pow(d, 2.0d) * Math.pow(d2, 2.0d)) - (Math.pow(d, 2.0d) * Math.pow(i, 2.0d))) / dPow2) + Math.pow(d3, 2.0d))) - d3);
    }

    public float getOvalY(int i, int i2, float f) {
        return (float) Math.sqrt((1.0d - (Math.pow(f, 2.0d) / Math.pow(i, 2.0d))) * Math.pow(i2, 2.0d));
    }
}
