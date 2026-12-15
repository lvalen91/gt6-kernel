package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.data.MainItemData;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightSeekBar;
import com.szchoiceway.view.DayNightSeekBar2;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPopupWinWrap implements View.OnClickListener, DayNightSeekBar.OnSeekFreqListener, View.OnTouchListener {
    private MainItemData mainItemData;
    private OnDismissListener onDismissListener;
    private final View popupView;
    private DayNightSeekBar2 sb;
    private TextView tv_show_inform;
    private TextView tv_show_title;
    private WindowManager.LayoutParams wParams;
    private WindowManager wm;

    public interface OnDismissListener {
        void onDismissReal(MainItemData mainItemData);
    }

    public SeekBarPopupWinWrap(Context context, final OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
        View viewInflate = View.inflate(context, R.layout.seekbar_popupwin_layout, null);
        this.popupView = viewInflate;
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        initView(viewInflate);
        createWin(context);
    }

    private void createWin(Context context) {
        this.wm = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.wParams = layoutParams;
        layoutParams.height = -1;
        this.wParams.width = -1;
        this.wParams.type = 2003;
        this.wParams.format = 1;
    }

    private void initView(View popupView) {
        this.tv_show_title = (TextView) popupView.findViewById(R.id.tv_show_title);
        this.tv_show_inform = (TextView) popupView.findViewById(R.id.tv_show_inform);
        this.sb = (DayNightSeekBar2) popupView.findViewById(R.id.sb);
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) popupView.findViewById(R.id.btn_cancel);
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) popupView.findViewById(R.id.btn_real);
        View viewFindViewById = popupView.findViewById(R.id.rl_root);
        View viewFindViewById2 = popupView.findViewById(R.id.rl_tankuandi);
        this.sb.setOnSeekListener(this);
        dayNightImageBtnDrawable.setOnClickListener(this);
        dayNightImageBtnDrawable2.setOnClickListener(this);
        viewFindViewById.setOnTouchListener(this);
        viewFindViewById2.setOnTouchListener(this);
        popupView.findViewById(R.id.rl_seek).setOnClickListener(this);
        enlargeSeekBar();
    }

    private void enlargeSeekBar() {
        Object parent;
        DayNightSeekBar2 dayNightSeekBar2 = this.sb;
        if (dayNightSeekBar2 == null || (parent = dayNightSeekBar2.getParent()) == null) {
            return;
        }
        ((View) parent).setOnTouchListener(new View.OnTouchListener() { // from class: com.szchoiceway.canbus.jly.views.SeekBarPopupWinWrap.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                Rect rect = new Rect();
                SeekBarPopupWinWrap.this.sb.getHitRect(rect);
                if (event.getY() < rect.top - 20 || event.getY() > rect.bottom + 20) {
                    return false;
                }
                float fHeight = rect.top + (rect.height() / 2);
                float x = event.getX() - rect.left;
                if (x < 0.0f || x > rect.width()) {
                    return false;
                }
                return SeekBarPopupWinWrap.this.sb.onTouchEvent(MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), x, fHeight, event.getMetaState()));
            }
        });
    }

    public void showPopupWin(MainItemData mainItemData) {
        this.mainItemData = mainItemData;
        Log.i("TAG", "showPopupWin: " + mainItemData.maxValue + "  |  " + mainItemData.value);
        this.sb.setMax(mainItemData.maxValue);
        this.sb.setProgress(mainItemData.value);
        this.tv_show_title.setText(mainItemData.title);
        if (mainItemData.strValueArr != null) {
            this.tv_show_inform.setText(mainItemData.strValueArr[mainItemData.value]);
        } else {
            this.tv_show_inform.setText(mainItemData.value + "%");
        }
        addWin();
    }

    private void addWin() {
        if (this.popupView.isAttachedToWindow()) {
            return;
        }
        this.wm.addView(this.popupView, this.wParams);
    }

    private void removeWin() {
        if (this.popupView.isAttachedToWindow()) {
            this.wm.removeView(this.popupView);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn_cancel) {
            removeWin();
        } else {
            if (id != R.id.btn_real) {
                return;
            }
            OnDismissListener onDismissListener = this.onDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismissReal(this.mainItemData);
            }
            removeWin();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() != 1) {
            return false;
        }
        if (v.getId() != R.id.rl_root) {
            return v.getId() == R.id.rl_tankuandi;
        }
        removeWin();
        return true;
    }

    @Override // com.szchoiceway.view.DayNightSeekBar.OnSeekFreqListener
    public void onSeekStop(float freq) {
        int i = (int) freq;
        this.mainItemData.value = i;
        if (this.mainItemData.strValueArr != null) {
            this.tv_show_inform.setText(this.mainItemData.strValueArr[i]);
        } else {
            this.tv_show_inform.setText(i + "%");
        }
    }

    @Override // com.szchoiceway.view.DayNightSeekBar.OnSeekFreqListener
    public void onSeeking(float freq) {
        int i = (int) freq;
        if (this.mainItemData.strValueArr != null) {
            this.tv_show_inform.setText(this.mainItemData.strValueArr[i]);
        } else {
            this.tv_show_inform.setText(i + "%");
        }
    }
}
