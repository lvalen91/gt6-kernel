package com.szchoiceway.canbus.jly.views;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class LinearGradientFontSpan extends ReplacementSpan {
    private int mSize;
    private int mode;

    @Override // android.text.style.MetricAffectingSpan, android.text.style.CharacterStyle
    public /* bridge */ /* synthetic */ CharacterStyle getUnderlying() {
        return super.getUnderlying();
    }

    public LinearGradientFontSpan(int mode) {
        this.mode = mode;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        LinearGradient linearGradient;
        paint.descent();
        paint.ascent();
        int i = this.mode;
        if (i == 0) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, paint.descent() - paint.ascent(), new int[]{-16776961, -1}, new float[]{0.1f, 1.0f}, Shader.TileMode.CLAMP);
        } else if (i == 2) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, paint.descent() - paint.ascent(), new int[]{-16721665, -1}, new float[]{0.1f, 1.0f}, Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(this.mSize, 0.0f, 0.0f, 0.0f, new int[]{R.color.colorPrimary, -1, R.color.colorPrimary}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        }
        paint.setShader(linearGradient);
        canvas.drawText(text, start, end, x, y, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        this.mSize = Math.round(paint.measureText(text, start, end));
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        if (fm != null) {
            fm.top = fontMetricsInt.top;
            fm.ascent = fontMetricsInt.ascent;
            fm.descent = fontMetricsInt.descent;
            fm.bottom = fontMetricsInt.bottom;
        }
        return this.mSize;
    }
}
