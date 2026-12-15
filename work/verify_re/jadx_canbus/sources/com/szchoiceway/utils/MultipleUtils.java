package com.szchoiceway.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MultipleUtils {
    public static final int HORIZONTAL = 0;
    private static final String TAG = "MultipleUtils";
    public static final int VERTICAL = 1;
    private static float sNoncompatDensity = 0.0f;
    private static float sNoncompatScaledDensity = 0.0f;
    public static float sScaledDensity = 1.0f;
    public static float sTargetDensity = 1.0f;

    public static String formatTime(int time) {
        int i = time / 60;
        if ((i / 60) / 1000 > 0) {
            return String.format(Locale.CHINA, "%02d:%02d:%02d", Long.valueOf((time / 3600000) % 24), Long.valueOf((time / 60000) % 60), Long.valueOf((time / 1000) % 60));
        }
        if (i / 1000 > 0) {
            return String.format(Locale.CHINA, "00:%02d:%02d", Long.valueOf((time / 60000) % 60), Long.valueOf((time / 1000) % 60));
        }
        return String.format(Locale.CHINA, "00:00:%02d", Long.valueOf((time / 1000) % 60));
    }

    public static void setCustomDensity(Activity activity, final Application application) {
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Log.i(TAG, "setCustomDensity: " + i + "  |  " + i2);
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity * application.getResources().getConfiguration().fontScale;
        float f = i2 * 1.0f;
        float f2 = i * 1.0f;
        float f3 = ((f / 1640.0f) + (f2 / 1080.0f)) * 0.5f;
        if (isLandscape(application)) {
            f3 = ((f / 720.0f) + (f2 / 1920.0f)) * 0.5f;
        }
        int i3 = (int) (160.0f * f3);
        sTargetDensity = f3;
        displayMetrics.density = f3;
        displayMetrics.scaledDensity = f3;
        displayMetrics.densityDpi = i3;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f3;
            displayMetrics2.scaledDensity = f3;
            displayMetrics2.densityDpi = i3;
        }
        Log.i("TAG", "setCustomDensity: " + f3 + "  |   " + f3 + " | " + i3);
    }

    public static void setCustomDensity(Activity activity, final Resources resources, int orientation) {
        if (resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity / resources.getConfiguration().fontScale;
        float f = 2.0f;
        if (orientation == 1) {
            if ((displayMetrics.heightPixels != 1640 || displayMetrics.widthPixels != 1200) && (displayMetrics.heightPixels != 1080 || displayMetrics.widthPixels != 1920)) {
                f = (displayMetrics.widthPixels == 1440 && displayMetrics.heightPixels == 1640) ? (((i2 * 1.0f) / 820.0f) + ((i * 1.0f) / 540.0f)) * 0.5f : (displayMetrics.widthPixels * 2.0f) / 1080;
            }
        } else {
            f = (displayMetrics.heightPixels * 1.5f) / 720;
        }
        int i3 = (int) (160.0f * f);
        sTargetDensity = f;
        displayMetrics.density = f;
        displayMetrics.scaledDensity = f;
        displayMetrics.densityDpi = i3;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f;
            displayMetrics2.scaledDensity = f;
            displayMetrics2.densityDpi = i3;
        }
        Log.i("TAG", "setCustomDensity: " + f + "  |   " + f + " | " + i3);
    }

    public static void setCustomDensity2(Activity activity, final Resources resources, int orientation) {
        if (resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity / resources.getConfiguration().fontScale;
        float f = 2.0f;
        if (orientation == 1) {
            if ((displayMetrics.heightPixels != 1640 || displayMetrics.widthPixels != 1200) && (displayMetrics.heightPixels != 720 || displayMetrics.widthPixels != 1920)) {
                f = (displayMetrics.widthPixels == 1440 && displayMetrics.heightPixels == 1640) ? (((i2 * 1.0f) / 820.0f) + ((i * 1.0f) / 540.0f)) * 0.5f : (displayMetrics.widthPixels * 2.0f) / 1080;
            }
        } else {
            f = (displayMetrics.heightPixels * 1.5f) / 720;
        }
        int i3 = (int) (160.0f * f);
        sTargetDensity = f;
        displayMetrics.density = f;
        displayMetrics.scaledDensity = f;
        displayMetrics.densityDpi = i3;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f;
            displayMetrics2.scaledDensity = f;
            displayMetrics2.densityDpi = i3;
        }
        Log.i("TAG", "setCustomDensity: " + f + "  |   " + f + " | " + i3);
    }

    public static boolean isLandscape(Context context) {
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return false;
            }
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            return point.x > point.y;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean curUIModeNight(Configuration newConfig) {
        return (newConfig.uiMode & 48) == 32;
    }
}
