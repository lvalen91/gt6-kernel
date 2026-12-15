package com.szchoiceway.canbus.jly.ui;

import android.os.Bundle;
import android.util.Log;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends BaseActivity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_jly);
        addCanbusRemoteView("jly_can_main_view_container");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("TAG", "onResumehgoehgo:    " + getResources().getConfiguration().densityDpi);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }
}
