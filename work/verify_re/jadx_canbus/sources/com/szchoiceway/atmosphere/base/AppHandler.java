package com.szchoiceway.atmosphere.base;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class AppHandler extends Handler {
    private static AppHandler appHandler = new AppHandler();

    private AppHandler() {
        super(Looper.getMainLooper());
    }

    public static synchronized AppHandler getAppHandler() {
        return appHandler;
    }
}
