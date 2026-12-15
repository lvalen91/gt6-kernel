package com.szchoiceway.canbus;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.eventcenter.IEventService;

/* JADX INFO: loaded from: classes.dex */
public class SysProviderOpt {
    public static final String CAN_ALL_BRIGHTNESS_KEY = "CAN_AllBrightness_Key";
    public static final String CAN_BREATHE_KEY = "CAN_Breathe_Key";
    public static final String CAN_CAR_GONGYANG_SWC_TYPE_KEY = "CAN_Car_Gongyang_Swc_type_Key";
    public static final String CAN_CAR_TRAJECTORY_TYPE_KEY = "CAN_Car_Trajectory_type_Key";
    public static final String CAN_CHANNEL1_KEY = "CAN_Channel1_Key";
    public static final String CAN_CHANNEL1_NUM_KEY = "CAN_Channel1_Num_Key";
    public static final String CAN_CHANNEL23_1_KEY = "CAN_Channel23_1_Key";
    public static final String CAN_CHANNEL23_2_KEY = "CAN_Channel23_2_Key";
    public static final String CAN_CHANNEL23_3_KEY = "CAN_Channel23_3_Key";
    public static final String CAN_CHANNEL23_4_KEY = "CAN_Channel23_4_Key";
    public static final String CAN_CHANNEL23_5_KEY = "CAN_Channel23_5_Key";
    public static final String CAN_CHANNEL23_6_KEY = "CAN_Channel23_6_Key";
    public static final String CAN_CHANNEL23_NUM_KEY = "CAN_Channel23_Num_Key";
    public static final String CAN_CHANNEL2_KEY = "CAN_Channel2_Key";
    public static final String CAN_CHANNEL3_KEY = "CAN_Channel3_Key";
    public static final String CAN_CHANNEL4_KEY = "CAN_Channel4_Key";
    public static final String CAN_CHANNEL5_KEY = "CAN_Channel5_Key";
    public static final String CAN_CHANNEL6_KEY = "CAN_Channel6_Key";
    public static final String CAN_COLOR_STYLE_KEY = "CAN_ColorStyle_Key";
    public static final String CAN_CUSTOM_STYLE_KEY = "CAN_Customize_Style_Key";
    public static final String CAN_FORD_LEFTRIGHT_KEY = "Can_FordLeftRightEnable";
    public static final String CAN_FORD_UPDOWN_KEY = "Can_FordUpDownEnable";
    public static final String CAN_FORD_WHEEL_KEEP_DOWN = "Can_FordWheelKeepDown";
    public static final String CAN_FRAG_LAST = "Can_Frag_Last";
    public static final String CAN_GLOBAL_KEY = "CAN_Global_Key";
    public static final String CAN_GOLF7_ENABLE = "Can_Golf7Enable";
    public static final String CAN_PASSAGE1_KEY = "CAN_Passage1_Key";
    public static final String CAN_PASSAGE2_KEY = "CAN_Passage2_Key";
    public static final String CAN_PASSAGE3_KEY = "CAN_Passage3_Key";
    public static final String CAN_SET_MILES_SWITCH_KEY = "Can_Set_Miles_Switch_Key";
    public static final String CAN_XFY_AIR_BOX_VER = "Can_XFYAirBoxVer";
    public static final String CAN_ZHONGMAI_BREATHMODE = "CAN_ZHONGMAI_BREATHMODE";
    public static final String CAN_ZHONGMAI_BURSTFLASHINGMODE = "CAN_ZHONGMAI_BURSTFLASHINGMODE";
    public static final String CAN_ZHONGMAI_COLORMODE = "CAN_ZHONGMAI_COLORMODE";
    public static final String CAN_ZHONGMAI_COMETTAIL = "CAN_ZHONGMAI_COMETTAIL";
    public static final String CAN_ZHONGMAI_SENSITIVITY = "CAN_ZHONGMAI_SENSITIVITY";
    public static final String CAN_ZHONGMAI_SPEED = "CAN_ZHONGMAI_SPEED";
    private static final String CONTENT_NAME = "content://com.szchoiceway.eventcenter.SysVarProvider/SysVar";
    public static final String DG_ANGLE_VALUES = "DG_ANGLE_VALUES";
    public static final String DG_B_VALUES = "DG_B_Values";
    public static final String DG_G_VALUES = "DG_G_Values";
    public static final String DG_R_VALUES = "DG_R_Values";
    public static final String KEY_RADIO_ZONE_SETTINGS = "COM.SZCHOICEWAY_RADIO_ZONE_SETTINGS";
    public static final String MONDEO_CAR_PHONE_CALL_STATE = "EventUtils.MONDEO_CAR_PHONE_CALL_STATE";
    public static final String SET_AMPPWRONOFF_CAN = "Set_AMPPwrOnoff_CAN";
    public static final String SET_AUDIO_PILOT_CAN = "Set_AudioPilot_CAN";
    public static final String SET_AUTO_RUN_GPS_KEY = "Set_AutoRunGPS";
    public static final String SET_BAL_FA_CAN = "Set_BalanaceFA_CAN";
    public static final String SET_BAL_FA_KEY = "Set_BalanaceFA";
    public static final String SET_BAL_LR_CAN = "Set_BalanaceLR_CAN";
    public static final String SET_BAL_LR_KEY = "Set_BalanaceLR";
    public static final String SET_BASS_FREQ_CAN = "Set_Bass_Freq_CAN";
    public static final String SET_BASS_FREQ_KEY = "Set_Bass_Freq";
    public static final String SET_BASS_KEY = "Set_Bass_Val";
    public static final String SET_BOSE_CENTERPOINT_CAN = "Set_Bose_Centerpoint_CAN";
    public static final String SET_BRAKE_DETECT_KEY = "Set_BrakeDetection";
    public static final String SET_BYSPEED_CAN = "Set_BySpeed_CAN";
    public static final String SET_CAN_BENZ_ML_POWER_KEY = "Set_CanCarBenzMlPower_Key";
    public static final String SET_CAN_NOT_FM_MODE_KEY = "Set_CanCarNotFMMode_Key";
    public static final String SET_CAN_TANTU_UNIT_KEY = "Set_CanCarTantu_Unit_Key";
    public static final String SET_CAR_TOUCH_ORIGIN_KEY = "SYS_Car_TouchOrigin_Key";
    public static final String SET_DAY_LIGHT_KEY = "Set_Day_Light";
    public static final String SET_DOOR_TIP_KEY = "Set_DoorTip";
    public static final String SET_DRIVERS_FIELD_CAN = "Set_Drivers_Field_CAN";
    public static final String SET_EQMODE_KEY = "Set_Eq_Mode";
    public static final String SET_FRONT_CAMERA_TIME_KEY = "Sys_Front_Camera_Time_Key";
    public static final String SET_FRONT_SIGN_DETECT_KEY = "Set_FrontSignDetect";
    public static final String SET_LANGUAGE_KEY = "Set_Language_Select";
    public static final String SET_LOCAL_NAV_KEY = "Set_LocalNavi";
    public static final String SET_LOOP_BACK_SOUND_KEY = "Loop_back_sound";
    public static final String SET_LOUDNESS_KEY = "Set_Loudness";
    public static final String SET_LZ_ALPHA_CLIMATE_TYPE_KEY = "Set_LZ_Alpha_Climate_Type_Key";
    public static final String SET_MAIN_VOL_CAN = "Set_Main_Vol_CAN";
    public static final String SET_MIDDLE_FREQ_CAN = "Set_Middle_Freq_CAN";
    public static final String SET_MIDDLE_FREQ_KEY = "Set_Middle_Freq";
    public static final String SET_MIDDLE_KEY = "Set_Middle_Val";
    public static final String SET_MUTE_ON_CAN = "Set_MuteOn_CAN";
    public static final String SET_NIGHT_LIGHT_KEY = "Set_Night_Light";
    public static final String SET_NORMAL_SOUND_FIELD_CAN = "Set_Normal_Sound_Field_CAN";
    public static final String SET_PLUGIN_LEFT_HOT_SET = "PLUGIN_LEFT_HOT_SET";
    public static final String SET_PLUGIN_RIGHT_HOT_SET = "PLUGIN_RIGHT_HOT_SET";
    public static final String SET_P_SEL_STATE_KEY = "Set_P_Sel_State";
    public static final String SET_REAR_SEAT_AUDIO_CAN = "Set_Rear_Seat_Audio_CAN";
    public static final String SET_REAR_SOUND_FIELD_CAN = "Set_Rear_Sound_Field_CAN";
    public static final String SET_SHOW_FRONT_BUTTON_KEY = "Set_Show_front_button";
    public static final String SET_SPECIAL_EDITION_KEY = "SpecialEdition";
    public static final String SET_SUBWOOFER_KEY = "Set_Subwoofer";
    public static final String SET_SURROUND_SOUND_CAN = "Set_Surround_Sound_CAN";
    public static final String SET_TOUCH_BEEP_KEY = "Set_TouchBeep";
    public static final String SET_TREBLE_FREQ_CAN = "Set_Treble_Freq_CAN";
    public static final String SET_TREBLE_FREQ_KEY = "Set_Treble_Freq";
    public static final String SET_TREBLE_KEY = "Set_Treble_Val";
    public static final String SET_USER_BASS_KEY = "Set_User_Bass";
    public static final String SET_USER_MIDDLE_KEY = "Set_User_Middle";
    public static final String SET_USER_TREBLE_KEY = "Set_User_Treble";
    public static final String SYS_360_SET = "Sys_360_Set";
    public static final String SYS_3D_DATA_RE_X = "Sys_3D_Data_Re_X";
    public static final String SYS_3D_DATA_RE_Y = "Sys_3D_Data_Re_Y";
    public static final String SYS_3D_DATA_RE_Z = "Sys_3D_Data_Re_Z";
    public static final String SYS_ADD_SUB_SET = "Sys_addsubset";
    public static final String SYS_ADJUST_CAR_VOL_KEY = "Sys_Adjust_Car_Vol_Key";
    public static final String SYS_AIR_BAG_LIGHT_KEY = "Sys_air_bag_light_key";
    public static final String SYS_AIR_CONDITIONING_TYPE_KEY = "Sys_Air_Conditioning_Type_key";
    public static final String SYS_AIR_DUAL_KEY = "Sys_Air_Dual_Key";
    public static final String SYS_AIR_FANLEVEL_KEY = "Sys_AirFanLevel_Key";
    public static final String SYS_AIR_MANUAL_AUTO_DUAL_ZONE_SET_KEY = "Sys_Air_Manul_Auto_Dual_Zone_Set_key";
    public static final String SYS_AIR_PANNEL_TYPE_KEY = "Sys_Air_Pannel_type";
    public static final String SYS_AIR_SEAT_COLD_KEY = "Sys_air_seat_cold_key";
    public static final String SYS_AIR_SEAT_HOT_KEY = "Sys_air_seat_hot_key";
    public static final String SYS_AIR_WHEEL_HOT_KEY = "Sys_air_wheel_hot_key";
    public static final String SYS_AMBIENT_LIGHT_KEY = "Sys_Ambient_Light_Key";
    public static final String SYS_AMBIENT_LIGHT_VAULE_KEY = "Sys_Ambient_Light_Vaule_Key";
    public static final String SYS_AMPLIFER_SET = "Sys_AmplifierSet_Set";
    public static final String SYS_ANJI_STAR_KEY = "Sys_AnjiStar";
    public static final String SYS_ASTL_UI_SETTING = "Sys_Astl_ui_Setting";
    public static final String SYS_AUTO_SOUND_SWITCH_SET = "Sys_Auto_SoundSwitch_Set";
    public static final String SYS_BACKCAR_ANGLE = "SYS_BACKCAR_ANGLE";
    public static final String SYS_BACKCAR_TYPE_KEY_SET = "Sys_Backcar_type_key_set";
    public static final String SYS_BACK_RADAR_AUTO_PARKING_KEY = "Sys_Back_Radar_Auto_Parking_Key";
    public static final String SYS_BAR_AIR_SHOW_SET = "Sys_BarAirShow_Set";
    public static final String SYS_BEIQI_BUS_USE_EV_CHARGER_KEY = "Sys_beiqi_bus_use_ev_charger_key";
    public static final String SYS_BENZ_CARTYPE_KEY = "Sys_Benz_cartype";
    public static final String SYS_BENZ_ML_CAR_TYPE_YEAR_KEY = "Sys_BenzML_Car_Type_Year_Key";
    public static final String SYS_BRIGHT_SET = "Sys_bright_set";
    public static final String SYS_BT_LAUNCH_SOUND_KEY = "Sys_BT_Launch_Sound_Key";
    public static final String SYS_CADILLAC_CAR_TYPE_KEY = "Sys_Cadillac_Car_Type_Key";
    public static final String SYS_CAMRY_AIR_SUPPLIER_KEY = "Sys_camry_air_Supplier_id";
    public static final String SYS_CAMRY_HBRID_CAR_KEY = "Sys_Camry_Hbrid_car";
    public static final String SYS_CAN_F150_AMBIENT_LIGHT_KEY = "Sys_Can_F150_Ambient_Light_Key";
    public static final String SYS_CAN_UPDATE_KEY = "Sys_Can_Update";
    public static final String SYS_CARINFOR_ID = "Sys_CarInfor_ID";
    public static final String SYS_CARINFOR_NAME = "Sys_Carinfor_Name";
    public static final String SYS_CARINFOR_NAME_EN = "Sys_Carinfor_Name_en";
    public static final String SYS_CAR_AMP_TYPE_KEY = "Sys_Car_Amp_Type_Key";
    public static final String SYS_CAR_AMP_VOL_MEMORY_KEY = "Sys_CarAmp_Vol_Memory_Key";
    public static final String SYS_CAR_SOUND_TYPE_SET = "Sys_CarSoundType_Set";
    public static final String SYS_CAR_SPEED_UNIT = "Sys_Car_Speed_Unit";
    public static final String SYS_CAR_SPEED_WARN_KEY = "Sys_Car_Speed_Warn_Set";
    public static final String SYS_CAR_SXM_SET_KEY = "Sys_Car_SXM_Set_key";
    public static final String SYS_CAR_SYNC_SET_KEY = "Sys_Car_Sync_Set_key";
    public static final String SYS_CAR_SYNC_SYSTEM_SET_KEY = "Sys_Car_Sync_System_Set_key";
    public static final String SYS_CAR_TYPE_KEY = "Sys_CarType";
    public static final String SYS_CHANGE_AIR_BUTTON_ORDER_KEY = "Sys_Change_air_button_order";
    public static final String SYS_CHANGE_AIR_UI_KEY = "Sys_Change_air_ui";
    public static final String SYS_CLIMATE_TIME_OUT_KEY = "Sys_Climate_Time_Out_key";
    public static final String SYS_CONTRAST_SET = "Sys_Light_contrast_set";
    public static final String SYS_CS75_BACK_MIRROR = "SYS_CS75_BACK_MIRROR";
    public static final String SYS_CS75_NOTIFY_REMAIN = "Sys_cs75_Notify_remain";
    public static final String SYS_CS75_TRACK_MODE = "Sys_cs75_track_mode";
    public static final String SYS_CUSTOMER_TYPE_KEY = "Sys_CustomerType";
    public static final String SYS_Car_Side_Assist_Sys_SeCurity = "CarSideAssistSysSeCurity";
    public static final String SYS_DODGE_RAM_YEAR_KEY = "Sys_Dodge_ram_year";
    public static final String SYS_F150_AMP_KEY = "Sys_f150_amp";
    public static final String SYS_F150_LANGUAGE_KEY = "Sys_f150_language_key";
    public static final String SYS_F150_TEMP_UNIT_KEY = "Sys_f150_temp_unit_key";
    public static final String SYS_F150_YEAR_KEY = "Sys_f150_year";
    public static final String SYS_FIRST_SHOW_KEY = "Sys_first_show_key";
    public static final String SYS_FM_CURFREQ_KEY = "Sys_FMCurFreq_Key";
    public static final String SYS_FORD_EXPDITION_YEAR_KEY = "Sys_ford_expdition_year";
    public static final String SYS_FORD_TAURUS_YEAR_KEY = "Sys_ford_taurus_year";
    public static final String SYS_FRONT_RADAR_SHOW_SET = "Sys_Front_Radar_Show_Set";
    public static final String SYS_FRONT_RADAR_VOL = "Sys_Front_Radar_Vol";
    public static final String SYS_FULLMODE_ENABLE = "Sys_FullModeEnable";
    public static final String SYS_FX35_YEAR_KEY = "Sys_fx35_year";
    public static final String SYS_GYROSCOPE_SETTINGS = "Sys_Gyro_Scope_Settings";
    public static final String SYS_GYRO_DERECTION_SETTINGS = "Sys_Gyro_Derection_Settings";
    public static final String SYS_GYRO_SPACE_SETTINGS = "Sys_Gyro_Space_Settings";
    public static final String SYS_GYRO_SPIN_SETTINGS = "Sys_Gyro_Spin_Settings";
    public static final String SYS_HIGHLANDER_YEAR_TYPE_KEY = "Sys_Highlander_Year_Type_Key";
    public static final String SYS_HOLDEN_CAR_TYPE = "Sys_Holden_Car_Type";
    public static final String SYS_HUE_SET = "Sys_hue_set";
    public static final String SYS_INFINITI_YEAR_KEY = "Sys_Infiniti_year";
    public static final String SYS_IS_BOOT_LOGO_LOADED = "SYS_IS_BOOT_LOGO_LOADED";
    public static final String SYS_KOLEOS_YEAR_KEY = "Sys_Koleos_year";
    public static final String SYS_KSP_LAMP_INFO_KEY = "Sys_ksp_lamp_info";
    public static final String SYS_LANDROVER_CAR_TYPE_KEY = "Sys_Landrover_Car_Type_Key";
    public static final String SYS_LANDSCAPE_KEY = "Sys_Landscape";
    public static final String SYS_LAST_MODE_KEY = "Sys_Last_Mode";
    public static final String SYS_LEFT_KNOB_FUNCTION_KEY = "Sys_Left_Knob_function_Key";
    public static final String SYS_LEFT_SET_HOT_KEY = "Sys_Left_set_hot_Key";
    public static final String SYS_LIGHT_LEVEL_SET = "Sys_Light_Level_set";
    public static final String SYS_LJY_YEAR_KEY = "Sys_Ljy_Year_key";
    public static final String SYS_LOGO_TYPE_KEY = "Sys_LogoType";
    public static final String SYS_Landcruise_YEAR_TYPE_KEY = "Sys_Landcruise_Year_Type_Key";
    public static final String SYS_MALIBU_XL_ZHONG = "Sys_Malibu_xl_zhong";
    public static final String SYS_MASERATI_CARTYPE_KEY = "Sys_Maserati_cartype";
    public static final String SYS_MCU_SET_KEY = "Sys_McuSet";
    public static final String SYS_MG_CARTYPE_KEY = "Sys_MG_cartype";
    public static final String SYS_MSATURATION_SET = "Sys_msaturation_set";
    public static final String SYS_NEW_AIR = "SYS_NEW_AIR";
    public static final String SYS_NISSAN_CARTYPE_KEY = "Sys_Nissan_CarType_Key";
    public static final String SYS_ORIGINAL_AMP_KEY = "Sys_original_amp";
    public static final String SYS_ORIGINAL_CAR_AUX = "Sys_Original_Car_aux";
    public static final String SYS_ORIGINAL_WITH_AMP = "SYS_ORIGINAL_WITH_AMP";
    public static final String SYS_OULAND_CARTYPE_KEY = "Sys_Ouland_cartype";
    public static final String SYS_PASSENGERON_AIRBAG_LIGHT_KEY = "Sys_PassengerOn_Airbag_Light_Key";
    public static final String SYS_PASSENGER_AIRBAG_LIGHT_AIR_PANEL_KEY = "Sys_Passenger_Airbag_light_Air_Panel_key";
    public static final String SYS_PLUG_HOT_SEAT_SET = "Sys_Plug_hot_set_Set";
    public static final String SYS_PLUG_IN_RADAR_SET = "Sys_Plugin_radar_Set";
    public static final String SYS_POWER_KEY_SET = "Sys_Power_key_set";
    public static final String SYS_POWER_LIFTGATE_KEY = "Sys_Power_liftgate";
    public static final String SYS_RADAR_OPTION_KEY = "Sys_Radar_Opyion_Key";
    public static final String SYS_REAR_AIR = "Sys_rear_air";
    public static final String SYS_REAR_DOOR_TIP_SET = "Sys_Rear_Door_Tip_Set";
    public static final String SYS_RECFM_FREQ_KEY = "Sys_RECFMFreq_Key";
    public static final String SYS_RIGHT_KNOB_FUNCTION_KEY = "Sys_Right_Knob_function_Key";
    public static final String SYS_RIGHT_SET_HOT_KEY = "Sys_Right_set_hot_Key";
    public static final String SYS_RTUNDRA_CARTYPE_KEY = "Sys_Tundra_cartype";
    public static final String SYS_RUIZHI_CARTYPE_KEY = "Sys_Ruizhi_cartype";
    public static final String SYS_SCREENORIGIN_KEY = "Sys_ScreenOrigin";
    public static final String SYS_SECOND_SHOW_KEY = "Sys_second_show_key";
    public static final String SYS_SET_SHOW_DOOR_STATE = "Sys_set_show_door_state";
    public static final String SYS_SET_SHOW_RADAR_STATE = "Sys_set_show_radar_state";
    public static final String SYS_SHOW_LOGO_SET = "Sys_Show_logo_set";
    public static final String SYS_SHOW_TEMP_KEY_SET = "Sys_Show_Temp_key_set";
    public static final String SYS_SIMPLE_360_SWITCH_SET = "Sys_Simple_360_Switch_Set";
    public static final String SYS_SIYI_NORMAL_KEY = "SiyiNormal";
    public static final String SYS_SIYU_CARTYPE_KEY = "Sys_Siyu_cartype";
    public static final String SYS_SOUND_MANAGER_TYPE = "Sys_SoundManager_Type";
    public static final String SYS_SUOLUODE_SCREEN_TYPE = "Sys_Suoluode_Screen_Type";
    public static final String SYS_SUPER_HIGHT_CAR = "Sys_SuperHICar";
    public static final String SYS_SYS_FORTUNER_YEAR_KEY = "Sys_Fortuner_type";
    public static final String SYS_THIRD_SHOW_KEY = "Sys_third_show_key";
    public static final String SYS_TIMER_FORMAT_KEY = "Sys_Timer_Format_Key";
    public static final String SYS_TITLE_HEIGHT = "Sys_TitleHeight";
    public static final String SYS_TMP_UNIT_SET = "Sys_Tmp_Unit_set";
    public static final String SYS_TUDA_CARTYPE_KEY = "Sys_Tuda_cartype";
    public static final String SYS_TULE_XFY_BACKCAR_STATE = "Sys_Tule_XFY_Backcar_state";
    public static final String SYS_TURUI_LIGHT_KEY = "Sys_TuRui_Light_Key";
    public static final String SYS_TW8836_ENABLE = "SYS_TW8836_ENABLE";
    public static final String SYS_U6_LEFT_RIGHT_SIGH = "SYS_U6_left_Right_Sigh";
    public static final String SYS_U6_SHOW_SPEED = "Sys_U6_Show_Speed";
    public static final String SYS_UI_CATEGORY_KEY = "Sys_UICategory";
    public static final String SYS_UI_NUMBER_KEY = "Sys_UINumber";
    public static final String SYS_UI_STYLE_KEY = "Sys_UIStyleType";
    public static final String SYS_UP_DOWN_SET = "Sys_updownset";
    public static final String SYS_VW_CARTYPE_KEY = "Sys_VW_CarType_key";
    public static final String SYS_WND_IN_TOP = "Sys_Wnd_In_Top";
    public static final String SYS_XFY_AIR_PANE_KEY = "Sys_XFYAirPaneType";
    public static final String SYS_YEMA_CARTYPE_KEY = "Sys_Yema_Car_Type_Key";
    public static final String SYS_YOUTAI_CAR_SET = "Sys_YouTai_Car_Set";
    public static final String Sys_Find_Car_Type_Key = "Sys_Find_Car_Type_Key";
    public static final String Sys_JUGUAL_Car_Type_Key = "Sys_JUGUAL_Car_Type_Key";
    public static final String Sys_Landrover_Car_Type_Key = "Sys_Landrover_Car_Type_Key";
    public static final String Sys_Shenxing_Car_Type_Key = "Sys_Shenxing_Car_Type_Key";
    private static final String TAG = "SysProviderOpt";
    public static final String TPMS_PAIR_LIST = "Tpms_Pairlist";
    public static final String TPMS_SET_MAX_PRE = "Tpms_SetMaxPressure";
    public static final String TPMS_SET_MIN_PRE = "Tpms_SetMinPressure";
    public static final String TPMS_SET_PRE_UNIT = "Tpms_SetPressureUnit";
    public static String dataAndTime_args1 = "dataAndTime_args1";
    public static String dataAndTime_args10 = "dataAndTime_args10";
    public static String dataAndTime_args2 = "dataAndTime_args2";
    public static String dataAndTime_args3 = "dataAndTime_args3";
    public static String dataAndTime_args4 = "dataAndTime_args4";
    public static String dataAndTime_args5 = "dataAndTime_args5";
    public static String dataAndTime_args6 = "dataAndTime_args6";
    public static String dataAndTime_args7 = "dataAndTime_args7";
    public static String dataAndTime_args8 = "dataAndTime_args8";
    public static String dataAndTime_args9 = "dataAndTime_args9";
    private ContentResolver mCntResolver;
    private Context mContext;
    private Uri mUri = Uri.parse(CONTENT_NAME);
    private IEventService mEvtService = null;

