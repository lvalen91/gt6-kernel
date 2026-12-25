package com.szchoiceway.eventcenter.manager;

import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;

/* JADX INFO: loaded from: classes.dex */
public class EcarManage {
    private static final String TAG = "EcarManage";
    private static EcarManage instance;
    private EventService mContext;

    public EcarManage(EventService eventService) {
        this.mContext = eventService;
    }

    public static EcarManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (EcarManage.class) {
                if (instance == null) {
                    instance = new EcarManage(eventService);
                }
            }
        }
        return instance;
    }

    public void setAccOnState(int i) {
        Log.i(TAG, "setAccOnState state: " + i);
        Intent intent = new Intent();
        intent.setAction("com.android.ecar.recv");
        if (i == 1) {
            intent.putExtra("ecarSendKey", "ACC_ON");
        } else {
            intent.putExtra("ecarSendKey", "ACC_OFF");
        }
        this.mContext.sendBroadcast(intent);
    }

    public void startEcarService() {
        if (this.mContext.isLunarSetting()) {
            try {
                Log.i(TAG, "startService Ecar");
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.ecar.assistantnew", "com.ecar.assistantnew.service.BootService"));
                this.mContext.startService(intent);
            } catch (Exception unused) {
            }
        }
    }
}
