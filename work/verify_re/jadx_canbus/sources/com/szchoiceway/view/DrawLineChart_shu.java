package com.szchoiceway.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class DrawLineChart_shu extends View {
    private static final String TAG = "DrawLineChart";
    private float mBrokenLineBottom;
    private int mBrokenLineColor;
    private float mBrokenLineLeft;
    private Paint mBrokenLinePaint;
    private float mBrokenLineTop;
    private float mBrokenLineWidth;
    private float mBrokenLinerRight;
    private float mNeedDrawHeight;
    private float mNeedDrawWidth;
    public Point[] mPoints;
    private int mViewHeight;
    private int mViewWidth;
    private boolean post;
    private float[] tempData;
    private final Handler tickHandler;
    private final Runnable tickRunnable;
    public float[] value;
    public float[] value_last;

    public int getViewHeight() {
        return this.mViewHeight;
    }

    private int dip2px(float dipValue) {
        return (int) ((dipValue * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public DrawLineChart_shu(Context context) {
        super(context);
        this.mBrokenLineLeft = dip2px(0.0f);
        this.mBrokenLineTop = dip2px(0.0f);
        this.mBrokenLineBottom = dip2px(0.0f);
        this.mBrokenLinerRight = dip2px(0.0f);
        this.value = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.value_last = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mBrokenLineColor = -16711936;
        this.mBrokenLineWidth = 4.0f;
        this.tickHandler = new Handler();
        this.post = false;
        this.tickRunnable = new Runnable() { // from class: com.szchoiceway.view.DrawLineChart_shu.1
            @Override // java.lang.Runnable
            public void run() {
                if (DrawLineChart_shu.this.post) {
                    DrawLineChart_shu.this.postInvalidate();
                    DrawLineChart_shu.this.tickHandler.postDelayed(DrawLineChart_shu.this.tickRunnable, 0L);
                } else {
                    DrawLineChart_shu.this.stop();
                }
            }
        };
        initPaint();
    }

    public DrawLineChart_shu(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mBrokenLineLeft = dip2px(0.0f);
        this.mBrokenLineTop = dip2px(0.0f);
        this.mBrokenLineBottom = dip2px(0.0f);
        this.mBrokenLinerRight = dip2px(0.0f);
        this.value = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.value_last = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mBrokenLineColor = -16711936;
        this.mBrokenLineWidth = 4.0f;
        this.tickHandler = new Handler();
        this.post = false;
        this.tickRunnable = new Runnable() { // from class: com.szchoiceway.view.DrawLineChart_shu.1
            @Override // java.lang.Runnable
            public void run() {
                if (DrawLineChart_shu.this.post) {
                    DrawLineChart_shu.this.postInvalidate();
                    DrawLineChart_shu.this.tickHandler.postDelayed(DrawLineChart_shu.this.tickRunnable, 0L);
                } else {
                    DrawLineChart_shu.this.stop();
                }
            }
        };
        initPaint();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mViewHeight = getMeasuredHeight();
        this.mViewWidth = getMeasuredWidth();
        initNeedDrawWidthAndHeight();
    }

    private void initNeedDrawWidthAndHeight() {
        this.mNeedDrawWidth = (this.mViewWidth - this.mBrokenLineLeft) - this.mBrokenLinerRight;
        this.mNeedDrawHeight = (this.mViewHeight - this.mBrokenLineTop) - this.mBrokenLineBottom;
    }

    private void initPaint() {
        if (this.mBrokenLinePaint == null) {
            Paint paint = new Paint();
            this.mBrokenLinePaint = paint;
            initPaint(paint);
            this.mBrokenLinePaint.setPathEffect(new CornerPathEffect(20.0f));
        }
        this.mBrokenLinePaint.setStrokeWidth(this.mBrokenLineWidth);
        this.mBrokenLinePaint.setColor(this.mBrokenLineColor);
    }

    private void initPaint(Paint paint) {
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPoints = getPoints(this.value, this.mNeedDrawWidth, this.mNeedDrawHeight, 200.0f, 0.0f, this.mBrokenLineTop, this.mBrokenLineLeft);
        DrawLine(canvas);
    }

    public void DrawLine(Canvas canvas) {
        Path path = new Path();
        int i = 0;
        while (true) {
            Point[] pointArr = this.mPoints;
            if (i < pointArr.length) {
                Point point = pointArr[i];
                if (i == 0) {
                    path.moveTo(point.x, point.y);
                } else {
                    path.lineTo(point.x, point.y);
                }
                i++;
            } else {
                canvas.drawPath(path, this.mBrokenLinePaint);
                this.value_last = this.value;
                return;
            }
        }
    }

    public Point[] getPoints(float[] values, float height, float width, float max, float min, float left, float top) {
        float length = width / (values.length - 1);
        Point[] pointArr = new Point[values.length];
        for (int i = 0; i < values.length; i++) {
            pointArr[i] = new Point((int) ((height + top) - ((float) (((double) (values[i] - min)) / (((double) max) / ((double) height))))), (int) ((i * length) + left));
        }
        return pointArr;
    }

    public void setValue(float[] value) {
        this.value = value;
        this.tempData = this.value_last;
        start();
    }

    void start() {
        this.post = true;
        this.tickHandler.removeCallbacks(this.tickRunnable);
        this.tickHandler.postDelayed(this.tickRunnable, 0L);
    }

    void stop() {
        this.post = false;
        Log.i(TAG, "stop: ");
        this.tickHandler.removeCallbacks(this.tickRunnable);
    }
}
