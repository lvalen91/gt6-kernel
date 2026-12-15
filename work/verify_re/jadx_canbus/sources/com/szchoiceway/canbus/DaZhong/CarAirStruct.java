package com.szchoiceway.canbus.DaZhong;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CarAirStruct {
    public static final String TAG = "CarAirStruct";
    public int m_byOutSideTemp = 0;
    public int m_byTempUnit = 0;
    public boolean bIsThreeTmp = false;
    public boolean bLowResidualOilContent = false;
    public boolean bLowBatteryVoltage = false;
    public boolean bNotDrivingBelt = false;
    public boolean bLowCleaning_Solution = false;
    public boolean bHandbrakeOn = false;
    public boolean bFrontCoverOn = false;
    public boolean bLeftFrontOn = false;
    public boolean bRightFrontOn = false;
    public boolean bLeftRearOn = false;
    public boolean bRightRearOn = false;
    public boolean bRearCoverOn = false;
    public float dwBatteryVoltage = 0.0f;
    public float dwResidualOilContent = 0.0f;
    public float dwmileage = 0.0f;
    public float outsideTemp = 0.0f;
    public int iAutoMode = 0;

    public CarAirStruct() {
        Log.i("CarAirStruct", "***CarAirStruct***");
    }
}
