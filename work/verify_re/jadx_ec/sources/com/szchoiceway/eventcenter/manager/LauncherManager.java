package com.szchoiceway.eventcenter.manager;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.SystemClock;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LauncherManager {
    private static final String TAG = "LauncherManager";
    private static LauncherManager instance;
    private EventService mContext;
    private PackageManager mPackageManager;
    private SysProviderOpt mProvider;
    private String mLauncherPkgName = "com.android.launcher3";
    private String mSecondLauncherClassName = "com.android.launcher3.secondarydisplay.SecondaryDisplayLauncher";
    private String mZxwLauncherPkgName = "com.szchoiceway.zxwlauncher";
    private String mZxwLauncherClassName = "com.szchoiceway.zxwlauncher.MainActivity";
    private String mYgxHomePkgName = "com.lecoauto";
    private String mYgxHomeClassName = "com.lecoauto.activity.MainActivity";
    private String mYgxSecondHomeClassName = "com.lecoauto.activity.SecondActivity";
    private String mZxwPortLauncherPkgName = "com.szchoiceway.customerui";
    private String mZxwPortLauncherClassName = "com.szchoiceway.launcher.activity.PortraitMainActivity";

    public static LauncherManager getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (LauncherManager.class) {
                if (instance == null) {
                    instance = new LauncherManager(eventService);
                }
            }
        }
        return instance;
    }

    public LauncherManager(EventService eventService) {
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        this.mPackageManager = eventService.getPackageManager();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x01ca A[ADDED_TO_REGION] */
    public void initDefaultActivity() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int componentEnabledState;
        int componentEnabledState2;
        int componentEnabledState3;
        int componentEnabledState4;
        try {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
            int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CUSTOMER_TYPE_KEY, 0);
            int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 1);
            Log.i(TAG, "initDefaultActivity uiNumber: " + recordInteger + ", iCustomerType: " + recordInteger2 + ", iHomePage: " + recordInteger3);
            if (recordInteger != 7000 && recordInteger != 11000) {
                if (recordInteger == 7500) {
                    z3 = false;
                    z = true;
                    z2 = true;
                    z4 = true;
                } else if ((recordInteger == 10022 || recordInteger == 10027 || recordInteger == 10028 || recordInteger == 10029) && recordInteger3 == 1) {
                    z = false;
                    z4 = false;
                    z2 = true;
                    z3 = true;
                } else {
                    z = false;
                    z2 = true;
                    z3 = true;
                }
                Log.i(TAG, "initDefaultActivity bLauncherSecondHide: " + z + ", bZxwLauncherHide: " + z2 + ", bYgxHomeHide: " + z3 + ", bZxwPortLauncherHide: " + z4);
                componentEnabledState = EventUtils.getComponentEnabledState(this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
                Log.i(TAG, "initDefaultActivity mYgxHomeState: " + componentEnabledState);
                Log.i(TAG, "initDefaultActivity mYgxSecondHomeState: " + EventUtils.getComponentEnabledState(this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext));
                componentEnabledState2 = EventUtils.getComponentEnabledState(this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
                Log.i(TAG, "initDefaultActivity mZxwHomeState: " + componentEnabledState2);
                componentEnabledState3 = EventUtils.getComponentEnabledState(this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                Log.i(TAG, "initDefaultActivity mLauncherSecondState: " + componentEnabledState3);
                componentEnabledState4 = EventUtils.getComponentEnabledState(this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
                Log.i(TAG, "initDefaultActivity mZxwPortHomeState: " + componentEnabledState4);
                if (componentEnabledState3 != 2 && !z) {
                    EventUtils.displayIcon(false, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                } else if (componentEnabledState3 != 2 && z) {
                    EventUtils.displayIcon(true, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                }
                if (componentEnabledState2 != 2 && !z2) {
                    EventUtils.displayIcon(false, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
                    runCmd("pm set-home-activity " + this.mZxwLauncherPkgName);
                    this.mContext.androidHome();
                } else if (componentEnabledState2 != 2 && z2) {
                    EventUtils.displayIcon(true, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
                }
                if (componentEnabledState4 != 2 && !z4) {
                    EventUtils.displayIcon(false, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
                    runCmd("pm set-home-activity " + this.mZxwPortLauncherPkgName);
                    this.mContext.androidHome();
                } else if (componentEnabledState4 != 2 && z4) {
                    EventUtils.displayIcon(true, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
                }
                if (componentEnabledState != 2 && !z3) {
                    EventUtils.displayIcon(false, this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
                    EventUtils.displayIcon(false, this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext);
                    return;
                } else if (componentEnabledState == 2 && z3) {
                    EventUtils.displayIcon(true, this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext);
                    return;
                }
            }
            z = false;
            z2 = false;
            z3 = true;
            z4 = z3;
            Log.i(TAG, "initDefaultActivity bLauncherSecondHide: " + z + ", bZxwLauncherHide: " + z2 + ", bYgxHomeHide: " + z3 + ", bZxwPortLauncherHide: " + z4);
            componentEnabledState = EventUtils.getComponentEnabledState(this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
            Log.i(TAG, "initDefaultActivity mYgxHomeState: " + componentEnabledState);
            Log.i(TAG, "initDefaultActivity mYgxSecondHomeState: " + EventUtils.getComponentEnabledState(this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext));
            componentEnabledState2 = EventUtils.getComponentEnabledState(this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
            Log.i(TAG, "initDefaultActivity mZxwHomeState: " + componentEnabledState2);
            componentEnabledState3 = EventUtils.getComponentEnabledState(this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
            Log.i(TAG, "initDefaultActivity mLauncherSecondState: " + componentEnabledState3);
            componentEnabledState4 = EventUtils.getComponentEnabledState(this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
            Log.i(TAG, "initDefaultActivity mZxwPortHomeState: " + componentEnabledState4);
            if (componentEnabledState3 != 2) {
                if (componentEnabledState3 != 2) {
                    EventUtils.displayIcon(true, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                }
            } else if (componentEnabledState3 != 2) {
                EventUtils.displayIcon(true, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
            }
            if (componentEnabledState2 != 2) {
                if (componentEnabledState2 != 2) {
                    EventUtils.displayIcon(true, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
                }
            } else if (componentEnabledState2 != 2) {
                EventUtils.displayIcon(true, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
            }
            if (componentEnabledState4 != 2) {
                if (componentEnabledState4 != 2) {
                    EventUtils.displayIcon(true, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
                }
            } else if (componentEnabledState4 != 2) {
                EventUtils.displayIcon(true, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
            }
            if (componentEnabledState != 2) {
            }
            if (componentEnabledState == 2) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00da A[Catch: Exception -> 0x00f1, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f1, blocks: (B:3:0x0003, B:20:0x0074, B:24:0x00cd, B:27:0x00da, B:21:0x0092, B:17:0x0064, B:22:0x00c1), top: B:32:0x0003 }] */
    public boolean setDefaultHomeActivity() {
        boolean z;
        try {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
            int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CUSTOMER_TYPE_KEY, 0);
            int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 1);
            Log.i(TAG, "setDefaultHomeActivity uiNumber: " + recordInteger + ", iCustomerType: " + recordInteger2 + ", iHomePage: " + recordInteger3);
            String str = "com.android.launcher3";
            if (recordInteger == 7000 || recordInteger == 11000) {
                str = "com.szchoiceway.zxwlauncher";
                EventUtils.displayIcon(false, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
            } else if ((recordInteger == 10022 || recordInteger == 10027 || recordInteger == 10028 || recordInteger == 10029) && recordInteger3 == 1) {
                str = "com.szchoiceway.customerui";
                EventUtils.displayIcon(false, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
            } else {
                if (recordInteger == 7500) {
                    str = "com.lecoauto";
                    EventUtils.displayIcon(false, this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
                    EventUtils.displayIcon(false, this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                } else {
                    EventUtils.displayIcon(false, this.mLauncherPkgName, this.mSecondLauncherClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mZxwLauncherPkgName, this.mZxwLauncherClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mZxwPortLauncherPkgName, this.mZxwPortLauncherClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mYgxHomePkgName, this.mYgxHomeClassName, this.mContext);
                    EventUtils.displayIcon(true, this.mYgxHomePkgName, this.mYgxSecondHomeClassName, this.mContext);
                    z = false;
                }
                SystemClock.sleep(200L);
                if (isDefaultHomeApp(str) || z) {
                    runCmd("pm set-home-activity " + str);
                }
                return true;
            }
            z = true;
            SystemClock.sleep(200L);
            if (isDefaultHomeApp(str)) {
                runCmd("pm set-home-activity " + str);
            } else {
                runCmd("pm set-home-activity " + str);
            }
            return true;
        } catch (Exception e) {
            Log.e(TAG, "设置默认Home Activity失败", e);
            e.printStackTrace();
            return false;
        }
    }

    public boolean isDefaultHomeApp(String str) {
        if (str == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveInfoResolveActivity = this.mPackageManager.resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null) {
            return false;
        }
        String str2 = resolveInfoResolveActivity.activityInfo.packageName;
        Log.i(TAG, "isDefaultHomeApp packageNameOld: " + str2 + ", pkgNameNew: " + str);
        return str.equals(str2);
    }

    private void runCmd(String str) {
        Log.i(TAG, "runCmd cmds: " + str);
        try {
            Runtime.getRuntime().exec(str);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
