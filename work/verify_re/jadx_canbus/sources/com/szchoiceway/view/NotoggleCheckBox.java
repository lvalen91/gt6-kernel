package com.szchoiceway.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: loaded from: classes2.dex */
public class NotoggleCheckBox extends RadioButton {
    @Override // android.widget.RadioButton, android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
    }

    public NotoggleCheckBox(Context context) {
        super(context);
    }

    public NotoggleCheckBox(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public NotoggleCheckBox(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public NotoggleCheckBox(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
}
