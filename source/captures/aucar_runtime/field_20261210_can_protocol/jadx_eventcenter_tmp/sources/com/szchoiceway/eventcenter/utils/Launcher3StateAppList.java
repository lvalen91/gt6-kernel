package com.szchoiceway.eventcenter.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public class Launcher3StateAppList extends ContentObserver {
    public static final String ALL_APPS = "AllApps";
    private static final String LAUNCHER3_STATE = "com.szchoiceway.launcher3.State";
    public static final String NORMAL = "Normal";
    public static final String OVERVIEW = "Overview";
    private CallBack mCallBack;
    private Context mContext;
    private String mState;

    public interface CallBack {
        void onChange(String str);
    }

    private static class Holden {
        private static final Launcher3StateAppList instance = new Launcher3StateAppList();

        private Holden() {
        }
    }

    private Launcher3StateAppList() {
        super(null);
    }

    public static Launcher3StateAppList getInstance() {
        return Holden.instance;
    }

    public String getChangState() {
        return this.mState;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        String string = Settings.System.getString(this.mContext.getContentResolver(), LAUNCHER3_STATE);
        this.mState = string;
        CallBack callBack = this.mCallBack;
        if (callBack != null) {
            callBack.onChange(string);
        }
    }

    public void registerContentObserver(Context context, CallBack callBack) {
        if (context == null) {
            return;
        }
        try {
            this.mCallBack = callBack;
            this.mContext = context;
            context.getContentResolver().registerContentObserver(Settings.System.getUriFor(LAUNCHER3_STATE), false, this);
        } catch (Exception unused) {
        }
    }

    public void unregisterContentObserver() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        try {
            context.getContentResolver().unregisterContentObserver(this);
        } catch (Exception unused) {
        }
    }
}
