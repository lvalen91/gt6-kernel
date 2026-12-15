package com.szchoiceway.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes2.dex */
public class TempView extends AppCompatTextView {
    protected SysProviderOpt mProvider;
    protected float mTemperature;

    public static float convertCentigradeToFahrenheit(float value) {
        return ((value * 9.0f) / 5.0f) + 32.0f;
    }

    public TempView(Context context) {
        super(context);
        this.mTemperature = 0.0f;
        this.mProvider = new SysProviderOpt(context);
    }

    public TempView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTemperature = 0.0f;
        this.mProvider = new SysProviderOpt(context);
    }

    public TempView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTemperature = 0.0f;
        this.mProvider = new SysProviderOpt(context);
    }

    public static boolean getUnitT(String text) {
        String[] strArr = {"F", "Ｆ", "f", "ｆ", "°F", "℉"};
        for (int i = 0; i < 6; i++) {
            int iIndexOf = text.indexOf(strArr[i]);
            Log.i("TempView", "getUnitT index = " + iIndexOf);
            if (iIndexOf >= 0) {
                return true;
            }
        }
        return false;
    }

    public static String getFloatFromTemperatureString(String text) {
        return text.replace("°", "").replace("︒", "").replace("︒", "").replace("F", "").replace("Ｆ", "").replace("f", "").replace("ｆ", "").replace("°F", "").replace("℉", "").replace("C", "").replace("Ｃ", "").replace("c", "").replace("ｃ", "").replace("℃", "").replace("°C", "").replace("Level", "").replaceAll("\\s*", "");
    }

    protected boolean isTextValidDecimal(String text) {
        return (this.mContext.getText(R.string.lbl_lo).equals(text) || this.mContext.getText(R.string.lbl_hi).equals(text) || text == null || "".equals(text) || this.mContext.getText(R.string.lbl_auto).equals(text) || "--".equals(text) || "--.-".equals(text)) ? false : true;
    }

    public void setText(String showTxt) {
        if (showTxt == null) {
            return;
        }
        super.setText((CharSequence) showTxt);
    }

    public void setTextOutsideTemp(String showTxt) {
        if (showTxt == null) {
            return;
        }
        String floatFromTemperatureString = getFloatFromTemperatureString(showTxt);
        try {
            this.mTemperature = Float.valueOf(floatFromTemperatureString).floatValue();
            if (!this.mProvider.getRecordBoolean("Sys_Tmp_Unit_set", false)) {
                this.mTemperature = (int) ((((double) this.mTemperature) * 1.8d) + 32.0d);
                floatFromTemperatureString = ((int) this.mTemperature) + "°F";
            } else {
                floatFromTemperatureString = floatFromTemperatureString + "°C";
            }
        } catch (Exception unused) {
        }
        super.setText((CharSequence) floatFromTemperatureString);
    }

    public void setTextTempLevel(String showTxt) {
        if (showTxt == null) {
            return;
        }
        super.setText((CharSequence) showTxt);
    }
}
