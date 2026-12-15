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
public class RadarViewUpNew extends RadarViewUpO {
    private int mHeight;
    private int mMeasureHeight;
    private int mMeasureWidth;
    private float mScaleX;
    private float mScaleY;
    private int mWidth;

    public RadarViewUpNew(Context context) {
        super(context);
        this.mHeight = EventUtils.CARTYPE_GM_S;
        this.mWidth = 420;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    public RadarViewUpNew(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHeight = EventUtils.CARTYPE_GM_S;
        this.mWidth = 420;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    public RadarViewUpNew(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mHeight = EventUtils.CARTYPE_GM_S;
        this.mWidth = 420;
        this.mScaleY = 1.0f;
        this.mScaleX = 1.0f;
        this.mMeasureWidth = 0;
        this.mMeasureHeight = 0;
    }

    @Override // com.szchoiceway.view.RadarViewUpO, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mMeasureWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.mMeasureHeight = size;
        this.mScaleX = (this.mMeasureWidth * 1.0f) / this.mWidth;
        this.mScaleY = (size * 1.0f) / this.mHeight;
    }

    @Override // com.szchoiceway.view.RadarViewUpO, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight);
        canvas.scale(this.mScaleX, -this.mScaleY);
        float ovalX = getOvalX(this.a1, this.b1, this.mLongAxis + ((this.radar4 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar4 * 110) / EventUtils.CARTYPE_K5_HI));
        float y = getY(this.a1, this.b1, ovalX);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float ovalX2 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar4 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar4 * 110) / EventUtils.CARTYPE_K5_HI));
        float y2 = getY(this.a2, this.b2, ovalX2);
        Path path = new Path();
        path.moveTo(ovalX2, y2);
        int i = (int) ovalX2;
        while (true) {
            float f = i;
            if (f >= ovalX) {
                break;
            }
            path.lineTo(f, getOvalY(this.mLongAxis + ((this.radar4 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar4 * 110) / EventUtils.CARTYPE_K5_HI), f));
            i++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar4));
        canvas.drawPath(path, this.mCurveLine);
        float ovalX3 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar3 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar3 * 110) / EventUtils.CARTYPE_K5_HI));
        float y3 = getY(this.a2, this.b2, ovalX3);
        float ovalY = getOvalY(this.mLongAxis + ((this.radar3 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar3 * 110) / EventUtils.CARTYPE_K5_HI), 0.0f);
        Path path2 = new Path();
        path2.moveTo(0.0f, ovalY);
        int i2 = 1;
        while (true) {
            float f2 = i2;
            if (f2 >= ovalX3) {
                break;
            }
            path2.lineTo(f2, getOvalY(this.mLongAxis + ((this.radar3 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar3 * 110) / EventUtils.CARTYPE_K5_HI), f2));
            i2++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar3));
        canvas.drawPath(path2, this.mCurveLine);
        canvas.drawLine(ovalX2, y2, ovalX3, y3, this.mStraightLinePaint);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#11233D"), Shader.TileMode.MIRROR));
        canvas.drawLine(0.0f, this.b1, ovalX, y, this.mStraightLinePaint);
        canvas.restore();
        canvas.save();
        canvas.translate(this.mMeasureWidth / 2, this.mMeasureHeight);
        canvas.scale(-this.mScaleX, -this.mScaleY);
        float ovalX4 = getOvalX(this.a1, this.b1, this.mLongAxis + ((this.radar1 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar1 * 110) / EventUtils.CARTYPE_K5_HI));
        float y4 = getY(this.a1, this.b1, ovalX4);
        this.mStraightLinePaint.setShader(new LinearGradient(ovalX, y, 0.0f, this.b1, Color.parseColor("#646D78"), Color.parseColor("#646D78"), Shader.TileMode.MIRROR));
        float ovalX5 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar1 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar1 * 110) / EventUtils.CARTYPE_K5_HI));
        float y5 = getY(this.a2, this.b2, ovalX5);
        Path path3 = new Path();
        path3.moveTo(ovalX5, y5);
        int i3 = (int) ovalX5;
        while (true) {
            float f3 = i3;
            if (f3 >= ovalX4) {
                break;
            }
            path3.lineTo(f3, getOvalY(this.mLongAxis + ((this.radar1 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar1 * 110) / EventUtils.CARTYPE_K5_HI), f3));
            i3++;
        }
        this.mCurveLine.setColor(getPaintColor(this.radar1));
        canvas.drawPath(path3, this.mCurveLine);
        float ovalX6 = getOvalX(this.a2, this.b2, this.mLongAxis + ((this.radar2 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar2 * 110) / EventUtils.CARTYPE_K5_HI));
        float y6 = getY(this.a2, this.b2, ovalX6);
        float ovalY2 = getOvalY(this.mLongAxis + ((this.radar2 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar2 * 110) / EventUtils.CARTYPE_K5_HI), 0.0f);
        Path path4 = new Path();
        path4.moveTo(0.0f, ovalY2);
        int i4 = 1;
        while (true) {
            float f4 = i4;
            if (f4 < ovalX6) {
                path4.lineTo(f4, getOvalY(this.mLongAxis + ((this.radar2 * EventUtils.CARTYPE_ZHIPAO) / EventUtils.CARTYPE_K5_HI), this.mShortAxis + ((this.radar2 * 110) / EventUtils.CARTYPE_K5_HI), f4));
                i4++;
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

    @Override // com.szchoiceway.view.RadarViewUpO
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
