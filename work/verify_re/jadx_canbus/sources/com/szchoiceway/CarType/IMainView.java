package com.szchoiceway.CarType;

import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.IEventService;

/* JADX INFO: loaded from: classes.dex */
public interface IMainView {
    public static final String FRAGMENT_ADVANCE_SET = "com.szchoiceway.settings.AdvanceSet";
    public static final String FRAGMENT_APP_CUSTOMIZE_SET = "com.szchoiceway.settings.CustomizeSet";
    public static final String FRAGMENT_BOOT_LOGO_SET = "com.szchoiceway.settings.BootLogoSet";
    public static final String FRAGMENT_CONTRAST_SET = "com.szchoiceway.settings.Contrast";
    public static final String FRAGMENT_DIMMER_SET = "com.szchoiceway.settings.Dimmer";
    public static final String FRAGMENT_EQ_SET = "com.szchoiceway.settings.Eq";
    public static final String FRAGMENT_FACTORY_SET = "com.szchoiceway.settings.Factory";
    public static final String FRAGMENT_GPS_SET = "com.szchoiceway.settings.GPSSet";
    public static final String FRAGMENT_LANGUAGE_SET = "com.szchoiceway.settings.Language";
    public static final String FRAGMENT_MAIN_PAGE = "com.szchoiceway.settings.MainPage";
    public static final String FRAGMENT_NAV_SET = "com.szchoiceway.settings.NaviSet";
    public static final String FRAGMENT_RADIO_SET = "com.szchoiceway.settings.RadioSet";
    public static final String FRAGMENT_RESET = "com.szchoiceway.settings.ReSet";
    public static final String FRAGMENT_SYS_SET = "com.szchoiceway.settings.Sys";
    public static final String FRAGMENT_TAG = "com.szchoiceway.settings.FragmentTag";
    public static final String FRAGMENT_TIME_SET = "com.szchoiceway.settings.TimeSet";
    public static final String FRAGMENT_TOUCH_KEY_SET = "com.szchoiceway.settings.TouchKeySet";
    public static final String FRAGMENT_WHEEL_SET = "com.szchoiceway.settings.WheelSet";
    public static final String FRAGMENT_WIFI_SET = "com.szchoiceway.settings.WifiSet";

    void changePage(String fragmentNavSet);

    void enableAllActions(boolean b);

    int getCurUIStartPos();

    IEventService getService();

    SysProviderOpt getSysProvider();

    boolean isInFullScrMode();

    boolean ismPassWordOK();

    void onBackPressed();

    void setmPassWordOK(boolean mPassWordOK);
}
