package com.szchoiceway.eventcenter.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public class CustomMediaButtonReceiver extends BroadcastReceiver {
    private static final String TAG = "CustomMediaButtonReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
            return;
        }
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        String str = TAG;
        Log.i(str, "  KeyEvent----->" + keyEvent.toString());
        if (keyEvent == null) {
            return;
        }
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        keyEvent.getEventTime();
        Log.i(str, "onReceive keyAction: " + action + ", keyCode: " + keyCode);
    }
}