    public SysProviderOpt(Context context) {
        this.mContext = context;
        this.mCntResolver = context.getContentResolver();
    }

    private void checkEventService() {
        try {
            this.mEvtService = ((CanApp) this.mContext.getApplicationContext()).getEvtService();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Uri insertRecord(String keyName, String keyValue) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyname", keyName);
        contentValues.put("keyvalue", keyValue);
        try {
            return this.mCntResolver.insert(this.mUri, contentValues);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return null;
        }
    }

    public String getRecordValue(String keyName) {
        String string = "";
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    return iEventService.getSettingString(keyName, "");
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e2.toString());
        }
        return string;
    }

    public int getRecordInteger(String keyName, int defaultValue) {
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    return iEventService.getSettingInt(keyName, defaultValue);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                if (string.length() > 0) {
                    defaultValue = Integer.valueOf(string).intValue();
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e2.toString());
        }
        return defaultValue;
    }

    public long getRecordLong(String keyName, long defaultValue) {
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    return iEventService.getSettingLong(keyName, defaultValue);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                if (string.length() > 0) {
                    defaultValue = Long.valueOf(string).longValue();
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e2.toString());
        }
        return defaultValue;
    }

    public float getRecordFloat(String keyName, float defaultValue) {
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    return iEventService.getSettingFloat(keyName, defaultValue);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                if (string.length() > 0) {
                    defaultValue = Float.valueOf(string).floatValue();
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e2.toString());
        }
        return defaultValue;
    }

    public boolean getRecordBoolean(String keyName, boolean defaultValue) {
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    return iEventService.getSettingBoolean(keyName, defaultValue);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        boolean z = true;
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                if (string.length() > 0) {
                    Log.i(TAG, "getRecordBoolean = " + string);
                    if (Integer.valueOf(string).intValue() != 1) {
                        z = false;
                    }
                    defaultValue = z;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e2.toString());
        }
        return defaultValue;
    }

    public void updateRecord(String keyName, String keyValue) {
        updateRecord(keyName, keyValue, true);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[Catch: Exception -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x004e, blocks: (B:13:0x0031, B:15:0x0037, B:17:0x0041, B:25:0x0053), top: B:37:0x0031 }] */
    public void updateRecord(String keyName, String keyValue, boolean insertIfNotRecord) {
        if (Build.VERSION.SDK_INT >= 25) {
            checkEventService();
            IEventService iEventService = this.mEvtService;
            if (iEventService != null) {
                try {
                    iEventService.putSettingStr(keyName, keyValue);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        String[] strArr = {keyName};
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.mCntResolver.query(this.mUri, new String[]{"keyvalue"}, "keyname=?", strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("keyvalue", keyValue);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        } else {
                            cursor = cursorQuery;
                        }
                        this.mCntResolver.update(this.mUri, contentValues, "keyname=?", strArr);
                    } else {
                        if (insertIfNotRecord) {
                            insertRecord(keyName, keyValue);
                        }
                        cursor = cursorQuery;
                    }
                } catch (Exception e2) {
                    e = e2;
                    cursor = cursorQuery;
                }
            } else {
                if (insertIfNotRecord) {
                    insertRecord(keyName, keyValue);
                }
                cursor = cursorQuery;
            }
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        } catch (Exception e3) {
            e = e3;
        }
        if (cursor != null) {
            cursor.close();
        }
        Log.e(TAG, e.toString());
    }

    public void setRecordDefaultValue(String keyName, String keyValue) {
        if (checkRecordExist(keyName)) {
            return;
        }
        insertRecord(keyName, keyValue);
    }

    public boolean checkRecordExist(String keyName) {
        boolean z = false;
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, new String[]{"keyvalue"}, "keyname=?", strArr, null);
            boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
            if (cursorQuery == null) {
                return z2;
            }
            try {
                cursorQuery.close();
                return z2;
            } catch (Exception e) {
                e = e;
                z = z2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                Log.e(TAG, e.toString());
                return z;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
