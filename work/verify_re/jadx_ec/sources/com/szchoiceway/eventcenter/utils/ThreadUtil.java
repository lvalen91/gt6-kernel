package com.szchoiceway.eventcenter.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class ThreadUtil {
    public static final long ONE_SECONDS = 1000;
    private static final Handler mHandler = new Handler(Looper.getMainLooper());

    public static void runInThread(Runnable runnable) {
        new Thread(runnable).start();
    }

    public static void runInUiThread(Runnable runnable) {
        mHandler.post(runnable);
    }

    public static void runInUiThread(Runnable runnable, long j) {
        mHandler.postDelayed(runnable, j);
    }

    public static Handler get() {
        return mHandler;
    }
}
