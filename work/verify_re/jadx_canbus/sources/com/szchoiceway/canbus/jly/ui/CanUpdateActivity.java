package com.szchoiceway.canbus.jly.ui;

import android.os.Bundle;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class CanUpdateActivity extends BaseActivity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFinishOnTouchOutside(false);
        setContentView(R.layout.can_update_activity_layout);
        addCanbusRemoteView("jly_can_update_view");
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }
}
