package com.szchoiceway.eventcenter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public class SysPackageEventRec extends BroadcastReceiver {
    private static final String TAG = "SysPackageEventRec";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PackageInfo packageInfo;
        String action = intent.getAction();
        if ("android.intent.action.PACKAGE_REPLACED".equals(action)) {
            DebugLog.i(TAG, "action = " + action);
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            DebugLog.i(TAG, "packageName = " + schemeSpecificPart);
            if (schemeSpecificPart.equals(EventUtils.FILE_MANAGER_PACKAGE_NAME)) {
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(EventUtils.FILE_MANAGER_PACKAGE_NAME, 0);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    packageInfo = null;
                }
                if (packageInfo == null || (packageInfo.applicationInfo.flags & 128) == 0) {
                    return;
                }
                DebugLog.i(TAG, "result = " + EventUtils.execCommand("pm", "uninstall", EventUtils.FILE_MANAGER_PACKAGE_NAME));
            }
        }
    }
}
