package com.szchoiceway.eventcenter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class SoftKeyBoradcastReceiver extends BroadcastReceiver {
    private Handler handler;

    public SoftKeyBoradcastReceiver(Handler handler) {
        this.handler = handler;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Handler handler;
        if (intent.getAction().equals(EventUtils.ZXW_SYS_KEYBOARD_SHOW)) {
            Handler handler2 = this.handler;
            if (handler2 != null) {
                handler2.sendEmptyMessage(EventUtils.HANDLER_SOFTKEYBORAD_SHOW_EVENT);
                return;
            }
            return;
        }
        if (!intent.getAction().equals(EventUtils.ZXW_SYS_KEYBOARD_HIDE) || (handler = this.handler) == null) {
            return;
        }
        handler.sendEmptyMessage(EventUtils.HANDLER_SOFTKEYBORAD_HIDE_EVENT);
    }
}
