package com.szchoiceway.canbus.jly.sevice;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class DebugLog {
    public static boolean prnLog = false;

    public static void enableLog(boolean enable) {
        prnLog = enable;
    }

    public static void i(String tag, String msg) {
        if (prnLog) {
            Log.i(tag, msg);
        }
    }

    public static void d(String tag, String msg) {
        if (prnLog) {
            Log.d(tag, msg);
        }
    }

    public static void w(String tag, String msg) {
        if (prnLog) {
            Log.w(tag, msg);
        }
    }

    public static void e(String tag, String msg) {
        if (prnLog) {
            Log.e(tag, msg);
        }
    }
}
