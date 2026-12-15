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
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes2.dex */
public class RadarViewDownO extends View {
    public float a1;
    public float a2;
    public float a3;
    public int b1;
    public int b2;
    public int b3;
    public float mControlOffsetX;
    public float mControlOffsetY;
    public Paint mCurveLine;
    private int mCurvelineStrokeWidth;
    public int mLongAxis;
    private int mLongAxis1;
    private int mMaxRadarProgress;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private int mOffset;
    private float mScale;
    public int mShortAxis;
    private int mShortAxis1;
    public Paint mStraightLinePaint;
    private int mlineStrokeWidth;
    public int radar1;
    public int radar2;
    public int radar3;
    public int radar4;
    public int x;

    public float getY(float a, int b, float x) {
        return (a * x) + b;
    }

    public RadarViewDownO(Context context) {
        super(context);
        this.mLongAxis = 145;
        this.mShortAxis = 60;
        this.mLongAxis1 = 250;
        this.mShortAxis1 = 71;
        this.mMaxRadarProgress = EventUtils.CARTYPE_K5_HI;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = EventUtils.CARTYPE_GM_S;
        this.x = EventUtils.CARTYPE_K5_HI;
        this.a1 = 0.76f;
        this.a2 = 3.0f;
        this.a3 = -4.0f;
        this.b1 = -40;
        this.b2 = -70;
        this.b3 = EventUtils.CARTYPE_Xtrail_OLD;
        this.radar1 = EventUtils.CARTYPE_K5_HI;
        this.radar2 = EventUtils.CARTYPE_K5_HI;
        this.radar3 = EventUtils.CARTYPE_K5_HI;
        this.radar4 = EventUtils.CARTYPE_K5_HI;
        this.mControlOffsetX = 80.0f;
        this.mControlOffsetY = 30.0f;
    }

    public RadarViewDownO(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mLongAxis = 145;
        this.mShortAxis = 60;
        this.mLongAxis1 = 250;
        this.mShortAxis1 = 71;
        this.mMaxRadarProgress = EventUtils.CARTYPE_K5_HI;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = EventUtils.CARTYPE_GM_S;
        this.x = EventUtils.CARTYPE_K5_HI;
        this.a1 = 0.76f;
        this.a2 = 3.0f;
        this.a3 = -4.0f;
        this.b1 = -40;
        this.b2 = -70;
        this.b3 = EventUtils.CARTYPE_Xtrail_OLD;
        this.radar1 = EventUtils.CARTYPE_K5_HI;
        this.radar2 = EventUtils.CARTYPE_K5_HI;
        this.radar3 = EventUtils.CARTYPE_K5_HI;
        this.radar4 = EventUtils.CARTYPE_K5_HI;
        this.mControlOffsetX = 80.0f;
        this.mControlOffsetY = 30.0f;
        init(context, attrs);
    }

