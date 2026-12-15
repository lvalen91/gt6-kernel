package com.szchoiceway.eventcenter.AccEvent;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.appcompat.widget.ActivityChooserView;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static final int MODE_AUX = 1;
    public static final int MODE_BACKCAR = 99;
    public static final int MODE_CAR_AUX = 3;
    private static final String MODE_CHANGING_ACTION = "com.android.settings.location.MODE_CHANGING";
    public static final int MODE_DVR = 0;
    public static final int MODE_EXT_DVR = 2;
    public static final int MODE_EXT_USBDVR = 4;
    public static final int MODE_SHOW_CVBS = 5;
    public static final int MODE_TV = 6;
    private static final String NEW_MODE_KEY = "NEW_MODE";
    private static final String TAG = "CAM_Utils";
    private static boolean mFirstTimeInit = true;
    private static int mWifiState = 11;
    private static final String usb_otg_switch = "/sys/devices/platform/soc/4e00000.ssusb/mode";
    private static String[] mSysApkLst = {"com.szchoiceway.radio", "com.szchoiceway.btsuite", "com.szchoiceway.navigation", "com.szchoiceway.auxcamera", "com.android.atslcarconsole", "com.szchoiceway.hdmi", EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.PHONEAPP_MODE_PACKAGE_NAME, "com.android.gallery3d", "com.estrongs.android.pop", EventUtils.TPMS_MODE_PACKAGE_NAME, EventUtils.EXPLORER_MODE_PACKAGE_NAME, "com.android.browser", EventUtils.REQ_DVR_STATUS_ACTION, "com.example.administrator.eqsetapplication", "com.google.android.gsf", "com.android.vending", "com.google.android.syncadapters.calendar", "com.google.android.syncadapters.contacts", "com.google.android.finsky.instantapps.statussync.StatusSyncService", "com.android.providers.calendar", "com.google.android.gms", "com.zjinnova.zlink", "com.huawei.hicar", "com.ucarhu.carlink", "com.google.android.gm", EventUtils.CARPLAY_LETTER_MODE_PACKAGE_NAME, "com.ivicar.avm", "com.ecar.assistantnew", "com.szchoiceway.zxwcarplayer", "com.szchoiceway.zxw3d"};
    public static String[] mSysApkLstExt = {"com.szchoiceway.radio", "com.szchoiceway.btsuite", "com.szchoiceway.navigation", "com.szchoiceway.auxcamera", "com.android.atslcarconsole", "com.szchoiceway.hdmi", EventUtils.SET_MODE_PACKAGE_NAME, EventUtils.PHONEAPP_MODE_PACKAGE_NAME, "com.android.gallery3d", "com.estrongs.android.pop", EventUtils.TPMS_MODE_PACKAGE_NAME, EventUtils.EXPLORER_MODE_PACKAGE_NAME, "com.android.browser", EventUtils.REQ_DVR_STATUS_ACTION, "com.example.administrator.eqsetapplication", "com.google.android.gsf", "com.android.vending", "com.google.android.syncadapters.calendar", "com.google.android.syncadapters.contacts", "com.google.android.finsky.instantapps.statussync.StatusSyncService", "com.android.providers.calendar", "com.google.android.gms", "com.szchoiceway.musicplayer", "com.szchoiceway.videoplayer", "com.zjinnova.zlink", "com.google.android.gm", EventUtils.CARPLAY_LETTER_MODE_PACKAGE_NAME, "com.ivicar.avm", "com.ecar.assistantnew", "com.szchoiceway.zxwcarplayer", "com.szchoiceway.zxw3d"};
    public static boolean bAccStatus = true;

    public static void killProcess(Context context, String str) {
        Log.d(TAG, "Utils::killProcess. package:" + str);
        try {
            ((ActivityManager) context.getSystemService("activity")).forceStopPackage(str);
        } catch (Exception e) {
            DebugLog.e(TAG, "close " + str + " error");
            e.printStackTrace();
        }
    }

    public static void killapps(Context context, String[] strArr) {
        String packageName = context.getPackageName();
        Log.i(TAG, "killapps current = " + packageName);
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (!str.equals(packageName) && !str.equals("com.choiceway.logcapture") && !str.equals("com.fibocom.multicamera") && !str.equals("com.android.launcher3")) {
                    if (bAccStatus) {
                        return;
                    } else {
                        killProcess(context, str);
                    }
                }
            }
        }
        List<PackageInfo> allCustomApps = getAllCustomApps(context);
        if (allCustomApps == null || allCustomApps.size() == 0) {
            return;
        }
        for (PackageInfo packageInfo : allCustomApps) {
            if (!packageInfo.packageName.equals(packageName) && !packageInfo.packageName.equals("com.choiceway.logcapture") && !packageInfo.packageName.equals("com.fibocom.multicamera") && !packageInfo.packageName.equals("com.android.launcher3")) {
                if (bAccStatus) {
                    return;
                } else {
                    killProcess(context, packageInfo.packageName);
                }
            }
        }
    }

    public static void standby(Context context) {
        bAccStatus = false;
        killapps(context, mSysApkLst);
        accOff(context);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        SystemProperties.set("sys.release_lock.state", "1");
    }

    public static boolean isServiceWorked(Context context, String str) {
        Iterator it = ((ArrayList) ((ActivityManager) context.getSystemService("activity")).getRunningServices(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED)).iterator();
        while (it.hasNext()) {
            if (((ActivityManager.RunningServiceInfo) it.next()).service.getClassName().toString().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBtOn() {
        return BluetoothAdapter.getDefaultAdapter().isEnabled();
    }

    public static boolean enableBT(Context context, int i) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (i == 1) {
            Settings.Global.putInt(context.getContentResolver(), "bluetooth_on", 1);
            if (!defaultAdapter.isEnabled()) {
                return defaultAdapter.enable();
            }
        } else {
            Settings.Global.putInt(context.getContentResolver(), "bluetooth_on", 0);
            if (defaultAdapter.isEnabled()) {
                return defaultAdapter.disable();
            }
        }
        return true;
    }

    public static boolean openBT(Context context) {
        return enableBT(context, 1);
    }

    public static boolean closeBT(Context context) {
        return enableBT(context, -1);
    }

    public static void forceWifiClose(Context context) {
        ((WifiManager) context.getSystemService("wifi")).setWifiEnabled(false);
    }

    public static void setWifiMode(Context context, boolean z) {
        Log.i(TAG, "setWifiMode enabled: " + z);
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (!z) {
            wifiManager.setWifiEnabled(false);
            wifiManager.stopSoftAp();
        } else {
            wifiManager.setWifiEnabled(true);
        }
    }

    public static boolean isGpsOn(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0) == 3;
    }

    public static void accOn(Context context) {
        bAccStatus = true;
        openGps(context);
        Log.i(TAG, "openGps");
        enableAirplaneMode(context, false);
        Log.i(TAG, "accOn");
        setDataConnective(context, true);
        Log.i(TAG, "setDataConnective true");
        openBT(context);
        Log.i(TAG, "openBT");
        Log.i(TAG, "openWifi");
    }

    public static void accOff(Context context) {
        Log.i(TAG, "accOff");
        setWifiMode(context, false);
        Log.i(TAG, "closeWifi");
        setDataConnective(context, false);
        Log.i(TAG, "setDataConnective false");
        closeGps(context);
        Log.i(TAG, "closeGps");
        closeBT(context);
        Log.i(TAG, "closeBT");
        enableAirplaneMode(context, true);
        Log.i(TAG, "enableAirplaneMode true");
    }

    public static void openAdb(boolean z) throws Throwable {
        String str = z ? "peripheral" : "host";
        File file = new File(usb_otg_switch);
        if (file.exists()) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            try {
                                fileOutputStream2.write(str.getBytes());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            fileOutputStream2.close();
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            if (fileOutputStream == null) {
                            } else {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public static void closeGps(Context context) {
        Intent intent = new Intent(MODE_CHANGING_ACTION);
        intent.putExtra(NEW_MODE_KEY, 0);
        context.sendBroadcastAsUser(intent, UserHandle.ALL, "android.permission.WRITE_SECURE_SETTINGS");
        Settings.Secure.putInt(context.getContentResolver(), "location_mode", 0);
    }

    public static void openGps(Context context) {
        Intent intent = new Intent(MODE_CHANGING_ACTION);
        intent.putExtra(NEW_MODE_KEY, 3);
        context.sendBroadcastAsUser(intent, UserHandle.ALL, "android.permission.WRITE_SECURE_SETTINGS");
        Settings.Secure.putInt(context.getContentResolver(), "location_mode", 3);
    }

    private static void gotoSleep(Context context) {
        ((PowerManager) context.getSystemService("power")).goToSleep(SystemClock.uptimeMillis());
    }

    private static List<PackageInfo> getAllCustomApps(Context context) {
        ArrayList arrayList = new ArrayList();
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        for (int i = 0; i < installedPackages.size(); i++) {
            PackageInfo packageInfo = installedPackages.get(i);
            int i2 = packageInfo.applicationInfo.flags;
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if ((i2 & 1) <= 0 && !packageInfo.packageName.startsWith("com.szchoiceway")) {
                arrayList.add(packageInfo);
            }
        }
        return arrayList;
    }

    public static void enableAirplaneMode(Context context, boolean z) {
        Settings.Global.putInt(context.getContentResolver(), "airplane_mode_on", z ? 1 : 0);
    }

    public static void setDataConnective(Context context, boolean z) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (z) {
            telephonyManager.enableDataConnectivity();
        } else {
            telephonyManager.disableDataConnectivity();
        }
        ((ConnectivityManager) context.getSystemService("connectivity")).setAirplaneMode(!z);
    }

    public static String getSimSerialNumber(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
    }

    public static boolean getMobileDataState(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getDataEnabled", new Class[0]);
            if (declaredMethod != null) {
                return ((Boolean) declaredMethod.invoke(telephonyManager, new Object[0])).booleanValue();
            }
        } catch (Exception e) {
            Log.e(TAG, "wrong " + e.getMessage());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0047 -> B:30:0x005c). Please report as a decompilation issue!!! */
    public static boolean getUSBModeHost() throws Throwable {
        File file = new File(usb_otg_switch);
        byte[] bArr = new byte[100];
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        ?? r2 = 0;
        FileInputStream fileInputStream = null;
        r2 = 0;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        String str = new String(bArr, 0, fileInputStream2.read(bArr));
                        Log.d(TAG, "getUSBModeHost " + str);
                        z = !"peripheral\n".equals(str);
                        fileInputStream2.close();
                        r2 = str;
                    } catch (IOException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        e.printStackTrace();
                        r2 = fileInputStream;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            r2 = fileInputStream;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = fileInputStream2;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            r2 = r2;
        }
        return z;
    }

    public static void setWifiApEnable(Context context, boolean z) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (z) {
            connectivityManager.startTethering(0, false, new ConnectivityManager.OnStartTetheringCallback() { // from class: com.szchoiceway.eventcenter.AccEvent.Utils.1
                public void onTetheringFailed() {
                    super.onTetheringFailed();
                }
            }, new Handler(Looper.getMainLooper()));
        } else if (wifiManager.getWifiApState() == 13) {
            connectivityManager.stopTethering(0);
        }
    }

    public static void setSysAccState(Context context, int i) {
        Log.i(TAG, "setSysAccState context: " + context + ", toState = " + i);
        if (context == null) {
            return;
        }
        Settings.System.putInt(context.getContentResolver(), "com.szchoiceway.sys.acc.state", i);
        context.getContentResolver().notifyChange(Settings.System.getUriFor("com.szchoiceway.sys.acc.state"), null);
    }

    public static void onOpenWifiAdb(Context context) {
        SystemProperties.set("service.adb.tcp.port", "5555");
        SystemProperties.set("ctl.stop", "adbd");
        SystemProperties.set("ctl.start", "adbd");
    }

    public static String getLocalIpAddress(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (!wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(true);
        }
        return intToIp(wifiManager.getConnectionInfo().getIpAddress());
    }

    private static String intToIp(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static void openRemoteWIFIAdb(Context context) {
        onOpenWifiAdb(context);
        try {
            SystemProperties.set("ctl.start", "remote_adb");
            SystemClock.sleep(500L);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int i = SystemProperties.getInt("sys.remote_adb.port", 0);
        Log.i(TAG, "openRemoteWIFIAdb portNumber: " + i);
        String str = "adb connect zxwgps.vip:" + i;
        Log.i(TAG, "openRemoteWIFIAdb str: " + str);
        EventUtils.showTipString(context, str, EventUtils.CARTYPE_Sail3);
    }
}
