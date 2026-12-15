package com.szchoiceway.eventcenter.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemProperties;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.eventcenter.CarFactoryUtils;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IniFile;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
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

    public void initNaviAndStatusBarHeight(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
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
        if (recordInteger == 10022 || recordInteger == 10027 || recordInteger == 10028 || recordInteger == 10029) {
            SystemProperties.set("persist.sysui.background", "1");
        } else {
            SystemProperties.set("persist.sysui.background", "0");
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
            if (i == 1024 && i2 == 600) {
                SystemProperties.set("persist.sys.status_bar_height_landscape", "38");
            } else {
                SystemProperties.set("persist.sys.status_bar_height_landscape", "64");
            }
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
            if (Build.VERSION.SDK_INT > 33) {
                if (i <= 768) {
                    i5 = 38;
                    i6 = 150;
                } else if (i > 768 && i <= 800) {
                    i5 = 46;
                    i6 = EventUtils.CARTYPE_CHEVROLET_KEPAQI_LO;
                } else if (i == 1200 && i2 <= 1600) {
                    i5 = 60;
                    i6 = 234;
                } else if (i < 1600 || i2 > 2560) {
                    i5 = 70;
                    i6 = EventUtils.CARTYPE_DACIA_SANDERO;
                } else {
                    i5 = 90;
                    i6 = 370;
                }
                if (recordInteger == 10029 && i == 1200 && i2 == 1920) {
                    i3 = 144;
                    i4 = 374;
                } else {
                    i3 = i5;
                    i4 = i6;
                }
            } else {
                i3 = -1;
                i4 = -1;
            }
            SystemProperties.set("persist.sys.status_bar_height_landscape", i3 + "");
            SystemProperties.set("persist.sys.status_bar_height", i3 + "");
            SystemProperties.set("persist.sys.navigation_bar_height_landscape", i4 + "");
            SystemProperties.set("persist.sys.navigation_bar_height", i4 + "");
        }
        Log.i(TAG, "getDimensionPixelSize bStatus: " + this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CUSTOMER_STATUSBAR_KEY, false));
        Log.i(TAG, "getDimensionPixelSize bStatusPanel: " + this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_CUSTOMER_SYSTEMUI_PANEL_KEY, false));
        setHdmiOutFullScreen();
    }

    public void setHdmiOutFullScreen() {
        boolean recordBoolean = this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_HDMI_OUT_FULL_SCREEN_KEY, true);
        Log.i(TAG, "setHdmiOutFullScreen bHdmiFull: " + recordBoolean);
        SystemProperties.set("persist.sys.hdmi.fullscreen", recordBoolean ? "1" : "0");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[Catch: Exception -> 0x0130, TryCatch #0 {Exception -> 0x0130, blocks: (B:3:0x0004, B:23:0x0083, B:26:0x0088, B:42:0x00a2, B:46:0x00aa, B:45:0x00a7, B:37:0x009a, B:47:0x00ab, B:49:0x00b1, B:51:0x0110, B:54:0x0118, B:57:0x0120, B:60:0x0128), top: B:66:0x0004, inners: #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public boolean onReadScreenConfigReset() throws Throwable {
        ?? r5;
        String str;
        boolean z = false;
        try {
            File file = new File(CarFactoryUtils.LOGO_PATH);
            if (file.exists()) {
                r5 = 0;
                FileInputStream fileInputStream = null;
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[16384];
                            int i = fileInputStream2.read(bArr, 0, 16384);
                            fileInputStream2.close();
                            Log.i(TAG, "onReadScreenConfigReset len: " + i);
                            if (i != -1) {
                                String strTrim = new String(bArr, StandardCharsets.UTF_8).trim();
                                Log.i(TAG, "onReadScreenConfigReset: strzZxwConfig = " + strTrim + ", strzZxwConfig.length() = " + strTrim.length());
                                if (strTrim == null || (strTrim != null && strTrim.length() == 0)) {
                                    try {
                                        try {
                                            fileInputStream2.close();
                                        } catch (Exception e) {
                                            e = e;
                                            z = true;
                                            e.printStackTrace();
                                            return z;
                                        }
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                    return true;
                                }
                            }
                            try {
                                fileInputStream2.close();
                            } catch (IOException e3) {
                                e = e3;
                                e.printStackTrace();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e5) {
                                    e = e5;
                                    e.printStackTrace();
                                }
                            }
                            r5 = 34;
                            if (Build.VERSION.SDK_INT != 34) {
                                IniFile iniFile = new IniFile(CarFactoryUtils.LOGO_PATH);
                                str = iniFile.get("zxw_Config", "ScreenChip");
                                r5 = iniFile.get("zxw_Config", "ScreenWidth");
                                String str2 = iniFile.get("zxw_Config", "ScreenHeight");
                                String str3 = iniFile.get("zxw_Config", "PanelType");
                                Log.i(TAG, "onReadScreenConfigReset: ChipType = " + str + ", PanelType = " + str3);
                                Log.i(TAG, "onReadScreenConfigReset: ScreenWidth = " + r5 + " | " + str2);
                                z = str == null ? true : true;
                            }
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            r5 = fileInputStream2;
                            if (r5 != 0) {
                                try {
                                    r5.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            }
            r5 = 34;
            if (Build.VERSION.SDK_INT != 34) {
                IniFile iniFile2 = new IniFile(CarFactoryUtils.LOGO_PATH);
                str = iniFile2.get("zxw_Config", "ScreenChip");
                r5 = iniFile2.get("zxw_Config", "ScreenWidth");
                String str4 = iniFile2.get("zxw_Config", "ScreenHeight");
                String str5 = iniFile2.get("zxw_Config", "PanelType");
                Log.i(TAG, "onReadScreenConfigReset: ChipType = " + str + ", PanelType = " + str5);
                Log.i(TAG, "onReadScreenConfigReset: ScreenWidth = " + r5 + " | " + str4);
                if ((str == null && str.length() == 0) || ((str5 != null && str5.length() == 0) || ((r5 != 0 && r5.length() == 0) || (str4 != null && str4.length() == 0)))) {
                }
            }
        } catch (Exception e8) {
            e = e8;
        }
        return z;
    }

    public void startRecentTask() {
        this.mContext.sendBroadcast(new Intent(EventUtils.ACTION_RECENTTASK));
    }

    public void initSysBTLaunchSound() {
        if (this.mSysProviderOpt.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false)) {
            SystemProperties.set("Sys.Zxw.Built.In.Bluetooth.Launch", "1");
            SystemProperties.set("vendor.audio.hu.aec", "true");
            SystemProperties.set("persist.zj.force_cp_mic_8k", "true");
            SystemProperties.set("persist.blinkbt.aec.stereo", "false");
            SystemProperties.set("persist.blinkbt.aec.delay", "400");
            SystemProperties.set("persist.blinkbt.carplay.aecdelay", "0");
            setSysBTMediaButton();
            if (this.mContext.getcustomerType() == 4 || this.mContext.getcustomerType() == 61) {
                SystemProperties.set("Sys.Zxw.Force.Speak.On", "1");
                return;
            }
            return;
        }
        SystemProperties.set("Sys.Zxw.Built.In.Bluetooth.Launch", "0");
        SystemProperties.set("persist.zj.force_cp_mic_8k", "false");
        SystemProperties.set("persist.blinkbt.aec.stereo", "true");
        int i = SystemProperties.getInt("sys.mic.type.usb", 0);
        Log.i(TAG, "initSysBTLaunchSound iSysMicType: " + i);
        if (i != 1) {
            if (this.mContext.getCanCarType() == 343 || this.mContext.getUINumber() == 108) {
                SystemProperties.set("persist.blinkbt.aec.delay", "540");
                SystemProperties.set("persist.blinkbt.carplay.aecdelay", "100");
            } else {
                SystemProperties.set("persist.blinkbt.aec.delay", "10");
                SystemProperties.set("persist.blinkbt.carplay.aecdelay", "0");
            }
        }
    }

    public void setSysBTMediaButton() {
        SystemProperties.set("sys.intercept.bt.headphone.button", "true");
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

    public static boolean getCmdResult() {
        return SystemProperties.get("sys.apk_path").equals("true");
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
            File file4 = new File("/storage/emulated/0/" + strSubstring + ".bin");
            if (!file4.exists()) {
                return null;
            }
            String path = file4.getPath();
            Log.i(TAG, "checkMcuUpgradeFilePath:local path =  " + path);
            return path;
        }
        for (int i2 = 0; i2 < 14; i2++) {
            String str = strArr[i2];
            File file5 = new File("/data/local/" + str);
            if (file5.exists()) {
                return file5.getPath();
            }
            File file6 = new File("/storage/emulated/0/" + str);
            if (file6.exists()) {
                String path2 = file6.getPath();
                Log.i(TAG, "checkMcuUpgradeFilePath:local path 2 =  " + path2);
                return path2;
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

    public void setSysCarplayNaviVideoStreamConfig() {
        if (SystemProperties.getInt("sys.carplay.navi.video.stream.flag", 0) == 0) {
            int i = SystemProperties.getInt("persist.zj.dashboard.width", 0);
            int i2 = SystemProperties.getInt("persist.zj.dashboard.height", 0);
            Log.i(TAG, "setSysCarplayNaviVideoStreamConfig dashboardWidth: " + i + ", dashboardHeight: " + i2);
            if (i != 0 || i2 != 0) {
                SystemProperties.set("persist.zj.dashboard.width", "0");
                SystemProperties.set("persist.zj.dashboard.height", "0");
            }
            SystemProperties.set("persist.sylink.viewArea.rect", "");
            SystemProperties.set("persist.sylink.viewArea.padding", "");
        }
    }

    public void setSysFlashSizeGiga() {
        this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_RAM_SIZE_GIGA_KEY, 0);
        SystemProperties.set("persist.flash.size.giga", this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_FLASH_SIZE_GIGA_KEY, 0) + "");
    }

    public Bitmap getBootLogoBitmap() {
        int i;
        Bitmap bitmapRotateImage;
        Bitmap carBootLogoBitmap = null;
        try {
            try {
                File file = new File("/sdcard/bootlogo.bmp");
                Log.i(TAG, "getBootLogoBitmap file.exists(): " + file.exists());
                RandomAccessFile randomAccessFile = new RandomAccessFile(CarFactoryUtils.LOGO_PATH, "rw");
                randomAccessFile.seek(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                byte[] bArr = new byte[2];
                int i2 = 0;
                randomAccessFile.read(bArr, 0, 2);
                Log.i(TAG, "getBootLogoBitmap: bmpFileSize = " + EventUtils.bytesToHexString(bArr));
                if (bArr[0] != 66 && bArr[1] != 77) {
                    randomAccessFile.close();
                    return null;
                }
                randomAccessFile.seek(1048578L);
                byte[] bArr2 = new byte[4];
                randomAccessFile.read(bArr2, 0, 4);
                Log.i(TAG, "getBootLogoBitmap: bySize = " + EventUtils.bytesToHexString(bArr2));
                long j = ((bArr2[2] << 16) & 16711680) | ((bArr2[3] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr2[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr2[0] & EventUtils.CAR_AIR_KEY_NONE);
                Log.i(TAG, "getBootLogo getBootLogoBitmap: bfSize = " + j);
                randomAccessFile.seek(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                int i3 = (int) j;
                byte[] bArr3 = new byte[i3];
                randomAccessFile.read(bArr3);
                randomAccessFile.close();
                Log.i(TAG, "getBootLogoBitmap: result = " + EventUtils.bytesToHexString(bArr3));
                byte[] bArr4 = new byte[i3];
                System.arraycopy(bArr3, 0, bArr4, 0, i3);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                randomAccessFile2.seek(0L);
                randomAccessFile2.write(bArr4);
                randomAccessFile2.close();
                try {
                    carBootLogoBitmap = CarFactoryUtils.getCarBootLogoBitmap("/sdcard/bootlogo.bmp");
                    String str = SystemProperties.get("ro.sf.hwrotation");
                    Log.i(TAG, "getBootLogoBitmap sf = " + str);
                    if (SystemProperties.getInt("sys.zxw.support.screen.rotation", 0) != 1 && str != null && str.length() != 0) {
                        try {
                            i = Integer.parseInt(str);
                        } catch (Exception e) {
                            e.printStackTrace();
                            i = 0;
                        }
                        if (this.mSysProviderOpt.getRecordInteger(SysProviderOpt.SYS_SCREENORIGIN_KEY, 0) == 1) {
                            carBootLogoBitmap = CarFactoryUtils.rotateImage(carBootLogoBitmap, 180.0f);
                        }
                        if (EventApp.getOrientation() == 1) {
                            if (i % EventUtils.CARTYPE_RAV4 != 0) {
                                i2 = 90;
                            }
                            Log.i(TAG, "getBootLogoBitmap: rotation = " + i2);
                            bitmapRotateImage = CarFactoryUtils.rotateImage(carBootLogoBitmap, i2);
                        } else {
                            if (i % EventUtils.CARTYPE_RAV4 != 0) {
                                i2 = 270;
                            }
                            Log.i(TAG, "getBootLogoBitmap: rotation 111 = " + i2);
                            bitmapRotateImage = CarFactoryUtils.rotateImage(carBootLogoBitmap, i2);
                        }
                        carBootLogoBitmap = bitmapRotateImage;
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        carBootLogoBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return carBootLogoBitmap;
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
        }
    }
}
