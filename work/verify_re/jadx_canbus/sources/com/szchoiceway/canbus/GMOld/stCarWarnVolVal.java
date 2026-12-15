package com.szchoiceway.canbus.GMOld;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stCarWarnVolVal {
    public static final String TAG = "stCarWarnVolVal";
    public int averageOil;
    public int averageSpeed;
    public int iVolVal;
    public int remainderRange;
    public int m_iElapsedTimeHour = 0;
    public int m_iElapsedTimeMin = 0;
    public int m_iCurrentMileage = 0;
    public int m_iInstantaneousFuelConsumption = 0;
    public int m_iInstantaneousFuelConsumption_unit = 0;
    public int m_iEngineCoolantTemperature = 0;
    public int m_iBatteryCapacity = 0;
    public int m_iThrottlePercentage = 0;
    public int m_iRearDriveRatio = 0;
    public int m_iOilLevel = 0;

    public stCarWarnVolVal() {
        Log.i("stCarWarnVolVal", "***stCarWarnVolVal***");
    }
}
