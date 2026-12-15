package com.szchoiceway.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class TempPickerView extends View {
    public static final float MARGIN_ALPHA = 1.5f;
    public static final float SPEED = 2.0f;
    public static final String TAG = "PickerView";
    private boolean isInit;
    public CarAirState mCarAirState;
    private int mColorText;
    private int mColorText_day;
    private int mCurrentSelected;
    private List<String> mDataList;
    private float mLastDownY;
    private float mMaxTextAlpha;
    private float mMaxTextSize;
    private float mMinTextAlpha;
    private float mMinTextSize;
    private float mMoveLen;
    private Paint mPaint;
    private int mSelectColorText;
    private onSelectListener mSelectListener;
    private MyTimerTask mTask;
    private int mViewHeight;
    private int mViewWidth;
    private Timer timer;
    Handler updateHandler;

    public interface onSelectListener {
        void onSelect(View v, String text, int curSelect);
    }

    public TempPickerView(Context context) {
        this(context, null);
    }

    public TempPickerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDataList = new ArrayList();
        this.mMaxTextSize = 80.0f;
        this.mMinTextSize = 40.0f;
        this.mMaxTextAlpha = 255.0f;
        this.mMinTextAlpha = 40.0f;
        this.mColorText = ViewCompat.MEASURED_SIZE_MASK;
        this.mSelectColorText = 34047;
        this.mColorText_day = 0;
        this.mMoveLen = 0.0f;
        this.isInit = false;
        this.mCarAirState = CarAirState.getCarAirStateInstance();
        this.updateHandler = new Handler() { // from class: com.szchoiceway.view.TempPickerView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                if (Math.abs(TempPickerView.this.mMoveLen) < 2.0f) {
                    TempPickerView.this.mMoveLen = 0.0f;
                    if (TempPickerView.this.mTask != null) {
                        TempPickerView.this.mTask.cancel();
                        TempPickerView.this.mTask = null;
                        TempPickerView.this.performSelect();
                    }
                } else {
                    TempPickerView.this.mMoveLen -= (TempPickerView.this.mMoveLen / Math.abs(TempPickerView.this.mMoveLen)) * 2.0f;
                }
                TempPickerView.this.invalidate();
            }
        };
        init();
        this.mCurrentSelected = this.mCarAirState.iTempLevel;
        Log.i(TAG, "PickerView_Two: mCurrentSelected == " + this.mCurrentSelected);
    }

    public void setOnSelectListener(onSelectListener listener) {
        this.mSelectListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performSelect() {
        onSelectListener onselectlistener = this.mSelectListener;
        if (onselectlistener != null) {
            onselectlistener.onSelect(this, this.mDataList.get(this.mCurrentSelected), this.mCurrentSelected);
        }
        Log.i(TAG, "drawData: mCurrentSelected = " + this.mCurrentSelected);
    }

    public void setData(List<String> datas) {
        this.mDataList.clear();
        this.mDataList.addAll(datas);
        invalidate();
    }

    public void setSelected(int selected) {
        this.mCurrentSelected = selected;
        List<String> list = this.mDataList;
        if (list == null || list.size() == 0) {
            this.mCurrentSelected = 0;
        }
        if (this.mCurrentSelected >= this.mDataList.size()) {
            this.mCurrentSelected = this.mDataList.size() - 1;
        }
        if (this.mCurrentSelected < 0) {
            this.mCurrentSelected = 0;
        }
        invalidate();
    }

    public int getSelected(int iSelected) {
        this.mCurrentSelected = iSelected;
        invalidate();
        return this.mCurrentSelected;
    }

    private void moveHeadToTail() {
        int i = this.mCurrentSelected + 1;
        this.mCurrentSelected = i;
        if (i >= this.mDataList.size()) {
            this.mCurrentSelected = 0;
        }
    }

    private void moveTailToHead() {
        int i = this.mCurrentSelected - 1;
        this.mCurrentSelected = i;
        if (i < 0) {
            this.mCurrentSelected = this.mDataList.size() - 1;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mViewHeight = getMeasuredHeight();
        this.mViewWidth = getMeasuredWidth();
        float f = this.mViewHeight / 5.8f;
        this.mMaxTextSize = f;
        this.mMinTextSize = f / 1.4f;
        this.isInit = true;
        invalidate();
    }

    private void init() {
        this.timer = new Timer();
        this.mDataList = new ArrayList();
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (XBSRichanRuiQiCan.mInNightMode) {
            this.mPaint.setColor(this.mColorText);
        } else {
            this.mPaint.setColor(this.mColorText_day);
        }
        if (this.isInit) {
            drawData(canvas);
        }
    }

    private void drawData(Canvas canvas) {
        List<String> list = this.mDataList;
        if (list == null || list.size() == 0) {
            return;
        }
        float fParabola = parabola(this.mViewHeight / 3.0f, this.mMoveLen);
        Paint paint = new Paint(1);
        paint.setTextSize(24.0f);
        paint.setColor(this.mSelectColorText);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        float f = this.mMaxTextAlpha;
        float f2 = this.mMinTextAlpha;
        paint.setAlpha((int) (((f - f2) * fParabola) + f2));
        float f3 = (float) (((double) this.mViewWidth) / 2.0d);
        float f4 = (float) ((((double) this.mViewHeight) / 2.0d) + ((double) this.mMoveLen));
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.drawText(this.mDataList.get(this.mCurrentSelected), f3, (float) (((double) f4) - ((((double) fontMetricsInt.bottom) / 2.0d) + (((double) fontMetricsInt.top) / 2.0d))), paint);
        if (this.mDataList.size() > 1 && (this.mDataList.size() != 2 || this.mCurrentSelected != 0)) {
            for (int i = 1; i <= 4; i++) {
                int size = this.mCurrentSelected - i;
                if (size < 0) {
                    size += this.mDataList.size();
                }
                drawOtherText(canvas, size, i, -1);
            }
        }
        if (this.mDataList.size() <= 1) {
            return;
        }
        if (this.mDataList.size() == 2 && this.mCurrentSelected == 1) {
            return;
        }
        for (int i2 = 1; i2 <= 4; i2++) {
            int size2 = this.mCurrentSelected + i2;
            if (size2 >= this.mDataList.size()) {
                size2 -= this.mDataList.size();
            }
            drawOtherText(canvas, size2, i2, 1);
        }
    }

    private void drawOtherText(Canvas canvas, int position, int index, int type) {
        float f = this.mMinTextSize * 1.5f * index;
        float f2 = type;
        float f3 = f + (this.mMoveLen * f2);
        float fParabola = parabola(this.mViewHeight / 4.0f, f3);
        this.mPaint.setTextSize(28.0f);
        Paint paint = this.mPaint;
        float f4 = this.mMaxTextAlpha;
        float f5 = this.mMinTextAlpha;
        paint.setAlpha((int) (((f4 - f5) * fParabola) + f5));
        float f6 = (float) ((((double) this.mViewHeight) / 2.0d) + ((double) (f2 * f3)));
        Paint.FontMetricsInt fontMetricsInt = this.mPaint.getFontMetricsInt();
        canvas.drawText(this.mDataList.get(position), (float) (((double) this.mViewWidth) / 2.0d), (float) (((double) f6) - ((((double) fontMetricsInt.bottom) / 2.0d) + (((double) fontMetricsInt.top) / 2.0d))), this.mPaint);
    }

    private float parabola(float zero, float x) {
        float fPow = (float) (1.0d - Math.pow(x / zero, 2.0d));
        if (fPow < 0.0f) {
            return 0.0f;
        }
        return fPow;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        List<String> list = this.mDataList;
        if (list != null && list.size() != 0) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                doDown(event);
            } else if (actionMasked == 1) {
                doUp(event);
            } else if (actionMasked == 2) {
                doMove(event);
            }
        }
        return true;
    }

    private void doDown(MotionEvent event) {
        MyTimerTask myTimerTask = this.mTask;
        if (myTimerTask != null) {
            myTimerTask.cancel();
            this.mTask = null;
        }
        this.mLastDownY = event.getY();
    }

    private void doMove(MotionEvent event) {
        float y = this.mMoveLen + (event.getY() - this.mLastDownY);
        this.mMoveLen = y;
        float f = this.mMinTextSize;
        if (y > (f * 1.5f) / 2.0f) {
            if (this.mDataList.size() <= 1) {
                if (this.mMoveLen > getHeight() / 3.0f) {
                    this.mMoveLen = getHeight() / 3.0f;
                }
            } else if (this.mDataList.size() != 2 || this.mCurrentSelected != 0) {
                moveTailToHead();
                this.mMoveLen -= this.mMinTextSize * 1.5f;
            } else if (this.mMoveLen > getHeight() / 3.0f) {
                this.mMoveLen = getHeight() / 3.0f;
            }
        } else if (y < (f * (-1.5f)) / 2.0f) {
            if (this.mDataList.size() <= 1) {
                if (this.mMoveLen < (-getHeight()) / 3.0f) {
                    this.mMoveLen = (-getHeight()) / 3.0f;
                }
            } else if (this.mDataList.size() != 2 || this.mCurrentSelected != 1) {
                moveHeadToTail();
                this.mMoveLen += this.mMinTextSize * 1.5f;
            } else if (this.mMoveLen < (-getHeight()) / 3.0f) {
                this.mMoveLen = (-getHeight()) / 3.0f;
            }
        }
        this.mLastDownY = event.getY();
        invalidate();
    }

    private void doUp(MotionEvent event) {
        if (Math.abs(this.mMoveLen) < 1.0E-4d) {
            this.mMoveLen = 0.0f;
            return;
        }
        MyTimerTask myTimerTask = this.mTask;
        if (myTimerTask != null) {
            myTimerTask.cancel();
            this.mTask = null;
        }
        MyTimerTask myTimerTask2 = new MyTimerTask(this.updateHandler);
        this.mTask = myTimerTask2;
        this.timer.schedule(myTimerTask2, 0L, 10L);
    }

    class MyTimerTask extends TimerTask {
        Handler handler;

        public MyTimerTask(Handler handler) {
            this.handler = handler;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Handler handler = this.handler;
            handler.sendMessage(handler.obtainMessage());
        }
    }
}
