package com.szchoiceway.canbus.Jeep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class JeepMainActivity extends AppCompatActivity {
    public static final String FRAGMENT_TAG = "FragmentTag";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "JeepMainActivity";
    private static CanApp mApp = null;
    public static int mCurrentPage = -1;
    private boolean mInitVar = false;
    private SysProviderOpt mProvider = null;
    private int mUINumber = 0;
    private int mCarType = 0;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;
    private consoleModule mModule = new consoleModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.JeepMainActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            JeepMainActivity.this.initFragment();
        }
    };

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
        registerReceiver();
        this.mInitVar = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.JeepMainActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(JeepMainActivity.TAG, "Thread run");
                    JeepMainActivity.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                JeepMainActivity.this.mhandler.sendMessage(JeepMainActivity.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initFragment() {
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
        FragmentJeepMain fragmentJeepMain = new FragmentJeepMain();
        if (supportFragmentManager.getFragments().size() > 1) {
            supportFragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentJeepMain, "main");
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
