package com.szchoiceway.canbus.Bentley;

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
    public int iFADVol = 10;
    public int iBALVol = 10;
    public int byASLVal = 1;
    public int iBassVol = 10;
    public int iTrebleVol = 10;
    public int iMiddleVol = 10;
    public int iMainVol = 28;
    public int byAMPPwrOnoff = 0;
    public int byLoopbacksoundVal = 0;
    public int byOriginalAMPNode = 0;
    public int iTotalDistance = 0;
    public int iMileagemay = 0;
    public int iBatteryvoltage = 0;
    public int iLong_term_Long_mileage = 0;
    public int iLong_term_Fuel_Info = 0;
    public int iLong_term_Average_Speed = 0;
    public int iFrom_Start_Mileage = 0;
    public int iFrom_Start_Fuel_Info = 0;
    public int iFrom_Start_Average_Fuel_Info = 0;
    public int iFrom_Start_Average_Speed = 0;
    public int iFrom_Start_Time = 0;
    public int iCarGrade = 0;
    public int iDamping = 0;
    public int iTireSpeed = 0;
    public boolean bTireMonitoring = false;
    public boolean bTireCalibration = false;
    public int bTireModel = 0;
    public int bTireUnit = 0;
    public int[] iTirePressure = new int[6];
    public boolean bRadarSound = false;
    public boolean bParkingMethod = false;
    public boolean bTempUnit = false;
    public int iTireUnit = 0;
    public int iFuelUnit = 0;
    public boolean bWaterDispensing = false;
    public boolean bInternalEnteringAlarm = false;
    public boolean bIllegalCarAlarm = false;
    public int iAutoTopLightOffdelay = 0;
    public int iPlayStatus = 0;
    public int iCurPlayDisc = 0;
    public boolean bDisc1 = false;
    public boolean bDisc2 = false;
    public boolean bDisc3 = false;
    public boolean bDisc4 = false;
    public boolean bDisc5 = false;
    public boolean bDisc6 = false;
    public boolean bDiscScan = false;
    public boolean bDiscShuffle = false;
    public int bDiscRpt = 0;
    public int bPlayTrackNumber = 0;
    public int bPlayTime = 0;
    public int iRearPlaysource = 0;

    public stBasicInfo() {
        Log.i("stBasicInfo", "***stBasicInfo***");
    }
}
