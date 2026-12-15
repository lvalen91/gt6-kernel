package com.szchoiceway.eventcenter;

import android.app.ActivityManager;
import android.app.ActivityManagerNative;
import android.app.ActivityTaskManager;
import android.app.IActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.widget.Toast;
import com.szchoiceway.eventcenter.manager.HDMIManage;
import com.szchoiceway.eventcenter.utils.SystemUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.lingala.zip4j.crypto.PBKDF2.BinTools;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class EventUtils {
    public static final String ACCORD_DOOR_INFO = "com.szchoiceway.eventcenter.EventUtils.ACCORD_DOOR_INFO";
    public static final int ACC_CHANGE_EVENT = 4106;
    public static final String ACTION_ACC_OPEN_CLOSE_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_ACC_OPEN_CLOSE_EVT";
    public static final String ACTION_ACC_OPEN_CLOSE_EXTRA = "ACC_Status";
    public static final String ACTION_ACC_SLEEP_STATUS_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_ACC_SLEEP_STATUS_EVT";
    public static final String ACTION_ACC_SLEEP_STATUS_EXTRA = "ACC_Status";
    public static final String ACTION_ACTIVITY_TITLE_CHANGE = "com.szchoiceway.eventCenter.EventUtils.ACTION_ACTIVITY_TITLE_CHANGE";
    public static final String ACTION_ACTIVITY_TITLE_CHANGE_DATA = "com.szchoiceway.eventCenter.EventUtils.ACTION_ACTIVITY_TITLE_CHANGE_DATA";
    public static final String ACTION_ACTIVITY_TITLE_CHANGE_PACKAGE = "com.szchoiceway.eventCenter.EventUtils.ACTION_ACTIVITY_TITLE_CHANGE_PACKAGE";
    public static final String ACTION_AIR_VOICE_CTRL = "com.szchoiceway.ACTION_AIR_VOICE_CTRL";
    public static final String ACTION_ASTL_POCHE = "com.szchoiceway.eventcenter.EventUtils.ACTION_ASTL_POCHE";
    public static final String ACTION_ASTL_POCHE_1 = "com.szchoiceway.eventcenter.EventUtils.ACTION_ASTL_POCHE_1";
    public static final String ACTION_ASTL_POSITION = "com.szchoiceway.eventCenter.ACTION_ASTL_POSITION";
    public static final String ACTION_BACKCAR_END = "com.choiceway.eventcenter.ACTION_BACKCAR_END";
    public static final String ACTION_BACKCAR_MEDIA = "com.szchoiceway.eventcenter.EventUtils.ACTION_BACKCAR_MEDIA";
    public static final String ACTION_BACKCAR_MEDIA2 = "com.szchoiceway.eventcenter.EventUtils.ACTION_BACKCAR_MEDIA2";
    public static final String ACTION_BACKCAR_START = "com.choiceway.eventcenter.ACTION_BACKCAR_START";
    public static final String ACTION_BACKCAR_TOUCHPOS_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT";
    public static final String ACTION_BOCHE_RADAR_INFO = "com.szchoiceway.eventcenter.EventUtils.ACTION_BOCHE_RADAR_INFO";
    public static final String ACTION_BT_MEDIA_BUTTON = "com.szchoiceway.eventcenter.EventUtils.ACTION_BT_MEDIA_BUTTON";
    public static final String ACTION_CARPLAY_TELEPHONE_STATUS_DATA = "EventUtils.ACTION_CARPLAY_TELEPHONE_STATUS_DATA";
    public static final String ACTION_CARPLAY_TELEPHONE_STATUS_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_CARPLAY_TELEPHONE_STATUS_EVENT";
    public static final String ACTION_CHANGE_MODE_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_CHANGE_MODE_EVENT";
    public static final String ACTION_CLICK_SYSTEM_KEYCODE_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_CLICK_SYSTEM_KEYCODE_EVENT";
    public static final String ACTION_CUR_PLAYER_STATE = "com.szchoiceway.eventcenter.ACTION_CUR_PLAYER_STATE";
    public static final String ACTION_DAY_BACKLIGHT_CHENAGHED = "com.szchoiceway.ACTION_DAY_BACKLIGHT_CHAGNED";
    public static final String ACTION_DISMISS_SPLITSCREEN = "dismissSplitScreen";
    public static final String ACTION_DVR_NOTIFY_CURMODE = "com.szchoiceway.usbdvr.NotifyCurMode";
    public static final String ACTION_DVR_SHOW_CURRMODE = "com.szchoiceway.usbdvr.ShowCurMode";
    public static final String ACTION_EDGE_LAMP_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_EDGE_LAMP_EVENT";
    public static final String ACTION_EVENTCENTER_TO_LAUNCHER_UIMODE_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_EVENTCENTER_TO_LAUNCHER_UIMODE_EVENT";
    public static final String ACTION_FORCE_CAMERA_CLOSE = "com.szchoiceway.eventcenter.force_camera_close";
    public static final String ACTION_GPS_LOCATION_INFOR = "com.szchoiceway.eventcenter.EventUtils.ACTION_GPS_LOCATION_INFOR";
    public static final String ACTION_HIDE_RIGHT_UI = "com.szchoiceway.eventcenter.EventUtils.ACTION_HIDE_RIGHT_UI";
    public static final String ACTION_HOST_MCU_BUTTON_KEY = "com.choiceway.eventcenter.EventUtils.ACTION_HOST_MCU_BUTTON_KEY";
    public static final String ACTION_KILL_THIRD_APP = "ACTION_KILL_THIRD_APP";
    public static final String ACTION_LAUNCHER3_EXIT_SPLITSCREEN = "com.szchoiceway.launcher3.ExitSplitscreen";
    public static final String ACTION_LAUNCHER3_SPLITSCREEN = "com.szchoiceway.launcher3.Splitscreen";
    public static final String ACTION_LAUNCHER_ALLAPPS_START_EVT = "ZXW_ACTION_LAUNCHER_ALLAPPS_START_EVT";
    public static final String ACTION_LAUNCHER_KEY_CTRL = "com.szchoiceway.ACTION_LAUNCHER_KEY_CTRL";
    public static final String ACTION_LAUNCHER_TO_EVENTCENTER_UIMODE_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_LAUNCHER_TO_EVENTCENTER_UIMODE_EVENT";
    public static final String ACTION_LOCALE_CHANGED = "com.choiceway.eventcenter.ACTION_LOCALE_CHANGED";
    public static final String ACTION_MCU_CMD_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_MCU_CMD_EVENT";
    public static final String ACTION_MESSAGE_TO_ICCOMMUNICATION = "com.szchoiceway.eventcenter.ZXW_MESSAGE_TO_ICCOMMUNICATION";
    public static final String ACTION_MODE_DATA = "EventUtils.ACTION_MODE_DATA";
    public static final String ACTION_MODE_SCREEN_SIZE = "com.szchoiceway.eventcenter.EventUtils.ACTION_MODE_SCREEN_SIZE";
    public static final String ACTION_NAVIONE_CCS2NAVI = "android.NaviOne.CCS2NAVI";
    public static final String ACTION_NAVIONE_NAVI2CCS = "android.NaviOne.NAVI2CCS";
    public static final String ACTION_NAVI_SOUND_DATA = "EventUtils.ACTION_NAVI_SOUND_DATA";
    public static final String ACTION_NAVI_START_PLAY_SOUND = "com.mxnavi.broadcast.startplaysound";
    public static final String ACTION_NAVI_STOP_PLAY_SOUND = "com.mxnavi.broadcast.stopplaysound";
    public static final String ACTION_NIGHT_BACKLIGHT_CHENAGHED = "com.szchoiceway.ACTION_NIGHT_BACKLIGHT_CHAGNED";
    public static final String ACTION_NOTIFY_NAVI_SOUND_STATUS = "com.szchoiceway.eventcenter.EventUtils.ACTION_NOTIFY_NAVI_SOUND_STATUS";
    public static final String ACTION_RECENTTASK = "com.szchoiceway.systemui.RecentTask";
    public static final String ACTION_REFRESH_BACKLIGHT = "com.choiceway.eventcenter.EventUtils.RefreshBacklight";
    public static final String ACTION_SHOW_BOOT_LOGO = "com.choiceway.eventcenter.EventUtils.ACTION_SHOW_BOOT_LOGO";
    public static final String ACTION_SHOW_CAR_AIR_WND_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_CAR_AIR_WND_EVENT";
    public static final String ACTION_SHOW_RIGHT_UI = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_RIGHT_UI";
    public static final String ACTION_SHOW_TASK_LIST = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_TASK_LIST";
    public static final String ACTION_SHOW_TOOL_NAVI_BAR_WND_EVENT = "com.szchoiceway.eventcenter.EventUtils.ACTION_SHOW_TOOL_NAVI_BAR_WND_EVENT";
    public static final String ACTION_SMART_360_BACKCAR = "com.sjs.vehicleinfo.backcar";
    public static final String ACTION_SMART_360_RADAR = "com.sjs.vehicleinfo.radar";
    public static final String ACTION_SMART_360_WHEEL_TRACK = "com.sjs.vehicleinfo.angle";
    public static final String ACTION_SPLITSCREEN = "com.szchoiceway.systemui.Splitscreen";
    public static final String ACTION_START_SERVICE = "com.szchoiceway.ACTION_START_SERVICE";
    public static final String ACTION_START_TALK = "com.unisound.intent.action.START_TALK";
    public static final String ACTION_SWITCH_CAM_CHANNEL = "com.szchoiceway.eventcenter.EventUtils.ACTION_SWITCH_CAM_CHANNEL";
    public static final String ACTION_SWITCH_SPLITSCREEN = "com.szchoiceway.systemui.switchSplitscreen";
    public static final String ACTION_TOOL_BAR_EVT = "com.szchoiceway.eventcenter.ZXW_ACTION_TOOL_BAR_EVT";
    public static final String ACTION_UNISOUND_VOICE_END = "com.unisound.intent.action.ACTION_UNISOUND_VOICE_END";
    public static final String ACTION_UNISOUND_VOICE_START = "com.unisound.intent.action.ACTION_UNISOUND_VOICE_START";
    public static final String ACTION_UPGRADE_DEVANDWIFI_EVT = "com.szchoiceway.eventcenter.EventUtils.ACTION_UPGRADE_DEVANDWIFI_EVT";
    public static final String ACTION_VOICE_CTRL = "com.szchoiceway.ACTION_VOICE_CTRL";
    public static final byte ADDR_CMD_DVR = 29;
    public static final byte AIR_AC = 23;
    public static final byte AIR_AC_MAX = 24;
    public static final byte AIR_ANION = 17;
    public static final byte AIR_AUTO = 21;
    public static final byte AIR_CAR_INNER_LOOP = 25;
    public static final byte AIR_CAR_OUTSIDE_LOOP = 26;
    public static final byte AIR_DUAL = 16;
    public static final byte AIR_FAN_SPEED_ADD = 10;
    public static final byte AIR_FAN_SPEED_SUB = 9;
    public static final byte AIR_FWND_DEFROST = 18;
    public static final byte AIR_FWND_MAX_DEFROST = 19;
    public static final byte AIR_L_SET_COLD = 12;
    public static final byte AIR_L_SET_HOT = 11;
    public static final byte AIR_L_TEMP_ADD = 3;
    public static final byte AIR_L_TEMP_SUB = 2;
    public static final byte AIR_MY_TEMP = 15;
    public static final byte AIR_NONE = 0;
    public static final byte AIR_POWER = 1;
    public static final byte AIR_RWND_HOT = 20;
    public static final byte AIR_R_SET_COLD = 14;
    public static final byte AIR_R_SET_HOT = 13;
    public static final byte AIR_R_TEMP_ADD = 5;
    public static final byte AIR_R_TEMP_SUB = 4;
    public static final byte AIR_WIND_DOWN = 8;
    public static final byte AIR_WIND_MID = 7;
    public static final byte AIR_WIND_UP = 6;
    public static final byte AIR_WIN_LEFT = 37;
    public static final byte AIR_WIN_RIGHT = 38;
    public static final String ANDROID_AUTO_MODE_CONNECTED_CLASS_NAME = "com.zjinnova.android.zlink.features.launcher.AutoActivity";
    public static final String ANIMATINO_STATE_EVT = "com.choiceway.eventcenter.animation";
    public static final String ANIMATINO_STATE_EVT_EXTRA = "animation_state";
    public static final String APPLIST_MODE_CLASS_NAME = "com.choiceway.index.AppList";
    public static final String APPLIST_MODE_PACKAGE_NAME = "com.choiceway.index";
    public static final String AUX_MODE_CLASS_NAME = "com.szchoiceway.navigation.AUXActivity";
    public static final String AUX_MODE_PACKAGE_NAME = "com.szchoiceway.auxcamera";
    public static final String BACKCAR_SERVICE_NAME = "com.szchoiceway.backcarevent.BackcarService";
    public static final String BROADCAST_EXIT_VALID_MODE_EVT = "com.szchoiceway.eventcenter.EventUtils.BROADCAST_EXIT_VALID_MODE_EVT";
    public static final String BROADCAST_VALID_MODE_EVT = "com.szchoiceway.eventcenter.EventUtils.BROADCAST_VALID_MODE_EVT";
    public static final String BTMUSIC_MODE_CLASS_NAME = "com.szchoiceway.btsuite.BTMusicActivity";
    public static final String BTMUSIC_MODE_PACKAGE_NAME = "com.szchoiceway.btsuite";
    public static final int BTTYPE_CHENGQIAN2161 = 16;
    public static final int BTTYPE_CHENGQIAN822 = 15;
    public static final int BTTYPE_SUDING_3007 = 8;
    public static final int BTTYPE_SUDING_816 = 5;
    public static final int BTTYPE_SUDING_BC5 = 1;
    public static final int BTTYPE_SUDING_BC5_8350 = 6;
    public static final int BTTYPE_SUDING_BC8 = 2;
    public static final int BTTYPE_WENQIANG_816 = 17;
    public static final int BTTYPE_WENQIANG_BC5 = 4;
    public static final int BTTYPE_WENQIANG_BC6 = 3;
    public static final int BTTYPE_WENQIANG_WAIGUA_BC6 = 7;
    public static final String BT_MODE_CLASS_NAME = "com.szchoiceway.btsuite.BTMainActivity";
    public static final String BT_MODE_PACKAGE_NAME = "com.szchoiceway.btsuite";
    public static final int BUTTON_KEY_MUTE = 4;
    public static final int BUTTON_KEY_POWER = 1;
    public static final int BUTTON_KEY_STANDBY = 5;
    public static final int BUTTON_KEY_VOL_ADD = 2;
    public static final int BUTTON_KEY_VOL_SUB = 3;
    public static final int BUTTON_KEY_WAKE_UP = 6;
    public static final int CAMERA_OWNER_360_CAM = 7;
    public static final int CAMERA_OWNER_ATSL_AIRCONSOLE = 6;
    public static final int CAMERA_OWNER_AUX = 1;
    public static final int CAMERA_OWNER_BACKCAR = 0;
    public static final int CAMERA_OWNER_CAR_F_CAM = 9;
    public static final int CAMERA_OWNER_CAR_MONITOR = 2;
    public static final int CAMERA_OWNER_CAR_R_CAM = 10;
    public static final int CAMERA_OWNER_DVD = 4;
    public static final int CAMERA_OWNER_DVR = 3;
    public static final int CAMERA_OWNER_HDMI = 8;
    public static final int CAMERA_OWNER_INVALID = -1;
    public static final int CAMERA_OWNER_TV = 5;
    public static final String CAM_CHANNEL_NUM = "EventUtils.CAM_CHANNEL_NUM";
    public static final String CAM_MODE_CLASS_NAME = "com.szchoiceway.navigation.CAMActivity";
    public static final String CAM_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String CAN_BASIC_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_BASIC_EVT";
    public static final String CAN_CAR_CONSOLE_EVT = "CAN_CAR_CONSOLE_EVT";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA";
    public static final String CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR = "com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR";
    public static final String CAN_CENTER_CONSOLE_INFOR = "com.szchoiceway.eventcenter.EventUtils.CAN_CENTER_CONSOLE_INFOR";
    public static final String CAN_FUEL_CONSUMPTION_INFOR = "com.szchoiceway.eventcenter.EventUtils.CAN_FUEL_CONSUMPTION_INFOR";
    public static final String CAN_INFOR_DATA = "EventUtils.CAN_INFOR_DATA";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO = "com.choiceway.canbus.carairstruct.airstate";
    public static final String CAN_NEW_CAR_AIR_DATA_INFO_EVT = "com.choiceway.canbus.carairstruct";
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final String CAN_SLS_DATA = "CAN_SLS_DATA";
    public static final String CAN_SLS_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SLS_DATA_EVT";
    public static final String CAN_TPMS_DATA = "CAN_TPMS_DATA";
    public static final String CAN_TPMS_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_TPMS_DATA_EVT";
    public static final String CARAIR_MODE_CLASS_NAME = "com.szchoiceway.carair.MainActivity";
    public static final String CARAIR_MODE_PACKAGE_NAME = "com.szchoiceway.carair";
    public static final String CARCONSOLE_MODE_CLASS_NAME = "com.szchoiceway.carair.CenterConsoleActivity";
    public static final String CARPLAY_LETTERH264_MODE_CLASS_NAME = "com.carletter.car.ui.H264MediaActivity";
    public static final String CARPLAY_LETTER_MODE_CLASS_NAME = "com.carletter.car.ui.CarletterActivity";
    public static final String CARPLAY_LETTER_MODE_PACKAGE_NAME = "com.carletter.car";
    public static final String CARPLAY_MODE_CLASS_NAME = "com.zjinnova.android.zlink.features.main.MainActivity";
    public static final String CARPLAY_MODE_CONNECTED_CLASS_NAME = "com.zjinnova.android.zlink.features.launcher.CarPlayActivity";
    public static final String CARPLAY_MODE_PACKAGE_NAME = "com.zjinnova.zlink";
    public static final int CARTYPE_17CRV = 3290;
    public static final int CARTYPE_17XFL = 3330;
    public static final int CARTYPE_2013EXPLORER_HI = 91;
    public static final int CARTYPE_2013EXPLORER_LO = 90;
    public static final int CARTYPE_2016EXLORER_HI = 185;
    public static final int CARTYPE_2016EXLORER_LO = 184;
    public static final int CARTYPE_ACCORD_HI = 9;
    public static final int CARTYPE_ACCORD_LO = 10;
    public static final int CARTYPE_ACCORD_MID = 13;
    public static final int CARTYPE_AOHU = 2170;
    public static final int CARTYPE_ASX = 4090;
    public static final int CARTYPE_AUDI_A3L = 4580;
    public static final int CARTYPE_AUDI_A6L = 4120;
    public static final int CARTYPE_AUDI_R8 = 4860;
    public static final int CARTYPE_AX7_HI = 1390;
    public static final int CARTYPE_AX7_LO = 1380;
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
    public static final int CARTYPE_CRUZE_OLD_LOW = 2500;
    public static final int CARTYPE_CRV2008_HI = 2580;
    public static final int CARTYPE_CRV2008_LO = 2570;
    public static final int CARTYPE_CRV2012_HI = 2000;
    public static final int CARTYPE_CRV2012_LO = 1990;
    public static final int CARTYPE_CRV2015_HI = 1670;
    public static final int CARTYPE_CRV2015_LO = 1660;
    public static final int CARTYPE_CS35_HI = 5400;
    public static final int CARTYPE_CS35_LO = 5300;
    public static final int CARTYPE_CS55_HI = 3900;
    public static final int CARTYPE_CS55_LO = 3890;
    public static final int CARTYPE_CS75_18 = 4280;
    public static final int CARTYPE_CS75_2017 = 2320;
    public static final int CARTYPE_CS75_HI = 2700;
    public static final int CARTYPE_CS75_LOW = 2600;
    public static final int CARTYPE_CS95_HI = 2340;
    public static final int CARTYPE_CS95_LO = 2330;
    public static final int CARTYPE_CTS_HI = 3470;
    public static final int CARTYPE_CTS_LO = 3460;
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
    public static final int CARTYPE_GS4_MI = 1400;
    public static final int CARTYPE_GUANDAO_HI = 1870;
    public static final int CARTYPE_GUANDAO_LO = 1860;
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
    public static final int CARTYPE_HavalH2_HI = 6000;
    public static final int CARTYPE_HavalH2_LO = 5900;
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
    public static final int CARTYPE_LANGYI_HI = 2460;
    public static final int CARTYPE_LANGYI_LO = 2450;
    public static final int CARTYPE_LAOJUNYUE_HI = 2700;
    public static final int CARTYPE_LAOJUNYUE_LO = 2690;
    public static final int CARTYPE_LC70_LC76 = 4870;
    public static final int CARTYPE_LEXUS_GX = 231;
    public static final int CARTYPE_LEXUS_GX_14 = 246;
    public static final int CARTYPE_LEXUS_LS430 = 278;
    public static final int CARTYPE_LEXUS_LS460 = 255;
    public static final int CARTYPE_LEXUS_LX5700 = 253;
    public static final int CARTYPE_LEXUS_RX300 = 272;
    public static final int CARTYPE_LIEBAO_CS10_HI = 2870;
    public static final int CARTYPE_LIEBAO_CS10_LO = 2860;
    public static final int CARTYPE_LIEBAO_CS9_HI = 2850;
    public static final int CARTYPE_LIEBAO_CS9_LO = 2840;
    public static final int CARTYPE_LINGDONG_HI = 1900;
    public static final int CARTYPE_LINGDONG_LO = 1890;
    public static final int CARTYPE_LINKEN_HI = 3030;
    public static final int CARTYPE_LINKEN_LO = 3020;
    public static final int CARTYPE_LISHI_HI = 2240;
    public static final int CARTYPE_LISHI_LO = 2230;
    public static final int CARTYPE_LKSS = 164;
    public static final int CARTYPE_LKSS_ES240 = 165;
    public static final int CARTYPE_LKSS_ES330 = 285;
    public static final int CARTYPE_LKSS_GS300 = 223;
    public static final int CARTYPE_LKSS_IS300 = 189;
    public static final int CARTYPE_LKSS_RX200 = 3230;
    public static final int CARTYPE_Langdong_HI = 1550;
    public static final int CARTYPE_Langdong_HI_2015 = 1570;
    public static final int CARTYPE_Langdong_HI_2016 = 1590;
    public static final int CARTYPE_Langdong_LO = 1540;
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
    public static final int CARTYPE_MASERATI_LEVANTE = 288;
    public static final int CARTYPE_MASERATI_QUATTROPORTE = 230;
    public static final int CARTYPE_MAX = 499;
    public static final int CARTYPE_MAZIDA = 2970;
    public static final int CARTYPE_MAZIDA6_LO = 3760;
    public static final int CARTYPE_MCLAREN_GT = 341;
    public static final int CARTYPE_MG_ZS = 225;
    public static final int CARTYPE_MITSUBISHI_L200 = 264;
    public static final int CARTYPE_MITSUBISHI_LANCER_EX = 4140;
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
    public static final int CARTYPE_NEWKAIYUE = 2310;
    public static final int CARTYPE_NEZHA_AYA = 347;
    public static final int CARTYPE_NISSAN_370Z = 293;
    public static final int CARTYPE_NISSAN_PATHFINDER = 251;
    public static final int CARTYPE_NISSAN_S15_PALADIN = 352;
    public static final int CARTYPE_NONE = 0;
    public static final int CARTYPE_Nazhijie_U3_HI = 1610;
    public static final int CARTYPE_Nazhijie_U3_LO = 1600;
    public static final int CARTYPE_OLD_BADAO_LO_HI = 167;
    public static final int CARTYPE_OLD_BADAO_LO_LO = 166;
    public static final int CARTYPE_OLD_F150_LO = 3040;
    public static final int CARTYPE_OLD_FI50_HI = 3050;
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
    public static final int CARTYPE_Polo2016_HI = 2020;
    public static final int CARTYPE_Polo2016_LO = 2010;
    public static final int CARTYPE_QIDA_HI = 2420;
    public static final int CARTYPE_QIDA_LO = 2410;
    public static final int CARTYPE_QINGLING = 4040;
    public static final int CARTYPE_QX30_HI = 2920;
    public static final int CARTYPE_QX30_LO = 2910;
    public static final int CARTYPE_Qashqai_HI = 54;
    public static final int CARTYPE_Qashqai_LOW = 53;
    public static final int CARTYPE_RAM1500 = 273;
    public static final int CARTYPE_RAV4 = 180;
    public static final int CARTYPE_RAV4_2012 = 3300;
    public static final int CARTYPE_RENAULT_CLIO = 281;
    public static final int CARTYPE_RICHAN_TUDA = 219;
    public static final int CARTYPE_RONGWEIRX5_HI = 1260;
    public static final int CARTYPE_RONGWEIRX5_LO = 1250;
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
    public static final int CARTYPE_SIYU_2017_LO = 2610;
    public static final int CARTYPE_SLS2007_HI = 95;
    public static final int CARTYPE_SLS2007_LO = 94;
    public static final int CARTYPE_SLS_HI = 89;
    public static final int CARTYPE_SLS_LO = 88;
    public static final int CARTYPE_SR7_HI = 7700;
    public static final int CARTYPE_SR7_LO = 7600;
    public static final int CARTYPE_SRX_2008_HI = 1470;
    public static final int CARTYPE_SRX_2008_LO = 1460;
    public static final int CARTYPE_SUBARU_XV = 244;
    public static final int CARTYPE_SUTENG_HI = 129;
    public static final int CARTYPE_SUTENG_LO = 128;
    public static final int CARTYPE_Sail3 = 5000;
    public static final int CARTYPE_SenyaR7_HI = 1120;
    public static final int CARTYPE_SenyaR7_LO = 1110;
    public static final int CARTYPE_Siyu2016_HI = 87;
    public static final int CARTYPE_Siyu2016_LO = 86;
    public static final int CARTYPE_Siyu2016_MID = 3660;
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
    public static final int CARTYPE_TUCSON_HI = 1920;
    public static final int CARTYPE_TUCSON_LO = 1910;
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
    public static final int CARTYPE_XIANDAI_IX25 = 2160;
    public static final int CARTYPE_XIANDAI_IX35 = 123;
    public static final int CARTYPE_XIANDAI_IX35_2018 = 215;
    public static final int CARTYPE_XIANDAI_IX35_LO = 2680;
    public static final int CARTYPE_XIANDAI_IX45 = 203;
    public static final int CARTYPE_XIANDAI_IX45_HI = 204;
    public static final int CARTYPE_XIMA_HI = 9600;
    public static final int CARTYPE_XIMA_LO = 9500;
    public static final int CARTYPE_XS2XJ_8A = 4400;
    public static final int CARTYPE_XS4XJ_8A = 4700;
    public static final int CARTYPE_XSK9_8A = 4660;
    public static final int CARTYPE_X_TRAIL_T30 = 283;
    public static final int CARTYPE_Xtrail_HI = 29;
    public static final int CARTYPE_Xtrail_HI_OLD = 9400;
    public static final int CARTYPE_Xtrail_LOW = 28;
    public static final int CARTYPE_Xtrail_LOW_LOW = 186;
    public static final int CARTYPE_Xtrail_LOW_OLD = 9300;
    public static final int CARTYPE_Xuanyi_HI = 65;
    public static final int CARTYPE_Xuanyi_HI_NEW = 79;
    public static final int CARTYPE_Xuanyi_LO = 64;
    public static final int CARTYPE_Xuanyi_LO_NEW = 78;
    public static final int CARTYPE_YAGE7 = 2710;
    public static final int CARTYPE_YIDONG_HI = 2380;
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
    public static final int CARTYPE_kewozi_HI = 1530;
    public static final int CARTYPE_kewozi_LO = 1520;
    public static final int CARTYPE_ruihu_1376 = 3900;
    public static final int CARTYPE_ruizhi = 44;
    public static final int CARTYPE_sonata8_1376 = 76;
    public static final int CARTYPE_sonata8_HI_HI = 77;
    public static final int CARTYPE_yema = 45;
    public static final int CARTYPE_yema_HI = 46;
    public static final int CARTYPE_yinglang_HI_NEW = 110;
    public static final int CARTYPE_yinglang_LO_NEW = 109;
    public static final String CAR_AIR_DATA = "EventUtils.CAR_AIR_DATA";
    public static final byte CAR_AIR_KEY_AC = 8;
    public static final byte CAR_AIR_KEY_AC_MAX = 9;
    public static final byte CAR_AIR_KEY_AQS = 14;
    public static final byte CAR_AIR_KEY_AUTO = 7;
    public static final byte CAR_AIR_KEY_DOOR_LOCK = 36;
    public static final byte CAR_AIR_KEY_DUAL = 10;
    public static final byte CAR_AIR_KEY_ESP = 35;
    public static final byte CAR_AIR_KEY_FAN_ADD = 1;
    public static final byte CAR_AIR_KEY_FAN_ADD_REAR = 28;
    public static final byte CAR_AIR_KEY_FAN_DOWN = 24;
    public static final byte CAR_AIR_KEY_FAN_MID = 23;
    public static final byte CAR_AIR_KEY_FAN_MID_DOWN = 27;
    public static final byte CAR_AIR_KEY_FAN_SUB = 2;
    public static final byte CAR_AIR_KEY_FAN_SUB_REAR = 29;
    public static final byte CAR_AIR_KEY_FAN_UP = 22;
    public static final byte CAR_AIR_KEY_FAN_UP_DOWN = 25;
    public static final byte CAR_AIR_KEY_FAN_UP_MID = 26;
    public static final byte CAR_AIR_KEY_FWndMaxDefrost = 15;
    public static final byte CAR_AIR_KEY_HUAFEN = 34;
    public static final byte CAR_AIR_KEY_INNER_LOOP = 12;
    public static final byte CAR_AIR_KEY_LEFT_SEAT_COLD = 17;
    public static final byte CAR_AIR_KEY_LEFT_SEAT_HOT = 18;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_ADD = 3;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_ADD_REAR = 30;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_SUB = 4;
    public static final byte CAR_AIR_KEY_LEFT_TEMP_SUB_REAR = 31;
    public static final byte CAR_AIR_KEY_MODE = 21;
    public static final byte CAR_AIR_KEY_NONE = -1;
    public static final byte CAR_AIR_KEY_OUT_LOOP = 13;
    public static final byte CAR_AIR_KEY_POWER = 0;
    public static final byte CAR_AIR_KEY_REAR = 11;
    public static final byte CAR_AIR_KEY_RIGHT_SEAT_COLD = 19;
    public static final byte CAR_AIR_KEY_RIGHT_SEAT_HOT = 20;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_ADD = 5;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_ADD_REAR = 32;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_SUB = 6;
    public static final byte CAR_AIR_KEY_RIGHT_TEMP_SUB_REAR = 33;
    public static final byte CAR_AIR_KEY_RWndMaxDefrost = 16;
    public static final byte CAR_AIR_KEY_WHEET_HOT = 37;
    public static final String CAR_AUTOMATIC_PARKING = "Car_automatic_parking";
    public static final String CAR_AUTOMATIC_PARKING_INFO = "Car_automatic_parking_info";
    public static final String CAR_BASIC_DATA = "EventUtils.CAR_BASIC_DATA";
    public static final String CAR_CAN_DATA = "EventUtils.CAR_CAN_DATA";
    public static final String CAR_DOOR_DATA = "EventUtils.CAR_DOOR_DATA";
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
    public static final String CAR_TULE_AVM_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_AVM_EVT";
    public static final String CAR_TULE_AVM_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_AVM_EVT_TRA";
    public static final String CAR_TULE_XFY360_EVT = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_XFY360_EVT";
    public static final String CAR_TULE_XFY360_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.CAR_TULE_XFY360_EVT_TRA";
    public static final String CKLH_NAV_OPTION = "com.szchoiceway.EventUtils.CKLH_NAV_OPTION";
    public static final byte CMD_ARM_SEND_PASSWORD = 30;
    public static final byte CMD_ARM_SYS_RTC_TIME = 19;
    public static final byte CMD_BACK_RADAR = 32;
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
    public static final byte CMD_CAR_AIR = -95;
    public static final byte CMD_CRV_SIYU_COMPASS_STATUS = -46;
    public static final byte CMD_CRV_SIYU_MEDIA_STATUS = 33;
    public static final byte CMD_CRV_SIYU_TIME_STATUS = -47;
    public static final byte CMD_DEVICE_STATE = 56;
    public static final byte CMD_DISC_AUTO_IN = -126;
    public static final byte CMD_DSP_TYTE = 119;
    public static final byte CMD_DVD_FLIE_TYPE = 18;
    public static final byte CMD_DVD_RESET = 22;
    public static final byte CMD_DVD_TYPE = 33;
    public static final byte CMD_FACTORY_SET = 15;
    public static final byte CMD_FM_EVENT = 115;
    public static final byte CMD_FM_KEY = 2;
    public static final byte CMD_FREQ_SEL = -128;
    public static final byte CMD_GPS_SOUND_TYPE = 20;
    public static final byte CMD_HEAD_RADAR = 35;
    public static final byte CMD_KEY_AD = 126;
    public static final byte CMD_KEY_EVENT = 114;
    public static final byte CMD_LOUND = 123;
    public static final byte CMD_MAIN_VOL = 121;
    public static final byte CMD_MCU_8836_VALUE_INFO = -108;
    public static final byte CMD_MCU_ATA_DATA = -90;
    public static final byte CMD_MCU_CAR_AIR = -91;
    public static final byte CMD_MCU_HDMI_RESOLUTION_INFO = -107;
    public static final byte CMD_MCU_INIT = 124;
    public static final byte CMD_MCU_SEND_ADDR_84 = -124;
    public static final byte CMD_MCU_SEND_PASSWORD = -123;
    public static final byte CMD_MCU_SEND_RADAR_IR = -115;
    public static final byte CMD_MCU_UPGRADE = 14;
    public static final byte CMD_MENU_MOVE_DIR = 52;
    public static final byte CMD_MENU_TOUCH_POS = 51;
    public static final byte CMD_MODE = 1;
    public static final byte CMD_MODE_ASK = 112;
    public static final byte CMD_MODE_POWERON = -127;
    public static final byte CMD_MUTE = 120;
    public static final byte CMD_NOTIFY_MCU_GPSMODE = 39;
    public static final byte CMD_PANEL_SELECT = 23;
    public static final byte CMD_PLAY_STATE = 25;
    public static final byte CMD_RADIO_ONOFF = 125;
    public static final byte CMD_SEND_360_STATE = 68;
    public static final byte CMD_SEND_4B = 75;
    public static final byte CMD_SEND_4GRESET = 73;
    public static final byte CMD_SEND_8825_VALUE = 35;
    public static final byte CMD_SEND_APP_3Dh_INFO = -114;
    public static final byte CMD_SEND_APP_RADAR_INFO = 109;
    public static final byte CMD_SEND_ATA = 48;
    public static final byte CMD_SEND_AUDIO_VALUE = 34;
    public static final byte CMD_SEND_BAL_FAD_VALUE = 47;
    public static final byte CMD_SEND_BAUD_RATE = 69;
    public static final byte CMD_SEND_BLACK_SCREEN = 31;
    public static final byte CMD_SEND_BL_PWM = 46;
    public static final byte CMD_SEND_CPU_STATE = 80;
    public static final byte CMD_SEND_DIM = 36;
    public static final byte CMD_SEND_ENCODE_STATE = -104;
    public static final byte CMD_SEND_GPS_VOL = 38;
    public static final byte CMD_SEND_INFOR = 64;
    public static final byte CMD_SEND_INFO_2 = 16;
    public static final byte CMD_SEND_INTO_UPGRADE = 70;
    public static final byte CMD_SEND_IR_KEY = 65;
    public static final byte CMD_SEND_KEY_MUTE = 17;
    public static final byte CMD_SEND_MCU_RESET = 59;
    public static final byte CMD_SEND_MUTE_TIME = 76;
    public static final byte CMD_SEND_NAV_SND_STATE = 63;
    public static final byte CMD_SEND_NOTIFY_HAS_RADAR_SIGNAL = 41;
    public static final byte CMD_SEND_PHONE_NUM = 60;
    public static final byte CMD_SEND_RADA = 40;
    public static final byte CMD_SEND_RADAR_STATE = 67;
    public static final byte CMD_SEND_SLEEP_INFOR = -106;
    public static final byte CMD_SEND_STUDY_KEY_FLAG = -120;
    public static final byte CMD_SEND_TALK_TIME = 61;
    public static final byte CMD_SEND_TEST_MODE = 74;
    public static final byte CMD_SEND_TPMS_DATA = 37;
    public static final byte CMD_SEND_VOICE_STATE = 66;
    public static final byte CMD_SET_FM_FREQ = 12;
    public static final byte CMD_SET_MUTE = 10;
    public static final byte CMD_SWITCH_MODE_SND = 24;
    public static final byte CMD_SW_VOL = 21;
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
    public static final String CMMB_MODE_CLASS_NAME = "com.szchoiceway.navigation.CMMBActivity";
    public static final String CMMB_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String CRUZE_OLD_AIR_CLASS_NAME = "com.szchoiceway.canbus.GMOld.AirMainActivity";
    public static final String CRUZE_OLD_CONSOLE_CLASS_NAME = "com.szchoiceway.canbus.GMOld.GM_CarInfor_MainActivity";
    public static final String CRUZE_OLD_CONSOLE_PACKAGE_NAME = "com.szchoiceway.canbus";
    public static final int CarBaojun730_RZC = 2100;
    public static final int CarMazida6 = 3610;
    public static final int CarTYPE_ACCORD_L_Daojun = 58;
    public static final int CarTYPE_MALIBU_H = 49;
    public static final int CarTYPE_MALIBU_L = 50;
    public static final int CarTYPE_MALIBU_XL_HI = 140;
    public static final int CarTYPE_MALIBU_XL_LO = 139;
    public static final String DDBOX_KEY_NEXT = "com.glsx.ddbox.audiofocus.playnext";
    public static final String DDBOX_KEY_PREV = "com.glsx.ddbox.audiofocus.playpre";
    public static final String DLNA_MODE_CONNECTED_CLASS_NAME = "com.zjinnova.android.zlink.features.dlna.DlnaActivity";
    public static final String DVD_MODE_CLASS_NAME = "com.szchoiceway.dvdplayer.DVDActivity";
    public static final String DVD_MODE_CLASS_NAME_NAV = "com.szchoiceway.navigation.DVDActivity";
    public static final String DVD_MODE_PACKAGE_NAME = "com.szchoiceway.dvdplayer";
    public static final String DVD_MODE_PACKAGE_NAME_NAV = "com.szchoiceway.navigation";
    public static final byte DVR_FASTBACKWARD = 1;
    public static final byte DVR_FASTFORWARD = 2;
    public static final byte DVR_FORMAT = 3;
    public static final byte DVR_MENU = 4;
    public static final String DVR_MODE_CLASS_NAME = "com.szchoiceway.navigation.DVRActivity";
    public static final String DVR_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final byte DVR_PLAY = 0;
    private static final double EARTH_RADIUS = 6378137.0d;
    public static final int EQ_TYPE_BALFAD = 3;
    public static final int EQ_TYPE_BMT = 1;
    public static final int EQ_TYPE_BMT_FRE = 5;
    public static final int EQ_TYPE_LOUDNESS = 4;
    public static final int EQ_TYPE_SND_EFFECT = 2;
    public static final int EVENT_BACKCAR_END = 4100;
    public static final int EVENT_BACKCAR_END_DELAY = 4103;
    public static final int EVENT_BACKCAR_START = 4099;
    public static final int EVENT_BREAK_STATE = 4104;
    public static final int EVENT_BT_EVENT = 4101;
    public static final int EVENT_CAMERA_STATUS = 4107;
    public static final String EVENT_DISCONNECT_BT = "EventUtils.EVENT_DISCONNECT_BT";
    public static final int EVENT_KEY_EVENT = 4098;
    public static final int EVENT_MODE_CHANGE = 4097;
    public static final int EVENT_NAV_SOUND_EVENT = 4108;
    public static final int EVENT_START = 4096;
    public static final int EVENT_WNDINTOP_EVENT = 4102;
    public static final String EVT_BACKCAR_NAME = "BACKCAR_STATE";
    public static final int EVT_END_BACKCAR = 502;
    public static final int EVT_START_BACKCAR = 501;
    public static final String EXIT_VIDEO_PLAYER_MODE = "com.szchoiceway.EXIT_VIDEO_PLAYER_MODE";
    public static final String EXPLORER_MODE_CLASS_NAME = "com.google.android.apps.chrome.Main";
    public static final String EXPLORER_MODE_PACKAGE_NAME = "com.android.chrome";
    public static final String EXTRA_AIR_BAG_LIGHT = "AirBagLight";
    public static final String EXTRA_AIR_VOICE = "AirVoiceKeyWord";
    public static final String EXTRA_AIR_VOICE_PARAM = "AirVoiceParam";
    public static final String EXTRA_APP_KEY_DIM = "VoiceKeyDIM";
    public static final String EXTRA_APP_KEY_MAINVOL = "VoiceKeyMAINVOL";
    public static final String EXTRA_APP_KEY_MUTE = "VoiceKeyMUTE";
    public static final String EXTRA_CAR_OUTSIDE_TEMP = "CarOutsideTemp";
    public static final String EXTRA_CLICK_SYS_KEYCODE = "Click_SysKeyCode";
    public static final String EXTRA_DAY_NIGHT_UIMODE = "Extra_Day_Night_UiMode";
    public static final String EXTRA_FLOAT_RADAR_ARRAY = "angle_signal";
    public static final String EXTRA_GPS_FIXED_STATE = "GpsFixedState";
    public static final String EXTRA_HOST_KEY = "HostKeyWord";
    public static final String EXTRA_HOST_STATUS_KEY = "HostKeyStatus";
    public static final String EXTRA_INT_ANGLE = "angle_signal";
    public static final String EXTRA_INT_SIGNAL = "backcar_signal";
    public static final String EXTRA_LAUNCHER_KEY_WORD = "LauncherKeyWord";
    public static final String EXTRA_SDCARD_STATE = "SDCardState";
    public static final String EXTRA_SERVICE_NAME = "serviceName";
    public static final String EXTRA_SERVICE_PACKAGENAME = "servicePackageName";
    public static final String EXTRA_SHOW_TOOL_WND_DATA = "EventUtils.ACTION_SHOW_TOOL_WND_DATA";
    public static final String EXTRA_SHOW_WND_DATA = "EventUtils.ACTION_SHOW_WND_DATA";
    public static final String EXTRA_SYS_KEY_CODE = "SysKeyCode";
    public static final String EXTRA_USB_STATE = "USBState";
    public static final String EXTRA_VOICE_KEY_WORD = "VoiceKeyWord";
    public static final String EXTRA_VOICE_PARAM = "VoiceParam";
    public static final String FILE_MANAGER_CLASS_NAME = "com.frames.filemanager.module.activity.FirstActivity";
    public static final String FILE_MANAGER_PACKAGE_NAME = "com.es.file.explorer.manager";
    public static final byte FM_BAND_NUM = 1;
    public static final byte FM_CURR_FREQ = 3;
    public static final byte FM_FREQ_LIST = 4;
    public static final byte FM_PS_NAME = 6;
    public static final byte FM_PTY_TYPE = 5;
    public static final byte FM_RDS_PI = 9;
    public static final byte FM_STATE = 0;
    public static final byte FM_TUNER_NUM = 2;
    public static final String FUNCTON_BACKCAR = "backcar";
    public static final String FUNCTON_BLUETOOTH = "bluetooth";
    public static final String FUNCTON_BRIGHTNESS = "brightness";
    public static final String FUNCTON_NAVI = "navi";
    public static final String FUNCTON_SEARCH = "search";
    public static final String FUNCTON_VOL = "volume";
    public static final int HANDLER_ACC_AUTO_START_APP_EVT = 294;
    public static final int HANDLER_ACC_ON_START_THIRD_SERVICE_EVT = 295;
    public static final int HANDLER_ACC_OPEN_CLOSE_EVENT = 305;
    public static final int HANDLER_ACC_POWER_OFF_EVT = 289;
    public static final int HANDLER_ACC_SLEEP_LAST_MODE = 290;
    public static final int HANDLER_ACC_SLEEP_OFF_THREAD_EVT = 293;
    public static final int HANDLER_ATSL_KEY_UP_EVENT = 235;
    public static final int HANDLER_AUTO_RUN_GPS = 240;
    public static final int HANDLER_BACKCAR_END = 251;
    public static final int HANDLER_BACKCAR_START = 250;
    public static final int HANDLER_BACKCAR_START_DELAY = 304;
    public static final int HANDLER_BACKCAR_TRACK = 254;
    public static final int HANDLER_BREAK_EVENT = 230;
    public static final int HANDLER_BTMUSIC_UNMUTE_EVENT = 238;
    public static final int HANDLER_CAN_KEY_EVENT = 247;
    public static final int HANDLER_CAN_VOL_EVENT = 245;
    public static final int HANDLER_CAR_AUX_EVENT = 242;
    public static final int HANDLER_CHECK_CARPLAY = 300;
    public static final int HANDLER_CHECK_RADAR = 257;
    public static final int HANDLER_CHECK_USB_DVR = 288;
    public static final int HANDLER_CHECK_VALID_MODE = 301;
    public static final int HANDLER_CHECK_VOL_CHANGE = 231;
    public static final int HANDLER_CLOSE_SERIAL_PORT_EVT = 291;
    public static final int HANDLER_DAY_NIGHT_MODE_EVENT = 239;
    public static final int HANDLER_DELAY_CLOSED_RADAR_EVENT = 241;
    public static final int HANDLER_DVD_CONNECTED_EVT = 259;
    public static final int HANDLER_DVD_DISCONNECTED_EVT = 260;
    public static final int HANDLER_HDMI_OUTPUT_EVENT = 306;
    public static final int HANDLER_HIDE_VOL_TIP = 253;
    public static final int HANDLER_INIT_EVENT_STATE = 246;
    public static final int HANDLER_INIT_OTHER_PARAM = 255;
    public static final int HANDLER_INIT_SCREEN_ORIEN = 244;
    public static final int HANDLER_KILL_THIRD_APP_EVT = 314;
    public static final int HANDLER_LAMP_CONNECTION_EVT = 268;
    public static final int HANDLER_LEFT_SIGHT_CONNECTION_EVT = 270;
    public static final int HANDLER_MENU_TOUCH_POS = 252;
    public static final int HANDLER_MODE_ACTIVITY = 249;
    public static final int HANDLER_OPEN_SERIAL_PORT_EVT = 292;
    public static final int HANDLER_OS_BACKCAR_END = 237;
    public static final int HANDLER_QUIT = 256;
    public static final int HANDLER_RADAR_DATA = 248;
    public static final int HANDLER_RADAR_DATA_NOT_KILL_TIMER = 234;
    public static final int HANDLER_REFRESH_ALL_SIGNAL_CLUSTER = 302;
    public static final int HANDLER_REFRESH_CAN_INFOR = 236;
    public static final int HANDLER_RIGHT_SIGHT_CONNECTION_EVT = 269;
    public static final int HANDLER_RUN_LAST_MODE = 232;
    public static final int HANDLER_SAVE_OSCFG_EVENT = 309;
    public static final int HANDLER_SEND_HEARTBEAT_EVENT = 267;
    public static final int HANDLER_SEND_TOUCH_SOUND_EVT = 34960;
    public static final int HANDLER_SET_DHW_CID_EVT = 318;
    public static final int HANDLER_SET_SIM_DATA_CONNECT_EVT = 319;
    public static final int HANDLER_SHOW_CHWY_ALERT_WINDOW = 303;
    public static final int HANDLER_SHOW_DEMOMODE_EVT = 312;
    public static final int HANDLER_SHOW_MCU_VCOM_AVDD_EVT = 313;
    public static final int HANDLER_SHOW_STATUS_BAR = 297;
    public static final int HANDLER_SHOW_TASK_LIST_EVT = 315;
    public static final int HANDLER_SOFTKEYBORAD_HIDE_EVENT = 308;
    public static final int HANDLER_SOFTKEYBORAD_SHOW_EVENT = 307;
    public static final int HANDLER_START_XYQ_360CAMERA_SERVICE_EVT = 311;
    public static final int HANDLER_SYS_TO_APP_CHANGE_BRIGHTESS_EVT = 316;
    public static final int HANDLER_TEST = 100;
    public static final int HANDLER_USB_CONNECTED_EVT = 261;
    public static final int HANDLER_USB_DISCONNECTED_EVT = 262;
    public static final int HANDLER_WNDINTOP_EVENT = 243;
    public static final String HBCP_EVT_AV_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_AV_STATUS";
    public static final String HBCP_EVT_CONTACT_ADDRESS = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_ADDRESS";
    public static final String HBCP_EVT_CONTACT_NAME = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_NAME";
    public static final String HBCP_EVT_CONTACT_NUM = "com.szchoiceway.btsuite.HBCP_EVT_CONTACT_NUM";
    public static final String HBCP_EVT_DEVICE_NAME = "com.szchoiceway.btsuite.HBCP_EVT_DEVICE_NAME";
    public static final String HBCP_EVT_DEVICE_PINCODE = "com.szchoiceway.btsuite.HBCP_EVT_DEVICE_PINCODE";
    public static final String HBCP_EVT_HIDE_ACTIVITY = "com.szchoiceway.btsuite.HBCP_EVT_MAIN_HIDE";
    public static final String HBCP_EVT_HSHF_GET_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_HSHF_GET_STATUS";
    public static final String HBCP_EVT_HSHF_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_HSHF_STATUS";
    public static final String HBCP_EVT_OBD_DEV_STATUS = "com.szchoiceway.btsuite.HBCP_EVT_OBD_DEV_STATUS";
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
    public static final int HBCP_STATUS_OBD_CONNECTED = 3;
    public static final int HBCP_STATUS_OBD_INITIALISING = 0;
    public static final int HBCP_STATUS_OBD_INITIATING = 2;
    public static final int HBCP_STATUS_OBD_READY = 1;
    public static final String HDMI_MODE_CLASS_NAME = "com.szchoiceway.navigation.HDMIActivity";
    public static final String HDMI_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String HICAR_MODE_CLASS_NAME = "com.huawei.hicar.app.HiCarActivity";
    public static final String HICAR_MODE_CONNECTED_CLASS_NAME = "com.zjinnova.android.zlink.features.launcher.HiCarActivity";
    public static final String HICAR_MODE_PACKAGE_NAME = "com.huawei.hicar";
    public static final String INTENT_EXTRA_INT_KEYNAME = "com.szchoiceway.btsuite.DATA_INT";
    public static final String INTENT_EXTRA_STR_KEYNAME = "com.szchoiceway.btsuite.DATA_STR";
    public static final String IPOD_MODE_CLASS_NAME = "com.szchoiceway.ipod.MainActivity";
    public static final String IPOD_MODE_PACKAGE_NAME = "com.szchoiceway.ipod";
    public static final String IS_360CAMERA_START = "com.szchoiceway.eventcenter.EventUtils.IS_360CAMERA_START";
    public static final byte KEY_STATE_DOWN = 1;
    public static final byte KEY_STATE_KEEPDOWN = 2;
    public static final byte KEY_STATE_UP = 0;
    public static final byte KSP_PORSCHE_KEY_BACK = 4;
    public static final byte KSP_PORSCHE_KEY_CAR = 11;
    public static final byte KSP_PORSCHE_KEY_DPT = 3;
    public static final byte KSP_PORSCHE_KEY_ENTER = 14;
    public static final byte KSP_PORSCHE_KEY_HOME = 12;
    public static final byte KSP_PORSCHE_KEY_L_TUNE_L = 16;
    public static final byte KSP_PORSCHE_KEY_L_TUNE_R = 15;
    public static final byte KSP_PORSCHE_KEY_MAP = 8;
    public static final byte KSP_PORSCHE_KEY_MEDIA = 6;
    public static final byte KSP_PORSCHE_KEY_MUTE = 13;
    public static final byte KSP_PORSCHE_KEY_NAVI = 7;
    public static final byte KSP_PORSCHE_KEY_NEXT = 2;
    public static final byte KSP_PORSCHE_KEY_NONE = 0;
    public static final byte KSP_PORSCHE_KEY_PHONE = 10;
    public static final byte KSP_PORSCHE_KEY_PREV = 1;
    public static final byte KSP_PORSCHE_KEY_RADIO = 5;
    public static final byte KSP_PORSCHE_KEY_R_TUNE_L = 17;
    public static final byte KSP_PORSCHE_KEY_R_TUNE_R = 18;
    public static final byte KSP_PORSCHE_KEY_SOURCE = 9;
    public static final String LAMP_CONNECTION_CHANGE = "com.szchoiceway.eventcenter.LAMP_STATUS";
    public static final String LAUNCHER_EXTRA = "zxw_Launcher";
    public static final int LEAVE_STANDBY_EVENT = 4105;
    public static final int LOGOTYPE_2012SLS = 21;
    public static final int LOGOTYPE_2017_MAGOTAN = 28;
    public static final int LOGOTYPE_ACCORD = 6;
    public static final int LOGOTYPE_ATS = 5;
    public static final int LOGOTYPE_CC = 11;
    public static final int LOGOTYPE_CRUZE = 9;
    public static final int LOGOTYPE_CT6 = 19;
    public static final int LOGOTYPE_CTS = 16;
    public static final int LOGOTYPE_DEFAULT = 1;
    public static final int LOGOTYPE_EDGE = 4;
    public static final int LOGOTYPE_EXPLORER = 20;
    public static final int LOGOTYPE_FOCUS = 7;
    public static final int LOGOTYPE_GOLF7 = 18;
    public static final int LOGOTYPE_KUGA = 2;
    public static final int LOGOTYPE_MAGOTAN = 10;
    public static final int LOGOTYPE_MONDEO = 3;
    public static final int LOGOTYPE_NONE = 0;
    public static final int LOGOTYPE_PASSCAT = 14;
    public static final int LOGOTYPE_R36 = 15;
    public static final int LOGOTYPE_REGAL = 8;
    public static final int LOGOTYPE_SAGITAR = 17;
    public static final int LOGOTYPE_SRX = 12;
    public static final int LOGOTYPE_XTS = 13;
    public static final String MCU_3DH_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_3DH_INFO";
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
    public static final String MCU_CAR_CAN_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO";
    public static final String MCU_CAR_CAN_PLUG_IN_RADAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_PLUG_IN_RADAR_INFO";
    public static final String MCU_CAR_CAN_RADAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_RADAR_INFO";
    public static final String MCU_CAR_DOOR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_DOOR_INFO";
    public static final String MCU_CAR_RIGHT_SIGH_EVT = "com.szchoiceway.eventcenter.EventUtils.MCU_CAR_RIGHT_SIGH_EVT";
    public static final String MCU_CMD_DATA = "EventUtils.MCU_CMD_DATA";
    public static final String MCU_EQ_INFOR = "com.szchoiceway.eventcenter.EventUtils.MCU_EQ_INFOR";
    public static final String MCU_EQ_TYPE = "EventUtils.MCU_EQ_TYPE";
    public static final byte MCU_KEY1_12 = -50;
    public static final byte MCU_KEY1_14 = -49;
    public static final byte MCU_KEY1_2 = -56;
    public static final byte MCU_KEY1_3 = -55;
    public static final byte MCU_KEY1_4 = -54;
    public static final byte MCU_KEY1_5 = -51;
    public static final byte MCU_KEY2_1 = -53;
    public static final byte MCU_KEY2_10 = -52;
    public static final byte MCU_KEY_AB = 86;
    public static final byte MCU_KEY_AC = 91;
    public static final byte MCU_KEY_AIR_MODE = 106;
    public static final byte MCU_KEY_AIR_SW = 95;
    public static final byte MCU_KEY_AMS = 12;
    public static final byte MCU_KEY_ANGLE = 31;
    public static final byte MCU_KEY_APPLIST = -72;
    public static final byte MCU_KEY_APPLY = 109;
    public static final byte MCU_KEY_APS = 13;
    public static final byte MCU_KEY_AUTO = 94;
    public static final byte MCU_KEY_AUX = 105;
    public static final byte MCU_KEY_BACK_CAM = -6;
    public static final byte MCU_KEY_BEEP = -15;
    public static final byte MCU_KEY_BLACK = 21;
    public static final byte MCU_KEY_BLANK_SCREEN = -126;
    public static final byte MCU_KEY_BLOW_FONT = 92;
    public static final byte MCU_KEY_BLOW_REVERSE = 93;
    public static final byte MCU_KEY_BND = 14;
    public static final byte MCU_KEY_BT = 59;
    public static final byte MCU_KEY_CARPLAY = -120;
    public static final byte MCU_KEY_CAR_CAM = 102;
    public static final byte MCU_KEY_CAR_Gauges = -118;
    public static final byte MCU_KEY_CAR_INDEX1 = 117;
    public static final byte MCU_KEY_CAR_INDEX2 = 118;
    public static final byte MCU_KEY_CAR_INDEX3 = 119;
    public static final byte MCU_KEY_CAR_MEDIA = 115;
    public static final byte MCU_KEY_CAR_POWER = -125;
    public static final byte MCU_KEY_CLEAR = 83;
    public static final byte MCU_KEY_CLOCK = 73;
    public static final byte MCU_KEY_CMMB = 62;
    public static final byte MCU_KEY_CUSTOMIZE = 120;
    public static final byte MCU_KEY_DIM = -10;
    public static final byte MCU_KEY_DISP = 10;
    public static final byte MCU_KEY_DISPLAY = 32;
    public static final byte MCU_KEY_DOWN = 26;
    public static final byte MCU_KEY_DUAL = 88;
    public static final byte MCU_KEY_DVD = 57;
    public static final byte MCU_KEY_DVD_MENU = 84;
    public static final byte MCU_KEY_DVR = 111;
    public static final byte MCU_KEY_EJECT = 15;
    public static final int MCU_KEY_ENCODE1_DN = 161;
    public static final int MCU_KEY_ENCODE1_UP = 160;
    public static final int MCU_KEY_ENCODE2_DN = 163;
    public static final int MCU_KEY_ENCODE2_UP = 162;
    public static final byte MCU_KEY_ENTER = 28;
    public static final byte MCU_KEY_EQ = 51;
    public static final int MCU_KEY_EXIT = 511;
    public static final byte MCU_KEY_Explorer_MODE = 108;
    public static final byte MCU_KEY_FAN_ADD = 99;
    public static final byte MCU_KEY_FAN_SUB = 98;
    public static final byte MCU_KEY_FF = 7;
    public static final byte MCU_KEY_FILE_LIST = -76;
    public static final byte MCU_KEY_FORCE_EJECT = 56;
    public static final byte MCU_KEY_FRONT_SIGH = 124;
    public static final byte MCU_KEY_GOTO = 47;
    public static final byte MCU_KEY_HANGUP = 22;
    public static final byte MCU_KEY_HUD = 121;
    public static final byte MCU_KEY_IDLE = -8;
    public static final String MCU_KEY_INFOR_ACTION = "com.szchoiceway.eventcenter.EventUtils.MCU_KEY_INFOR";
    public static final byte MCU_KEY_JING = -73;
    public static final byte MCU_KEY_LEFT = 24;
    public static final byte MCU_KEY_LEFT_SIGH = 123;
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
    public static final int MCU_KEY_PANEL_INDEX1 = 164;
    public static final int MCU_KEY_PANEL_INDEX10 = 173;
    public static final int MCU_KEY_PANEL_INDEX11 = 174;
    public static final int MCU_KEY_PANEL_INDEX12 = 175;
    public static final int MCU_KEY_PANEL_INDEX13 = 176;
    public static final int MCU_KEY_PANEL_INDEX14 = 177;
    public static final int MCU_KEY_PANEL_INDEX15 = 178;
    public static final int MCU_KEY_PANEL_INDEX2 = 165;
    public static final int MCU_KEY_PANEL_INDEX3 = 166;
    public static final int MCU_KEY_PANEL_INDEX4 = 167;
    public static final int MCU_KEY_PANEL_INDEX5 = 168;
    public static final int MCU_KEY_PANEL_INDEX6 = 169;
    public static final int MCU_KEY_PANEL_INDEX7 = 170;
    public static final int MCU_KEY_PANEL_INDEX8 = 171;
    public static final int MCU_KEY_PANEL_INDEX9 = 172;
    public static final byte MCU_KEY_PAUSE = -75;
    public static final byte MCU_KEY_PHONE_APP = 110;
    public static final byte MCU_KEY_PHONE_LICK = -116;
    public static final byte MCU_KEY_PIP = -16;
    public static final byte MCU_KEY_PLAY = 4;
    public static final byte MCU_KEY_PLAYPAUSE = 6;
    public static final byte MCU_KEY_POWER = 1;
    public static final byte MCU_KEY_POWEROFF = -7;
    public static final byte MCU_KEY_PREV = 3;
    public static final byte MCU_KEY_PROG = 72;
    public static final byte MCU_KEY_RADIO = 54;
    public static final byte MCU_KEY_RADIO_AM = -47;
    public static final byte MCU_KEY_RADIO_FM = -48;
    public static final byte MCU_KEY_RADIO_NEXT = 70;
    public static final byte MCU_KEY_RADIO_PREV = 71;
    public static final byte MCU_KEY_RANDOM = 30;
    public static final byte MCU_KEY_RELEASE = -4;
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
    public static final byte MCU_KEY_SYS_ESC = 78;
    public static final byte MCU_KEY_SYS_HOME = 76;
    public static final byte MCU_KEY_SYS_MENU = 77;
    public static final byte MCU_KEY_SYS_WINCE = 79;
    public static final byte MCU_KEY_TAB = 89;
    public static final byte MCU_KEY_TALK = 23;
    public static final byte MCU_KEY_TASK_LIST = 113;
    public static final byte MCU_KEY_TFT_CLOSE = 75;
    public static final byte MCU_KEY_TFT_LONG_CLOSE = 81;
    public static final byte MCU_KEY_TFT_LONG_OPEN = 80;
    public static final byte MCU_KEY_TFT_OPEN = 74;
    public static final byte MCU_KEY_TITLE = 52;
    public static final byte MCU_KEY_TOUCH = 63;
    public static final byte MCU_KEY_TOUCH_CAL = -11;
    public static final byte MCU_KEY_TV = 61;
    public static final byte MCU_KEY_UP = 25;
    public static final String MCU_KEY_VALUE = "EventUtils.MCU_KEY_VALUE";
    public static final byte MCU_KEY_VOL_ADD = 18;
    public static final byte MCU_KEY_VOL_ADD_3VOL = -3;
    public static final byte MCU_KEY_VOL_SUB = 19;
    public static final byte MCU_KEY_VOL_SUB_3VOL = -2;
    public static final byte MCU_KEY_WAKE_UP = -57;
    public static final int MCU_KEY_WHEEL_INDEX1 = 141;
    public static final int MCU_KEY_WHEEL_INDEX10 = 150;
    public static final int MCU_KEY_WHEEL_INDEX11 = 151;
    public static final int MCU_KEY_WHEEL_INDEX12 = 152;
    public static final int MCU_KEY_WHEEL_INDEX13 = 153;
    public static final int MCU_KEY_WHEEL_INDEX14 = 154;
    public static final int MCU_KEY_WHEEL_INDEX15 = 155;
    public static final int MCU_KEY_WHEEL_INDEX2 = 142;
    public static final int MCU_KEY_WHEEL_INDEX3 = 143;
    public static final int MCU_KEY_WHEEL_INDEX4 = 144;
    public static final int MCU_KEY_WHEEL_INDEX5 = 145;
    public static final int MCU_KEY_WHEEL_INDEX6 = 146;
    public static final int MCU_KEY_WHEEL_INDEX7 = 147;
    public static final int MCU_KEY_WHEEL_INDEX8 = 148;
    public static final int MCU_KEY_WHEEL_INDEX9 = 149;
    public static final byte MCU_KEY_XING = -74;
    public static final byte MCU_KEY_YIKA_MODE = 107;
    public static final byte MCU_KEY_ZOOM = 35;
    public static final String MCU_MSG_BACKCAR_END_EVT = "com.choiceway.eventcenter.EventUtils.MCU_MSG_BACKCAR_END";
    public static final String MCU_MSG_BACKCAR_START_EVT = "com.choiceway.eventcenter.EventUtils.MCU_MSG_BACKCAR_START";
    public static final String MCU_MSG_BRAKE_EVT = "com.choiceway.eventcenter.EventUtils.MCU_MSG_BRAKE_EVT";
    public static final String MCU_MSG_CAN_ALL_INFO = "com.choiceway.eventcenter.EventUtils.MCU_MSG_CAN_ALL_INFO";
    public static final String MCU_MSG_CAN_ATADATA = "com.choiceway.eventcenter.EventUtils.onCmdMcuATAData";
    public static final String MCU_MSG_CAR_AIR = "com.szchoiceway.eventcenter.EventUtils.CMD_CAR_AIR";
    public static final String MCU_MSG_CAR_INFO = "com.szchoiceway.eventcenter.EventUtils.MCU_MSG_CAR_INFO";
    public static final String MCU_MSG_CAR_PARSE_CMD = "com.szchoiceway.eventcenter.EventUtils.MCU_MSG_CAR_PARSE_CMD";
    public static final String MCU_MSG_MAIL_VOL = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MAIL_VOL";
    public static final String MCU_MSG_MAIL_VOL_VAL = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MAIL_VOL_VAL";
    public static final String MCU_MSG_MUTE_STATE = "com.choiceway.eventcenter.EventUtils.MCU_MSG_MUTE_STATE";
    public static final String MCU_MSG_SHOW_VOL_WND = "com.choiceway.eventcenter.EventUtils.MCU_MSG_SHOW_VOL_WND";
    public static final byte MCU_SEND_8825_VALUE = -122;
    public static final String MIRROR_MODE_CONNECTED_CLASS_NAME = "com.zjinnova.android.zlink.features.launcher.MirrorActivity";
    public static final String MOVIE_MODE_CLASS_NAME = "com.szchoiceway.videoplayer.MainActivity";
    public static final String MOVIE_MODE_PACKAGE_NAME = "com.szchoiceway.videoplayer";
    public static final int MSG_CHECK_ACTIVITY = 296;
    public static final String MSG_EVENT_BACKCAR = "com.szchoiceway.backcarevent.BACKCAR";
    public static final byte MTK_SEND_LCD_ASCII = 6;
    public static final String MUSIC_MODE_CLASS_NAME = "com.szchoiceway.musicplayer.MainActivity";
    public static final String MUSIC_MODE_PACKAGE_NAME = "com.szchoiceway.musicplayer";
    public static final String NAV_MODE_CLASS_NAME = "com.szchoiceway.navigation.MainActivity";
    public static final String NAV_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final String NAV_SET_GOTO_PAGE = "com.szchoiceway.NaviSettings.GotoPage";
    public static final byte OPEL_KEY_BC = 3;
    public static final byte OPEL_KEY_CD_MP3 = 7;
    public static final byte OPEL_KEY_EIGHT = 15;
    public static final byte OPEL_KEY_FIVE = 12;
    public static final byte OPEL_KEY_FM_AM = 6;
    public static final byte OPEL_KEY_FOUR = 11;
    public static final byte OPEL_KEY_LEFT = 4;
    public static final byte OPEL_KEY_NINE = 16;
    public static final byte OPEL_KEY_NONE = 0;
    public static final byte OPEL_KEY_OK = 1;
    public static final byte OPEL_KEY_ONE = 8;
    public static final byte OPEL_KEY_RIGHT = 5;
    public static final byte OPEL_KEY_SETTING = 2;
    public static final byte OPEL_KEY_SEVEN = 14;
    public static final byte OPEL_KEY_SIX = 13;
    public static final byte OPEL_KEY_THREE = 10;
    public static final byte OPEL_KEY_TWO = 9;
    public static final String PERMISSION_CHOICEWAY_BROADCAST = "com.szchoiceway.permission.broadcast";
    public static final String PHONEAPP_MODE_CLASS_NAME = "net.easyconn.WelcomeActivity";
    public static final String PHONEAPP_MODE_CLASS_NAME_ZXW = "net.easyconn.ui.Zxw11MainActivity";
    public static final String PHONEAPP_MODE_PACKAGE_NAME = "net.easyconn";
    public static final String PICTURE_MODE_CLASS_NAME = "com.alensw.PicFolder.GalleryActivity";
    public static final String PICTURE_MODE_PACKAGE_NAME = "com.alensw.PicFolder";
    public static final String PLAYER_STATE = "PlayState";
    public static final String PLAYER_STATE_CUR_TIMER = "CurrTimer";
    public static final String PLAYER_STATE_TOT_TIMER = "TotTimer";
    public static final String QX50_CAR_SET = "QX50_CAR_SET_INFO";
    public static final String QX50_CAR_SET_INFO = "EventUtils.QX50_CAR_SET_INFO";
    public static final byte RADIO_AF = 21;
    public static final int RADIO_AM = 31;
    public static final byte RADIO_AMS = 18;
    public static final byte RADIO_AM_BND1 = 29;
    public static final byte RADIO_APS = 13;
    public static final byte RADIO_BAND_NUM = 7;
    public static final byte RADIO_BND = 24;
    public static final byte RADIO_CH_DOWN = 26;
    public static final byte RADIO_CH_UP = 25;
    public static final String RADIO_EVENT_INFOR = "com.szchoiceway.eventcenter.EventUtils.RADIO_EVENT_INFOR";
    public static final String RADIO_EVENT_MSG_ID = "EventUtils.RADIO_EVENT_MSG_ID";
    public static final int RADIO_FM = 30;
    public static final byte RADIO_FM_BND1 = 27;
    public static final byte RADIO_FM_BND2 = 28;
    public static final byte RADIO_FREQ_DOWN = 15;
    public static final byte RADIO_FREQ_LIST = 8;
    public static final byte RADIO_FREQ_UP = 14;
    public static final byte RADIO_LOC_DX = 20;
    public static final byte RADIO_L_NUM1 = 7;
    public static final byte RADIO_L_NUM2 = 8;
    public static final byte RADIO_L_NUM3 = 9;
    public static final byte RADIO_L_NUM4 = 10;
    public static final byte RADIO_L_NUM5 = 11;
    public static final byte RADIO_L_NUM6 = 12;
    public static final String RADIO_MODE_CLASS_NAME = "com.szchoiceway.radio.MainActivity";
    public static final String RADIO_MODE_PACKAGE_NAME = "com.szchoiceway.radio";
    public static final byte RADIO_NONE = 0;
    public static final byte RADIO_NUM1 = 1;
    public static final byte RADIO_NUM2 = 2;
    public static final byte RADIO_NUM3 = 3;
    public static final byte RADIO_NUM4 = 4;
    public static final byte RADIO_NUM5 = 5;
    public static final byte RADIO_NUM6 = 6;
    public static final byte RADIO_PTY = 22;
    public static final byte RADIO_SEEK_DOWN = 17;
    public static final byte RADIO_SEEK_UP = 16;
    public static final byte RADIO_ST_MONO = 19;
    public static final byte RADIO_TA = 23;
    public static final String REQ_DVR_STATUS_ACTION = "req.dvr.status.action";
    public static final String RESQ_DVR_STATUS_ACTION = "resp.dvr.status.action";
    public static final String SEND_APP_ACTION_EVT = "com.szchoiceway.SEND_APP_ACTION_EVT";
    public static final String SEND_QX50_CAR_SET = "SEND_QX50_CAR_SET_INFO";
    public static final String SEND_QX50_CAR_SET_INFO = "EventUtils..SEND_QX50_CAR_SET_INFO";
    public static final String SET_DAY_LIGHT_KEY = "Set_Day_Light";
    public static final String SET_MODE_CLASS_NAME = "com.szchoiceway.settings.MainActivity";
    public static final String SET_MODE_PACKAGE_NAME = "com.szchoiceway.settings";
    public static final String SET_NIGHT_LIGHT_KEY = "Set_Night_Light";
    public static final String SHOW_CAR_AIR_EVT = "com.szchoiceway.eventcenter.EventUtils.SHOW_CAR_AIR_EVT";
    public static final String SHOW_CAR_CONSOLE = "com.szchoiceway.eventcenter.EventUtils.SHOW_CAR_CONSOLE";
    public static final String SHOW_CAR_SPEED_EVENT = "com.szchoiceway.eventcenter.EventUtils.SHOW_CAR_SPEED_EVENT";
    public static final String SIDEBAR_FUNCTION_ACTION = "Sidebar_function_action";
    public static final String SIDEBAR_FUNCTION_EXTRA = "Sidebar_function_extra";
    public static final String SMART_360_PACKAGE_NAME = "com.sjs.vrbackcarapp";
    public static final String SMART_360_SERVICE_NAME = "com.sjs.vrbackcarapp.AutoStartService";
    public static final String START_YUNZHISHENG_SRV_NAME = "com.unisound.gui.zxw";
    public static final String STATUSBAR_HIDE_BACK = "com.szchoiceway.eventCenter.EventUtils.STATUSBAR_HIDE_BACK";
    public static final String STATUSBAR_SHOW_BACK = "com.szchoiceway.eventCenter.EventUtils.STATUSBAR_SHOW_BACK";
    public static final String STEER_WHEEL_INFOR = "com.choiceway.eventcenter.EventUtils.STEER_WHEEL_INFOR";
    public static final String STEER_WHEEL_INFOR_LPARAM = "EventUtils.STEER_WHEEL_INFOR_LPARAM";
    public static final String STEER_WHEEL_INFOR_WPARAM = "EventUtils.STEER_WHEEL_INFOR_WPARAM";
    public static final String STEER_WHEEL_STATUS = "com.choiceway.eventcenter.EventUtils.STEER_WHEEL_STATUS";
    public static final String STEER_WHEEL_STUDY_STATUS = "EventUtils.STEER_WHEEL_STUDY_STATUS";
    public static final byte SYS_8825_UI_NUM = 7;
    public static final byte SYS_BAL_ADD = 8;
    public static final byte SYS_BAL_SUB = 9;
    public static final byte SYS_BASS_ADD = 2;
    public static final byte SYS_BASS_FREQ_ADD = 17;
    public static final byte SYS_BASS_FREQ_SUB = 18;
    public static final byte SYS_BASS_SUB = 3;
    public static final byte SYS_BEEP_ONOFF = 2;
    public static final byte SYS_EJECT = 15;
    public static final byte SYS_FAD_ADD = 10;
    public static final byte SYS_FAD_SUB = 11;
    public static final byte SYS_FM_ZONE = 1;
    public static final byte SYS_FORCE_EJECT = 16;
    public static final byte SYS_GPS_SND = 4;
    public static final byte SYS_INIT_AUDIO = 14;
    public static final byte SYS_LOUD = 13;
    public static final byte SYS_MID_ADD = 4;
    public static final byte SYS_MID_FREQ_ADD = 19;
    public static final byte SYS_MID_FREQ_SUB = 20;
    public static final byte SYS_MID_SUB = 5;
    public static final byte SYS_MUTE = 12;
    public static final byte SYS_PTY_NUM = 3;
    public static final byte SYS_RDS_ONFF = 0;
    public static final byte SYS_SYS_VOL = 5;
    public static final byte SYS_TREB_FREQ_ADD = 21;
    public static final byte SYS_TREB_FREQ_SUB = 22;
    public static final byte SYS_TRE_ADD = 6;
    public static final byte SYS_TRE_SUB = 7;
    public static final byte SYS_VOL_ADD = 0;
    public static final byte SYS_VOL_SUB = 1;
    private static final String TAG = "EventUtils";
    public static final String TOOL_NAVI_BAR_EXTRA = "zxw_ToolNaviBar";
    public static final String TOOL_STATUS_BAR_EXTRA = "zxw_ToolStatusBar";
    public static final int TOUCH_GESENSOR = 4198;
    public static final String TPMS_MODE_CLASS_NAME = "com.szchoiceway.tpms.MainActivity";
    public static final String TPMS_MODE_PACKAGE_NAME = "com.szchoiceway.tpms";
    public static final byte TV_AMS = 9;
    public static final byte TV_BAND = 0;
    public static final byte TV_CHANNEL = 1;
    public static final byte TV_CHECK_VALID = 3;
    public static final byte TV_FORMAT = 6;
    public static final byte TV_FREQ = 2;
    public static final byte TV_FREQ_ADD = 2;
    public static final byte TV_FREQ_DEC = 3;
    public static final byte TV_FREQ_STEP = 1;
    public static final String TV_MODE_CLASS_NAME = "com.szchoiceway.navigation.TVActivity";
    public static final String TV_MODE_PACKAGE_NAME = "com.szchoiceway.navigation";
    public static final byte TV_NEXT = 7;
    public static final byte TV_NONE = 0;
    public static final byte TV_NOTIFY_OPENCAMERA = 4;
    public static final byte TV_PREV = 8;
    public static final byte TV_SEEK_DOWN = 5;
    public static final byte TV_SEEK_UP = 4;
    public static final byte TV_SIGNAL_INVALID = 10;
    public static final byte TV_SIGNAL_VALID = 11;
    public static final byte TV_SUB_FORMAT = 12;
    public static final String TXZ_TRIGGERRECORD_BUTTON_KEYWORDS = "com.txznet.triggerrecordbuttonKeywords";
    public static final String UART_DEV_PATH = "/dev/ttyS1";
    public static final String UART_DEV_PATH_PX5 = "/dev/ttyS3";
    public static final String UART_DEV_PATH_RK3188 = "/dev/ttyS0";
    public static final String UART_DEV_PATH_SOFIA = "/dev/ttyS0";
    public static final int UART_DEV_SPEED = 115200;
    public static final String UPGRADE_DEVSTATE_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.UPGRADE_DEVSTATE_EVT_TRA";
    public static final String UPGRADE_WIFI_EVT_TRA = "com.szchoiceway.eventcenter.EventUtils.UPGRADE_WIFI_EVT_TRA";
    public static final String USB_DVR_CLASS_NAME = "com.ankai.cardvr.ui.GuideActivity";
    public static final int USB_DVR_MODE_DOWN = 0;
    public static final int USB_DVR_MODE_EXIT = 4;
    public static final int USB_DVR_MODE_FULL_DOWN = 3;
    public static final int USB_DVR_MODE_FULL_UP = 2;
    public static final int USB_DVR_MODE_UP = 1;
    public static final String USB_DVR_PACKAGE_NAME = "com.ankai.cardvr";
    public static final String USB_MODE_CLASS_NAME = "com.szchoiceway.dvdplayer.USBActivity";
    public static final String USB_MODE_PACKAGE_NAME = "com.szchoiceway.dvdplayer";
    public static final String VALID_MODE_INFOR_CHANGE = "com.szchoiceway.eventcenter.EventUtils.VALID_MODE_INFOR_CHANGE";
    public static final String VOICE_MODE_CLASS_NAME = "com.zxwtxz.sdkdemo.MainActivity";
    public static final String VOICE_PACKAGE_NAME = "com.zxwtxz.sdkdemo";
    public static final byte VW_AIR_AC = 16;
    public static final byte VW_AIR_AUTO = 2;
    public static final byte VW_AIR_CAR_INNER_LOOP = 5;
    public static final byte VW_AIR_CAR_LOOP = 35;
    public static final byte VW_AIR_CAR_OUTSIDE_LOOP = 6;
    public static final byte VW_AIR_CLIMATE = 7;
    public static final byte VW_AIR_DOWN = 55;
    public static final byte VW_AIR_DOWN_HEAD = 53;
    public static final byte VW_AIR_DOWN_LVL = 54;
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
    public static final byte VW_AIR_FWND_DEFROST = 3;
    public static final byte VW_AIR_FWND_MAX_DEFROST = 38;
    public static final byte VW_AIR_HUA_FEN = 15;
    public static final byte VW_AIR_LVL = 56;
    public static final byte VW_AIR_L_TEMP_ADD = 9;
    public static final byte VW_AIR_L_TEMP_SUB = 10;
    public static final byte VW_AIR_MAX_AC = 39;
    public static final byte VW_AIR_MODE = 17;
    public static final byte VW_AIR_MODE_SUB = 36;
    public static final byte VW_AIR_NONE = 0;
    public static final byte VW_AIR_OFF = 19;
    public static final byte VW_AIR_ON = 18;
    public static final byte VW_AIR_POWER = 1;
    public static final byte VW_AIR_PTC = 57;
    public static final byte VW_AIR_REAR_LOCK = 37;
    public static final byte VW_AIR_RWND_HOT = 4;
    public static final byte VW_AIR_R_TEMP_ADD = 11;
    public static final byte VW_AIR_R_TEMP_SUB = 12;
    public static final byte VW_AIR_WIND_DOWN = 31;
    public static final byte VW_AIR_WIND_MID = 29;
    public static final byte VW_AIR_WIND_MID_DOWN = 30;
    public static final byte VW_AIR_WIND_UP_DOWN = 32;
    public static final byte VW_AIR_WIND_UP_MID = 34;
    public static final byte VW_AIR_WIND_UP_MID_DOWN = 33;
    public static final byte VW_ECO_MODE = 64;
    public static final byte VW_EV_MODE = 65;
    public static final String VW_KEY_DATA = "EventUtils.VW_KEY_DATA";
    public static final int WHAT_AUTO_DAY_NIGHT_UIMODE_TIME_OUT_EVT = 317;
    public static final int WHAT_DAY_NIGHT_UIMODE_TIME_EVT = 310;
    public static final int WHAT_GET_SET_IMEI = 298;
    public static final int WHAT_SET_CARPLAY_PHONE_STATUS_SYS_EVT = 299;
    public static final String WND_IN_TOP_EVENT = "com.szchoiceway.eventcenter.EventUtils.WND_IN_TOP_EVENT";
    public static final byte WSK_BANK = 4;
    public static final byte WSK_CLEAR = 115;
    public static final byte WSK_ENTER = 112;
    public static final byte WSK_HANDUP = 6;
    public static final int WSK_HIGHZ = 116;
    public static final int WSK_LOWZ = 117;
    public static final byte WSK_MODE = 0;
    public static final byte WSK_MUTE = 5;
    public static final byte WSK_NEXT = 1;
    public static final byte WSK_OK = 114;
    public static final byte WSK_PREV = 2;
    public static final byte WSK_PWOFF = 3;
    public static final byte WSK_QUIT = 113;
    public static final byte WSK_TURNON = 7;
    public static final byte WSK_VOLDEC = 9;
    public static final byte WSK_VOLINC = 8;
    public static final String ZXW_ACTION_CAR_360_EVT = "ZXW_ACTION_CAR_360_EVT";
    public static final String ZXW_ACTION_CAR_360_EVT_DATA = "ZXW_ACTION_CAR_360_EVT_DATA";
    public static final String ZXW_ACTION_CHANGE_BRIGHTNESS_EXTRA = "ZXW_ACTION_CHANGE_BRIGHTNESS_EXTRA";
    public static final String ZXW_ACTION_CHANGE_BRIGHTNESS_SETTINGS = "ZXW_ACTION_CHANGE_BRIGHTNESS_SETTINGS";
    public static final String ZXW_ACTION_CHANGE_BRIGHTNESS_SYSTEM = "ZXW_ACTION_CHANGE_BRIGHTNESS_SYSTEM";
    public static final String ZXW_ACTION_NOTIFICATION_CLICK_MUTE = "ZXW_ACTION_NOTIFICATION_CLICK_MUTE";
    public static final String ZXW_ACTION_REBOOT_SYS_REBOOT = "ZXW_ACTION_REBOOT_SYS_REBOOT";
    public static final String ZXW_ACTION_TULE_360_EVT = "ZXW_ACTION_TULE_360_EVT";
    public static final String ZXW_ACTION_TULE_360_EVT_DATA = "ZXW_ACTION_TULE_360_EVT_DATA";
    public static final String ZXW_ACTION_USB_CAMERA = "ZXW_ACTION_USB_CAMERA";
    public static final String ZXW_ACTION_USB_CAMERA_DATA = "ZXW_ACTION_USB_CAMERA_DATA";
    public static final String ZXW_ACTION_XP_F150_360_EVT = "ZXW_ACTION_XP_F150_360_EVT";
    public static final String ZXW_ACTION_XP_F150_360_EVT_DATA = "ZXW_ACTION_XP_F150_360_EVT_DATA";
    public static final String ZXW_ACTION_XP_F150_CAM_ZOOM_EVT = "ZXW_ACTION_XP_F150_CAM_ZOOM_EVT";
    public static final String ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA = "ZXW_ACTION_XP_F150_CAM_ZOOM_EVT_DATA";
    public static final String ZXW_ANDROID_AUTO_CLASS_NAME = "com.sykj.fusionlink.FusionLinkActivity";
    public static final String ZXW_ANDROID_AUTO_PACKAGE_NAME = "com.sykj.fusionlink";
    public static final String ZXW_CAN_AIR_DATA_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT";
    public static final String ZXW_CAN_AIR_DATA_OTHER_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_OTHER_EVT";
    public static final String ZXW_CAN_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT";
    public static final String ZXW_CAN_KEY_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT";
    public static final String ZXW_CAN_WHEEL_TRACK_EVT_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA";
    public static final String ZXW_CAN_XBS_INF_360_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_CAN_XBS_INF_360_EVT";
    public static final String ZXW_CARPLAY_CLASS_NAME = "com.szchoiceway.zxwlink.FusionLinkActivity";
    public static final String ZXW_CARPLAY_PACKAGE_NAME = "com.szchoiceway.zxwlink";
    public static final String ZXW_HICAR_CLASS_NAME = "com.sykj.hicar.HiCarActivity";
    public static final String ZXW_HICAR_PACKAGE_NAME = "com.sykj.hicar";
    public static final String ZXW_MESSAGE_EXTRA = "zxw_MessageToListener";
    public static final String ZXW_RADIO_INFO_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_RADIO_INFO_EVT";
    public static final String ZXW_SYS_EXTRA = "com.choiceway.eventcenter.EventUtils.ZXW_SYS_EXTRA";
    public static final String ZXW_SYS_KEYBOARD_HIDE = "com.choiceway.keyboard.ZXW_SYS_KEYBOARD_HIDE";
    public static final String ZXW_SYS_KEYBOARD_SHOW = "com.choiceway.keyboard.ZXW_SYS_KEYBOARD_SHOW";
    public static final String ZXW_SYS_KEY_EVT = "com.choiceway.eventcenter.EventUtils.ZXW_SYS_KEY";
    public static final int eSWSS_NONE = 0;
    public static final int eSWSS_PRESS_KEY = 2;
    public static final int eSWSS_SELECT_KEY = 1;
    public static final int eSWSS_STUDY_ERROR = 4;
    public static final int eSWSS_STUDY_OK = 3;
    private static final Map<Integer, eSrcMode> mValueList = new HashMap();
    private static IActivityManager mIam = ActivityManagerNative.getDefault();
    static ActivityManager activityManager = null;
    protected static Toast mTip = null;

    public static String getFileManagerClassName(int i) {
        return FILE_MANAGER_CLASS_NAME;
    }

    public static String getFileManagerPackageName(int i) {
        return FILE_MANAGER_PACKAGE_NAME;
    }

    public static String getMcuComDevicePath() {
        return UART_DEV_PATH_PX5;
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
        SRC_HDMI(19),
        SRC_CARCONSOLE(30),
        SRC_PHONELINK(31),
        SRC_CARPLAY(32),
        SRC_DAB(34),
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
        SRC_CUSTOMIZE(60),
        SRC_CUSTOMIZE1(61),
        SRC_CUSTOMIZE2(62),
        SRC_CUSTOMIZE3(63),
        SRC_CUSTOMIZE4(64),
        SRC_CUSTOMIZE5(65),
        SRC_CUSTOMIZE6(66),
        SRC_MCU_VERSION(80),
        SRC_TW8823_VERSION(81),
        SRC_NULL(99),
        SRC_POWERON(100),
        SRC_POWEROFF(101),
        SRC_MIX_GPS(102),
        SRC_IDLE_MODE(103),
        SRC_IDLE_MODE_RELEASE(104),
        SRC_CARAIR(150),
        SRC_BT_ECAR(152),
        SRC_EXPLORER(153),
        SRC_APPLIST(154),
        SRC_CAR_AUX(155),
        SRC_FILE_MANAGER(EventUtils.CARTYPE_JUNWEI_NEW_HI),
        SRC_BT_ONLY(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_ADMIN),
        SRC_PIC(EventUtils.CARTYPE_OLD_HUANGGUAN_HI_LEFT),
        SRC_MORESETTING(EventUtils.CARTYPE_K5_LO);

        private int value;

        eSrcMode(int i) {
            this.value = i;
            EventUtils.mValueList.put(Integer.valueOf(i), this);
        }

        public byte getValue() {
            return (byte) (this.value & 255);
        }

        public int getIntValue() {
            return this.value;
        }

        public static eSrcMode valueOf(int i) {
            eSrcMode esrcmode = (eSrcMode) EventUtils.mValueList.get(Integer.valueOf(i));
            return esrcmode == null ? SRC_NONE : esrcmode;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.value);
        }
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & CAR_AIR_KEY_NONE);
            sb.append("0x");
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + " ");
        }
        return sb.toString();
    }

    public static String bytesToHexStringEx(byte[] bArr, String str) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & CAR_AIR_KEY_NONE);
            sb.append("0x");
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + str);
        }
        return sb.toString();
    }

    public static void sendBroadcastRadar(Context context, String str, byte[] bArr) {
        if (context == null || bArr == null) {
            return;
        }
        Intent intent = new Intent(str);
        intent.putExtra(CAR_CAN_DATA, bArr);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendAirInfoBroadcast(Context context, String str, byte[] bArr) {
        if (context == null || bArr == null) {
            return;
        }
        Intent intent = new Intent(str);
        intent.putExtra(CAR_AIR_DATA, bArr);
        context.sendBroadcastAsUser(intent, UserHandle.ALL, PERMISSION_CHOICEWAY_BROADCAST);
    }

    public static void sendKeyEventBroadcast(Context context, int i) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(MCU_KEY_INFOR_ACTION);
        intent.putExtra(MCU_KEY_VALUE, i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static Intent getSrvExplicitIntent(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        ResolveInfo resolveInfo = listQueryIntentServices.get(0);
        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static Intent getActivityExplicitIntent(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() != 1) {
            return null;
        }
        ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static boolean startActivityIfNotRuning(Context context, Class<?> cls) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        boolean z = true;
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        if (runningTasks != null && runningTasks.size() > 0) {
            if (!cls.getName().equals(runningTasks.get(0).topActivity.getClassName())) {
                Intent intent = new Intent(context, cls);
                intent.addFlags(270532608);
                try {
                    context.startActivityAsUser(intent, UserHandle.CURRENT);
                } catch (Exception unused) {
                }
                z = false;
            }
            return z;
        }
        Intent intent2 = new Intent(context, cls);
        intent2.addFlags(270532608);
        try {
            context.startActivityAsUser(intent2, UserHandle.CURRENT);
            return false;
        } catch (Exception unused2) {
            return false;
        }
    }

    private static boolean isDockState() {
        try {
            return WindowManagerGlobal.getWindowManagerService().getDockedStackSide() != -1;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void startActivityIfNotRuning(Context context, String str, String str2) {
        if (context == null || str == null || str2 == null || HDMIManage.getInstance(context).startTaskToMainDisplay(str, str2) != 0) {
            return;
        }
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return;
        }
        if (!activityManager.getRunningTasks(1).get(0).topActivity.getClassName().equals(str2)) {
            Intent intent = new Intent();
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(new ComponentName(str, str2));
            intent.setFlags(270532608);
            try {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Intent intent2 = new Intent();
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setComponent(new ComponentName(str, str2));
        intent2.setFlags(270532608);
        try {
            context.startActivityAsUser(intent2, UserHandle.CURRENT);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void startCarConsoleActivityPage(Context context, int i) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.putExtra("MODE", i);
        intent.setComponent(new ComponentName(CRUZE_OLD_CONSOLE_PACKAGE_NAME, "com.szchoiceway.canbus.MainActivity"));
        intent.setFlags(337641472);
        try {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            try {
                e.printStackTrace();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean checkActivityIsRuning(Context context, String str, String str2) {
        if (context != null && str != null && str2 != null) {
            if (activityManager == null) {
                activityManager = (ActivityManager) context.getSystemService("activity");
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks != null && runningTasks.size() > 0) {
                ComponentName componentName = runningTasks.get(0).topActivity;
                if (componentName.getClassName().equals(str2) && componentName.getPackageName().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean checkActivityIsRuning(Context context, String str) {
        if (context != null && str != null) {
            if (activityManager == null) {
                activityManager = (ActivityManager) context.getSystemService("activity");
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks != null && runningTasks.size() > 0 && runningTasks.get(0).topActivity.getPackageName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkPackageActisRuning(Context context, String str) {
        if (context != null && str != null) {
            if (activityManager == null) {
                activityManager = (ActivityManager) context.getSystemService("activity");
            }
            Log.d(TAG, "packageName ==>" + str);
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks != null && runningTasks.size() > 0) {
                ComponentName componentName = runningTasks.get(0).topActivity;
                Log.d(TAG, "packageName ==>2 " + componentName.getPackageName());
                if (componentName.getPackageName().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String getTopPackageName(Context context, int i) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            String packageName = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getPackageName();
            if (Build.VERSION.SDK_INT > 29 && i == 0) {
                ActivityTaskManager.RootTaskInfo rootTaskInfo = null;
                for (ActivityTaskManager.RootTaskInfo rootTaskInfo2 : getAllRootTaskInfo()) {
                    if (rootTaskInfo2.topActivityInfo != null && rootTaskInfo2.topActivityInfo.packageName.equals(packageName) && rootTaskInfo2.displayId == 0) {
                        return packageName;
                    }
                    if (rootTaskInfo2.displayId == 0 && rootTaskInfo2.topActivityInfo != null && rootTaskInfo == null) {
                        rootTaskInfo = rootTaskInfo2;
                    }
                }
                if (rootTaskInfo != null) {
                    return rootTaskInfo.topActivityInfo.packageName;
                }
                return "";
            }
            return packageName;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getTopPackageName(Context context) {
        return getTopPackageName(context, 0);
    }

    public static List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfo() throws RemoteException {
        return ActivityManager.getService().getAllRootTaskInfos();
    }

    public static ActivityManager.RunningTaskInfo getTopRunningInfo(Context context) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        return activityManager.getRunningTasks(1).get(0);
    }

    public static int getTaskId(Context context, String str) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(10);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return -1;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            if (runningTaskInfo.topActivity.getPackageName().equals(str)) {
                return runningTaskInfo.taskId;
            }
        }
        return -1;
    }

    public static boolean isServiceRunning(Context context, String str) {
        if (activityManager == null) {
            activityManager = (ActivityManager) context.getSystemService("activity");
        }
        List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(30);
        if (runningServices.size() <= 0) {
            return false;
        }
        for (int i = 0; i < runningServices.size(); i++) {
            if (runningServices.get(i).service.getClassName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static void showDvrCurMode(Context context, int i) {
        Log.d(TAG, "showDvrCurMode " + i);
        Intent intent = new Intent(ACTION_DVR_SHOW_CURRMODE);
        intent.putExtra("CurMode", i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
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
        private Runnable mLongPressRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.EventUtils.LongClickThread.1
            @Override // java.lang.Runnable
            public void run() {
                if (LongClickThread.this.mLongClickLis != null) {
                    LongClickThread.this.mLongClickLis.onLongClick(LongClickThread.this.mView);
                }
            }
        };
        private boolean mRunOnce = false;

        public void setView(View view, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
            this.mView = view;
            this.mClickLis = onClickListener;
            this.mLongClickLis = onLongClickListener;
        }

        public void onlyRunOnce() {
            this.mRunOnce = true;
        }

        public void exitThread() {
            this.isReleased = true;
            this.isMoved = true;
        }

        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            View.OnClickListener onClickListener;
            View view;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mLastMotionX = x;
                this.mLastMotionY = y;
                this.isReleased = false;
                this.isMoved = false;
            } else if (action != 1) {
                if (action == 2 && !this.isMoved && (Math.abs(this.mLastMotionX - x) > 20 || Math.abs(this.mLastMotionY - y) > 20)) {
                    this.isMoved = true;
                }
            } else {
                this.isReleased = true;
                if (this.mCounter == 0 && !this.isMoved && (onClickListener = this.mClickLis) != null && (view = this.mView) != null) {
                    onClickListener.onClick(view);
                }
            }
            return false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            View view;
            View view2;
            View view3;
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
            if (this.mLongClickLis != null && (view3 = this.mView) != null) {
                view3.post(this.mLongPressRunnable);
            }
            while (!this.mRunOnce && !this.isMoved && !this.isReleased) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                if (this.isMoved || this.isReleased || (view = this.mView) == null || !view.isPressed()) {
                    return;
                }
                this.mCounter++;
                if (this.mLongClickLis != null && (view2 = this.mView) != null) {
                    view2.post(this.mLongPressRunnable);
                }
            }
        }
    }

    public static void killProcess(String str, Context context) {
        if (CRUZE_OLD_CONSOLE_PACKAGE_NAME.equals(str) || "com.szchoiceway.btsuite".equals(str) || BuildConfig.APPLICATION_ID.equals(str)) {
            Log.i(TAG, "killProcess: return packageName = " + str);
            return;
        }
        try {
            ((ActivityManager) context.getSystemService("activity")).forceStopPackage(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i("killProcess", "closeApplication " + str);
    }

    public static String execCommand(String... strArr) {
        try {
            Process processStart = new ProcessBuilder(new String[0]).command(strArr).start();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream errorStream = processStart.getErrorStream();
            while (true) {
                int i = errorStream.read();
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(i);
            }
            InputStream inputStream = processStart.getInputStream();
            while (true) {
                int i2 = inputStream.read();
                if (i2 == -1) {
                    break;
                }
                byteArrayOutputStream.write(i2);
            }
            String str = new String(byteArrayOutputStream.toByteArray());
            if (inputStream != null) {
                inputStream.close();
            }
            if (errorStream != null) {
                errorStream.close();
            }
            processStart.destroy();
            return str;
        } catch (IOException e) {
            return e.getMessage();
        }
    }

    private static byte charToByte(char c) {
        return (byte) BinTools.hex.indexOf(c);
    }

    public static byte[] hexStringToBytes(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (charToByte(charArray[i2 + 1]) | (charToByte(charArray[i2]) << 4));
        }
        return bArr;
    }

    public static double gps2m(double d, double d2, double d3, double d4) {
        double d5 = (d * 3.141592653589793d) / 180.0d;
        double d6 = (d3 * 3.141592653589793d) / 180.0d;
        return Math.abs(Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((d5 - d6) / 2.0d), 2.0d) + ((Math.cos(d5) * Math.cos(d6)) * Math.pow(Math.sin((((d2 - d4) * 3.141592653589793d) / 180.0d) / 2.0d), 2.0d)))) * 2.0d) * EARTH_RADIUS) * 10000.0d) / 10000);
    }

    public static double gps2d(double d, double d2, double d3, double d4) {
        double d5 = (d * 3.141592653589793d) / 180.0d;
        double d6 = (d3 * 3.141592653589793d) / 180.0d;
        double d7 = ((d4 * 3.141592653589793d) / 180.0d) - ((d2 * 3.141592653589793d) / 180.0d);
        double dSin = (Math.sin(d5) * Math.sin(d6)) + (Math.cos(d5) * Math.cos(d6) * Math.cos(d7));
        return (Math.asin((Math.cos(d6) * Math.sin(d7)) / Math.sqrt(1.0d - (dSin * dSin))) * 180.0d) / 3.141592653589793d;
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    public static int getNavigationBarHeight(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public static DisplayMetrics getRealScreenDisplay(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static void setWifiMode(Context context, boolean z) {
        ((WifiManager) context.getSystemService("wifi")).setWifiEnabled(z);
    }

    public static byte[] bmpToByteArray(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(compressFormat, 100, byteArrayOutputStream);
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void sendBroadcastCanKeyExtra(Context context, String str, int i) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(str);
        intent.putExtra(ZXW_CAN_KEY_EVT_EXTRA, i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static boolean checkApplication(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static void showTipString(Context context, String str, int i) {
        try {
            Toast toast = mTip;
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(context, str, i);
            mTip = toastMakeText;
            toastMakeText.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static byte[] ChartoASCII(String str) {
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < charArray.length; i++) {
            bArr[i] = (byte) charArray[i];
        }
        return bArr;
    }

    public static String getFileName(String str) {
        int iLastIndexOf = str.lastIndexOf(InternalZipConstants.ZIP_FILE_SEPARATOR);
        int iLastIndexOf2 = str.lastIndexOf(".");
        if (iLastIndexOf == -1 || iLastIndexOf2 == -1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1, iLastIndexOf2);
    }

    public static void sendCarPlayPhoneStatusBroadcastEvt(Context context, int i) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(ACTION_CARPLAY_TELEPHONE_STATUS_EVENT);
        intent.putExtra(ACTION_CARPLAY_TELEPHONE_STATUS_DATA, i);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void sendAirCtrlEvt(Context context, String str, float f) {
        Intent intent = new Intent(ACTION_AIR_VOICE_CTRL);
        intent.putExtra(EXTRA_AIR_VOICE, str);
        intent.putExtra(EXTRA_AIR_VOICE_PARAM, f);
        context.sendBroadcast(intent);
    }

    public static void sendVoiceCtrlEvt(Context context, String str, float f) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("com.szchoiceway.ACTION_VOICE_CTRL");
        intent.putExtra("VoiceKeyWord", str);
        intent.putExtra("VoiceParam", f);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public static void startCamActivityRuning(Context context, String str, String str2, int i) {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(str, str2));
        Bundle bundle = new Bundle();
        bundle.putInt("CameraType", i);
        intent.putExtras(bundle);
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendDayNightUiModeToLauncher(Context context, int i) {
        Intent intent = new Intent(ACTION_EVENTCENTER_TO_LAUNCHER_UIMODE_EVENT);
        intent.putExtra(EXTRA_DAY_NIGHT_UIMODE, i);
        context.sendBroadcast(intent);
    }

    public static void checkPermission(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.canWrite() && file.canRead()) {
                return;
            }
            SystemUtils.runCmd("chmod 777 " + str);
            while (!SystemUtils.getCmdResult()) {
            }
        }
    }

    public static void setFactoryReset(Context context) {
        Intent intent = new Intent("android.intent.action.FACTORY_RESET");
        intent.setPackage("android");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.REASON", "doFactoryReset");
        intent.putExtra("android.intent.extra.WIPE_EXTERNAL_STORAGE", false);
        intent.putExtra("com.android.internal.intent.extra.WIPE_ESIMS", true);
        context.sendBroadcast(intent);
    }

    public static void displayIcon(boolean z, String str, String str2, Context context) {
        if (context == null) {
            return;
        }
        Log.i(TAG, "displayIcon hide: " + z + ", packageNeme = " + str);
        Log.i(TAG, "displayIcon hide: " + z + ", className = " + str2);
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(str, str2);
            packageManager.setComponentEnabledSetting(componentName, z ? 2 : 1, 1);
            Log.i(TAG, "displayIcon EnabledState: " + packageManager.getComponentEnabledSetting(componentName));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int getComponentEnabledState(String str, String str2, Context context) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(str, str2));
            Log.i(TAG, "getComponentEnabledState EnabledState: " + componentEnabledSetting);
            return componentEnabledSetting;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                Log.i("AtslCarApp", "isAppInstalled packageInfo: " + context.getPackageManager().getPackageInfo(str, 0));
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }
}
