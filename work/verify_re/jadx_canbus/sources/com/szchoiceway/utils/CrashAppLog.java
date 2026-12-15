package com.szchoiceway.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import android.widget.Toast;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class CrashAppLog implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "CrashAppLog.class";
    private Context mContext;
    private Thread.UncaughtExceptionHandler mUncaughtExceptionHandler;
    private int LIMIT_LOG_COUNT = 5;
    private SimpleDateFormat formate = null;
    private LinkedHashMap<String, String> crashAppLog = new LinkedHashMap<>();
    private String CAHCE_CRASH_LOG = "/data/media/0/";
    private Comparator<File> comparator = new Comparator<File>() { // from class: com.szchoiceway.utils.CrashAppLog.2
        @Override // java.util.Comparator
        public int compare(File l, File r) {
            if (l.lastModified() > r.lastModified()) {
                return 1;
            }
            return l.lastModified() < r.lastModified() ? -1 : 0;
        }
    };

    public abstract void initParams(CrashAppLog crashAppLog);

    public abstract void sendCrashLogToServer(File folder, File file);

    public void init(Context context) {
        Log.i("llc", "CAHCE_CRASH_LOG" + this.CAHCE_CRASH_LOG);
        try {
            if (context == null) {
                throw new NullPointerException("Application 的Context不能为空");
            }
            this.mContext = context;
            this.mUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            initParams(this);
            Thread.setDefaultUncaughtExceptionHandler(this);
        } catch (Exception e) {
            Log.e(TAG, "init - " + e.getMessage());
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            if (!hanlderException(throwable) && (uncaughtExceptionHandler = this.mUncaughtExceptionHandler) != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(1);
            }
        } catch (Exception e) {
            Log.e(TAG, "uncaughtException - " + e.getMessage());
        }
    }

    private boolean hanlderException(Throwable throwable) {
        Log.i(TAG, "hanlderException: ");
        if (throwable == null) {
            return false;
        }
        try {
            new Thread(new Runnable() { // from class: com.szchoiceway.utils.CrashAppLog.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    Toast.makeText(CrashAppLog.this.mContext, "程序崩溃", 0).show();
                    Looper.loop();
                }
            }).start();
            collectCrashLogInfo(this.mContext);
            writerCrashLogToFile(throwable);
            limitAppLogCount(this.LIMIT_LOG_COUNT);
        } catch (Exception e) {
            Log.e(TAG, "hanlderException - " + e.getMessage());
        }
        return false;
    }

    private void limitAppLogCount(int limitLogCount) {
        File[] fileArrListFiles;
        try {
            File file = new File(this.CAHCE_CRASH_LOG);
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles(new CrashLogFliter())) == null || fileArrListFiles.length <= 0) {
                return;
            }
            Arrays.sort(fileArrListFiles, this.comparator);
            if (fileArrListFiles.length > this.LIMIT_LOG_COUNT) {
                for (int i = 0; i < fileArrListFiles.length - this.LIMIT_LOG_COUNT; i++) {
                    fileArrListFiles[i].delete();
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "limitAppLogCount - " + e.getMessage());
        }
    }

    public class CrashLogFliter implements FileFilter {
        public CrashLogFliter() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".log");
        }
    }

    private void writerCrashLogToFile(Throwable ex) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            LinkedHashMap<String, String> linkedHashMap = this.crashAppLog;
            if (linkedHashMap != null && linkedHashMap.size() > 0) {
                for (Map.Entry<String, String> entry : this.crashAppLog.entrySet()) {
                    stringBuffer.append(entry.getKey() + ":" + entry.getValue() + "\n");
                }
            }
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            ex.printStackTrace(printWriter);
            for (Throwable cause = ex.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.flush();
            printWriter.close();
            String string = stringWriter.toString();
            stringBuffer.append("Exception:+\n");
            stringBuffer.append(string);
            Log.i(TAG, "writerCrashLogToFile: " + stringBuffer.toString());
            writerToFile(stringBuffer.toString());
        } catch (Exception e) {
            Log.e(TAG, "writerCrashLogToFile - " + e.getMessage());
        }
    }

    private void writerToFile(String s) {
        try {
            String str = "" + System.currentTimeMillis();
            if (this.formate == null) {
                this.formate = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
            }
            String str2 = "crash-" + this.formate.format(new Date()) + "-" + str + ".log";
            File file = new File(this.CAHCE_CRASH_LOG);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file.getAbsolutePath() + File.separator + str2);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2));
            bufferedWriter.write(s);
            bufferedWriter.flush();
            bufferedWriter.close();
            try {
                Runtime.getRuntime().exec("chmod 777 " + file.getAbsolutePath() + File.separator);
                Runtime.getRuntime().exec("chmod 777 " + file.getAbsolutePath() + File.separator + str2);
            } catch (IOException e) {
                e.printStackTrace();
            }
            sendCrashLogToServer(file, file2);
        } catch (Exception e2) {
            Log.e(TAG, "writerToFile - " + e2.getMessage());
        }
    }

    private void collectCrashLogInfo(Context mContext) {
        PackageInfo packageInfo;
        if (mContext == null) {
            return;
        }
        try {
            PackageManager packageManager = mContext.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(mContext.getPackageName(), 1)) != null) {
                String str = packageInfo.versionName;
                String str2 = "" + packageInfo.versionCode;
                String str3 = packageInfo.packageName;
                this.crashAppLog.put("versionName", str);
                this.crashAppLog.put("versionCode", str2);
                this.crashAppLog.put("packName", str3);
            }
            this.crashAppLog.put("手机型号:", Build.MODEL);
            this.crashAppLog.put("系统版本", "" + Build.VERSION.SDK);
            this.crashAppLog.put("Android版本", Build.VERSION.RELEASE);
            Field[] fields = Build.class.getFields();
            if (fields == null || fields.length <= 0) {
                return;
            }
            for (Field field : fields) {
                if (field != null) {
                    field.setAccessible(true);
                    this.crashAppLog.put(field.getName(), field.get(null).toString());
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "collectDeviceInfo - " + e.getMessage());
        }
    }

    public int getLIMIT_LOG_COUNT() {
        return this.LIMIT_LOG_COUNT;
    }

    public void setLIMIT_LOG_COUNT(int LIMIT_LOG_COUNT) {
        this.LIMIT_LOG_COUNT = LIMIT_LOG_COUNT;
    }

    public String getCAHCE_CRASH_LOG() {
        return this.CAHCE_CRASH_LOG;
    }

    public void setCAHCE_CRASH_LOG(String CAHCE_CRASH_LOG) {
        this.CAHCE_CRASH_LOG = CAHCE_CRASH_LOG;
    }
}
