package com.szchoiceway.eventcenter.backcarset;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.camera.CameraUtils;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ColorAdjustmentItem extends ItemBase implements View.OnClickListener {
    private static final String TAG = "ColorAdjustmentItem";
    Context mContext;
    View mItemView;
    SysProviderOpt mProvider;
    private long miContrastVal = 128;
    private long miBrightVal = 128;
    private long mSaturation = 144;
    private long mHueVal = 128;

    @Override // com.szchoiceway.eventcenter.backcarset.ItemBase
    public View getSetView(Context context) {
        this.mContext = context;
        this.mItemView = LayoutInflater.from(context).inflate(R.layout.color_adjustment_item, (ViewGroup) null);
        this.mProvider = ((EventService) this.mContext).getSysProviderOpt();
        init();
        return this.mItemView;
    }

    private void init() {
        int[] iArr = {R.id.btnContrassAdd, R.id.btnContrassSub, R.id.btnBrightnessAdd, R.id.btnBrightnessSub, R.id.btnSaturationAdd, R.id.btnSaturationSub, R.id.btnHueAdd, R.id.btnHueSub, R.id.btnRestoreDefault};
        for (int i = 0; i < 9; i++) {
            View viewFindViewById = this.mItemView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SET_Customized_Color_Set, false);
        Log.i(TAG, "init: " + recordBoolean);
        if (recordBoolean) {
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
            case R.id.btnBrightnessAdd /* 1879638131 */:
                long j = this.miBrightVal;
                if (j < 255) {
                    this.miBrightVal = j + 1;
                }
                break;
            case R.id.btnBrightnessSub /* 1879638132 */:
                long j2 = this.miBrightVal;
                if (j2 > 0) {
                    this.miBrightVal = j2 - 1;
                }
                break;
            case R.id.btnContrassAdd /* 1879638139 */:
                long j3 = this.miContrastVal;
                if (j3 < 255) {
                    this.miContrastVal = j3 + 1;
                }
                break;
            case R.id.btnContrassSub /* 1879638140 */:
                long j4 = this.miContrastVal;
                if (j4 > 0) {
                    this.miContrastVal = j4 - 1;
                }
                break;
            case R.id.btnHueAdd /* 1879638148 */:
                long j5 = this.mHueVal;
                if (j5 < 255) {
                    this.mHueVal = j5 + 1;
                }
                break;
            case R.id.btnHueSub /* 1879638149 */:
                long j6 = this.mHueVal;
                if (j6 > 0) {
                    this.mHueVal = j6 - 1;
                }
                break;
            case R.id.btnRestoreDefault /* 1879638162 */:
                this.miContrastVal = 128L;
                this.miBrightVal = 128L;
                this.mSaturation = 144L;
                this.mHueVal = 128L;
                break;
            case R.id.btnSaturationAdd /* 1879638163 */:
                long j7 = this.mSaturation;
                if (j7 < 255) {
                    this.mSaturation = j7 + 1;
                }
                break;
            case R.id.btnSaturationSub /* 1879638164 */:
                long j8 = this.mSaturation;
                if (j8 > 0) {
                    this.mSaturation = j8 - 1;
                }
                break;
        }
        updateColorSet();
    }

    public void updateColorSet() {
        Log.i(TAG, "updateColorSet: " + this.miContrastVal + " | " + this.miBrightVal + " | " + this.mSaturation + " | " + this.mHueVal);
        View view = this.mItemView;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.contrassValue);
            TextView textView2 = (TextView) this.mItemView.findViewById(R.id.brightnessValue);
            TextView textView3 = (TextView) this.mItemView.findViewById(R.id.saturationValue);
            TextView textView4 = (TextView) this.mItemView.findViewById(R.id.hueValue);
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
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            sysProviderOpt.updateRecord(SysProviderOpt.SYS_CONTRAST_SET, "" + this.miContrastVal);
            this.mProvider.updateRecord(SysProviderOpt.SYS_BRIGHT_SET, "" + this.miBrightVal);
            this.mProvider.updateRecord(SysProviderOpt.SYS_MSATURATION_SET, "" + this.mSaturation);
            this.mProvider.updateRecord(SysProviderOpt.SYS_HUE_SET, "" + this.mHueVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_Customized_Color_Set, "1");
        }
    }

    public static void SetCon_bri_hue(long j) {
        if (Build.VERSION.SDK_INT > 33) {
            float f = (float) ((((j >> 24) & 255) - 127.5d) / 127.5d);
            float f2 = (float) ((((j >> 16) & 255) - 127.5d) / 127.5d);
            float f3 = (float) ((((j >> 8) & 255) - 127.5d) / 127.5d);
            float f4 = (float) (((j & 255) - 127.5d) / 127.5d);
            CameraUtils.adjustColors(0, 0, f2, f, f3, f4);
            CameraUtils.adjustColors(0, 1, f2, f, f3, f4);
            CameraUtils.adjustColors(0, 2, f2, f, f3, f4);
            CameraUtils.adjustColors(0, 3, f2, f, f3, f4);
            return;
        }
        try {
            File file = new File(CamerasSignalDetection.BCH_PATH_pr2000k);
            if (Build.VERSION.SDK_INT <= 33) {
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
}
