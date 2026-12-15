package com.szchoiceway.canbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class CanbusServiceAutoStart extends BroadcastReceiver {
    private static final String TAG = "CanbusServiceAutoStart";
    private static CanApp mApp;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Log.i(TAG, "action = " + action);
        if (action.equals("android.intent.action.BOOT_COMPLETED")) {
            Intent intent2 = new Intent(context, (Class<?>) CanbusStartService.class);
            intent2.setPackage("com.szchoiceway.canbus");
            context.startService(intent2);
        } else {
            if (!action.equals(EventUtils.CAN_CAR_CONSOLE_EVT) || EventUtils.checkPackageActisRuning(context, "com.szchoiceway.canbus")) {
                return;
            }
            Intent intent3 = new Intent(context, (Class<?>) CanbusStartService.class);
            intent3.setPackage("com.szchoiceway.canbus");
            context.startService(intent3);
        }
    }
}
