package com.szchoiceway.CarType;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.utils.ChUIUtil;

/* JADX INFO: loaded from: classes.dex */
public class AdvanceSelectCarTypeActivity extends AppCompatActivity {
    private SysProviderOpt mSysProvider;
    private int mUINumber = 0;
    public int mScreenWidth = 0;
    public int mScreenHeight = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle saveInstanceState) {
        super.onCreate(saveInstanceState);
        this.mSysProvider = ((CanApp) getApplication()).getProvider();
        int i = ((CanApp) getApplication()).getmUINumber();
        this.mUINumber = i;
        if (i == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        setContentView(R.layout.activity_cartype_set);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            this.mScreenWidth = displayMetrics.widthPixels;
            this.mScreenHeight = displayMetrics.heightPixels;
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lytMainPage);
        if (((CanApp) getApplication()).getmUINumber() == 108) {
            int i2 = (int) (ChUIUtil.mDensity * 81.0f);
            Log.i("TAG", "onCreate:side size=  " + i2);
            if (relativeLayout != null) {
                relativeLayout.setPadding(i2, 0, i2, 0);
            }
        } else if (((CanApp) getApplication()).getmUINumber() == 44 || ((CanApp) getApplication()).getmUINumber() == 138) {
            if (this.mScreenWidth == 1024 && this.mScreenHeight == 600) {
                if (relativeLayout != null) {
                    relativeLayout.setPadding(0, 0, 0, 80);
                }
            } else if (relativeLayout != null) {
                relativeLayout.setPadding(0, 0, 0, 122);
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        FactoryCarType factoryCarType = new FactoryCarType();
        fragmentTransactionBeginTransaction.replace(R.id.fragmentContainer, factoryCarType).commit();
        Intent intent = getIntent();
        if (intent != null && intent.getIntExtra("EXTRA_KEY_SET_CARTYPE_LIST", 0) == 1) {
            factoryCarType.setEnableCustomize(true);
        }
        setResult(-1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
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
