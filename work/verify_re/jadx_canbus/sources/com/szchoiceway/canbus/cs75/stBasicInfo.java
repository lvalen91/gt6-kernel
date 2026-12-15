package com.szchoiceway.canbus.cs75;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public boolean bDoorFLeftOn = false;
    public boolean bDoorFRightOn = false;
    public boolean bDoorRLeftOn = false;
    public boolean bDoorRRightOn = false;
    public boolean bBCMCoverOn = false;
    public boolean bFrontCoverOn = false;
    public int iSpeedVal = 0;
    public int iRemainMaintenanceMile = 0;
    public int iParkMode = 4;
    public boolean bNotifyRemainMaintenance = false;
    public int mCS75BackMirror = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
