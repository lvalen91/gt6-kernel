package com.szchoiceway.eventcenter;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class SysProviderOpt {
    public static final String ADO_FullscreenMode_KEY = "Ado_FullscreenMode";
    public static final String ADO_LastLoopMode_KEY = "Ado_LastLoopMode";
    public static final String ADO_LastLrcMode_KEY = "Ado_LastLrcMode";
    public static final String ADO_LastPlayFilePath_KEY = "Ado_LastPlayFilePath";
    public static final String ADO_LastPlayFilePos_KEY = "Ado_LastPlayFilePos";
    public static final String ADO_LastPlayFileSize_KEY = "Ado_LastPlayFileSize";
    public static final String ADO_StorageType_KEY = "Ado_StorageType";
    public static final String APPLIST_Fullscreen_KEY = "APPLIST_Fullscreen";
    public static final String AUX_FullScreenMode_Key = "AUX_FullScreenModeKey";
    public static final String BTMUSIC_Fullscreen_KEY = "BTMusic_Fullscreen";
    public static final String BT_AutoAnswer_KEY = "BT_AutoAnswer";
    public static final String BT_FullscreenMode_KEY = "BT_FullscreenMode";
    public static final String CAM_FullScreenMode_Key = "CAM_FullScreenMode_Key";
    private static final String CONTENT_NAME = "content://com.szchoiceway.eventcenter.SysVarProvider/SysVar";
    public static final String DVD_FullScreenMode_Key = "DVD_FullScreenMode_Key";
    public static final String DVR_FullScreenMode_Key = "DVR_FullScreenMode_Key";
    public static final String Factory_Settings_Fullscreen_KEY = "Factory_Settings_Fullscreen";
    public static final String RDO_FullscreenMode_KEY = "Rdo_FullscreenMode";
    public static final String RDO_MyFavorite0_KEY = "Rdo_MyFavorite0";
    public static final String RDO_MyFavorite1_KEY = "Rdo_MyFavorite1";
    public static final String RDO_MyFavorite2_KEY = "Rdo_MyFavorite2";
    public static final String RDO_MyFavorite3_KEY = "Rdo_MyFavorite3";
    public static final String RDO_MyFavorite4_KEY = "Rdo_MyFavorite4";
    public static final String RDO_MyFavorite5_KEY = "Rdo_MyFavorite5";
    public static final String SET_AUTO_RUN_GPS_KEY = "Set_AutoRunGPS";
    public static final String SET_BAL_FA_KEY = "Set_BalanaceFA";
    public static final String SET_BAL_LR_KEY = "Set_BalanaceLR";
    public static final String SET_BASS_FREQ_KEY = "Set_Bass_Freq";
    public static final String SET_BASS_KEY = "Set_Bass_Val";
    public static final String SET_BRAKE_DETECT_KEY = "Set_BrakeDetection";
    public static final String SET_CAR_PLATE_NUM = "Set_CarPlateNum";
    public static final String SET_CustomizedAppLabelName_KEY = "SET_CustomizedAppLabelName_KEY";
    public static final String SET_CustomizedAppLabelName_KEY1 = "SET_CustomizedAppLabelName_KEY1";
    public static final String SET_CustomizedAppLabelName_KEY2 = "SET_CustomizedAppLabelName_KEY2";
    public static final String SET_CustomizedAppLabelName_KEY3 = "SET_CustomizedAppLabelName_KEY3";
    public static final String SET_CustomizedAppLabelName_KEY4 = "SET_CustomizedAppLabelName_KEY4";
    public static final String SET_CustomizedAppLabelName_KEY5 = "SET_CustomizedAppLabelName_KEY5";
    public static final String SET_CustomizedAppLabelName_KEY6 = "SET_CustomizedAppLabelName_KEY6";
    public static final String SET_CustomizedClassName_KEY = "SET_CustomizedClassName_KEY";
    public static final String SET_CustomizedClassName_KEY1 = "SET_CustomizedClassName_KEY1";
    public static final String SET_CustomizedClassName_KEY2 = "SET_CustomizedClassName_KEY2";
    public static final String SET_CustomizedClassName_KEY3 = "SET_CustomizedClassName_KEY3";
    public static final String SET_CustomizedClassName_KEY4 = "SET_CustomizedClassName_KEY4";
    public static final String SET_CustomizedClassName_KEY5 = "SET_CustomizedClassName_KEY5";
    public static final String SET_CustomizedClassName_KEY6 = "SET_CustomizedClassName_KEY6";
    public static final String SET_CustomizedPackageName_KEY = "SET_CustomizedPackageName_KEY";
    public static final String SET_CustomizedPackageName_KEY1 = "SET_CustomizedPackageName_KEY1";
    public static final String SET_CustomizedPackageName_KEY2 = "SET_CustomizedPackageName_KEY2";
    public static final String SET_CustomizedPackageName_KEY3 = "SET_CustomizedPackageName_KEY3";
    public static final String SET_CustomizedPackageName_KEY4 = "SET_CustomizedPackageName_KEY4";
    public static final String SET_CustomizedPackageName_KEY5 = "SET_CustomizedPackageName_KEY5";
    public static final String SET_CustomizedPackageName_KEY6 = "SET_CustomizedPackageName_KEY6";
    public static final String SET_DAY_LIGHT_KEY = "Set_Day_Light";
    public static final String SET_EQMODE_KEY = "Set_Eq_Mode";
    public static final String SET_LOCAL_NAV_KEY = "Set_LocalNavi";
    public static final String SET_LOUDNESS_KEY = "Set_Loudness";
    public static final String SET_MIDDLE_FREQ_KEY = "Set_Middle_Freq";
    public static final String SET_MIDDLE_KEY = "Set_Middle_Val";
    public static final String SET_NIGHT_LIGHT_KEY = "Set_Night_Light";
    public static final String SET_NavPackageName_KEY = "Set_NavPackageName";
    public static final String SET_SHOW_CAR_SPEED_KEY = "Set_ShowCarSpeed";
    public static final String SET_SUBWOOFER_KEY = "Set_Subwoofer";
    public static final String SET_TOUCH_BEEP_KEY = "Set_TouchBeep";
    public static final String SET_TREBLE_FREQ_KEY = "Set_Treble_Freq";
    public static final String SET_TREBLE_KEY = "Set_Treble_Val";
    public static final String SET_USER_BASS_KEY = "Set_User_Bass";
    public static final String SET_USER_MIDDLE_KEY = "Set_User_Middle";
    public static final String SET_USER_TREBLE_KEY = "Set_User_Treble";
    public static final String SYS_360_SET = "Sys_360_Set";
    public static final String SYS_3D_DATA_RE_X = "Sys_3D_Data_Re_X";
    public static final String SYS_3D_DATA_RE_Y = "Sys_3D_Data_Re_Y";
    public static final String SYS_3D_DATA_RE_Z = "Sys_3D_Data_Re_Z";
    public static final String SYS_8825_UI_NUM_KEY = "Sys_8825UINumber";
    public static final String SYS_BACKCAR_ANGLE = "SYS_BACKCAR_ANGLE";
    public static final String SYS_BACKCAR_TYPE_KEY_SET = "Sys_Backcar_type_key_set";
    public static final String SYS_BAR_AIR_SHOW_SET = "Sys_BarAirShow_Set";
    public static final String SYS_BRIGHT_SET = "Sys_bright_set";
    public static final String SYS_BT_ENABLE_NAME_KEY = "SYS_BT_ENABLE_NAME_KEY";
    public static final String SYS_BT_MOUDLE_VERSION = "Sys_BT_Moudle_Software_Version";
    public static final String SYS_BT_NAME_KEY = "SYS_BT_NAME_KEY";
    public static final String SYS_BT_TYPE_KEY = "Sys_BTDeviceType";
    public static final String SYS_CAMRY_AIR_SUPPLIER_KEY = "Sys_camry_air_Supplier_id";
    public static final String SYS_CARAUTO_RADIO_RUNNING = "Sys_Carauti_Radio_Running";
    public static final String SYS_CARINFOR_ID = "Sys_CarInfor_ID";
    public static final String SYS_CAR_SOUND_TYPE_SET = "Sys_CarSoundType_Set";
    public static final String SYS_CAR_SPEED_UNIT = "Sys_Car_Speed_Unit";
    public static final String SYS_CAR_TYPE_KEY = "Sys_CarType";
    public static final String SYS_COMPASS_VIEW_ENABLE = "SYS_COMPASS_VIEW_ENABLE";
    public static final String SYS_CONTRAST_SET = "Sys_Light_contrast_set";
    public static final String SYS_CS75_NOTIFY_REMAIN = "Sys_cs75_Notify_remain";
    public static final String SYS_CS75_TRACK_MODE = "Sys_cs75_track_mode";
    public static final String SYS_CUSTOMER_TYPE_KEY = "Sys_CustomerType";
    public static final String SYS_ENGLISH_VER = "Sys_EnglishVer";
    public static final String SYS_F150_AMP_KEY = "Sys_f150_amp";
    public static final String SYS_FORD_LAMP_ENABLE = "Sys_FordLampEnable";
    public static final String SYS_FORD_TPMS_ENABLE = "Sys_FordTpmsEnable";
    public static final String SYS_FULLMODE_ENABLE = "Sys_FullModeEnable";
    public static final String SYS_GOOGLE_APP_KEY = "Sys_GoogleAppKey";
    public static final String SYS_GYROSCOPE_SET = "Sys_gyroscope";
    public static final String SYS_GYROSCOPE_SETTINGS = "Sys_Gyro_Scope_Settings";
    public static final String SYS_GYRO_ENABLE = "SYS_GYRO_ENABLE";
    public static final String SYS_GYRO_SPACE_SETTINGS = "Sys_Gyro_Space_Settings";
    public static final String SYS_GYRO_SPIN_SETTINGS = "Sys_Gyro_Spin_Settings";
    public static final String SYS_HAMAN_SETTING = "Sys_Haman_Setting";
    public static final String SYS_HUE_SET = "Sys_hue_set";
    public static final String SYS_LAMP_STATUS = "Sys_LAMP_STAUS_CHECK";
    public static final String SYS_LANDSCAPE_KEY = "Sys_Landscape";
    public static final String SYS_LAST_MODE_KEY = "Sys_Last_Mode";
    public static final String SYS_LOGO_TYPE_KEY = "Sys_LogoType";
    public static final String SYS_LVDS_360_ENABLE = "SYS_LVDS_360_ENABLE";
    public static final String SYS_MCU_SET_KEY = "Sys_McuSet";
    public static final String SYS_MSATURATION_SET = "Sys_msaturation_set";
    public static final String SYS_OUTSIDETEMP_ENABLE = "Sys_OutsideTempEnable";
    public static final String SYS_POWER_LIFTGATE_KEY = "Sys_Power_liftgate";
    public static final String SYS_RDS_ONOFF_KEY = "SYS_RDS_OnOff";
    public static final String SYS_RESERVE_ORIGINAL_AC_CONTROLLER = "SYS_RESERVE_ORIGINAL_AC_CONTROLLER";
    public static final String SYS_RESTORE_BACKGROUD_KEY = "Sys_RestoreBackgroud";
    public static final String SYS_R_SETTING = "Sys_R_Setting";
    public static final String SYS_SET_SHOW_DOOR_STATE = "Sys_set_show_door_state";
    public static final String SYS_SHOW_APP = "Sys_show_app";
    public static final String SYS_SHOW_CARPLAY_ICON = "Sys_Show_carplay_Icon";
    public static final String SYS_SHOW_CAR_INFOR = "Sys_ShowCarInfor";
    public static final String SYS_SHOW_DVR_ICON = "Sys_Show_Dvr_Icon";
    public static final String SYS_SHOW_PHONE_LINK_ICON = "Sys_Show_Phonelink_Icon";
    public static final String SYS_SIMPLE_360_SWITCH_SET = "Sys_Simple_360_Switch_Set";
    public static final String SYS_STATUSBAR_ICON_CONFIG = "Sys_Statusbar_Icon_Config";
    public static final String SYS_STATUSBAR_ICON_CONFIG_KEY = "Sys_Statusbar_Icon_Config_Key";
    public static final String SYS_TITLE_HEIGHT = "Sys_TitleHeight";
    public static final String SYS_TMP_UNIT_SET = "Sys_Tmp_Unit_set";
    public static final String SYS_TULE_XFY_BACKCAR_STATE = "Sys_Tule_XFY_Backcar_state";
    public static final String SYS_TULE_XH_RADAR_STATE = "Sys_Tule_XFY_Backcar_state";
    public static final String SYS_TV_ON_OFF_KEY = "Sys_TVOnOff";
    public static final String SYS_UI_CATEGORY_KEY = "Sys_UICategory";
    public static final String SYS_UI_NUMBER_KEY = "Sys_UINumber";
    public static final String SYS_UI_NUMBER_KEY_TEXT = "Sys_UINumber_text";
    public static final String SYS_UI_STYLE_KEY = "Sys_UIStyleType";
    public static final String SYS_UI_STYLE_KEY_TEXT = "Sys_UIStyleType_text";
    public static final String SYS_USART_DVD_ENABLE = "Sys_Usart_Dvd";
    public static final String SYS_USART_TPMS_ENABLE = "Sys_Usart_Tpms";
    public static final String SYS_WEATHER_ENABLE_KEY = "Sys_WeatherEnable";
    public static final String SYS_WND_IN_TOP = "Sys_Wnd_In_Top";
    public static final String SYS_YOUTAI_CAR_SET = "Sys_YouTai_Car_Set";
    public static final String Settings_Fullscreen_KEY = "Settings_Fullscreen";
    public static final String Sys_Find_Car_Type_Key = "Sys_Find_Car_Type_Key";
    public static final String Sys_JUGUAL_Car_Type_Key = "Sys_JUGUAL_Car_Type_Key";
    public static final String Sys_Landrover_Car_Type_Key = "Sys_Landrover_Car_Type_Key";
    public static final String Sys_Shenxing_Car_Type_Key = "Sys_Shenxing_Car_Type_Key";
    private static final String TAG = "SysProviderOpt";
    public static final String TV_FullScreenMode_Key = "TV_FullScreenModeKey";
    public static final String VDO_FullscreenMode_KEY = "Vdo_FullscreenMode";
    public static final String VDO_LastLoopMode_KEY = "Vdo_LastLoopMode";
    public static final String VDO_LastPlayFilePath_KEY = "Vdo_LastPlayFilePath";
    public static final String VDO_LastPlayFilePos_KEY = "Vdo_LastPlayFilePos";
    public static final String VDO_LastPlayFileSize_KEY = "Vdo_LastPlayFileSize";
    public static final String VDO_LastScreenScaleMode_KEY = "Vdo_LastScreenScaleMode";
    public static final String VDO_StorageType_KEY = "Vdo_StorageType";
    private static SysProviderOpt mInstantProvider;
    private ContentResolver mCntResolver;
    private Context mContext;
    private Uri mUri = Uri.parse(CONTENT_NAME);
    private Object mEvtService = null;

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
        this.mContext = context;
        this.mCntResolver = context.getContentResolver();
    }

    private void checkEventService() {
        this.mEvtService = null;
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
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e.toString());
        }
        return string;
    }

    public int getRecordInteger(String keyName, int defaultValue) {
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
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e.toString());
        }
        return defaultValue;
    }

    public long getRecordLong(String keyName, long defaultValue) {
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
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e.toString());
        }
        return defaultValue;
    }

    public float getRecordFloat(String keyName, float defaultValue) {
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
        } catch (Exception e) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Log.e(TAG, e.toString());
        }
        return defaultValue;
    }

    public boolean getRecordBoolean(String keyName, boolean defaultValue) {
        boolean z = true;
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("keyvalue"));
                if (string.length() > 0) {
                    if (Integer.valueOf(string).intValue() != 1) {
                        z = false;
                    }
                    defaultValue = z;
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
        return defaultValue;
    }

    public void updateRecord(String keyName, String keyValue) {
        updateRecord(keyName, keyValue, true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e A[Catch: Exception -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x001c, B:7:0x0022, B:9:0x002c, B:17:0x003e), top: B:27:0x001c }] */
    public void updateRecord(String keyName, String keyValue, boolean insertIfNotRecord) {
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
                } catch (Exception e) {
                    e = e;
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
        } catch (Exception e2) {
            e = e2;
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
