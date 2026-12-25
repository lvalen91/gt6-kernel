package com.szchoiceway.eventcenter.backcarset_land;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CheckBox;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class SignalView extends BaseView implements View.OnClickListener {
    private static SignalView signalView;

    private SignalView(Context context) {
        super(context);
    }

    public static synchronized SignalView getInstance(Context context) {
        return new SignalView(context);
    }

    private void setSignalState(String str) throws Throwable {
        File file = new File(CamerasSignalDetection.PATH_PR2000);
        if (!file.exists()) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(String.valueOf(str).getBytes());
                        fileOutputStream2.close();
                    } catch (FileNotFoundException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (FileNotFoundException e6) {
                e = e6;
            } catch (IOException e7) {
                e = e7;
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public int getViewId() {
        return R.id.view_signal;
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void initView() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        int[] iArr = {R.id.chkAuto, R.id.chkNtsc, R.id.chkPal, R.id.chk720P_25HZ, R.id.chk1080P_25HZ, R.id.chk720P_60HZ};
        for (int i = 0; i < 6; i++) {
            CheckBox checkBox = (CheckBox) this.mView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 6) {
                    if (recordInteger == i) {
                        checkBox.setChecked(true);
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.chk1080P_25HZ /* 1879638197 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "4");
                break;
            case R.id.chk720P_25HZ /* 1879638199 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "3");
                break;
            case R.id.chk720P_60HZ /* 1879638201 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "5");
                break;
            case R.id.chkAuto /* 1879638202 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "0");
                break;
            case R.id.chkNtsc /* 1879638205 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "1");
                break;
            case R.id.chkPal /* 1879638207 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, "2");
                break;
        }
        refresh();
    }

    public void refresh() throws Throwable {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        if (MultipleUtils.curUIModeNight(this.context.getResources().getConfiguration())) {
            updateNightLayout();
        } else {
            updateDayLayout();
        }
        setSignalState("v" + recordInteger);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateDayLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.night_bg));
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkAuto);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chk720P_25HZ);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chk1080P_25HZ);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkNtsc);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkPal);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chk720P_60HZ);
        checkBox.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox2.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox5.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox6.setTextColor(this.context.getColor(R.color.night_bg));
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_day);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_day);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        checkBox.setCompoundDrawables(null, null, recordInteger == 0 ? drawable : drawable2, null);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 4 ? drawable : drawable2, null);
        checkBox4.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox5.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        if (recordInteger != 5) {
            drawable = drawable2;
        }
        checkBox6.setCompoundDrawables(null, null, drawable, null);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateNightLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.day_bg));
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkAuto);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chk720P_25HZ);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chk1080P_25HZ);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkNtsc);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkPal);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chk720P_60HZ);
        checkBox.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox2.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox5.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox6.setTextColor(this.context.getColor(R.color.day_bg));
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_night);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_night);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        checkBox.setCompoundDrawables(null, null, recordInteger == 0 ? drawable : drawable2, null);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 4 ? drawable : drawable2, null);
        checkBox4.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox5.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        if (recordInteger != 5) {
            drawable = drawable2;
        }
        checkBox6.setCompoundDrawables(null, null, drawable, null);
    }
}
