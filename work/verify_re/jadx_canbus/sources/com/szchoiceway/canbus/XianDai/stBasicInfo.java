package com.szchoiceway.canbus.XianDai;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public boolean bAmplifier;
    public int iBalance;
    public int iBass;
    public int iFader;
    public int iMiddle;
    public int iTreble;
    public int iVolume;
    public boolean bDoorFLeftOn = false;
    public boolean bDoorFRightOn = false;
    public boolean bDoorRLeftOn = false;
    public boolean bDoorRRightOn = false;
    public boolean bBCMCoverOn = false;
    public boolean bFrontCoverOn = false;
    public int iSpeedVal = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
