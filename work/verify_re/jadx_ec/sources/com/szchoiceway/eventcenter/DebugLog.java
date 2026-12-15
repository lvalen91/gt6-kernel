package com.szchoiceway.eventcenter;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class DebugLog {
    private static boolean prnLog = false;

    public static void enableLog(boolean z) {
        prnLog = z;
    }

    public static void i(String str, String str2) {
        if (prnLog) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (prnLog) {
            Log.d(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (prnLog) {
            Log.w(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (prnLog) {
            Log.e(str, str2);
        }
    }
}
