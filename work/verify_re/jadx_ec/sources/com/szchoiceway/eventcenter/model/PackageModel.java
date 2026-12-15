package com.szchoiceway.eventcenter.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class PackageModel {
    private static final String TAG = "PackageModel";
    protected static EventService mContext;
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();

    public PackageModel(EventService eventService) {
        mContext = eventService;
        registerReceiver();
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            mContext.registerReceiver(this.mModel, intentFilter);
            this.register = true;
        }
        Log.i(TAG, "registerReceiver");
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = mContext) != null) {
            eventService.unregisterReceiver(this.mModel);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }

    public void onDestroy() {
        unregisterReceiver();
    }

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REMOVED")) {
                try {
                    String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                    Log.i(PackageModel.TAG, "packageName = " + schemeSpecificPart);
                    String recordValue = PackageModel.mContext.getSysProviderOpt().getRecordValue(SysProviderOpt.SET_NavPackageName_KEY);
                    if (schemeSpecificPart == null || schemeSpecificPart.length() <= 0 || !schemeSpecificPart.equals(recordValue)) {
                        return;
                    }
                    PackageModel.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SET_NavPackageName_KEY, "");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
