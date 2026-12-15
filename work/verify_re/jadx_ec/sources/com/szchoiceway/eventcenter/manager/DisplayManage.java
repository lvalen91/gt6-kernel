package com.szchoiceway.eventcenter.manager;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class DisplayManage {
    public static final String TAG = "EventCenter---DisplayManage";
    private static DisplayManage instance;
    private EventService mContext;
    private int mDisplayId;
    private DisplayManager mDisplayManager;
    protected SysProviderOpt mProvider;
    private Surface mSurface;
    public int mUINumber;
    private VirtualDisplay mDisplay = null;
    private int mWidth = 1024;
    private int mHeight = 384;
    private int mDpi = 160;

    private DisplayManage(EventService eventService) {
        Log.i(TAG, "DisplayManage: ");
        init(eventService);
    }

    public static DisplayManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (DisplayManage.class) {
                if (instance == null) {
                    instance = new DisplayManage(eventService);
                }
            }
        }
        return instance;
    }

    public void init(EventService eventService) {
        Log.i(TAG, "init context: " + eventService);
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        this.mDisplayManager = (DisplayManager) this.mContext.getSystemService("display");
        this.mDpi = getScreenDPI(this.mContext);
        Log.i(TAG, "init mDpi: " + this.mDpi);
    }

    public int getScreenDPI(Context context) {
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    public int init(Surface surface, int i, int i2) {
        this.mSurface = surface;
        createVirtualDisplay(i, i2);
        return this.mDisplayId;
    }

    private void createVirtualDisplay(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        Log.i(TAG, "createVirtualDisplay: mWidth = " + this.mWidth);
        Log.i(TAG, "createVirtualDisplay: mHeight = " + this.mHeight);
        Log.i(TAG, "createVirtualDisplay: mDisplay = " + this.mDisplay);
        VirtualDisplay virtualDisplay = this.mDisplay;
        if (virtualDisplay == null) {
            VirtualDisplay virtualDisplayCreateVirtualDisplay = this.mDisplayManager.createVirtualDisplay("zxwVirtualDisplay", this.mWidth, this.mHeight, this.mDpi, this.mSurface, 0);
            this.mDisplay = virtualDisplayCreateVirtualDisplay;
            this.mDisplayId = virtualDisplayCreateVirtualDisplay.getDisplay().getDisplayId();
            Log.i(TAG, "mDisplay id = " + this.mDisplayId);
            return;
        }
        virtualDisplay.setSurface(this.mSurface);
        this.mDisplay.setDisplayState(true);
    }

    public int getVirtualDisplayId() {
        return this.mDisplayId;
    }

    public void start() {
        VirtualDisplay virtualDisplay = this.mDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.setDisplayState(true);
        }
        Log.i(TAG, "start setDisplayState(true): " + this.mDisplay);
    }

    public void stop() {
        VirtualDisplay virtualDisplay = this.mDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.setDisplayState(false);
        }
        Log.i(TAG, "start setDisplayState(false): " + this.mDisplay);
    }

    public void unInit() {
        this.mDisplay = null;
        this.mDisplayId = 0;
    }

    private boolean isCN() {
        return "zh".equals(Locale.getDefault().getLanguage()) && "CN".equals(Locale.getDefault().getCountry());
    }

    public String[] getNaviAppInfo() {
        String recordValue = this.mProvider.getRecordValue(SysProviderOpt.SET_NavPackageName_KEY);
        String recordValue2 = this.mProvider.getRecordValue(SysProviderOpt.SET_NavClassName_KEY);
        if ("com.google.android.apps.maps".equals(recordValue) && isCN()) {
            recordValue = "";
            recordValue2 = "";
        }
        if ("com.autonavi.amapauto".equals(recordValue)) {
            recordValue2 = "com.autonavi.amapauto.MainMapActivity";
        }
        return new String[]{recordValue, recordValue2};
    }

    private boolean filter(String str) {
        return str.contains("com.nng.igo") || str.contains("com.waze");
    }

    public boolean isGoogleMap() {
        String[] naviAppInfo = getNaviAppInfo();
        if (!TextUtils.isEmpty(naviAppInfo[0])) {
            String str = naviAppInfo[0];
            Log.i(TAG, "getNaviToVirtualDisplay PackageName: " + str);
            if ("com.google.android.apps.maps".equals(str) && "com.google.android.apps.maps".equals(EventUtils.getTopPackageName(this.mContext))) {
                return true;
            }
        }
        return false;
    }

    public List<ActivityTaskManager.RootTaskInfo> getAllRootTaskInfo() throws RemoteException {
        return ActivityManager.getService().getAllRootTaskInfos();
    }

    public void startToVirtualDisplay() {
        Log.i(TAG, "startToVirtualDisplay: mDisplayId = " + this.mDisplayId);
        if (this.mContext == null || this.mDisplayId == 0) {
            return;
        }
        try {
            String str = getNaviAppInfo()[0];
            int i = this.mDisplayId;
            Log.i(TAG, "startToVirtualDisplay: displayId = " + i);
            if (Build.VERSION.SDK_INT <= 29) {
                return;
            }
            for (ActivityTaskManager.RootTaskInfo rootTaskInfo : getAllRootTaskInfo()) {
                if (rootTaskInfo.displayId == i && rootTaskInfo.topActivityInfo != null && !str.equals(rootTaskInfo.topActivityInfo.packageName) && !"com.szchoiceway.eventcenter.TestDisplayActivity".equals(rootTaskInfo.topActivityInfo.getComponentName().getClassName())) {
                    Log.i(TAG, "startToVirtualDisplay: removeTask...");
                    ActivityTaskManager.getService().removeTask(rootTaskInfo.taskId);
                }
                if (rootTaskInfo.topActivityInfo != null && (str.equals(rootTaskInfo.topActivityInfo.packageName) || "com.android.permissioncontroller".contains(rootTaskInfo.topActivity.getPackageName()))) {
                    Log.i(TAG, "startToVirtualDisplay: packageName = " + rootTaskInfo.topActivityInfo.packageName);
                    Log.i(TAG, "startToVirtualDisplay: ClassName = " + rootTaskInfo.topActivity.getClassName());
                    Log.i(TAG, "startToVirtualDisplay: taskInfo.displayId = " + rootTaskInfo.displayId);
                    if (rootTaskInfo.displayId == i || rootTaskInfo.displayId != 0) {
                        return;
                    }
                    ActivityTaskManager.getService().moveRootTaskToDisplay(rootTaskInfo.taskId, i);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getAvmVirtualDisplayID() {
        int displayId;
        try {
            for (Display display : ((DisplayManager) this.mContext.getSystemService("display")).getDisplays()) {
                Log.i(TAG, "getAvmVirtualDisplayID display: " + display);
                if ("zxwAvmVirtualDisplay".equals(display.getName())) {
                    displayId = display.getDisplayId();
                    Log.i(TAG, "getAvmVirtualDisplayID: displayId = " + displayId);
                    return displayId;
                }
            }
            displayId = 0;
            Log.i(TAG, "getAvmVirtualDisplayID: displayId = " + displayId);
            return displayId;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
