package com.szchoiceway.canbus.carcool;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class CarcoolAirActivity extends AppCompatActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_toyota_main_horizontal);
        View viewFindViewById = findViewById(R.id.layDriveInfo);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, new FragmentCKAirfand(), "FragmentCKAirfand");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
