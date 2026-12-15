package com.szchoiceway.canbus.LightColorSelectView;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class RangleChangeColor extends View {
    private static final int[] COLORS = {SupportMenu.CATEGORY_MASK, -65281, -16776961, -16711681, -1, -16711936, InputDeviceCompat.SOURCE_ANY, SupportMenu.CATEGORY_MASK};
    private static final String STATE_ANGLE = "angle";
    private static final String STATE_OLD_COLOR = "color";
    private static final String STATE_PARENT = "parent";
    private static final String STATE_SHOW_OLD_COLOR = "showColr";
    private float mAngle;
    private Paint mCenterHaloPaint;
    private int mCenterNewColor;
    private Paint mCenterNewPaint;
    private int mCenterOldColor;
    private Paint mCenterOldPaint;
    private RectF mCenterRectangle;
    private int mColor;
    private int mColorCenterHaloRadius;
    private int mColorCenterRadius;
    private int mColorPointerHaloRadius;
    private int mColorPointerRadius;
    private Paint mColorWheelPaint;
    private int mColorWheelRadius;
    private RectF mColorWheelRectangle;
    private int mColorWheelThickness;
    private float[] mHSV;
    private Paint mPointerColor;
    private Paint mPointerHaloPaint;
    private int mPreferredColorCenterHaloRadius;
    private int mPreferredColorCenterRadius;
    private int mPreferredColorWheelRadius;
    private boolean mShowCenterOldColor;
    private float mSlopX;
    private float mSlopY;
    private boolean mTouchAnywhereOnColorWheelEnabled;
    private float mTranslationOffset;
    private boolean mUserIsMovingPointer;
    private float oldAngle;
    private int oldChangedListenerColor;
    private int oldSelectedListenerColor;
    private OnColorChangedListener onColorChangedListener;
    private OnColorSelectedListener onColorSelectedListener;

    public interface OnColorChangedListener {
        void onColorChanged(int color, float angle);
    }

    public interface OnColorSelectedListener {
        void onColorSelected(int color);
    }

    public RangleChangeColor(Context context) {
        super(context);
        this.mColorWheelRectangle = new RectF();
        this.mCenterRectangle = new RectF();
        this.mUserIsMovingPointer = false;
        this.mHSV = new float[3];
        this.mTouchAnywhereOnColorWheelEnabled = true;
        init(null, 0);
    }

    public RangleChangeColor(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mColorWheelRectangle = new RectF();
        this.mCenterRectangle = new RectF();
        this.mUserIsMovingPointer = false;
        this.mHSV = new float[3];
        this.mTouchAnywhereOnColorWheelEnabled = true;
        init(attrs, 0);
    }

    public RangleChangeColor(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mColorWheelRectangle = new RectF();
        this.mCenterRectangle = new RectF();
        this.mUserIsMovingPointer = false;
        this.mHSV = new float[3];
        this.mTouchAnywhereOnColorWheelEnabled = true;
        init(attrs, 0);
    }

    public void setOnColorChangedListener(OnColorChangedListener listener) {
        this.onColorChangedListener = listener;
    }

    public OnColorSelectedListener getOnColorSelectedListener() {
        return this.onColorSelectedListener;
    }

    private void init(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.RangleChangeColor, defStyle, 0);
        Resources resources = getContext().getResources();
        this.mColorWheelThickness = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, resources.getDimensionPixelSize(R.dimen.color_whell_thickness));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, resources.getDimensionPixelSize(R.dimen.color_whell_radius));
        this.mColorWheelRadius = dimensionPixelSize;
        this.mPreferredColorWheelRadius = dimensionPixelSize;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, resources.getDimensionPixelSize(R.dimen.color_center_radius));
        this.mColorCenterRadius = dimensionPixelSize2;
        this.mPreferredColorCenterRadius = dimensionPixelSize2;
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, resources.getDimensionPixelSize(R.dimen.color_center_halo_radius));
        this.mColorCenterHaloRadius = dimensionPixelSize3;
        this.mPreferredColorCenterHaloRadius = dimensionPixelSize3;
        this.mColorPointerRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, resources.getDimensionPixelSize(R.dimen.color_pointer_radius));
        this.mColorPointerHaloRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, resources.getDimensionPixelSize(R.dimen.color_pointer_halo_radius));
        typedArrayObtainStyledAttributes.recycle();
        this.mAngle = -1.5707964f;
        SweepGradient sweepGradient = new SweepGradient(0.0f, 0.0f, COLORS, (float[]) null);
        Paint paint = new Paint(1);
        this.mColorWheelPaint = paint;
        paint.setShader(sweepGradient);
        this.mColorWheelPaint.setStyle(Paint.Style.STROKE);
        this.mColorWheelPaint.setStrokeWidth(this.mColorWheelThickness);
        Paint paint2 = new Paint(1);
        this.mPointerHaloPaint = paint2;
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mPointerHaloPaint.setAlpha(80);
        Paint paint3 = new Paint(1);
        this.mPointerColor = paint3;
        paint3.setColor(calculateColor(this.mAngle));
        Paint paint4 = new Paint(1);
        this.mCenterNewPaint = paint4;
        paint4.setColor(calculateColor(this.mAngle));
        this.mCenterNewPaint.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint(1);
        this.mCenterOldPaint = paint5;
        paint5.setColor(calculateColor(this.mAngle));
        this.mCenterOldPaint.setStyle(Paint.Style.FILL);
        Paint paint6 = new Paint(1);
        this.mCenterHaloPaint = paint6;
        paint6.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mCenterHaloPaint.setAlpha(0);
        this.mCenterNewColor = calculateColor(this.mAngle);
        this.mCenterOldColor = calculateColor(this.mAngle);
        this.mShowCenterOldColor = true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f = this.mTranslationOffset;
        canvas.translate(f, f);
        canvas.drawOval(this.mColorWheelRectangle, this.mColorWheelPaint);
        float[] fArrCalculatePointerPosition = calculatePointerPosition(this.mAngle);
        canvas.drawCircle(fArrCalculatePointerPosition[0], fArrCalculatePointerPosition[1], this.mColorPointerHaloRadius, this.mPointerHaloPaint);
        canvas.drawCircle(fArrCalculatePointerPosition[0], fArrCalculatePointerPosition[1], this.mColorPointerRadius, this.mPointerColor);
        canvas.drawCircle(0.0f, 0.0f, this.mColorCenterHaloRadius, this.mCenterHaloPaint);
        if (this.mShowCenterOldColor) {
            canvas.drawArc(this.mCenterRectangle, 90.0f, 180.0f, true, this.mCenterOldPaint);
            canvas.drawArc(this.mCenterRectangle, 270.0f, 180.0f, true, this.mCenterNewPaint);
        } else {
            canvas.drawArc(this.mCenterRectangle, 0.0f, 360.0f, true, this.mCenterNewPaint);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMin = (this.mPreferredColorWheelRadius + this.mColorPointerHaloRadius) * 2;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(iMin, size) : iMin;
        }
        if (mode2 == 1073741824) {
            iMin = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size2);
        }
        int iMin2 = Math.min(size, iMin);
        setMeasuredDimension(iMin2, iMin2);
        this.mTranslationOffset = iMin2 * 0.5f;
        int i = ((iMin2 / 2) - this.mColorWheelThickness) - this.mColorPointerHaloRadius;
        this.mColorWheelRadius = i;
        this.mColorWheelRectangle.set(-i, -i, i, i);
        float f = this.mPreferredColorCenterRadius;
        int i2 = this.mColorWheelRadius;
        int i3 = this.mPreferredColorWheelRadius;
        int i4 = (int) (f * (i2 / i3));
        this.mColorCenterRadius = i4;
        this.mColorCenterHaloRadius = (int) (this.mPreferredColorCenterHaloRadius * (i2 / i3));
        this.mCenterRectangle.set(-i4, -i4, i4, i4);
    }

    private int calculateColor(float angle) {
        Log.d("Angle", "angle=" + angle);
        float f = (float) (((double) angle) / 6.283185307179586d);
        if (f < 0.0f) {
            f += 1.0f;
        }
        if (f <= 0.0f) {
            int[] iArr = COLORS;
            this.mColor = iArr[0];
            return iArr[0];
        }
        if (f >= 1.0f) {
            int[] iArr2 = COLORS;
            this.mColor = iArr2[iArr2.length - 1];
            return iArr2[iArr2.length - 1];
        }
        int[] iArr3 = COLORS;
        float length = f * (iArr3.length - 1);
        int i = (int) length;
        float f2 = length - i;
        int i2 = iArr3[i];
        int i3 = iArr3[i + 1];
        int iAve = ave(Color.alpha(i2), Color.alpha(i3), f2);
        int iAve2 = ave(Color.red(i2), Color.red(i3), f2);
        int iAve3 = ave(Color.green(i2), Color.green(i3), f2);
        int iAve4 = ave(Color.blue(i2), Color.blue(i3), f2);
        this.mColor = Color.argb(iAve, iAve2, iAve3, iAve4);
        Log.i("argb", iAve + "\t" + iAve2 + "\t" + iAve3 + "\t" + iAve4);
        Log.d("Main", "aaa=" + this.mColor);
        return Color.argb(iAve, iAve2, iAve3, iAve4);
    }

    public int getColor() {
        return this.mCenterNewColor;
    }

    private int ave(int s, int d, float p) {
        return s + Math.round(p * (d - s));
    }

    public void setColor(int color, float angle) {
        this.mAngle = angle;
        this.oldAngle = angle;
        this.mPointerColor.setColor(calculateColor(angle));
        setNewCenterColor(color);
    }

    public void setColor(int color) {
        float fColorToAngle = colorToAngle(color);
        this.mAngle = fColorToAngle;
        this.mPointerColor.setColor(calculateColor(fColorToAngle));
        setNewCenterColor(color);
    }

    private float colorToAngle(int color) {
        float[] fArr = new float[3];
        Color.colorToHSV(color, fArr);
        return (float) Math.toRadians(-fArr[0]);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int i;
        OnColorSelectedListener onColorSelectedListener;
        int i2;
        getParent().requestDisallowInterceptTouchEvent(true);
        float x = event.getX() - this.mTranslationOffset;
        float y = event.getY() - this.mTranslationOffset;
        int action = event.getAction();
        if (action == 0) {
            float[] fArrCalculatePointerPosition = calculatePointerPosition(this.mAngle);
            float f = fArrCalculatePointerPosition[0];
            int i3 = this.mColorPointerHaloRadius;
            if (x >= f - i3 && x <= fArrCalculatePointerPosition[0] + i3 && y >= fArrCalculatePointerPosition[1] - i3 && y <= fArrCalculatePointerPosition[1] + i3) {
                this.mSlopX = x - fArrCalculatePointerPosition[0];
                this.mSlopY = y - fArrCalculatePointerPosition[1];
                this.mUserIsMovingPointer = true;
                invalidate();
            } else {
                int i4 = this.mColorCenterRadius;
                if (x < (-i4) || x > i4 || y < (-i4) || y > i4 || !this.mShowCenterOldColor) {
                    double d = (x * x) + (y * y);
                    if (Math.sqrt(d) <= this.mColorWheelRadius + this.mColorPointerHaloRadius && Math.sqrt(d) >= this.mColorWheelRadius - this.mColorPointerHaloRadius && this.mTouchAnywhereOnColorWheelEnabled) {
                        this.mUserIsMovingPointer = true;
                        float fAtan2 = (float) Math.atan2(y - this.mSlopY, x - this.mSlopX);
                        this.mAngle = fAtan2;
                        this.mPointerColor.setColor(calculateColor(fAtan2));
                        int iCalculateColor = calculateColor(this.mAngle);
                        this.mCenterNewColor = iCalculateColor;
                        setNewCenterColor(iCalculateColor);
                        Log.d("Angle", "mAngle=" + this.mAngle);
                        invalidate();
                        invalidate();
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        return false;
                    }
                } else {
                    this.mCenterHaloPaint.setAlpha(80);
                    setColor(getOldCenterColor(), this.oldAngle);
                    invalidate();
                }
            }
        } else if (action == 1) {
            this.mUserIsMovingPointer = false;
            this.mCenterHaloPaint.setAlpha(0);
            OnColorSelectedListener onColorSelectedListener2 = this.onColorSelectedListener;
            if (onColorSelectedListener2 != null && (i = this.mCenterNewColor) != this.oldSelectedListenerColor) {
                onColorSelectedListener2.onColorSelected(i);
                this.oldSelectedListenerColor = this.mCenterNewColor;
            }
            invalidate();
        } else if (action != 2) {
            if (action == 3 && (onColorSelectedListener = this.onColorSelectedListener) != null && (i2 = this.mCenterNewColor) != this.oldSelectedListenerColor) {
                onColorSelectedListener.onColorSelected(i2);
                this.oldSelectedListenerColor = this.mCenterNewColor;
            }
        } else if (this.mUserIsMovingPointer) {
            float fAtan3 = (float) Math.atan2(y - this.mSlopY, x - this.mSlopX);
            this.mAngle = fAtan3;
            this.mPointerColor.setColor(calculateColor(fAtan3));
            int iCalculateColor2 = calculateColor(this.mAngle);
            this.mCenterNewColor = iCalculateColor2;
            setNewCenterColor(iCalculateColor2);
            Log.d("Angle", "mAngle=" + this.mAngle);
            invalidate();
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
            return false;
        }
        return true;
    }

    private float[] calculatePointerPosition(float angle) {
        double d = angle;
        return new float[]{(float) (((double) this.mColorWheelRadius) * Math.cos(d)), (float) (((double) this.mColorWheelRadius) * Math.sin(d))};
    }

    public void setNewCenterColor(int color) {
        this.mCenterNewColor = color;
        this.mCenterNewPaint.setColor(color);
        if (this.mCenterOldColor == 0) {
            this.mCenterOldColor = color;
            this.mCenterOldPaint.setColor(color);
        }
        OnColorChangedListener onColorChangedListener = this.onColorChangedListener;
        if (onColorChangedListener != null && color != this.oldChangedListenerColor) {
            onColorChangedListener.onColorChanged(color, this.mAngle);
            this.oldChangedListenerColor = color;
        }
        invalidate();
    }

    public void setOldCenterColor(int color) {
        this.mCenterOldColor = color;
        this.mCenterOldPaint.setColor(color);
        invalidate();
    }

    public void setShowOldCenterColor(boolean show) {
        this.mShowCenterOldColor = show;
        invalidate();
    }

    public boolean getShowOldCenterColor() {
        return this.mShowCenterOldColor;
    }

    public int getOldCenterColor() {
        return this.mCenterOldColor;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable(STATE_PARENT, parcelableOnSaveInstanceState);
        bundle.putFloat(STATE_ANGLE, this.mAngle);
        bundle.putInt(STATE_OLD_COLOR, this.mCenterOldColor);
        bundle.putBoolean(STATE_SHOW_OLD_COLOR, this.mShowCenterOldColor);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable state) {
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable(STATE_PARENT));
        this.mAngle = bundle.getFloat(STATE_ANGLE);
        setOldCenterColor(bundle.getInt(STATE_OLD_COLOR));
        this.mShowCenterOldColor = bundle.getBoolean(STATE_SHOW_OLD_COLOR);
        int iCalculateColor = calculateColor(this.mAngle);
        this.mPointerColor.setColor(iCalculateColor);
        setNewCenterColor(iCalculateColor);
    }
}
