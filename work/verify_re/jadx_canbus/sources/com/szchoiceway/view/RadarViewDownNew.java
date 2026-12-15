package com.szchoiceway.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes2.dex */
public class RadarViewDownNew extends RadarViewDownO {
    private int mHeight;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private float mScaleX;
    private float mScaleY;
    private int mWidth;

    public RadarViewDownNew(Context context) {
        super(context);
        this.mHeight = EventUtils.CARTYPE_MASERATI_QUATTROPORTE;
        this.mWidth = 400;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    public RadarViewDownNew(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHeight = EventUtils.CARTYPE_MASERATI_QUATTROPORTE;
        this.mWidth = 400;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    public RadarViewDownNew(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mHeight = EventUtils.CARTYPE_MASERATI_QUATTROPORTE;
        this.mWidth = 400;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    @Override // com.szchoiceway.view.RadarViewDownO, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mMeasureWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.mMeasureHeight = size;
        this.mScaleX = (this.mMeasureWidth * 1.0f) / this.mWidth;
        this.mScaleY = (size * 1.0f) / this.mHeight;
    }

    @Override // com.szchoiceway.view.RadarViewDownO, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, 0.0f);
        canvas.scale(this.mScaleX, this.mScaleY);
        float ovalX = getOvalX(this.a1, this.b1, this.mLongAxis + ((this.radar4 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar4) - (33.0f - (((this.radar4 * 3) * 1.0f) / 80.0f));
        float y = getY(this.a1, this.b1, ovalX);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float ovalX2 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar4 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar4);
        float y2 = getY(this.a2, this.b2, ovalX2);
        Path path = new Path();
        path.moveTo(ovalX2, y2);
        path.quadTo((((this.radar4 * 8) * 1.0f) / 16.0f) + ovalX2 + 30.0f, y2 - ((((this.radar4 * 3) * 1.0f) / 20.0f) + 8.0f), ovalX, y);
        this.mCurveLine.setColor(getPaintColor(this.radar4));
        canvas.drawPath(path, this.mCurveLine);
        float ovalX3 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar3 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar3);
        float y3 = getY(this.a2, this.b2, ovalX3);
        float ovalY = getOvalY(this.mLongAxis + ((this.radar3 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar3, 0.0f);
        Path path2 = new Path();
        path2.moveTo(0.0f, ovalY);
        int i = 1;
        while (true) {
            float f = i;
            if (f >= ovalX3) {
                break;
            }
            path2.lineTo(f, getOvalY(this.mLongAxis + ((this.radar3 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar3, f));
            i++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar3));
        canvas.drawPath(path2, this.mCurveLine);
        canvas.drawLine(ovalX2, y2, ovalX3, y3, this.mStraightLinePaint);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#11233D"), Shader.TileMode.MIRROR));
        canvas.drawLine(0.0f, this.b1, ovalX, y, this.mStraightLinePaint);
        canvas.restore();
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, 0.0f);
        canvas.scale(-this.mScaleX, this.mScaleY);
        float ovalX4 = getOvalX(this.a1, this.b1, this.mLongAxis + ((this.radar1 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar1) - (33.0f - (((this.radar4 * 3) * 1.0f) / 80.0f));
        float y4 = getY(this.a1, this.b1, ovalX4);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float ovalX5 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar1 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar1);
        float y5 = getY(this.a2, this.b2, ovalX5);
        Path path3 = new Path();
        path3.moveTo(ovalX5, y5);
        path3.quadTo((((this.radar1 * 8) * 1.0f) / 16.0f) + ovalX5 + 30.0f, y5 - ((((this.radar1 * 3) * 1.0f) / 20.0f) + 8.0f), ovalX4, y4);
        this.mCurveLine.setColor(getPaintColor(this.radar1));
        canvas.drawPath(path3, this.mCurveLine);
        float ovalX6 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar2 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar2);
        float y6 = getY(this.a2, this.b2, ovalX6);
        float ovalY2 = getOvalY(this.mLongAxis + ((this.radar2 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar2, 0.0f);
        Path path4 = new Path();
        path4.moveTo(0.0f, ovalY2);
        int i2 = 1;
        while (true) {
            float f2 = i2;
            if (f2 < ovalX6) {
                path4.lineTo(f2, getOvalY(this.mLongAxis + ((this.radar2 * 120) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + this.radar2, f2));
                i2++;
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

    @Override // com.szchoiceway.view.RadarViewDownO
    public void setRadar(int r1, int r2, int r3, int r4) {
        if (r1 <= 10) {
            r1 = 10;
        }
        this.radar1 = r1;
        if (r2 <= 10) {
            r2 = 10;
        }
        this.radar2 = r2;
        if (r3 <= 10) {
            r3 = 10;
        }
        this.radar3 = r3;
        if (r4 <= 10) {
            r4 = 10;
        }
        this.radar4 = r4;
        postInvalidate();
    }
}
