package com.szchoiceway.canbus;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class TestActivity extends Activity {
    protected static String TAG = "TestActivity";
    public static TestActivity testActivity;
    protected SysProviderOpt mSysProviderOpt = null;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.TestActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (EventUtils.ACTION_BACKCAR_END.equals(intent.getAction())) {
                TestActivity.this.finish();
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_BACKCAR_END);
        registerReceiver(this.mReceiver, intentFilter);
        testActivity = this;
    }

    @Override // android.app.Activity
    protected void onResume() {
        Log.i(TAG, "onResume");
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.mReceiver);
    }

    private void initView() {
        Drawable drawableLoadPage2Bitmp;
        int recordInteger = this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 0);
        boolean recordBoolean = this.mSysProviderOpt.getRecordBoolean(SysProviderOpt.SYS_LAMP_STATUS, false);
        View viewFindViewById = findViewById(R.id.vwTestBackground);
        if (viewFindViewById != null) {
            if (recordInteger == 1) {
                drawableLoadPage2Bitmp = getDefaultPage1Drawable(recordBoolean);
            } else {
                drawableLoadPage2Bitmp = loadPage2Bitmp(recordBoolean);
            }
            if (drawableLoadPage2Bitmp == null) {
                drawableLoadPage2Bitmp = getDefaultPage2Drawable(recordBoolean);
            }
            viewFindViewById.setBackground(drawableLoadPage2Bitmp);
        }
    }

    public Drawable loadPage2Bitmp(boolean z) {
        String str = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_day.jpg";
        if (z) {
            str = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_night.jpg";
        }
        return new BitmapDrawable(getResources(), (!new File(str).exists() || str == null) ? null : BitmapFactory.decodeFile(str));
    }

    public Drawable getDefaultPage1Drawable(boolean z) {
        if (z) {
            return getDrawable(R.drawable.beijing_11);
        }
        return getDrawable(R.drawable.beijing_10);
    }

    public Drawable getDefaultPage2Drawable(boolean z) {
        if (z) {
            return getDrawable(R.drawable.beijing_9);
        }
        return getDrawable(R.drawable.bk2);
    }
}
