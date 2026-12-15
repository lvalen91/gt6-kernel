package com.szchoiceway.eventcenter.customer;

import android.content.Context;
import android.util.Log;
import com.szchoiceway.eventcenter.LoadConfig;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class Customer {
    public static final int CUSTOMER_NUM_AN_CHANG_XING = 10;
    public static final int CUSTOMER_NUM_AO_CHE_KAI = 1;
    public static final int CUSTOMER_NUM_CHANGTONG = 56;
    public static final int CUSTOMER_NUM_CHENFENG = 57;
    public static final int CUSTOMER_NUM_CHE_KU = 2;
    public static final int CUSTOMER_NUM_CHWY = 13;
    public static final int CUSTOMER_NUM_CXWY = 3;
    public static final int CUSTOMER_NUM_DE_CHANG = 12;
    public static final int CUSTOMER_NUM_DH = 59;
    public static final int CUSTOMER_NUM_HANGHUI = 60;
    public static final int CUSTOMER_NUM_HANG_ZHI_CHENG = 16;
    public static final int CUSTOMER_NUM_HAOJING = 20;
    public static final int CUSTOMER_NUM_JLY = 58;
    public static final int CUSTOMER_NUM_JUYUAN = 66;
    public static final int CUSTOMER_NUM_KAIERDA = 51;
    public static final int CUSTOMER_NUM_KELAIDE = 52;
    public static final int CUSTOMER_NUM_KE_WEI = 4;
    public static final int CUSTOMER_NUM_KFYC = 67;
    public static final int CUSTOMER_NUM_KSP = 5;
    public static final int CUSTOMER_NUM_LIKA = 62;
    public static final int CUSTOMER_NUM_PENG_HUI = 8;
    public static final int CUSTOMER_NUM_QICHEN = 50;
    public static final int CUSTOMER_NUM_SHENGPAI = 21;
    public static final int CUSTOMER_NUM_SIYI = 53;
    public static final int CUSTOMER_NUM_TLD = 64;
    public static final int CUSTOMER_NUM_WYD = 61;
    public static final int CUSTOMER_NUM_XC = 65;
    public static final int CUSTOMER_NUM_XING_SHUO = 15;
    public static final int CUSTOMER_NUM_XING_ZHI = 9;
    public static final int CUSTOMER_NUM_YEMA = 6;
    public static final int CUSTOMER_NUM_YLT = 55;
    public static final int CUSTOMER_NUM_YONG_HONG_DA = 11;
    public static final int CUSTOMER_NUM_ZHIHANG = 22;
    public static final int CUSTOMER_NUM_ZHONGMAI = 54;
    public static final int CUSTOMER_NUM_ZHONG_YI_CHANG = 7;
    public static final int CUSTOMER_NUM_ZHONG_YUE_CHUANG = 14;
    public static final int CUSTOMER_NUM_ZST = 63;
    public static final String DEFAULT_ICON_CONFIG = "ICON_NAVI,ICON_RADIO,ICON_MUSIC,ICON_AIR,ICON_CONSOLE,ICON_PIC,ICON_BT,ICON_MOVIE,ICON_CARPLAY,ICON_DVD,ICON_CUSTOMIZE,ICON_EXPLORER,ICON_PHONE_APP,ICON_SET,ICON_APPLIST,ICON_DVR,ICON_360_CAM,ICON_FILE_MANAGER,ICON_MORESETTING";
    public static final String ICON_360_CAM = "ICON_360_CAM";
    public static final String ICON_AIR = "ICON_AIR";
    public static final String ICON_APPLIST = "ICON_APPLIST";
    public static final String ICON_AUX = "ICON_AUX";
    public static final String ICON_BT = "ICON_BT";
    public static final String ICON_BT_MUSIC = "ICON_BLUTOOTH_MUSIC";
    public static final String ICON_CAM = "ICON_CAM";
    public static final String ICON_CARPLAY = "ICON_CARPLAY";
    public static final String ICON_CONSOLE = "ICON_CONSOLE";
    public static final String ICON_CUSTOMIZE = "ICON_CUSTOMIZE";
    public static final String ICON_DSP = "ICON_DSP";
    public static final String ICON_DVD = "ICON_DVD";
    public static final String ICON_DVR = "ICON_DVR";
    public static final String ICON_EXPLORER = "ICON_EXPLORER";
    public static final String ICON_FILE_MANAGER = "ICON_FILE_MANAGER";
    public static final String ICON_HIDE = "hide";
    public static final String ICON_MORESETTING = "ICON_MORESETTING";
    public static final String ICON_MOVIE = "ICON_MOVIE";
    public static final String ICON_MUSIC = "ICON_MUSIC";
    public static final String ICON_NAVI = "ICON_NAVI";
    public static final String ICON_PHONE_APP = "ICON_PHONE_APP";
    public static final String ICON_PIC = "ICON_PIC";
    public static final String ICON_RADIO = "ICON_RADIO";
    public static final String ICON_SET = "ICON_SET";
    public static final String ICON_SHAHID = "ICON_SHAHID";
    public static final String ICON_TAIL_GATE = "ICON_TAIL_GATE";
    public static final String ICON_TV = "ICON_TV";
    public static final int UI_NUM_1200KLD1 = 131;
    public static final int UI_NUM_1200KLD2 = 132;
    public static final int UI_NUM_1200KLD3 = 326;
    public static final int UI_NUM_ACK_GOLDEN = 47;
    public static final int UI_NUM_ANYUXIN = 65;
    public static final int UI_NUM_AN_CHANG_XING = 15;
    public static final int UI_NUM_BLACK = 1;
    public static final int UI_NUM_CARCOOL_BENTLEY = 1037;
    public static final int UI_NUM_CARCOOL_BLUE = 113;
    public static final int UI_NUM_CARCOOL_BLUE3 = 123;
    public static final int UI_NUM_CARCOOL_LANDROVER = 44;
    public static final int UI_NUM_CARCOOL_LUH = 138;
    public static final int UI_NUM_CARCOOL_PORSCHE = 1038;
    public static final int UI_NUM_CARCOOL_TOYOTA = 1039;
    public static final int UI_NUM_CHANGTONG = 121;
    public static final int UI_NUM_CHENGFENG = 116;
    public static final int UI_NUM_CHWY = 19;
    public static final int UI_NUM_CHWY_HL = 37;
    public static final int UI_NUM_CHWY_TZ = 136;
    public static final int UI_NUM_CHWY_UI4 = 108;
    public static final int UI_NUM_CHWY_UI4_1600x720 = 127;
    public static final int UI_NUM_CHWY_UI4_CRUISER = 112;
    public static final int UI_NUM_CHWY_UI4_GYRO = 118;
    public static final int UI_NUM_CHWY_UI4_NAVI = 126;
    public static final int UI_NUM_CHWY_UI5 = 111;
    public static final int UI_NUM_COMMON = 0;
    public static final int UI_NUM_CRUISER = 43;
    public static final int UI_NUM_CXWY = 6;
    public static final int UI_NUM_DAO_HANG = 110;
    public static final int UI_NUM_DAZHONG = 2;
    public static final int UI_NUM_DE_CHANG = 17;
    public static final int UI_NUM_HAI_DI_SI = 31;
    public static final int UI_NUM_HANG_HUI = 119;
    public static final int UI_NUM_HANG_ZHI_CHENG = 30;
    public static final int UI_NUM_HAOJING = 28;
    public static final int UI_NUM_H_XCP_UI3 = 12000;
    public static final int UI_NUM_H_XIAOMI = 7000;
    public static final int UI_NUM_H_YILING = 11000;
    public static final int UI_NUM_JLY = 117;
    public static final int UI_NUM_JLY_PORSCHE = 124;
    public static final int UI_NUM_JY = 130;
    public static final int UI_NUM_KAIERDA_UI1 = 67;
    public static final int UI_NUM_KAIERDA_UI2 = 68;
    public static final int UI_NUM_KEWEI = 7;
    public static final int UI_NUM_KLD = 100;
    public static final int UI_NUM_KLD_UI2 = 114;
    public static final int UI_NUM_KSP = 8;
    public static final int UI_NUM_KSP_GOLDEN = 56;
    public static final int UI_NUM_KSP_GOLDEN_1 = 58;
    public static final int UI_NUM_KSP_UI2 = 42;
    public static final int UI_NUM_KSP_UI2_1 = 57;
    public static final int UI_NUM_KSP_UI3 = 102;
    public static final int UI_NUM_KSP_UI3_1 = 105;
    public static final int UI_NUM_KSP_UI4 = 115;
    public static final int UI_NUM_KW_PG = 49;
    public static final int UI_NUM_KW_UI2 = 120;
    public static final int UI_NUM_KW_UI_1080P = 106;
    public static final int UI_NUM_KW_UI_TURKEY = 107;
    public static final int UI_NUM_LONGHANG = 69;
    public static final int UI_NUM_LUOMU = 59;
    public static final int UI_NUM_LUOMU_METRICS = 60;
    public static final int UI_NUM_MOKA = 66;
    public static final int UI_NUM_OCAR = 13;
    public static final int UI_NUM_OCAR_BENZ = 103;
    public static final int UI_NUM_OCAR_PAJERO_UI2 = 104;
    public static final int UI_NUM_QICHEN = 25;
    public static final int UI_NUM_RM1 = 133;
    public static final int UI_NUM_RM2 = 134;
    public static final int UI_NUM_SHENG_PAI = 61;
    public static final int UI_NUM_SHENG_PAI2 = 101;
    public static final int UI_NUM_SIYI_UI2 = 71;
    public static final int UI_NUM_SIYI_UI3 = 72;
    public static final int UI_NUM_SIYI_UI4 = 137;
    public static final int UI_NUM_SIYI_UI5 = 139;
    public static final int UI_NUM_SR7 = 11;
    public static final int UI_NUM_THKR = 70;
    public static final int UI_NUM_TLD = 128;
    public static final int UI_NUM_TU_LE = 32;
    public static final int UI_NUM_WEIYIDA = 122;
    public static final int UI_NUM_WEIYIDA_3D = 10022;
    public static final int UI_NUM_WEIYIDA_GT7_F150 = 10029;
    public static final int UI_NUM_WEIYIDA_GT7_UI2 = 10028;
    public static final int UI_NUM_WEIYIDA_UI2 = 125;
    public static final int UI_NUM_WEIYIDA_UI3 = 325;
    public static final int UI_NUM_XC = 129;
    public static final int UI_NUM_XINGSHUO_UI2 = 23;
    public static final int UI_NUM_XING_SHUO_UI1 = 21;
    public static final int UI_NUM_XING_ZHI = 14;
    public static final int UI_NUM_YEMA = 9;
    public static final int UI_NUM_YEMA_UI2 = 12;
    public static final int UI_NUM_YIGAOXIN = 7500;
    public static final int UI_NUM_YIMI_UI2 = 327;
    public static final int UI_NUM_YIMI_UI3 = 328;
    public static final int UI_NUM_YIMI_UI_NISSAN = 330;
    public static final int UI_NUM_YI_LONG_TE = 109;
    public static final int UI_NUM_YONG_HONG_DA = 16;
    public static final int UI_NUM_ZHE_SI_TE = 62;
    public static final int UI_NUM_ZHIYIN_VERTICAL = 10027;
    public static final int UI_NUM_ZHI_HANG_UI1 = 63;
    public static final int UI_NUM_ZHI_HANG_UI2 = 64;
    public static final int UI_NUM_ZHONGMAI = 83;
    public static final int UI_NUM_ZHONGMAI_BLUE = 85;
    public static final int UI_NUM_ZHONG_YI_CHANG = 10;
    public static final int UI_STYLE_NUM_HAOYING = 28;
    public static final int UI_STYLE_NUM_QICHEN = 25;
    protected boolean isConsoleAvailable;
    protected int mCarType;
    protected LoadConfig mConfig;
    protected Context mContext;
    protected int mCustomerType;
    protected int mLogoType;
    protected SysProviderOpt mProvider;
    protected int mUINumber;

    protected String getAirConsoleReplacementIcon() {
        return ICON_PIC;
    }

    protected String getDefaultConfig() {
        return DEFAULT_ICON_CONFIG;
    }

    Customer() {
        this.mCarType = 0;
        this.isConsoleAvailable = false;
    }

    public Customer(Context context, SysProviderOpt sysProviderOpt, LoadConfig loadConfig) {
        this.mCarType = 0;
        this.isConsoleAvailable = false;
        this.mProvider = sysProviderOpt;
        this.mCustomerType = sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_CUSTOMER_TYPE_KEY, 0);
        this.mUINumber = this.mProvider.getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
        this.mCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_LOGO_TYPE_KEY, 0);
        this.mLogoType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_LOGO_TYPE_KEY, 0);
        this.mConfig = loadConfig;
        this.mContext = context;
    }

    protected boolean checkHdmiExsist() {
        return new File("/sys/devices/platform/vehicle/tp6806_ch").exists();
    }

    protected boolean showTVIcon() {
        return this.mProvider.getRecordBoolean(SysProviderOpt.SYS_TV_ON_OFF_KEY, false);
    }

    public boolean is360CamAvailable() {
        LoadConfig loadConfig;
        boolean z = false;
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_LVDS_360_ENABLE, false) || ((loadConfig = this.mConfig) != null && loadConfig.is360CamAvailable())) {
            z = true;
        }
        Log.d("is360CamAvailable", "is360CamAvailable" + z);
        return z;
    }

    protected boolean isHideFileManager(boolean z) {
        return !z || is360CamAvailable();
    }

    protected void replaceConfig(String[] strArr, String str, boolean z) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].contains(str)) {
                strArr[i] = z ? "hide/" + str : str;
            }
        }
    }

    public String getLableIdByTag(String str) {
        str.hashCode();
        switch (str) {
            case "ICON_BT":
                return this.mContext.getString(R.string.lbl_bt);
            case "ICON_TV":
                return this.mContext.getString(R.string.lbl_tv);
            case "ICON_CARPLAY":
                return this.mContext.getString(R.string.lbl_carplay);
            case "ICON_PHONE_APP":
                return this.mContext.getString(R.string.lbl_phonelink);
            case "ICON_CONSOLE":
                return this.mContext.getString(R.string.lbl_console);
            case "ICON_TAIL_GATE":
                return this.mContext.getString(R.string.lbl_electric_tail_gate);
            case "ICON_SHAHID":
                return "Shahid";
            case "ICON_AIR":
                return this.mContext.getString(R.string.lbl_air);
            case "ICON_AUX":
                return this.mContext.getString(R.string.lbl_aux);
            case "ICON_CAM":
                return this.mContext.getString(R.string.lbl_cam);
            case "ICON_DSP":
                return "DSP";
            case "ICON_DVD":
                return this.mContext.getString(R.string.lbl_dvd);
            case "ICON_DVR":
                return this.mContext.getString(R.string.lbl_dvr);
            case "ICON_PIC":
                return this.mContext.getString(R.string.lbl_picture);
            case "ICON_SET":
                return this.mContext.getString(R.string.lbl_set);
            case "ICON_FILE_MANAGER":
                return this.mContext.getString(R.string.lbl_filemanager);
            case "ICON_EXPLORER":
                return this.mContext.getString(R.string.lbl_explorer);
            case "ICON_360_CAM":
                return this.mContext.getString(R.string.lbl_360);
            case "ICON_CUSTOMIZE":
                return this.mContext.getString(R.string.lbl_customize);
            case "ICON_APPLIST":
                return this.mContext.getString(R.string.lbl_applist);
            case "ICON_BLUTOOTH_MUSIC":
                return this.mContext.getString(R.string.btmain_btmusic);
            case "ICON_MOVIE":
                return this.mContext.getString(R.string.lbl_video);
            case "ICON_MUSIC":
                return this.mContext.getString(R.string.lbl_music);
            case "ICON_RADIO":
                return this.mContext.getString(R.string.lbl_radio);
            case "ICON_NAVI":
                return this.mContext.getString(R.string.lbl_nav);
            case "ICON_MORESETTING":
                return this.mContext.getString(R.string.lbl_other_set);
            default:
                return "";
        }
    }
}
