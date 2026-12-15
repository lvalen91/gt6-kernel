package com.szchoiceway.canbus.FengTian;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FtAirModeActivity extends AppCompatActivity {
    private boolean autoClose = false;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_toyota_main_horizontal);
        this.autoClose = getIntent().getBooleanExtra("autoClose", false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.autoClose = intent.getBooleanExtra("autoClose", false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FragmentAirFanMode fragmentAirFanMode = new FragmentAirFanMode();
        Bundle bundle = new Bundle();
        bundle.putBoolean("autoClose", this.autoClose);
        fragmentAirFanMode.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentAirFanMode, "fragmentNum");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        WgtHideView(R.id.layDriveInfo, false);
    }

    private void WgtHideView(int id, boolean show) {
        findViewById(id).setVisibility(show ? 0 : 8);
    }
}
