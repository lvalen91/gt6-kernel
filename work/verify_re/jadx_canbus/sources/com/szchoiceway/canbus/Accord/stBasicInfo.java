package com.szchoiceway.canbus.Accord;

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
    public boolean bDaoDang = false;
    public boolean bNoPdang = false;
    public boolean bCarKeyOn = false;
    public boolean bLightInfoOn = false;
    public boolean bHandbrakeOn = false;
    public boolean bPassengerairbagOn = false;
    public boolean bKeyVolOFF = false;
    public boolean bKeyMuteOn = false;
    public boolean bTractionControlSystemOn = false;
    public boolean bTurnlightsFlashThreeOn = false;
    public boolean bMessageBeepOn = false;
    public boolean bWarningBeepOn = false;
    public byte byCurrentsoundmode = 0;
    public byte byMileageUnit = 0;
    public byte bySaveModeofTravelplan = 0;
    public byte bySaveModeofCarSpeep = 0;
    public boolean bLightAutoAjust = false;
    public byte byPercentofEngineNotHot = 0;
    public boolean bShowEngineNotHot = false;
    public boolean bSmallLightOn = false;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
