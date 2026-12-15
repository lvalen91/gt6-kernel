package com.szchoiceway.siyi;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class PitchMainActivity extends AppCompatActivity {
    public static final String FRAGMENT_TAG = "FragmentTag";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "PitchMainActivity";
    private static CanApp mApp = null;
    public static int mCurrentPage = -1;
    private boolean mInitVar = false;
    private SysProviderOpt mProvider = null;
    private int mUINumber = 0;
    private int mCarType = 0;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mLogoType = mApp.getLogoType();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mCustomerType = mApp.getmCustomerType();
        setContentView(R.layout.activity_main);
        this.mInitVar = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        initFragment();
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    private void initFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("main");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentFindFragmentByTag, "main");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            replaceFragment();
        }
    }

    private void replaceFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        FragmentJeepPitchRoll fragmentJeepPitchRoll = new FragmentJeepPitchRoll();
        if (supportFragmentManager.getFragments().size() > 1) {
            supportFragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentJeepPitchRoll, "main");
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
