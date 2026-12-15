package com.szchoiceway.eventcenter.utils;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MultipleUtils {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    private static float sNoncompatDensity = 0.0f;
    private static float sNoncompatScaledDensity = 0.0f;
    public static float sScaledDensity = 1.0f;
    public static float sTargetCustomDensity = 1.0f;
    public static float sTargetDensity = 1.0f;

    public static String formatTime(int i) {
        int i2 = i / 60;
        if ((i2 / 60) / 1000 > 0) {
            return String.format(Locale.CHINA, "%02d:%02d:%02d", Long.valueOf((i / 3600000) % 24), Long.valueOf((i / 60000) % 60), Long.valueOf((i / 1000) % 60));
        }
        if (i2 / 1000 > 0) {
            return String.format(Locale.CHINA, "00:%02d:%02d", Long.valueOf((i / 60000) % 60), Long.valueOf((i / 1000) % 60));
        }
        return String.format(Locale.CHINA, "00:00:%02d", Long.valueOf((i / 1000) % 60));
    }

    public static void setCustomDensity(Activity activity, Application application) {
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity * application.getResources().getConfiguration().fontScale;
        float f = (((displayMetrics.heightPixels * 1.0f) / 1640.0f) + ((displayMetrics.widthPixels * 1.0f) / 1080.0f)) * 0.5f;
        int i = (int) (160.0f * f);
        sTargetDensity = f;
        displayMetrics.density = f;
        displayMetrics.scaledDensity = f;
        displayMetrics.densityDpi = i;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f;
            displayMetrics2.scaledDensity = f;
            displayMetrics2.densityDpi = i;
        }
        Log.i("TAG", "setCustomDensity: " + f + "  |   " + f + " | " + i);
    }

    public static void setCustomDensity(Activity activity, Resources resources, int i) {
        if (resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity / resources.getConfiguration().fontScale;
        float f = 2.0f;
        float f2 = 1.5f;
        if (i == 1) {
            Log.i("TAG", "heightPixels: " + displayMetrics.heightPixels);
            Log.i("TAG", "widthPixels: " + displayMetrics.widthPixels);
            if ((displayMetrics.heightPixels != 1366 || displayMetrics.widthPixels != 1200) && ((displayMetrics.heightPixels != 1640 || displayMetrics.widthPixels != 1200) && (displayMetrics.heightPixels != 720 || displayMetrics.widthPixels != 1920))) {
                f = (displayMetrics.widthPixels * 2.0f) / 1080;
            }
        } else {
            f = (displayMetrics.heightPixels * 1.5f) / 720;
        }
        if (displayMetrics.heightPixels != 720 || displayMetrics.widthPixels != 1920) {
            f2 = (displayMetrics.heightPixels == 600 && displayMetrics.widthPixels == 1024) ? 1.0f : f;
        }
        int i2 = (int) (160.0f * f2);
        sTargetCustomDensity = f2;
        displayMetrics.density = f2;
        displayMetrics.scaledDensity = f2;
        displayMetrics.densityDpi = i2;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f2;
            displayMetrics2.scaledDensity = f2;
            displayMetrics2.densityDpi = i2;
        }
        Log.i("TAG", "setCustomDensity: " + f2 + "  |   " + f2 + " | " + i2);
    }

    public static void setCustomDensity44(Activity activity, Resources resources, int i) {
        if (resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        sNoncompatDensity = displayMetrics.density;
        sNoncompatScaledDensity = displayMetrics.scaledDensity / resources.getConfiguration().fontScale;
        float f = 2.0f;
        if (i == 1) {
            Log.i("TAG", "heightPixels: " + displayMetrics.heightPixels);
            Log.i("TAG", "widthPixels: " + displayMetrics.widthPixels);
            if ((displayMetrics.heightPixels != 1366 || displayMetrics.widthPixels != 1200) && ((displayMetrics.heightPixels != 1640 || displayMetrics.widthPixels != 1200) && (displayMetrics.heightPixels != 720 || displayMetrics.widthPixels != 1920))) {
                f = (displayMetrics.heightPixels == 600 && displayMetrics.widthPixels == 1024) ? 1.0f : (displayMetrics.widthPixels * 2.0f) / 1080;
            }
        } else {
            f = (displayMetrics.heightPixels * 1.5f) / 720;
        }
        if (displayMetrics.heightPixels == 720 && displayMetrics.widthPixels == 1920) {
            f = 1.3f;
        }
        int i2 = (int) (160.0f * f);
        sTargetDensity = f;
        displayMetrics.density = f;
        displayMetrics.scaledDensity = f;
        displayMetrics.densityDpi = i2;
        if (activity != null) {
            DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
            displayMetrics2.density = f;
            displayMetrics2.scaledDensity = f;
            displayMetrics2.densityDpi = i2;
        }
        Log.i("TAG", "setCustomDensity44: " + f + "  |   " + f + " | " + i2);
    }

    public static boolean curUIModeNight(Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }
}
