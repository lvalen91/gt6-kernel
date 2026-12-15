package com.szchoiceway.canbus.CarAirBase;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public class SplitScreenRatioDetector {
    private static String TAG = "SplitScreenRatioDetector";

    public static boolean isThreeSevenSplit(Activity activity) {
        float splitScreenRatio = getSplitScreenRatio(activity);
        Log.i(TAG, "isThreeSevenSplit ratio: " + splitScreenRatio);
        return (splitScreenRatio >= 0.25f && splitScreenRatio <= 0.35f) || (splitScreenRatio >= 0.65f && splitScreenRatio <= 0.75f);
    }

    public static boolean isThreeSplit(Activity activity) {
        float splitScreenRatio = getSplitScreenRatio(activity);
        Log.i(TAG, "isThreeSplit ratio: " + splitScreenRatio);
        return splitScreenRatio >= 0.25f && splitScreenRatio <= 0.35f;
    }

    public static boolean isSevenSplit(Activity activity) {
        float splitScreenRatio = getSplitScreenRatio(activity);
        Log.i(TAG, "isSevenSplit ratio: " + splitScreenRatio);
        return splitScreenRatio >= 0.65f && splitScreenRatio <= 0.75f;
    }

    public static float getSplitScreenRatio(Activity activity) {
        float f;
        float f2;
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        Point screenSize = getScreenSize(activity);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = screenSize.x;
        int navigationBarHeight = screenSize.y;
        if (screenSize.x < screenSize.y) {
            navigationBarHeight = (screenSize.y - getNavigationBarHeight(activity)) - getStatusBarHeight(activity);
        }
        Log.i(TAG, "getSplitScreenRatio windowWidth: " + iWidth + ", windowHeight: " + iHeight);
        Log.i(TAG, "getSplitScreenRatio screenWidth: " + i + ", screenHeight: " + navigationBarHeight);
        if (iWidth < i) {
            f = iWidth;
            f2 = i;
        } else {
            if (iHeight >= navigationBarHeight) {
                return 1.0f;
            }
            f = iHeight;
            f2 = navigationBarHeight;
        }
        return f / f2;
    }

    private static Point getScreenSize(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point;
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    public static int getNavigationBarHeight(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }
}
