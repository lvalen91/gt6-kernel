package com.szchoiceway.eventcenter.manager;

import android.content.pm.PackageManager;
import android.os.Build;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.SystemUtils;

/* JADX INFO: loaded from: classes.dex */
public class AppManager {
    private static final String TAG = "AppManager";
    private static AppManager instance;
    private EventService mContext;
    protected int mCustomerType;
    private SysProviderOpt mSysProviderOpt;
    private int mUINumber;
    protected String mCustomerName = "";
    private PackageManager packageManager = null;
    private String strCamKey = "com.szchoiceway.navigation/com.szchoiceway.navigation.CAMActivity";
    private String strAuxKey = "com.szchoiceway.auxcamera/com.szchoiceway.navigation.AUXActivity";

    public static AppManager getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (AppManager.class) {
                if (instance == null) {
                    instance = new AppManager(eventService);
                }
            }
        }
        return instance;
    }

    public AppManager(EventService eventService) {
        this.mUINumber = 0;
        this.mCustomerType = 88;
        this.mContext = eventService;
        this.mSysProviderOpt = eventService.getSysProviderOpt();
        this.mUINumber = this.mContext.getUINumber();
        this.mCustomerType = this.mContext.getCustomerType();
    }

    public void initdisablePkgApk() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.AppManager.1
            @Override // java.lang.Runnable
            public void run() {
                boolean recordBoolean = AppManager.this.mSysProviderOpt.getRecordBoolean(SysProviderOpt.SYS_GOOGLE_APP_KEY, true);
                if (AppManager.this.mContext.isLunarSetting() && !recordBoolean) {
                    AppManager.this.disableGoogleApk(false);
                } else {
                    AppManager.this.disableGoogleApk(recordBoolean);
                }
                AppManager.this.disablePkgApk("com.ecar.assistantnew", true);
                AppManager.this.disablePkgApk("com.szchoiceway.multicolor.light", AppManager.this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_MULTICOLOR_KEY_LIGHT, 0) == 1);
                AppManager.this.disablePkgApk("com.android.atslcarconsole", true);
                if (AppManager.this.mUINumber == 108) {
                    AppManager.this.disablePkgApk("com.szchoiceway.landroverbackgroundset", true);
                } else {
                    AppManager.this.disablePkgApk("com.szchoiceway.landroverbackgroundset", false);
                }
                if (AppManager.this.mUINumber == 10022 || AppManager.this.mUINumber == 10027 || AppManager.this.mUINumber == 10028 || AppManager.this.mUINumber == 10029) {
                    EventUtils.displayIcon(false, "com.szchoiceway.zxw3d", "com.szchoiceway.zxw3d.MainActivity", AppManager.this.mContext);
                } else {
                    EventUtils.displayIcon(false, "com.szchoiceway.zxw3d", "com.szchoiceway.zxw3d.MainActivity", AppManager.this.mContext);
                }
                EventUtils.displayIcon(Build.VERSION.SDK_INT <= 33, "com.szchoiceway.customeru", "com.szchoiceway.launcher.activity.PortraitMainActivity", AppManager.this.mContext);
            }
        }).start();
    }

    public void disableGoogleApk(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.apk_exclude_packagename);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (int i = 0; i < stringArray.length; i++) {
                if (z) {
                    SystemUtils.runCmd("pm enable " + stringArray[i]);
                } else {
                    SystemUtils.runCmd("pm disable " + stringArray[i]);
                }
                while (!SystemUtils.getCmdResult()) {
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setDisableGoogleApk(final boolean z) {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.AppManager.2
            @Override // java.lang.Runnable
            public void run() {
                AppManager.this.disableGoogleApk(z);
            }
        }).start();
    }

    public void setDisablePkgApk(final String str, final boolean z) {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.AppManager.3
            @Override // java.lang.Runnable
            public void run() {
                AppManager.this.disablePkgApk(str, z);
            }
        }).start();
    }

    public void disablePkgApk(String str, boolean z) {
        if (z) {
            SystemUtils.runCmd("pm enable " + str);
        } else {
            SystemUtils.runCmd("pm disable " + str);
        }
        while (!SystemUtils.getCmdResult()) {
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
