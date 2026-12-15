package com.szchoiceway.manager;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Log;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SplitscreenManage {
    public static final String TAG = "SplitscreenManage";
    private static SplitscreenManage instance;
    private Context mContext;
    public int mCustomerType;
    public int mNaviHeight;
    protected SysProviderOpt mProvider;
    public int mStatusHeight;
    public int mUINumber;

    public void unInit() {
    }

    private SplitscreenManage(Context context) {
        this.mCustomerType = 0;
        this.mStatusHeight = 70;
        this.mNaviHeight = EventUtils.CARTYPE_DACIA_SANDERO;
        Log.i(TAG, "SplitscreenManage: ");
        this.mContext = context;
        SysProviderOpt sysProviderOpt = new SysProviderOpt(this.mContext);
        this.mProvider = sysProviderOpt;
        this.mCustomerType = sysProviderOpt.getRecordInteger("Sys_CustomerType", 0);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        this.mStatusHeight = getStatusBarHeight();
        this.mNaviHeight = getNavigationBarHeight();
    }

    public static SplitscreenManage getInstance(Context context) {
        if (instance == null) {
            synchronized (SplitscreenManage.class) {
                if (instance == null) {
                    instance = new SplitscreenManage(context);
                }
            }
        }
        return instance;
    }

    public boolean getSplitState() {
        return SystemProperties.getInt("zxw.Launcher3.SplitSceen.Status", -1) == 0;
    }

    public boolean getInMultiWindowMode() {
        boolean z;
        boolean z2;
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        try {
            List allRootTaskInfos = ActivityTaskManager.getService().getAllRootTaskInfos();
            ActivityTaskManager activityTaskManager = (ActivityTaskManager) context.getSystemService(ActivityTaskManager.class);
            int i = 0;
            while (true) {
                if (i >= allRootTaskInfos.size()) {
                    z = false;
                    z2 = false;
                    break;
                }
                ActivityTaskManager.RootTaskInfo rootTaskInfo = (ActivityTaskManager.RootTaskInfo) allRootTaskInfos.get(i);
                Log.i(TAG, "getInMultiWindowMode rootTaskInfo = " + rootTaskInfo.toString());
                if (rootTaskInfo.topActivityInfo != null) {
                    Log.i(TAG, "getInMultiWindowMode packageName = " + rootTaskInfo.topActivityInfo.packageName);
                }
                int i2 = rootTaskInfo.taskId;
                int[] iArr = rootTaskInfo.childTaskIds;
                Log.i(TAG, "getInMultiWindowMode RootTaskId: " + i2);
                if (rootTaskInfo.topActivityInfo != null && iArr != null && iArr.length >= 2) {
                    z = false;
                    z2 = false;
                    for (int i3 : iArr) {
                        Log.i(TAG, "getInMultiWindowMode ChildTaskId: " + i3);
                        Rect taskBounds = activityTaskManager.getTaskBounds(i3);
                        Log.i(TAG, "getInMultiWindowMode Child Task Bounds: " + taskBounds);
                        Log.i(TAG, "getInMultiWindowMode Child Task Bounds left: " + taskBounds.left);
                        Log.i(TAG, "getInMultiWindowMode Child Task Bounds right: " + taskBounds.right);
                        Log.i(TAG, "getInMultiWindowMode Child Task Bounds top: " + taskBounds.top);
                        Log.i(TAG, "getInMultiWindowMode Child Task Bounds bottom: " + taskBounds.bottom);
                        if (CanApp.getScreenWidth() > CanApp.getScreenHeight()) {
                            if (taskBounds.right < CanApp.getScreenWidth() && taskBounds.left == 0) {
                                Log.i(TAG, "getInMultiWindowMode 左侧分屏: ");
                                z = true;
                            } else if (taskBounds.left > 0) {
                                Log.i(TAG, "getInMultiWindowMode 右侧分屏: ");
                                z2 = true;
                            }
                        } else if (taskBounds.bottom < CanApp.getScreenHeight() && taskBounds.top <= this.mStatusHeight) {
                            Log.i(TAG, "getInMultiWindowMode 上部分屏: ");
                            z = true;
                        } else if (taskBounds.top > this.mStatusHeight) {
                            Log.i(TAG, "getInMultiWindowMode 下部分屏: ");
                            z2 = true;
                        }
                    }
                    break;
                }
                i++;
            }
            return z && z2;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getStatusBarHeight() {
        Resources resources = this.mContext.getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    public int getNavigationBarHeight() {
        Resources resources = this.mContext.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }
}
