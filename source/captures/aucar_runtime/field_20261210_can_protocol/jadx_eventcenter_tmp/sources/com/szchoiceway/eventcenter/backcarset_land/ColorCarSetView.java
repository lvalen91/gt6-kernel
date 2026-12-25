package com.szchoiceway.eventcenter.backcarset_land;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ColorCarSetView extends BaseView implements View.OnClickListener {
    private static final String TAG = "ColorCarSetView";
    private static ColorCarSetView colorCarSetView;
    private long mHueVal;
    private long mSaturation;
    private long miBrightVal;
    private long miContrastVal;

    private ColorCarSetView(Context context) {
        super(context);
        this.miContrastVal = 128L;
        this.miBrightVal = 128L;
        this.mSaturation = 144L;
        this.mHueVal = 128L;
    }

    public static void SetCon_bri_hue(long j) {
        try {
            File file = new File(CamerasSignalDetection.BCH_PATH_pr2000k);
            if (Build.VERSION.SDK_INT >= 31) {
                SystemProperties.set("sys.pr2000.writable", "1");
                file = new File(CamerasSignalDetection.BCH_PATH_pr2000k_A13);
            }
            if (file.exists()) {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                String str = "" + j + "\u0000";
                Log.i(TAG, "SetCon_bri_hue str " + str);
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
            }
        } catch (IOException e) {
            Log.e(TAG, "SetCon_bri_hue error " + e.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static synchronized ColorCarSetView getInstance(Context context) {
        return new ColorCarSetView(context);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public int getViewId() {
        return R.id.view_color_set;
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void initView() {
        int[] iArr = {R.id.btnContrassAdd, R.id.btnContrassSub, R.id.btnBrightnessAdd, R.id.btnBrightnessSub, R.id.btnSaturationAdd, R.id.btnSaturationSub, R.id.btnHueAdd, R.id.btnHueSub, R.id.btnRestoreDefault};
        for (int i = 0; i < 9; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SET_Customized_Color_Set, false)) {
            this.miContrastVal = this.mProvider.getRecordLong(SysProviderOpt.SYS_CONTRAST_SET, this.miContrastVal);
            this.miBrightVal = this.mProvider.getRecordLong(SysProviderOpt.SYS_BRIGHT_SET, this.miBrightVal);
            this.mSaturation = this.mProvider.getRecordLong(SysProviderOpt.SYS_MSATURATION_SET, this.mSaturation);
            this.mHueVal = this.mProvider.getRecordLong(SysProviderOpt.SYS_HUE_SET, this.mHueVal);
        }
        updateColorSet();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnBrightnessAdd /* 1879638130 */:
                long j = this.miBrightVal;
                if (j < 255) {
                    this.miBrightVal = j + 1;
                }
                break;
            case R.id.btnBrightnessSub /* 1879638131 */:
                long j2 = this.miBrightVal;
                if (j2 > 0) {
                    this.miBrightVal = j2 - 1;
                }
                break;
            case R.id.btnContrassAdd /* 1879638138 */:
                long j3 = this.miContrastVal;
                if (j3 < 255) {
                    this.miContrastVal = j3 + 1;
                }
                break;
            case R.id.btnContrassSub /* 1879638139 */:
                long j4 = this.miContrastVal;
                if (j4 > 0) {
                    this.miContrastVal = j4 - 1;
                }
                break;
            case R.id.btnHueAdd /* 1879638147 */:
                long j5 = this.mHueVal;
                if (j5 < 255) {
                    this.mHueVal = j5 + 1;
                }
                break;
            case R.id.btnHueSub /* 1879638148 */:
                long j6 = this.mHueVal;
                if (j6 > 0) {
                    this.mHueVal = j6 - 1;
                }
                break;
            case R.id.btnRestoreDefault /* 1879638161 */:
                this.miContrastVal = 128L;
                this.miBrightVal = 128L;
                this.mSaturation = 144L;
                this.mHueVal = 128L;
                break;
            case R.id.btnSaturationAdd /* 1879638162 */:
                long j7 = this.mSaturation;
                if (j7 < 255) {
                    this.mSaturation = j7 + 1;
                }
                break;
            case R.id.btnSaturationSub /* 1879638163 */:
                long j8 = this.mSaturation;
                if (j8 > 0) {
                    this.mSaturation = j8 - 1;
                }
                break;
        }
        updateColorSet();
    }

    public void updateColorSet() {
        if (this.mView != null) {
            TextView textView = (TextView) this.mView.findViewById(R.id.contrassValue);
            TextView textView2 = (TextView) this.mView.findViewById(R.id.brightnessValue);
            TextView textView3 = (TextView) this.mView.findViewById(R.id.saturationValue);
            TextView textView4 = (TextView) this.mView.findViewById(R.id.hueValue);
            if (textView != null) {
                textView.setText("" + this.miContrastVal);
            }
            if (textView2 != null) {
                textView2.setText("" + this.miBrightVal);
            }
            if (textView3 != null) {
                textView3.setText("" + this.mSaturation);
            }
            if (textView4 != null) {
                textView4.setText("" + this.mHueVal);
            }
        }
        SetCon_bri_hue((this.miContrastVal << 24) + (this.miBrightVal << 16) + (this.mSaturation << 8) + this.mHueVal);
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_CONTRAST_SET, "" + this.miContrastVal);
            this.mProvider.updateRecord(SysProviderOpt.SYS_BRIGHT_SET, "" + this.miBrightVal);
            this.mProvider.updateRecord(SysProviderOpt.SYS_MSATURATION_SET, "" + this.mSaturation);
            this.mProvider.updateRecord(SysProviderOpt.SYS_HUE_SET, "" + this.mHueVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_Customized_Color_Set, "1");
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateDayLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.night_bg));
        TextView textView = (TextView) this.mView.findViewById(R.id.btnRestoreDefault);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHue);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.hueValue);
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvBrightness);
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvSaturation);
        TextView textView6 = (TextView) this.mView.findViewById(R.id.contrassValue);
        TextView textView7 = (TextView) this.mView.findViewById(R.id.brightnessValue);
        TextView textView8 = (TextView) this.mView.findViewById(R.id.saturationValue);
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvContrass);
        textView.setTextColor(this.context.getColor(R.color.night_bg));
        textView2.setTextColor(this.context.getColor(R.color.night_bg));
        textView3.setTextColor(this.context.getColor(R.color.night_bg));
        textView8.setTextColor(this.context.getColor(R.color.night_bg));
        textView5.setTextColor(this.context.getColor(R.color.night_bg));
        textView4.setTextColor(this.context.getColor(R.color.night_bg));
        textView7.setTextColor(this.context.getColor(R.color.night_bg));
        textView6.setTextColor(this.context.getColor(R.color.night_bg));
        textView9.setTextColor(this.context.getColor(R.color.night_bg));
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.btnContrassSub);
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.btnContrassAdd);
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.btnBrightnessSub);
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.btnBrightnessAdd);
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.btnSaturationSub);
        ImageView imageView6 = (ImageView) this.mView.findViewById(R.id.btnSaturationAdd);
        ImageView imageView7 = (ImageView) this.mView.findViewById(R.id.btnHueSub);
        ImageView imageView8 = (ImageView) this.mView.findViewById(R.id.btnHueAdd);
        Drawable drawable = this.context.getDrawable(R.drawable.arrow);
        imageView.setImageDrawable(drawable);
        imageView2.setImageDrawable(drawable);
        imageView3.setImageDrawable(drawable);
        imageView4.setImageDrawable(drawable);
        imageView5.setImageDrawable(drawable);
        imageView6.setImageDrawable(drawable);
        imageView7.setImageDrawable(drawable);
        imageView8.setImageDrawable(drawable);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateNightLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.day_bg));
        TextView textView = (TextView) this.mView.findViewById(R.id.btnRestoreDefault);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHue);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.hueValue);
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvBrightness);
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvSaturation);
        TextView textView6 = (TextView) this.mView.findViewById(R.id.contrassValue);
        TextView textView7 = (TextView) this.mView.findViewById(R.id.brightnessValue);
        TextView textView8 = (TextView) this.mView.findViewById(R.id.saturationValue);
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvContrass);
        textView.setTextColor(this.context.getColor(R.color.day_bg));
        textView2.setTextColor(this.context.getColor(R.color.day_bg));
        textView3.setTextColor(this.context.getColor(R.color.day_bg));
        textView8.setTextColor(this.context.getColor(R.color.day_bg));
        textView5.setTextColor(this.context.getColor(R.color.day_bg));
        textView4.setTextColor(this.context.getColor(R.color.day_bg));
        textView7.setTextColor(this.context.getColor(R.color.day_bg));
        textView6.setTextColor(this.context.getColor(R.color.day_bg));
        textView9.setTextColor(this.context.getColor(R.color.day_bg));
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.btnContrassSub);
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.btnContrassAdd);
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.btnBrightnessSub);
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.btnBrightnessAdd);
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.btnSaturationSub);
        ImageView imageView6 = (ImageView) this.mView.findViewById(R.id.btnSaturationAdd);
        ImageView imageView7 = (ImageView) this.mView.findViewById(R.id.btnHueSub);
        ImageView imageView8 = (ImageView) this.mView.findViewById(R.id.btnHueAdd);
        Drawable drawable = this.context.getDrawable(R.drawable.arrow_night);
        imageView.setImageDrawable(drawable);
        imageView2.setImageDrawable(drawable);
        imageView3.setImageDrawable(drawable);
        imageView4.setImageDrawable(drawable);
        imageView5.setImageDrawable(drawable);
        imageView6.setImageDrawable(drawable);
        imageView7.setImageDrawable(drawable);
        imageView8.setImageDrawable(drawable);
    }
}
