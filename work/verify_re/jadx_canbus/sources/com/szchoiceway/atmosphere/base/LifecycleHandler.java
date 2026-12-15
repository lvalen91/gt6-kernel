package com.szchoiceway.atmosphere.base;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleHandler extends Handler implements LifecycleObserver {
    private LifecycleOwner owner;

    public LifecycleHandler(Looper looper, LifecycleOwner owner) {
        super(looper);
        this.owner = owner;
        addObserver();
    }

    public LifecycleHandler(Looper looper, Handler.Callback callback, LifecycleOwner owner) {
        super(looper, callback);
        this.owner = owner;
        addObserver();
    }

    private void addObserver() {
        this.owner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestory(LifecycleOwner owner) {
        removeCallbacksAndMessages(null);
        owner.getLifecycle().removeObserver(this);
    }
}
