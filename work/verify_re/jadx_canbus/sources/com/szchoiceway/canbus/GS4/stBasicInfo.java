package com.szchoiceway.canbus.GS4;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class stBasicInfo {
    public static final String TAG = "stBasicInfo";
    public static boolean bAuto_Unlock = false;
    public static boolean bAuto_compressor_status = false;
    public static boolean bAutomatic_folding_exterior_mirrors = false;
    public static boolean bDaytime_running_lights = false;
    public static boolean bDrive_seat_automatic_heat_set = false;
    public static boolean bFog_lamps_and_auxiliary_steering = false;
    public static boolean bFront_wiper_maintenance_functions = false;
    public static boolean bIntelligent_Key_automatically_identify_seating_positions = false;
    public static boolean bNegative_ion_mode = false;
    public static boolean bPassenger_seat_automatic_heat_set = false;
    public static boolean bRear_wiper_reverse_automatic_wiper = false;
    public static boolean bRemote_left_front_window_and_skylight = false;
    public static boolean bSeat_welcome_feature_set = false;
    public static boolean bSpeed_Lock = false;
    public static byte byAir_comfort_curve_set = 1;
    public static byte byAutoAQSStatus = 1;
    public static byte byAutomatic_light_sensitivity = 1;
    public static int byChargingState = 0;
    public static int byCharging_method = 0;
    public static boolean byCycle_date_friday = false;
    public static boolean byCycle_date_monday = false;
    public static boolean byCycle_date_saturday = false;
    public static boolean byCycle_date_sunday = false;
    public static boolean byCycle_date_thursday = false;
    public static boolean byCycle_date_tuesday = false;
    public static boolean byCycle_date_wednesday = false;
    public static int byEnergyFlow = 0;
    public static byte byLanguage = 2;
    public static byte byLeftAQSLevel = 0;
    public static int byRecovery_level = 0;
    public static byte byRemote_Unlock = 1;
    public static int byReserve_charging_over_time_h = 0;
    public static int byReserve_charging_over_time_m = 0;
    public static int byReserve_charging_start_time_h = 0;
    public static int byReserve_charging_start_time_m = 0;
    public static byte byRightAQSLevel = 0;
    public static byte bySteering_mode = 1;
    public static byte byWith_my_home = 1;
    public static int iAlarm_volume = 1;
    public static int iLan_Idx = 1;
    public static int iOusideTemp = 0;
    public static int iPowerUp_time = 0;
    public static int iSpeed_alarm = 0;
    public static int iStart_time = 0;
    public static String sStartTime = "--";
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
