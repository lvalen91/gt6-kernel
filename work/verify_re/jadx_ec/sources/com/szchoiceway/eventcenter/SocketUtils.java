package com.szchoiceway.eventcenter;

import java.util.Locale;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class SocketUtils {
    public static final String MSG_ACC_STATUS = "CAR_ACC_STATUS:";
    public static final String MSG_ADJUST_BACKLIGHT = "ADJUST_BACKLIGHT:";
    public static final String MSG_AIRPLANE_MODE = "SYSTEM_AIRPLANE_MODE:";
    public static final String MSG_BACK_LIGHT_LEVEL = "BACK_LIGHT_LEVEL:";
    public static final String MSG_BT_CONNECT_STATUS = "BT_CONNECT_STATUS:";
    public static final String MSG_BT_PHONE_NUMBER = "BT_PHONE_NUMBER:";
    public static final String MSG_BT_SPEAKING_TIME = "BT_SPEAKING_TIME/";
    public static final String MSG_CARPLAY_CONNECT_STATUS = "CARPLAY_CONNECT_STATUS:";
    public static final String MSG_CAR_LIGHT_LEVEL = "CAR_LIGHT_LEVEL:";
    public static final String MSG_CURRENT_MODE_INFO = "CURRENT_MODE_INFO:";
    public static final String MSG_ETH_INDICATORS = "SYSTEM_ETH_INDICATORS:";
    public static final String MSG_MCU_ENCODE_STATE = "MCU_ENCODE_STATE:";
    public static final String MSG_MOBILE_DATA = "SYSTEM_MOBILE_DATA:";
    public static final String MSG_OUTSIDE_TEMP_VISIBILITY = "OUTSIDE_TEMP_VISIBILITY:";
    public static final String MSG_REFRESH_ALL_SIGNAL_VIEWS = "SYSTEM_ALL_SIGNAL_VIEWS:";
    public static final String MSG_START_MODE_ACTIVITY = "START_MODE_ACTIVITY:";
    public static final String MSG_START_STOP_STATE = "START_STOP_STATE:";
    public static final String MSG_VOLUME_INFO = "SYSTEM_VOLUME:";
    public static final String MSG_WIFI_STATE = "SYSTEM_WIFI_STATE:";
    public static final String ONCLICK_EVENT = "ONCLICK:";
    public static final String VIEW_BUTTON_360_CAM = "btn360CAM";
    public static final String VIEW_BUTTON_BLACK_SCREEN = "BtnBlackScreen";
    public static final String VIEW_BUTTON_BL_LEVEL = "chkBLLevel";
    public static final String VIEW_BUTTON_CARL_LEVEL = "chkLightLevel";
    public static final String VIEW_BUTTON_DVD_EJECT = "btnEject";
    public static final String VIEW_BUTTON_EXIT = "btnExit";
    public static final String VIEW_BUTTON_FORCE_OPEN_SCREEN = "OpenScreen";
    public static final String VIEW_BUTTON_HANGUP = "btnHangup";
    public static final String VIEW_BUTTON_HOME = "btnHome";
    public static final String VIEW_BUTTON_LISTEN = "btnListen";
    public static final String VIEW_BUTTON_MUTE_ICON = "ChkMuteIcon";
    public static final String VIEW_BUTTON_PLAY_NEXT = "btnPlayNext";
    public static final String VIEW_BUTTON_PLAY_PAUSE = "btnPlayPause";
    public static final String VIEW_BUTTON_PLAY_PREV = "btnPlayPrev";
    public static final String VIEW_BUTTON_POWER = "btnPower";
    public static final String VIEW_BUTTON_SHOW_VOL_BAR = "liVol";
    public static final String VIEW_BUTTON_START_STOP = "btnStartStop";
    public static final String VIEW_BUTTON_VOL_ADD = "btnVolAdd";
    public static final String VIEW_BUTTON_VOL_SUB = "btnVolSub";

    public static String getOnClickFormatedSockeString(String str, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = z ? "true" : "false";
        return String.format("ONCLICK:%s,%s", objArr);
    }

    public static String[] getParamArray(String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException();
        }
        return str2.replace(str, "").split(",");
    }

    public static int getBackLightValueFormSocketString(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        return Integer.valueOf(str.replace(MSG_BACK_LIGHT_LEVEL, "")).intValue();
    }

    public static String makeBackLightLevelSocketString(int i) {
        return String.format(Locale.CHINA, "BACK_LIGHT_LEVEL:%d", Integer.valueOf(i));
    }

    public static String makeVolumeInforSocketString(boolean z, int i) {
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[2];
        objArr[0] = z ? "true" : "false";
        objArr[1] = Integer.valueOf(i);
        return String.format(locale, "SYSTEM_VOLUME:%s,%d", objArr);
    }

    public static String makeWifiStateSocketString(boolean z, int i) {
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[2];
        objArr[0] = z ? "true" : "false";
        objArr[1] = Integer.valueOf(i);
        return String.format(locale, "SYSTEM_WIFI_STATE:%s,%d", objArr);
    }

    public static String makeMobileDataSocketString(boolean z, int i, int i2) {
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = z ? "true" : "false";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        return String.format(locale, "SYSTEM_MOBILE_DATA:%s,%d,%d", objArr);
    }

    public static String makeAirplaneModeSocketString(boolean z, int i) {
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[2];
        objArr[0] = z ? "true" : "false";
        objArr[1] = Integer.valueOf(i);
        return String.format(locale, "SYSTEM_AIRPLANE_MODE:%s,%d", objArr);
    }

    public static String makeEthIndicatorsSocketString(boolean z, int i) {
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[2];
        objArr[0] = z ? "true" : "false";
        objArr[1] = Integer.valueOf(i);
        return String.format(locale, "SYSTEM_ETH_INDICATORS:%s,%d", objArr);
    }

    public static String makeBTStatusSocketString(int i) {
        return String.format(Locale.CHINA, "BT_CONNECT_STATUS:%d", Integer.valueOf(i));
    }

    public static int getBTSatusFromSocketString(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        return Integer.valueOf(str.replace(MSG_BT_CONNECT_STATUS, "")).intValue();
    }

    public static String makeBTSpeakingTimeSocketString(String str) {
        return String.format("BT_SPEAKING_TIME/%s", str);
    }

    public static String makeCarPlayConnectStatusSocketString(int i) {
        return String.format(Locale.CHINA, "CARPLAY_CONNECT_STATUS:%d", Integer.valueOf(i));
    }

    public static String makeModeIntSocketString(int i) {
        return String.format(Locale.CHINA, "START_MODE_ACTIVITY:%d", Integer.valueOf(i));
    }

    public static String makeCurrentModeIntSocketString(int i) {
        return String.format(Locale.CHINA, "CURRENT_MODE_INFO:%d", Integer.valueOf(i));
    }

    public static String makeStartStopSocketString(boolean z) {
        Object[] objArr = new Object[1];
        objArr[0] = z ? "true" : "false";
        return String.format("START_STOP_STATE:%s", objArr);
    }

    public static String makeMcuEncodeSocketString(int i) {
        return String.format(Locale.CHINA, "MCU_ENCODE_STATE:%d", Integer.valueOf(i));
    }

    public static String getBTSpeakingTimeFromSocketString(String str) {
        if (str == null || str.length() == 0 || !str.contains(":")) {
            return "";
        }
        String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
        return strArrSplit.length <= 1 ? "" : strArrSplit[1];
    }

    public static String makeBTPhoneNumberSoketString(String str) {
        return String.format("BT_PHONE_NUMBER:%s", str);
    }

    public static String getBTPhoneNumberFromSocketString(String str) {
        if (str == null || str.length() == 0 || !str.contains(":")) {
            return "";
        }
        String[] strArrSplit = str.split(":");
        return strArrSplit.length <= 1 ? "" : strArrSplit[1];
    }

    public static String makeOutSideTempVisibility(boolean z) {
        Object[] objArr = new Object[1];
        objArr[0] = z ? "true" : "false";
        return String.format("OUTSIDE_TEMP_VISIBILITY:%s", objArr);
    }

    public static int getCarLightValueFormSocketString(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        return Integer.valueOf(str.replace(MSG_CAR_LIGHT_LEVEL, "")).intValue();
    }

    public static String makeCarLightLevelSocketString(int i) {
        return String.format(Locale.CHINA, "CAR_LIGHT_LEVEL:%d", Integer.valueOf(i));
    }

    public static String makeAccStateEvent(int i) {
        return String.format(Locale.CHINA, "CAR_ACC_STATUS:%d", Integer.valueOf(i));
    }

    public static int getAccStatus(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        return Integer.valueOf(str.replace(MSG_ACC_STATUS, "")).intValue();
    }
}
