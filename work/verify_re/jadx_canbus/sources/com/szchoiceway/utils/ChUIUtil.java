package com.szchoiceway.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.UserHandle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ChUIUtil {
    public static final String AUX_CLASS_NAME = "com.szchoiceway.navigation.AUXActivity";
    public static final String AUX_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String BTMUSIC_MODE_CLASS_NAME = "com.szchoiceway.btsuite.BTMusicActivity";
    public static final String BTMUSIC_MODE_PACKAGE_NAME = "com.szchoiceway.btsuite";
    public static final String BT_MODE_CLASS_NAME = "com.szchoiceway.btsuite.BTMainActivity";
    public static final String DSP_CLASS_NAME = "com.choiceway.dsp.MainActivity";
    public static final String DSP_PACKAGE_NAME = "com.choiceway.dsp";
    public static final String MUSIC_CLASS_NAME = "com.szchoiceway.musicplayer.MainActivity";
    public static final String MUSIC_PACKAGE_NAME = "com.szchoiceway.musicplayer";
    public static final String RADIO_CLASS_NAME = "com.szchoiceway.radio.MainActivity";
    public static final String RADIO_PACKAGE_NAME = "com.szchoiceway.radio";
    public static final int SRC_AUX = 40;
    public static final int SRC_BT = 6;
    public static final int SRC_BTMUSIC = 7;
    public static final int SRC_CMMB = 8;
    public static final int SRC_MOVIE = 10;
    public static final int SRC_MUSIC = 11;
    public static final int SRC_RADIO = 1;
    public static final int SRC_TV = 9;
    private static final String TAG = "ChUIUtil";
    public static final String VIDEO_CLASS_NAME = "com.szchoiceway.videoplayer.MainActivity";
    public static final String VIDEO_PACKAGE_NAME = "com.szchoiceway.videoplayer";
    public static float mDensity = 2.0f;
    static boolean mHasSet = false;
    public static boolean mIsSmallScreen = false;

    public static boolean showOriginalCar(int carType, int carYear) {
        if (carType == 292) {
            switch (carYear) {
                case 13:
                case 14:
                case 15:
                case 16:
                    return true;
            }
        }
        return false;
    }

    public static boolean curModeActivityIsTop(Context context, int mode) {
        if (context == null) {
            return false;
        }
        String topActivity = getTopActivity(context);
        if (mode == 1) {
            return RADIO_CLASS_NAME.equals(topActivity);
        }
        if (mode == 40) {
            return AUX_CLASS_NAME.equals(topActivity);
        }
        if (mode == 6) {
            return BT_MODE_CLASS_NAME.equals(topActivity);
        }
        if (mode == 7) {
            return BTMUSIC_MODE_CLASS_NAME.equals(topActivity);
        }
        if (mode == 10) {
            return "com.szchoiceway.videoplayer.MainActivity".equals(topActivity);
        }
        if (mode != 11) {
            return false;
        }
        return "com.szchoiceway.musicplayer.MainActivity".equals(topActivity);
    }

    public static String getTopActivity(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        return (context == null || (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1)) == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
    }

    public static void startActivityByValideMode(Context context, int mode) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, mode);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void syncCustomDensity(Context context, Resources resources, float density) {
        if (context == null || resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (density != displayMetrics.density) {
            Log.i(TAG, "syncCustomDensity: --------------------" + density + " |  " + displayMetrics.density);
            displayMetrics.density = density;
            displayMetrics.scaledDensity = density;
            displayMetrics.densityDpi = (int) (160.0f * density);
        }
    }

    public static void setDensity(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (mHasSet) {
                return;
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            Point point = new Point();
            String str = TAG;
            Log.i(str, "setDensity:xx---- " + (windowManager == null));
            if (windowManager == null) {
                windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            }
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Log.i(str, "setDensity: " + (defaultDisplay == null));
                if (defaultDisplay != null) {
                    defaultDisplay.getRealSize(point);
                }
                mDensity = (point.x * 1.0f) / 960.0f;
                mHasSet = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i(TAG, "setDensity: " + mDensity);
    }

    public static void setIsSmallScreen(Context context) {
        if (context == null) {
            return;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            Point point = new Point();
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getRealSize(point);
                }
                mDensity = point.x / 960;
            }
        } catch (Exception unused) {
        }
    }
}
