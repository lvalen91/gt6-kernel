package com.szchoiceway.eventcenter;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static final int REPORT_FILE_MAX_LEN = 52428800;
    private static final String TAG = "CAM_CrashHandler";
    private static CrashHandler mInstance = new CrashHandler();
    private String SDCARD_ROOT = Environment.getExternalStorageDirectory().toString();
    private boolean bSystemProcess = false;
    private Context mContext;
    private Thread.UncaughtExceptionHandler mDefaultHandler;

    private CrashHandler() {
    }

    public static CrashHandler getInstance() {
        return mInstance;
    }

    private String obtainExceptionInfo(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.close();
        DebugLog.e(TAG, stringWriter.toString());
        return stringWriter.toString();
    }

    private HashMap<String, String> obtainSimpleInfo(Context context) {
        PackageInfo packageInfo;
        HashMap<String, String> map = new HashMap<>();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        map.put("TIMER", paserTime(System.currentTimeMillis()));
        map.put("PackageName", context.getPackageName());
        map.put("versionName", packageInfo.versionName);
        map.put("versionCode", "" + packageInfo.versionCode);
        map.put("MODEL", "" + Build.MODEL);
        map.put("SDK_INT", "" + Build.VERSION.SDK_INT);
        map.put("PRODUCT", "" + Build.PRODUCT);
        return map;
    }

    private String paserTime(long j) {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(j));
    }

    private void release() {
    }

    private String savaInfoToLocal(Context context, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : obtainSimpleInfo(context).entrySet()) {
            stringBuffer.append(entry.getKey()).append(" = ").append(entry.getValue()).append("\n");
        }
        stringBuffer.append(obtainExceptionInfo(th));
        Log.i(TAG, "savaInfoToLocal sb: " + ((Object) stringBuffer));
        String str = null;
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(this.SDCARD_ROOT + File.separator + "zxwLog" + File.separator);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                str = file.toString() + File.separator + "zxwCrashReport.log";
                boolean z = true;
                File file2 = new File(str);
                if (file2.exists() && this.bSystemProcess) {
                    try {
                        Runtime.getRuntime().exec("chmod 666 " + file.toString() + " \n");
                        Runtime.getRuntime().exec("chmod 666 " + str + " \n");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (file2.exists() && file2.length() > 52428800) {
                    z = false;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(str, z);
                fileOutputStream.write(stringBuffer.toString().getBytes());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused) {
            }
            if (this.bSystemProcess) {
                try {
                    Runtime.getRuntime().exec("chmod 666 " + file.toString() + " \n");
                    Runtime.getRuntime().exec("chmod 666 " + str + " \n");
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return str;
    }

    public void enableSystemProcess(boolean z) {
        this.bSystemProcess = z;
        if (z) {
            this.SDCARD_ROOT = "/data/media/0";
        } else {
            this.SDCARD_ROOT = Environment.getExternalStorageDirectory().toString();
        }
    }

    public void setCrashHanler(Context context) {
        this.mContext = context;
        this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        DebugLog.e(TAG, "uncaughtException occur");
        DebugLog.e(TAG, th.toString());
        savaInfoToLocal(this.mContext, th);
        this.mDefaultHandler.uncaughtException(thread, th);
    }
}
