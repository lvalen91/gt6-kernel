package com.szchoiceway.eventcenter.manager;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.CopyUtils;
import com.szchoiceway.eventcenter.utils.MediaUtils;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.eventcenter.utils.SystemUtils;
import com.szchoiceway.eventcenter.utils.ThreadUtil;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class ZxwAutoUpdateManage {
    private static final String TAG = "ZxwAutoUpdateManage";
    private static ZxwAutoUpdateManage instance;
    private File[] mApkListFiles;
    private EventService mContext;
    private File[] mListFiles;
    private TextView mTextView;
    private AlertDialog mTipsDialog;
    private String mPath = "";
    private String mAutoUpdatePath = "";
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();
    private boolean isDialogShow = false;
    private String mCurParam = "";
    private boolean mSysUpdateFile = false;
    private String apkDir_Cn = "/apk_cn";
    private String apkDir_En = "/apk_en";
    private String pathDir_Cn = "/mnt/privdata1/apk_cn";
    private String pathDir_En = "/mnt/privdata1/apk_en";
    private final Runnable mRunnableStartUpdate = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            this.f$0.onCheckUsbPathFile();
        }
    };
    private final Runnable mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onRefreshShow();
        }
    };
    private final Runnable mRunnableMcuUpdate = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onStartMcuUpdate();
        }
    };
    private final Runnable mRunnableMediaUpdateComplete = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onMediaUpdateComplete();
        }
    };
    private final Runnable mRunnableInstallComplete = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onInstallComplete();
        }
    };
    private final Runnable mRunnableApkCopyComplete = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onApkCopyComplete();
        }
    };

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.szchoiceway.eventcenter.system_update_completed")) {
                Log.i(ZxwAutoUpdateManage.TAG, "onReceive system_update_completed");
                ThreadUtil.get().removeCallbacks(ZxwAutoUpdateManage.this.mRunnableMcuUpdate);
                ThreadUtil.runInUiThread(ZxwAutoUpdateManage.this.mRunnableMcuUpdate, 1500L);
            }
        }
    }

    public ZxwAutoUpdateManage(EventService eventService) {
        Log.i(TAG, "ZxwAutoUpdateManage context: " + eventService);
        this.mContext = eventService;
    }

    public static ZxwAutoUpdateManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (ZxwAutoUpdateManage.class) {
                if (instance == null) {
                    instance = new ZxwAutoUpdateManage(eventService);
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onApkCopyComplete() {
        Log.i(TAG, "onApkCopyComplete: ");
        setImportCompleteText();
        hideDialog();
        onMcuUpdate(this.mAutoUpdatePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInstallComplete() {
        Log.i(TAG, "onInstallComplete: ");
        setImportCompleteText();
        onAPKCopyUpdate(this.mAutoUpdatePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaUpdateComplete() {
        Log.i(TAG, "onMediaUpdateComplete: ");
        setImportCompleteText();
        onInstallAppUpdate(this.mAutoUpdatePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshShow() {
        Log.i(TAG, "mRunnable mCurParam: " + this.mCurParam);
        this.mTextView.setText(this.mCurParam);
    }

    private void onStartCopyMediaFile() {
        String path = Environment.getExternalStorageDirectory().getPath();
        Log.i(TAG, "onStartCopyMediaFile: path = " + path);
        final File file = new File(path + "/Music");
        if (!file.exists()) {
            file.mkdirs();
        }
        final File file2 = new File(path + "/Movies");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File[] fileArr = this.mListFiles;
        if (fileArr == null) {
            ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
            return;
        }
        final int length = fileArr.length;
        final AtomicInteger atomicInteger = new AtomicInteger();
        EventService eventService = this.mContext;
        Toast.makeText(eventService, eventService.getString(R.string.lbl_Start_Import), 1).show();
        setImportStartText("MediaFile");
        for (final File file3 : this.mListFiles) {
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m12x3d781653(file3, file, file2, atomicInteger, length);
                }
            });
        }
    }

    private void setImportCompleteText() {
        this.mCurParam = this.mContext.getString(R.string.lbl_Import_complete);
        ThreadUtil.runInUiThread(this.mRunnable, 0L);
    }

    private void setImportStartText(String str) {
        this.mCurParam = this.mContext.getString(R.string.lbl_Start_Import) + str;
        ThreadUtil.runInUiThread(this.mRunnable, 0L);
    }

    public String getPath() {
        return this.mPath;
    }

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mTipsDialog.dismiss();
            this.isDialogShow = false;
        }
    }

    /* JADX INFO: renamed from: lambda$onStartCopyMediaFile$0$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m12x3d781653(File file, File file2, File file3, AtomicInteger atomicInteger, int i) throws Throwable {
        String name = file.getName();
        Log.i(TAG, "onStartCopyMediaFile: name = " + name);
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1 && !file.isDirectory()) {
            int iMatch = MediaUtils.match(name.substring(iLastIndexOf));
            Log.i(TAG, "onStartCopyMediaFile: type = " + iMatch);
            if (iMatch == 0) {
                CopyUtils.copyFile(file, file2 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
            } else if (iMatch == 1) {
                CopyUtils.copyFile(file, file3 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
            }
        }
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() == i) {
            ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
        }
    }

    /* JADX INFO: renamed from: lambda$runApkCopyAndInstallUpgradeThread$3$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m13x14723c50(String str, String str2, File file) throws Throwable {
        CopyUtils.copyAPKFolder(str, str2);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int i = 0;
            while (i < fileArrListFiles.length) {
                String str3 = "pm install -r " + fileArrListFiles[i].getAbsolutePath();
                Log.i(TAG, "" + str3);
                String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i].getAbsolutePath());
                if (apkInfo == null) {
                    apkInfo = fileArrListFiles[i].getName();
                }
                i++;
                setImportStartText("  " + apkInfo + "...(" + i + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                SystemUtils.runCmd2(str3);
                while (!SystemUtils.getCmdResult()) {
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
    }

    /* JADX INFO: renamed from: lambda$runApkInstallUpgradeThread$1$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m14x3ac83ca8(File file, AtomicInteger atomicInteger, int i) throws Throwable {
        int i2 = 0;
        int i3 = 0;
        for (File file2 : this.mApkListFiles) {
            String name = file2.getName();
            Log.i(TAG, "runApkInstallUpgradeThread: name = " + name);
            if (!file2.isDirectory() && MediaUtils.GetFiles(name)) {
                i3++;
                CopyUtils.copyFile(file2, file + InternalZipConstants.ZIP_FILE_SEPARATOR + "zxw_apk_" + i3 + ".apk");
            }
            atomicInteger.getAndIncrement();
            if (atomicInteger.get() == i) {
                Log.i(TAG, "runApkInstallUpgradeThread Copy End: ");
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            while (i2 < fileArrListFiles.length) {
                String str = "pm install -r " + fileArrListFiles[i2].getAbsolutePath();
                Log.i(TAG, "" + str);
                String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i2].getAbsolutePath());
                if (apkInfo == null) {
                    apkInfo = fileArrListFiles[i2].getName();
                }
                i2++;
                setImportStartText("  " + apkInfo + "...(" + i2 + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                SystemUtils.runCmd2(str);
                while (!SystemUtils.getCmdResult()) {
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        CopyUtils.deleteDirectory("/data/local/apk");
        ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
    }

    /* JADX INFO: renamed from: lambda$runApkInstallUpgradeThread$2$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m15x605c45a9(String str, String str2, File file) throws Throwable {
        CopyUtils.copyAPKFolder(str, str2);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int i = 0;
            while (i < fileArrListFiles.length) {
                String str3 = "pm install -r " + fileArrListFiles[i].getAbsolutePath();
                Log.i(TAG, "" + str3);
                String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i].getAbsolutePath());
                if (apkInfo == null) {
                    apkInfo = fileArrListFiles[i].getName();
                }
                i++;
                setImportStartText("  " + apkInfo + "...(" + i + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                SystemUtils.runCmd2(str3);
                while (!SystemUtils.getCmdResult()) {
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        CopyUtils.deleteDirectory(str2);
        ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
    }

    public void onAPKCopyUpdate(String str) {
        File file = new File(str + this.apkDir_Cn);
        Log.i(TAG, "onAPKCopyUpdate mfolder.exists(): " + file.exists());
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            this.mApkListFiles = fileArrListFiles;
            int length = fileArrListFiles.length;
            Log.i(TAG, "onAPKCopyUpdate: fileSize = " + length);
            if (length > 0) {
                runApkCopyAndInstallUpgradeThread(file.getPath(), this.pathDir_Cn);
                return;
            } else {
                ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
                return;
            }
        }
        File file2 = new File(str + this.apkDir_En);
        Log.i(TAG, "onAPKCopyUpdate mfolder.exists(): " + file2.exists());
        if (!file2.exists()) {
            ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
            return;
        }
        File[] fileArrListFiles2 = file2.listFiles();
        this.mApkListFiles = fileArrListFiles2;
        int length2 = fileArrListFiles2.length;
        Log.i(TAG, "onAPKCopyUpdate: fileSize = " + length2);
        if (length2 > 0) {
            runApkCopyAndInstallUpgradeThread(file2.getPath(), this.pathDir_En);
        } else {
            ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
        }
    }

    public void onCheckUsbPathFile() throws Throwable {
        onCheckUsbPathFile(this.mPath);
    }

    public void onCheckUsbPathFile(String str) throws Throwable {
        this.mAutoUpdatePath = str + "/ZxwAutoUpdate";
        File file = new File(this.mAutoUpdatePath);
        Log.i(TAG, "onCheckUsbPathFile fileFolder.exists(): " + file.exists());
        if (file.exists() && file.isDirectory()) {
            Log.i(TAG, "onCheckUsbPathFile mAutoUpdatePath: " + this.mAutoUpdatePath);
            onSysUpdate(str);
            onSetZxwfactoryConfig(this.mAutoUpdatePath);
            onSetScreenConfig(this.mAutoUpdatePath);
            onSetCustomerConfig(this.mAutoUpdatePath);
            onMediaUpdate(this.mAutoUpdatePath);
        }
    }

    public void onDestroy() {
        ThreadUtil.get().removeCallbacks(this.mRunnable);
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        ThreadUtil.get().removeCallbacks(this.mRunnableMediaUpdateComplete);
        ThreadUtil.get().removeCallbacks(this.mRunnableInstallComplete);
        ThreadUtil.get().removeCallbacks(this.mRunnableApkCopyComplete);
        unregisterReceiver();
    }

    public void onInstallAppUpdate(String str) {
        File file = new File(str + "/apk");
        Log.i(TAG, "onInstallAppUpdate mfolder.exists(): " + file.exists());
        if (!file.exists()) {
            ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        this.mApkListFiles = fileArrListFiles;
        int length = fileArrListFiles.length;
        Log.i(TAG, "onInstallAppUpdate: fileSize = " + length);
        if (length > 0) {
            runApkInstallUpgradeThread(file.getPath(), "/data/local/apk");
        } else {
            ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
        }
    }

    public void onMcuUpdate(String str) {
        if (this.mSysUpdateFile) {
            return;
        }
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        ThreadUtil.runInUiThread(this.mRunnableMcuUpdate, 1500L);
    }

    public void onMediaUpdate(String str) {
        File file = new File(str + "/ZXW_Media");
        Log.i(TAG, "onMediaUpdate mfolder.exists(): " + file.exists());
        if (!file.exists()) {
            ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        this.mListFiles = fileArrListFiles;
        int length = fileArrListFiles.length;
        Log.i(TAG, "onMediaUpdate: fileSize = " + length);
        if (length > 0) {
            onStartCopyMediaFile();
        } else {
            ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
        }
    }

    public void onSetCustomerConfig(String str) throws Throwable {
        setImportStartText("CustomerConfig");
        this.mContext.setCustomerConfig(str, true, true);
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onSetScreenConfig(String str) throws Throwable {
        setImportStartText("ScreenConfig");
        this.mContext.setScreenConfig(str, true, true);
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onSetZxwfactoryConfig(String str) throws Throwable {
        File file = new File(str + "/zxwfactory.zip");
        Log.i(TAG, "onSetZxwfactoryConfig mfile.exists(): " + file.exists());
        if (file.exists()) {
            setImportStartText("FactoryConfig");
        } else {
            setImportStartText("Logo");
        }
        this.mContext.onSetZxwfactoryConfig(str, true);
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onStartMcuUpdate() {
        Log.i(TAG, "mRunnableMcuUpdate mCurParam: " + this.mCurParam);
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        EventService eventService = this.mContext;
        if (SystemUtils.checkMcuUpgradeFilePath(eventService, eventService.getSysProviderOpt()) == null) {
            this.mContext.rebootService();
            return;
        }
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName("com.lfg.szchoiceway.canupgrade", "com.lfg.szchoiceway.canupgrade.MainActivity"));
        intent.putExtra("extra_force_mcu_upgrade", true);
        intent.setFlags(270532608);
        this.mContext.startActivity(intent);
    }

    public void onSysUpdate(String str) {
        File file = new File(str + "/update13.zip");
        Log.i(TAG, "onSysUpdate mfile.exists(): " + file.exists());
        if (file.exists()) {
            this.mSysUpdateFile = true;
        } else {
            this.mSysUpdateFile = false;
        }
        Log.i(TAG, "onSysUpdate mSysUpdateFile: " + this.mSysUpdateFile);
    }

    public void registerReceiver() {
        if (this.mContext == null) {
            return;
        }
        if (this.register) {
            unregisterReceiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.system_update_completed");
        this.mContext.registerReceiver(this.mModel, intentFilter);
        this.register = true;
    }

    public void runApkCopyAndInstallUpgradeThread(final String str, final String str2) {
        final File file = new File(str2);
        Log.i(TAG, "runApkCopyAndInstallUpgradeThread: apkfile = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.mApkListFiles == null) {
            ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
        } else {
            setImportStartText("APK");
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m13x14723c50(str, str2, file);
                }
            });
        }
    }

    public void runApkInstallUpgradeThread() {
        final File file = new File("/data/local/apk");
        Log.i(TAG, "runApkInstallUpgradeThread: apkfile = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArr = this.mApkListFiles;
        if (fileArr == null) {
            ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
            return;
        }
        final int length = fileArr.length;
        final AtomicInteger atomicInteger = new AtomicInteger();
        setImportStartText("apk");
        ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m14x3ac83ca8(file, atomicInteger, length);
            }
        });
    }

    public void runApkInstallUpgradeThread(final String str, final String str2) {
        final File file = new File(str2);
        Log.i(TAG, "runApkInstallUpgradeThread: apkfile = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.mApkListFiles == null) {
            ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
        } else {
            setImportStartText("APK");
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m15x605c45a9(str, str2, file);
                }
            });
        }
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public void showDialog() {
        if (this.isDialogShow) {
            return;
        }
        if (this.mTipsDialog == null) {
            MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(this.mContext.getString(R.string.lbl_zxw_auto_update));
            this.mTipsDialog = builder.create();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            TextView textView = new TextView(this.mContext);
            this.mTextView = textView;
            textView.setTextSize(20.0f);
            this.mTextView.setLayoutParams(layoutParams);
            this.mTipsDialog.setView(this.mTextView);
            this.mTextView.setGravity(17);
            this.mTipsDialog.setCancelable(false);
            this.mTipsDialog.setCanceledOnTouchOutside(false);
            this.mTipsDialog.setIcon(R.drawable.radar_tanhao);
            this.mTipsDialog.getWindow().setType(2038);
        }
        this.mTipsDialog.show();
        this.isDialogShow = true;
        registerReceiver();
        ThreadUtil.get().removeCallbacks(this.mRunnable);
        ThreadUtil.runInUiThread(this.mRunnable, 1000L);
        ThreadUtil.get().removeCallbacks(this.mRunnableStartUpdate);
        ThreadUtil.runInUiThread(this.mRunnableStartUpdate, 2000L);
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = this.mContext) != null) {
            eventService.unregisterReceiver(this.mModel);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }
}
