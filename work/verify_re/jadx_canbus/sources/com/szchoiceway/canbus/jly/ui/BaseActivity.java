package com.szchoiceway.canbus.jly.ui;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends Activity {
    protected View getRemoteView(String packageName, String type, String layoutName) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) getSystemService("window");
            if (Build.VERSION.SDK_INT >= 17 && windowManager != null) {
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            }
            Context contextCreatePackageContext = createPackageContext(packageName, 1);
            LayoutInflater layoutInflater = (LayoutInflater) contextCreatePackageContext.getSystemService("layout_inflater");
            Resources resources = contextCreatePackageContext.getResources();
            XmlResourceParser layout = resources.getLayout(resources.getIdentifier(layoutName, type, packageName));
            if (layoutInflater == null) {
                return null;
            }
            View viewInflate = layoutInflater.inflate(layout, (ViewGroup) null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return viewInflate;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    protected View getRemoteCanbusView(String layoutName) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) getSystemService("window");
            if (Build.VERSION.SDK_INT >= 17 && windowManager != null) {
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            }
            Context contextCreatePackageContext = createPackageContext("com.szchoiceway.canbus", 1);
            LayoutInflater layoutInflater = (LayoutInflater) contextCreatePackageContext.getSystemService("layout_inflater");
            Resources resources = contextCreatePackageContext.getResources();
            XmlResourceParser layout = resources.getLayout(resources.getIdentifier(layoutName, "layout", "com.szchoiceway.canbus"));
            if (layoutInflater == null) {
                return null;
            }
            View viewInflate = layoutInflater.inflate(layout, (ViewGroup) null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return viewInflate;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    protected void addCanbusRemoteView(String layoutName) {
        ((ViewGroup) findViewById(R.id.rl_root)).addView(getRemoteCanbusView(layoutName));
    }
}
