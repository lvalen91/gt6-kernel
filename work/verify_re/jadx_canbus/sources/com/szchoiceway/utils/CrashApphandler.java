package com.szchoiceway.utils;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CrashApphandler extends CrashAppLog {
    public static CrashApphandler mCrashApphandler;

    private CrashApphandler() {
    }

    public static CrashApphandler getInstance() {
        if (mCrashApphandler == null) {
            mCrashApphandler = new CrashApphandler();
        }
        Log.i("mCrashApphandler", "getInstance: mCrashApphandler");
        return mCrashApphandler;
    }

    @Override // com.szchoiceway.utils.CrashAppLog
    public void initParams(CrashAppLog crashAppLog) {
        if (crashAppLog != null) {
            crashAppLog.setCAHCE_CRASH_LOG("/data/media/0/crashLog");
            Log.i("mCrashApphandler", "initParams: /data/media/0/crashLog");
            crashAppLog.setLIMIT_LOG_COUNT(5);
        }
    }

    @Override // com.szchoiceway.utils.CrashAppLog
    public void sendCrashLogToServer(File folder, File file) {
        Log.e("*********", "文件夹:" + folder.getAbsolutePath() + " - " + file.getAbsolutePath() + "");
    }
}
