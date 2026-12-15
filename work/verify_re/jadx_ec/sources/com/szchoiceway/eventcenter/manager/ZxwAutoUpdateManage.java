package com.szchoiceway.eventcenter.manager;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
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
    private static String SYSTEM_UPDATE_COMPLETED = "com.szchoiceway.eventcenter.system_update_completed";
    private static String SYSTEM_UPDATE_STARTED = "com.szchoiceway.eventcenter.system_update_started";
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

    public ZxwAutoUpdateManage(EventService eventService) {
        Log.i(TAG, "ZxwAutoUpdateManage context: " + eventService);
        this.mContext = eventService;
    }

    public void onDestroy() {
        ThreadUtil.get().removeCallbacks(this.mRunnable);
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        ThreadUtil.get().removeCallbacks(this.mRunnableMediaUpdateComplete);
        ThreadUtil.get().removeCallbacks(this.mRunnableInstallComplete);
        ThreadUtil.get().removeCallbacks(this.mRunnableApkCopyComplete);
        unregisterReceiver();
    }

    public void registerReceiver() {
        if (this.mContext == null) {
            return;
        }
        if (this.register) {
            unregisterReceiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SYSTEM_UPDATE_COMPLETED);
        this.mContext.registerReceiver(this.mModel, intentFilter);
        this.register = true;
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = this.mContext) != null) {
            eventService.unregisterReceiver(this.mModel);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(ZxwAutoUpdateManage.SYSTEM_UPDATE_COMPLETED)) {
                Log.i(ZxwAutoUpdateManage.TAG, "onReceive system_update_completed");
                ThreadUtil.get().removeCallbacks(ZxwAutoUpdateManage.this.mRunnableMcuUpdate);
                ThreadUtil.runInUiThread(ZxwAutoUpdateManage.this.mRunnableMcuUpdate, 1500L);
            }
        }
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public String getPath() {
        return this.mPath;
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

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mTipsDialog.dismiss();
            this.isDialogShow = false;
        }
    }

    public void onCheckUsbPathFile() throws Throwable {
        onCheckUsbPathFile(this.mPath);
    }

    public void onCheckUsbPathFile(String str) throws Throwable {
        this.mAutoUpdatePath = str + "/ZxwAutoUpdate";
        File file = new File(this.mAutoUpdatePath);
        Log.i(TAG, "onCheckUsbPathFile fileFolder.exists(): " + file.exists());
        onSysUpdate(str);
        if (file.exists() && file.isDirectory()) {
            Log.i(TAG, "onCheckUsbPathFile mAutoUpdatePath: " + this.mAutoUpdatePath);
            onSetZxwfactoryConfig(this.mAutoUpdatePath);
            onSetScreenConfig(this.mAutoUpdatePath);
            onSetCustomerConfig(this.mAutoUpdatePath);
            onSetInstallWhitelistConfig(this.mAutoUpdatePath);
            onMediaUpdate(this.mAutoUpdatePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaUpdateComplete() {
        Log.i(TAG, "onMediaUpdateComplete: ");
        setImportCompleteText();
        onInstallAppUpdate(this.mAutoUpdatePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInstallComplete() {
        Log.i(TAG, "onInstallComplete: ");
        setImportCompleteText();
        onAPKCopyUpdate(this.mAutoUpdatePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onApkCopyComplete() {
        Log.i(TAG, "onApkCopyComplete: ");
        setImportCompleteText();
        hideDialog();
        onMcuUpdate(this.mAutoUpdatePath);
    }

    private void setImportStartText(String str) {
        this.mCurParam = this.mContext.getString(R.string.lbl_Start_Import) + str;
        ThreadUtil.runInUiThread(this.mRunnable, 0L);
    }

    private void setImportCompleteText() {
        this.mCurParam = this.mContext.getString(R.string.lbl_Import_complete);
        ThreadUtil.runInUiThread(this.mRunnable, 0L);
    }

    public void onSysUpdate(String str) {
        File file = new File(str + (Build.VERSION.SDK_INT > 33 ? "/update14_2.zip" : "/update13.zip"));
        Log.i(TAG, "onSysUpdate mfile.exists(): " + file.exists());
        if (file.exists()) {
            this.mSysUpdateFile = true;
            this.mContext.sendBroadcast(new Intent(SYSTEM_UPDATE_STARTED));
        } else {
            this.mSysUpdateFile = false;
        }
        Log.i(TAG, "onSysUpdate mSysUpdateFile: " + this.mSysUpdateFile);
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

    public void onSetScreenConfig(String str) throws Throwable {
        setImportStartText("ScreenConfig");
        if (Build.VERSION.SDK_INT > 33) {
            File file = new File(str + "/zxw_lcd.zip");
            Log.i(TAG, "onSetScreenConfig file.exists(): " + file.exists());
            if (file.exists()) {
                LcdManage.getInstance(this.mContext).update(file, true, true);
            }
        } else {
            this.mContext.setScreenConfig(str, true, true);
        }
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onSetCustomerConfig(String str) throws Throwable {
        setImportStartText("CustomerConfig");
        this.mContext.setCustomerConfig(str, true, true);
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onSetInstallWhitelistConfig(String str) {
        setImportStartText("InstallWhitelist");
        this.mContext.setInstallWhitelistConfig(str, true);
        setImportCompleteText();
        SystemClock.sleep(1000L);
    }

    public void onMediaUpdate(String str) {
        File file = new File(str + "/ZXW_Media");
        Log.i(TAG, "onMediaUpdate mfolder.exists(): " + file.exists());
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            this.mListFiles = fileArrListFiles;
            int length = fileArrListFiles.length;
            Log.i(TAG, "onMediaUpdate: fileSize = " + length);
            if (length > 0) {
                onStartCopyMediaFile();
                return;
            } else {
                ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
                return;
            }
        }
        ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
    }

    public void onInstallAppUpdate(String str) {
        File file = new File(str + "/apk");
        Log.i(TAG, "onInstallAppUpdate mfolder.exists(): " + file.exists());
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            this.mApkListFiles = fileArrListFiles;
            int length = fileArrListFiles.length;
            Log.i(TAG, "onInstallAppUpdate: fileSize = " + length);
            if (length > 0) {
                runApkInstallUpgradeThread(file.getPath(), "/data/local/apk");
                return;
            } else {
                ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
                return;
            }
        }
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
        if (file2.exists()) {
            File[] fileArrListFiles2 = file2.listFiles();
            this.mApkListFiles = fileArrListFiles2;
            int length2 = fileArrListFiles2.length;
            Log.i(TAG, "onAPKCopyUpdate: fileSize = " + length2);
            if (length2 > 0) {
                runApkCopyAndInstallUpgradeThread(file2.getPath(), this.pathDir_En);
                return;
            } else {
                ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
                return;
            }
        }
        ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
    }

    public void onMcuUpdate(String str) {
        if (this.mSysUpdateFile) {
            return;
        }
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        ThreadUtil.runInUiThread(this.mRunnableMcuUpdate, 1500L);
    }

    public void onStartMcuUpdate() {
        Log.i(TAG, "mRunnableMcuUpdate mCurParam: " + this.mCurParam);
        ThreadUtil.get().removeCallbacks(this.mRunnableMcuUpdate);
        EventService eventService = this.mContext;
        if (SystemUtils.checkMcuUpgradeFilePath(eventService, eventService.getSysProviderOpt()) != null) {
            Intent intent = new Intent();
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(new ComponentName("com.lfg.szchoiceway.canupgrade", "com.lfg.szchoiceway.canupgrade.MainActivity"));
            intent.putExtra("extra_force_mcu_upgrade", true);
            intent.setFlags(270532608);
            this.mContext.startActivity(intent);
            return;
        }
        this.mContext.rebootService();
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
        if (fileArr != null) {
            final int length = fileArr.length;
            final AtomicInteger atomicInteger = new AtomicInteger();
            EventService eventService = this.mContext;
            Toast.makeText(eventService, eventService.getString(R.string.lbl_Start_Import), 1).show();
            setImportStartText("MediaFile");
            for (final File file3 : this.mListFiles) {
                ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f$0.m16x3d781653(file3, file, file2, atomicInteger, length);
                    }
                });
            }
            return;
        }
        ThreadUtil.runInUiThread(this.mRunnableMediaUpdateComplete);
    }

    /* JADX INFO: renamed from: lambda$onStartCopyMediaFile$0$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m16x3d781653(File file, File file2, File file3, AtomicInteger atomicInteger, int i) throws Throwable {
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

    public void runApkInstallUpgradeThread() {
        final File file = new File("/data/local/apk");
        Log.i(TAG, "runApkInstallUpgradeThread: apkfile = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArr = this.mApkListFiles;
        if (fileArr != null) {
            final int length = fileArr.length;
            final AtomicInteger atomicInteger = new AtomicInteger();
            setImportStartText("apk");
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m18x3ac83ca8(file, atomicInteger, length);
                }
            });
            return;
        }
        ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
    }

    /* JADX INFO: renamed from: lambda$runApkInstallUpgradeThread$1$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m18x3ac83ca8(File file, AtomicInteger atomicInteger, int i) throws Throwable {
        int i2 = 0;
        for (File file2 : this.mApkListFiles) {
            String name = file2.getName();
            Log.i(TAG, "runApkInstallUpgradeThread: name = " + name);
            if (!file2.isDirectory() && MediaUtils.GetFiles(name)) {
                i2++;
                CopyUtils.copyFile(file2, file + InternalZipConstants.ZIP_FILE_SEPARATOR + "zxw_apk_" + i2 + ".apk");
            }
            atomicInteger.getAndIncrement();
            if (atomicInteger.get() == i) {
                Log.i(TAG, "runApkInstallUpgradeThread Copy End: ");
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                try {
                    String str = "pm install -r " + fileArrListFiles[i3].getAbsolutePath();
                    Log.i(TAG, "" + str);
                    String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i3].getAbsolutePath());
                    if (apkInfo == null) {
                        apkInfo = fileArrListFiles[i3].getName();
                    }
                    setImportStartText("  " + apkInfo + "...(" + (i3 + 1) + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                    SystemUtils.runCmd2(str);
                    while (!SystemUtils.getCmdResult()) {
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        CopyUtils.deleteDirectory("/data/local/apk");
        ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
    }

    public void runApkInstallUpgradeThread(final String str, final String str2) {
        final File file = new File(str2);
        Log.i(TAG, "runApkInstallUpgradeThread: apkfile = " + file);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.mApkListFiles != null) {
            setImportStartText("APK");
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m19x605c45a9(str, str2, file);
                }
            });
        } else {
            ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
        }
    }

    /* JADX INFO: renamed from: lambda$runApkInstallUpgradeThread$2$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m19x605c45a9(String str, String str2, File file) throws Throwable {
        CopyUtils.copyAPKFolder(str, str2);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                try {
                    String str3 = "pm install -r " + fileArrListFiles[i].getAbsolutePath();
                    Log.i(TAG, "" + str3);
                    String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i].getAbsolutePath());
                    if (apkInfo == null) {
                        apkInfo = fileArrListFiles[i].getName();
                    }
                    setImportStartText("  " + apkInfo + "...(" + (i + 1) + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                    SystemUtils.runCmd2(str3);
                    while (!SystemUtils.getCmdResult()) {
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        CopyUtils.deleteDirectory(str2);
        ThreadUtil.runInUiThread(this.mRunnableInstallComplete);
    }

    public void runApkCopyAndInstallUpgradeThread(final String str, final String str2) {
        final File file = new File(str2);
        Log.i(TAG, "runApkCopyAndInstallUpgradeThread: apkfile = " + file);
        if (file.exists() && file.isDirectory()) {
            Log.i(TAG, "runApkCopyAndInstallUpgradeThread apkfile.exists()" + file.exists());
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.mApkListFiles != null) {
            setImportStartText("APK");
            ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.ZxwAutoUpdateManage$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m17x14723c50(str, str2, file);
                }
            });
        } else {
            ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
        }
    }

    /* JADX INFO: renamed from: lambda$runApkCopyAndInstallUpgradeThread$3$com-szchoiceway-eventcenter-manager-ZxwAutoUpdateManage, reason: not valid java name */
    public /* synthetic */ void m17x14723c50(String str, String str2, File file) throws Throwable {
        CopyUtils.copyAPKFolder(str, str2);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                try {
                    String str3 = "pm install -r " + fileArrListFiles[i].getAbsolutePath();
                    Log.i(TAG, "" + str3);
                    String apkInfo = SystemUtils.getApkInfo(this.mContext, fileArrListFiles[i].getAbsolutePath());
                    if (apkInfo == null) {
                        apkInfo = fileArrListFiles[i].getName();
                    }
                    setImportStartText("  " + apkInfo + "...(" + (i + 1) + InternalZipConstants.ZIP_FILE_SEPARATOR + fileArrListFiles.length + ")");
                    SystemUtils.runCmd2(str3);
                    while (!SystemUtils.getCmdResult()) {
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        ThreadUtil.runInUiThread(this.mRunnableApkCopyComplete);
    }
}
