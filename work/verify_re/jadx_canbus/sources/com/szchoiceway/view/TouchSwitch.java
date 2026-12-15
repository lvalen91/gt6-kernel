package com.szchoiceway.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes2.dex */
public class TouchSwitch extends SwitchCompat {
    private View.OnClickListener onClick;

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
    }

    public TouchSwitch(Context context) {
        super(context);
    }

    public TouchSwitch(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TouchSwitch(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        this.onClick = l;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (ev.getAction() == 1) {
            View.OnClickListener onClickListener = this.onClick;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            }
            return true;
        }
        return super.onTouchEvent(ev);
    }
}
