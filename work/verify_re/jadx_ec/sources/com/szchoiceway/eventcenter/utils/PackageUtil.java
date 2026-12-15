package com.szchoiceway.eventcenter.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class PackageUtil {
    public static void logSystemApkVersion(Context context) {
        if (context == null) {
            return;
        }
        try {
            for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
                try {
                    String str = packageInfo.packageName;
                    if (str.startsWith("com.szchoiceway") || str.startsWith("com.choiceway") || str.startsWith("com.android.atslcarconsole") || str.startsWith("com.zjinnova.zlink")) {
                        Log.i("PackageUtil", "logSystemApkVersion EventService: " + packageInfo.packageName + " | " + packageInfo.versionName);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
