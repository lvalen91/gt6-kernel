package com.szchoiceway.canbus.Infiniti;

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
    public int iTotalDistance = 0;
    public int iMileagemay = 0;
    public int iAveragefuelconsumption = 0;
    public int[] iTirePressure = new int[4];
    public int[] byTireStatus = new int[4];

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
