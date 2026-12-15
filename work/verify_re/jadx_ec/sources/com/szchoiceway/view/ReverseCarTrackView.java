package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.szchoiceway.eventcenter.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ReverseCarTrackView extends View {
    public static final int ANGLE_MAX_VALUE = 40;
    public static final int ANGLE_MIN_VALUE = -40;
    public static final int LEVEL_DATA_LEFT = -10;
    public static final int LEVEL_DATA_MIDDLE = 0;
    public static final int LEVEL_DATA_RIGHT = 10;
    private static final int colorTrack = -1537204;
    private static final int midColor = -16741556;
    private int Distance;
    private int Num;
    int canvasRotate;
    float cc;
    float dd;
    int firstP;
    private boolean isHide;
    private int mAngel;
    private boolean mCaliTrackShow;
    private int mCalibration;
    int mCameraAngle;
    private double[] mFlagScale;
    private int mFlagWidth;
    public int mScreenHeight;
    public int mScreenWidth;
    private int mtotalPoint;
    private Install_ParameterTdef param;
    private int pointCount;
    int xOffset;
    int xOffsetR;
    private static List<XYpoint> xylistLeft = new ArrayList();
    private static List<XYpoint> xylistRight = new ArrayList();
    private static double PI = 3.1415926535897d;
    private static int Video_N = 0;
    private static int Video_P = 1;
    private static int Video_MAX = 2;
    private static Paint revFlagColor = new Paint();
    private static Paint revTrackColor = new Paint();
    private static Paint revMidColor = new Paint();
    public static int mScreenYBias = 28;

    private float ccc(int i) {
        return i;
    }

    public ReverseCarTrackView(Context context) {
        super(context);
        this.param = new Install_ParameterTdef();
        this.Distance = 500;
        this.Num = 51;
        this.mAngel = 0;
        this.mCalibration = 0;
        this.mScreenHeight = 880;
        this.mScreenWidth = 1080;
        this.mCaliTrackShow = true;
        this.mFlagWidth = 80;
        this.mFlagScale = new double[]{1.0d, 0.8d, 0.64d, 0.512d, 0.4d, 0.32d, 0.32d, 0.32d, 0.32d, 0.32d};
        this.pointCount = (51 - 1) / (500 / 50);
        this.mtotalPoint = (500 / 100) + 1;
        this.mCameraAngle = 65;
        this.cc = 2.4f;
        this.dd = 3.5f;
        this.xOffset = 20;
        this.xOffsetR = -20;
        this.firstP = 10;
        this.canvasRotate = 0;
        initData();
        initPaint();
    }

    public ReverseCarTrackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.param = new Install_ParameterTdef();
        this.Distance = 500;
        this.Num = 51;
        this.mAngel = 0;
        this.mCalibration = 0;
        this.mScreenHeight = 880;
        this.mScreenWidth = 1080;
        this.mCaliTrackShow = true;
        this.mFlagWidth = 80;
        this.mFlagScale = new double[]{1.0d, 0.8d, 0.64d, 0.512d, 0.4d, 0.32d, 0.32d, 0.32d, 0.32d, 0.32d};
        this.pointCount = (51 - 1) / (500 / 50);
        this.mtotalPoint = (500 / 100) + 1;
        this.mCameraAngle = 65;
        this.cc = 2.4f;
        this.dd = 3.5f;
        this.xOffset = 20;
        this.xOffsetR = -20;
        this.firstP = 10;
        this.canvasRotate = 0;
        init(context, attributeSet);
        initData();
        initPaint();
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ReverseTrack);
        this.mAngel = typedArrayObtainStyledAttributes.getInt(8, this.mAngel);
        this.mCalibration = typedArrayObtainStyledAttributes.getInt(9, this.mCalibration);
        this.mCaliTrackShow = typedArrayObtainStyledAttributes.getBoolean(10, this.mCaliTrackShow);
        this.mScreenHeight = typedArrayObtainStyledAttributes.getInt(5, this.mScreenHeight);
        this.mScreenWidth = typedArrayObtainStyledAttributes.getInt(6, this.mScreenWidth);
        this.mCameraAngle = typedArrayObtainStyledAttributes.getInt(1, this.mCameraAngle);
        this.cc = typedArrayObtainStyledAttributes.getFloat(0, this.cc);
        Log.i("TAG", "initcc: " + this.cc);
        this.dd = typedArrayObtainStyledAttributes.getFloat(2, this.dd);
        int i = typedArrayObtainStyledAttributes.getInt(7, this.xOffset);
        this.xOffset = i;
        this.xOffsetR = -i;
        this.canvasRotate = typedArrayObtainStyledAttributes.getInt(4, this.canvasRotate);
        this.firstP = typedArrayObtainStyledAttributes.getInt(3, this.firstP);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(0.0f, -50.0f);
        canvas.rotate(this.canvasRotate);
        if (canvas.isHardwareAccelerated()) {
            setLayerType(1, null);
        }
        onDrawUIFinal(canvas);
        canvas.restore();
    }

    private void onDrawUIFinal(Canvas canvas) {
        GetXYListFinal(this.Distance, this.Num, this.mAngel, this.param, canvas);
    }

    private void initPaint() {
        revFlagColor.setColor(colorTrack);
        revFlagColor.setStrokeWidth(4.0f);
        revFlagColor.setAntiAlias(true);
        revTrackColor.setColor(colorTrack);
        revTrackColor.setStrokeWidth(6.0f);
        revTrackColor.setAntiAlias(true);
        revTrackColor.setStyle(Paint.Style.STROKE);
        revMidColor.setColor(midColor);
        revMidColor.setStrokeWidth(4.0f);
        revMidColor.setAntiAlias(true);
    }

    public void setHide(boolean z) {
        this.isHide = z;
    }

    public void initData2() {
        this.xOffset = 88;
        this.xOffsetR = -88;
        this.param.sH = this.mScreenHeight;
        this.param.sW = this.mScreenWidth;
        this.param.format = Video_P;
        this.param.fu = 0.4d;
        this.param.camera_high = 60.0d;
        this.param.camera_high_h = 10.0d;
        this.param.camera_angle = 65.0d;
        this.param.L = 270.0d;
        this.param.D = 60.0d;
        this.param.d = this.mCalibration;
        this.param.W = 150.0d;
    }

    public class XYpoint {
        boolean valid;
        public double x;
        public double y;

        public XYpoint() {
        }
    }

    public class Install_ParameterTdef {
        double D;
        double L;
        double W;
        double camera_angle;
        double camera_high;
        double camera_high_h;
        double d;
        int format;
        double fu;
        int sH;
        int sW;

        public Install_ParameterTdef() {
        }
    }

    public Install_ParameterTdef initData() {
        this.param.sH = this.mScreenHeight;
        this.param.sW = this.mScreenWidth;
        this.param.format = Video_P;
        this.param.fu = 0.4d;
        this.param.camera_high = 60.0d;
        this.param.camera_high_h = 10.0d;
        this.param.camera_angle = 65.0d;
        this.param.L = 270.0d;
        this.param.D = 60.0d;
        this.param.d = this.mCalibration;
        this.param.W = 150.0d;
        return this.param;
    }

    public void setCarAngle(int i) {
        this.mAngel = i;
        invalidate();
    }

    public void setCalibrationLevel(int i) {
        this.param.d = i;
    }

    public void drawarcLine(Canvas canvas, List<XYpoint> list, boolean z) {
        canvas.save();
        Path path = new Path();
        int i = z ? this.xOffset : this.xOffsetR;
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.get(i2).valid) {
                    float f = (((float) list.get(i2).x) + i) - (((this.mAngel * i2) * this.dd) / 19.0f);
                    float f2 = (float) list.get(i2).y;
                    int i3 = this.firstP;
                    if (i2 <= i3) {
                        revTrackColor.setColor(SupportMenu.CATEGORY_MASK);
                        if (i2 == 0) {
                            path.reset();
                            path.moveTo(f, f2);
                        } else {
                            path.lineTo(f, f2);
                        }
                        canvas.drawPath(path, revTrackColor);
                    } else if (i2 > i3 && i2 <= 30) {
                        revTrackColor.setColor(InputDeviceCompat.SOURCE_ANY);
                        if (i2 == this.firstP + 1) {
                            path.reset();
                            int i4 = i2 - 1;
                            path.moveTo((float) ((list.get(i4).x + ((double) i)) - ((double) (((this.mAngel * i4) * this.dd) / 19.0f))), (float) list.get(i4).y);
                            path.lineTo(f, f2);
                        } else {
                            path.lineTo(f, f2);
                        }
                        canvas.drawPath(path, revTrackColor);
                    } else {
                        revTrackColor.setColor(-16711936);
                        if (i2 == 31) {
                            path.reset();
                            int i5 = i2 - 1;
                            path.moveTo((float) ((list.get(i5).x + ((double) i)) - ((double) (((this.mAngel * i5) * this.dd) / 19.0f))), (float) list.get(i5).y);
                            path.lineTo(f, f2);
                        } else {
                            path.lineTo(f, f2);
                        }
                        canvas.drawPath(path, revTrackColor);
                    }
                }
            }
        }
        canvas.restore();
    }

    public void drawarcLine2(Canvas canvas, List<XYpoint> list) {
        if (list != null) {
            int size = (int) ((((double) ((-this.mAngel) - 30)) / 30.0d) * ((double) list.size()));
            int i = 0;
            if (size <= 0) {
                size = 0;
            }
            while (i < (list.size() - 1) - size) {
                float f = (float) list.get(i).x;
                float f2 = (float) list.get(i).y;
                i++;
                canvas.drawLine(f, f2, (float) list.get(i).x, (float) list.get(i).y, revTrackColor);
            }
        }
    }

    private void drawFlagLine(Canvas canvas) {
        double d;
        canvas.save();
        if (xylistLeft != null && xylistRight != null) {
            int i = 0;
            while (i < xylistLeft.size()) {
                int i2 = i % this.pointCount;
                if ((i == this.firstP || i == 15 || i == 30 || i == xylistLeft.size() - 1) && i != 0) {
                    int i3 = this.firstP;
                    if (i == i3) {
                        revFlagColor.setColor(SupportMenu.CATEGORY_MASK);
                    } else if (i > i3 && i <= 30) {
                        revFlagColor.setColor(InputDeviceCompat.SOURCE_ANY);
                    } else {
                        revFlagColor.setColor(-16711936);
                    }
                    if (i == this.firstP) {
                        d = this.mFlagScale[0];
                    } else if (i == 15) {
                        d = this.mFlagScale[1];
                    } else if (i == 30) {
                        d = this.mFlagScale[2];
                    } else {
                        d = this.mFlagScale[3];
                    }
                    double dAtan = Math.atan((xylistRight.get(i).y - xylistLeft.get(i).y) / (((xylistRight.get(i).x + ((double) this.xOffsetR)) - xylistLeft.get(i).x) - ((double) this.xOffset)));
                    canvas.drawLine((((float) xylistLeft.get(i).x) + this.xOffset) - (((this.mAngel * i) * this.dd) / 19.0f), (float) xylistLeft.get(i).y, (((float) (((double) ((float) xylistLeft.get(i).x)) + (Math.cos(dAtan) * (((double) this.mFlagWidth) * d)))) + this.xOffset) - (((this.mAngel * i) * this.dd) / 19.0f), (float) (((double) ((float) xylistLeft.get(i).y)) + (Math.sin(dAtan) * ((double) this.mFlagWidth) * d)), revFlagColor);
                    canvas.drawLine((((float) xylistRight.get(i).x) + this.xOffsetR) - (((this.mAngel * i) * this.dd) / 19.0f), (float) xylistRight.get(i).y, (((float) (((double) ((float) xylistRight.get(i).x)) - (Math.cos(dAtan) * (((double) this.mFlagWidth) * d)))) + this.xOffsetR) - (((this.mAngel * i) * this.dd) / 19.0f), (float) (((double) ((float) xylistRight.get(i).y)) - (Math.sin(dAtan) * (((double) this.mFlagWidth) * d))), revFlagColor);
                }
                i++;
            }
        }
        canvas.restore();
    }

    private void drawFlagMiddleLine(Canvas canvas) {
        canvas.save();
        if (xylistLeft != null && xylistRight != null) {
            int i = 0;
            while (true) {
                if (i >= xylistLeft.size()) {
                    break;
                }
                if ((i % this.pointCount == 0) && i != 0) {
                    canvas.drawLine((float) xylistLeft.get(i).x, (float) xylistLeft.get(i).y, (float) xylistRight.get(i).x, (float) xylistRight.get(i).y, revMidColor);
                }
                i++;
            }
            int size = xylistLeft.size() - 1;
            canvas.drawLine((float) xylistLeft.get(0).x, (float) xylistLeft.get(0).y, (float) xylistLeft.get(size).x, (float) xylistLeft.get(size).y, revMidColor);
            canvas.drawLine((float) xylistRight.get(0).x, (float) xylistRight.get(0).y, (float) xylistRight.get(size).x, (float) xylistRight.get(size).y, revMidColor);
        }
        canvas.restore();
    }

    public boolean GetXYListFinal(double d, int i, double d2, Install_ParameterTdef install_ParameterTdef, Canvas canvas) {
        ReverseCarTrackView reverseCarTrackView;
        int i2;
        int i3;
        ReverseCarTrackView reverseCarTrackView2 = this;
        int i4 = i;
        double d3 = install_ParameterTdef.L;
        double d4 = install_ParameterTdef.W;
        double d5 = install_ParameterTdef.D;
        double d6 = install_ParameterTdef.d;
        if (xylistLeft == null || xylistRight == null || d <= 0.0d || i4 <= 0 || Math.abs(d2) >= 90.0d || install_ParameterTdef.sW <= 0 || install_ParameterTdef.sH <= 0 || install_ParameterTdef.format >= Video_MAX || install_ParameterTdef.format < Video_N || install_ParameterTdef.fu <= 0.0d || install_ParameterTdef.L <= 0.0d || install_ParameterTdef.W <= 0.0d) {
            return false;
        }
        xylistLeft.clear();
        xylistRight.clear();
        if (d2 != 0.0d) {
            int i5 = d2 < 0.0d ? -1 : 1;
            double dTan = d3 / Math.tan((Math.abs(d2) / 180.0d) * PI);
            int i6 = 0;
            while (i6 < i4) {
                XYpoint xYpoint = reverseCarTrackView2.new XYpoint();
                XYpoint xYpoint2 = reverseCarTrackView2.new XYpoint();
                double d7 = d5;
                double d8 = ((((double) i6) * d) / dTan) / ((double) i4);
                double dCos = Math.cos(d8);
                double d9 = i5;
                double d10 = (d9 * d4) / 2.0d;
                double d11 = dTan - d10;
                double d12 = dTan + (d9 * d6);
                xYpoint.x = d9 * ((d11 * dCos) - d12);
                double d13 = d9 * dTan;
                xYpoint.y = Math.sqrt(Math.abs((d11 * d11) - (((xYpoint.x + d13) + d6) * ((xYpoint.x + d13) + d6)))) - d7;
                double d14 = d9 * d7;
                int i7 = i5;
                float f = i6;
                xYpoint.x = (xYpoint.x - (Math.sin(d8) * d14)) - ((double) (this.cc * f));
                xYpoint.y = xYpoint.y + (Math.cos(d8) * d7) + ((double) mScreenYBias);
                xylistLeft.add(i6, xYpoint);
                double d15 = dTan + d10;
                xYpoint2.x = ((dCos * d15) - d12) * d9;
                xYpoint2.y = Math.sqrt(Math.abs((d15 * d15) - (((xYpoint2.x + d13) + d6) * ((xYpoint2.x + d13) + d6)))) - d7;
                xYpoint2.x = (xYpoint2.x - (d14 * Math.sin(d8))) + ((double) (this.cc * f));
                xYpoint2.y = xYpoint2.y + (d7 * Math.cos(d8)) + ((double) mScreenYBias);
                xylistRight.add(i6, xYpoint2);
                i6++;
                i4 = i;
                reverseCarTrackView2 = this;
                d5 = d7;
                d4 = d4;
                i5 = i7;
            }
            reverseCarTrackView = reverseCarTrackView2;
            i2 = i;
        } else {
            reverseCarTrackView = reverseCarTrackView2;
            i2 = i;
            for (int i8 = 0; i8 < i2; i8++) {
                XYpoint xYpoint3 = reverseCarTrackView.new XYpoint();
                XYpoint xYpoint4 = reverseCarTrackView.new XYpoint();
                double d16 = d4 / 2.0d;
                float f2 = i8;
                xYpoint3.x = ((0.0d - d16) - d6) - ((double) (reverseCarTrackView.cc * f2));
                double d17 = (((double) i8) * d) / ((double) i2);
                xYpoint3.y = ((double) mScreenYBias) + d17;
                xylistLeft.add(i8, xYpoint3);
                xYpoint4.x = (d16 - d6) + ((double) (reverseCarTrackView.cc * f2));
                xYpoint4.y = d17 + ((double) mScreenYBias);
                xylistRight.add(i8, xYpoint4);
            }
        }
        double d18 = install_ParameterTdef.camera_high;
        double d19 = reverseCarTrackView.mCameraAngle;
        double d20 = install_ParameterTdef.fu;
        double d21 = install_ParameterTdef.sH;
        double d22 = install_ParameterTdef.sW;
        if (d18 < 0.0d) {
            i3 = -1;
        } else {
            if (d18 == 0.0d) {
                d18 = 1.0E-7d;
            }
            i3 = 1;
        }
        double d23 = (d19 / 180.0d) * PI;
        int i9 = 0;
        while (i9 < i2) {
            XYpoint xYpoint5 = reverseCarTrackView.new XYpoint();
            double d24 = d22;
            xYpoint5.x = xylistLeft.get(i9).x;
            double dAtan = Math.atan(xylistLeft.get(i9).y / d18);
            if (d18 < 0.0d) {
                dAtan += PI;
            }
            double d25 = d23 - dAtan;
            double d26 = d23;
            double d27 = ((double) i3) * d25;
            double d28 = PI;
            if ((d27 < d28 / 2.0d && d27 > 0.0d - (d28 / 2.0d)) || (d27 > (3.0d * d28) / 2.0d && d27 < (d28 * 5.0d) / 2.0d)) {
                xylistLeft.get(i9).y = ((((d21 * 1280.0d) * d20) * Math.tan(d25)) / 720.0d) + (d21 / 2.0d);
                xylistLeft.get(i9).x = (((((d24 * d20) * Math.cos(dAtan)) * xYpoint5.x) / d18) / Math.cos(d27)) + (d24 / 2.0d);
                xylistLeft.get(i9).valid = true;
            } else {
                xylistLeft.get(i9).valid = false;
            }
            i9++;
            d23 = d26;
            d22 = d24;
            d21 = d21;
        }
        double d29 = d23;
        double d30 = d21;
        double d31 = d22;
        for (int i10 = 0; i10 < i2; i10++) {
            XYpoint xYpoint6 = reverseCarTrackView.new XYpoint();
            xYpoint6.x = xylistRight.get(i10).x;
            double dAtan2 = Math.atan(xylistRight.get(i10).y / d18);
            if (d18 < 0.0d) {
                dAtan2 += PI;
            }
            double d32 = d29;
            double d33 = d32 - dAtan2;
            d29 = d32;
            double d34 = ((double) i3) * d33;
            double d35 = PI;
            if (d34 >= d35 / 2.0d || d34 <= 0.0d - (d35 / 2.0d)) {
                if (d34 <= (d35 * 3.0d) / 2.0d || d34 >= (d35 * 5.0d) / 2.0d) {
                    xylistRight.get(i10).valid = false;
                }
            }
            xylistRight.get(i10).y = ((((d30 * 1280.0d) * d20) * Math.tan(d33)) / 720.0d) + (d30 / 2.0d);
            xylistRight.get(i10).x = (((((d31 * d20) * Math.cos(dAtan2)) * xYpoint6.x) / d18) / Math.cos(d34)) + (d31 / 2.0d);
            xylistRight.get(i10).valid = true;
        }
        if (reverseCarTrackView.mCaliTrackShow) {
            reverseCarTrackView.drawarcLine(canvas, xylistLeft, true);
            reverseCarTrackView.drawarcLine(canvas, xylistRight, false);
            reverseCarTrackView.drawFlagLine(canvas);
            return true;
        }
        reverseCarTrackView.drawFlagMiddleLine(canvas);
        return true;
    }

    public int getmCameraAngle() {
        return this.mCameraAngle;
    }

    public void changeCameraAngle(boolean z) {
        if (z) {
            this.mCameraAngle++;
        } else {
            this.mCameraAngle--;
        }
        postInvalidate();
    }

    public float getCc() {
        return this.cc;
    }

    public void changeCc(boolean z) {
        if (z) {
            this.cc += 0.1f;
        } else {
            this.cc -= 0.1f;
        }
        postInvalidate();
    }

    public float getDd() {
        return this.dd;
    }

    public void changeDd(boolean z) {
        if (z) {
            this.dd += 0.1f;
        } else {
            this.dd -= 0.1f;
        }
        postInvalidate();
    }

    public int getxOffset() {
        return this.xOffset;
    }

    public void changexOffset(boolean z) {
        if (z) {
            this.xOffset++;
        } else {
            this.xOffset--;
        }
    }

    public int getxOffsetR() {
        return this.xOffsetR;
    }

    public void changexOffsetR(boolean z) {
        if (z) {
            this.xOffsetR--;
        } else {
            this.xOffsetR++;
        }
        postInvalidate();
    }

    public int getCanvasRotate() {
        return this.canvasRotate;
    }

    public void changeCanvasRotate(boolean z) {
        if (z) {
            this.canvasRotate--;
        } else {
            this.canvasRotate++;
        }
        postInvalidate();
    }

    public int getFirstP() {
        return this.firstP;
    }

    public void changeFirstP(boolean z) {
        if (z) {
            this.firstP++;
        } else {
            this.firstP--;
        }
        postInvalidate();
    }

    public void setmCameraAngle(int i) {
        this.mCameraAngle = i;
    }

    public void setCc(float f) {
        this.cc = f;
    }

    public void setDd(float f) {
        this.dd = f;
    }

    public void setxOffset(int i) {
        this.xOffset = i;
    }

    public void setxOffsetR(int i) {
        this.xOffsetR = i;
    }

    public void setFirstP(int i) {
        this.firstP = i;
    }

    public void setCanvasRotate(int i) {
        this.canvasRotate = i;
    }
}
