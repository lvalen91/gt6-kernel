package com.szchoiceway.canbus.M650;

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
    public boolean bBenzLeftDoorOn = false;
    public boolean bBenzRightDoorOn = false;
    public boolean bBenzAKeyOn = false;
    public int iTotalDistance = 0;
    public int iMileagemay = 0;
    public int iAveragefuelconsumption = 0;
    public int iBass = 0;
    public int iMiddle = 0;
    public int iTreble = 0;
    public int iBalanceFR = 0;
    public int iBalanceLR = 0;
    public int iDspOccupancy = 0;
    public int iAdaptiveVolume = 0;
    public int iLanguage = 0;
    public int iTempUnit = 0;
    public boolean bRadarSwitch = false;
    public boolean bQingxieye = false;
    public boolean bCleaningLiquidLow = false;
    public boolean bJingzhihuadong = false;
    public String[] strTirePressure = new String[4];
    public int iHybridStatus = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
