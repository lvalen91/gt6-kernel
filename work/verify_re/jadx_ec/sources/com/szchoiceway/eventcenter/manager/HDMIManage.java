package com.szchoiceway.eventcenter.manager;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.WindowManagerGlobal;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.ChUIUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HDMIManage {
    public static int SCREEN_ORIENTATION_LANDSCAPE = 0;
    public static int SCREEN_ORIENTATION_PORTRAIT = 1;
    public static final String TAG = "HDMIManage";
    private static HDMIManage instance;
    final ActivityManager activityManager;
    private EventApp mApp;
    private final AudioManager mAudioMgr;
    private Context mContext;
    private final DisplayManager mDisplayManager;
    DisplayListener mListener;
    private boolean mSupport;
    private int mode = 0;
    private List<ResolveInfo> mAppList = new ArrayList();
    private boolean mFirst = true;

    public interface DisplayListener {
        public static final int HDMI = 1;
        public static final int MAIN = 0;

        void onChange(int i, String str, String str2);

        void onCheck(boolean z);
    }

    public int getMainDisplayId() {
        return 0;
    }

    protected HDMIManage(Context context) {
        this.mApp = null;
        this.mContext = context;
        this.mApp = (EventApp) context.getApplicationContext();
        this.mDisplayManager = (DisplayManager) context.getSystemService("display");
        this.activityManager = (ActivityManager) context.getSystemService("activity");
        this.mAudioMgr = (AudioManager) context.getSystemService("audio");
        new CheckThread(this, context.getMainThreadHandler()).start();
    }

    private void scanAppList() {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        this.mAppList.clear();
        this.mAppList.addAll(this.mContext.getPackageManager().queryIntentActivities(intent, 0));
    }

    public static HDMIManage getInstance(Context context) {
        if (instance == null) {
            synchronized (HDMIManage.class) {
                if (instance == null) {
                    instance = new HDMIManage(context);
                }
            }
        }
        return instance;
    }

    public DisplayListener getListener() {
        return this.mListener;
    }

    public void setListener(DisplayListener displayListener) {
        this.mListener = displayListener;
        if (displayListener != null) {
            displayListener.onCheck(this.mSupport);
        }
    }

    public int getHDMIDisplayId() {
        Display hDMIDisplay = getHDMIDisplay();
        if (hDMIDisplay != null) {
            return hDMIDisplay.getDisplayId();
        }
        return -1;
    }

    public Display getHDMIDisplay() {
        DisplayManager displayManager = this.mDisplayManager;
        if (displayManager == null) {
            return null;
        }
        for (Display display : displayManager.getDisplays()) {
            if (display.getName().contains("HDMI")) {
                return display;
            }
        }
        return null;
    }

    public int startTaskToMainDisplay(String str, String str2) {
        try {
            if (Build.VERSION.SDK_INT <= 29 || "com.ivicar.avm".equals(str)) {
                return 0;
            }
            for (ActivityTaskManager.RootTaskInfo rootTaskInfo : getAllRootTaskInfo()) {
                if (rootTaskInfo.topActivity != null && (str.equals(rootTaskInfo.topActivity.getPackageName()) || "com.android.permissioncontroller".contains(rootTaskInfo.topActivity.getPackageName()))) {
                    Log.i(TAG, "startToVirtualDisplay: packageName = " + rootTaskInfo.topActivity.getPackageName());
                    Log.i(TAG, "startToVirtualDisplay: taskInfo.displayId = " + rootTaskInfo.displayId);
                    if (rootTaskInfo.displayId != 0) {
                        if ("com.android.permissioncontroller".contains(rootTaskInfo.topActivity.getPackageName())) {
                            startActivityIfNotRuning(this.mContext, str, str2);
                        } else {
                            ActivityTaskManager.getService().moveRootTaskToDisplay(rootTaskInfo.taskId, 0);
                        }
                    }
                    return rootTaskInfo.displayId;
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfo() throws RemoteException {
        return ActivityManager.getService().getAllRootTaskInfos();
    }

    public void changeDisplay() {
        synchronized (HDMIManage.class) {
            Log.i(TAG, "changeDisplay: mode = " + this.mode);
            int i = this.mode;
            if (i == 0) {
                startToHDMIDisplay();
            } else if (i == 1) {
                startToMainDisplay();
            }
        }
    }

    private boolean filter(String str) {
        return TextUtils.isEmpty(str) || str.equals("com.android.launcher3") || "com.szchoiceway.radio".equals(str) || "com.szchoiceway.musicplayer".equals(str) || "com.szchoiceway.setting".equals(str) || str.contains("com.szchoiceway.customerui") || "com.szchoiceway.btsuite".equals(str) || "com.example.android.systemupdatersample".equals(str) || EventUtils.SET_MODE_PACKAGE_NAME.equals(str) || ChUIUtil.DSP_PACKAGE_NAME.equals(str) || EventUtils.CARPLAY_LETTER_MODE_PACKAGE_NAME.equals(str) || "com.szchoiceway.photoreader".equals(str) || "com.zjinnova.zlink".equals(str) || "com.ivicar.avm".equals(str) || "com.android.settings".equals(str) || "com.choiceway.weather".equals(str);
    }

    private void startToHDMIDisplay() {
        Log.i(TAG, "startToHDMIDisplay: ");
        try {
            if (Build.VERSION.SDK_INT <= 29) {
                return;
            }
            ActivityTaskManager.RootTaskInfo rootTaskInfo = null;
            for (ActivityTaskManager.RootTaskInfo rootTaskInfo2 : getAllRootTaskInfo()) {
                if (rootTaskInfo2.displayId == getHDMIDisplayId()) {
                    ActivityManager.getService().removeTask(rootTaskInfo2.taskId);
                } else if (rootTaskInfo2.displayId == getMainDisplayId() && rootTaskInfo2.topActivityInfo != null && !filter(rootTaskInfo2.topActivityInfo.packageName) && rootTaskInfo == null) {
                    rootTaskInfo = rootTaskInfo2;
                }
            }
            if (rootTaskInfo != null) {
                Log.i(TAG, "startToHDMIDisplay: packageName = " + rootTaskInfo.topActivity.getPackageName());
                Log.i(TAG, "startToHDMIDisplay: className = " + rootTaskInfo.topActivity.getClassName());
                if (getInMultiWindowMode()) {
                    Context context = this.mContext;
                    EventUtils.showTipString(context, context.getString(R.string.lbl_split_screen_not_supported), EventUtils.CARTYPE_CRUZE_OLD_LOW);
                    return;
                }
                String topPackageName = getTopPackageName();
                Log.i(TAG, "startToHDMIDisplay strTopName: " + topPackageName);
                if (topPackageName.equals(rootTaskInfo.topActivity.getPackageName())) {
                    if (getHDMIDisplayId() != -1) {
                        startActivityToHDMIDisplay(this.mContext);
                        SystemClock.sleep(100L);
                    }
                    notifyModeChanged(1, rootTaskInfo.topActivity.getPackageName(), rootTaskInfo.topActivity.getClassName());
                    SystemProperties.set("sys.hdmi_display", getHDMIDisplayId() + "");
                    if (getHDMIDisplayId() != -1) {
                        ActivityTaskManager.getService().moveRootTaskToDisplay(rootTaskInfo.taskId, getHDMIDisplayId());
                        return;
                    }
                    return;
                }
                Context context2 = this.mContext;
                EventUtils.showTipString(context2, context2.getString(R.string.lbl_app_not_support), EventUtils.CARTYPE_CRUZE_OLD_LOW);
                return;
            }
            Context context3 = this.mContext;
            EventUtils.showTipString(context3, context3.getString(R.string.lbl_app_not_support), EventUtils.CARTYPE_CRUZE_OLD_LOW);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startToMainDisplay() {
        try {
            int hDMIDisplayId = getHDMIDisplayId();
            Log.i(TAG, "startToMainDisplay: hdmiDisplayId = " + hDMIDisplayId);
            if (Build.VERSION.SDK_INT <= 29) {
                return;
            }
            for (ActivityTaskManager.RootTaskInfo rootTaskInfo : getAllRootTaskInfo()) {
                if (rootTaskInfo.displayId == hDMIDisplayId) {
                    String packageName = rootTaskInfo.topActivity.getPackageName();
                    String className = rootTaskInfo.topActivity.getClassName();
                    Log.i(TAG, "startToMainDisplay: packageName = " + packageName);
                    Log.i(TAG, "startToMainDisplay: className = " + className);
                    notifyModeChanged(0, "", "");
                    SystemProperties.set("sys.hdmi_display", "0");
                    ActivityTaskManager.getService().moveRootTaskToDisplay(rootTaskInfo.taskId, 0);
                    EventUtils.startActivityIfNotRuning(this.mContext, packageName, className);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void notifyModeChanged(final int i, final String str, final String str2) {
        if (this.mode != i) {
            this.mode = i;
            if (this.mListener != null) {
                this.mContext.getMainThreadHandler().post(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.HDMIManage$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m12x40ed9d1a(i, str, str2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$notifyModeChanged$0$com-szchoiceway-eventcenter-manager-HDMIManage, reason: not valid java name */
    public /* synthetic */ void m12x40ed9d1a(int i, String str, String str2) {
        this.mListener.onChange(i, str, str2);
    }

    private String getTopPackageName() {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = this.activityManager.getRunningTasks(1);
            String packageName = (runningTasks == null || runningTasks.size() <= 0) ? "" : runningTasks.get(0).topActivity.getPackageName();
            if (Build.VERSION.SDK_INT <= 29) {
                return packageName;
            }
            ActivityTaskManager.RootTaskInfo rootTaskInfo = null;
            for (ActivityTaskManager.RootTaskInfo rootTaskInfo2 : getAllRootTaskInfo()) {
                if (rootTaskInfo2.topActivityInfo != null && rootTaskInfo2.topActivityInfo.packageName.equals(packageName) && rootTaskInfo2.displayId == 0) {
                    return packageName;
                }
                if (rootTaskInfo2.displayId == 0 && rootTaskInfo2.topActivityInfo != null && rootTaskInfo == null) {
                    rootTaskInfo = rootTaskInfo2;
                }
            }
            if (rootTaskInfo != null) {
                return rootTaskInfo.topActivityInfo.packageName;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    private boolean getInMultiWindowMode() {
        int dockedStackSide;
        boolean z = false;
        boolean z2 = true;
        if (Build.VERSION.SDK_INT <= 29) {
            try {
                dockedStackSide = WindowManagerGlobal.getWindowManagerService().getDockedStackSide();
            } catch (RemoteException e) {
                e.printStackTrace();
                dockedStackSide = -1;
            }
            if (dockedStackSide == -1) {
                return false;
            }
        } else {
            try {
                int i = SystemProperties.getInt("zxw.Launcher3.SplitSceen.Status", -1);
                int i2 = SystemProperties.getInt("zxw.Launcher3.SplitSceen.taskid.Stage1", -1);
                int i3 = SystemProperties.getInt("zxw.Launcher3.SplitSceen.taskid.Stage0", -1);
                Log.i(TAG, "getInMultiWindowMode iMultiWindowMode: " + i);
                Log.i(TAG, "getInMultiWindowMode mCurMultiTaskId0: " + i3);
                Log.i(TAG, "getInMultiWindowMode mCurMultiTaskId1: " + i2);
                z = i > -1;
                ActivityTaskManager.RootTaskInfo rootTaskInfo = null;
                ActivityTaskManager.RootTaskInfo rootTaskInfo2 = null;
                for (ActivityTaskManager.RootTaskInfo rootTaskInfo3 : getAllRootTaskInfo()) {
                    if (rootTaskInfo3.visible) {
                        if (rootTaskInfo3.getWindowingMode() == 3) {
                            rootTaskInfo = rootTaskInfo3;
                        } else if (rootTaskInfo3.getWindowingMode() == 4) {
                            rootTaskInfo2 = rootTaskInfo3;
                        }
                    }
                }
                if (rootTaskInfo == null || rootTaskInfo2 == null) {
                    z2 = z;
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return z;
            }
        }
        return z2;
    }

    private class CheckThread extends Thread {
        HDMIManage mHDMIManage;
        private Handler mHandler;
        private int mHdmiDisplayId;
        WeakReference<HDMIManage> mWeakReference;
        boolean running = true;
        private int mHdmiDisplayIdOld = -1;

        public CheckThread(HDMIManage hDMIManage, Handler handler) {
            WeakReference<HDMIManage> weakReference = new WeakReference<>(hDMIManage);
            this.mWeakReference = weakReference;
            this.mHDMIManage = weakReference.get();
            this.mHandler = handler;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: RemoteException -> 0x00b7, TryCatch #0 {RemoteException -> 0x00b7, blocks: (B:6:0x000e, B:10:0x001e, B:13:0x0027, B:14:0x004a, B:27:0x0078, B:29:0x007e, B:31:0x009c, B:33:0x00a7, B:34:0x00b0, B:17:0x0051, B:18:0x005b, B:20:0x0061, B:22:0x006f), top: B:39:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:31:0x009c A[Catch: RemoteException -> 0x00b7, TryCatch #0 {RemoteException -> 0x00b7, blocks: (B:6:0x000e, B:10:0x001e, B:13:0x0027, B:14:0x004a, B:27:0x0078, B:29:0x007e, B:31:0x009c, B:33:0x00a7, B:34:0x00b0, B:17:0x0051, B:18:0x005b, B:20:0x0061, B:22:0x006f), top: B:39:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00a7 A[Catch: RemoteException -> 0x00b7, TryCatch #0 {RemoteException -> 0x00b7, blocks: (B:6:0x000e, B:10:0x001e, B:13:0x0027, B:14:0x004a, B:27:0x0078, B:29:0x007e, B:31:0x009c, B:33:0x00a7, B:34:0x00b0, B:17:0x0051, B:18:0x005b, B:20:0x0061, B:22:0x006f), top: B:39:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0078 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x0005 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            int i;
            super.run();
            while (this.running) {
                SystemClock.sleep(1000L);
                try {
                    int hDMIDisplayId = this.mHDMIManage.getHDMIDisplayId();
                    HDMIManage.this.mSupport = hDMIDisplayId != -1;
                    if (this.mHdmiDisplayId != hDMIDisplayId) {
                        Log.i(HDMIManage.TAG, "run: support = " + HDMIManage.this.mSupport);
                        this.mHdmiDisplayId = hDMIDisplayId;
                        HDMIManage.this.notifyHdmiDisplayState();
                    }
                    if (Build.VERSION.SDK_INT > 29) {
                        Iterator<ActivityTaskManager.RootTaskInfo> it = HDMIManage.this.getAllRootTaskInfo().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ActivityTaskManager.RootTaskInfo next = it.next();
                                if (HDMIManage.this.mSupport && next.displayId == hDMIDisplayId) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        if (z) {
                            if (this.mHdmiDisplayIdOld != this.mHdmiDisplayId) {
                                Log.i(HDMIManage.TAG, "run mHdmiDisplayId: " + this.mHdmiDisplayId);
                                i = this.mHdmiDisplayId;
                                this.mHdmiDisplayIdOld = i;
                                if (i == -1) {
                                    EventApp unused = HDMIManage.this.mApp;
                                    if (EventApp.getOrientation() == 1) {
                                        HDMIManage hDMIManage = HDMIManage.this;
                                        hDMIManage.startActivityToMainDisplay(hDMIManage.mContext);
                                    }
                                }
                            }
                            this.mHDMIManage.notifyModeChanged(0, "", "");
                        }
                    }
                    z = false;
                    if (z) {
                        if (this.mHdmiDisplayIdOld != this.mHdmiDisplayId) {
                            Log.i(HDMIManage.TAG, "run mHdmiDisplayId: " + this.mHdmiDisplayId);
                            i = this.mHdmiDisplayId;
                            this.mHdmiDisplayIdOld = i;
                            if (i == -1) {
                                EventApp unused2 = HDMIManage.this.mApp;
                                if (EventApp.getOrientation() == 1) {
                                    HDMIManage hDMIManage2 = HDMIManage.this;
                                    hDMIManage2.startActivityToMainDisplay(hDMIManage2.mContext);
                                }
                            }
                        }
                        this.mHDMIManage.notifyModeChanged(0, "", "");
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        public void stopThread() {
            this.running = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyHdmiDisplayState() {
        if (this.mListener != null) {
            this.mContext.getMainThreadHandler().post(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.HDMIManage$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11x4c489497();
                }
            });
        }
        if (this.mSupport) {
            handlerMediaSound();
        }
    }

    /* JADX INFO: renamed from: lambda$notifyHdmiDisplayState$1$com-szchoiceway-eventcenter-manager-HDMIManage, reason: not valid java name */
    public /* synthetic */ void m11x4c489497() {
        this.mListener.onCheck(this.mSupport);
    }

    private void handlerMediaSound() {
        AudioManager audioManager = this.mAudioMgr;
        if (audioManager != null) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            this.mAudioMgr.setStreamVolume(3, streamMaxVolume - 1, 0);
            SystemClock.sleep(500L);
            this.mAudioMgr.setStreamVolume(3, streamMaxVolume, 0);
        }
    }

    public void startActivityToHDMIDisplay(Context context) {
        if (context == null) {
            return;
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(getHDMIDisplayId());
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.szchoiceway.customerui", "com.szchoiceway.customerui.MainActivity"));
        intent.putExtra("ScreenOrientation", "SCREEN_ORIENTATION_LANDSCAPE");
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, activityOptionsMakeBasic.toBundle(), UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startActivityToMainDisplay(Context context) {
        if (context == null) {
            return;
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(0);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.szchoiceway.customerui", "com.szchoiceway.customerui.MainActivity"));
        intent.putExtra("ScreenOrientation", "SCREEN_ORIENTATION_PORTRAIT");
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, activityOptionsMakeBasic.toBundle(), UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setFocusedStack() {
        try {
            if (Build.VERSION.SDK_INT <= 29) {
                return;
            }
            Iterator<ActivityTaskManager.RootTaskInfo> it = getAllRootTaskInfo().iterator();
            if (it.hasNext()) {
                ActivityTaskManager.RootTaskInfo next = it.next();
                Log.i(TAG, "setFocusedStack taskInfo.topActivity: " + next.topActivity);
                Log.i(TAG, "setFocusedStack: taskInfo.displayId = " + next.displayId);
                if (next.topActivity.getPackageName().equals("com.android.launcher3")) {
                    return;
                }
                startActivityIfNotRuning(this.mContext, next.topActivity.getPackageName(), next.topActivity.getClassName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isHorizontal() {
        return this.mContext.getResources().getConfiguration().orientation == 2;
    }

    public static void startActivityIfNotRuning(Context context, String str, String str2) {
        if (context == null || str == null || str2 == null) {
            return;
        }
        Log.i(TAG, "startActivityIfNotRuning packageName: " + str);
        Log.i(TAG, "startActivityIfNotRuning className: " + str2);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(0);
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(str, str2));
        intent.setFlags(404750336);
        try {
            context.startActivityAsUser(intent, activityOptionsMakeBasic.toBundle(), UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startActivityToHDMIDisplay(Context context, String str, String str2) {
        if (context == null || str == null || str2 == null) {
            return;
        }
        Log.i(TAG, "startActivityToHDMIDisplay packageName: " + str);
        Log.i(TAG, "startActivityToHDMIDisplay className: " + str2);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(getHDMIDisplayId());
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(new ComponentName(str, str2));
        intent.setFlags(270532608);
        try {
            context.startActivityAsUser(intent, activityOptionsMakeBasic.toBundle(), UserHandle.CURRENT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
