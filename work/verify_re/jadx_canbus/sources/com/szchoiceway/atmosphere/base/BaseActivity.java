package com.szchoiceway.atmosphere.base;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends AppCompatActivity implements Handler.Callback {
    protected AppHandler appHandler;
    protected LifecycleHandler lifecycleHandler;
    protected int pageWidth;

    protected abstract int getLayoutId();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutId());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.pageWidth = (displayMetrics.widthPixels - 330) / 2;
        this.appHandler = AppHandler.getAppHandler();
        this.lifecycleHandler = new LifecycleHandler(Looper.getMainLooper(), this, this);
    }
}
