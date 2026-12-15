package com.szchoiceway.atmosphere;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.atmosphere.base.BaseActivity;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.atmosphere.ui.MenuFragment;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends BaseActivity {
    private static final String Land_Air_Setting = "Land_Air_Setting";
    private static final String Land_atmosphere = "Land_atmosphere";
    private int mUINumber = 0;
    protected BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.szchoiceway.atmosphere.MainActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            intent.getAction().equals(EventUtils.MCU_MSG_CAN_ALL_INFO);
        }
    };

    @Override // com.szchoiceway.atmosphere.base.BaseActivity
    protected int getLayoutId() {
        return R.layout.activity_atmosphere_main;
    }

    @Override // com.szchoiceway.atmosphere.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        this.mUINumber = ((CanApp) getApplication()).getmUINumber();
        Log.i("atmosphereActivity", "onCreate:mUINumber =  " + this.mUINumber);
        if (this.mUINumber != 108) {
            if (Build.VERSION.SDK_INT > 29) {
                MultipleUtils.setCustomDensity2(this, getResources(), 1);
            }
        } else {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        showMenuFragment(new MenuFragment());
    }

    private void showMenuFragment(BaseFragment menuFragment) {
        showFragment(R.id.frame_menu, menuFragment);
    }

    public void showContentFragment(BaseFragment fragment) {
        showFragment(R.id.frame_content, fragment);
    }

    private void showFragment(int resId, BaseFragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(resId, fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
