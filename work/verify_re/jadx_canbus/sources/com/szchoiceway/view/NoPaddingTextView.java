package com.szchoiceway.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class NoPaddingTextView extends AppCompatTextView {
    private Rect mBounds;
    private Paint mPaint;
    private Boolean mRemoveFontPadding;

    public NoPaddingTextView(Context context) {
        super(context);
        this.mPaint = getPaint();
        this.mBounds = new Rect();
        this.mRemoveFontPadding = false;
    }

    public NoPaddingTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaint = getPaint();
        this.mBounds = new Rect();
        this.mRemoveFontPadding = false;
        initAttributes(context, attrs);
    }

    public NoPaddingTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mPaint = getPaint();
        this.mBounds = new Rect();
        this.mRemoveFontPadding = false;
        initAttributes(context, attrs);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.mRemoveFontPadding.booleanValue()) {
            calculateTextParams();
            setMeasuredDimension(this.mBounds.right - this.mBounds.left, (-this.mBounds.top) + this.mBounds.bottom);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        drawText(canvas);
    }

    private void initAttributes(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.NoPaddingTextView);
        this.mRemoveFontPadding = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    private String calculateTextParams() {
        String string = getText().toString();
        int length = string.length();
        this.mPaint.getTextBounds(string, 0, length, this.mBounds);
        if (length == 0) {
            Rect rect = this.mBounds;
            rect.right = rect.left;
        }
        return string;
    }

    private void drawText(Canvas canvas) {
        String strCalculateTextParams = calculateTextParams();
        int i = this.mBounds.left;
        int i2 = this.mBounds.bottom;
        Rect rect = this.mBounds;
        rect.offset(-rect.left, -this.mBounds.top);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(getCurrentTextColor());
        canvas.drawText(strCalculateTextParams, -i, this.mBounds.bottom - i2, this.mPaint);
    }
}
