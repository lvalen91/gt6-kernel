package com.szchoiceway.canbus;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.Base.FragmentBean;
import com.szchoiceway.canbus.CarAirBase.CarAirFragmentInfo;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class CarAirActivity extends AppCompatActivity {
    public static final String FRAGMENT_TAG_MAIN = "main";
    private static String TAG = "CarAirActivity";
    private Fragment currentFragment;
    private boolean mNightMode;
    private boolean mInitVar = false;
    private CanApp mApp = null;
    private SysProviderOpt mProvider = null;
    private int mCarType = 0;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;
    private int mCarYear = 0;
    private String mFragmentNum = null;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "onCreate: ");
        this.mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCarType = this.mApp.getCanCarType();
        this.mLogoType = this.mApp.getLogoType();
        this.mCustomerType = this.mApp.getmCustomerType();
        this.mAirSupplierID = this.mApp.getAirSupplierID();
        this.mCarYear = this.mApp.getCarYear();
        this.mNightMode = (getResources().getConfiguration().uiMode & 48) == 32;
        Log.i(TAG, "init mNightMode = " + this.mNightMode);
        this.mInitVar = true;
        Log.i(TAG, "onCreate isInMultiWindowMode(): " + isInMultiWindowMode());
        if (Build.VERSION.SDK_INT <= 33) {
            sendBroadcastAsUser(new Intent(EventUtils.SHOW_CAR_AIR_EVT), UserHandle.ALL);
            getMainThreadHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.canbus.CarAirActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    CarAirActivity.this.finish();
                }
            }, 500L);
            return;
        }
        getWindow().clearFlags(1024);
        if (this.mNightMode) {
            getWindow().getDecorView().setSystemUiVisibility(0);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(8192);
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(67108864);
            getWindow().setStatusBarColor(Color.parseColor("#FFD6D8E1"));
        }
        setContentView(R.layout.layout_car_air_climate);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        isInMultiWindowMode();
        initFragment();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CarAirActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(CarAirActivity.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.i(TAG, "onDestroy");
        super.onDestroy();
    }

    private void initFragment() {
        Bundle arguments;
        Fragment fragment = this.currentFragment;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            String string = arguments.getString("FragmentNum");
            String str = this.mFragmentNum;
            if (str != null && str.equals(string)) {
                return;
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("main");
        if (fragmentFindFragmentByTag != null) {
            if (supportFragmentManager.getFragments().size() > 1) {
                supportFragmentManager.popBackStackImmediate();
            }
            Log.i(TAG, "initFragment: mFragmentNum = " + this.mFragmentNum);
            Bundle bundle = new Bundle();
            bundle.putString("FragmentNum", this.mFragmentNum);
            fragmentFindFragmentByTag.setArguments(bundle);
            fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentFindFragmentByTag, "main");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        CarAirFragmentInfo.getInstance().init(this.mCustomerType, this.mCarType, this.mLogoType, this.mCarYear, this.mAirSupplierID);
        replaceFragment();
    }

    private void replaceFragment() {
        InstantiationException e;
        FragmentCanBase fragmentCanBase;
        IllegalAccessException e2;
        ClassNotFoundException e3;
        Log.e(TAG, "mCarType = " + this.mCarType + ",FragmentNum=" + this.mFragmentNum);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        FragmentBean fragmentBean = CarAirFragmentInfo.getInstance().getFragmentBean();
        Log.i(TAG, "replaceFragment fragmentBean: " + fragmentBean);
        FragmentCanBase fragmentCanBase2 = null;
        if (fragmentBean != null) {
            try {
                Class<?> cls = Class.forName(fragmentBean.getMainFragment());
                if (cls != null) {
                    fragmentCanBase = (FragmentCanBase) cls.newInstance();
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("FragmentNum", this.mFragmentNum);
                        fragmentCanBase.setArguments(bundle);
                    } catch (ClassNotFoundException e4) {
                        e3 = e4;
                        e3.printStackTrace();
                    } catch (IllegalAccessException e5) {
                        e2 = e5;
                        e2.printStackTrace();
                    } catch (InstantiationException e6) {
                        e = e6;
                        e.printStackTrace();
                    }
                    fragmentCanBase2 = fragmentCanBase;
                }
            } catch (ClassNotFoundException e7) {
                e3 = e7;
                fragmentCanBase = null;
            } catch (IllegalAccessException e8) {
                e2 = e8;
                fragmentCanBase = null;
            } catch (InstantiationException e9) {
                e = e9;
                fragmentCanBase = null;
            }
        }
        Log.i(TAG, "replaceFragment fragment: " + fragmentCanBase2);
        if (fragmentCanBase2 != null) {
            if (supportFragmentManager.getFragments().size() > 1) {
                supportFragmentManager.popBackStackImmediate();
            }
            this.currentFragment = fragmentCanBase2;
            fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentCanBase2, "main");
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
