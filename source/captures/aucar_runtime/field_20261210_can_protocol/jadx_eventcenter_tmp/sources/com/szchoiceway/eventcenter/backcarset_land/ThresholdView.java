package com.szchoiceway.eventcenter.backcarset_land;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CheckBox;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class ThresholdView extends BaseView implements View.OnClickListener {
    private static ThresholdView thresholdView;

    private ThresholdView(Context context) {
        super(context);
    }

    public static synchronized ThresholdView getInstance(Context context) {
        return new ThresholdView(context);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public int getViewId() {
        return R.id.view_speed;
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void initView() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        int[] iArr = {R.id.chkSpeedClose, R.id.chkSpeed30, R.id.chkSpeed50, R.id.chkSpeed80};
        for (int i = 0; i < 4; i++) {
            CheckBox checkBox = (CheckBox) this.mView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 4) {
                    if (recordInteger == i) {
                        checkBox.setChecked(true);
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            }
        }
        if (MultipleUtils.curUIModeNight(this.context.getResources().getConfiguration())) {
            updateNightLayout();
        } else {
            updateDayLayout();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isSelected());
        }
        switch (view.getId()) {
            case R.id.chkSpeed30 /* 1879638209 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "1");
                break;
            case R.id.chkSpeed50 /* 1879638210 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "2");
                break;
            case R.id.chkSpeed80 /* 1879638211 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "3");
                break;
            case R.id.chkSpeedClose /* 1879638212 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "0");
                break;
        }
        refresh();
    }

    public void refresh() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        int[] iArr = {R.id.chkSpeedClose, R.id.chkSpeed30, R.id.chkSpeed50, R.id.chkSpeed80};
        for (int i = 0; i < 4; i++) {
            CheckBox checkBox = (CheckBox) this.mView.findViewById(iArr[i]);
            if (checkBox != null && recordInteger < 4) {
                if (recordInteger == i) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
            }
        }
        if (MultipleUtils.curUIModeNight(this.context.getResources().getConfiguration())) {
            updateNightLayout();
        } else {
            updateDayLayout();
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateDayLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.night_bg));
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_day);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_day);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkSpeed30);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkSpeed50);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chkSpeed80);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkSpeedClose);
        checkBox.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox2.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.night_bg));
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        checkBox.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        if (recordInteger != 0) {
            drawable = drawable2;
        }
        checkBox4.setCompoundDrawables(null, null, drawable, null);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateNightLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.day_bg));
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_night);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_night);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkSpeed30);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkSpeed50);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chkSpeed80);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkSpeedClose);
        checkBox.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox2.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.day_bg));
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        checkBox.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        if (recordInteger != 0) {
            drawable = drawable2;
        }
        checkBox4.setCompoundDrawables(null, null, drawable, null);
    }
}
