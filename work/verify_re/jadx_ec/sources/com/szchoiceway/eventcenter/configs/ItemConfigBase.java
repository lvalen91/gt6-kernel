package com.szchoiceway.eventcenter.configs;

import com.szchoiceway.eventcenter.base.ItemBean6;

/* JADX INFO: loaded from: classes.dex */
public class ItemConfigBase {
    public static final String SAVE_AUTO_FULL_SCREEN_CONTROL = "Save_auto_full_screen_control";
    public static final String SAVE_AUTO_STANDBY = "Save_auto_standby";
    public static final String SAVE_BRIGHTNESS_MODE = "Save_brightness_mode";
    public static final String SAVE_EQ = "Save_eqq";
    public static final String SAVE_LANGUAGE = "Save_language";
    public static final String SAVE_PICTURE_SLIDESHOW = "Save_picture_slideshow";
    public static final String WHAT_ADD = "Add";
    public static final String WHAT_CANCEL_SAVED_WIFI = "Connect_cancel_saved_wifi";
    public static final String WHAT_CONNECT_AVAILABLE_WIFI = "Connect_available_wifi";
    public static final String WHAT_CONNECT_BLUETOOTH = "Connect_bluetooth";
    public static final String WHAT_CONNECT_BLUETOOTH_PAIRED = "Connect_bluetooth_paired";
    public static final String WHAT_CONNECT_SAVED_WIFI = "Connect_saved_wifi";
    public static final String WHAT_SAVE = "Save";
    public static final String WHAT_SEEK_TO = "Seek_to";
    public static final String WHAT_SUB = "Sub";
    public static final String WHAT_TO_NEXT = "To_next";
    public static final String WHAT_TO_PREV = "To_prev";
    public static final String WHAT_UNPAIR_BLUETOOTH = "Unpair_bluetooth";

    public ItemBean6 creatItemBean6(int i) {
        ItemBean6 itemBean6 = new ItemBean6();
        itemBean6.setTitleStrId(i);
        return itemBean6;
    }
}