    public RadarViewDownO(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mLongAxis = 145;
        this.mShortAxis = 60;
        this.mLongAxis1 = 250;
        this.mShortAxis1 = 71;
        this.mMaxRadarProgress = EventUtils.CARTYPE_K5_HI;
        this.mMeasureHeight = 600;
        this.mMeasureWidth = 600;
        this.mlineStrokeWidth = 3;
        this.mCurvelineStrokeWidth = 6;
        this.mScale = 1.0f;
        this.mOffset = EventUtils.CARTYPE_GM_S;
        this.x = EventUtils.CARTYPE_K5_HI;
        this.a1 = 0.76f;
        this.a2 = 3.0f;
        this.a3 = -4.0f;
        this.b1 = -40;
        this.b2 = -70;
        this.b3 = EventUtils.CARTYPE_Xtrail_OLD;
        this.radar1 = EventUtils.CARTYPE_K5_HI;
        this.radar2 = EventUtils.CARTYPE_K5_HI;
        this.radar3 = EventUtils.CARTYPE_K5_HI;
        this.radar4 = EventUtils.CARTYPE_K5_HI;
        this.mControlOffsetX = 80.0f;
        this.mControlOffsetY = 30.0f;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RadarViewDown);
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
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.mMeasureWidth, this.mMeasureHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight / 2);
        float f = this.mScale;
        canvas.scale(f, f);
        float f2 = this.a1;
        int i = this.b1;
        int i2 = this.mLongAxis;
        int i3 = this.radar4;
        float ovalX = getOvalX(f2, i, i2 + ((i3 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i3) - (33.0f - (((this.radar4 * 3) * 1.0f) / 80.0f));
        float y = getY(this.a1, this.b1, ovalX);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float f3 = this.a2;
        int i4 = this.b2;
        int i5 = this.mLongAxis;
        int i6 = this.radar4;
        float ovalX2 = getOvalX(f3, i4, i5 + ((i6 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i6);
        float y2 = getY(this.a2, this.b2, ovalX2);
        Path path = new Path();
        path.moveTo(ovalX2, y2);
        int i7 = this.radar4;
        path.quadTo((((i7 * 8) * 1.0f) / 16.0f) + ovalX2 + 30.0f, y2 - ((((i7 * 3) * 1.0f) / 20.0f) + 8.0f), ovalX, y);
        this.mCurveLine.setColor(getPaintColor(this.radar4));
        canvas.drawPath(path, this.mCurveLine);
        float f4 = this.a2;
        int i8 = this.b2;
        int i9 = this.mLongAxis;
        int i10 = this.radar3;
        float ovalX3 = getOvalX(f4, i8, i9 + ((i10 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i10);
        float y3 = getY(this.a2, this.b2, ovalX3);
        int i11 = this.mLongAxis;
        int i12 = this.radar3;
        float ovalY = getOvalY(i11 + ((i12 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i12, 0.0f);
        Path path2 = new Path();
        path2.moveTo(0.0f, ovalY);
        int i13 = 1;
        while (true) {
            float f5 = i13;
            if (f5 >= ovalX3) {
                break;
            }
            int i14 = this.mLongAxis;
            int i15 = this.radar3;
            path2.lineTo(f5, getOvalY(i14 + ((i15 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i15, f5));
            i13++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar3));
        canvas.drawPath(path2, this.mCurveLine);
        canvas.drawLine(ovalX2, y2, ovalX3, y3, this.mStraightLinePaint);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#11233D"), Shader.TileMode.MIRROR));
        canvas.drawLine(0.0f, this.b1, ovalX, y, this.mStraightLinePaint);
        canvas.restore();
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight / 2);
        float f6 = this.mScale;
        canvas.scale(-f6, f6);
        float f7 = this.a1;
        int i16 = this.b1;
        int i17 = this.mLongAxis;
        int i18 = this.radar1;
        float ovalX4 = getOvalX(f7, i16, i17 + ((i18 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i18) - (33.0f - (((this.radar4 * 3) * 1.0f) / 80.0f));
        float y4 = getY(this.a1, this.b1, ovalX4);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float f8 = this.a2;
        int i19 = this.b2;
        int i20 = this.mLongAxis;
        int i21 = this.radar1;
        float ovalX5 = getOvalX(f8, i19, i20 + ((i21 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i21);
        float y5 = getY(this.a2, this.b2, ovalX5);
        Path path3 = new Path();
        path3.moveTo(ovalX5, y5);
        int i22 = this.radar1;
        path3.quadTo((((i22 * 8) * 1.0f) / 16.0f) + ovalX5 + 30.0f, y5 - ((((i22 * 3) * 1.0f) / 20.0f) + 8.0f), ovalX4, y4);
        this.mCurveLine.setColor(getPaintColor(this.radar1));
        canvas.drawPath(path3, this.mCurveLine);
        float f9 = this.a2;
        int i23 = this.b2;
        int i24 = this.mLongAxis;
        int i25 = this.radar2;
        float ovalX6 = getOvalX(f9, i23, i24 + ((i25 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i25);
        float y6 = getY(this.a2, this.b2, ovalX6);
        int i26 = this.mLongAxis;
        int i27 = this.radar2;
        float ovalY2 = getOvalY(i26 + ((i27 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i27, 0.0f);
        Path path4 = new Path();
        path4.moveTo(0.0f, ovalY2);
        int i28 = 1;
        while (true) {
            float f10 = i28;
            if (f10 < ovalX6) {
                int i29 = this.mLongAxis;
                int i30 = this.radar2;
                path4.lineTo(f10, getOvalY(i29 + ((i30 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + i30, f10));
                i28++;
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

    public int getPaintColor(int r) {
        this.mCurveLine.setStrokeWidth(this.mCurvelineStrokeWidth);
        if (r <= 32) {
            return SupportMenu.CATEGORY_MASK;
        }
        if (r > 32 && r <= 64) {
            return getResources().getColor(R.color.colorLineO);
        }
        if (r > 64 && r <= 96) {
            return getResources().getColor(R.color.colorLiney);
        }
        if (r > 96 && r <= 128) {
            return getResources().getColor(R.color.colorLiney);
        }
        if (r > 128 && r < 160) {
            return getResources().getColor(R.color.colorLiney);
        }
        this.mCurveLine.setStrokeWidth(this.mlineStrokeWidth);
        return getResources().getColor(R.color.colorLine);
    }

    public void setRadar(int r1, int r2, int r3, int r4) {
        this.radar1 = r1;
        this.radar2 = r2;
        this.radar3 = r3;
        this.radar4 = r4;
        postInvalidate();
    }

    public float getOvalX(float a, int b, int c, int d) {
        double d2 = c;
        double dPow = ((double) (b * a)) * Math.pow(d2, 2.0d);
        double d3 = d;
        double dPow2 = Math.pow(d3, 2.0d) + (Math.pow(a, 2.0d) * Math.pow(d2, 2.0d));
        double d4 = dPow / dPow2;
        return (float) (Math.abs(Math.sqrt((((Math.pow(d2, 2.0d) * Math.pow(d3, 2.0d)) - (Math.pow(d2, 2.0d) * Math.pow(b, 2.0d))) / dPow2) + Math.pow(d4, 2.0d))) - d4);
    }

    public float getOvalY(int c, int d, float x) {
        return (float) Math.sqrt((1.0d - (Math.pow(x, 2.0d) / Math.pow(c, 2.0d))) * Math.pow(d, 2.0d));
    }
}
