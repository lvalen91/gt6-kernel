package com.robinhood.ticker;

import android.graphics.Paint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class TickerDrawMetrics {
    private float charBaseline;
    private float charHeight;
    private final Map<Character, Float> charWidths = new HashMap(256);
    private TickerView.ScrollingDirection preferredScrollingDirection = TickerView.ScrollingDirection.ANY;
    private final Paint textPaint;

    TickerDrawMetrics(Paint paint) {
        this.textPaint = paint;
        invalidate();
    }

    float getCharBaseline() {
        return this.charBaseline;
    }

    float getCharHeight() {
        return this.charHeight;
    }

    float getCharWidth(char c) {
        if (c == 0) {
            return 0.0f;
        }
        Float f = this.charWidths.get(Character.valueOf(c));
        if (f != null) {
            return f.floatValue();
        }
        float fMeasureText = this.textPaint.measureText(Character.toString(c));
        this.charWidths.put(Character.valueOf(c), Float.valueOf(fMeasureText));
        return fMeasureText;
    }

    TickerView.ScrollingDirection getPreferredScrollingDirection() {
        return this.preferredScrollingDirection;
    }

    void invalidate() {
        this.charWidths.clear();
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        this.charHeight = fontMetrics.bottom - fontMetrics.top;
        this.charBaseline = -fontMetrics.top;
    }

    void setPreferredScrollingDirection(TickerView.ScrollingDirection scrollingDirection) {
        this.preferredScrollingDirection = scrollingDirection;
    }
}
