package com.szchoiceway.canbus.jly.ui;

import android.os.Bundle;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class PowerApmActivity extends BaseActivity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_power_apm);
        addCanbusRemoteView("jly_power_amp_view");
    }
}
