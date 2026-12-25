package com.szchoiceway.eventcenter;

import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.DisplayMetrics;
import android.util.Log;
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
    private static int mOrientation = 0;
    public static int screenHeight = 1080;
    public static int screenWidth = 1920;
    public TouchKeyConfig m_TouchKeyConfig = new TouchKeyConfig();

    public static int getOrientation() {
        return mOrientation;
    }

    public static int getScreenHeight() {
        return screenHeight;
    }

    public static int getScreenWidth() {
        return screenWidth;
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

    public int getNavigationBarHeight() {
        Resources resources = getResources();
        return resources.getConfiguration().orientation == 1 ? resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) : resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height_landscape", "dimen", "android"));
    }

    public int getStatusBarHeight() {
        Resources resources = getResources();
        return resources.getConfiguration().orientation == 1 ? resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android")) : resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        DebugLog.enableLog(true);
        CrashHandler crashHandler = CrashHandler.getInstance();
        crashHandler.setCrashHanler(getApplicationContext());
        crashHandler.enableSystemProcess(false);
        startServiceAsUser(new Intent(this, (Class<?>) EventService.class), UserHandle.CURRENT_OR_SELF);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        mOrientation = i < i2 ? 1 : 0;
        MultipleUtils.setCustomDensity(null, getResources(), mOrientation);
        screenWidth = i;
        screenHeight = i2;
        if (new File(CamerasSignalDetection.PATH_PR2000).exists()) {
            bOpenPr2000New = true;
        }
        Log.i(TAG, "onCreate bOpenPr2000New: " + bOpenPr2000New);
    }
}
