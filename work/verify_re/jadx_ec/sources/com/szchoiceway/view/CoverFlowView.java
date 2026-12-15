package com.szchoiceway.view;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.Scroller;
import androidx.core.view.InputDeviceCompat;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.view.CoverFlowAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CoverFlowView<T extends CoverFlowAdapter> extends View {
    private static final float CARD_SCALE = 0.15f;
    private static final int DURATION = 0;
    private static final float FRICTION = 10.0f;
    private static final int LONG_CLICK_DELAY = ViewConfiguration.getLongPressTimeout();
    private static final float MAX_SPEED = 6.0f;
    private static float MOVE_POS_MULTIPLE = 8.0f;
    private static final float MOVE_SPEED_MULTIPLE = 1.0f;
    static final int NO_POSITION = -1;
    protected static final String TAG = "CoverFlowView";
    private static final int TOUCH_MINIMUM_MOVE = 5;
    private final int ALPHA_DATUM;
    protected final int CHILD_SPACING;
    protected final int INVALID_POSITION;
    private int STANDARD_ALPHA;
    protected int VISIBLE_VIEWS;
    private T mAdapter;
    private Runnable mAnimationRunnable;
    private int mChildHeight;
    private Matrix mChildTransfromer;
    private int mChildTranslateY;
    protected int mCoverFlowCenter;
    private CoverFlowListener<T> mCoverFlowListener;
    private Rect mCoverFlowPadding;
    private int mCurrSelectPostion;
    boolean mDataChanged;
    private Paint mDrawChildPaint;
    private PaintFlagsDrawFilter mDrawFilter;
    private boolean mDrawing;
    private float mDuration;
    protected CoverFlowGravity mGravity;
    private SparseArray<int[]> mImageRecorder;
    private int mItemCount;
    public float mLastModeOffset;
    private int mLastOffset;
    protected CoverFlowLayoutMode mLayoutMode;
    private TopImageLongClickListener mLongClickListener;
    private boolean mLongClickPosted;
    private CoverFlowView<T>.LongClickRunnable mLongClickRunnable;
    private boolean mLongClickTriggled;
    private float mOffset;
    private CoverFlowView<T>.RecycleBin mRecycler;
    private Matrix mReflectionTransfromer;
    private int mReflectionTranslateY;
    private ArrayList<Integer> mRemoveReflectionPendingArray;
    private Scroller mScroller;
    private float mStartOffset;
    private float mStartSpeed;
    private long mStartTime;
    private int mTopImageIndex;
    private boolean mTouchDown;
    private boolean mTouchMoved;
    private RectF mTouchRect;
    private float mTouchStartPos;
    private float mTouchStartX;
    private float mTouchStartY;
    private VelocityTracker mVelocity;
    private int mVisibleChildCount;
    private int mWidth;
    private int reflectGap;
    private float reflectHeightFraction;
    private boolean topImageClickEnable;
    private float translateX;

    public enum CoverFlowGravity {
        TOP,
        BOTTOM,
        CENTER_VERTICAL
    }

    public enum CoverFlowLayoutMode {
        MATCH_PARENT,
        WRAP_CONTENT
    }

    public interface CoverFlowListener<V extends CoverFlowAdapter> {
        void imageOnTop(CoverFlowView<V> coverFlowView, int i, float f, float f2, float f3, float f4);

        void invalidationCompleted();

        void topImageClicked(CoverFlowView<V> coverFlowView, int i);
    }

    public interface TopImageLongClickListener {
        void onLongClick(int i);
    }

    protected void getCustomTransformMatrix(Matrix matrix, Paint paint, Bitmap bitmap, int i, float f) {
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public CoverFlowView(Context context) {
        super(context);
        this.INVALID_POSITION = -1;
        this.VISIBLE_VIEWS = 3;
        this.CHILD_SPACING = -200;
        this.ALPHA_DATUM = 76;
        this.mTouchDown = false;
        this.mCurrSelectPostion = 0;
        this.mLastModeOffset = 0.0f;
        this.topImageClickEnable = true;
        init();
    }

    public CoverFlowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.INVALID_POSITION = -1;
        this.VISIBLE_VIEWS = 3;
        this.CHILD_SPACING = -200;
        this.ALPHA_DATUM = 76;
        this.mTouchDown = false;
        this.mCurrSelectPostion = 0;
        this.mLastModeOffset = 0.0f;
        this.topImageClickEnable = true;
        initAttributes(context, attributeSet);
        init();
    }

    public CoverFlowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.INVALID_POSITION = -1;
        this.VISIBLE_VIEWS = 3;
        this.CHILD_SPACING = -200;
        this.ALPHA_DATUM = 76;
        this.mTouchDown = false;
        this.mCurrSelectPostion = 0;
        this.mLastModeOffset = 0.0f;
        this.topImageClickEnable = true;
        initAttributes(context, attributeSet);
        init();
    }

    private void initAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Carousel);
        this.VISIBLE_VIEWS = typedArrayObtainStyledAttributes.getInt(5, 2) >> 1;
        float fraction = typedArrayObtainStyledAttributes.getFraction(3, 100, 0, 0.0f);
        this.reflectHeightFraction = fraction;
        if (fraction > 100.0f) {
            this.reflectHeightFraction = 100.0f;
        }
        this.reflectHeightFraction /= 100.0f;
        this.reflectGap = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.mGravity = CoverFlowGravity.values()[typedArrayObtainStyledAttributes.getInt(0, CoverFlowGravity.CENTER_VERTICAL.ordinal())];
        this.mLayoutMode = CoverFlowLayoutMode.values()[typedArrayObtainStyledAttributes.getInt(1, CoverFlowLayoutMode.WRAP_CONTENT.ordinal())];
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init() {
        setWillNotDraw(false);
        setClickable(true);
        this.mChildTransfromer = new Matrix();
        this.mReflectionTransfromer = new Matrix();
        this.mTouchRect = new RectF();
        this.mImageRecorder = new SparseArray<>();
        Paint paint = new Paint();
        this.mDrawChildPaint = paint;
        paint.setAntiAlias(true);
        this.mDrawChildPaint.setFlags(1);
        this.mCoverFlowPadding = new Rect();
        this.mDrawFilter = new PaintFlagsDrawFilter(0, 3);
        this.mScroller = new Scroller(getContext(), new AccelerateDecelerateInterpolator());
        this.mRemoveReflectionPendingArray = new ArrayList<>();
    }

    public void setAdapter(T t) {
        this.mAdapter = t;
        if (t != null) {
            this.mItemCount = t.getCount();
            this.mRecycler = new RecycleBin();
        }
        resetList();
        requestLayout();
    }

    public T getAdapter() {
        return this.mAdapter;
    }

    public void setCoverFlowListener(CoverFlowListener<T> coverFlowListener) {
        this.mCoverFlowListener = coverFlowListener;
    }

    private void resetList() {
        CoverFlowView<T>.RecycleBin recycleBin = this.mRecycler;
        if (recycleBin != null) {
            recycleBin.clear();
        }
        this.mChildHeight = 0;
        this.mOffset = this.mLastModeOffset;
        this.mLastOffset = -1;
        this.STANDARD_ALPHA = EventUtils.CARTYPE_TULE_HI / this.VISIBLE_VIEWS;
        if (this.mGravity == null) {
            this.mGravity = CoverFlowGravity.CENTER_VERTICAL;
        }
        if (this.mLayoutMode == null) {
            this.mLayoutMode = CoverFlowLayoutMode.WRAP_CONTENT;
        }
        this.mImageRecorder.clear();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mAdapter == null) {
            return;
        }
        this.mCoverFlowPadding.left = getPaddingLeft();
        this.mCoverFlowPadding.right = getPaddingRight();
        this.mCoverFlowPadding.top = getPaddingTop();
        this.mCoverFlowPadding.bottom = getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = (this.VISIBLE_VIEWS << 1) + 1;
        int i4 = (size2 - this.mCoverFlowPadding.top) - this.mCoverFlowPadding.bottom;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            float height = this.mAdapter.getImage(i6).getHeight();
            int i7 = (int) (height + (this.reflectHeightFraction * height) + this.reflectGap);
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
            if (i4 < i5 || this.mLayoutMode == CoverFlowLayoutMode.MATCH_PARENT) {
                this.mChildHeight = i4;
            } else if (this.mLayoutMode == CoverFlowLayoutMode.WRAP_CONTENT) {
                this.mChildHeight = i5;
                Log.i(TAG, "mChildHeight ***** = " + this.mChildHeight);
                if (mode == Integer.MIN_VALUE) {
                    size2 = this.mChildHeight + this.mCoverFlowPadding.top + this.mCoverFlowPadding.bottom;
                    Log.i(TAG, "heightSize ***** = " + size2);
                }
            }
        } else {
            Log.i(TAG, "heightMode ***************");
            if (this.mLayoutMode == CoverFlowLayoutMode.MATCH_PARENT) {
                this.mChildHeight = i4;
            } else if (this.mLayoutMode == CoverFlowLayoutMode.WRAP_CONTENT) {
                this.mChildHeight = i5;
                size2 = this.mCoverFlowPadding.bottom + i5 + this.mCoverFlowPadding.top;
            }
        }
        if (this.mGravity == CoverFlowGravity.CENTER_VERTICAL) {
            this.mChildTranslateY = (size2 >> 1) - (this.mChildHeight >> 1);
        } else if (this.mGravity == CoverFlowGravity.TOP) {
            this.mChildTranslateY = this.mCoverFlowPadding.top;
        } else if (this.mGravity == CoverFlowGravity.BOTTOM) {
            this.mChildTranslateY = (size2 - this.mCoverFlowPadding.bottom) - this.mChildHeight;
        }
        Log.i(TAG, "mChildTranslateY == >" + this.mChildTranslateY);
        int i8 = this.mChildTranslateY;
        int i9 = this.mChildHeight;
        this.mReflectionTranslateY = (int) ((i8 + i9) - (i9 * this.reflectHeightFraction));
        Log.i(TAG, "mReflectionTranslateY == >" + this.mReflectionTranslateY);
        setMeasuredDimension(size, size2);
        this.mVisibleChildCount = i3;
        this.mWidth = size;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mAdapter == null) {
            super.onDraw(canvas);
            return;
        }
        this.mDrawing = true;
        canvas.setDrawFilter(this.mDrawFilter);
        float f = this.mOffset;
        int iFloor = (int) Math.floor(((double) f) + 0.5d);
        int i = this.mVisibleChildCount;
        int i2 = i % 2 == 0 ? (i >> 1) - 1 : i >> 1;
        for (int i3 = iFloor - (i >> 1); i3 < iFloor; i3++) {
            drawChild(canvas, i3, i3 - f);
        }
        for (int i4 = i2 + iFloor; i4 >= iFloor; i4--) {
            drawChild(canvas, i4, i4 - f);
        }
        int i5 = (int) f;
        if (this.mLastOffset != i5) {
            imageOnTop(getActuallyPosition(i5));
            this.mLastOffset = i5;
        }
        this.mDrawing = false;
        int size = this.mRemoveReflectionPendingArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.mRecycler.removeCachedBitmap(this.mRemoveReflectionPendingArray.get(i6).intValue());
        }
        this.mRemoveReflectionPendingArray.clear();
        super.onDraw(canvas);
        CoverFlowListener<T> coverFlowListener = this.mCoverFlowListener;
        if (coverFlowListener != null) {
            coverFlowListener.invalidationCompleted();
        }
    }

    protected final void drawChild(Canvas canvas, int i, float f) {
        int actuallyPosition = getActuallyPosition(i);
        Bitmap image = this.mAdapter.getImage(actuallyPosition);
        int[] iArr = this.mImageRecorder.get(actuallyPosition);
        if (iArr == null) {
            this.mImageRecorder.put(actuallyPosition, new int[]{image.getWidth(), image.getHeight()});
        } else {
            iArr[0] = image.getWidth();
            iArr[1] = image.getHeight();
        }
        if (image == null || image.isRecycled() || canvas == null) {
            return;
        }
        makeChildTransfromer(image, i, f);
        if (this.mTouchDown && this.mCurrSelectPostion == actuallyPosition) {
            this.mDrawChildPaint.setAlpha(128);
        } else {
            this.mDrawChildPaint.setAlpha(255);
        }
        canvas.drawBitmap(image, this.mChildTransfromer, this.mDrawChildPaint);
    }

    private void makeChildTransfromer(Bitmap bitmap, int i, float f) {
        float fAbs;
        this.mChildTransfromer.reset();
        this.mReflectionTransfromer.reset();
        if (i != 0) {
            fAbs = Math.abs(f);
        } else {
            fAbs = Math.abs(f);
        }
        float f2 = 1.0f - (fAbs * CARD_SCALE);
        float f3 = f2 < 0.85f ? 0.85f : f2;
        this.translateX = 0.0f;
        int i2 = this.mChildHeight;
        int i3 = (int) ((i2 - (i2 * this.reflectHeightFraction)) - this.reflectGap);
        int height = (int) (bitmap.getHeight() + (bitmap.getHeight() * this.reflectHeightFraction) + this.reflectGap);
        float height2 = i3 / bitmap.getHeight();
        float f4 = height2 * f3;
        int width = (int) (bitmap.getWidth() * f4);
        int width2 = ((int) (bitmap.getWidth() * height2)) >> 1;
        int i4 = ((this.mWidth >> 1) - this.mCoverFlowPadding.left) - width2;
        int i5 = ((this.mWidth >> 1) - this.mCoverFlowPadding.right) - width2;
        if (f <= 0.0f) {
            int i6 = this.VISIBLE_VIEWS;
            this.translateX = ((i4 / i6) * (i6 + f)) + this.mCoverFlowPadding.left;
        } else {
            float f5 = this.mWidth;
            float f6 = i5;
            int i7 = this.VISIBLE_VIEWS;
            this.translateX = ((f5 - ((f6 / i7) * (i7 - f))) - width) - this.mCoverFlowPadding.right;
        }
        int i8 = ((254.0f - (Math.abs(f) * this.STANDARD_ALPHA)) > 0.0f ? 1 : ((254.0f - (Math.abs(f) * this.STANDARD_ALPHA)) == 0.0f ? 0 : -1));
        int i9 = height >> 1;
        float f7 = -i9;
        this.mChildTransfromer.preTranslate(0.0f, f7);
        this.mChildTransfromer.postScale(f4, f4);
        float f8 = f4 != 1.0f ? (this.mChildHeight - height) >> 1 : 0.0f;
        this.mChildTransfromer.postTranslate(this.translateX, this.mChildTranslateY + f8);
        getCustomTransformMatrix(this.mChildTransfromer, this.mDrawChildPaint, bitmap, i, f);
        float f9 = i9;
        this.mChildTransfromer.postTranslate(0.0f, f9);
        this.mReflectionTransfromer.preTranslate(0.0f, f7);
        this.mReflectionTransfromer.postScale(f4, f4);
        this.mReflectionTransfromer.postTranslate(this.translateX, (this.mReflectionTranslateY * f3) + f8);
        getCustomTransformMatrix(this.mReflectionTransfromer, this.mDrawChildPaint, bitmap, i, f);
        this.mReflectionTransfromer.postTranslate(0.0f, f9);
    }

    private void imageOnTop(int i) {
        this.mTopImageIndex = i;
        int[] iArr = this.mImageRecorder.get(i);
        int i2 = iArr[1];
        int i3 = iArr[0];
        this.mTouchRect.left = (this.mWidth >> 1) + InputDeviceCompat.SOURCE_ANY;
        this.mTouchRect.top = this.mChildTranslateY;
        RectF rectF = this.mTouchRect;
        rectF.right = rectF.left + 512;
        RectF rectF2 = this.mTouchRect;
        rectF2.bottom = rectF2.top + 600;
        CoverFlowListener<T> coverFlowListener = this.mCoverFlowListener;
        if (coverFlowListener != null) {
            coverFlowListener.imageOnTop(this, i, this.mTouchRect.left, this.mTouchRect.top, this.mTouchRect.right, this.mTouchRect.bottom);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.mScroller.computeScrollOffset()) {
                this.mScroller.abortAnimation();
                invalidate();
            }
            stopLongClick();
            triggleLongClick(motionEvent.getX(), motionEvent.getY());
            touchBegan(motionEvent);
            invalidate();
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            this.mTouchDown = false;
            this.mDrawChildPaint.setAlpha(255);
            touchMoved(motionEvent);
            return true;
        }
        this.mTouchDown = false;
        touchEnded(motionEvent);
        stopLongClick();
        this.mCurrSelectPostion = -16777215;
        this.mDrawChildPaint.setAlpha(255);
        invalidate();
        return true;
    }

    private void triggleLongClick(float f, float f2) {
        if (!this.mTouchRect.contains(f, f2) || this.mLongClickListener == null || !this.topImageClickEnable || this.mLongClickPosted) {
            return;
        }
        int i = this.mTopImageIndex;
        Log.i(TAG, "actuallyPosition ==> " + i);
        this.mLongClickRunnable.setPosition(i);
        StringBuilder sbAppend = new StringBuilder().append("LONG_CLICK_DELAY ==> ");
        int i2 = LONG_CLICK_DELAY;
        Log.i(TAG, sbAppend.append(i2).toString());
        postDelayed(this.mLongClickRunnable, i2);
    }

    private void stopLongClick() {
        CoverFlowView<T>.LongClickRunnable longClickRunnable = this.mLongClickRunnable;
        if (longClickRunnable != null) {
            removeCallbacks(longClickRunnable);
            this.mLongClickPosted = false;
            this.mLongClickTriggled = false;
        }
    }

    private void touchBegan(MotionEvent motionEvent) {
        endAnimation();
        float x = motionEvent.getX();
        this.mTouchStartX = x;
        this.mTouchStartY = motionEvent.getY();
        this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        this.mStartOffset = this.mOffset;
        this.mTouchMoved = false;
        this.mTouchDown = true;
        float f = ((x / this.mWidth) * MOVE_POS_MULTIPLE) - 5.0f;
        this.mTouchStartPos = f;
        this.mTouchStartPos = f / 2.0f;
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.mVelocity = velocityTrackerObtain;
        velocityTrackerObtain.addMovement(motionEvent);
        Rect rect = new Rect(22, 55 - getTop(), 148, 128 - getTop());
        Rect rect2 = new Rect(162, 55 - getTop(), EventUtils.MSG_CHECK_ACTIVITY, 128 - getTop());
        Rect rect3 = new Rect(EventUtils.HANDLER_SOFTKEYBORAD_HIDE_EVENT, 45 - getTop(), 462, 140 - getTop());
        Rect rect4 = new Rect(474, 55 - getTop(), 606, 128 - getTop());
        Rect rect5 = new Rect(622, 45 - getTop(), 746, 140 - getTop());
        if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.mCurrSelectPostion = getActuallyPosition(((int) this.mStartOffset) - 2);
            this.mLastModeOffset = this.mStartOffset - 2.0f;
            return;
        }
        if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.mCurrSelectPostion = getActuallyPosition(((int) this.mStartOffset) - 1);
            this.mLastModeOffset = this.mStartOffset - 1.0f;
            return;
        }
        if (rect3.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.mCurrSelectPostion = getActuallyPosition((int) this.mStartOffset);
            this.mLastModeOffset = this.mStartOffset;
        } else if (rect4.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.mCurrSelectPostion = getActuallyPosition(((int) this.mStartOffset) + 1);
            this.mLastModeOffset = this.mStartOffset + 1.0f;
        } else if (rect5.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.mCurrSelectPostion = getActuallyPosition(((int) this.mStartOffset) + 2);
            this.mLastModeOffset = this.mStartOffset + 2.0f;
        }
    }

    private void touchMoved(MotionEvent motionEvent) {
        float x = (((motionEvent.getX() / this.mWidth) * MOVE_POS_MULTIPLE) - 5.0f) / 2.0f;
        if (!this.mTouchMoved) {
            float fAbs = Math.abs(motionEvent.getX() - this.mTouchStartX);
            float fAbs2 = Math.abs(motionEvent.getY() - this.mTouchStartY);
            if (fAbs < 5.0f && fAbs2 < 5.0f) {
                return;
            }
            this.mTouchMoved = true;
            stopLongClick();
        }
        this.mOffset = (this.mStartOffset + this.mTouchStartPos) - x;
        invalidate();
        this.mVelocity.addMovement(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    private void touchEnded(MotionEvent motionEvent) {
        double xVelocity;
        CoverFlowListener<T> coverFlowListener;
        float x = (((motionEvent.getX() / this.mWidth) * MOVE_POS_MULTIPLE) - 5.0f) / 2.0f;
        if (this.mTouchMoved) {
            float f = this.mStartOffset + (this.mTouchStartPos - x);
            this.mStartOffset = f;
            this.mOffset = f;
            this.mVelocity.addMovement(motionEvent);
            this.mVelocity.computeCurrentVelocity(1000);
            xVelocity = (((double) this.mVelocity.getXVelocity()) / ((double) this.mWidth)) * 1.0d;
            if (xVelocity > 6.0d) {
                xVelocity = 6.0d;
            } else if (xVelocity < -6.0d) {
                xVelocity = -6.0d;
            }
            startAnimation(-xVelocity);
        } else {
            float f2 = this.mOffset;
            if (((double) f2) - Math.floor(f2) != 0.0d) {
                float f3 = this.mStartOffset + (this.mTouchStartPos - x);
                this.mStartOffset = f3;
                this.mOffset = f3;
                this.mVelocity.addMovement(motionEvent);
                this.mVelocity.computeCurrentVelocity(1000);
                xVelocity = (((double) this.mVelocity.getXVelocity()) / ((double) this.mWidth)) * 1.0d;
                if (xVelocity > 6.0d) {
                    xVelocity = 6.0d;
                } else if (xVelocity < -6.0d) {
                    xVelocity = -6.0d;
                }
                startAnimation(-xVelocity);
            } else if (this.mTouchRect != null && (coverFlowListener = this.mCoverFlowListener) != null && this.topImageClickEnable) {
                coverFlowListener.topImageClicked(this, this.mCurrSelectPostion);
            }
        }
        this.mVelocity.clear();
        this.mVelocity.recycle();
    }

    private void startAnimation(double d) {
        if (this.mAnimationRunnable != null) {
            return;
        }
        double d2 = (d * d) / 20.0d;
        if (d < 0.0d) {
            d2 = -d2;
        }
        double dFloor = Math.floor(((double) this.mStartOffset) + d2 + 0.5d);
        float fSqrt = (float) Math.sqrt(Math.abs(dFloor - ((double) this.mStartOffset)) * 10.0d * 2.0d);
        this.mStartSpeed = fSqrt;
        if (dFloor < this.mStartOffset) {
            this.mStartSpeed = -fSqrt;
        }
        this.mDuration = Math.abs(this.mStartSpeed / FRICTION);
        this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = new Runnable() { // from class: com.szchoiceway.view.CoverFlowView.1
            @Override // java.lang.Runnable
            public void run() {
                CoverFlowView.this.driveAnimation();
            }
        };
        this.mAnimationRunnable = runnable;
        post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void driveAnimation() {
        float fCurrentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - this.mStartTime) / 1000.0f;
        if (fCurrentAnimationTimeMillis >= this.mDuration) {
            endAnimation();
        } else {
            updateAnimationAtElapsed(fCurrentAnimationTimeMillis);
            post(this.mAnimationRunnable);
        }
    }

    private void endAnimation() {
        if (this.mAnimationRunnable != null) {
            this.mOffset = (float) Math.floor(((double) this.mOffset) + 0.5d);
            invalidate();
            removeCallbacks(this.mAnimationRunnable);
            this.mAnimationRunnable = null;
        }
    }

    private void updateAnimationAtElapsed(float f) {
        float f2 = this.mDuration;
        if (f > f2) {
            f = f2;
        }
        float fAbs = (Math.abs(this.mStartSpeed) * f) - (((FRICTION * f) * f) / 2.0f);
        if (this.mStartSpeed < 0.0f) {
            fAbs = -fAbs;
        }
        this.mOffset = this.mStartOffset + fAbs;
        invalidate();
    }

    public void invalidatePosition(int i) {
        T t = this.mAdapter;
        if (t == null || i < 0 || i >= t.getCount()) {
            return;
        }
        if (!this.mDrawing) {
            this.mRecycler.removeCachedBitmap(i);
        } else if (!this.mRemoveReflectionPendingArray.contains(Integer.valueOf(i))) {
            this.mRemoveReflectionPendingArray.add(Integer.valueOf(i));
        }
        int i2 = this.mTopImageIndex;
        int i3 = this.VISIBLE_VIEWS;
        if (i < i2 - i3 || i > i2 + i3) {
            return;
        }
        invalidate();
    }

    private int getActuallyPosition(int i) {
        T t = this.mAdapter;
        if (t == null) {
            return -1;
        }
        int count = t.getCount();
        int i2 = i + this.VISIBLE_VIEWS;
        while (true) {
            if (i2 >= 0 && i2 < count) {
                return i2;
            }
            if (i2 < 0) {
                i2 += count;
            } else if (i2 >= count) {
                i2 -= count;
            }
        }
    }

    public void setVisibleImage(int i) {
        if (i % 2 == 0) {
            throw new IllegalArgumentException("visible image must be an odd number");
        }
        int i2 = i / 2;
        this.VISIBLE_VIEWS = i2;
        this.STANDARD_ALPHA = EventUtils.CARTYPE_TULE_HI / i2;
    }

    public void setCoverFlowGravity(CoverFlowGravity coverFlowGravity) {
        this.mGravity = coverFlowGravity;
    }

    public void setCoverFlowLayoutMode(CoverFlowLayoutMode coverFlowLayoutMode) {
        this.mLayoutMode = coverFlowLayoutMode;
    }

    public void setReflectionHeight(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.reflectHeightFraction = i;
    }

    public void setReflectionGap(int i) {
        if (i < 0) {
            i = 0;
        }
        this.reflectGap = i;
    }

    public void disableTopImageClick() {
        this.topImageClickEnable = false;
    }

    public void enableTopImageClick() {
        this.topImageClickEnable = true;
    }

    public void setSelection(int i) {
        int count = this.mAdapter.getCount();
        if (i < 0 || i >= count) {
            throw new IllegalArgumentException("Position want to select can not less than 0 or larger than max of adapter provide!");
        }
        if (this.mTopImageIndex != i) {
            if (this.mScroller.computeScrollOffset()) {
                this.mScroller.abortAnimation();
            }
            int i2 = (int) (this.mOffset * 100.0f);
            this.mScroller.startScroll(i2, 0, ((i - this.VISIBLE_VIEWS) * 100) - i2, 0, Math.min(Math.abs((count + i) - this.mTopImageIndex), Math.abs(i - this.mTopImageIndex)) * 0);
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            this.mOffset = this.mScroller.getCurrX() / 100.0f;
            invalidate();
        }
    }

    public void setTopImageLongClickListener(TopImageLongClickListener topImageLongClickListener) {
        this.mLongClickListener = topImageLongClickListener;
        if (topImageLongClickListener == null) {
            this.mLongClickRunnable = null;
        } else if (this.mLongClickRunnable == null) {
            this.mLongClickRunnable = new LongClickRunnable();
        }
    }

    private class LongClickRunnable implements Runnable {
        private int position;

        private LongClickRunnable() {
        }

        public void setPosition(int i) {
            this.position = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CoverFlowView.this.mLongClickListener != null) {
                Log.e("****", "position *** = " + this.position);
                CoverFlowView.this.mLongClickListener.onLongClick(this.position);
                CoverFlowView.this.mLongClickTriggled = true;
            }
        }
    }

    class RecycleBin {
        final LruCache<Integer, Bitmap> bitmapCache;

        RecycleBin() {
            this.bitmapCache = new LruCache<Integer, Bitmap>(getCacheSize(CoverFlowView.this.getContext())) { // from class: com.szchoiceway.view.CoverFlowView.RecycleBin.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.util.LruCache
                public int sizeOf(Integer num, Bitmap bitmap) {
                    if (Build.VERSION.SDK_INT < 12) {
                        return bitmap.getRowBytes() * bitmap.getHeight();
                    }
                    return bitmap.getByteCount();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.util.LruCache
                public void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
                    if (!z || bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    bitmap.recycle();
                }
            };
        }

        public Bitmap getCachedBitmap(int i) {
            return this.bitmapCache.get(Integer.valueOf(i));
        }

        public void addBitmap2Cache(int i, Bitmap bitmap) {
            this.bitmapCache.put(Integer.valueOf(i), bitmap);
            Runtime.getRuntime().gc();
        }

        public Bitmap removeCachedBitmap(int i) {
            if (i < 0 || i >= this.bitmapCache.size()) {
                return null;
            }
            return this.bitmapCache.remove(Integer.valueOf(i));
        }

        public void clear() {
            this.bitmapCache.evictAll();
        }

        private int getCacheSize(Context context) {
            int memoryClass = (((ActivityManager) context.getSystemService("activity")).getMemoryClass() * 1048576) / 21;
            Log.e("View", "cacheSize == " + memoryClass);
            return memoryClass;
        }
    }

    public void setCurrImage(int i) {
        this.mDrawChildPaint.setAlpha(255);
        invalidate();
    }

    public float getLastModeOffset() {
        return this.mLastModeOffset;
    }

    public void setLastModeOffset(float f) {
        this.mLastModeOffset = f;
    }
}
