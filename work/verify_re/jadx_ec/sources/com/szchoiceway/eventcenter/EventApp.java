package com.szchoiceway.eventcenter;

import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.eventcenter.AccEvent.AccRev;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.fattouchkey.FatTouchKeyPara;
import com.szchoiceway.fattouchkey.TouchKeyConfig;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class EventApp extends Application {
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final String TAG = "EventApp";
    public static boolean bOpenPr2000New = false;
    private static AccRev mAccRevManager = null;
    public static boolean mLT8918Status = false;
    private static int mOrientation = 0;
    public static int screenHeight = 1080;
    public static int screenWidth = 1920;
    public TouchKeyConfig m_TouchKeyConfig = new TouchKeyConfig();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        DebugLog.enableLog(true);
        CrashHandler crashHandler = CrashHandler.getInstance();
        crashHandler.setCrashHanler(getApplicationContext());
        crashHandler.enableSystemProcess(false);
        startServiceAsUser(new Intent(this, (Class<?>) EventService.class), UserHandle.CURRENT_OR_SELF);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
            screenWidth = displayMetrics.widthPixels;
            screenHeight = displayMetrics.heightPixels;
        } else {
            DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
            int i = displayMetrics2.widthPixels;
            int i2 = displayMetrics2.heightPixels;
            screenWidth = i;
            screenHeight = i2;
        }
        mOrientation = screenWidth < screenHeight ? 1 : 0;
        MultipleUtils.setCustomDensity(null, getResources(), mOrientation);
        if (new File(CamerasSignalDetection.PATH_PR2000).exists()) {
            bOpenPr2000New = true;
        }
        Log.i(TAG, "onCreate bOpenPr2000New: " + bOpenPr2000New);
        mLT8918Status = CamerasSignalDetection.getLT8918State() == 1;
        Log.i(TAG, "onCreate mLT8918Status: " + mLT8918Status);
    }

    public FatTouchKeyPara GetTouchConfig() {
        return this.m_TouchKeyConfig.GetFatTouchConfig();
    }

    public void SaveTouchConfig(FatTouchKeyPara fatTouchKeyPara) {
        Log.i(TAG, "****SaveTouchConfig****" + FatTouchKeyPara.iKeyPosType);
        this.m_TouchKeyConfig.SaveTouchKeyPara(fatTouchKeyPara);
    }

    public AccRev getAccRevManager() {
        if (mAccRevManager == null) {
            mAccRevManager = new AccRev(this);
        }
        return mAccRevManager;
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    public static int getOrientation() {
        return mOrientation;
    }

    public static int getScreenWidth() {
        return screenWidth;
    }

    public static int getScreenHeight() {
        return screenHeight;
    }

    public int getStatusBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    public int getNavigationBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height_landscape", "dimen", "android"));
    }
}
