package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FtEngroyActivity extends AppCompatActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_toyota_main_horizontal);
        FragmentEnergy fragmentEnergy = new FragmentEnergy();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentEnergy, "fragmentNum");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        WgtHideView(R.id.layDriveInfo, false);
    }

    private void WgtHideView(int id, boolean show) {
        findViewById(id).setVisibility(show ? 0 : 8);
    }
}
