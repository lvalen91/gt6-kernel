package com.szchoiceway.utils;

import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class MyLog {
    public static Boolean MYLOG_SWITCH = true;
    private static Boolean MYLOG_WRITE_TO_FILE = false;
    private static char MYLOG_TYPE = 'v';
    private static String MYLOG_PATH_SDCARD_DIR1 = "/sdcard/MSShow";
    private static String MYLOG_PATH_SDCARD_DIR2 = "/Log";
    private static String MYLOG_PATH_SDCARD_DIR = MYLOG_PATH_SDCARD_DIR1 + MYLOG_PATH_SDCARD_DIR2;
    private static String MYLOGFILEName = "Log.txt";
    private static SimpleDateFormat myLogSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static boolean isDebug = true;
    private static String TAG = "卓兴威-----------";

    public static void e(String msg) {
        if (isDebug) {
            Log.e(TAG, msg);
        }
    }

    public static void w(String msg) {
        if (isDebug) {
            Log.w(TAG, msg);
        }
    }

    public static void d(String msg) {
        if (isDebug) {
            Log.d(TAG, msg);
        }
    }

    public static void i(String msg) {
        if (isDebug) {
            Log.i(TAG, msg);
        }
    }

    public static void w(String tag, Object msg) {
        log(tag, msg.toString(), 'w');
    }

    public static void e(String tag, Object msg) {
        log(tag, msg.toString(), 'e');
    }

    public static void d(String tag, Object msg) {
        log(tag, msg.toString(), 'd');
    }

    public static void i(String tag, Object msg) {
        log(tag, msg.toString(), 'i');
    }

    public static void v(String tag, Object msg) {
        log(tag, msg.toString(), 'v');
    }

    public static void w(String tag, String text) {
        log(tag, text, 'w');
    }

    public static void e(String tag, String text) {
        log(tag, text, 'e');
    }

    public static void d(String tag, String text) {
        log(tag, text, 'd');
    }

    public static void i(String tag, String text) {
        log(tag, text, 'i');
    }

    public static void v(String tag, String text) {
        log(tag, text, 'v');
    }

    private static void log(String tag, String msg, char level) {
        char c;
        char c2;
        char c3;
        char c4;
        String str = "\r\n" + msg;
        if (MYLOG_SWITCH.booleanValue()) {
            if ('e' == level && ('e' == (c4 = MYLOG_TYPE) || 'v' == c4)) {
                Log.e(tag, str);
            } else if ('w' == level && ('w' == (c3 = MYLOG_TYPE) || 'v' == c3)) {
                Log.w(tag, str);
            } else if ('d' == level && ('d' == (c2 = MYLOG_TYPE) || 'v' == c2)) {
                Log.d(tag, str);
            } else if ('i' == level && ('d' == (c = MYLOG_TYPE) || 'v' == c)) {
                Log.i(tag, str);
            } else {
                Log.v(tag, str);
            }
            if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                writeLogtoFile(String.valueOf(level), tag, str);
            }
        }
    }

    private static void writeLogtoFile(String mylogtype, String tag, String text) {
        isExist(MYLOG_PATH_SDCARD_DIR1);
        isExist(MYLOG_PATH_SDCARD_DIR);
        String str = myLogSdf.format(new Date()) + "    " + mylogtype + "    " + tag + "    " + text;
        try {
            FileWriter fileWriter = new FileWriter(new File(MYLOG_PATH_SDCARD_DIR, MYLOGFILEName), true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(str);
            bufferedWriter.newLine();
            bufferedWriter.close();
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void delFile() {
        File file = new File(MYLOG_PATH_SDCARD_DIR, MYLOGFILEName);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void isExist(String path) {
        File file = new File(path);
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }
}
