package com.szchoiceway.eventcenter;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.szchoiceway.canbus.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EventUtils {
    public static final String ACCORD_DOOR_INFO = "com.szchoiceway.eventcenter.EventUtils.ACCORD_DOOR_INFO";
    public static final String ACCORD_DOOR_INFO2 = "com.szchoiceway.eventcenter.EventUtils.ACCORD_DOOR_INFO2";
    public static final String ACTION_ACC_OPEN_CLOSE_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_ACC_OPEN_CLOSE_EVT";
    public static final String ACTION_ACC_OPEN_CLOSE_EXTRA = "ACC_Status";
    public static final String ACTION_ACC_SLEEP_STATUS_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_ACC_SLEEP_STATUS_EVT";
    public static final String ACTION_ACC_SLEEP_STATUS_EXTRA = "ACC_Status";
    public static final String ACTION_AIR_VOICE_CTRL = "com.szchoiceway.ACTION_AIR_VOICE_CTRL";
    public static final String ACTION_ASTL_POCHE = "com.szchoiceway.eventcenter.EventUtils.ACTION_ASTL_POCHE";
    public static final String ACTION_ATSL_CAMERA_INFO = "com.szchoiceway.astlCamera.hideDoor";
    public static final String ACTION_ATSL_CAMERA_INFO_SHOW = "com.szchoiceway.astlCamera.showDoor";
    public static final String ACTION_BACKCAR_END = "com.choiceway.eventcenter.ACTION_BACKCAR_END";
    public static final String ACTION_BACKCAR_START = "com.choiceway.eventcenter.ACTION_BACKCAR_START";
    public static final String ACTION_BACKCAR_TOUCHPOS_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT";
    public static final String ACTION_BOCHE_RADAR_INFO = "com.szchoiceway.eventcenter.EventUtils.ACTION_BOCHE_RADAR_INFO";
    public static final String ACTION_CAR_AIR_DATA_REQUEST = "com.choiceway.canbus.ACTION_CAR_AIR_DATA_REQUEST";
    public static final String ACTION_CAR_RADIO_INFO_EDGE_TD = "com.szchoiceway.eventcenter.EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD";
    public static final String ACTION_CAR_RADIO_INFO_EDGE_TD_DATA = "EventUtils.ACTION_CAR_RADIO_INFO_EDGE_TD_DATA";
    public static final String ACTION_CHANGE_MODE_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_CHANGE_MODE_EVENT";
    public static final String ACTION_CS95_360CAMERA_INFO_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_CS95_360CAMERA_INFO_EVT";
    public static final String ACTION_DASHBOARDINFO = "Action_DashboardInfo";
    public static final String ACTION_DVR_NOTIFY_CURMODE = "com.szchoiceway.usbdvr.NotifyCurMode";
    public static final String ACTION_DVR_SHOW_CURRMODE = "com.szchoiceway.usbdvr.ShowCurMode";
    public static final String ACTION_GPS_LOCATION_INFOR = "com.szchoiceway.eventcenter.EventUtils.ACTION_GPS_LOCATION_INFOR";
    public static final String ACTION_GTR_DASHBOARD_ACCELERATION_BRAKING_INFOR_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_GTR_DASHBOARD_ACCELERATION_BRAKING_INFOR_EVT";
    public static final String ACTION_GTR_DASHBOARD_ACCEL_BRAKING_G_INFOR_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_GTR_DASHBOARD_ACCEL_BRAKING_G_INFOR_EVT";
    public static final String ACTION_GTR_DASHBOARD_CORNERING_G_INFOR_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_GTR_DASHBOARD_CORNERING_G_INFOR_EVT";
    public static final String ACTION_GTR_DASHBOARD_UNITS_INFOR_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_GTR_DASHBOARD_UNITS_INFOR_EVT";
    public static final String ACTION_HIDE_RIGHT_UI = "com.szchoiceway.eventcenter.EventUtils.ACTION_HIDE_RIGHT_UI";
    public static final String ACTION_HOST_MCU_BUTTON_KEY = "com.choiceway.eventcenter.EventUtils.ACTION_HOST_MCU_BUTTON_KEY";
    public static final String ACTION_MCU_CMD_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_MCU_CMD_EVENT";
    public static final String ACTION_MINGJUE_CAR_SET_INFO_CHENGE = "ACTION_MINGJUE_CAR_SET_INFO_CHENGE";
    public static final String ACTION_MODE_DATA = "EventUtils.ACTION_MODE_DATA";
    public static final String ACTION_NAVI_SOUND_DATA = "EventUtils.ACTION_NAVI_SOUND_DATA";
    public static final String ACTION_NAVI_START_PLAY_SOUND = "com.mxnavi.broadcast.startplaysound";
    public static final String ACTION_NAVI_STOP_PLAY_SOUND = "com.mxnavi.broadcast.stopplaysound";
    public static final String ACTION_NOTIFY_NAVI_SOUND_STATUS = "com.szchoiceway.eventcenter.EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS";
    public static final String ACTION_REQUEST_DASHBOARD_INFOR_EVT = "com.szchoiceway.eventcenter.ACTION_REQUEST_DASHBOARD_INFOR_EVT";
    public static final String ACTION_SEAT_STATE_CHANGE = "com.szchoiceway.carair.SeatActivity.ACTION_SEAT_STATE_CHANGE";
    public static final String ACTION_SEND_MCU_ACC_ON = "android.intent.action.SEND_MCU_ACC_ON";
    public static final String ACTION_SET_MAINPAGE_LOGO = "com.szchoiceway.index.Main_Page_Logo";
    public static final String ACTION_SHOW_CAR_AIR_WND_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_CAR_AIR_WND_EVENT";
    public static final String ACTION_SHOW_RIGHT_UI = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_RIGHT_UI";
    public static final String ACTION_SHOW_WND_DATA = "EventUtils.ACTION_SHOW_WND_DATA";
    public static final String ACTION_TULE_DRIVEMODE_DATA = "com.szchoiceway.eventcenter.ACTION_TULE_DRIVEMODE_DATA";
    public static final String ACTION_TULE_DRIVEMODE_EVT = "com.szchoiceway.eventcenter.ACTION_TULE_DRIVEMODE_EVT";
    public static final String ACTION_TULE_TPMS_EVT = "com.szchoiceway.eventcenter.ACTION_TULE_TPMS_EVT";
    public static final String ACTION_TULE_TPMS_STATUS_DATA = "com.szchoiceway.eventcenter.ACTION_TULE_TPMS_STATUS_DATA";
    public static final String ACTION_TULE_TPMS_VALUE_DATA = "com.szchoiceway.eventcenter.ACTION_TULE_TPMS_VALUE_DATA";
    public static final String ACTION_VOICE_CTRL = "com.szchoiceway.ACTION_VOICE_CTRL";
    public static final String ACTION_WYD_CAN_TPMS_INFOR_EVT = "com.szchoiceway.eventcenter.ACTION_WYD_CAN_TPMS_INFOR_EVT";
    public static final String ACTION_WYD_WIDGETS_CAR_INFOR_EVT = "com.szchoiceway.eventcenter.ACTION_WYD_WIDGETS_CAR_INFOR_EVT";
    public static final String ACTION_XBS_SMALL_SCREEN_INFO = "com.szchoiceway.eventcenter.EventUtils.ACTION_XBS_SMALL_SCREEN_INFO";
    public static final String ACTION_XBS_SMALL_SCREEN_INFO1_DATA = "EventUtils.ACTION_XBS_SMALL_SCREEN_INFO1_DATA";
    public static final String ACTION_XBS_SMALL_SCREEN_INFO2_DATA = "EventUtils.ACTION_XBS_SMALL_SCREEN_INFO2_DATA";
    public static final String ACTION_XBS_SMALL_SCREEN_INFO3_DATA = "EventUtils.ACTION_XBS_SMALL_SCREEN_INFO3_DATA";
    public static final String ACTION_XBS_SMALL_SCREEN_INFO4_DATA = "EventUtils.ACTION_XBS_SMALL_SCREEN_INFO4_DATA";
    public static final byte ADDR_CMD_DVR = 29;
    public static final String AIRUIZE_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Airuize.AiruizeConSetActivity";
    public static final byte AIR_AC = 23;
    public static final byte AIR_AC_MAX = 24;
    public static final byte AIR_ANION = 17;
    public static final byte AIR_AUTO = 21;
    public static final byte AIR_CAR_AQS = 27;
    public static final byte AIR_CAR_AUTO_AQS = 49;
    public static final byte AIR_CAR_ECO = 28;
    public static final byte AIR_CAR_INNER_LOOP = 25;
    public static final byte AIR_CAR_OUTSIDE_LOOP = 26;
    public static final byte AIR_DUAL = 16;
    public static final byte AIR_FAN_SPEED_ADD = 10;
    public static final byte AIR_FAN_SPEED_SUB = 9;
    public static final byte AIR_FRONT_WINDOW_HOT = 22;
    public static final byte AIR_FWND_DEFROST = 18;
    public static final byte AIR_FWND_MAX_DEFROST = 19;
    public static final byte AIR_HUA_FEN = 32;
    public static final byte AIR_INNER_LOOP = 34;
    public static final byte AIR_L_SET_COLD = 12;
    public static final byte AIR_L_SET_HOT = 11;
    public static final byte AIR_L_TEMP_ADD = 3;
    public static final byte AIR_L_TEMP_SUB = 2;
    public static final byte AIR_MODE = 36;
    public static final byte AIR_MY_TEMP = 15;
    public static final byte AIR_NONE = 0;
    public static final byte AIR_OUTSIDE_LOOP = 35;
    public static final byte AIR_POWER = 1;
    public static final byte AIR_REARVIEW_MIRROR_HOT = 73;
    public static final byte AIR_REAR_FAN_ADD = 27;
    public static final byte AIR_REAR_FAN_SUB = 28;
    public static final byte AIR_REAR_LOCK = 42;
    public static final byte AIR_REAR_LOCK_NEW = 43;
    public static final byte AIR_REAR_POWER = 29;
    public static final byte AIR_REAR_TEMP_ADD = 30;
    public static final byte AIR_REAR_TEMP_SUB = 31;
    public static final byte AIR_RWND_HOT = 20;
    public static final byte AIR_R_SET_COLD = 14;
    public static final byte AIR_R_SET_HOT = 13;
    public static final byte AIR_R_TEMP_ADD = 5;
    public static final byte AIR_R_TEMP_SUB = 4;
    public static final byte AIR_WHEEL_HOT = 34;
    public static final byte AIR_WIND_DOWN = 8;
    public static final byte AIR_WIND_DOWN_MI = 33;
    public static final byte AIR_WIND_DOWN_MID = 80;
    public static final byte AIR_WIND_DOWN_UP = 32;
    public static final byte AIR_WIND_DOWN_UP_BUICK = 81;
    public static final byte AIR_WIND_MID = 7;
    public static final byte AIR_WIND_UP = 6;
    public static final byte AIR_WIN_LEFT = 37;
    public static final byte AIR_WIN_MID_DOWN = 33;
    public static final byte AIR_WIN_RIGHT = 38;
    public static final byte AIR_WIN_UP_DOWN = 35;
    public static final String ALPHARD_CONSOLE_CLASS_NAME_AMP = "com.szchoiceway.canbus.FengTian.AlphardAmpActivity";
    public static final String APPLIST_MODE_CLASS_NAME = "com.choiceway.index.AppList";
    public static final String APPLIST_MODE_PACKAGE_NAME = "com.choiceway.index";
    public static final String BADAO_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.BaDaoMainActivity";
    public static final String BENZ_CAN_CAR_INFO_EVT = "com.choiceway.eventcenter.EventUtils.BENZ_CAN_CAR_INFO_EVT";
    public static final String BENZ_CAN_CAR_INFO_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.BENZ_CAN_CAR_INFO_EVT_EXTRA";
    public static final String BIAOZHI408_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.Biaozhi408FuelActivity";
    public static final byte BISU_T5_AIR_CAR_LOOP = 25;
    public static final byte BISU_T5_AIR_MODE_SUB = 8;
    public static final String BLUETOOTH_CONTRAL_ACTION = "zxw_bluetooth_contral_action";
    public static final String BLUETOOTH_CONTRAL_KEY = "zxw_bluetooth_contral_key";
    public static final String BLUETOOTH_CONTRAL_VALUE_STR = "zxw_bluetooth_contral_key_value_str";
    public static final int BLUETOOTH_KEY_CALL_NUMBER = 5;
    public static final int BLUETOOTH_KEY_MUTE = 1;
    public static final int BLUETOOTH_KEY_SOUND_TO_CAR = 4;
    public static final int BLUETOOTH_KEY_SOUND_TO_PHONE = 3;
    public static final int BLUETOOTH_KEY_UNMUTE = 2;
    public static final String BROADCAST_EXIT_VALID_MODE_EVT = "com.szchoiceway.eventcenter.EventUtils.BROADCAST_EXIT_VALID_MODE_EVT";
    public static final String BROADCAST_VALID_MODE_EVT = "com.szchoiceway.eventcenter.EventUtils.BROADCAST_VALID_MODE_EVT";
    public static final int BUTTON_KEY_MUTE = 4;
    public static final int BUTTON_KEY_POWER = 1;
    public static final int BUTTON_KEY_STANDBY = 5;
    public static final int BUTTON_KEY_VOL_ADD = 2;
    public static final int BUTTON_KEY_VOL_SUB = 3;
    public static final int BUTTON_KEY_WAKE_UP = 6;
    public static final String C4L_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Peugeot.C4LMainActivity";
    public static final String C4L_MEM_KEY_ACTION = "C4L_MEM_KEY_ACTION";
    public static final int CAMERA_OWNER_360_CAM = 7;
    public static final int CAMERA_OWNER_ATSL_AIRCONSOLE = 6;
    public static final int CAMERA_OWNER_AUX = 1;
    public static final int CAMERA_OWNER_BACKCAR = 0;
    public static final int CAMERA_OWNER_CAR_DVD = 100;
    public static final int CAMERA_OWNER_CAR_MONITOR = 2;
    public static final int CAMERA_OWNER_DVD = 4;
    public static final int CAMERA_OWNER_DVR = 3;
    public static final int CAMERA_OWNER_INVALID = -1;
    public static final int CAMERA_OWNER_TV = 5;
    public static final String CAMRY_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.CamryHridActivity";
    public static final String CAMRY_CONSOLE_CLASS_NAME_AMP = "com.szchoiceway.canbus.FengTian.CamryAmpActivity";
    public static final String CAMRY_CONSOLE_CLASS_NAME_CURFUEL = "com.szchoiceway.canbus.FengTian.CamryCurFuelActivity";
    public static final String CAMRY_CONSOLE_CLASS_NAME_No_Hrid = "com.szchoiceway.canbus.FengTian.CamryMainActivity";
    public static final String CAMRY_CONSOLE_CLASS_NAME_TPMS = "com.szchoiceway.canbus.FengTian.CamryTpmsActivity";
    public static final String CAMRY_CONSOLE_PACKAGE_NAME = "com.szchoiceway.canbus";
    public static final String CAMRY_CROWNOLDAMP_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.CrownOldAmpActivity";
    public static final String CAM_MODE_CLASS_NAME = "com.szchoiceway.navigation.CAMActivity";
    public static final String CAM_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String CAN_BASIC_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_BASIC_EVT";
    public static final String CAN_CAR_CONSOLE_EVT = "CAN_CAR_CONSOLE_EVT";
    public static final String CAN_CAR_DATA_INFO_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT";
    public static final String CAN_CAR_METER_CAMARO_INFO = "com.szchoiceway.eventcenter.EventUtils.CAN_CAR_METER_CAMARO_INFO";
    public static final String CAN_CAR_METER_INFO = "com.szchoiceway.eventcenter.EventUtils.CAN_CAR_METER_INFO";
    public static final String CAN_CAR_ORIGINAL_CD_EVT = "CAN_CAR_ORIGINAL_CD_EVT";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT_STR = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_STR";
    public static final String CAN_CENTER_CONSOLE_INFOR = "com.szchoiceway.eventcenter.EventUtils.CAN_CENTER_CONSOLE_INFOR";
    public static final String CAN_FUEL_CONSUMPTION_INFOR = "com.szchoiceway.eventcenter.EventUtils.CAN_FUEL_CONSUMPTION_INFOR";
    public static final String CAN_INFOR_DATA = "EventUtils.CAN_INFOR_DATA";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO = "com.choiceway.canbus.carairstruct.airstate";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO_EVT = "com.choiceway.canbus.carairstruct";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO_EVT2 = "com.choiceway.canbus.carairstruct2";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO_EVT3 = "com.choiceway.canbus.carairstruct3";
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final String CAN_SLS_DATA = "CAN_SLS_DATA";
    public static final String CAN_SLS_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SLS_DATA_EVT";
    public static final String CAN_TPMS_DATA = "CAN_TPMS_DATA";
    public static final String CAN_TPMS_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_TPMS_DATA_EVT";
    public static final int CARTYPE_17CRV = 3290;
    public static final int CARTYPE_17XFL = 3330;
    public static final int CARTYPE_2013EXPLORER_HI = 91;
    public static final int CARTYPE_2013EXPLORER_LO = 90;
    public static final int CARTYPE_2016EXLORER_HI = 185;
    public static final int CARTYPE_2016EXLORER_LO = 184;
    public static final int CARTYPE_ACCORD_HI = 9;
    public static final int CARTYPE_ACCORD_LO = 10;
    public static final int CARTYPE_ACCORD_MID = 13;
    public static final int CARTYPE_AOHU = 314;
    public static final int CARTYPE_ASX = 298;
    public static final int CARTYPE_AUDI_A3L = 4580;
    public static final int CARTYPE_AUDI_A6L = 4120;
    public static final int CARTYPE_AUDI_R8 = 4860;
    public static final int CARTYPE_AX7 = 336;
    public static final int CARTYPE_BADAO_MID = 22;
    public static final int CARTYPE_BEIQI_GONGJIAO = 4320;
    public static final int CARTYPE_BENCHIWEITING = 59;
    public static final int CARTYPE_BENTLEY = 294;
    public static final int CARTYPE_BENZ_GLS = 181;
    public static final int CARTYPE_BENZ_ML_HI = 191;
    public static final int CARTYPE_BENZ_ML_LO = 190;
    public static final int CARTYPE_BENZ_R350 = 2880;
    public static final int CARTYPE_BENZ_S350 = 3390;
    public static final int CARTYPE_BENZ_SMART = 290;
    public static final int CARTYPE_BIAOZHI206 = 3880;
    public static final int CARTYPE_BIAOZHI405 = 1420;
    public static final int CARTYPE_BIAOZHI408_HI = 1240;
    public static final int CARTYPE_BIAOZHI408_LO = 1230;
    public static final int CARTYPE_BISU_T5_HI = 3490;
    public static final int CARTYPE_BISU_T5_LO = 3480;
    public static final int CARTYPE_BMW525 = 3370;
    public static final int CARTYPE_BREZZA = 4740;
    public static final int CARTYPE_BUCIK = 15;
    public static final int CARTYPE_BUCIK_HI = 16;
    public static final int CARTYPE_BUICK_GL8 = 4590;
    public static final int CARTYPE_BYD_F6_HI = 2360;
    public static final int CARTYPE_BYD_F6_LO = 2350;
    public static final int CARTYPE_BYD_G6_HI = 3510;
    public static final int CARTYPE_BYD_G6_LO = 3500;
    public static final int CARTYPE_BYD_S6_HI = 1710;
    public static final int CARTYPE_BYD_S6_LO = 1700;
    public static final int CARTYPE_BYD_SURUI = 2720;
    public static final int CARTYPE_BYD_SURUI_HI = 3800;
    public static final int CARTYPE_Badao_HI = 23;
    public static final int CARTYPE_Badao_HI_HI = 170;
    public static final int CARTYPE_Badao_HI_Old = 169;
    public static final int CARTYPE_Badao_LO = 21;
    public static final int CARTYPE_Badao_LO_Old = 168;
    public static final int CARTYPE_Baojun560 = 4900;
    public static final int CARTYPE_Beiqi_S50_HI = 1630;
    public static final int CARTYPE_Beiqi_S50_LO = 1620;
    public static final int CARTYPE_Benchi = 96;
    public static final int CARTYPE_C4L_HI = 52;
    public static final int CARTYPE_C4L_LOW = 51;
    public static final int CARTYPE_CADILLAC_2007_2014 = 278;
    public static final int CARTYPE_CADILLAC_ATSL_HI = 7;
    public static final int CARTYPE_CADILLAC_ATSL_LO = 8;
    public static final int CARTYPE_CADILLAC_SLR = 350;
    public static final int CARTYPE_CAMARO = 266;
    public static final int CARTYPE_CARCOOL_FIND = 345;
    public static final int CARTYPE_CARCOOL_JUGUAL = 342;
    public static final int CARTYPE_CARCOOL_LandRover = 343;
    public static final int CARTYPE_CARCOOL_Shenxing = 344;
    public static final int CARTYPE_CHANGAN_NEW = 1480;
    public static final int CARTYPE_CHANGAN_S301 = 3990;
    public static final int CARTYPE_CHEVROLET_KEPAQI_HI = 195;
    public static final int CARTYPE_CHEVROLET_KEPAQI_LO = 194;
    public static final int CARTYPE_CHEVROLET_KEPAQI_MID = 295;
    public static final int CARTYPE_CHEVROLET_S10 = 236;
    public static final int CARTYPE_CHRYSLER_300C = 232;
    public static final int CARTYPE_CITROEN_C3_XR = 4170;
    public static final int CARTYPE_COLORADO = 221;
    public static final int CARTYPE_COLORADO_NEW = 353;
    public static final int CARTYPE_CORVETTE_C6 = 339;
    public static final int CARTYPE_CORVETTE_C7 = 340;
    public static final int CARTYPE_CQ_YEMA_HI = 2260;
    public static final int CARTYPE_CQ_YEMA_LO = 2250;
    public static final int CARTYPE_CRIDER_HI = 1220;
    public static final int CARTYPE_CRIDER_LO = 1210;
    public static final int CARTYPE_CROWN13_HI = 227;
    public static final int CARTYPE_CROWN13_LO = 226;
    public static final int CARTYPE_CRUZE_2017_HI = 106;
    public static final int CARTYPE_CRUZE_2017_LO = 105;
    public static final int CARTYPE_CRUZE_HI = 18;
    public static final int CARTYPE_CRUZE_LO = 17;
    public static final int CARTYPE_CRUZE_OLD = 20;
    public static final int CARTYPE_CRUZE_OLD_LOW = 306;
    public static final int CARTYPE_CRV2008_HI = 2580;
    public static final int CARTYPE_CRV2008_LO = 2570;
    public static final int CARTYPE_CRV2012_HI = 328;
    public static final int CARTYPE_CRV2012_LO = 327;
    public static final int CARTYPE_CRV2015_HI = 326;
    public static final int CARTYPE_CRV2015_LO = 325;
    public static final int CARTYPE_CS35 = 331;
    public static final int CARTYPE_CS55_HI = 3900;
    public static final int CARTYPE_CS55_LO = 3890;
    public static final int CARTYPE_CS75 = 332;
    public static final int CARTYPE_CS75_18 = 4280;
    public static final int CARTYPE_CS75_2017 = 2320;
    public static final int CARTYPE_CS95 = 335;
    public static final int CARTYPE_CTS = 318;
    public static final int CARTYPE_CX70_HI = 8400;
    public static final int CARTYPE_CX70_LO = 8300;
    public static final int CARTYPE_Camery_HI = 43;
    public static final int CARTYPE_Camery_LOW = 42;
    public static final int CARTYPE_Cherokee_HI = 48;
    public static final int CARTYPE_Cherokee_LO = 47;
    public static final int CARTYPE_Chuangku_HI = 1060;
    public static final int CARTYPE_Chuangku_LO = 1050;
    public static final int CARTYPE_Coolpe_HI = 3100;
    public static final int CARTYPE_Coolpe_LOW = 3000;
    public static final int CARTYPE_Cruiser_100_HI = 241;
    public static final int CARTYPE_Cruiser_100_LO = 240;
    public static final int CARTYPE_Cruiser_100_LOW_AUTO = 252;
    public static final int CARTYPE_Cruiser_100_MID = 249;
    public static final int CARTYPE_Cruiser_4_ZONE = 214;
    public static final int CARTYPE_Cruiser_HI = 74;
    public static final int CARTYPE_Cruiser_HI_HI = 75;
    public static final int CARTYPE_Cruiser_LO = 73;
    public static final int CARTYPE_DACIA_SANDERO = 280;
    public static final int CARTYPE_DAOQI_GOMGYANG_LO = 210;
    public static final int CARTYPE_DAOQI_GONGYANG_HI = 211;
    public static final int CARTYPE_DAOQI_GONGYANG_HI_HI = 213;
    public static final int CARTYPE_DAOQI_GONGYANG_MID = 212;
    public static final int CARTYPE_DAQIE2013_HI = 116;
    public static final int CARTYPE_DAQIE2013_LO = 115;
    public static final int CARTYPE_DAQIE_HI = 98;
    public static final int CARTYPE_DAQIE_LO = 97;
    public static final int CARTYPE_DFM = 3080;
    public static final int CARTYPE_DODGE_CHALLENGER = 346;
    public static final int CARTYPE_DODGE_JCUV = 287;
    public static final int CARTYPE_DONGFENGA30_HI = 1340;
    public static final int CARTYPE_DONGFENGA30_LO = 1330;
    public static final int CARTYPE_DONGFENGAX3_HI = 1320;
    public static final int CARTYPE_DONGFENGAX3_LO = 1310;
    public static final int CARTYPE_DURANGO = 261;
    public static final int CARTYPE_DongfengA60_HI = 6900;
    public static final int CARTYPE_DongfengA60_LO = 6800;
    public static final int CARTYPE_EDGE_2013_HI = 121;
    public static final int CARTYPE_EDGE_2013_LO = 122;
    public static final int CARTYPE_EDGE_HI = 5;
    public static final int CARTYPE_EDGE_LO = 6;
    public static final int CARTYPE_EDGE_LO_LO = 133;
    public static final int CARTYPE_ESCALADE_OLD = 248;
    public static final int CARTYPE_EXPLORE_2017 = 256;
    public static final int CARTYPE_EXPLORE_LO = 200;
    public static final int CARTYPE_F150_HI = 162;
    public static final int CARTYPE_F150_LO = 161;
    public static final int CARTYPE_F150_MID = 250;
    public static final int CARTYPE_FIAT_DUCATO = 270;
    public static final int CARTYPE_FJ_CRUISER = 4470;
    public static final int CARTYPE_FOCUS_HI = 11;
    public static final int CARTYPE_FOCUS_LO = 12;
    public static final int CARTYPE_FOCUS_MID = 14;
    public static final int CARTYPE_FORD_EXPEDITION_HI = 238;
    public static final int CARTYPE_FORD_EXPEDITION_LO = 237;
    public static final int CARTYPE_FORD_F450 = 291;
    public static final int CARTYPE_FORD_F550 = 289;
    public static final int CARTYPE_FORD_RANGER_HI = 209;
    public static final int CARTYPE_FORD_RANGER_LO = 208;
    public static final int CARTYPE_FORD_S_MAX = 262;
    public static final int CARTYPE_FORD_TAURUS_LO = 201;
    public static final int CARTYPE_FORD_TAURUS_hi = 202;
    public static final int CARTYPE_FORD_YEMA_OLD = 216;
    public static final int CARTYPE_FX5 = 3120;
    public static final int CARTYPE_FXSX = 3320;
    public static final int CARTYPE_Ford_Everest_HI = 229;
    public static final int CARTYPE_Ford_Everest_LO = 228;
    public static final int CARTYPE_GCSSEL = 4650;
    public static final int CARTYPE_GMC_OLD = 247;
    public static final int CARTYPE_GM_A = 257;
    public static final int CARTYPE_GM_E = 259;
    public static final int CARTYPE_GM_EXPRESS_VAN = 286;
    public static final int CARTYPE_GM_HOLDEN = 245;
    public static final int CARTYPE_GM_S = 260;
    public static final int CARTYPE_GM_X = 258;
    public static final int CARTYPE_GOLF7_HI = 154;
    public static final int CARTYPE_GOLF7_LO = 153;
    public static final int CARTYPE_GS4 = 71;
    public static final int CARTYPE_GUANDAO = 337;
    public static final int CARTYPE_HAIMA_S5 = 2290;
    public static final int CARTYPE_HAIMA_S7_HI = 125;
    public static final int CARTYPE_HAIMA_S7_LO = 124;
    public static final int CARTYPE_HAIQUAN_DIANDONG = 1370;
    public static final int CARTYPE_HAIRUI = 284;
    public static final int CARTYPE_HAMA_QS = 3170;
    public static final int CARTYPE_HANMA = 3070;
    public static final int CARTYPE_HIGHLANDER_HI = 183;
    public static final int CARTYPE_HIGHLANDER_LO = 182;
    public static final int CARTYPE_HavalH1_HI = 5800;
    public static final int CARTYPE_HavalH1_LO = 5700;
    public static final int CARTYPE_HavalH2_HI = 313;
    public static final int CARTYPE_HavalH2_LO = 312;
    public static final int CARTYPE_HavalH6_Coolpe = 2130;
    public static final int CARTYPE_HavalH6_HI = 62;
    public static final int CARTYPE_HavalH6_LO = 61;
    public static final int CARTYPE_HavalH8 = 151;
    public static final int CARTYPE_HavalH9 = 152;
    public static final int CARTYPE_Huangguang_HI = 81;
    public static final int CARTYPE_Huangguang_LO = 80;
    public static final int CARTYPE_INFINITE_ESQ = 265;
    public static final int CARTYPE_INFINITE_FX = 271;
    public static final int CARTYPE_INFINITE_QX70 = 276;
    public static final int CARTYPE_INFINITI_Q50L_HI = 35;
    public static final int CARTYPE_INFINITI_Q50L_LO = 33;
    public static final int CARTYPE_INFINITI_Q50L_MID = 34;
    public static final int CARTYPE_INFINITI_Q60_HI = 37;
    public static final int CARTYPE_INFINITI_Q60_LO = 36;
    public static final int CARTYPE_INFINITI_Q70L_HI = 3680;
    public static final int CARTYPE_INFINITI_Q70L_LO = 3670;
    public static final int CARTYPE_INFINITI_Q70_2017_HI = 3860;
    public static final int CARTYPE_INFINITI_Q70_2017_LO = 3850;
    public static final int CARTYPE_ISUZU = 235;
    public static final int CARTYPE_Infinint_FX35_HI_14 = 40;
    public static final int CARTYPE_Infinint_G37 = 41;
    public static final int CARTYPE_Infinint_QX50_2010_hi = 32;
    public static final int CARTYPE_Infinint_QX50_HI = 31;
    public static final int CARTYPE_Infinint_QX50_LO = 30;
    public static final int CARTYPE_Infinint_QX60_HI = 39;
    public static final int CARTYPE_Infinint_QX60_LO = 38;
    public static final int CARTYPE_JEEP_RENEGADE = 268;
    public static final int CARTYPE_JEEP_WRANGLER = 282;
    public static final int CARTYPE_JIANGLING_S330_HI = 120;
    public static final int CARTYPE_JIANGLING_S330_LO = 119;
    public static final int CARTYPE_JIANGLING_S330_MID = 2520;
    public static final int CARTYPE_JIANGLING_S350 = 1880;
    public static final int CARTYPE_JUNWEI_NEW_HI = 156;
    public static final int CARTYPE_JUNWEI_NEW_LO = 155;
    public static final int CARTYPE_JiLi_EC7 = 3600;
    public static final int CARTYPE_K3_HI = 104;
    public static final int CARTYPE_K3_LO = 103;
    public static final int CARTYPE_K5_HI = 160;
    public static final int CARTYPE_K5_LO = 159;
    public static final int CARTYPE_KELEIJIA_HI = 102;
    public static final int CARTYPE_KELEIJIA_LO = 101;
    public static final int CARTYPE_KOLEOS = 3910;
    public static final int CARTYPE_KOLEOS_HI = 173;
    public static final int CARTYPE_KOLEOS_LO = 172;
    public static final int CARTYPE_KOLEOS_LO_LO = 171;
    public static final int CARTYPE_KUGA_HI = 1;
    public static final int CARTYPE_KUGA_LO = 2;
    public static final int CARTYPE_KX7_HI = 3220;
    public static final int CARTYPE_KX7_LO = 3210;
    public static final int CARTYPE_Kaluola_HI = 85;
    public static final int CARTYPE_Kaluola_LO = 84;
    public static final int CARTYPE_Kaluola_OLD_HI = 118;
    public static final int CARTYPE_Kaluola_OLD_LO = 117;
    public static final int CARTYPE_LAND_ROVER = 292;
    public static final int CARTYPE_LANGYI_HI = 322;
    public static final int CARTYPE_LANGYI_LO = 321;
    public static final int CARTYPE_LAOJUNYUE_HI = 310;
    public static final int CARTYPE_LAOJUNYUE_LO = 309;
    public static final int CARTYPE_LC70_LC76 = 296;
    public static final int CARTYPE_LEXUS_GX = 231;
    public static final int CARTYPE_LEXUS_GX_14 = 246;
    public static final int CARTYPE_LEXUS_LS430 = 279;
    public static final int CARTYPE_LEXUS_LS460 = 255;
    public static final int CARTYPE_LEXUS_LX5700 = 253;
    public static final int CARTYPE_LEXUS_RX300 = 272;
    public static final int CARTYPE_LIEBAO_CS10_HI = 2870;
    public static final int CARTYPE_LIEBAO_CS10_LO = 2860;
    public static final int CARTYPE_LIEBAO_CS9_HI = 2850;
    public static final int CARTYPE_LIEBAO_CS9_LO = 2840;
    public static final int CARTYPE_LINGDONG = 302;
    public static final int CARTYPE_LINKEN_HI = 3030;
    public static final int CARTYPE_LINKEN_LO = 3020;
    public static final int CARTYPE_LISHI = 315;
    public static final int CARTYPE_LKSS = 164;
    public static final int CARTYPE_LKSS_ES240 = 165;
    public static final int CARTYPE_LKSS_ES330 = 285;
    public static final int CARTYPE_LKSS_GS300 = 223;
    public static final int CARTYPE_LKSS_IS300 = 189;
    public static final int CARTYPE_LKSS_RX200 = 3230;
    public static final int CARTYPE_Langdong = 301;
    public static final int CARTYPE_Langdong_HI_2015 = 1570;
    public static final int CARTYPE_Langdong_HI_2016 = 1590;
    public static final int CARTYPE_Langdong_LO_2015 = 1560;
    public static final int CARTYPE_Langdong_LO_2016 = 1580;
    public static final int CARTYPE_Laojunwei_HI = 67;
    public static final int CARTYPE_Laojunwei_LO = 66;
    public static final int CARTYPE_Leiding = 6500;
    public static final int CARTYPE_M650_HI = 207;
    public static final int CARTYPE_M650_LO = 205;
    public static final int CARTYPE_M650_MI = 206;
    public static final int CARTYPE_MACAN_HI = 93;
    public static final int CARTYPE_MACAN_LO = 92;
    public static final int CARTYPE_MAGOTAN = 19;
    public static final int CARTYPE_MAGOTAN_MANUAL_AIR = 130;
    public static final int CARTYPE_MAITENG2017_HI = 114;
    public static final int CARTYPE_MAITENG2017_LO = 113;
    public static final int CARTYPE_MAITENG2017_MANUAL_LO = 149;
    public static final int CARTYPE_MALIBU_H_H = 57;
    public static final int CARTYPE_MASERATI = 218;
    public static final int CARTYPE_MASERATI_GT = 311;
    public static final int CARTYPE_MASERATI_LEVANTE = 288;
    public static final int CARTYPE_MASERATI_QUATTROPORTE = 230;
    public static final int CARTYPE_MAX = 499;
    public static final int CARTYPE_MAZIDA = 2970;
    public static final int CARTYPE_MAZIDA6_LO = 3760;
    public static final int CARTYPE_MCLAREN_GT = 341;
    public static final int CARTYPE_MG_ZS = 225;
    public static final int CARTYPE_MITSUBISHI_L200 = 264;
    public static final int CARTYPE_MITSUBISHI_LANCER_EX = 299;
    public static final int CARTYPE_MKC_HI = 1810;
    public static final int CARTYPE_MKC_LO = 1800;
    public static final int CARTYPE_MONDEO_HI = 3;
    public static final int CARTYPE_MONDEO_LO = 4;
    public static final int CARTYPE_MX3_HI = 2790;
    public static final int CARTYPE_MX3_LO = 2780;
    public static final int CARTYPE_MX6_HI = 8600;
    public static final int CARTYPE_MX6_LO = 8500;
    public static final int CARTYPE_Mondeo_Low_low = 68;
    public static final int CARTYPE_Mondeo_zhisheng_HI = 69;
    public static final int CARTYPE_Mondeo_zhisheng_LO = 70;
    public static final int CARTYPE_NADU = 4570;
    public static final int CARTYPE_NAVARA_RICHAN = 188;
    public static final int CARTYPE_NETA = 4880;
    public static final int CARTYPE_NEWKAIYUE = 308;
    public static final int CARTYPE_NEZHA_AYA = 347;
    public static final int CARTYPE_NISSAN_370Z = 293;
    public static final int CARTYPE_NISSAN_GTR = 338;
    public static final int CARTYPE_NISSAN_PATHFINDER = 251;
    public static final int CARTYPE_NISSAN_S15_PALADIN = 352;
    public static final int CARTYPE_NONE = 0;
    public static final int CARTYPE_Nazhijie_U3_HI = 1610;
    public static final int CARTYPE_Nazhijie_U3_LO = 1600;
    public static final int CARTYPE_OLD_BADAO_LO_HI = 167;
    public static final int CARTYPE_OLD_BADAO_LO_LO = 166;
    public static final int CARTYPE_OLD_F150 = 330;
    public static final int CARTYPE_OLD_HUANGGUAN_HI = 175;
    public static final int CARTYPE_OLD_HUANGGUAN_HI_ADMIN = 157;
    public static final int CARTYPE_OLD_HUANGGUAN_HI_LEFT = 158;
    public static final int CARTYPE_OLD_HUANGGUAN_HI_RIGHT = 148;
    public static final int CARTYPE_OLD_HUANGGUAN_LO = 174;
    public static final int CARTYPE_OLD_TEANA_HI = 197;
    public static final int CARTYPE_OLD_TEANA_LO = 196;
    public static final int CARTYPE_OLD_TIANLAI = 187;
    public static final int CARTYPE_OPEL = 263;
    public static final int CARTYPE_OULANDE2008_HI = 144;
    public static final int CARTYPE_OULANDE2008_LO = 143;
    public static final int CARTYPE_OULANDE_NEW_HI = 146;
    public static final int CARTYPE_OULANDE_NEW_LO = 145;
    public static final int CARTYPE_PAJIELUO_HI = 127;
    public static final int CARTYPE_PAJIELUO_LO = 126;
    public static final int CARTYPE_PAJIELUO_SPORT = 198;
    public static final int CARTYPE_PAJIELUO_SPORT_HI = 199;
    public static final int CARTYPE_PRADO18_HI = 25;
    public static final int CARTYPE_PRADO18_LO = 24;
    public static final int CARTYPE_Polo2016_HI = 320;
    public static final int CARTYPE_Polo2016_LO = 319;
    public static final int CARTYPE_QIDA = 317;
    public static final int CARTYPE_QIDA_LO = 2410;
    public static final int CARTYPE_QINGLING = 4040;
    public static final int CARTYPE_QX30_HI = 2920;
    public static final int CARTYPE_QX30_LO = 2910;
    public static final int CARTYPE_Qashqai_HI = 54;
    public static final int CARTYPE_Qashqai_LOW = 53;
    public static final int CARTYPE_RAM1500 = 273;
    public static final int CARTYPE_RAV4 = 180;
    public static final int CARTYPE_RAV4_2012 = 297;
    public static final int CARTYPE_RENAULT_CLIO = 281;
    public static final int CARTYPE_RICHAN_TUDA = 219;
    public static final int CARTYPE_RONGWEIRX5 = 334;
    public static final int CARTYPE_RONGWEIW5_HI = 1280;
    public static final int CARTYPE_RONGWEIW5_LO = 1270;
    public static final int CARTYPE_RUIHU5 = 3750;
    public static final int CARTYPE_RUIQI_7 = 351;
    public static final int CARTYPE_RUIZHI_OLD = 147;
    public static final int CARTYPE_SDF_HI = 2400;
    public static final int CARTYPE_SDF_LO = 2390;
    public static final int CARTYPE_SENBAOX65_HI = 1980;
    public static final int CARTYPE_SENBAOX65_LO = 1970;
    public static final int CARTYPE_SENLINREN_HI = 100;
    public static final int CARTYPE_SENLINREN_LO = 99;
    public static final int CARTYPE_SHIFENG = 3440;
    public static final int CARTYPE_SILVERADO_LO = 220;
    public static final int CARTYPE_SILVERADO_NEW_22 = 349;
    public static final int CARTYPE_SIYU_2017_LO = 324;
    public static final int CARTYPE_SLS2007_HI = 95;
    public static final int CARTYPE_SLS2007_LO = 94;
    public static final int CARTYPE_SLS_HI = 89;
    public static final int CARTYPE_SLS_LO = 88;
    public static final int CARTYPE_SR7_HI = 7700;
    public static final int CARTYPE_SR7_LO = 7600;
    public static final int CARTYPE_SRX_2008_HI = 1470;
    public static final int CARTYPE_SRX_2008_LO = 1460;
    public static final int CARTYPE_SUBARU_WRX = 333;
    public static final int CARTYPE_SUBARU_XV = 244;
    public static final int CARTYPE_SUTENG_HI = 129;
    public static final int CARTYPE_SUTENG_LO = 128;
    public static final int CARTYPE_Sail3 = 5000;
    public static final int CARTYPE_SenyaR7_HI = 1120;
    public static final int CARTYPE_SenyaR7_LO = 1110;
    public static final int CARTYPE_Siyu2016_HI = 87;
    public static final int CARTYPE_Siyu2016_LO = 86;
    public static final int CARTYPE_Siyu2016_MID = 323;
    public static final int CARTYPE_Siyu_HI = 56;
    public static final int CARTYPE_Siyu_LO = 55;
    public static final int CARTYPE_Sonata8_LO = 60;
    public static final int CARTYPE_T70 = 2480;
    public static final int CARTYPE_TAHOE = 224;
    public static final int CARTYPE_TALISMAN_HI = 3740;
    public static final int CARTYPE_TALISMAN_LO = 3730;
    public static final int CARTYPE_TANJIEZHE_HI = 135;
    public static final int CARTYPE_TANJIEZHE_LO = 134;
    public static final int CARTYPE_TANTU_HI = 137;
    public static final int CARTYPE_TANTU_HI_HI = 138;
    public static final int CARTYPE_TANTU_LO = 136;
    public static final int CARTYPE_TITAN = 254;
    public static final int CARTYPE_TOYATA_4RUNNER = 72;
    public static final int CARTYPE_TOYOTA_ALPHA_HI = 243;
    public static final int CARTYPE_TOYOTA_ALPHA_LO = 242;
    public static final int CARTYPE_TOYOTA_AVANZA = 267;
    public static final int CARTYPE_TOYOTA_BZ3 = 348;
    public static final int CARTYPE_TOYOTA_FORTUNE_HI = 193;
    public static final int CARTYPE_TOYOTA_FORTUNE_LO = 192;
    public static final int CARTYPE_TOYOTA_HARRIER = 222;
    public static final int CARTYPE_TOYOTA_HILUX = 4890;
    public static final int CARTYPE_TOYOTA_KAIRUI_PERSON = 239;
    public static final int CARTYPE_TOYOTA_LC100 = 269;
    public static final int CARTYPE_TOYOTA_TACOMA = 277;
    public static final int CARTYPE_TOYOTA_TUNDRA_HI = 234;
    public static final int CARTYPE_TOYOTA_TUNDRA_LO = 233;
    public static final int CARTYPE_TUCSON = 303;
    public static final int CARTYPE_TUGUAN_HI = 112;
    public static final int CARTYPE_TUGUAN_LO = 111;
    public static final int CARTYPE_TULE_HI = 179;
    public static final int CARTYPE_TULE_LO = 178;
    public static final int CARTYPE_T_HI = 3060;
    public static final int CARTYPE_Tianlai_HI = 27;
    public static final int CARTYPE_Tianlai_LO = 26;
    public static final int CARTYPE_U6_HI = 83;
    public static final int CARTYPE_U6_LO = 82;
    public static final int CARTYPE_VERACRUZ = 275;
    public static final int CARTYPE_VINFAST = 274;
    public static final int CARTYPE_VW_CC_HI = 132;
    public static final int CARTYPE_VW_CC_LO = 131;
    public static final int CARTYPE_VW_T6 = 217;
    public static final int CARTYPE_VW_TURUI_HI = 142;
    public static final int CARTYPE_VW_TURUI_LO = 141;
    public static final int CARTYPE_WEILANG_HI = 177;
    public static final int CARTYPE_WEILANG_LO = 176;
    public static final int CARTYPE_WEIWANG_MX30_HI = 2200;
    public static final int CARTYPE_WEIWANG_MX30_LO = 2190;
    public static final int CARTYPE_X1 = 3130;
    public static final int CARTYPE_XIANDAI_IX25 = 304;
    public static final int CARTYPE_XIANDAI_IX35 = 123;
    public static final int CARTYPE_XIANDAI_IX35_2018 = 215;
    public static final int CARTYPE_XIANDAI_IX35_LO = 2680;
    public static final int CARTYPE_XIANDAI_IX45 = 203;
    public static final int CARTYPE_XIANDAI_IX45_HI = 204;
    public static final int CARTYPE_XIMA = 329;
    public static final int CARTYPE_XS2XJ_8A = 4400;
    public static final int CARTYPE_XS4XJ_8A = 4700;
    public static final int CARTYPE_XSK9_8A = 4660;
    public static final int CARTYPE_X_TRAIL_T30 = 283;
    public static final int CARTYPE_Xtrail_HI = 29;
    public static final int CARTYPE_Xtrail_LOW = 28;
    public static final int CARTYPE_Xtrail_LOW_LOW = 186;
    public static final int CARTYPE_Xtrail_OLD = 300;
    public static final int CARTYPE_Xuanyi_HI = 65;
    public static final int CARTYPE_Xuanyi_HI_NEW = 79;
    public static final int CARTYPE_Xuanyi_LO = 64;
    public static final int CARTYPE_Xuanyi_LO_NEW = 78;
    public static final int CARTYPE_YAGE7 = 305;
    public static final int CARTYPE_YIDONG = 316;
    public static final int CARTYPE_YIDONG_LO = 2370;
    public static final int CARTYPE_YUSHENG_S350_2016 = 3770;
    public static final int CARTYPE_Yema_Mid = 163;
    public static final int CARTYPE_Yuedong_HI = 7300;
    public static final int CARTYPE_Yuedong_LO = 7200;
    public static final int CARTYPE_ZHIDIAN_X301 = 4940;
    public static final int CARTYPE_ZHIPAO = 150;
    public static final int CARTYPE_ZHV3 = 3310;
    public static final int CARTYPE_airuize5 = 7800;
    public static final int CARTYPE_baojun630_1376 = 3800;
    public static final int CARTYPE_beiqishenbaod50_1376 = 4200;
    public static final int CARTYPE_biekekaiyue_1376 = 63;
    public static final int CARTYPE_biekelaoyinglang_1376 = 107;
    public static final int CARTYPE_biekelaoyinglang_LO = 108;
    public static final int CARTYPE_kewozi = 307;
    public static final int CARTYPE_kewozi_HI = 1530;
    public static final int CARTYPE_ruihu_1376 = 3900;
    public static final int CARTYPE_ruizhi = 44;
    public static final int CARTYPE_sonata8_1376 = 76;
    public static final int CARTYPE_sonata8_HI_HI = 77;
    public static final int CARTYPE_yema = 45;
    public static final int CARTYPE_yema_HI = 46;
    public static final int CARTYPE_yinglang_HI_NEW = 110;
    public static final int CARTYPE_yinglang_LO_NEW = 109;
    public static final String CAR_AIR_ATDATA = "EventUtils.CAR_AIR_ATDATA";
    public static final String CAR_AIR_DATA = "EventUtils.CAR_AIR_DATA";
    public static final byte CAR_AIR_KEY_AC = 8;
    public static final byte CAR_AIR_KEY_AC_MAX = 9;
    public static final byte CAR_AIR_KEY_AQS = 14;
    public static final byte CAR_AIR_KEY_AUTO = 7;
    public static final byte CAR_AIR_KEY_AUTO_REAR = 101;
    public static final byte CAR_AIR_KEY_BTN_BAIDONG = 48;
    public static final byte CAR_AIR_KEY_BTN_ECO = 40;
    public static final byte CAR_AIR_KEY_BTN_FRONT_AIR = 39;
    public static final byte CAR_AIR_KEY_BTN_FWND_WIPER_HEAT = 43;
    public static final byte CAR_AIR_KEY_BTN_ION = 47;
    public static final byte CAR_AIR_KEY_BTN_MANICON_REAR = 104;
    public static final byte CAR_AIR_KEY_BTN_MANICON_RIGHT = 46;
    public static final byte CAR_AIR_KEY_BTN_NANOE = 42;
    public static final byte CAR_AIR_KEY_BTN_REARHI_LO = 45;
    public static final byte CAR_AIR_KEY_BTN_REARVIEW_MIRROR_HOT = 44;
    public static final byte CAR_AIR_KEY_BTN_REAR_AIR = 38;
    public static final byte CAR_AIR_KEY_DOOR_LOCK = 36;
    public static final byte CAR_AIR_KEY_DUAL = 10;
    public static final byte CAR_AIR_KEY_ESP = 35;
    public static final byte CAR_AIR_KEY_FAN_ADD = 1;
    public static final byte CAR_AIR_KEY_FAN_ADD_REAR = 28;
    public static final byte CAR_AIR_KEY_FAN_DOWN = 24;
    public static final byte CAR_AIR_KEY_FAN_DOWN_REAR = 103;
    public static final byte CAR_AIR_KEY_FAN_MID = 23;
    public static final byte CAR_AIR_KEY_FAN_MID_DOWN = 27;
    public static final byte CAR_AIR_KEY_FAN_MID_REAR = 102;
    public static final byte CAR_AIR_KEY_FAN_SUB = 2;
    public static final byte CAR_AIR_KEY_FAN_SUB_REAR = 29;
    public static final byte CAR_AIR_KEY_FAN_UP = 22;
    public static final byte CAR_AIR_KEY_FAN_UP_DOWN = 25;
    public static final byte CAR_AIR_KEY_FAN_UP_MID = 26;
    public static final byte CAR_AIR_KEY_FAN_UP_REAR = 105;
    public static final byte CAR_AIR_KEY_FRONT_CONTROL_TXT_SHOW = 121;
    public static final byte CAR_AIR_KEY_FWndMaxDefrost = 15;
    public static final byte CAR_AIR_KEY_HUAFEN = 34;
    public static final byte CAR_AIR_KEY_INNER_LOOP = 12;
    public static final byte CAR_AIR_KEY_LEFT_SEAT_BACK_HOT = 51;
    public static final byte CAR_AIR_KEY_LEFT_SEAT_COLD = 17;
    public static final byte CAR_AIR_KEY_LEFT_SEAT_HOT = 18;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_ADD = 3;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_ADD_REAR = 30;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_SUB = 4;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_SUB_REAR = 31;
    public static final byte CAR_AIR_KEY_MODE = 21;
    public static final byte CAR_AIR_KEY_MODE_ADD = 122;
    public static final byte CAR_AIR_KEY_MODE_SUB = 123;
    public static final byte CAR_AIR_KEY_NONE = -1;
    public static final byte CAR_AIR_KEY_OUT_LOOP = 13;
    public static final byte CAR_AIR_KEY_POWER = 0;
    public static final byte CAR_AIR_KEY_POWER_REAR = 100;
    public static final byte CAR_AIR_KEY_REAR = 11;
    public static final byte CAR_AIR_KEY_REAR_AIR_SHOW = 120;
    public static final byte CAR_AIR_KEY_REAR_LOCK = 49;
    public static final byte CAR_AIR_KEY_REAR_REAR_LOCK = 50;
    public static final byte CAR_AIR_KEY_REST = 54;
    public static final byte CAR_AIR_KEY_RIGHT_AUTO = 55;
    public static final byte CAR_AIR_KEY_RIGHT_FAN_ADD = 57;
    public static final byte CAR_AIR_KEY_RIGHT_FAN_DOWN = 61;
    public static final byte CAR_AIR_KEY_RIGHT_FAN_MID = 60;
    public static final byte CAR_AIR_KEY_RIGHT_FAN_SUB = 58;
    public static final byte CAR_AIR_KEY_RIGHT_FAN_UP = 59;
    public static final byte CAR_AIR_KEY_RIGHT_POWER = 56;
    public static final byte CAR_AIR_KEY_RIGHT_SEAT_BACK_HOT = 52;
    public static final byte CAR_AIR_KEY_RIGHT_SEAT_COLD = 19;
    public static final byte CAR_AIR_KEY_RIGHT_SEAT_HOT = 20;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_ADD = 5;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_ADD_REAR = 32;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_SUB = 6;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_SUB_REAR = 33;
    public static final byte CAR_AIR_KEY_RWndMaxDefrost = 16;
    public static final byte CAR_AIR_KEY_R_UP_WND = 53;
    public static final byte CAR_AIR_KEY_SYNC = 62;
    public static final byte CAR_AIR_KEY_WHEET_HOT = 37;
    public static final String CAR_AMPLIFIER_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_AMPLIFIER_EVT";
    public static final String CAR_AMPLIFIER_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_AMPLIFIER_EVT_TRA";
    public static final String CAR_AUTOMATIC_PARKING = "Car_automatic_parking";
    public static final String CAR_AUTOMATIC_PARKING_INFO = "Car_automatic_parking_info";
    public static final String CAR_BASIC_DATA = "EventUtils.CAR_BASIC_DATA";
    public static final String CAR_CAN_CUSFUEL_PAJERO_DATA = "EventUtils.CAR_CAN_CUSFUEL_PAJERO_DATA";
    public static final String CAR_CAN_DATA = "EventUtils.CAR_CAN_DATA";
    public static final String CAR_CAN_LANDROVER_DISPLAY_DATA = "EventUtils.CAR_CAN_LANDROVER_DISPLAY_DATA";
    public static final String CAR_CAN_LANDROVER_DISPLAY_INFO = "com.szchoiceway.eventcenter.EventUtils.CAR_CAN_LANDROVER_DISPLAY_INFO";
    public static final String CAR_DOOR_DATA = "EventUtils.CAR_DOOR_DATA";
    public static final String CAR_GUANDAO_SET = "EventUtils.CAR_GUANDAO_SET";
    public static final byte CAR_KEY_BACK = 10;
    public static final byte CAR_KEY_FAV = 3;
    public static final byte CAR_KEY_HOME = 2;
    public static final byte CAR_KEY_L_TUNE_L = 11;
    public static final byte CAR_KEY_L_TUNE_R = 12;
    public static final byte CAR_KEY_MEDIA = 8;
    public static final byte CAR_KEY_MENU = 6;
    public static final byte CAR_KEY_NEXT = 5;
    public static final byte CAR_KEY_NONE = 0;
    public static final byte CAR_KEY_PHONE = 7;
    public static final byte CAR_KEY_POWER = 1;
    public static final byte CAR_KEY_PREV = 4;
    public static final byte CAR_KEY_RADIO = 9;
    public static final byte CAR_KEY_R_TUNE_L = 13;
    public static final byte CAR_KEY_R_TUNE_R = 14;
    public static final byte CAR_KEY_SWITCH_CAM = 34;
    public static final String CAR_LIGHT_STATE = "com.szchoiceway.eventcenter.EventUtils.CAR_LIGHT_STATE";
    public static final String CAR_LIGHT_STATE_LEFT = "com.szchoiceway.eventcenter.EventUtils.CAR_LIGHT_STATE_LEFT";
    public static final String CAR_LIGHT_STATE_RIGHT = "com.szchoiceway.eventcenter.EventUtils.CAR_LIGHT_STATE_RIGHT";
    public static final String CAR_MAIN_VOL_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_MAIN_VOL_EVT";
    public static final String CAR_MAIN_VOL_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_MAIN_VOL_EVT_TRA";
    public static final String CAR_MAIN_VOL_MAX_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_MAIN_VOL_MAX_EVT_TRA";
    public static final byte CAR_PORSCHE_KEY_BACK = 17;
    public static final byte CAR_PORSCHE_KEY_CAR = 7;
    public static final byte CAR_PORSCHE_KEY_ENTER = 16;
    public static final byte CAR_PORSCHE_KEY_HOME = 8;
    public static final byte CAR_PORSCHE_KEY_L_TUNE_L = 11;
    public static final byte CAR_PORSCHE_KEY_L_TUNE_R = 12;
    public static final byte CAR_PORSCHE_KEY_MAP = 4;
    public static final byte CAR_PORSCHE_KEY_MEDIA = 2;
    public static final byte CAR_PORSCHE_KEY_MUTE = 13;
    public static final byte CAR_PORSCHE_KEY_NAVI = 3;
    public static final byte CAR_PORSCHE_KEY_NEXT = 10;
    public static final byte CAR_PORSCHE_KEY_NONE = 0;
    public static final byte CAR_PORSCHE_KEY_OPT = 18;
    public static final byte CAR_PORSCHE_KEY_PHONE = 6;
    public static final byte CAR_PORSCHE_KEY_POWER = 19;
    public static final byte CAR_PORSCHE_KEY_PREV = 9;
    public static final byte CAR_PORSCHE_KEY_RADIO = 1;
    public static final byte CAR_PORSCHE_KEY_R_TUNE_L = 14;
    public static final byte CAR_PORSCHE_KEY_R_TUNE_R = 15;
    public static final byte CAR_PORSCHE_KEY_SOURCE = 5;
    public static final String CAR_RADAR_BEEP_EVT_TRA = "EventUtils.CAR_RADAR_BEEP_EVT_TRA";
    public static final String CAR_RADAR_STATE_EVT_TRA = "EventUtils.CAR_RADAR_STATE_EVT_TRA";
    public static final String CAR_RICHAN_QIJUN19_360_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_RICHAN_QIJUN19_360_EVT";
    public static final String CAR_RICHAN_QIJUN19_360_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_RICHAN_QIJUN19_360_EVT_TRA";
    public static final String CAR_RIGHT_SIGH_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_RIGHT_SIGH_EVT";
    public static final String CAR_RIGHT_SIGH_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_RIGHT_SIGH_EVT_TRA";
    public static final String CAR_SET_RADAR_SWITCH_STATE_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_SET_RADAR_SWITCH_STATE_EVT";
    public static final String CAR_STATE_INFO = "EScom.szchoiceway.canbus.CS75.Cs75AirPannelService.CAR_STATE_INFO";
    public static final String CAR_TULE_AVM_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_AVM_EVT";
    public static final String CAR_TULE_AVM_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_AVM_EVT_TRA";
    public static final String CAR_TULE_XFY360_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_XFY360_EVT";
    public static final String CAR_TULE_XFY360_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_XFY360_EVT_TRA";
    public static final String CHRYSLER_SET_CLASS_NAME = "com.szchoiceway.canbus.Chrysler.Chrysler300CSetActivity";
    public static final byte CMD_ARM_SEND_PASSWORD = 30;
    public static final byte CMD_ARM_SYS_RTC_TIME = 19;
    public static final byte CMD_BACK_RADAR = 34;
    public static final byte CMD_BAL_FAD_VAL = 122;
    public static final byte CMD_BEEP = 6;
    public static final byte CMD_BMT_VAL = 118;
    public static final byte CMD_BREAK_STATE = 28;
    public static final byte CMD_BT_STATE = 11;
    public static final byte CMD_CAMRY_CAN_BAIC_INFO = 36;
    public static final byte CMD_CAMRY_CAN_CURRENT_TRIP = 34;
    public static final byte CMD_CAMRY_CAN_HISTORY_TRIP = 35;
    public static final byte CMD_CAMRY_CAN_MIN_TRIP = 39;
    public static final byte CMD_CAMRY_CAN_TPMS_STATUS = 37;
    public static final byte CMD_CAMRY_CAN_TRIP_INFO = 33;
    public static final byte CMD_CAMRY_CAN_VEHICLE_SETTINGS = 38;
    public static final byte CMD_CANBUS_ADDRESS = 13;
    public static final byte CMD_CANBUS_ALL_ADD = -91;
    public static final byte CMD_CAN_AIR = -96;
    public static final byte CMD_CAR_AIR = 33;
    public static final byte CMD_CAR_INFO = -76;
    public static final byte CMD_CRV_SIYU_COMPASS_STATUS = -46;
    public static final byte CMD_CRV_SIYU_MEDIA_STATUS = 33;
    public static final byte CMD_CRV_SIYU_TIME_STATUS = -47;
    public static final byte CMD_DISC_AUTO_IN = -126;
    public static final byte CMD_DSP_TYTE = 119;
    public static final byte CMD_DVD_FLIE_TYPE = 18;
    public static final byte CMD_DVD_RESET = 22;
    public static final byte CMD_FACTORY_SET = 15;
    public static final byte CMD_FM_EVENT = 115;
    public static final byte CMD_FM_KEY = 2;
    public static final byte CMD_FREQ_SEL = -128;
    public static final byte CMD_GPS_SOUND_TYPE = 20;
    public static final byte CMD_HEAD_RADAR = 35;
    public static final byte CMD_KEY_AD = 126;
    public static final byte CMD_KEY_EVENT = 114;
    public static final byte CMD_LOUD_NESS = 21;
    public static final byte CMD_LOUND = 123;
    public static final byte CMD_MAIN_VOL = 121;
    public static final byte CMD_MCU_CONTROL_BLACK_SCREEN = -124;
    public static final byte CMD_MCU_INIT = 124;
    public static final byte CMD_MCU_SEND_PASSWORD = -123;
    public static final byte CMD_MCU_UPGRADE = 14;
    public static final byte CMD_MODE = 1;
    public static final byte CMD_MODE_ASK = 112;
    public static final byte CMD_MODE_POWERON = -127;
    public static final byte CMD_MUTE = 120;
    public static final byte CMD_NOTIFY_MCU_GPSMODE = 39;
    public static final byte CMD_PLAY_STATE = 25;
    public static final byte CMD_RADIO_ONOFF = 125;
    public static final byte CMD_SEND_8825_VALUE = 35;
    public static final byte CMD_SEND_ATA = 48;
    public static final byte CMD_SEND_AUDIO_VALUE = 34;
    public static final byte CMD_SEND_BLACK_SCREEN = 31;
    public static final byte CMD_SEND_DIM = 36;
    public static final byte CMD_SEND_GPS_VOL = 38;
    public static final byte CMD_SEND_IR_KEY = 65;
    public static final byte CMD_SEND_KEY_MUTE = 17;
    public static final byte CMD_SEND_NOTIFY_HAS_RADAR_SIGNAL = 41;
    public static final byte CMD_SEND_PHONE_NUM = 60;
    public static final byte CMD_SEND_RADA = 40;
    public static final byte CMD_SEND_STUDY_KEY_FLAG = -120;
    public static final byte CMD_SEND_TALK_TIME = 61;
    public static final byte CMD_SEND_TPMS_DATA = 37;
    public static final byte CMD_SEND_WARING = 72;
    public static final byte CMD_SET_FM_FREQ = 12;
    public static final byte CMD_SET_MUTE = 10;
    public static final byte CMD_SWITCH_DVD_IPOD_COM = 23;
    public static final byte CMD_SWITCH_MODE_SND = 24;
    public static final byte CMD_SYS_EQ = 9;
    public static final byte CMD_SYS_EVENT = 113;
    public static final byte CMD_SYS_KEY = 8;
    public static final byte CMD_SYS_RTC_TIME = -125;
    public static final byte CMD_SYS_SET = 5;
    public static final byte CMD_TOUCH_BTN_KEY = 27;
    public static final byte CMD_TOUCH_POS = 4;
    public static final byte CMD_TV_EVENT = 117;
    public static final byte CMD_TV_KEY = 3;
    public static final byte CMD_UPGRADE_ACK = 127;
    public static final byte CMD_VIDEO_FORMAT = 26;
    public static final byte CMD_WHEEL = 7;
    public static final byte CMD_WHEEL_STATE = 116;
    public static final byte CMD_send_car_sub_type = 78;
    public static final byte CROWN_AIR_AC = 16;
    public static final byte CROWN_AIR_AC_MAX = 39;
    public static final byte CROWN_AIR_AUTO = 2;
    public static final byte CROWN_AIR_CAR_INNER_LOOP = 35;
    public static final byte CROWN_AIR_CAR_LOOP = 35;
    public static final byte CROWN_AIR_CAR_OUTSIDE_LOOP = 6;
    public static final byte CROWN_AIR_CLIMATE = 7;
    public static final byte CROWN_AIR_DUAL = 8;
    public static final byte CROWN_AIR_FAN_LVL1 = 22;
    public static final byte CROWN_AIR_FAN_LVL2 = 23;
    public static final byte CROWN_AIR_FAN_LVL3 = 24;
    public static final byte CROWN_AIR_FAN_LVL4 = 25;
    public static final byte CROWN_AIR_FAN_LVL5 = 26;
    public static final byte CROWN_AIR_FAN_LVL6 = 27;
    public static final byte CROWN_AIR_FAN_LVL7 = 28;
    public static final byte CROWN_AIR_FAN_SPEED_ADD = 20;
    public static final byte CROWN_AIR_FAN_SPEED_SUB = 21;
    public static final byte CROWN_AIR_FWND_DEFROST = 3;
    public static final byte CROWN_AIR_FWND_MAX_DEFROST = 38;
    public static final byte CROWN_AIR_HUA_FEN = 15;
    public static final byte CROWN_AIR_L_SET_COLD = 45;
    public static final byte CROWN_AIR_L_SET_HOT = 13;
    public static final byte CROWN_AIR_L_TEMP_ADD = 9;
    public static final byte CROWN_AIR_L_TEMP_SUB = 10;
    public static final byte CROWN_AIR_MODE = 17;
    public static final byte CROWN_AIR_MODE_SU = 42;
    public static final byte CROWN_AIR_MODE_SUB = 36;
    public static final byte CROWN_AIR_NONE = 0;
    public static final byte CROWN_AIR_OFF = 19;
    public static final byte CROWN_AIR_ON = 18;
    public static final byte CROWN_AIR_POWER = 1;
    public static final byte CROWN_AIR_REAR_LOCK = 37;
    public static final byte CROWN_AIR_RWND_HOT = 4;
    public static final byte CROWN_AIR_R_SET_COLD = 46;
    public static final byte CROWN_AIR_R_SET_HOT = 14;
    public static final byte CROWN_AIR_R_TEMP_ADD = 11;
    public static final byte CROWN_AIR_R_TEMP_SUB = 12;
    public static final byte CROWN_AIR_WHEEL_HOT = 61;
    public static final byte CROWN_AIR_WIND_DOWN = 31;
    public static final byte CROWN_AIR_WIND_MID = 29;
    public static final byte CROWN_AIR_WIND_MID_DOWN = 30;
    public static final byte CROWN_AIR_WIND_UP_DOWN = 32;
    public static final byte CROWN_AIR_WIND_UP_MID = 34;
    public static final byte CROWN_AIR_WIND_UP_MID_DOWN = 33;
    public static final String CRUZE_OLD_CONSOLE_AMBIENTLIGHT_CLASS_NAME = "com.szchoiceway.canbus.GMOld.GM_AmbientLight_MainActivity";
    public static final String CRUZE_OLD_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.GMOld.GM_CarInfor_MainActivity";
    public static final String CRUZE_OLD_CONSOLE_SET_CLASS_NAME = "com.szchoiceway.canbus.GMOld.GM_Car_Set_MainActivity";
    public static final String CS75_CAR_SET_INFO = "CS75_CAR_SET_INFO";
    public static final String CS75_CAR_SET_INFO_CMD = "CS75_CAR_SET_INFO_CMD";
    public static final String CS75_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.CS75.CS75ConSetActivity";
    public static final String CS75_NAVI_INFO = "cs75_navi_info";
    public static final String CS75_NAVI_INFO_CMD = "cs75_navi_info_cmd";
    public static final String CUSP_F150_SET_CLASS_NAME = "com.szchoiceway.canbus.M650.F150AmpActivity";
    public static final int CarBaojun730_RZC = 2100;
    public static final int CarMazida6 = 3610;
    public static final int CarTYPE_ACCORD_L_Daojun = 58;
    public static final int CarTYPE_MALIBU_H = 49;
    public static final int CarTYPE_MALIBU_L = 50;
    public static final int CarTYPE_MALIBU_XL_HI = 140;
    public static final int CarTYPE_MALIBU_XL_LO = 139;
    public static final int CarXT5_HI = 3470;
    public static final int CarXT5_LO = 3460;
    public static final String DAOQI_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Jeep.DaqieSetActivity";
    public static final String DAOQI_CONSOLE_CLASS_NAME_XFY = "com.szchoiceway.canbus.FengTian.DaQieSetActivity";
    public static final String DASAUTO_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.DaZhong.DasAutoConsoleActivity";
    public static final String DVR_MODE_CLASS_NAME = "com.szchoiceway.navigation.DVRActivity";
    public static final String DVR_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final int EVENT_BACKCAR_END = 4100;
    public static final int EVENT_BACKCAR_START = 4099;
    public static final int EVENT_BT_EVENT = 4101;
    public static final int EVENT_KEY_EVENT = 4098;
    public static final int EVENT_MODE_CHANGE = 4097;
    public static final String EVENT_SERVICE_NAME = "com.szchoiceway.eventcenter.EventService";
    public static final int EVENT_START = 4096;
    public static final int EVENT_WNDINTOP_EVENT = 4102;
    public static final String EXIT_MUSIC_PLAYER_MODE = "com.szchoiceway.EXIT_MUSIC_PLAYER_MODE";
    public static final String EXIT_VIDEO_PLAYER_MODE = "com.szchoiceway.EXIT_VIDEO_PLAYER_MODE";
    public static final String EXPLORER_MODE_CLASS_NAME = "com.ucweb.activity.MainActivity";
    public static final String EXPLORER_MODE_CLASS_NAME_NEW = "com.UCMobile.main.UCMobile";
    public static final String EXPLORER_MODE_PACKAGE_NAME = "com.uc.browser.hd";
    public static final String EXTRA_AIR_VOICE = "AirVoiceKeyWord";
    public static final String EXTRA_AIR_VOICE_PARAM = "AirVoiceParam";
    public static final String EXTRA_DASHBOARDINFO = "Extra_DashboardInfo";
    public static final String EXTRA_FL_TPMS_DATA = "FL_TPMS_DATA";
    public static final String EXTRA_FR_TPMS_DATA = "FR_TPMS_DATA";
    public static final String EXTRA_HOST_KEY = "HostKeyWord";
    public static final String EXTRA_HOST_MAIN_VOL = "HostMainVol";
    public static final String EXTRA_HOST_STATUS_KEY = "HostKeyStatus";
    public static final String EXTRA_Oil_Param = "Oil_Param";
    public static final String EXTRA_Outside_Temp_Param = "Outside_Temp_Param";
    public static final String EXTRA_RL_TPMS_DATA = "RL_TPMS_DATA";
    public static final String EXTRA_RR_TPMS_DATA = "RR_TPMS_DATA";
    public static final String EXTRA_Range_Param = "Range_Param";
    public static final String EXTRA_VOICE_KEY_WORD = "VoiceKeyWord";
    public static final String EXTRA_VOICE_PARAM = "VoiceParam";
    public static final String EXTRA_WaterTemp_Param = "WaterTemp_Param";
    public static final String F150_CAR_SET = "F150_CAR_SET_INFO";
    public static final String F150_CAR_SET_INFO = "EventUtils.F150_CAR_SET_INFO";
    public static final String F150_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FocusCanbus.FordF150Activity";
    public static final String FILE_MANAGER_CLASS_NAME = "com.estrongs.android.pop.view.FileExplorerActivity";
    public static final String FILE_MANAGER_PACKAGE_NAME = "com.estrongs.android.pop";
    public static final int FM_BAND_NUM = 1;
    public static final int FM_CURR_FREQ = 3;
    public static final int FM_FREQ_LIST = 4;
    public static final int FM_PS_NAME = 6;
    public static final int FM_PTY_TYPE = 5;
    public static final int FM_REFRESH_UI = 255;
    public static final int FM_STATE = 0;
    public static final int FM_TUNER_NUM = 2;
    public static final String FOCUS_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FocusCanbus.FocusMainActivity";
    public static final String FOCUS_CONSOLE_RADIO_CLASS_NAME = "com.szchoiceway.canbus.FocusCanbus.FocusRadioActivity";
    public static final String GMC_AMP_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.M650.GMCAmpActivity";
    public static final String GOLF7_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.DaZhong.Golf7MainActivity";
    public static final String GS4_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.GS4.GS4SetActivity";
    public static final String GTR_DASHBOARD_INFOR_DATA = "EventUtils.GTR_DASHBOARD_INFOR_DATA";
    public static final String GUANDAO_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Bentian.GuanDaoSetActivity";
    public static final String H6_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Haval.H6SetActivity";
    public static final String H6_GOMGFAMG_CLASS_NAME = "com.szchoiceway.canbus.Haval.XIMAActivity";
    public static final int HANDLER_CAN_KEY_EVENT = 247;
    public static final int HANDLER_CAN_VOL_EVENT = 245;
    public static final int HANDLER_CAR_AUX_EVENT = 242;
    public static final int HANDLER_QUIT = 256;
    public static final int HANDLER_REFRESH_CAN_INFOR = 236;
    public static final String HBCP_EVT_AV_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_AV_STATUS";
    public static final String HBCP_EVT_CONTACT_ADDRESS = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_ADDRESS";
    public static final String HBCP_EVT_CONTACT_NAME = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_NAME";
    public static final String HBCP_EVT_CONTACT_NUM = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_NUM";
    public static final String HBCP_EVT_DEVICE_NAME = "com.szchoiceway.btsuite.HBCP_EVT_DEVICE_NAME";
    public static final String HBCP_EVT_DEVICE_PINCODE = "com.szchoiceway.btsuite.HBCP_EVT_DEVICE_PINCODE";
    public static final String HBCP_EVT_HIDE_ACTIVITY = "com.szchoiceway.btsuite.HBCP_EVT_MAIN_HIDE";
    public static final String HBCP_EVT_HSHF_GET_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_HSHF_GET_STATUS";
    public static final String HBCP_EVT_HSHF_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_HSHF_STATUS";
    public static final String HBCP_EVT_PAIR_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_PAIR_STATUS";
    public static final String HBCP_EVT_SPEAKING_TIME = "com.szchoiceway.btsuite.HBCP_EVT_SPEAKING_TIME";
    public static final int HBCP_STATUS_AV_CONNECTED = 3;
    public static final int HBCP_STATUS_AV_INITIALISING = 0;
    public static final int HBCP_STATUS_AV_INITIATING = 2;
    public static final int HBCP_STATUS_AV_READY = 1;
    public static final int HBCP_STATUS_AV_STREAMING = 4;
    public static final int HBCP_STATUS_HSHF_ACTIVE_CALL = 6;
    public static final int HBCP_STATUS_HSHF_CONNECTED = 3;
    public static final int HBCP_STATUS_HSHF_CONNECTING = 2;
    public static final int HBCP_STATUS_HSHF_INCOMING_CALL = 5;
    public static final int HBCP_STATUS_HSHF_INITIALISING = 0;
    public static final int HBCP_STATUS_HSHF_OUTGOING_CALL = 4;
    public static final int HBCP_STATUS_HSHF_READY = 1;
    public static final String HIDE_CAR_AIR_EVT = "com.szchoiceway.eventcenter.EventUtils.HIDE_CAR_AIR_EVT";
    public static final String INFININT_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.InfinintSetActivity";
    public static final String INTENT_EXTRA_INT_KEYNAME = "com.szchoiceway.btsuite.DATA_INT";
    public static final String INTENT_EXTRA_STR_KEYNAME = "com.szchoiceway.btsuite.DATA_STR";
    public static final String JEEP4XE_OFF_ON_INFO = "jeep4xe_off_on_info";
    public static int JEEP4XE_OFF_ON_NUM = 0;
    public static final String JEEP_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Jeep.JeepMainActivity";
    public static final String KELEOS_CAR_SET_INFO = "KELEOS_CAR_SET_INFO";
    public static final String KELEO_CAR_PAD = "EventUtils.KELEO_CAR_PAD";
    public static final String KELEO_CAR_SET = "EventUtils.KELEO_CAR_SET";
    public static final byte KEY_CLOCK = 73;
    public static final String KEY_DIRECTION = "KEY_DIRECTION";
    public static final byte KEY_PROG = 72;
    public static final byte KEY_RADIO_NEXT = 70;
    public static final byte KEY_RADIO_PREV = 71;
    public static final byte KEY_STATE_DOWN = 1;
    public static final byte KEY_STATE_KEEPDOWN = 2;
    public static final byte KEY_STATE_UP = 0;
    public static final byte KEY_TFT_CLOSE = 75;
    public static final byte KEY_TFT_OPEN = 74;
    public static final String KOLEOS_HI_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Keleos.KeleoSetActivity";
    public static final byte KSP_PORSCHE_KEY_APP = 21;
    public static final byte KSP_PORSCHE_KEY_BACK = 4;
    public static final byte KSP_PORSCHE_KEY_CAR = 11;
    public static final byte KSP_PORSCHE_KEY_DOWN = 26;
    public static final byte KSP_PORSCHE_KEY_DPT = 3;
    public static final byte KSP_PORSCHE_KEY_ENTER = 14;
    public static final byte KSP_PORSCHE_KEY_EQ = 20;
    public static final byte KSP_PORSCHE_KEY_HOME = 12;
    public static final byte KSP_PORSCHE_KEY_INFO = 19;
    public static final byte KSP_PORSCHE_KEY_LIST = 23;
    public static final byte KSP_PORSCHE_KEY_L_TUNE_L = 16;
    public static final byte KSP_PORSCHE_KEY_L_TUNE_R = 15;
    public static final byte KSP_PORSCHE_KEY_MAP = 8;
    public static final byte KSP_PORSCHE_KEY_MEDIA = 6;
    public static final byte KSP_PORSCHE_KEY_MUSIC = 28;
    public static final byte KSP_PORSCHE_KEY_MUTE = 13;
    public static final byte KSP_PORSCHE_KEY_NAVI = 7;
    public static final byte KSP_PORSCHE_KEY_NEXT = 2;
    public static final byte KSP_PORSCHE_KEY_NONE = 0;
    public static final byte KSP_PORSCHE_KEY_PHONE = 10;
    public static final byte KSP_PORSCHE_KEY_POWER = 24;
    public static final byte KSP_PORSCHE_KEY_PREV = 1;
    public static final byte KSP_PORSCHE_KEY_RADIO = 5;
    public static final byte KSP_PORSCHE_KEY_R_TUNE_L = 17;
    public static final byte KSP_PORSCHE_KEY_R_TUNE_R = 18;
    public static final byte KSP_PORSCHE_KEY_SET = 27;
    public static final byte KSP_PORSCHE_KEY_SOURCE = 9;
    public static final byte KSP_PORSCHE_KEY_UP = 25;
    public static final byte KSP_PORSCHE_KEY_VIDEO = 22;
    public static final String LANDROVER_CAN_CAR_DATA_INFO_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT";
    public static final String LANGDONG_CAR_CAN_DATA = "EventUtils.LANGDONG_CAR_CAN_DATA";
    public static final String LANGDONG_CAR_DOOR_DATA = "EventUtils.LANGDONG_CAR_DOOR_DATA";
    public static final int LOGOTYPE_2007SLS = 22;
    public static final int LOGOTYPE_2012SLS = 21;
    public static final int LOGOTYPE_2017_MAGOTAN = 28;
    public static final int LOGOTYPE_CRUZE_CCOOL = 23;
    public static final int LOGOTYPE_EXPLORER = 20;
    public static final int LOGOTYPE_FUTE_F150 = 25;
    public static final int LOGOTYPE_LINCOLN_MKC = 24;
    public static final String LZ_YEMA_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FocusCanbus.LZYemaSetActivity";
    public static final String M650KSP_OIL_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.M650.M650KspOilActivity";
    public static final String MASERATI_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.maserati.MaseratiConsoleActivity";
    public static final String MASERATI_QUATTROPORTE_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.maserati.LZMaseratiConsoleActivity";
    public static final String MAZIDA_CAR_INFO_CLASS_NAME = "com.szchoiceway.canbus.Mazida.MazidaKeyActivity";
    public static final String MAZIDA_CONSOLE_CLASS_NAME_CURFUEL = "com.szchoiceway.canbus.Mazida.MazidaConsoleActivity";
    public static final String MCU_408_CAR_STATUS = "com.szchoiceway.eventcenter.EventUtils.MCU_408_CAR_STATUS";
    public static final String MCU_408_CRUISE_SPEED = "com.szchoiceway.eventcenter.EventUtils.MCU_408_CRUISE_SPEED";
    public static final String MCU_408_INFO0 = "com.szchoiceway.eventcenter.EventUtils.MCU_408_INFO0";
    public static final String MCU_408_INFO1 = "com.szchoiceway.eventcenter.EventUtils.MCU_408_INFO1";
    public static final String MCU_408_INFO2 = "com.szchoiceway.eventcenter.EventUtils.MCU_408_INFO2";
    public static final String MCU_408_MEM_SPEED = "com.szchoiceway.eventcenter.EventUtils.MCU_408_MEM_SPEED";
    public static final String MCU_CAR_AIR_CLICK = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_AIR_CLICK";
    public static final String MCU_CAR_AIR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_AIR_INFO";
    public static final String MCU_CAR_AIR_INFO_CROWN = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_AIR_INFO_CROWN";
    public static final String MCU_CAR_AIR_INFO_CROWN_OTHER = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_AIR_INFO_CROWN_OTHER";
    public static final String MCU_CAR_CANBUS_AIR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CANBUS_AIR_INFO";
    public static final String MCU_CAR_CAN_AIR_REAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_AIR_REAR_INFO";
    public static final String MCU_CAR_CAN_CURTRIP_PAJERO_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_CURTRIP_PAJERO_INFO";
    public static final String MCU_CAR_CAN_CUSFUEL_PAJERO_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_CUSFUEL_PAJERO_INFO";
    public static final String MCU_CAR_CAN_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO";
    public static final String MCU_CAR_CAN_RADAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_RADAR_INFO";
    public static final String MCU_CAR_CAN_RADAR_INFO2 = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_RADAR_INFO2";
    public static final String MCU_CAR_DOOR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_DOOR_INFO";
    public static final String MCU_CAR_LAMP_DATA_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_LAMP_DATA_INFO";
    public static final String MCU_CAR_LAMP_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_LAMP_INFO";
    public static final String MCU_CMD_DATA = "EventUtils.MCU_CMD_DATA";
    public static final String MCU_KELEO_CAR_PAD_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_KELEO_CAR_PAD_INFO";
    public static final String MCU_KELEO_CAR_SET_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_KELEO_CAR_SET_INFO";
    public static final byte MCU_KEY_AB = 86;
    public static final byte MCU_KEY_AC = 91;
    public static final byte MCU_KEY_AIR_MODE = 106;
    public static final byte MCU_KEY_AIR_SW = 95;
    public static final byte MCU_KEY_AMS = 12;
    public static final byte MCU_KEY_ANDRIOD_EXCHANGE = 79;
    public static final byte MCU_KEY_ANDRIOD_EXT = 78;
    public static final byte MCU_KEY_ANDRIOD_HOME = 76;
    public static final byte MCU_KEY_ANDRIOD_MENU = 77;
    public static final byte MCU_KEY_ANGLE = 31;
    public static final byte MCU_KEY_APPLIST = -72;
    public static final byte MCU_KEY_APPLY = 109;
    public static final byte MCU_KEY_APS = 13;
    public static final byte MCU_KEY_AUTO = 94;
    public static final byte MCU_KEY_AUX = 105;
    public static final byte MCU_KEY_BACKLIGHT_SUB = -10;
    public static final byte MCU_KEY_BACK_CAM = -6;
    public static final byte MCU_KEY_BEEP = -15;
    public static final byte MCU_KEY_BLACK = 21;
    public static final byte MCU_KEY_BLOW_FONT = 92;
    public static final byte MCU_KEY_BLOW_MODE = -128;
    public static final byte MCU_KEY_BLOW_REVERSE = 93;
    public static final byte MCU_KEY_BND = 14;
    public static final byte MCU_KEY_BT = 59;
    public static final byte MCU_KEY_CARPLAY = -120;
    public static final byte MCU_KEY_CAR_CAM = 102;
    public static final byte MCU_KEY_CAR_Gauges = -118;
    public static final byte MCU_KEY_CAR_INDEX1 = 117;
    public static final byte MCU_KEY_CAR_INDEX2 = 118;
    public static final byte MCU_KEY_CAR_INDEX3 = 119;
    public static final byte MCU_KEY_CAR_INDEX4 = -119;
    public static final byte MCU_KEY_CAR_INDEX5 = -124;
    public static final byte MCU_KEY_CAR_INDEX6 = -123;
    public static final byte MCU_KEY_CAR_INDEX7 = -122;
    public static final byte MCU_KEY_CAR_INDEX8 = -121;
    public static final byte MCU_KEY_CAR_MEDIA = 115;
    public static final byte MCU_KEY_CLEAR = 83;
    public static final byte MCU_KEY_CMMB = 62;
    public static final byte MCU_KEY_CUSTOMIZE = 120;
    public static final byte MCU_KEY_DISP = 10;
    public static final byte MCU_KEY_DISPLAY = 32;
    public static final byte MCU_KEY_DOWN = 26;
    public static final byte MCU_KEY_DUAL = 88;
    public static final byte MCU_KEY_DVD = 57;
    public static final byte MCU_KEY_DVD_MENU = 84;
    public static final byte MCU_KEY_DVR = 111;
    public static final byte MCU_KEY_EJECT = 15;
    public static final byte MCU_KEY_ENTER = 28;
    public static final byte MCU_KEY_EQ = 51;
    public static final byte MCU_KEY_Explorer_MODE = 108;
    public static final byte MCU_KEY_FAN_ADD = 99;
    public static final byte MCU_KEY_FAN_SUB = 98;
    public static final byte MCU_KEY_FF = 7;
    public static final byte MCU_KEY_FORCE_EJECT = 56;
    public static final String MCU_KEY_FUEL_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_KEY_FUEL_INFO";
    public static final byte MCU_KEY_F_CAM = 102;
    public static final byte MCU_KEY_GOTO = 47;
    public static final byte MCU_KEY_HANGUP = 22;
    public static final byte MCU_KEY_HUD = 121;
    public static final String MCU_KEY_INFOR_ACTION = "com.szchoiceway.eventcenter.EventUtils.MCU_KEY_INFOR";
    public static final byte MCU_KEY_JING = -73;
    public static final byte MCU_KEY_LEFT = 24;
    public static final byte MCU_KEY_LEFT_TEMP_ADD = 100;
    public static final byte MCU_KEY_LEFT_TEMP_SUB = 101;
    public static final byte MCU_KEY_LOCDX = 48;
    public static final byte MCU_KEY_LOUDNESS = 82;
    public static final byte MCU_KEY_L_R = 50;
    public static final byte MCU_KEY_MAX_AC = 90;
    public static final byte MCU_KEY_MENU = 9;
    public static final byte MCU_KEY_MIDDLE_CONTROL = 114;
    public static final byte MCU_KEY_MODE = 16;
    public static final byte MCU_KEY_MOVIE = -13;
    public static final byte MCU_KEY_MP5 = 60;
    public static final byte MCU_KEY_MUSIC = -14;
    public static final byte MCU_KEY_MUTE = 17;
    public static final byte MCU_KEY_NAV = 55;
    public static final byte MCU_KEY_NEXT = 2;
    public static final byte MCU_KEY_NONE = 0;
    public static final byte MCU_KEY_NP = -12;
    public static final byte MCU_KEY_NUM0 = 36;
    public static final byte MCU_KEY_NUM1 = 37;
    public static final byte MCU_KEY_NUM10 = 46;
    public static final byte MCU_KEY_NUM1_LONG = 64;
    public static final byte MCU_KEY_NUM2 = 38;
    public static final byte MCU_KEY_NUM2_LONG = 65;
    public static final byte MCU_KEY_NUM3 = 39;
    public static final byte MCU_KEY_NUM3_LONG = 66;
    public static final byte MCU_KEY_NUM4 = 40;
    public static final byte MCU_KEY_NUM4_LONG = 67;
    public static final byte MCU_KEY_NUM5 = 41;
    public static final byte MCU_KEY_NUM5_LONG = 68;
    public static final byte MCU_KEY_NUM6 = 42;
    public static final byte MCU_KEY_NUM6_LONG = 69;
    public static final byte MCU_KEY_NUM7 = 43;
    public static final byte MCU_KEY_NUM8 = 44;
    public static final byte MCU_KEY_NUM9 = 45;
    public static final byte MCU_KEY_PAUSE = -75;
    public static final byte MCU_KEY_PHONE_APP = 110;
    public static final byte MCU_KEY_PHONE_LICK = -116;
    public static final byte MCU_KEY_PIP = -16;
    public static final byte MCU_KEY_PLAY = 4;
    public static final byte MCU_KEY_PLAYPAUSE = 6;
    public static final byte MCU_KEY_POWER = 1;
    public static final byte MCU_KEY_POWEROFF = -7;
    public static final byte MCU_KEY_POWERON = -8;
    public static final byte MCU_KEY_PREV = 3;
    public static final byte MCU_KEY_RADIO = 54;
    public static final byte MCU_KEY_RADIO_AM = -47;
    public static final byte MCU_KEY_RADIO_FM = -48;
    public static final byte MCU_KEY_RAIDO_BND = -56;
    public static final byte MCU_KEY_RANDOM = 30;
    public static final byte MCU_KEY_REP = 11;
    public static final byte MCU_KEY_REPEAT = 29;
    public static final byte MCU_KEY_RESOURCE_MANAGE = 112;
    public static final byte MCU_KEY_RETURN = 85;
    public static final byte MCU_KEY_RF = 8;
    public static final byte MCU_KEY_RIGHT = 27;
    public static final byte MCU_KEY_RIGHT_SIGH = 122;
    public static final byte MCU_KEY_RIGHT_TEMP_ADD = 96;
    public static final byte MCU_KEY_RIGHT_TEMP_SUB = 97;
    public static final byte MCU_KEY_SEARCH = 87;
    public static final byte MCU_KEY_SEEK_DN = 104;
    public static final byte MCU_KEY_SEEK_UP = 103;
    public static final byte MCU_KEY_SEL = 58;
    public static final byte MCU_KEY_SETUP = 20;
    public static final byte MCU_KEY_SHENGKONG = 116;
    public static final byte MCU_KEY_SLOW = 53;
    public static final byte MCU_KEY_SOUNDLANG = 34;
    public static final byte MCU_KEY_SPLIT_SCREEN = -117;
    public static final byte MCU_KEY_STANDBY = -9;
    public static final byte MCU_KEY_STMONO = 49;
    public static final byte MCU_KEY_STOP = 5;
    public static final byte MCU_KEY_SUBT = 33;
    public static final byte MCU_KEY_TAB = 89;
    public static final byte MCU_KEY_TALK = 23;
    public static final byte MCU_KEY_TASK_LIST = 113;
    public static final byte MCU_KEY_TFT_LONG_CLOSE = 81;
    public static final byte MCU_KEY_TFT_LONG_OPEN = 80;
    public static final byte MCU_KEY_TITLE = 52;
    public static final byte MCU_KEY_TOUCH = 63;
    public static final byte MCU_KEY_TOUCH_CAL = -11;
    public static final byte MCU_KEY_TV = 61;
    public static final byte MCU_KEY_UP = 25;
    public static final String MCU_KEY_VALUE = "EventUtils.MCU_KEY_VALUE";
    public static final byte MCU_KEY_VOL_ADD = 18;
    public static final byte MCU_KEY_VOL_SUB = 19;
    public static final byte MCU_KEY_WAKE_UP = -57;
    public static final int MCU_KEY_WHEEL_INDEX1 = 141;
    public static final int MCU_KEY_WHEEL_INDEX2 = 142;
    public static final int MCU_KEY_WHEEL_INDEX3 = 143;
    public static final int MCU_KEY_WHEEL_INDEX4 = 144;
    public static final int MCU_KEY_WHEEL_INDEX5 = 145;
    public static final byte MCU_KEY_XING = -74;
    public static final byte MCU_KEY_YIKA_MODE = 107;
    public static final byte MCU_KEY_ZOOM = 35;
    public static final String MCU_MSG_BACKCAR_END_EVT = "com.choiceway.eventcenter.EventUtils.MCU_MSG_BACKCAR_END";
    public static final String MCU_MSG_BACKCAR_START_EVT = "com.choiceway.eventcenter.EventUtils.MCU_MSG_BACKCAR_START";
    public static final String MCU_MSG_CAN_ALL_INFO = "com.choiceway.eventcenter.EventUtils.MCU_MSG_CAN_ALL_INFO";
    public static final String MCU_MSG_CAN_ATADATA = "com.choiceway.eventcenter.EventUtils.onCmdMcuATAData";
    public static final String MCU_MSG_CAR_AIR = "com.szchoiceway.eventcenter.EventUtils.CMD_CAR_AIR";
    public static final String MCU_MSG_CAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_MSG_CAR_INFO";
    public static final String MCU_MSG_CAR_PARSE_CMD = "com.szchoiceway.eventcenter.EventUtils.MCU_MSG_CAR_PARSE_CMD";
    public static final String MCU_MSG_MAIL_VOL = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MAIL_VOL";
    public static final String MCU_MSG_MAIL_VOL_VAL = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MAIL_VOL_VAL";
    public static final String MCU_MSG_MUTE_STATE = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MUTE_STATE";
    public static final String MCU_MSG_WYD_CAN_FF_INFO = "com.choiceway.eventcenter.EventUtils.MCU_MSG_WYD_CAN_FF_INFO";
    public static final byte MCU_SEND_8825_VALUE = -122;
    public static final String MCU_TUGUAN_CAR_BODY_CAN_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_TUGUAN_CAR_BODY_CAN_INFO";
    public static final String MG_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.MingJue.ShowCarSetInforTwoActivity";
    public static final String MOVIE_MODE_CLASS_NAME = "com.szchoiceway.videoplayer.MainActivity";
    public static final String MOVIE_MODE_PACKAGE_NAME = "com.szchoiceway.videoplayer";
    public static final String MSG_APP_SEND_CAN_ALL_INFO = "com.choiceway.eventcenter.EventUtils.MSG_APP_SEND_CAN_ALL_INFO";
    public static final String MSG_CAN_SEND_DATA_ALL_INFO = "com.choiceway.eventcenter.EventUtils.MSG_CAN_SEND_DATA_ALL_INFO";
    public static final String MUSIC_MODE_CLASS_NAME = "com.szchoiceway.musicplayer.MainActivity";
    public static final String MUSIC_MODE_PACKAGE_NAME = "com.szchoiceway.musicplayer";
    public static final String NAV_SET_GOTO_PAGE = "com.szchoiceway.NaviSettings.GotoPage";
    public static final String OULANDE_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.SanLing.OuLanDeAmpActivity";
    public static final String OUTLANDER_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Mitsubishi.Outlander.OutlanderAmpActivity";
    public static final String PAJIELUO_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.CS75.MainTestActivity";
    public static final String PAJIELUO_CONSOLE_CLASS_NAME_CURFUEL = "com.szchoiceway.canbus.FengTian.PajieluoAmpActivity";
    public static final String PAJIELUO_TPMS_CONSOLE_CLASS_NAME_CURFUEL = "com.szchoiceway.canbus.FengTian.PajieluoTpmsActivity";
    public static final String PHONEAPP_MODE_CLASS_NAME = "net.easyconn.WelcomeActivity";
    public static final String PHONEAPP_MODE_PACKAGE_NAME = "net.easyconn";
    public static final String PICTURE_MODE_CLASS_NAME = "com.alensw.PicFolder.GalleryActivity";
    public static final String PICTURE_MODE_PACKAGE_NAME = "com.alensw.PicFolder";
    public static final String PORSCHE_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.PorscheMainActivity";
    public static final String PSA408_CRUISE_SPEED_CLASS_NAME = "com.szchoiceway.canbus.FengTian.Psa408CruiseSpeedActivity";
    public static final String Q50_CAR_AVM = "Q50_CAR_AVM";
    public static final String Q50_CAR_AVM_INFO = "EventUtils.Q50_CAR_AVM_INFO";
    public static final String QIJUN_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.RiChan.QijunConsoleActivity";
    public static final String QX50_CAR_SET = "QX50_CAR_SET_INFO";
    public static final String QX50_CAR_SET_INFO = "EventUtils.QX50_CAR_SET_INFO";
    public static final int RADIO_AF = 21;
    public static final int RADIO_AM = 31;
    public static final int RADIO_AMS = 18;
    public static final int RADIO_AM_BND1 = 29;
    public static final int RADIO_APS = 13;
    public static final int RADIO_BND = 24;
    public static final int RADIO_CH_DOWN = 26;
    public static final int RADIO_CH_UP = 25;
    public static final int RADIO_FM = 30;
    public static final int RADIO_FM_BND1 = 27;
    public static final int RADIO_FM_BND2 = 28;
    public static final int RADIO_FREQ_DOWN = 15;
    public static final int RADIO_FREQ_UP = 14;
    public static final int RADIO_LOC_DX = 20;
    public static final int RADIO_L_NUM1 = 7;
    public static final int RADIO_L_NUM2 = 8;
    public static final int RADIO_L_NUM3 = 9;
    public static final int RADIO_L_NUM4 = 10;
    public static final int RADIO_L_NUM5 = 11;
    public static final int RADIO_L_NUM6 = 12;
    public static final int RADIO_NONE = 0;
    public static final int RADIO_NUM1 = 1;
    public static final int RADIO_NUM2 = 2;
    public static final int RADIO_NUM3 = 3;
    public static final int RADIO_NUM4 = 4;
    public static final int RADIO_NUM5 = 5;
    public static final int RADIO_NUM6 = 6;
    public static final int RADIO_PTY = 22;
    public static final int RADIO_SEEK_DOWN = 17;
    public static final int RADIO_SEEK_UP = 16;
    public static final int RADIO_ST_MONO = 19;
    public static final int RADIO_TA = 23;
    public static final byte REAR_AIR_AUTO = 45;
    public static final byte REAR_AIR_AUTO_H9 = 37;
    public static final byte REAR_AIR_FAN_SPEED_ADD = 41;
    public static final byte REAR_AIR_FAN_SPEED_ADD_H9 = 36;
    public static final byte REAR_AIR_FAN_SPEED_SUB = 40;
    public static final byte REAR_AIR_FAN_SPEED_SUB_H9 = 35;
    public static final byte REAR_AIR_L_TEMP_ADD = 39;
    public static final byte REAR_AIR_L_TEMP_ADD_H9 = 34;
    public static final byte REAR_AIR_POWER = 44;
    public static final byte REAR_AIR_POWER_H9 = 32;
    public static final byte REAR_AIR_R_TEMP_ADD = 66;
    public static final byte REAR_AIR_R_TEMP_SUB = 38;
    public static final byte REAR_AIR_R_TEMP_SUB_H9 = 33;
    public static final byte REAR_AIR_WIND_DOWN_H9 = 39;
    public static final byte REAR_AIR_WIND_MID_H9 = 38;
    public static final byte REAR_AIR_WIND_MODE = 42;
    public static final byte REAR_Rear_AIR_R_TEMP_SUB = 65;
    public static final String REC_AUTONAVI_STANDARD = "AUTONAVI_STANDARD_BROADCAST_SEND";
    public static final String RICHAN_CAR_CLASS_NAME = "com.szchoiceway.canbus.RiChan.RichanActivity";
    public static final String RWRX5_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.FengTian.RWRX5SetActivity";
    public static final String RZC_HAVAL_H9_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Haval.RZCHavalH9SetActivity";
    public static final String RichanTule_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.RiChan.TuleConsoleActivity";
    public static final String SDFCONSOLE_CLASS_NAME = "com.szchoiceway.canbus.GS4.TPMS_santa_Activity";
    public static final String SEAT_MODE_CLASS_NAME = "com.szchoiceway.carair.SeatActivity";
    public static final String SEAT_MODE_PACKAGE_NAME = "com.szchoiceway.carair";
    public static final String SEND_KELEOS_CAR_SET_INFO = "EventUtils.KELEOS_CAR_SET_INFO";
    public static final String SEND_PHONE_NUM_TO_CANBUS = "com.szchoiceway.btsuite.SEND_PHONE_NUM_TO_CANBUS";
    public static final String SEND_PHONE_NUM_TO_CANBUS_DATA = "com.szchoiceway.btsuite.SEND_PHONE_NUM_TO_CANBUS_DATA";
    public static final String SEND_QX50_CAR_SET = "SEND_QX50_CAR_SET_INFO";
    public static final String SEND_QX50_CAR_SET_INFO = "EventUtils.SEND_QX50_CAR_SET_INFO";
    public static final String SET_MODE_CLASS_NAME = "com.szchoiceway.settings.MainActivity";
    public static final String SET_MODE_PACKAGE_NAME = "com.szchoiceway.settings";
    public static final String SHOW_CAR_AIR_EVT = "com.szchoiceway.eventcenter.EventUtils.SHOW_CAR_AIR_EVT";
    public static final String SIYU2016_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Bentian.Siyu2016Activity";
    public static final String SIYU_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Bentian.SiyuMainActivity";
    public static final byte SLS_AMP_KEY_BASS_ADD = 4;
    public static final byte SLS_AMP_KEY_BASS_SUB = 3;
    public static final byte SLS_AMP_KEY_BL_FRONT = 7;
    public static final byte SLS_AMP_KEY_BL_LEFT = 9;
    public static final byte SLS_AMP_KEY_BL_REAR = 8;
    public static final byte SLS_AMP_KEY_BL_RIGHT = 10;
    public static final byte SLS_AMP_KEY_EQ_CTRPT = 12;
    public static final byte SLS_AMP_KEY_EQ_DRIVER = 13;
    public static final byte SLS_AMP_KEY_EQ_NORMAL = 11;
    public static final byte SLS_AMP_KEY_EQ_REAR = 14;
    public static final byte SLS_AMP_KEY_FRC_CHN = 6;
    public static final byte SLS_AMP_KEY_LR_CHN = 5;
    public static final byte SLS_AMP_KEY_MID_ADD = 16;
    public static final byte SLS_AMP_KEY_MID_SUB = 15;
    public static final byte SLS_AMP_KEY_NONE = 0;
    public static final byte SLS_AMP_KEY_TRE_ADD = 2;
    public static final byte SLS_AMP_KEY_TRE_SUB = 1;
    public static final byte SLS_USER_KEY_AlarmLoundVol = 41;
    public static final byte SLS_USER_KEY_AlarmNormalVol = 40;
    public static final byte SLS_USER_KEY_AutoClearDvrPos = 46;
    public static final byte SLS_USER_KEY_AutoClearWheelPos = 47;
    public static final byte SLS_USER_KEY_CHINESE = 3;
    public static final byte SLS_USER_KEY_CoDriverLocked = 42;
    public static final byte SLS_USER_KEY_DRIVER1 = 1;
    public static final byte SLS_USER_KEY_DRIVER2 = 2;
    public static final byte SLS_USER_KEY_DRIVER_SEAT = 43;
    public static final byte SLS_USER_KEY_Delay15Sec = 31;
    public static final byte SLS_USER_KEY_Delay2Min = 34;
    public static final byte SLS_USER_KEY_Delay30Sec = 32;
    public static final byte SLS_USER_KEY_Delay3Min = 35;
    public static final byte SLS_USER_KEY_Delay4Min = 36;
    public static final byte SLS_USER_KEY_Delay5Sec = 29;
    public static final byte SLS_USER_KEY_Delay90Sec = 33;
    public static final byte SLS_USER_KEY_DelayLocked = 15;
    public static final byte SLS_USER_KEY_DoorAutoUnlock = 6;
    public static final byte SLS_USER_KEY_ENGLISH = 4;
    public static final byte SLS_USER_KEY_LIGHT_HORN = 22;
    public static final byte SLS_USER_KEY_LOCK_UNLOCK = 5;
    public static final byte SLS_USER_KEY_LightOnWhenUnlocked = 25;
    public static final byte SLS_USER_KEY_LightTwinkle = 23;
    public static final byte SLS_USER_KEY_LockedAllDoor = 14;
    public static final byte SLS_USER_KEY_LockedWhenCloseAll = 16;
    public static final byte SLS_USER_KEY_NotKeyUnlock = 11;
    public static final byte SLS_USER_KEY_OpenDoorUnlockAll = 12;
    public static final byte SLS_USER_KEY_OpenDoorUnlockSelf = 13;
    public static final byte SLS_USER_KEY_OutsideLightDelayOnOff = 28;
    public static final byte SLS_USER_KEY_PowerOnCallDvrPos = 44;
    public static final byte SLS_USER_KEY_REMOTE_CTRL = 17;
    public static final byte SLS_USER_KEY_RemoteAirCtrl = 19;
    public static final byte SLS_USER_KEY_RemoteCallDvrPos = 45;
    public static final byte SLS_USER_KEY_RemoteRWnd = 21;
    public static final byte SLS_USER_KEY_RemoteSeateCtrl = 20;
    public static final byte SLS_USER_KEY_RemoteStart = 18;
    public static final byte SLS_USER_KEY_SndWaringWhenKeyInCar = 27;
    public static final byte SLS_USER_KEY_StandardGreetings = 39;
    public static final byte SLS_USER_KEY_TrumpetShortWhenUnlocked = 26;
    public static final byte SLS_USER_KEY_TwinkleWhenLocked = 24;
    public static final byte SLS_USER_KEY_USER_MENU_SET = 48;
    public static final byte SLS_USER_KEY_USER_SET = 37;
    public static final byte SLS_USER_KEY_UnlockAllDoorWhenAccOff = 8;
    public static final byte SLS_USER_KEY_UnlockAllDoorWhenStop = 10;
    public static final byte SLS_USER_KEY_UnlockDriverDoorWhenAccOff = 7;
    public static final byte SLS_USER_KEY_UnlockDriverDoorWhenStop = 9;
    public static final byte SLS_USER_KEY_UserGreetings = 38;
    public static final String SNDE_DATA_CONTROL_SIRI = "EventUtils.SNDE_DATA_CONTROL_SIRI";
    public static final String SNDE_DATA_CONTROL_SIRI_STATE = "EventUtils.SNDE_DATA_CONTROL_SIRI_STATE";
    public static final String SONATA_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.XianDai.SonataAmpActivity";
    public static final String STATUS_DIRECTION = "STATUS_DIRECTION";
    public static final String SYSTEM_DIALOG_REASON_HOME_KEY = "homekey";
    public static final String SYSTEM_DIALOG_REASON_KEY = "reason";
    public static final String SYSTEM_DIALOG_REASON_RECENT_APPS = "recentapps";
    public static final String TANGDU_PAJIELUO_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.SanLing.TangDuPajieluoAmpActivity";
    public static final String TEANA_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.RiChan.TeaNaDISCActivity";
    public static final String TOYOTA_CAR_CLASS_NAME = "com.szchoiceway.canbus.FengTian.ToyotaActivity";
    public static final String TUGUAN_CAR_BODY_CAN_INFO = "com.szchoiceway.eventcenter.EventUtils.TUGUAN_CAR_BODY_CAN_INFO";
    public static final String TUGUAN_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.DaZhong.CarInfoMainActivity";
    public static final String TULE_FULE_INFO_CLASS_NAME = "com.szchoiceway.canbus.RiChan.TuleFuelActivity";
    public static final String TXZ_TRIGGERRECORD_BUTTON_KEYWORDS = "com.txznet.triggerrecordbuttonKeywords";
    public static final String TuRui_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.DaZhong.TuRuiConsoleActivity";
    public static final String U6_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.GS4.U6ConSetActivity";
    public static final String UART_DEV_PATH = "/dev/ttyS1";
    public static final int UART_DEV_SPEED = 38400;
    public static final int USB_DVR_MODE_DOWN = 0;
    public static final int USB_DVR_MODE_EXIT = 4;
    public static final int USB_DVR_MODE_FULL_DOWN = 3;
    public static final int USB_DVR_MODE_FULL_UP = 2;
    public static final int USB_DVR_MODE_UP = 1;
    public static final String VALID_MODE_INFOR_CHANGE = "com.szchoiceway.eventcenter.EventUtils.VALID_MODE_INFOR_CHANGE";
    public static final byte VM_AIR_WHEEL_HOT = 61;
    public static final byte VM_REAR_AIR_L_TEMP_ADD = 43;
    public static final byte VM_REAR_AIR_R_TEMP_SUB = 44;
    public static final byte VW_AIR_AC = 16;
    public static final byte VW_AIR_AC_MAX = 39;
    public static final byte VW_AIR_AUTO = 2;
    public static final byte VW_AIR_AutoInout = 48;
    public static final byte VW_AIR_CAR_INNER_LOOP = 35;
    public static final byte VW_AIR_CAR_LOOP = 35;
    public static final byte VW_AIR_CAR_OUTSIDE_LOOP = 6;
    public static final byte VW_AIR_CLIMATE = 7;
    public static final byte VW_AIR_DUAL = 8;
    public static final byte VW_AIR_FAN_LVL1 = 22;
    public static final byte VW_AIR_FAN_LVL2 = 23;
    public static final byte VW_AIR_FAN_LVL3 = 24;
    public static final byte VW_AIR_FAN_LVL4 = 25;
    public static final byte VW_AIR_FAN_LVL5 = 26;
    public static final byte VW_AIR_FAN_LVL6 = 27;
    public static final byte VW_AIR_FAN_LVL7 = 28;
    public static final byte VW_AIR_FAN_SPEED_ADD = 20;
    public static final byte VW_AIR_FAN_SPEED_SUB = 21;
    public static final byte VW_AIR_FAST = 46;
    public static final byte VW_AIR_FWND_DEFROST = 3;
    public static final byte VW_AIR_FWND_MAX_DEFROST = 38;
    public static final byte VW_AIR_HUA_FEN = 15;
    public static final byte VW_AIR_LEFT_FAN_MODE = 67;
    public static final byte VW_AIR_LEFT_RIGHT_FAN_MODE = 68;
    public static final byte VW_AIR_L_SET_COLD = 45;
    public static final byte VW_AIR_L_SET_HOT = 13;
    public static final byte VW_AIR_L_TEMP_ADD = 9;
    public static final byte VW_AIR_L_TEMP_SUB = 10;
    public static final byte VW_AIR_MODE = 17;
    public static final byte VW_AIR_MODE_SU = 42;
    public static final byte VW_AIR_MODE_SUB = 36;
    public static final byte VW_AIR_NONE = 0;
    public static final byte VW_AIR_OFF = 19;
    public static final byte VW_AIR_ON = 18;
    public static final byte VW_AIR_POWER = 1;
    public static final byte VW_AIR_REAR_LOCK = 37;
    public static final byte VW_AIR_RIGHT_FAN_MODE = 69;
    public static final byte VW_AIR_RWND_HOT = 4;
    public static final byte VW_AIR_R_SET_COLD = 46;
    public static final byte VW_AIR_R_SET_HOT = 14;
    public static final byte VW_AIR_R_TEMP_ADD = 11;
    public static final byte VW_AIR_R_TEMP_SUB = 12;
    public static final byte VW_AIR_SOFT = 45;
    public static final byte VW_AIR_WARM_FRONT_WINDOW = 72;
    public static final byte VW_AIR_WIND_DOWN = 31;
    public static final byte VW_AIR_WIND_MID = 29;
    public static final byte VW_AIR_WIND_MID_DOWN = 30;
    public static final byte VW_AIR_WIND_UP_DOWN = 32;
    public static final byte VW_AIR_WIND_UP_MID = 34;
    public static final byte VW_AIR_WIND_UP_MID_DOWN = 33;
    public static final byte VW_ECO_MODE = 64;
    public static final byte VW_ECO_MODE_CYT = 57;
    public static final byte VW_EV_MODE = 65;
    public static final byte VW_EV_MODE_CYT = 55;
    public static final String VW_KEY_DATA = "EventUtils.VW_KEY_DATA";
    public static final String WND_IN_TOP_EVENT = "com.szchoiceway.eventcenter.EventUtils.WND_IN_TOP_EVENT";
    public static final String XIANDAI_IX45_CAR_INFO_CLASS_NAME_AMP = "com.szchoiceway.canbus.XianDai.IX45AmpActivity";
    public static final String XIMA_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.RiChan.XIMAActivity";
    public static final String YAGE_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.Accord.MainActivity";
    public static final String YAGE_RADIO_CLASS_NAME = "com.szchoiceway.canbus.Accord.RadioMainActivity";
    public static final String ZXW_ACTION_CAR_360_EVT = "ZXW_ACTION_CAR_360_EVT";
    public static final String ZXW_ACTION_CAR_360_EVT_DATA = "ZXW_ACTION_CAR_360_EVT_DATA";
    public static final String ZXW_ACTION_IX45_360_EVT = "ZXW_ACTION_IX45_360_EVT";
    public static final String ZXW_ACTION_IX45_360_EVT_DATA = "ZXW_ACTION_IX45_360_EVT_DATA";
    public static final String ZXW_ACTION_TULE_360_EVT = "ZXW_ACTION_TULE_360_EVT";
    public static final String ZXW_ACTION_TULE_360_EVT_DATA = "ZXW_ACTION_TULE_360_EVT_DATA";
    public static final String ZXW_ACTION_USB_CAMERA = "ZXW_ACTION_USB_CAMERA";
    public static final String ZXW_ACTION_USB_CAMERA_DATA = "ZXW_ACTION_USB_CAMERA_DATA";
    public static final String ZXW_ACTION_XP_F150_360_EVT = "ZXW_ACTION_XP_F150_360_EVT";
    public static final String ZXW_ACTION_XP_F150_360_EVT_DATA = "ZXW_ACTION_XP_F150_360_EVT_DATA";
    public static final String ZXW_ACTION_XP_F150_CAM_ZOOM_EVT = "ZXW_ACTION_XP_F150_CAM_ZOOM_EVT";
    public static final String ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA = "ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA";
    public static final String ZXW_CAN_AIR_DATA_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT";
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA";
    public static final String ZXW_CAN_XBS_INF_360_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_XBS_INF_360_EVT";
    public static final String ZXW_CS95_360_CAR_INFO_EVT_EXTRA = "com.szchoiceway.eventcenter.EventUtils.ZXW_CS95_360_CAR_INFO_EVT_EXTRA";
    public static final int ZXW_ORIGINAL_MCU_KEY_DOWN = 4;
    public static final int ZXW_ORIGINAL_MCU_KEY_ENTER = 5;
    public static final String ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_DATA = "com.choiceway.eventcenter.EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_DATA";
    public static final String ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_ORIGINAL_MCU_KEY_FOCUS_MOVE_EVT";
    public static final int ZXW_ORIGINAL_MCU_KEY_LEFT = 1;
    public static final int ZXW_ORIGINAL_MCU_KEY_RIGHT = 2;
    public static final int ZXW_ORIGINAL_MCU_KEY_UP = 3;
    public static final String ZXW_RADIO_INFO_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT";
    public static final String ZXW_TD_LANDROVER_ACTION_CAR_360_EVT = "ZXW_TD_LANDROVER_ACTION_CAR_360_EVT";
    public static final String ZXW_TD_LANDROVER_ACTION_CAR_360_EVT_DATA = "ZXW_TD_LANDROVER_ACTION_CAR_360_EVT_DATA";
    public static final String ZXW_TD_LANDROVER_ACTION_CAR_RADAR_EVT = "ZXW_TD_LANDROVER_ACTION_CAR_RADAR_EVT";
    public static final String ZXW_TPMS_LOUQI_STATE = "com.choiceway.MX6.ZXW_TPMS_LOUQI_STATE";
    public static final String ZXW_TPMS_LOUQI_STATE_EXTRA = "com.choiceway.MX6.ZXW_TPMS_LOUQI_STATE_EXTRA";
    public static final String ZXW_TPMS_WARING_STATE = "com.choiceway.MX6.ZXW_TPMS_WARING_STATE";
    public static final String ZXW_TPMS_WARING_STATE_EXTRA = "com.choiceway.MX6.ZXW_TPMS_WARING_STATE_EXTRA";
    private static final Map<Integer, eSrcMode> mValueList = new HashMap();
    static ActivityManager activityManager = null;

    public static float convertCentigradeToFahrenheit(float value) {
        return (value * 2.0f) + 29.0f;
    }

    public static float convertCentigradeToFahrenheitF150_Rear_siyi(float value) {
        return (value * 2.0f) + 28.0f;
    }

    public static float convertCentigradeToFahrenheitF150_siyi(float value) {
        return ((value * 2.0f) + 32.0f) - 9.0f;
    }

    public static float convertCentigradeToFahrenheitOutSide(float value) {
        return (int) ((((double) value) * 1.8d) + 32.0d);
    }

    public static float convertCentigradeToFahrenheitQ50L(float value) {
        return value * 2.0f;
    }

    public enum eSrcMode {
        SRC_NONE(0),
        SRC_RADIO(1),
        SRC_DVD(2),
        SRC_USB(3),
        SRC_CARD(4),
        SRC_IPOD(5),
        SRC_BT(6),
        SRC_BTMUSIC(7),
        SRC_CMMB(8),
        SRC_TV(9),
        SRC_MOVIE(10),
        SRC_MUSIC(11),
        SRC_EBOOK(12),
        SRC_IMAGE(13),
        SRC_ANDROID(14),
        SRC_VMCD(15),
        SRC_NETWORK(16),
        SRC_CARMEDIA(17),
        SRC_CAR_BT(18),
        SRC_ATSL_AIRCONSOLE(30),
        SRC_PHONELINK(31),
        SRC_CARPLAY(32),
        SRC_SXM(39),
        SRC_AUX(40),
        SRC_BACKCAR(41),
        SRC_GPS(42),
        SRC_HOME(43),
        SRC_REHOME(44),
        SRC_COMPASS(45),
        SRC_STANDBY(46),
        SRC_EQ(47),
        SRC_BACKLIGHT_SET(48),
        SRC_SETUP(49),
        SRC_FCAM(50),
        SRC_RCAM(51),
        SRC_BCAM(52),
        SRC_DVR(53),
        SRC_MCU_VERSION(80),
        SRC_TW8823_VERSION(81),
        SRC_NULL(99),
        SRC_POWERON(100),
        SRC_POWEROFF(101),
        SRC_MIX_GPS(102),
        SRC_IDLE_MODE(103),
        SRC_IDLE_MODE_RELEASE(104),
        SRC_CARAIR(EventUtils.CARTYPE_ZHIPAO),
        SRC_BT_ECAR(EventUtils.CARTYPE_HavalH9),
        SRC_EXPLORER(EventUtils.CARTYPE_GOLF7_LO),
        SRC_APPLIST(EventUtils.CARTYPE_GOLF7_HI),
        SRC_CAR_AUX(EventUtils.CARTYPE_JUNWEI_NEW_LO),
        SRC_FILE_MANAGER(EventUtils.CARTYPE_JUNWEI_NEW_HI),
        SRC_BT_ONLY(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_ADMIN),
        SRC_PIC(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT),
        SRC_ONLINE_MUSIC(EventUtils.CARTYPE_K5_LO);

        private int value;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((eSrcMode) obj);
        }

        eSrcMode(int val) {
            this.value = val;
            EventUtils.mValueList.put(Integer.valueOf(val), this);
        }

        public byte getValue() {
            return (byte) (this.value & 255);
        }

        public int getIntValue() {
            return this.value;
        }

        public static eSrcMode valueOf(int val) {
            eSrcMode esrcmode = (eSrcMode) EventUtils.mValueList.get(Integer.valueOf(val));
            return esrcmode == null ? SRC_NONE : esrcmode;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.value);
        }
    }

    public static String bytesToHexString(byte[] src) {
        StringBuilder sb = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }
        for (byte b : src) {
            String hexString = Integer.toHexString(b & 255);
            sb.append("0x");
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + " ");
        }
        return sb.toString();
    }

    public static String bytesToHexStringN(byte[] src) {
        StringBuilder sb = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }
        for (byte b : src) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + " ");
        }
        return sb.toString();
    }

    public static void showDvrCurMode(Context context, int showMode) {
        Intent intent = new Intent(ACTION_DVR_SHOW_CURRMODE);
        intent.putExtra("CurMode", showMode);
        context.sendBroadcast(intent);
    }

    public static class LongClickThread extends Thread {
        private static final int TOUCH_SLOP = 20;
        private boolean isMoved;
        private boolean isReleased;
        private int mLastMotionX;
        private int mLastMotionY;
        private int mCounter = 0;
        private View mView = null;
        private View.OnClickListener mClickLis = null;
        private View.OnLongClickListener mLongClickLis = null;
        private int mWaitLoopCnt = 1;
        private boolean longClickExecute = false;
        private Runnable mLongPressRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.EventUtils.LongClickThread.1
            @Override // java.lang.Runnable
            public void run() {
                if (LongClickThread.this.mLongClickLis != null) {
                    LongClickThread.this.mLongClickLis.onLongClick(LongClickThread.this.mView);
                    LongClickThread.this.longClickExecute = true;
                }
            }
        };
        private boolean mRunOnce = false;

        public boolean isLongClickExecute() {
            return this.longClickExecute;
        }

        public void clearLongClickState() {
            this.longClickExecute = false;
        }

        public void setView(View id, View.OnClickListener clicklis, View.OnLongClickListener longclicklis) {
            this.longClickExecute = false;
            this.mView = id;
            this.mClickLis = clicklis;
            this.mLongClickLis = longclicklis;
        }

        public void onlyRunOnce() {
            this.mRunOnce = true;
        }

        public void exitThread() {
            this.isReleased = true;
            this.isMoved = true;
        }

        public boolean dispatchTouchEvent(MotionEvent event) {
            View.OnClickListener onClickListener;
            View view;
            int x = (int) event.getX();
            int y = (int) event.getY();
            int action = event.getAction();
            if (action == 0) {
                this.mLastMotionX = x;
                this.mLastMotionY = y;
                this.isReleased = false;
                this.isMoved = false;
            } else if (action == 1) {
                this.isReleased = true;
                if (this.mCounter == 0 && !this.isMoved && (onClickListener = this.mClickLis) != null && (view = this.mView) != null) {
                    onClickListener.onClick(view);
                }
            } else if (action != 2) {
                if (action == 3) {
                    this.longClickExecute = false;
                }
            } else if (!this.isMoved && (Math.abs(this.mLastMotionX - x) > 20 || Math.abs(this.mLastMotionY - y) > 20)) {
                this.isMoved = true;
            }
            return false;
        }

        public void setLongClickWaitLoopCount(int count) {
            this.mWaitLoopCnt = count;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            View view;
            View view2;
            if (this.isMoved || this.isReleased) {
                return;
            }
            try {
                Thread.sleep(800L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (this.isMoved || this.isReleased) {
                return;
            }
            this.mCounter++;
            if (this.mLongClickLis != null && (view2 = this.mView) != null) {
                view2.post(this.mLongPressRunnable);
            }
            while (!this.mRunOnce && !this.isMoved && !this.isReleased) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                if (this.isMoved || this.isReleased) {
                    return;
                }
                this.mCounter++;
                if (this.mLongClickLis != null && (view = this.mView) != null) {
                    view.post(this.mLongPressRunnable);
                }
            }
        }
    }

    public static void sendBroadcast(Context context, String action, byte[] bydata) {
        if (context == null || bydata == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(CAR_AIR_DATA, bydata);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendBroadcastRadar(Context context, String action, byte[] bydata) {
        if (context == null || bydata == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("EventUtils.CAR_CAN_DATA", bydata);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void startActivityIfNotRuning(Context context, String packageName, String className) {
        if (context == null || packageName == null || className == null) {
            return;
        }
        ComponentName componentName = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity;
        if (componentName.getClassName().equals(className) && componentName.getPackageName().equals(packageName)) {
            return;
        }
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(packageName, className));
        intent.setFlags(270532608);
        if (Build.VERSION.SDK_INT >= 25) {
            try {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        context.startActivity(intent);
    }

    public static boolean checkPackageActisRuning(Context context, String packageName) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        if (context != null && packageName != null && (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(10)) != null && runningTasks.size() > 0) {
            ComponentName componentName = runningTasks.get(0).topActivity;
            Log.i("checkPackageActisRuning", componentName.getPackageName());
            if (componentName.getPackageName().equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkClassNameActisRuning(Context context, String ClassName) {
        if (context != null && ClassName != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(10);
            ComponentName componentName = null;
            if (runningTasks != null && runningTasks.size() > 0) {
                componentName = runningTasks.get(0).topActivity;
            }
            if (componentName != null && componentName.getClassName().equals(ClassName)) {
                return true;
            }
        }
        return false;
    }

    public static void sendBroadcastTpmsWaring(Context context, int bydata) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(ZXW_TPMS_WARING_STATE);
        intent.putExtra(ZXW_TPMS_WARING_STATE_EXTRA, bydata);
        context.sendBroadcast(intent);
    }

    public static void sendBroadcastTpmsLouqi(Context context, int bydata) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(ZXW_TPMS_LOUQI_STATE);
        intent.putExtra(ZXW_TPMS_LOUQI_STATE_EXTRA, bydata);
        context.sendBroadcast(intent);
    }

    public static String getFloatFromTemperatureString(String text) {
        return text.replace("°", "").replace("︒", "").replace("︒", "").replace("F", "").replace("Ｆ", "").replace("f", "").replace("ｆ", "").replace("°F", "").replace("℉", "").replace("C", "").replace("Ｃ", "").replace("c", "").replace("ｃ", "").replace("℃", "").replace("°C", "").replaceAll("\\s*", "");
    }

    public static boolean isTextValidDecimal(Context context, String text) {
        return (context.getText(R.string.lbl_lo).equals(text) || context.getText(R.string.lbl_hi).equals(text) || text == null || "".equals(text) || context.getText(R.string.lbl_auto).equals(text) || "--".equals(text) || "--.-".equals(text) || "LO".equals(text) || "HI".equals(text) || "OFF".equals(text)) ? false : true;
    }

    public static String LoadTempText(Context context, String showTxt, boolean bTmpUnitC) {
        if (showTxt == null) {
            return "";
        }
        if (!isTextValidDecimal(context, showTxt)) {
            return showTxt;
        }
        float fFloatValue = Float.valueOf(getFloatFromTemperatureString(showTxt)).floatValue();
        if (!bTmpUnitC) {
            return ((int) convertCentigradeToFahrenheit(fFloatValue)) + "°F";
        }
        return fFloatValue + "°C";
    }

    public static String LoadTempTextQ50L(Context context, String showTxt, boolean bTmpUnitC) {
        if (showTxt == null) {
            return "";
        }
        if (!isTextValidDecimal(context, showTxt)) {
            return showTxt;
        }
        float fFloatValue = Float.valueOf(getFloatFromTemperatureString(showTxt)).floatValue();
        if (!bTmpUnitC) {
            return ((int) convertCentigradeToFahrenheitQ50L(fFloatValue)) + "°F";
        }
        return fFloatValue + "°C";
    }

    public static String LoadTempTextF150_siyi(Context context, String showTxt, boolean bTmpUnitC) {
        if (showTxt == null) {
            return "";
        }
        if (!isTextValidDecimal(context, showTxt)) {
            return showTxt;
        }
        float fFloatValue = Float.valueOf(getFloatFromTemperatureString(showTxt)).floatValue();
        if (!bTmpUnitC) {
            return ((int) convertCentigradeToFahrenheitF150_siyi(fFloatValue)) + "°F";
        }
        return fFloatValue + "°C";
    }

    public static String LoadTempTextF150_Rear_siyi(Context context, String showTxt, boolean bTmpUnitC) {
        if (showTxt == null) {
            return "";
        }
        if (!isTextValidDecimal(context, showTxt)) {
            return showTxt;
        }
        float fFloatValue = Float.valueOf(getFloatFromTemperatureString(showTxt)).floatValue();
        if (!bTmpUnitC) {
            return ((int) convertCentigradeToFahrenheitF150_Rear_siyi(fFloatValue)) + "°F";
        }
        return fFloatValue + "°C";
    }

    public static String LoadTempOutsideText(Context context, String showTxt, boolean bTmpUnitC) {
        if (showTxt == null) {
            return "";
        }
        if (!isTextValidDecimal(context, showTxt)) {
            return showTxt;
        }
        float fFloatValue = Float.valueOf(getFloatFromTemperatureString(showTxt)).floatValue();
        if (!bTmpUnitC) {
            return ((int) convertCentigradeToFahrenheitOutSide(fFloatValue)) + "°F";
        }
        return fFloatValue + "°C";
    }

    public static void sendAirInfoBroadcast(Context context, String action, byte[] bydata) {
        if (context == null || bydata == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(CAR_AIR_DATA, bydata);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static boolean checkActivityIsRuning(Context context, String packageName, String className) {
        if (context != null && packageName != null && className != null) {
            if (activityManager == null) {
                activityManager = (ActivityManager) context.getSystemService("activity");
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(10);
            if (runningTasks != null && runningTasks.size() > 0) {
                ComponentName componentName = runningTasks.get(0).topActivity;
                if (componentName.getClassName().equals(className) && componentName.getPackageName().equals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void startCanbusActivityPage(Context context, String strPage) {
        if (context == null || strPage == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.putExtra("FragmentPageNum", strPage);
        intent.setComponent(new ComponentName("com.szchoiceway.canbus", "com.szchoiceway.canbus.MainActivity"));
        intent.setFlags(335544320);
        try {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            try {
                e.printStackTrace();
            } catch (Exception unused) {
            }
        }
    }

    public static void sendKeyEventBroadcast(Context context, int key) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(MCU_KEY_INFOR_ACTION);
        intent.putExtra(MCU_KEY_VALUE, key);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendShowCarAirWndBroadcast(Context context, int iShowHide) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(ACTION_SHOW_CAR_AIR_WND_EVENT);
        intent.putExtra(ACTION_SHOW_WND_DATA, iShowHide);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void postRunModeActivity(Context context, int mode) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(ACTION_MODE_DATA, mode);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendVoiceCtrlEvt(Context context, String keyWord, float fParam) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("com.szchoiceway.ACTION_VOICE_CTRL");
        intent.putExtra("VoiceKeyWord", keyWord);
        intent.putExtra("VoiceParam", fParam);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void startCamActivityRuning(Context context, String packageName, String className, int iType) {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(packageName, className));
        Bundle bundle = new Bundle();
        bundle.putInt("CameraType", iType);
        intent.putExtras(bundle);
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendCarAirKey(Context context, int key) {
        Intent intent = new Intent("CAR_AIR_KEY_KEY");
        intent.putExtra("car_key_value", key);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
