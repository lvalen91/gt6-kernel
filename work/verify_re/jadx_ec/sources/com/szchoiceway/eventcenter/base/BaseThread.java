package com.szchoiceway.eventcenter.base;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class BaseThread extends Thread {
    protected Handler mHandler;
    protected boolean mRunning = false;

    protected BaseThread(Handler handler) {
        this.mHandler = handler;
    }

    @Override // java.lang.Thread
    public void start() {
        this.mRunning = true;
        super.start();
    }

    @Override // java.lang.Thread
    public void interrupt() {
        this.mRunning = false;
    }
}
