package com.szchoiceway.canbus.FordCanbus;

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
    public boolean bTempUnit = false;
    public boolean bMileUnit = false;
    public int iLanguage = 1;
    public int iLamp = 1;
    public int iAMbientLight = 50;
    public boolean bAmpMute = false;
    public int iAmpVol = 0;
    public int iBAL = 0;
    public int iFAD = 0;
    public int iBASS = 0;
    public int iMID = 0;
    public int iTRE = 0;
    public int iSoundEffect = 0;
    public int iAdaptiveSpeed = 0;
    public boolean bResetAll = false;
    public boolean bResetEffect = false;
    public int iSpeedVal = 0;
    public int iCarAirTypeInfo = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
