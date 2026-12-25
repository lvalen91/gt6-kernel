package com.szchoiceway.eventcenter.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemProperties;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class SystemUtils {
    private static final String TAG = "SystemUtils";
    private EventService mContext;
    protected SysProviderOpt mSysProviderOpt;

    public SystemUtils(EventService eventService) {
        this.mSysProviderOpt = null;
        this.mContext = eventService;
        this.mSysProviderOpt = eventService.getSysProviderOpt();
    }

    public static String checkMcuUpgradeFilePath(Context context, SysProviderOpt sysProviderOpt) {
        String strSubstring;
        boolean z;
        List<VolumeInfo> volumes = ((StorageManager) context.getSystemService(StorageManager.class)).getVolumes();
        Collections.sort(volumes, VolumeInfo.getDescriptionComparator());
        String recordValue = sysProviderOpt.getRecordValue(SysProviderOpt.SYS_MCU_VERSION);
        if (recordValue == null || recordValue.length() < 4) {
            strSubstring = "RL7A";
            z = false;
        } else {
            strSubstring = recordValue.substring(0, 4);
            z = true;
        }
        String[] strArr = {"RL78.bin", "RL7G.bin", "RL7A.bin", "RL7W.bin", "RL88.bin", "RL8A.bin", "RL8G.bin", "RL8W.bin", "RL98.bin", "RL9A.bin", "RL9G.bin", "RL9W.bin", "RLC0.bin", "AT01.bin"};
        for (VolumeInfo volumeInfo : volumes) {
            if (volumeInfo.getType() == 0 && volumeInfo.isMountedReadable()) {
                Log.i(TAG, "isMcuVerGet = " + z);
                if (z) {
                    File file = new File(volumeInfo.getPath() + InternalZipConstants.ZIP_FILE_SEPARATOR + strSubstring + ".bin");
                    if (file.exists()) {
                        return file.getPath();
                    }
                } else {
                    for (int i = 0; i < 14; i++) {
                        File file2 = new File(volumeInfo.getPath() + InternalZipConstants.ZIP_FILE_SEPARATOR + strArr[i]);
                        if (file2.exists()) {
                            return file2.getPath();
                        }
                    }
                }
            }
        }
        if (z) {
            File file3 = new File("/data/local/" + strSubstring + ".bin");
            if (file3.exists()) {
                return file3.getPath();
            }
            return null;
        }
        for (int i2 = 0; i2 < 14; i2++) {
            File file4 = new File("/data/local/" + strArr[i2]);
            if (file4.exists()) {
                return file4.getPath();
            }
        }
        return null;
    }

    public static String getApkInfo(Context context, String str) {
        Log.i(TAG, "getApkInfo: apkPath = " + str);
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 1);
        String string = null;
        if (packageArchiveInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            string = applicationInfo.loadLabel(packageManager).toString();
            Log.i("Utils", "getApkInfo: label = " + string);
            return string;
        } catch (OutOfMemoryError e) {
            Log.e("ApkIconLoader", e.toString());
            return string;
        }
    }

    public static boolean getCmdResult() {
        return SystemProperties.get("sys.apk_path").equals("true");
    }

    public static void runCmd(String str) {
        Log.i(TAG, "runCmd: cmd = " + str);
        SystemProperties.set("sys.apk_path", str);
        SystemProperties.set("ctl.start", "install_apk");
    }

    public static void runCmd2(String str) {
        Log.i(TAG, "runCmd2: cmd = " + str);
        SystemProperties.set("sys.apk_path", str);
        SystemProperties.set("ctl.start", "install_apk2");
    }

    public void initNaviAndStatusBarHeight(int i, int i2) {
        Log.d(TAG, "getDimensionPixelSize:persist.sys.status_bar_height = " + SystemProperties.getInt("persist.sys.status_bar_height", -1));
        Log.d(TAG, "getDimensionPixelSize:persist.sys.navigation_bar_height = " + SystemProperties.getInt("persist.sys.navigation_bar_height", -1));
        Log.d(TAG, "getDimensionPixelSize:persist.sys.show_statusbar = " + SystemProperties.getInt("persist.sys.show_statusbar", -1));
        Log.d(TAG, "getDimensionPixelSize:persist.sys.show_navigationbar = " + SystemProperties.getInt("persist.sys.show_navigationbar", -1));
        Log.d(TAG, "getDimensionPixelSize:persist.sys.navigation_bar_height_landscape = " + SystemProperties.getInt("persist.sys.navigation_bar_height_landscape", -1));
        Log.d(TAG, "getDimensionPixelSize:mEvtApp.isHorizontal() = " + this.mContext.getEvtApp().isHorizontal());
        boolean recordBoolean = this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_LANDSCAPE_KEY, false);
        Log.i(TAG, "getDimensionPixelSize bLandScape: " + recordBoolean);
        if (Build.VERSION.SDK_INT > 29) {
            Log.i(TAG, "getDimensionPixelSize bLandScape 33: " + recordBoolean);
        }
        Log.d(TAG, "getDimensionPixelSize:persist.sys.status_bar_height_landscape = " + SystemProperties.getInt("persist.sys.status_bar_height_landscape", -1));
        int recordInteger = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
        if (this.mContext.getcustomerType() == 53) {
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, "1");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, "1");
        } else {
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, "0");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, "0");
        }
        if (this.mContext.getUINumber() == 85) {
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, "1");
        }
        if (recordInteger == 108 || recordInteger == 127) {
            SystemProperties.set("persist.sys.show_statusbar", "0");
            SystemProperties.set("persist.sys.show_navigationbar", "0");
            SystemProperties.set("persist.sys.status_bar_height_landscape", "0");
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", "0");
            SystemProperties.set("persist.sys.navigation_bar_height", "0");
        } else if (recordInteger == 44 || recordInteger == 138) {
            SystemProperties.set("persist.sys.show_statusbar", "1");
            SystemProperties.set("persist.sys.show_navigationbar", "0");
            SystemProperties.set("persist.sys.status_bar_height_landscape", "64");
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", "0");
            SystemProperties.set("persist.sys.navigation_bar_height", "0");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, "1");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, "1");
        } else if (recordInteger == 126) {
            SystemProperties.set("persist.sys.show_navigationbar", "1");
            SystemProperties.set("persist.sys.show_statusbar", "0");
            SystemProperties.set("persist.sys.status_bar_height_landscape", "0");
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", "240");
        } else if (recordBoolean) {
            SystemProperties.set("persist.sys.show_statusbar", "1");
            SystemProperties.set("persist.sys.show_navigationbar", "0");
            if (i == 1920 && i2 == 1080) {
                SystemProperties.set("persist.sys.status_bar_height_landscape", "92");
            } else if (i == 1920 && i2 == 1200) {
                SystemProperties.set("persist.sys.status_bar_height_landscape", "100");
            } else {
                SystemProperties.set("persist.sys.status_bar_height_landscape", "60");
            }
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", "0");
            SystemProperties.set("persist.sys.navigation_bar_height", "0");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, "1");
            this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, "1");
        } else {
            SystemProperties.set("persist.sys.show_statusbar", "1");
            SystemProperties.set("persist.sys.show_navigationbar", "1");
            SystemProperties.set("persist.sys.status_bar_height_landscape", "-1");
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", "-1");
            SystemProperties.set("persist.sys.status_bar_height", "-1");
            SystemProperties.set("persist.sys.navigation_bar_height", "-1");
        }
        Log.i(TAG, "getDimensionPixelSize bStatus: " + this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, false));
        Log.i(TAG, "getDimensionPixelSize bStatusPanel: " + this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, false));
        setHdmiOutFullScreen();
    }

    public void initSysBTLaunchSound() {
        if (!this.mSysProviderOpt.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false)) {
            SystemProperties.set("Sys.Zxw.Built.In.Bluetooth.Launch", "0");
            SystemProperties.set("persist.zj.force_cp_mic_8k", "false");
            SystemProperties.set("persist.blinkbt.aec.stereo", "true");
            if (this.mContext.getCanCarType() == 343 || this.mContext.getUINumber() == 108) {
                SystemProperties.set("persist.blinkbt.aec.delay", "540");
                SystemProperties.set("persist.blinkbt.carplay.aecdelay", "100");
                return;
            } else {
                SystemProperties.set("persist.blinkbt.aec.delay", "10");
                SystemProperties.set("persist.blinkbt.carplay.aecdelay", "0");
                return;
            }
        }
        SystemProperties.set("Sys.Zxw.Built.In.Bluetooth.Launch", "1");
        SystemProperties.set("vendor.audio.hu.aec", "true");
        SystemProperties.set("persist.zj.force_cp_mic_8k", "true");
        SystemProperties.set("persist.blinkbt.aec.stereo", "false");
        SystemProperties.set("persist.blinkbt.aec.delay", "400");
        SystemProperties.set("persist.blinkbt.carplay.aecdelay", "0");
        setSysBTMediaButton();
        if (this.mContext.getcustomerType() == 4 || this.mContext.getcustomerType() == 61) {
            SystemProperties.set("Sys.Zxw.Force.Speak.On", "1");
        }
    }

    public void setHdmiOutFullScreen() {
        boolean recordBoolean = this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_HDMI_OUT_FULL_SCREEN_KEY, true);
        Log.i(TAG, "setHdmiOutFullScreen bHdmiFull: " + recordBoolean);
        SystemProperties.set("persist.sys.hdmi.fullscreen", recordBoolean ? "1" : "0");
    }

    public void setSysBTMediaButton() {
        SystemProperties.set("sys.intercept.bt.headphone.button", "true");
    }

    public void setSysFlashSizeGiga() {
        this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_RAM_SIZE_GIGA_KEY, 0);
        SystemProperties.set("persist.flash.size.giga", this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_FLASH_SIZE_GIGA_KEY, 0) + "");
    }

    public void startRecentTask() {
        this.mContext.sendBroadcast(new Intent(EventUtils.ACTION_RECENTTASK));
    }
}
