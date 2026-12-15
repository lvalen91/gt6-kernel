package com.szchoiceway.canbus.jly.sevice;

/* JADX INFO: loaded from: classes.dex */
public enum MediaModeStr {
    SRC_NONE(""),
    SRC_RADIO("收音"),
    SRC_DVD("DVD"),
    SRC_USB("USB"),
    SRC_CARD("CARD"),
    SRC_IPOD("IPOD"),
    SRC_BT("蓝牙"),
    SRC_BTMUSIC("蓝牙音乐"),
    SRC_CMMB("CMMB"),
    SRC_TV("电视"),
    SRC_MOVIE("电影"),
    SRC_MUSIC("音乐"),
    SRC_EBOOK("EBOOK"),
    SRC_IMAGE("PICTURE"),
    SRC_ANDROID("ANDROID"),
    SRC_VMCD("VMCD"),
    SRC_NETWORK("NETWORK"),
    SRC_CARMEDIA("CARMEDIA"),
    SRC_CAR_BT("CAR_BT"),
    SRC_ATSL_AIRCONSOLE("AIRCONSOLE"),
    SRC_PHONELINK("手机互联"),
    SRC_SXM("SXM"),
    SRC_AUX("AUX"),
    SRC_BACKCAR("BACKCAR"),
    SRC_GPS("GPS"),
    SRC_HOME("HOME"),
    SRC_REHOME("REHOME"),
    SRC_COMPASS("COMPRESS"),
    SRC_STANDBY("STANDBY"),
    SRC_EQ("EQ"),
    SRC_BACKLIGHT_SET("BACKLIGHT_SET"),
    SRC_SETUP("SETUP"),
    SRC_FCAM("FCAM"),
    SRC_RCAM("RCAM"),
    SRC_BCAM("BCAM"),
    SRC_DVR("DVR"),
    SRC_MCU_VERSION("MCU_VERSION"),
    SRC_TW8823_VERSION("TW8823_VERSION"),
    SRC_NULL(""),
    SRC_POWERON(""),
    SRC_POWEROFF(""),
    SRC_MIX_GPS(""),
    SRC_IDLE_MODE(""),
    SRC_IDLE_MODE_RELEASE(""),
    SRC_CARAIR(""),
    SRC_BT_ECAR(""),
    SRC_EXPLORER(""),
    SRC_APPLIST(""),
    SRC_CAR_AUX(""),
    SRC_FILE_MANAGER(""),
    SRC_BT_ONLY(""),
    SRC_PIC(""),
    SRC_ONLINE_MUSIC("");

    private String value;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return super.compareTo((MediaModeStr) obj);
    }

    MediaModeStr(String val) {
        this.value = "";
        this.value = val;
    }

    public String getStrValue(int mCurMode) {
        return this.value;
    }
}
