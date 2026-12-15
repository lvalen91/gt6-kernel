package com.szchoiceway.eventcenter.model;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class SysBaseBandModel {
    private static String TAG = "SysBaseBandModel";

    /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
    public static String getModelName(boolean z) {
        String str;
        String str2;
        String str3;
        try {
            Log.i(TAG, "getModelName: android.os.Build.DISPLAY = " + Build.DISPLAY);
            String str4 = Build.MODEL;
            String strReplace = Build.DISPLAY;
            String basebandVer = getBasebandVer();
            Log.i(TAG, "baseband_ver = " + basebandVer);
            String[] strArrSplit = basebandVer.split(",");
            if (strArrSplit != null && strArrSplit.length > 0) {
                basebandVer = strArrSplit[0];
                Log.i(TAG, "getModelName baseNewline: " + basebandVer);
            }
            String[] strArrSplit2 = basebandVer.split("\n");
            if (strArrSplit2 != null && strArrSplit2.length > 1) {
                basebandVer = strArrSplit2[1];
                Log.i(TAG, "getModelName strNewline: " + basebandVer);
            }
            if ((!"".equals(basebandVer) && "GT6".equals(str4)) || "GT6-CAR".equals(str4)) {
                if ("".equals(basebandVer)) {
                    str2 = "";
                } else {
                    String[] strArrSplit3 = basebandVer.split("\\.");
                    for (String str5 : strArrSplit3) {
                        Log.i(TAG, "getModelName str: " + str5);
                    }
                    if (strArrSplit3.length > 1) {
                        str2 = strArrSplit3[1];
                    } else {
                        str2 = "";
                    }
                }
                if (str2.length() > 0) {
                    String strSubstring = str2.substring(str2.length() - 1);
                    if ("3".equals(strSubstring) || basebandVer.contains("SS.V0.02")) {
                        str3 = "NA";
                    } else if ("2".equals(strSubstring)) {
                        str3 = "JP";
                    } else if ("4".equals(strSubstring)) {
                        str3 = "LA";
                    } else if ("5".equals(strSubstring)) {
                        str3 = "AE";
                    } else if ("6".equals(strSubstring)) {
                        str3 = "AU";
                    } else if ("7".equals(strSubstring)) {
                        str3 = "EU";
                    } else if ("8".equals(strSubstring)) {
                        str3 = "AB";
                    } else {
                        str3 = "9".equals(strSubstring) ? "W" : "EAU";
                    }
                    str = str3 + "-QCOM 6125(665)";
                    strReplace = strReplace.replace(strReplace.split("-")[1], str);
                } else {
                    str = strReplace.split("-")[1];
                }
            } else {
                str = strReplace.split("-")[1];
            }
            String[] strArrSplit4 = strReplace.split("-", 0);
            if (strArrSplit4 != null && strArrSplit4.length > 1) {
                str = strArrSplit4[0] + "-" + str;
            }
            Log.i(TAG, "value = " + str);
            Log.i(TAG, "bootVer = " + strReplace);
            return z ? str : strReplace;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean getUcloudLink() {
        String str;
        if (Build.VERSION.SDK_INT > 33) {
            return true;
        }
        String basebandVer = getBasebandVer();
        Log.i(TAG, "baseband_ver = " + basebandVer);
        String[] strArrSplit = basebandVer.split(",");
        if (strArrSplit != null && strArrSplit.length > 0) {
            basebandVer = strArrSplit[0];
            Log.i(TAG, "getUcloudLink baseband_ver: " + basebandVer);
        }
        String[] strArrSplit2 = basebandVer.split("\n");
        String str2 = "";
        if (strArrSplit2 == null || strArrSplit2.length <= 1) {
            str = "";
        } else {
            str2 = strArrSplit2[0];
            str = strArrSplit2[1];
            Log.i(TAG, "getUcloudLink strBaseband0: " + str2 + ", strBaseband1: " + str);
        }
        boolean z = "19000.1021.00.01.01.02".equals(str2) && "SS.V3.03".equals(str);
        boolean z2 = "19000.1021.00.01.01.01".equals(str2) && ("SS.V1.08".equals(str) || "SS.V1.05".equals(str));
        Log.i(TAG, "getUcloudLink mNAModel: " + z + ", mEAUModel: " + z2);
        return z || z2;
    }

    public static String getBasebandVer() {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "gsm.version.baseband", "");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
