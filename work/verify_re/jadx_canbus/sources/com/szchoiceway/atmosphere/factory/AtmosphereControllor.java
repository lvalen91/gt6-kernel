package com.szchoiceway.atmosphere.factory;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface AtmosphereControllor {
    void dynamicControl(boolean isNo);

    void initColor();

    void initView(View view);

    void jia();

    void jian();

    void refreshColorValue(int brightness);
}
