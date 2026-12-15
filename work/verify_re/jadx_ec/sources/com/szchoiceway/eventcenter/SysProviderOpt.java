package com.szchoiceway.eventcenter;

import android.app.AlarmManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.android.internal.app.LocalePicker;
import com.szchoiceway.eventcenter.utils.CopyUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class SysProviderOpt {
    public static final String ACC_OFF_DELAY = "ACC_OFF_DELAY";
    public static final String ADO_FullscreenMode_KEY = "Ado_FullscreenMode";
    public static final String ADO_LastLoopMode_KEY = "Ado_LastLoopMode";
    public static final String ADO_LastLrcMode_KEY = "Ado_LastLrcMode";
    public static final String ADO_LastPlayFilePath_KEY = "Ado_LastPlayFilePath";
    public static final String ADO_LastPlayFilePos_KEY = "Ado_LastPlayFilePos";
    public static final String ADO_LastPlayFileSize_KEY = "Ado_LastPlayFileSize";
    public static final String ADO_StorageType_KEY = "Ado_StorageType";
    public static final String BT_AutoAnswer_KEY = "BT_AutoAnswer";
    private static final String BUILD_PATH = "/metadata/third/build.prop";
    public static final String CAN_BUICK_VER = "Can_BuickVer";
    public static final String CAN_DST_SET_KEY = "Sys_dst_Set";
    public static final String CAN_FORD_LEFTRIGHT_KEY = "Can_FordLeftRightEnable";
    public static final String CAN_FORD_UPDOWN_KEY = "Can_FordUpDownEnable";
    public static final String CAN_FORD_WHEEL_KEEP_DOWN = "Can_FordWheelKeepDown";
    public static final String CAN_GOLF7_ENABLE = "Can_Golf7Enable";
    public static final String CAN_XFY_AIR_BOX_VER = "Can_XFYAirBoxVer";
    public static final String CONFIG_DATA_LOACAL_PATH = "/data/local/config";
    public static final String CONFIG_PATH = "/mnt/privdata1/zxwConfig";
    private static final String CONTENT_NAME = "content://com.szchoiceway.eventcenter.SysVarProvider/SysVar";
    public static final String KEY_RADIO_ZONE_SETTINGS = "COM.SZCHOICEWAY_RADIO_ZONE_SETTINGS";
    public static final String MONDEO_CAR_PHONE_CALL_STATE = "EventUtils.MONDEO_CAR_PHONE_CALL_STATE";
    public static final String OUTPUT_VIDEO_FORMAT = "OUTPUT_VIDEO_FORMAT";
    public static final String RDO_FullscreenMode_KEY = "Rdo_FullscreenMode";
    public static final String RDO_MyFavorite0_KEY = "Rdo_MyFavorite0";
    public static final String RDO_MyFavorite1_KEY = "Rdo_MyFavorite1";
    public static final String RDO_MyFavorite2_KEY = "Rdo_MyFavorite2";
    public static final String RDO_MyFavorite3_KEY = "Rdo_MyFavorite3";
    public static final String RDO_MyFavorite4_KEY = "Rdo_MyFavorite4";
    public static final String RDO_MyFavorite5_KEY = "Rdo_MyFavorite5";
    public static final String RELOAD_BACKCAR_IMAGE = "RELOAD_BACKCAR_IMAGE";
    public static final String RESET_WHEN_BREAK_DOWN = "RESET_WHEN_BREAK_DOWN";
    public static final String SET_360CAMERA_RESOLUTION_KEY = "Sys_360Camera_Resolution_Key";
    public static final String SET_ANDROID_AUTO_ENABLE = "SET_ANDROID_AUTO_ENABLE";
    public static final String SET_AUTO_RUN_CARPLAY = "SET_AUTO_RUN_CARPLAY";
    public static final String SET_AUTO_RUN_GPS_KEY = "Set_AutoRunGPS";
    public static final String SET_AUTO_SPLIT_SCREEN_IN_NAVI = "Set_Auto_Split_Screen_in_Navi";
    public static final String SET_AutoStartClassName_KEY = "SET_AutoStartClassName_KEY";
    public static final String SET_AutoStartClassName_KEY1 = "SET_AutoStartClassName_KEY1";
    public static final String SET_AutoStartClassName_KEY2 = "SET_AutoStartClassName_KEY2";
    public static final String SET_AutoStartClassName_KEY3 = "SET_AutoStartClassName_KEY3";
    public static final String SET_AutoStartClassName_KEY4 = "SET_AutoStartClassName_KEY4";
    public static final String SET_AutoStartPackageName_KEY = "SET_AutoStartPackageName_KEY";
    public static final String SET_AutoStartPackageName_KEY1 = "SET_AutoStartPackageName_KEY1";
    public static final String SET_AutoStartPackageName_KEY2 = "SET_AutoStartPackageName_KEY2";
    public static final String SET_AutoStartPackageName_KEY3 = "SET_AutoStartPackageName_KEY3";
    public static final String SET_AutoStartPackageName_KEY4 = "SET_AutoStartPackageName_KEY4";
    public static final String SET_BACK_LIGHT_FINE_HI_KEY = "Set_Back_Light_fine_Hi_Key";
    public static final String SET_BACK_LIGHT_FINE_LOW_KEY = "Set_Back_Light_fine_Low_Key";
    public static final String SET_BACK_LIGHT_PWM_FREQ_KEY = "Set_Back_Light_PWM_Freq_Key";
    public static final String SET_BACK_TRACK_KEY = "Set_BackTrack";
    public static final String SET_BAL_FA_KEY = "Set_BalanaceFA";
    public static final String SET_BAL_LR_KEY = "Set_BalanaceLR";
    public static final String SET_BASS_FREQ_KEY = "Set_Bass_Freq";
    public static final String SET_BASS_KEY = "Set_Bass_Val";
    public static final String SET_BRAKE_DETECT_KEY = "Set_BrakeDetection";
    public static final String SET_BREAK_DETECTED_KEY = "Set_BreakDetected";
    public static final String SET_BRIGHTNESS_KEY = "Set_Brightness_Key";
    public static final String SET_CARPLAY_WIRED_ENABLE = "SET_CARPLAY_WIRED_ENABLE";
    public static final String SET_CONTRAST_KEY = "Set_Contrast_Key";
    public static final String SET_CUSTOMER_TRACK_LINE_PARMETER_Set = "SET_Customer_track_line_parmeter_Set";
    public static final String SET_CarAmplifier_HostDefaultVolume_KEY = "Set_CarAmplifier_HostDefaultVolume";
    public static final String SET_CustomizedAppLabelName_KEY = "SET_CustomizedAppLabelName_KEY";
    public static final String SET_CustomizedClassName_KEY = "SET_CustomizedClassName_KEY";
    public static final String SET_CustomizedClassName_KEY1 = "SET_CustomizedClassName_KEY1";
    public static final String SET_CustomizedClassName_KEY2 = "SET_CustomizedClassName_KEY2";
    public static final String SET_CustomizedClassName_KEY3 = "SET_CustomizedClassName_KEY3";
    public static final String SET_CustomizedClassName_KEY4 = "SET_CustomizedClassName_KEY4";
    public static final String SET_CustomizedClassName_KEY5 = "SET_CustomizedClassName_KEY5";
    public static final String SET_CustomizedClassName_KEY6 = "SET_CustomizedClassName_KEY6";
    public static final String SET_CustomizedMusicplayerClass_KEY = "Set_CustomizedMusicPlayerClass_Key";
    public static final String SET_CustomizedMusicplayerPackage_KEY = "Set_CustomizedMusicPlayerPackage_Key";
    public static final String SET_CustomizedPackageName_KEY = "SET_CustomizedPackageName_KEY";
    public static final String SET_CustomizedPackageName_KEY1 = "SET_CustomizedPackageName_KEY1";
    public static final String SET_CustomizedPackageName_KEY2 = "SET_CustomizedPackageName_KEY2";
    public static final String SET_CustomizedPackageName_KEY3 = "SET_CustomizedPackageName_KEY3";
    public static final String SET_CustomizedPackageName_KEY4 = "SET_CustomizedPackageName_KEY4";
    public static final String SET_CustomizedPackageName_KEY5 = "SET_CustomizedPackageName_KEY5";
    public static final String SET_CustomizedPackageName_KEY6 = "SET_CustomizedPackageName_KEY6";
    public static final String SET_CustomizedRadioPackage_KEY = "Set_CustomizedRadioPlayerPackage_Key";
    public static final String SET_CustomizedRadioplayerClass_KEY = "Set_CustomizedRadioPlayerClass_Key";
    public static final String SET_CustomizedVideoplayerClass_KEY = "Set_CustomizedVideoPlayerClass_Key";
    public static final String SET_CustomizedVideoplayerPackage_KEY = "Set_CustomizedVideoPlayerPackage_Key";
    public static final String SET_CustomizedVoiceClass_KEY = "Set_CustomizedVoiceClass_Key";
    public static final String SET_CustomizedVoiceLabelName_KEY = "Set_CustomizedVoiceLabel_Key";
    public static final String SET_CustomizedVoicePackage_KEY = "Set_CustomizedVoicePackage_Key";
    public static final String SET_Customized_Color_Set = "SET_Customized_Color_Set";
    public static final String SET_DAY_LIGHT_KEY = "Set_Day_Light";
    public static final String SET_DISABLE_MULTI_X_KNOB_DOWN_KEY = "Set_Disable_Multi_X_Knob_Down_Key";
    public static final String SET_DOOR_TIP_KEY = "Set_DoorTip";
    public static final String SET_DVR_PROTOCOL_KEY = "Set_DVRProtocol";
    public static final String SET_EQMODE_KEY = "Set_Eq_Mode";
    public static final String SET_FRONT_CAMERA_TIME_KEY = "Sys_Front_Camera_Time_Key";
    public static final String SET_FRONT_SIGN_DETECT_KEY = "Set_FrontSignDetect";
    public static final String SET_LANGUAGE_KEY = "Set_Language_Select";
    public static final String SET_LOCAL_NAV_KEY = "Set_LocalNavi";
    public static final String SET_LOUDNESS_KEY = "Set_Loudness";
    public static final String SET_MAIN_VOL_CAN = "Set_Main_Vol_CAN";
    public static final String SET_MCU_AVDD_KEY = "Set_Mcu_Avdd_Key";
    public static final String SET_MCU_ENCODE1_FUNCTION_KEY = "Set_Mcu_Encode1_Function_Key";
    public static final String SET_MCU_ENCODE2_FUNCTION_KEY = "Set_Mcu_Encode2_Function_Key";
    public static final String SET_MCU_VCOM_KEY = "Set_Mcu_Vcom_Key";
    public static final String SET_MIDDLE_FREQ_KEY = "Set_Middle_Freq";
    public static final String SET_MIDDLE_KEY = "Set_Middle_Val";
    public static final String SET_MUTE_ON_CAN = "Set_MuteOn_CAN";
    public static final String SET_NIGHT_LIGHT_KEY = "Set_Night_Light";
    public static final String SET_NavClassName_KEY = "Set_NavClassName";
    public static final String SET_NavPackageName_KEY = "Set_NavPackageName";
    public static final String SET_NavSoundVolume_KEY = "Set_NavSoundVolume";
    public static final String SET_PWR_ACTION_KEY = "Set_PowerKeyAction";
    public static final String SET_RIGHT_SIGN_DETECT_KEY = "Set_RightSignDetect";
    public static final String SET_SHOW_CAR_SPEED_KEY = "Set_ShowCarSpeed";
    public static final String SET_SHOW_FRONT_BUTTON_KEY = "Set_Show_front_button";
    public static final String SET_SND_FREQ0_KEY = "Set_Snd_Freq0_Key";
    public static final String SET_SND_FREQ10_KEY = "Set_Snd_Freq10_Key";
    public static final String SET_SND_FREQ11_KEY = "Set_Snd_Freq11_Key";
    public static final String SET_SND_FREQ12_KEY = "Set_Snd_Freq12_Key";
    public static final String SET_SND_FREQ13_KEY = "Set_Snd_Freq13_Key";
    public static final String SET_SND_FREQ14_KEY = "Set_Snd_Freq14_Key";
    public static final String SET_SND_FREQ15_KEY = "Set_Snd_Freq15_Key";
    public static final String SET_SND_FREQ16_KEY = "Set_Snd_Freq16_Key";
    public static final String SET_SND_FREQ17_KEY = "Set_Snd_Freq17_Key";
    public static final String SET_SND_FREQ18_KEY = "Set_Snd_Freq18_Key";
    public static final String SET_SND_FREQ19_KEY = "Set_Snd_Freq19_Key";
    public static final String SET_SND_FREQ1_KEY = "Set_Snd_Freq1_Key";
    public static final String SET_SND_FREQ20_KEY = "Set_Snd_Freq20_Key";
    public static final String SET_SND_FREQ21_KEY = "Set_Snd_Freq21_Key";
    public static final String SET_SND_FREQ22_KEY = "Set_Snd_Freq22_Key";
    public static final String SET_SND_FREQ23_KEY = "Set_Snd_Freq23_Key";
    public static final String SET_SND_FREQ24_KEY = "Set_Snd_Freq24_Key";
    public static final String SET_SND_FREQ25_KEY = "Set_Snd_Freq25_Key";
    public static final String SET_SND_FREQ26_KEY = "Set_Snd_Freq26_Key";
    public static final String SET_SND_FREQ27_KEY = "Set_Snd_Freq27_Key";
    public static final String SET_SND_FREQ28_KEY = "Set_Snd_Freq28_Key";
    public static final String SET_SND_FREQ29_KEY = "Set_Snd_Freq29_Key";
    public static final String SET_SND_FREQ2_KEY = "Set_Snd_Freq2_Key";
    public static final String SET_SND_FREQ30_KEY = "Set_Snd_Freq30_Key";
    public static final String SET_SND_FREQ31_KEY = "Set_Snd_Freq31_Key";
    public static final String SET_SND_FREQ3_KEY = "Set_Snd_Freq3_Key";
    public static final String SET_SND_FREQ4_KEY = "Set_Snd_Freq4_Key";
    public static final String SET_SND_FREQ5_KEY = "Set_Snd_Freq5_Key";
    public static final String SET_SND_FREQ6_KEY = "Set_Snd_Freq6_Key";
    public static final String SET_SND_FREQ7_KEY = "Set_Snd_Freq7_Key";
    public static final String SET_SND_FREQ8_KEY = "Set_Snd_Freq8_Key";
    public static final String SET_SND_FREQ9_KEY = "Set_Snd_Freq9_Key";
    public static final String SET_SND_FREQ_KEY = "Set_Snd_Freq_Key";
    public static final String SET_SUBWOOFER_KEY = "Set_Subwoofer";
    public static final String SET_TOUCH_BEEP_KEY = "Set_TouchBeep";
    public static final String SET_TRACK_LINE_Angle_Set = "SET_track_line_angle_Set";
    public static final String SET_TRACK_LINE_CalculateOffset_Set = "SET_track_line_CalculateOffset_Set";
    public static final String SET_TRACK_LINE_CanvasRotation_Set = "SET_track_line_CanvasRotation_Set";
    public static final String SET_TRACK_LINE_DrawOffset_Set = "SET_track_line_DrawOffset_Set";
    public static final String SET_TRACK_LINE_RedLineAdjustment_Set = "SET_track_line_RedLineAdjustment_Set";
    public static final String SET_TRACK_LINE_TranslationOffset_Set = "SET_track_line_TranslationOffset_Set";
    public static final String SET_TREBLE_FREQ_KEY = "Set_Treble_Freq";
    public static final String SET_TREBLE_KEY = "Set_Treble_Val";
    public static final String SET_TV_PROTOCOL_KEY = "Set_TVProtocol";
    public static final String SET_USER_BASS_KEY = "Set_User_Bass";
    public static final String SET_USER_MIDDLE_KEY = "Set_User_Middle";
    public static final String SET_USER_SND_EQMODE_KEY = "SET_USER_SND_EQMODE_Key";
    public static final String SET_USER_SND_FREQ_KEY = "Set_User_Snd_Freq_Key";
    public static final String SET_USER_TREBLE_KEY = "Set_User_Treble";
    public static final String SYS_360_SET = "Sys_360_Set";
    public static final String SYS_360_TYPE_KEY_SET = "Sys_360_type_key_set";
    public static final String SYS_3D_DATA_RE_X = "Sys_3D_Data_Re_X";
    public static final String SYS_3D_DATA_RE_Y = "Sys_3D_Data_Re_Y";
    public static final String SYS_3D_DATA_RE_Z = "Sys_3D_Data_Re_Z";
    public static final String SYS_6806_8836_SCREEN_SET = "Sys_6806_8836_Screen_Key";
    public static final String SYS_8825_UI_NUM_KEY = "Sys_8825UINumber";
    public static final String SYS_ACC_DELAY = "Sys_Acc_Delay";
    public static final String SYS_ADD_SUB_SET = "Sys_addsubset";
    public static final String SYS_ADJUST_CAR_VOL_KEY = "Sys_Adjust_Car_Vol_Key";
    public static final String SYS_AIR_CONDITIONING_BAUD_RATE = "Sys_Air_conditioning_baud_rate";
    public static final String SYS_AIR_PANNEL_TYPE_KEY = "Sys_Air_Pannel_type";
    public static final String SYS_AIR_SEAT_COLD_KEY = "Sys_air_seat_cold_key";
    public static final String SYS_AIR_SEAT_HOT_KEY = "Sys_air_seat_hot_key";
    public static final String SYS_AIR_WHEEL_HOT_KEY = "Sys_air_wheel_hot_key";
    public static final String SYS_APP_DEBUG_VERSION = "Sys_App_Debug_Version";
    public static final String SYS_APP_VERSION = "Sys_AppVersion";
    public static final String SYS_ASTL_UI_SETTING = "Sys_Astl_ui_Setting";
    public static final String SYS_AUDIO_FADER = "SYS_AUDIO_FADER";
    public static final String SYS_AUDIO_FADER_GEAR = "SYS_AUDIO_FADER_GEAR";
    public static final String SYS_AUTO_ANTENNA_SET = "Sys_Auto_Antenna_Set";
    public static final String SYS_AUX_VOLUME_GAIN = "Sys_Aux_Volume_Gain";
    public static final String SYS_AdVANCE_PASSWORD_SETTINGS = "Sys_Advance_Password_Settings";
    public static final String SYS_BACKCAR_6752_VIDEO_TYPE = "Sys_6752_Backcar_Video_Type";
    public static final String SYS_BACKCAR_ANGLE = "SYS_BACKCAR_ANGLE";
    public static final String SYS_BACKCAR_CAMERA_MIRRORING = "Sys_Backcar_Camera_Mirroring";
    public static final String SYS_BACKCAR_DISPLAY_RADAR_KEY = "Sys_BackCar_Display_Radar_Key";
    public static final String SYS_BACKCAR_SPEED_THRESHOLD = "Sys_Backcar_speed_threshold";
    public static final String SYS_BACKCAR_TYPE = "SYS_BACKCAR_TYPE";
    public static final String SYS_BACKCAR_TYPE_KEY_SET = "Sys_Backcar_type_key_set";
    public static final String SYS_BACKCAR_VIDEO_TYPE = "Sys_backcar_Video_Type";
    public static final String SYS_BACKCAR_WINDOW_TYPE = "Sys_Backcar_Window_Type";
    public static final String SYS_BACK_CAM_TYPE = "Sys_BackCamType";
    public static final String SYS_BAR_AIR_SHOW_SET = "Sys_BarAirShow_Set";
    public static final String SYS_BIT_DEPTH_KEY = "Sys_ScreenBitDepth";
    public static final String SYS_BOOT_ANIMATION = "Sys_BootAnimation";
    public static final String SYS_BRIGHT_SET = "Sys_bright_set";
    public static final String SYS_BT_LAUNCH_SOUND_KEY = "Sys_BT_Launch_Sound_Key";
    public static final String SYS_BT_MUSIC_VOLUME_GAIN = "Sys_BT_Music_Volume_Gain";
    public static final String SYS_BT_STATE = "Sys_BTState";
    public static final String SYS_BT_TYPE_KEY = "Sys_BTDeviceType";
    public static final String SYS_BT_VOLUME_GAIN = "Sys_BT_Volume_Gain";
    public static final String SYS_CAMRY_AIR_SUPPLIER_KEY = "Sys_camry_air_Supplier_id";
    public static final String SYS_CAMRY_HBRID_CAR_KEY = "Sys_Camry_Hbrid_car";
    public static final String SYS_CAM_CHANNEL_KEY = "Sys_CameraChannel";
    public static final String SYS_CAN_BAUD_RATE = "Sys_Can_baud_rate";
    public static final String SYS_CAN_UPDATE_KEY = "Sys_Can_Update";
    public static final String SYS_CARAUTO_RADIO_RUNNING = "Sys_Carauti_Radio_Running";
    public static final String SYS_CARCOOL_SCREEN_INCH = "Sys_CarCoolScreenInch";
    public static final String SYS_CARCOOL_TDCVS_SIGLE = "SYS_CARCOOL_TDCVS_SIGLE";
    public static final String SYS_CARINFOR_ID = "Sys_CarInfor_ID";
    public static final String SYS_CAR_360_START_METHODS = "Sys_Car_360_Start_Methods";
    public static final String SYS_CAR_CONTROL_SIGNAL_KEY = "Sys_Original_Car_Control_signal_key";
    public static final String SYS_CAR_SPEED_UNIT = "Sys_Car_Speed_Unit";
    public static final String SYS_CAR_TYPE_KEY = "Sys_CarType";
    public static final String SYS_CAR_USB_VOLUME_GAIN = "Sys_Car_USB_Volume_Gain";
    public static final String SYS_CAR_WARN_ON_SET = "Sys_Car_Warn_On_set";
    public static final String SYS_CLIMATE_TIME_OUT_KEY = "Sys_Climate_Time_Out_key";
    public static final String SYS_COMPASS_VIEW_ENABLE = "SYS_COMPASS_VIEW_ENABLE";
    public static final String SYS_CONTRAST_SET = "Sys_Light_contrast_set";
    public static final String SYS_CS75_NOTIFY_REMAIN = "Sys_cs75_Notify_remain";
    public static final String SYS_CS75_TRACK_MODE = "Sys_cs75_track_mode";
    public static final String SYS_CUR_BREAK_STATE_KEY = "Sys_CurBreakSate";
    public static final String SYS_CUSTOMER_NAME_KEY = "Sys_Customer_Name_Key";
    public static final String SYS_CUSTOMER_STATUSBAR_KEY = "Sys_customer_statusbar";
    public static final String SYS_CUSTOMER_SYSTEMUI_PANEL_KEY = "Sys_customer_systemui_panel_bar";
    public static final String SYS_CUSTOMER_TYPE_KEY = "Sys_CustomerType";
    public static final String SYS_DAY_NIGHT_MODE = "Sys_Day_Night_Mode";
    public static final String SYS_DISC_SET = "Sys_Disc_Key";
    public static final String SYS_DISPLAY_AREA_HEIGHT_KEY = "Sys_Display_Area_Height_Key";
    public static final String SYS_DISPLAY_AREA_WIDTH_KEY = "Sys_Display_Area_Width_Key";
    public static final String SYS_DISPLAY_SCREEN_SIZE_KEY = "Sys_Display_Screen_Size_Key";
    public static final String SYS_DSP_CHIP_IC_SND_SET_KEY = "Sys_DSP_CHIP_IC_Snd_Set_Key";
    public static final String SYS_DSP_IC_SND_SET = "Sys_DSP_IC_Snd_Set";
    public static final String SYS_DSP_SND_SET = "Sys_DSP_Snd_Set";
    public static final String SYS_DVD_VOLUME_GAIN = "Sys_Dvd_Volume_Gain";
    public static final String SYS_ECHO_ELIMINATION_KEY = "Sys_echo_elmination";
    public static final String SYS_ECHO_ELIMINATION_PARAMETER_KEY = "Sys_echo_elmination_parameter";
    public static final String SYS_EDP_DRIVE_STRENGTH_KEY = "Sys_EDP_DriveStrength_Key";
    public static final String SYS_ENCODER_AIR_FUNCTION = "Sys_Encoder_Air_Function";
    public static final String SYS_ENCODER_SWAPPING_KEY = "Sys_Encoder_Swapping_Key";
    public static final String SYS_ENCODER_SWITCH = "Sys_Encoder_Switch";
    public static final String SYS_F150_AMP_KEY = "Sys_f150_amp";
    public static final String SYS_FAN_KEY = "Sys_Fan_Key";
    public static final String SYS_FLASH_SIZE_GIGA_KEY = "Sys_Flash_Size_Giga_Key";
    public static final String SYS_FORCE_IGO_MIX = "Sys_Force_Igo_Mix";
    public static final String SYS_FULLMODE_ENABLE = "Sys_FullModeEnable";
    public static final String SYS_GESTURES_ENABLED_KEY = "SYS_GESTURES_ENABLED_KEY";
    public static final String SYS_GESTURES_TUTORIAL_ENABLED_KEY = "SYS_GESTURES_TUTORIAL_ENABLED_KEY";
    public static final String SYS_GOOGLE_APP_KEY = "Sys_GoogleAppKey";
    public static final String SYS_GYROSCOPE_SETTINGS = "Sys_Gyro_Scope_Settings";
    public static final String SYS_GYRO_DERECTION_SETTINGS = "Sys_Gyro_Derection_Settings";
    public static final String SYS_GYRO_ENABLE = "SYS_GYRO_ENABLE";
    public static final String SYS_GYRO_SPACE_SETTINGS = "Sys_Gyro_Space_Settings";
    public static final String SYS_GYRO_SPIN_SETTINGS = "Sys_Gyro_Spin_Settings";
    public static final String SYS_HAMAN_SETTING = "Sys_Haman_Setting";
    public static final String SYS_HDMI_DETECTION = "Sys_Hdmi_Detection";
    public static final String SYS_HDMI_INPUT_ENABLE = "SYS_HDMI_Input_Enable";
    public static final String SYS_HDMI_OUT_ASSISTANT = "SYS_HDMI_Out_Assistant";
    public static final String SYS_HDMI_OUT_FULL_SCREEN_KEY = "sys_hdmi_out_full_screen";
    public static final String SYS_HDMI_RESOLUTION_INFO = "SYS_HDMI_Resolution_Info";
    public static final String SYS_HOME_PAGE_DISPLAY = "Sys_Home_Page_Display";
    public static final String SYS_HOME_SCREEN_ROTATION_KEY = "Sys_Home_Screen_Rotation_Key";
    public static final String SYS_HUAWEI_HICAR_KEY = "sys_huawei_hi_car";
    public static final String SYS_HUE_SET = "Sys_hue_set";
    public static final String SYS_IGO_MIXING_VOLUME = "Sys_Igo_Mixing_Volume";
    public static final String SYS_INIT_SUCCEEDED_SET = "Sys_Init_Susseeded_Set";
    public static final String SYS_INPUT_METHOD = "Sys_Input_Method";
    public static final String SYS_IS_BOOT_LOGO_LOADED = "SYS_IS_BOOT_LOGO_LOADED";
    public static final String SYS_KEEP_THE_ORIGINAL_CAR = "Sys_keep_the_original_car";
    public static final String SYS_LAMP_STATUS = "Sys_LAMP_STAUS_CHECK";
    public static final String SYS_LANDSCAPE_KEY = "Sys_Landscape";
    public static final String SYS_LAST_MODE_KEY = "Sys_Last_Mode";
    public static final String SYS_LAUNCHER_APP_HIDE_KEY = "SYS_LAUNCHER_APP_HIDE_KEY";
    public static final String SYS_LIGHT_LEVEL_SET = "Sys_Light_Level_set";
    public static final String SYS_LOCAL_NAV_TYPE = "Sys_LocalNavType";
    public static final String SYS_LOGO_TYPE_KEY = "Sys_LogoType";
    public static final String SYS_LT9211_ORIGINAL_CAR_CAMERA_KEY = "Sys_LT9211_Original_Car_Camera_Key";
    public static final String SYS_LVDS_360_ENABLE = "SYS_LVDS_360_ENABLE";
    public static final String SYS_MCU_COM_BAUDRATE_KEY = "Sys_MCUComBaudRate";
    public static final String SYS_MCU_SET_KEY = "Sys_McuSet";
    public static final String SYS_MCU_SOFT_BACK_CAR_SET = "Sys_Mcu_soft_back_car_Set";
    public static final String SYS_MCU_SOFT_LIGHT_CONTROL_SET = "Sys_Mcu_soft_light_control_Set";
    public static final String SYS_MCU_VERSION = "Sys_McuVersion";
    public static final String SYS_MIC_GAIN_PARAM = "Sys_Mic_Gain_Param";
    public static final String SYS_MIX_GPS_VOICE = "Sys_Mix_Gps_Voice";
    public static final String SYS_MOVIE_VOLUME_GAIN = "Sys_Movie_Volume_Gain";
    public static final String SYS_MSATURATION_SET = "Sys_msaturation_set";
    public static final String SYS_MULTICOLOR_KEY_LIGHT = "sys_multicolor_key_light";
    public static final String SYS_MULTIPLE_CAMERAS_KEY = "Sys_Multpile_Cameras_Key";
    public static final String SYS_MULTI_SCREEN_SYNCHRONIZED_DISPLAY_KEY = "Sys_Multi_Screen_Synchronized_Display_Key";
    public static final String SYS_MUSIC_VOLUME_GAIN = "Sys_Music_Volume_Gain";
    public static final String SYS_Mainboard860Enable_KEY = "Sys_Mainboard860Enable";
    public static final String SYS_NARBAR_CAR_SELECTE_KEY = "SYS_NARBAR_CAR_SELECTE_KEY";
    public static final String SYS_NDEBUG_SWITCH_KEY = "Sys_NDebug_Switch_Key";
    public static final String SYS_NEWENERGY_PARAM_KEY = "Sys_NewEnergy_Param_Key";
    public static final String SYS_NISSAN_CARTYPE_KEY = "Sys_Nissan_CarType_Key";
    public static final String SYS_NOCONSOLEUART_SWITCH_KEY = "Sys_NoConsoleUart_Switch_Key";
    public static final String SYS_OFF_ACC_SAVE_VOLUME = "Sys_Off_ACC_save_volume";
    public static final String SYS_ORIGINAL_360_ENABLE = "SYS_ORIGINAL_360_ENABLE";
    public static final String SYS_ORIGINAL_CAR_AUX = "Sys_Original_Car_aux";
    public static final String SYS_ORIGINAL_WITH_AMP = "SYS_ORIGINAL_WITH_AMP";
    public static final String SYS_OTHER_VOLUME_GAIN = "Sys_Other_Volume_Gain";
    public static final String SYS_PANE_TYPE_KEY = "Sys_PaneType";
    public static final String SYS_PLUG_HOT_SEAT_SET = "Sys_Plug_hot_set_Set";
    public static final String SYS_PLUG_IN_RADAR_SET = "Sys_Plugin_radar_Set";
    public static final String SYS_POWER_KEY_SET = "Sys_Power_key_set";
    public static final String SYS_POWER_LIFTGATE_KEY = "Sys_Power_liftgate";
    public static final String SYS_POWER_OFF_DELAY = "Sys_Power_Off_Delay";
    public static final String SYS_RADAR_TONE_KEY = "Sys_RadarToneEnable";
    public static final String SYS_RADAR_TONE_TYPE = "Sys_RadarToneType";
    public static final String SYS_RADAR_TYPE_KEY = "Sys_RadarTypeEnable";
    public static final String SYS_RADIO_CRYSTLE_TYPE = "SYS_RADIO_CRYSTLE_TYPE";
    public static final String SYS_RADIO_VOLUME_GAIN = "Sys_Radio_Volume_Gain";
    public static final String SYS_RADIO_ZONE_SET_SWITCH_KEY = "Sys_Radio_Zone_Set_Key";
    public static final String SYS_RAM_SIZE_GIGA_KEY = "Sys_Ram_Size_Giga_Key";
    public static final String SYS_RBELT_SHOW_SET = "Sys_RbeltShow_Set";
    public static final String SYS_RCRL_VALUE_KEY = "Sys_RcRl_Value_Key";
    public static final String SYS_RDS_ONOFF_KEY = "SYS_RDS_OnOff";
    public static final String SYS_REAR_AIR = "Sys_rear_air";
    public static final String SYS_REAR_DOOR_TIP_SET = "Sys_Rear_Door_Tip_Set";
    public static final String SYS_RESERVE_ORIGINAL_AC_CONTROLLER = "SYS_RESERVE_ORIGINAL_AC_CONTROLLER";
    public static final String SYS_RESTORE_BACKGROUD_KEY = "Sys_RestoreBackgroud";
    public static final String SYS_REVERSE_CONSTANT_POWER_SUPPLY_KEY = "Reverse_Constant_Power_Supply_Key";
    public static final String SYS_REVERSE_DELAY_ENABLE = "Sys_ReverseDelayEnable";
    public static final String SYS_REVERSE_SIGNAL_WEAKEN = "Sys_ReverseSignalWeaken";
    public static final String SYS_REVERSING_SOUND_ATTENUATION = "Sys_Reversing_Attenuation";
    public static final String SYS_RIGHT_REAR_SET = "Sys_Right_Rear_Key";
    public static final String SYS_RSDS_LVDS_SET = "Sys_Rsds_Lvds_Key";
    public static final String SYS_R_SETTING = "Sys_R_Setting";
    public static final String SYS_SCREENORIGIN_KEY = "Sys_ScreenOrigin";
    public static final String SYS_SCREEN_CHIP_KEY = "Sys_Screen_Chip";
    public static final String SYS_SCREEN_CHIP_NAME_KEY = "Sys_Screen_Chip_NAME_KEY";
    public static final String SYS_SCREEN_Color_SET = "Sys_Screen_Color_set";
    public static final String SYS_SCREEN_DENSITY_KEY = "Sys_Screen_Density";
    public static final String SYS_SCREEN_FRAME_RATE = "Sys_Screen_Frame_Rate";
    public static final String SYS_SCREEN_HEIGHT_KEY = "Sys_Screen_Height";
    public static final String SYS_SCREEN_OFF_WHEN_ACC_CHANGE = "Sys_Screen_Off_When_Acc_Change";
    public static final String SYS_SCREEN_PANELTYPE_KEY = "Sys_Screen_PanelType";
    public static final String SYS_SCREEN_PANELTYPE_NAME_KEY = "Sys_Screen_PanelType_NAME_KEY";
    public static final String SYS_SCREEN_PARAM_KEY = "SYS_SCREEN_PARAM_KEY";
    public static final String SYS_SCREEN_SHOW_TYPE = "Sys_ScreenShowType";
    public static final String SYS_SCREEN_WIDTH_KEY = "Sys_Screen_Width";
    public static final String SYS_SECOND_SCREEN_TOUCH_DISABLE_KEY = "Sys_Second_Screen_Touch_Disable_Key";
    public static final String SYS_SET_SHOW_DOOR_STATE = "Sys_set_show_door_state";
    public static final String SYS_SHENGPAI_COLOR_TYPE = "Sys_Shengpai_Color_Type";
    public static final String SYS_SHOW_APP = "Sys_show_app";
    public static final String SYS_SHOW_BOOT_LOGO_KEY = "Sys_show_bootlogo";
    public static final String SYS_SHOW_CARPLAY_ICON = "Sys_Show_carplay_Icon";
    public static final String SYS_SHOW_CAR_INFOR = "Sys_ShowCarInfor";
    public static final String SYS_SHOW_DEMOMODE = "Sys_Show_DemoMode";
    public static final String SYS_SHOW_DVR_ICON = "Sys_Show_Dvr_Icon";
    public static final String SYS_SHOW_MAIN_PAGE_LOGO = "Sys_Show_Main_Page_Logo";
    public static final String SYS_SHOW_PHONE_LINK_ICON = "Sys_Show_Phonelink_Icon";
    public static final String SYS_SHOW_TEMP_KEY_SET = "Sys_Show_Temp_key_set";
    public static final String SYS_SHOW_TOOL_NAVI_BAR_WND = "SYS_SHOW_TOOL_NAVI_BAR_WND";
    public static final String SYS_SIMPLE_360_SWITCH_SET = "Sys_Simple_360_Switch_Set";
    public static final String SYS_SLEEP_SWITCH = "Sys_Sleep_Switch";
    public static final String SYS_SLEEP_TIME = "SYS_SLEEP_TIME";
    public static final String SYS_SOUND_MANAGER_TYPE = "Sys_SoundManager_Type";
    public static final String SYS_SOUND_WHEN_REVERSING = "Sys_Sound_when_reversing";
    public static final String SYS_SPEAKER_TYPE_SET = "Sys_Speaker_Type_set";
    public static final String SYS_STARTSTOP_STATE = "SYS_STARTSTOP_STATE_CARCOOL";
    public static final String SYS_STATUSBAR_ICON_CONFIG = "Sys_Statusbar_Icon_Config";
    public static final String SYS_STATUSBAR_ICON_CONFIG_KEY = "Sys_Statusbar_Icon_Config_Key";
    public static final String SYS_SUOLUODE_BACKGROUND = "Sys_Suoluode_Background";
    public static final String SYS_SUOLUODE_SCREEN_PARAMETER = "Sys_Suoluode_Screen_Parameter";
    public static final String SYS_SUOLUODE_SCREEN_TYPE = "Sys_Suoluode_Screen_Type";
    public static final String SYS_SUPER_HIGHT_CAR = "Sys_SuperHICar";
    public static final String SYS_TIME_12_24_FORMAT = "Sys_Time_12_24_Format";
    public static final String SYS_TITLE_HEIGHT = "Sys_TitleHeight";
    public static final String SYS_TMP_UNIT_SET = "Sys_Tmp_Unit_set";
    public static final String SYS_TOUCHMIRROR_WIDTH_KEY = "Sys_Touch_Mirror_Width_Key";
    public static final String SYS_TOUCHTYPE_KEY = "Sys_TouchType_Key";
    public static final String SYS_TOUCH_HEIGHT_KEY = "Sys_Touch_Height_Key";
    public static final String SYS_TOUCH_ORGIN_KEY = "Sys_TouchOrgin";
    public static final String SYS_TOUCH_WIDTH_KEY = "Sys_Touch_Width_Key";
    public static final String SYS_TP6806_PARAM = "Sys_Tp6806_Param";
    public static final String SYS_TRACK_LINE_KEY = "Sys_TrackLineType";
    public static final String SYS_TULE_XFY_BACKCAR_STATE = "Sys_Tule_XFY_Backcar_state";
    public static final String SYS_TVMODE_TYPE_KEY = "Sys_TVModeType";
    public static final String SYS_TVOUT_ENABLE = "SYS_TVOUT_ENABLE";
    public static final String SYS_TV_ON_OFF_KEY = "Sys_TVOnOff";
    public static final String SYS_TV_VOLUME_GAIN = "Sys_TV_Volume_Gain";
    public static final String SYS_TW8836_ENABLE = "SYS_TW8836_ENABLE";
    public static final String SYS_TW8836_PLUS_6752 = "Sys_tw8836_plus_6752";
    public static final String SYS_TW8836_YUV_CONSOLE_PARAM = "Sys_tw8836_yuv_console_param";
    public static final String SYS_U6_AUTO_360_MODE = "SYS_U6_Auto_360_Mode";
    public static final String SYS_U6_FRONT_RADAR_SND = "SYS_U6_Front_Radar_Snd";
    public static final String SYS_U6_REAR_CAM = "SYS_U6_Rear_Cam";
    public static final String SYS_U6_RIGHT_CAM_SHOW_MODE = "SYS_U6_Right_Cam_Show_Mode";
    public static final String SYS_UCLOUD_LINK_KEY = "sys_ucloud_link";
    public static final String SYS_UI_BTN_SET = "Sys_Ui_Btn_Key";
    public static final String SYS_UI_CATEGORY_KEY = "Sys_UICategory";
    public static final String SYS_UI_NUMBER_KEY = "Sys_UINumber";
    public static final String SYS_UI_NUMBER_KEY_TEXT = "Sys_UINumber_text";
    public static final String SYS_UI_STYLE_KEY = "Sys_UIStyleType";
    public static final String SYS_UI_STYLE_KEY_TEXT = "Sys_UIStyleType_text";
    public static final String SYS_UPGRADE_CANBOX_VERSION = "Sys_Upgrade_Canbox_Version";
    public static final String SYS_UPGRADE_CLIMATEBOARD_VERSION = "Sys_Climate_Board_Version";
    public static final String SYS_UP_DOWN_SET = "Sys_updownset";
    public static final String SYS_USART_DVD_ENABLE = "Sys_Usart_Dvd";
    public static final String SYS_USB_DVR_KEY = "Sys_USBDvrEnable";
    public static final String SYS_VERSION = "Sys_version";
    public static final String SYS_VOLUME_FADER = "SYS_VOLUME_FADER";
    public static final String SYS_VW_RED_SYTLE = "Sys_VWRedUIStype";
    public static final String SYS_WEAKRIGHTVIDEO_DOWN = "Sys_RightSignalWeaken";
    public static final String SYS_WEATHER_ENABLE_KEY = "Sys_WeatherEnable";
    public static final String SYS_WHEEL_INDEX_CUSTOM_KEY = "wheel_key_learn_custom";
    public static final String SYS_WIFI_STATE = "Sys_Wifi_state";
    public static final String SYS_WND_IN_TOP = "Sys_Wnd_In_Top";
    public static final String SYS_YOUTAI_CAR_SET = "Sys_YouTai_Car_Set";
    public static final String SYS_ZHTY_DECODER_PANE_KEY = "Sys_ZHTY_Decoder_Pane_Key";
    public static final String SYS_ZXW_LOW_SOFTWARE_FLAG_KEY = "Sys_Zxw_Low_Software_Flag_Key";
    public static final String SYS_ZXW_ZJ_PHONELINK_TYPE_KEY = "Sys_Zxw_Zj_Phonelink_Type_Key";
    public static final String Sys_Landrover_Car_Type_Key = "Sys_Landrover_Car_Type_Key";
    private static final String TAG = "SysProviderOpt";
    public static final String TVOUT_OUTPUT_ALL = "TVOUT_OUTPUT_ALL";
    public static final String VDO_FullscreenMode_KEY = "Vdo_FullscreenMode";
    public static final String VDO_LastLoopMode_KEY = "Vdo_LastLoopMode";
    public static final String VDO_LastPlayFilePath_KEY = "Vdo_LastPlayFilePath";
    public static final String VDO_LastPlayFilePos_KEY = "Vdo_LastPlayFilePos";
    public static final String VDO_LastPlayFileSize_KEY = "Vdo_LastPlayFileSize";
    public static final String VDO_StorageType_KEY = "Vdo_StorageType";
    public static final String ZXW_ACTION_WIFI_AP_SWITCH = "Sys_Action_Wifi_Ap_Switch";
    private static SysProviderOpt mInstantProvider;
    private ContentResolver mCntResolver;
    private Context mContext;
    private ContentObserver mDatabaseListener;
    private Uri mUri = Uri.parse(CONTENT_NAME);
    private HashMap<String, String> mSysVarMap = new HashMap<>();
    private RecordThread mRecordThread = null;

    public static SysProviderOpt createInstantProvider(Context context) {
        if (mInstantProvider == null) {
            mInstantProvider = new SysProviderOpt(context);
            Log.i(TAG, "mInstantProvider == null");
        } else {
            Log.i(TAG, "mInstantProvider != null");
        }
        return mInstantProvider;
    }

    public SysProviderOpt(Context context) {
        this.mDatabaseListener = null;
        this.mContext = context;
        this.mCntResolver = context.getContentResolver();
        loadAllRecoder();
        ContentObserver contentObserver = new ContentObserver(new Handler()) { // from class: com.szchoiceway.eventcenter.SysProviderOpt.1
            @Override // android.database.ContentObserver
            public boolean deliverSelfNotifications() {
                return super.deliverSelfNotifications();
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                String[] strArrSplit;
                String[] strArrSplit2 = uri.toString().split("[]]");
                if (strArrSplit2 != null && strArrSplit2.length > 0 && (strArrSplit = strArrSplit2[strArrSplit2.length - 1].split("=", 2)) != null && strArrSplit.length > 0) {
                    SysProviderOpt.this.mSysVarMap.put(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : "");
                }
                super.onChange(z, uri);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
            }
        };
        this.mDatabaseListener = contentObserver;
        this.mCntResolver.registerContentObserver(this.mUri, true, contentObserver);
    }

    public void uninAll() {
        ContentResolver contentResolver = this.mCntResolver;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.mDatabaseListener);
            this.mCntResolver = null;
            this.mDatabaseListener = null;
        }
        RecordThread recordThread = this.mRecordThread;
        if (recordThread != null) {
            recordThread.exit();
            this.mRecordThread = null;
        }
    }

    private void loadAllRecoder() {
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                    this.mSysVarMap.put(cursorQuery.getString(cursorQuery.getColumnIndex("keyname")), string);
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            DebugLog.e(TAG, e.toString());
        }
        startRecordThread();
    }

    void startRecordThread() {
        RecordThread recordThread = new RecordThread();
        this.mRecordThread = recordThread;
        recordThread.start();
        while (!this.mRecordThread.isStartCompleted()) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
            if (this.mRecordThread.isExit()) {
                return;
            }
        }
    }

    private class RecordThread extends Thread {
        boolean mExitThread;
        HashMap<String, String> mInsertData;
        boolean mStartCompleted;
        HashMap<String, String> mUpdateData;

        private RecordThread() {
            this.mUpdateData = new HashMap<>();
            this.mInsertData = new HashMap<>();
            this.mExitThread = false;
            this.mStartCompleted = false;
        }

        public void updateRecord(String str, String str2) {
            if (this.mExitThread) {
                return;
            }
            synchronized (this) {
                this.mUpdateData.put(str, str2);
                notify();
            }
        }

        public void insertRecord(String str, String str2) {
            if (this.mExitThread) {
                return;
            }
            synchronized (this) {
                this.mInsertData.put(str, str2);
                notify();
            }
        }

        public void exit() {
            synchronized (this) {
                this.mExitThread = true;
                notifyAll();
            }
        }

        public synchronized boolean isStartCompleted() {
            return this.mStartCompleted;
        }

        public synchronized boolean isExit() {
            return this.mExitThread;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            while (!this.mExitThread) {
                if (this.mUpdateData.isEmpty() && this.mInsertData.isEmpty()) {
                    synchronized (this) {
                        try {
                            this.mStartCompleted = true;
                            wait();
                        } catch (InterruptedException unused) {
                        }
                        if (this.mExitThread) {
                            return;
                        }
                    }
                } else {
                    this.mStartCompleted = true;
                }
                String str = "";
                String str2 = "";
                do {
                    boolean z2 = false;
                    if (!this.mUpdateData.isEmpty()) {
                        synchronized (this) {
                            Iterator<Map.Entry<String, String>> it = this.mUpdateData.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry<String, String> next = it.next();
                                String key = next.getKey();
                                String value = next.getValue();
                                it.remove();
                                z2 = true;
                                str2 = value;
                                str = key;
                            }
                        }
                        if (z2) {
                            update(str, str2);
                        }
                    } else {
                        while (!this.mInsertData.isEmpty()) {
                            synchronized (this) {
                                Iterator<Map.Entry<String, String>> it2 = this.mInsertData.entrySet().iterator();
                                if (it2.hasNext()) {
                                    Map.Entry<String, String> next2 = it2.next();
                                    String key2 = next2.getKey();
                                    String value2 = next2.getValue();
                                    it2.remove();
                                    z = true;
                                    str2 = value2;
                                    str = key2;
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                insert(str, str2);
                            }
                            if (this.mExitThread) {
                                return;
                            }
                        }
                    }
                } while (!this.mExitThread);
                return;
            }
        }

        private void update(String str, String str2) {
            new String[]{"keyvalue"};
            ContentValues contentValues = new ContentValues();
            contentValues.put("keyvalue", str2);
            SysProviderOpt.this.mCntResolver.update(SysProviderOpt.this.mUri, contentValues, "keyname=?", new String[]{str});
        }

        private void insert(String str, String str2) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("keyname", str);
            contentValues.put("keyvalue", str2);
            try {
                SysProviderOpt.this.mCntResolver.insert(SysProviderOpt.this.mUri, contentValues);
            } catch (Exception unused) {
            }
        }
    }

    public void insertRecord(String str, String str2) {
        this.mSysVarMap.put(str, str2);
        this.mRecordThread.insertRecord(str, str2);
    }

    public String getRecordValue(String str) {
        return this.mSysVarMap.containsKey(str) ? this.mSysVarMap.get(str) : "";
    }

    public String getRecordValue(String str, String str2) {
        return this.mSysVarMap.containsKey(str) ? this.mSysVarMap.get(str) : str2;
    }

    public long getRecordLong(String str, long j) {
        String recordValue = getRecordValue(str);
        return (recordValue == null || recordValue.length() <= 0) ? j : Long.valueOf(recordValue).longValue();
    }

    public int getRecordInteger(String str, int i) {
        String recordValue = getRecordValue(str);
        if (recordValue == null || recordValue.length() <= 0) {
            return i;
        }
        if (SYS_TP6806_PARAM.equals(str) && recordValue.contains(" ")) {
            recordValue = recordValue.replace(" ", "");
        }
        return Integer.valueOf(recordValue).intValue();
    }

    public boolean getRecordBoolean(String str, boolean z) {
        String recordValue = getRecordValue(str);
        if (recordValue == null || recordValue.length() <= 0) {
            return z;
        }
        return Integer.valueOf(recordValue).intValue() == 1;
    }

    public float getRecordFloat(String str, float f) {
        String recordValue = getRecordValue(str);
        return (recordValue == null || recordValue.length() <= 0) ? f : Float.valueOf(recordValue).floatValue();
    }

    public void updateRecord(String str, String str2) {
        updateRecord(str, str2, true);
    }

    public void updateRecord(String str, String str2, boolean z) {
        if (this.mSysVarMap.containsKey(str)) {
            this.mSysVarMap.put(str, str2);
            this.mRecordThread.updateRecord(str, str2);
        } else if (z) {
            insertRecord(str, str2);
        }
    }

    public void setRecordDefaultValue(String str, String str2) {
        if (checkRecordExist(str)) {
            return;
        }
        insertRecord(str, str2);
    }

    public boolean checkRecordExist(String str) {
        return this.mSysVarMap.containsKey(str);
    }

    public double getRecordDouble(String str, double d) {
        String recordValue = getRecordValue(str);
        return (recordValue == null || recordValue.length() <= 0) ? d : Double.valueOf(recordValue).doubleValue();
    }

    public ArrayList<String> queryRecordItemName() {
        new String[]{""};
        String[] strArr = {"keyname"};
        ArrayList<String> arrayList = new ArrayList<>(100);
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, strArr, null, null, null);
            int count = cursorQuery.getCount();
            cursorQuery.getColumnIndex("keyname");
            cursorQuery.moveToFirst();
            if (cursorQuery != null && count > 0) {
                for (int i = 0; i < count; i++) {
                    arrayList.add(cursorQuery.getString(0));
                    cursorQuery.moveToNext();
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e.toString());
        }
        return arrayList;
    }

    public static void copyFile(String str, String str2) {
        try {
            Runtime.getRuntime().exec("cp " + str + " " + str2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveTouchKeyLearn(String str) throws Throwable {
        String str2 = str + "/touchkeycfg.xml";
        if (str2 == null) {
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            CopyUtils.copyFile(file, "/data/local/touchkeycfg.xml");
        }
    }

    public void saveOSCfg() throws Throwable {
        saveOSCfg(false);
    }

    public void saveOSCfg(boolean z) throws Throwable {
        try {
            IniFile iniFile = new IniFile(CarFactoryUtils.LOGO_PATH);
            if (z) {
                iniFile.clearConfig();
            }
            iniFile.set("zxw_Config", "ScreenOrigin", "" + getRecordInteger(SYS_SCREENORIGIN_KEY, 0));
            iniFile.set("zxw_Config", "ScreenBitDepth", "" + getRecordInteger(SYS_BIT_DEPTH_KEY, 1));
            int recordInteger = getRecordInteger(SYS_LOGO_TYPE_KEY, 0);
            int recordInteger2 = getRecordInteger(SYS_CUSTOMER_TYPE_KEY, 0);
            getRecordInteger(SYS_CARINFOR_ID, 0);
            iniFile.set("zxw_Config", "BackCarType", "" + getRecordInteger(SYS_BACKCAR_TYPE, 0));
            iniFile.set("zxw_Config", "CameraConfig", "" + getRecordInteger(SYS_MULTIPLE_CAMERAS_KEY, 0));
            if (Build.VERSION.SDK_INT <= 33) {
                iniFile.set("zxw_Config", "BootAnimation", "" + getRecordInteger(SYS_BOOT_ANIMATION, 0));
                iniFile.set("zxw_Config", "use_tw8836", "" + getRecordInteger(SYS_TW8836_ENABLE, 0));
                int recordInteger3 = getRecordInteger(SYS_BACKCAR_TYPE_KEY_SET, 0);
                iniFile.set("zxw_Config", "use_8836_cvbs", "" + recordInteger3);
                if (recordInteger == 274 && recordInteger3 == 4) {
                    iniFile.set("zxw_Config", "backcar_show_mode", "2");
                } else if (!iniFile.get("zxw_Config", "backcar_show_mode", "0").equals("0")) {
                    iniFile.set("zxw_Config", "backcar_show_mode", "0");
                }
                int recordInteger4 = getRecordInteger(SYS_HDMI_INPUT_ENABLE, 0);
                if (recordInteger2 == 4 || recordInteger2 == 61 || recordInteger2 == 13) {
                    iniFile.set("zxw_Config", "lt6911_hdmi_mode", "" + recordInteger4);
                } else {
                    iniFile.set("zxw_Config", "lt6911_hdmi_mode", "0");
                }
                iniFile.set("zxw_Config", "TW8836_YUV_TYPE", getRecordValue(SYS_TW8836_YUV_CONSOLE_PARAM));
                iniFile.set("zxw_Config", "CameraChannel", "" + getRecordInteger(SYS_CAM_CHANNEL_KEY, 4));
                iniFile.set("zxw_Config", "ScreenFreq", "" + getRecordInteger(SYS_SCREEN_SHOW_TYPE, 0));
                iniFile.set("zxw_Config", "ScreenChip", getRecordInteger(SYS_SCREEN_CHIP_KEY, 0) + "");
                iniFile.set("zxw_Config", "ScreenWidth", getRecordInteger(SYS_SCREEN_WIDTH_KEY, EventUtils.CARTYPE_TUCSON_HI) + "");
                iniFile.set("zxw_Config", "ScreenHeight", getRecordInteger(SYS_SCREEN_HEIGHT_KEY, 1080) + "");
                iniFile.set("zxw_Config", "PanelType", getRecordInteger(SYS_SCREEN_PANELTYPE_KEY, 0) + "");
                iniFile.set("zxw_Config", "FrameRate", "" + getRecordInteger(SYS_SCREEN_FRAME_RATE, 60));
                iniFile.set("zxw_Config", "isLandScreen", "" + getRecordInteger(SYS_LANDSCAPE_KEY, 0));
                iniFile.set("zxw_Config", "EDPDriveStrength", "" + getRecordInteger(SYS_EDP_DRIVE_STRENGTH_KEY, 4));
                iniFile.set("zxw_Config", "TouchType", getRecordInteger(SYS_TOUCHTYPE_KEY, 1) + "");
                if (recordInteger2 == 56 || recordInteger2 == 64) {
                    if (recordInteger3 != 0) {
                        iniFile.set("zxw_Config", "tp6806_backcar_channel", "3");
                    } else {
                        iniFile.set("zxw_Config", "tp6806_backcar_channel", getRecordValue(SYS_TP6806_PARAM, iniFile.get("zxw_Config", "tp6806_backcar_channel", "8")));
                    }
                }
            }
            int recordInteger5 = getRecordInteger(SYS_NDEBUG_SWITCH_KEY, 1);
            if (Build.VERSION.SDK_INT > 33) {
                iniFile.set("zxw_Config", "zxw_no_debug", recordInteger5 + "");
                SystemProperties.set("persist.debug.dalvik.vm.jdwp.enabled", recordInteger5 == 0 ? "1" : "0");
            } else {
                iniFile.set("zxw_Config", "NDebug", recordInteger5 + "");
            }
            iniFile.save();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i(TAG, "saveOSCfg");
    }

    public void saveOSBuildProp() throws Throwable {
        try {
            File file = new File(BUILD_PATH);
            if (!file.exists()) {
                file.createNewFile();
            }
            IniFile iniFile = new IniFile(file);
            iniFile.set("zxw_build", "ro.screen.reverse", "" + getRecordInteger(SYS_SCREENORIGIN_KEY, 0));
            iniFile.save();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i(TAG, "saveOSBuildProp");
    }

    public void factoryCofig(String str) {
        DocumentBuilder documentBuilderNewDocumentBuilder;
        String str2 = str + "/factorySet.xml";
        if (new File(str2).exists()) {
            FileInputStream fileInputStream = null;
            try {
                documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            } catch (ParserConfigurationException e) {
                e.printStackTrace();
                documentBuilderNewDocumentBuilder = null;
            }
            try {
                fileInputStream = new FileInputStream(str2);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
                Log.e("test", "" + e2.toString());
            }
            if (fileInputStream != null && documentBuilderNewDocumentBuilder != null) {
                try {
                    NodeList elementsByTagName = documentBuilderNewDocumentBuilder.parse(fileInputStream).getElementsByTagName("customer");
                    if (elementsByTagName.getLength() > 0) {
                        NodeList elementsByTagName2 = ((Element) elementsByTagName.item(0)).getElementsByTagName("item");
                        for (int i = 0; i < elementsByTagName2.getLength(); i++) {
                            Element element = (Element) elementsByTagName2.item(i);
                            Log.i(TAG, "factoryCofig: " + element.getAttribute("name") + " = " + element.getAttribute("value"));
                            if (element.getAttribute("name").equals(SET_LANGUAGE_KEY)) {
                                String[] strArrSplit = element.getAttribute("value").split("-");
                                if (strArrSplit.length == 2) {
                                    LocalePicker.updateLocale(new Locale(strArrSplit[0], strArrSplit[1]));
                                } else {
                                    LocalePicker.updateLocale(new Locale(strArrSplit[0]));
                                }
                            } else if (element.getAttribute("name").equals("Set_Time_Zone")) {
                                ((AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM)).setTimeZone(element.getAttribute("value"));
                            } else {
                                updateRecord(element.getAttribute("name"), element.getAttribute("value"));
                            }
                        }
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                } catch (SAXException e4) {
                    e4.printStackTrace();
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
        }
    }
}
