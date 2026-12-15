package com.szchoiceway.canbus.DaZhong;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stServiceInfo {
    public static final String TAG = "stServiceInfo";
    public static boolean bMaintenance_position = false;
    public static byte byOil_change_service_DaysMode = 0;
    public static byte byOil_change_service_DistanceMode = 0;
    public static byte byOil_change_service_DistanceUnit = 0;
    public static byte byVolkswageninspectionDaysMode = 0;
    public static byte byVolkswageninspectionDistanceMode = 0;
    public static byte byVolkswageninspectionDistanceUnit = 0;
    public static String cVehicleNO = "";
    public static int iOil_change_service_Days;
    public static int iOil_change_service_Distance;
    public static int iVolkswageninspectionDays;
    public static int iVolkswageninspectionDistance;

    public stServiceInfo() {
        Log.i(TAG, "***stServiceInfo***");
    }
}
