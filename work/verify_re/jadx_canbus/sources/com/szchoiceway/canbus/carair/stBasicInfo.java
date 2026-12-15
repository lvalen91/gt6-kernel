package com.szchoiceway.canbus.carair;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public int bFAD = 0;
    public int bBAL = 0;
    public int bBASS = 0;
    public int bTREBLE = 0;
    public int bMIDDLE = 0;
    public int bSCV = 0;
    public byte[] mAmpData = new byte[8];
    public byte[] mUserData = new byte[8];
    public byte[] mWelGreetingData = new byte[16];

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
