package com.szchoiceway.eventcenter.utils;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.os.UserHandle;
import android.util.Log;
import android.view.Display;
import android.widget.Toast;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HDMIOutUtils {
    protected static String TAG = "HDMIOutUtils";
    static ActivityManager activityManager;
    static DisplayManager mDisplayManager;
    protected static Toast mTip;

    public static Display getHDMIDisplay(Context context, boolean z) {
        Display display = null;
        if (context == null) {
            return null;
        }
        if (mDisplayManager == null) {
            mDisplayManager = (DisplayManager) context.getSystemService("display");
        }
        Display[] displays = mDisplayManager.getDisplays();
        Log.i(TAG, "displays.size = " + displays.length);
        if (!z) {
            return displays[0];
        }
        for (int i = 0; i < displays.length; i++) {
            Log.i(TAG, displays[i].getName() + " = " + displays[i].getDisplayId());
            if (displays[i].getName().contains("HDMI")) {
                display = displays[i];
            }
        }
        return display;
    }

    public static int getHDMIDisplayId(Context context) {
        if (context == null) {
            return 0;
        }
        if (mDisplayManager == null) {
            mDisplayManager = (DisplayManager) context.getSystemService("display");
        }
        Display[] displays = mDisplayManager.getDisplays();
        Log.i(TAG, "displays.size = " + displays.length);
        int displayId = 0;
        for (Display display : displays) {
            Log.i(TAG, "display: " + display.getName() + ", id " + display.getDisplayId() + " : " + display.toString());
            if (display.getUniqueId() != null && display.getUniqueId().startsWith("virtual:com.ms.ms2160")) {
                return 0;
            }
            if (display.getDisplayId() != 0) {
                displayId = display.getDisplayId();
            }
        }
        return displayId;
    }

    public static int getStackDisplayID() {
        return 0;
    }

    public static ComponentName getTopComponentName(Context context) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return null;
        }
        return runningTasks.get(0).topActivity;
    }

    public static void showTipString(Context context, String str) {
        try {
            Toast toast = mTip;
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(context, str, 0);
            mTip = toastMakeText;
            toastMakeText.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void startActivityToHDMIDisplay(Context context) {
        if (context == null) {
            return;
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(getHDMIDisplayId(context));
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.szchoiceway.customerui", "com.szchoiceway.customerui.MainActivity"));
        intent.putExtra("ScreenOrientation", "SCREEN_ORIENTATION_LANDSCAPE");
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, activityOptionsMakeBasic.toBundle(), UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void startActivityToMainDisplay(Context context) {
        if (context == null) {
            return;
        }
        Log.i(TAG, "startModeActivity: getHDMIDisplay(true) = " + getHDMIDisplay(context, true));
    }

    public static void startStackToHDMIDisplay(Context context) {
    }

    public static void startStackToMainDisplay(Context context) {
    }
}
