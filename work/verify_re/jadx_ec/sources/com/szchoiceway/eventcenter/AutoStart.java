package com.szchoiceway.eventcenter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class AutoStart extends BroadcastReceiver {
    private static final String TAG = "AutoStart";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Log.i(TAG, "action " + action);
        if ("android.intent.action.BOOT_COMPLETED".equals(action) || "android.intent.action.LOCKED_BOOT_COMPLETED".equals(action) || "android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            Log.i(TAG, "ACTION_BOOT_COMPLETED");
            Intent intent2 = new Intent(context, (Class<?>) EventService.class);
            intent2.putExtra("BOOT_COMPLETED", 1);
            try {
                context.startServiceAsUser(intent2, UserHandle.CURRENT);
            } catch (Exception unused) {
            }
        }
    }
}
