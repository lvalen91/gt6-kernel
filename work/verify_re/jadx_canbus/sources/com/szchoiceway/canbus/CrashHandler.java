package com.szchoiceway.canbus;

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
    private static final String TAG = "Can_CrashHandler";
    private static CrashHandler mInstance = new CrashHandler();
    private String SDCARD_ROOT = Environment.getExternalStorageDirectory().toString();
    private boolean bSystemProcess = false;
    private Context mContext;
    private Thread.UncaughtExceptionHandler mDefaultHandler;

    private void release() {
    }

    private CrashHandler() {
    }

    public static CrashHandler getInstance() {
        return mInstance;
    }

    public void enableSystemProcess(boolean enable) {
        this.bSystemProcess = enable;
        if (enable) {
            this.SDCARD_ROOT = "/data/media/0";
        } else {
            this.SDCARD_ROOT = Environment.getExternalStorageDirectory().toString();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable ex) {
        Log.i(TAG, ex.toString());
        savaInfoToLocal(this.mContext, ex);
        this.mDefaultHandler.uncaughtException(thread, ex);
    }

    public void setCrashHanler(Context context) {
        this.mContext = context;
        this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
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

    private String obtainExceptionInfo(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        throwable.printStackTrace(printWriter);
        printWriter.close();
        Log.i(TAG, stringWriter.toString());
        return stringWriter.toString();
    }

    private String savaInfoToLocal(Context context, Throwable ex) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : obtainSimpleInfo(context).entrySet()) {
            stringBuffer.append(entry.getKey()).append(" = ").append(entry.getValue()).append("\n");
        }
        stringBuffer.append(obtainExceptionInfo(ex));
        Log.i(TAG, "savaInfoToLocal sb: " + ((Object) stringBuffer));
        String str = null;
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(this.SDCARD_ROOT + File.separator + "zxwLog" + File.separator);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                str = file.toString() + File.separator + "CanbusCrashReport.log";
                Log.d(TAG, "fileName + " + str);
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
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (this.bSystemProcess) {
                try {
                    Runtime.getRuntime().exec("chmod 666 " + file.toString() + " \n");
                    Runtime.getRuntime().exec("chmod 666 " + str + " \n");
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return str;
    }

    private String paserTime(long milliseconds) {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(milliseconds));
    }
}
