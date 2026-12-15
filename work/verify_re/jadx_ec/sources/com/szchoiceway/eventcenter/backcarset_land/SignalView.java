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

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public int getViewId() {
        return R.id.view_signal;
    }

    public static synchronized SignalView getInstance(Context context) {
        return new SignalView(context);
    }

    private SignalView(Context context) {
        super(context);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void initView() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        int[] iArr = {R.id.chkAuto, R.id.chkNtsc, R.id.chkPal, R.id.chk720P_25HZ, R.id.chk1080P_25HZ, R.id.chk720P_60HZ, R.id.chk1080P_30HZ, R.id.chk720P_30HZ, R.id.chkPal_60, R.id.chkAHD_720P_50HZ, R.id.chkTVI_720P_25HZ, R.id.chkTVI_720P_30HZ, R.id.chkTVI_1080P_25HZ, R.id.chkTVI_1080P_30HZ};
        for (int i = 0; i < 14; i++) {
            CheckBox checkBox = (CheckBox) this.mView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 14) {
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
        int i = 1;
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.chk1080P_25HZ /* 1879638199 */:
                i = 4;
                break;
            case R.id.chk1080P_30HZ /* 1879638200 */:
                i = 6;
                break;
            case R.id.chk720P_25HZ /* 1879638201 */:
                i = 3;
                break;
            case R.id.chk720P_30HZ /* 1879638202 */:
                i = 7;
                break;
            case R.id.chk720P_60HZ /* 1879638203 */:
                i = 5;
                break;
            case R.id.chkAHD_720P_50HZ /* 1879638204 */:
                i = 9;
                break;
            case R.id.chkAuto /* 1879638205 */:
            case R.id.chkCameraMirrorOff /* 1879638206 */:
            case R.id.chkCameraMirrorOn /* 1879638207 */:
            case R.id.chkOpenBluetooth /* 1879638209 */:
            case R.id.chkSpeed30 /* 1879638212 */:
            case R.id.chkSpeed50 /* 1879638213 */:
            case R.id.chkSpeed80 /* 1879638214 */:
            case R.id.chkSpeedClose /* 1879638215 */:
            default:
                i = 0;
                break;
            case R.id.chkNtsc /* 1879638208 */:
                break;
            case R.id.chkPal /* 1879638210 */:
                i = 2;
                break;
            case R.id.chkPal_60 /* 1879638211 */:
                i = 8;
                break;
            case R.id.chkTVI_1080P_25HZ /* 1879638216 */:
                i = 12;
                break;
            case R.id.chkTVI_1080P_30HZ /* 1879638217 */:
                i = 13;
                break;
            case R.id.chkTVI_720P_25HZ /* 1879638218 */:
                i = 10;
                break;
            case R.id.chkTVI_720P_30HZ /* 1879638219 */:
                i = 11;
                break;
        }
        this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, i + "");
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
    public void updateNightLayout() {
        CheckBox checkBox;
        this.mView.setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line8).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line9).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line10).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line11).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line12).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line13).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line14).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line15).setBackgroundColor(this.context.getColor(R.color.day_bg));
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkAuto);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chk720P_25HZ);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chk1080P_25HZ);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkNtsc);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chkPal);
        CheckBox checkBox7 = (CheckBox) this.mView.findViewById(R.id.chk720P_60HZ);
        CheckBox checkBox8 = (CheckBox) this.mView.findViewById(R.id.chk1080P_30HZ);
        CheckBox checkBox9 = (CheckBox) this.mView.findViewById(R.id.chk720P_30HZ);
        CheckBox checkBox10 = (CheckBox) this.mView.findViewById(R.id.chkPal_60);
        CheckBox checkBox11 = (CheckBox) this.mView.findViewById(R.id.chkAHD_720P_50HZ);
        CheckBox checkBox12 = (CheckBox) this.mView.findViewById(R.id.chkTVI_720P_25HZ);
        CheckBox checkBox13 = (CheckBox) this.mView.findViewById(R.id.chkTVI_720P_30HZ);
        CheckBox checkBox14 = (CheckBox) this.mView.findViewById(R.id.chkTVI_1080P_25HZ);
        CheckBox checkBox15 = (CheckBox) this.mView.findViewById(R.id.chkTVI_1080P_30HZ);
        checkBox2.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox5.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox6.setTextColor(this.context.getColor(R.color.day_bg));
        checkBox7.setTextColor(this.context.getColor(R.color.day_bg));
        if (checkBox8 != null) {
            checkBox8.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox9 != null) {
            checkBox9.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox10 != null) {
            checkBox10.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox11 != null) {
            checkBox11.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox12 != null) {
            checkBox12.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox13 != null) {
            checkBox13.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox14 != null) {
            checkBox14.setTextColor(this.context.getColor(R.color.day_bg));
        }
        if (checkBox15 != null) {
            checkBox = checkBox15;
            checkBox.setTextColor(this.context.getColor(R.color.day_bg));
        } else {
            checkBox = checkBox15;
        }
        CheckBox checkBox16 = checkBox;
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_night);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_night);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 0 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        checkBox4.setCompoundDrawables(null, null, recordInteger == 4 ? drawable : drawable2, null);
        checkBox5.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox6.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        checkBox7.setCompoundDrawables(null, null, recordInteger == 5 ? drawable : drawable2, null);
        if (checkBox8 != null) {
            checkBox8.setCompoundDrawables(null, null, recordInteger == 6 ? drawable : drawable2, null);
        }
        if (checkBox9 != null) {
            checkBox9.setCompoundDrawables(null, null, recordInteger == 7 ? drawable : drawable2, null);
        }
        if (checkBox10 != null) {
            checkBox10.setCompoundDrawables(null, null, recordInteger == 8 ? drawable : drawable2, null);
        }
        if (checkBox11 != null) {
            checkBox11.setCompoundDrawables(null, null, recordInteger == 9 ? drawable : drawable2, null);
        }
        if (checkBox12 != null) {
            checkBox12.setCompoundDrawables(null, null, recordInteger == 10 ? drawable : drawable2, null);
        }
        if (checkBox13 != null) {
            checkBox13.setCompoundDrawables(null, null, recordInteger == 11 ? drawable : drawable2, null);
        }
        if (checkBox14 != null) {
            checkBox14.setCompoundDrawables(null, null, recordInteger == 12 ? drawable : drawable2, null);
        }
        if (checkBox16 != null) {
            if (recordInteger != 13) {
                drawable = drawable2;
            }
            checkBox16.setCompoundDrawables(null, null, drawable, null);
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateDayLayout() {
        CheckBox checkBox;
        this.mView.setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line8).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line9).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line10).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line11).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line12).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line13).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line14).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line15).setBackgroundColor(this.context.getColor(R.color.night_bg));
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkAuto);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chk720P_25HZ);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chk1080P_25HZ);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkNtsc);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chkPal);
        CheckBox checkBox7 = (CheckBox) this.mView.findViewById(R.id.chk720P_60HZ);
        CheckBox checkBox8 = (CheckBox) this.mView.findViewById(R.id.chk1080P_30HZ);
        CheckBox checkBox9 = (CheckBox) this.mView.findViewById(R.id.chk720P_30HZ);
        CheckBox checkBox10 = (CheckBox) this.mView.findViewById(R.id.chkPal_60);
        CheckBox checkBox11 = (CheckBox) this.mView.findViewById(R.id.chkAHD_720P_50HZ);
        CheckBox checkBox12 = (CheckBox) this.mView.findViewById(R.id.chkTVI_720P_25HZ);
        CheckBox checkBox13 = (CheckBox) this.mView.findViewById(R.id.chkTVI_720P_30HZ);
        CheckBox checkBox14 = (CheckBox) this.mView.findViewById(R.id.chkTVI_1080P_25HZ);
        CheckBox checkBox15 = (CheckBox) this.mView.findViewById(R.id.chkTVI_1080P_30HZ);
        checkBox2.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox3.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox4.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox5.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox6.setTextColor(this.context.getColor(R.color.night_bg));
        checkBox7.setTextColor(this.context.getColor(R.color.night_bg));
        if (checkBox8 != null) {
            checkBox8.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox9 != null) {
            checkBox9.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox10 != null) {
            checkBox10.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox11 != null) {
            checkBox11.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox12 != null) {
            checkBox12.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox13 != null) {
            checkBox13.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox14 != null) {
            checkBox14.setTextColor(this.context.getColor(R.color.night_bg));
        }
        if (checkBox15 != null) {
            checkBox = checkBox15;
            checkBox.setTextColor(this.context.getColor(R.color.night_bg));
        } else {
            checkBox = checkBox15;
        }
        CheckBox checkBox16 = checkBox;
        Drawable drawable = this.context.getDrawable(R.drawable.chwy_ui4_xuanze_day);
        Drawable drawable2 = this.context.getDrawable(R.drawable.chwy_ui4_weixuanze_day);
        int dimensionPixelSize = (int) (this.mView.getResources().getDimensionPixelSize(R.dimen.set_item_content_checkbox_height) * 0.8f);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        checkBox2.setCompoundDrawables(null, null, recordInteger == 0 ? drawable : drawable2, null);
        checkBox3.setCompoundDrawables(null, null, recordInteger == 3 ? drawable : drawable2, null);
        checkBox4.setCompoundDrawables(null, null, recordInteger == 4 ? drawable : drawable2, null);
        checkBox5.setCompoundDrawables(null, null, recordInteger == 1 ? drawable : drawable2, null);
        checkBox6.setCompoundDrawables(null, null, recordInteger == 2 ? drawable : drawable2, null);
        checkBox7.setCompoundDrawables(null, null, recordInteger == 5 ? drawable : drawable2, null);
        if (checkBox8 != null) {
            checkBox8.setCompoundDrawables(null, null, recordInteger == 6 ? drawable : drawable2, null);
        }
        if (checkBox9 != null) {
            checkBox9.setCompoundDrawables(null, null, recordInteger == 7 ? drawable : drawable2, null);
        }
        if (checkBox10 != null) {
            checkBox10.setCompoundDrawables(null, null, recordInteger == 8 ? drawable : drawable2, null);
        }
        if (checkBox11 != null) {
            checkBox11.setCompoundDrawables(null, null, recordInteger == 9 ? drawable : drawable2, null);
        }
        if (checkBox12 != null) {
            checkBox12.setCompoundDrawables(null, null, recordInteger == 10 ? drawable : drawable2, null);
        }
        if (checkBox13 != null) {
            checkBox13.setCompoundDrawables(null, null, recordInteger == 11 ? drawable : drawable2, null);
        }
        if (checkBox14 != null) {
            checkBox14.setCompoundDrawables(null, null, recordInteger == 12 ? drawable : drawable2, null);
        }
        if (checkBox16 != null) {
            if (recordInteger != 13) {
                drawable = drawable2;
            }
            checkBox16.setCompoundDrawables(null, null, drawable, null);
        }
    }
}
