package com.szchoiceway.eventcenter.utils;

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
    public static final String AUX_PACKAGE_NAME = "com.szchoiceway.auxcamera";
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
    static TrackLineBean trackLineBean;

    public static boolean showOriginalCar(int i, int i2) {
        if (i == 292) {
            switch (i2) {
                case 13:
                case 14:
                case 15:
                case 16:
                    return true;
            }
        }
        return false;
    }

    public static boolean curModeActivityIsTop(Context context, int i) {
        if (context == null) {
            return false;
        }
        String topActivity = getTopActivity(context);
        if (i == 1) {
            return "com.szchoiceway.radio.MainActivity".equals(topActivity);
        }
        if (i == 40) {
            return "com.szchoiceway.navigation.AUXActivity".equals(topActivity);
        }
        if (i == 6) {
            return "com.szchoiceway.btsuite.BTMainActivity".equals(topActivity);
        }
        if (i == 7) {
            return "com.szchoiceway.btsuite.BTMusicActivity".equals(topActivity);
        }
        if (i == 10) {
            return "com.szchoiceway.videoplayer.MainActivity".equals(topActivity);
        }
        if (i != 11) {
            return false;
        }
        return "com.szchoiceway.musicplayer.MainActivity".equals(topActivity);
    }

    public static String getTopActivity(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        return (context == null || (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1)) == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getClassName();
    }

    public static void startActivityByValideMode(Context context, int i) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void syncCustomDensity(Context context, Resources resources, float f) {
        if (context == null || resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (f != displayMetrics.density) {
            Log.i(TAG, "syncCustomDensity: --------------------" + f + " |  " + displayMetrics.density);
            displayMetrics.density = f;
            displayMetrics.scaledDensity = f;
            displayMetrics.densityDpi = (int) (160.0f * f);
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

    public static TrackLineBean getDefaultTrackLineParmeter() {
        return trackLineBean;
    }

    public static void initTrackLineParmeter(Context context) {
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
            double d = (point.x * 1.0f) / point.y;
            if (d <= 2.67d && d > 1.78d) {
                trackLineBean = new TrackLineBean(65, 2.4f, 3.5f, 20, 0, 10);
            } else {
                trackLineBean = new TrackLineBean(69, 2.4f, 3.5f, 20, 0, 5);
            }
        }
    }

    public static class TrackLineBean {
        public int angle;
        public float calculateOffsetValue;
        public int canvasRotationValue;
        public float drawOffsetValue;
        public int redLineAdjustmentValue;
        public int translationOffsetValue;

        public TrackLineBean(int i, float f, float f2, int i2, int i3, int i4) {
            this.angle = i;
            this.calculateOffsetValue = f;
            this.drawOffsetValue = f2;
            this.translationOffsetValue = i2;
            this.canvasRotationValue = i3;
            this.redLineAdjustmentValue = i4;
        }
    }
}
