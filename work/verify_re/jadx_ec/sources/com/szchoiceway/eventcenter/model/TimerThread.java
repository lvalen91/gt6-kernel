package com.szchoiceway.eventcenter.model;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import android.view.Display;
import android.view.WindowManagerGlobal;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.base.BaseThread;
import com.szchoiceway.eventcenter.utils.Launcher3StateAppList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TimerThread extends BaseThread implements Launcher3StateAppList.CallBack {
    private static final long DEFAULT_TIME = 200;
    public static final String TAG = "TimerThread";
    private String launcher3State;
    private final Context mContext;
    String mLastTopClassName;
    private long time;
    private int uiNumber;

    public TimerThread(Context context, Handler handler) {
        super(handler);
        this.time = DEFAULT_TIME;
        this.launcher3State = Launcher3StateAppList.NORMAL;
        this.mLastTopClassName = "";
        this.mContext = context;
        this.uiNumber = SysProviderOpt.createInstantProvider(context).getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, 0);
        Launcher3StateAppList.getInstance().registerContentObserver(context, this);
    }

    public void setTime(long j) {
        this.time = j;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        Log.i(TAG, "run: " + this.mRunning);
        Context context = this.mContext;
        if (context != null) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            WindowManagerGlobal.getWindowManagerService();
            while (this.mRunning) {
                boolean inMultiWindowMode = getInMultiWindowMode();
                String topClassName = getTopClassName(activityManager);
                int recordInteger = topClassName.startsWith("com.szchoiceway.videoplayer") ? SysProviderOpt.createInstantProvider(this.mContext).getRecordInteger(SysProviderOpt.VDO_FullscreenMode_KEY, 0) : 0;
                if (this.mHandler != null) {
                    if (this.launcher3State.equals(Launcher3StateAppList.OVERVIEW)) {
                        topClassName = "com.launcher3.RectAppListActivity";
                    }
                    Message message = new Message();
                    message.what = EventUtils.MSG_CHECK_ACTIVITY;
                    message.obj = topClassName;
                    message.arg1 = inMultiWindowMode ? 1 : 0;
                    message.arg2 = recordInteger;
                    this.mHandler.sendMessage(message);
                }
                SystemClock.sleep(this.time);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e5 A[Catch: Exception -> 0x011d, TryCatch #0 {Exception -> 0x011d, blocks: (B:3:0x0003, B:5:0x000f, B:7:0x0015, B:12:0x0027, B:44:0x00be, B:47:0x00c5, B:56:0x00d6, B:57:0x00df, B:59:0x00e5, B:61:0x00ef, B:63:0x00ff, B:66:0x0104, B:68:0x0108, B:73:0x0112, B:13:0x002d, B:15:0x003f, B:17:0x0045, B:19:0x0053, B:23:0x005d, B:27:0x006d, B:24:0x0062, B:26:0x006a, B:29:0x0072, B:31:0x0078, B:33:0x008a, B:34:0x0091, B:35:0x0094, B:37:0x009a, B:39:0x00ac, B:40:0x00b3, B:41:0x00b6, B:42:0x00bb), top: B:78:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0112 A[Catch: Exception -> 0x011d, TRY_LEAVE, TryCatch #0 {Exception -> 0x011d, blocks: (B:3:0x0003, B:5:0x000f, B:7:0x0015, B:12:0x0027, B:44:0x00be, B:47:0x00c5, B:56:0x00d6, B:57:0x00df, B:59:0x00e5, B:61:0x00ef, B:63:0x00ff, B:66:0x0104, B:68:0x0108, B:73:0x0112, B:13:0x002d, B:15:0x003f, B:17:0x0045, B:19:0x0053, B:23:0x005d, B:27:0x006d, B:24:0x0062, B:26:0x006a, B:29:0x0072, B:31:0x0078, B:33:0x008a, B:34:0x0091, B:35:0x0094, B:37:0x009a, B:39:0x00ac, B:40:0x00b3, B:41:0x00b6, B:42:0x00bb), top: B:78:0x0003 }] */
    private String getTopClassName(ActivityManager activityManager) {
        String className;
        int i;
        ActivityTaskManager.RootTaskInfo rootTaskInfo;
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(5);
            if (runningTasks != null && runningTasks.size() > 0) {
                int i2 = 0;
                ComponentName componentName = runningTasks.get(0).topActivity;
                int i3 = this.uiNumber;
                if (i3 == 108 || i3 == 127 || i3 == 126) {
                    Display[] displays = ((DisplayManager) this.mContext.getSystemService("display")).getDisplays();
                    if (displays.length > 1) {
                        boolean z = false;
                        int displayId = 0;
                        for (Display display : displays) {
                            String name = display.getName();
                            if ("zxwAvmVirtualDisplay".equals(name)) {
                                z = display.getState() == 2;
                                displayId = display.getDisplayId();
                            } else if ("HDMI".equals(name)) {
                                display.getState();
                            }
                        }
                        if (z) {
                            while (true) {
                                if (i2 < runningTasks.size()) {
                                    ComponentName componentName2 = runningTasks.get(i2).topActivity;
                                    if (runningTasks.get(i2).displayId == displayId) {
                                        className = componentName2.getClassName();
                                        this.mLastTopClassName = className;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            while (true) {
                                if (i2 < runningTasks.size()) {
                                    ComponentName componentName3 = runningTasks.get(i2).topActivity;
                                    if (runningTasks.get(i2).displayId == 0) {
                                        className = componentName3.getClassName();
                                        this.mLastTopClassName = className;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    } else {
                        className = componentName.getClassName();
                    }
                } else {
                    className = componentName.getClassName();
                }
                if (Build.VERSION.SDK_INT <= 29 && (i = this.uiNumber) != 108 && i != 127 && i != 126 && i != 44 && i != 138) {
                    rootTaskInfo = null;
                    for (ActivityTaskManager.RootTaskInfo rootTaskInfo2 : getAllRootTaskInfo()) {
                        if (rootTaskInfo2.topActivityInfo == null && rootTaskInfo2.topActivityInfo.getComponentName().getClassName().equals(className) && rootTaskInfo2.displayId == 0) {
                            return className;
                        }
                        if (rootTaskInfo2.displayId != 0 && rootTaskInfo2.topActivityInfo != null && rootTaskInfo == null) {
                            rootTaskInfo = rootTaskInfo2;
                        }
                    }
                    if (rootTaskInfo != null) {
                        return rootTaskInfo.topActivityInfo.getComponentName().getClassName();
                    }
                    return "";
                }
                return className;
            }
            this.mLastTopClassName = "";
            className = "";
            if (Build.VERSION.SDK_INT <= 29) {
                return className;
            }
            rootTaskInfo = null;
            while (r1.hasNext()) {
                if (rootTaskInfo2.topActivityInfo == null) {
                }
                if (rootTaskInfo2.displayId != 0) {
                }
            }
            if (rootTaskInfo != null) {
                return rootTaskInfo.topActivityInfo.getComponentName().getClassName();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfo() throws RemoteException {
        return ActivityManager.getService().getAllRootTaskInfos();
    }

    @Override // com.szchoiceway.eventcenter.utils.Launcher3StateAppList.CallBack
    public void onChange(String str) {
        this.launcher3State = str;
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
                SystemProperties.getInt("zxw.Launcher3.SplitSceen.taskid.Stage1", -1);
                SystemProperties.getInt("zxw.Launcher3.SplitSceen.taskid.Stage0", -1);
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
}
