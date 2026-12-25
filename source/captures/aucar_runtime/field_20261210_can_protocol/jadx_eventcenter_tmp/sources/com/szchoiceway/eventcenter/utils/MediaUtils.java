package com.szchoiceway.eventcenter.utils;

/* JADX INFO: loaded from: classes.dex */
public class MediaUtils {
    public static final String[] mVideoFileFormatList = {".mp4", ".3gp", ".wmv", ".ts", ".rmvb", ".mov", ".m4v", ".avi", ".m3u8", ".3gpp", ".3gpp2", ".mkv", ".flv", ".divx", ".f4v", ".rm", ".asf", ".ram", ".mpg", ".v8", ".swf", ".m2v", ".asx", ".ra", ".ndivx", ".xvid"};
    public static final String[] mMusicFileFormatList = {".mp3", ".wav", ".ape", ".flac", ".cue", ".acc", ".wma"};
    public static String mSuffixLst = ".apk.APK";

    public static boolean GetFiles(String str) {
        String lowerCase = str.trim().toLowerCase();
        int iLastIndexOf = lowerCase.lastIndexOf(".");
        if (iLastIndexOf <= 0) {
            return false;
        }
        String str2 = lowerCase.substring(iLastIndexOf, lowerCase.length()) + ".";
        if (str2.length() > 6) {
            return false;
        }
        try {
            return mSuffixLst.indexOf(str2) >= 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int match(String str) {
        for (String str2 : mMusicFileFormatList) {
            if (str2.equalsIgnoreCase(str)) {
                return 0;
            }
        }
        for (String str3 : mVideoFileFormatList) {
            if (str3.equalsIgnoreCase(str)) {
                return 1;
            }
        }
        return -1;
    }
}
