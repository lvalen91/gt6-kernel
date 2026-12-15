package com.szchoiceway.eventcenter.manager;

import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ResolutionManage {
    private static final String TAG = "ResolutionManage";
    private static ResolutionManage mInstance;
    private EventService mContext;
    private SysProviderOpt mProvider;
    public final int DENSITY_DPI_160 = 160;
    public final int DENSITY_DPI_240 = 240;
    public final int DENSITY_DPI_300 = EventUtils.HANDLER_CHECK_CARPLAY;
    public final int DENSITY_DPI_320 = 320;
    private int mDensityDpi = 240;

    public void init() {
    }

    public static ResolutionManage getInstance(EventService eventService) {
        if (mInstance == null) {
            synchronized (ResolutionManage.class) {
                if (mInstance == null) {
                    mInstance = new ResolutionManage(eventService);
                }
            }
        }
        return mInstance;
    }

    private ResolutionManage(EventService eventService) {
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        Log.i(TAG, "------------------");
    }

    private void setSysDensityDpi() {
        int i;
        int i2;
        int i3 = 0;
        this.mProvider.getRecordBoolean(SysProviderOpt.SYS_LANDSCAPE_KEY, false);
        String recordValue = this.mProvider.getRecordValue(SysProviderOpt.SYS_SCREEN_WIDTH_KEY);
        String recordValue2 = this.mProvider.getRecordValue(SysProviderOpt.SYS_SCREEN_HEIGHT_KEY);
        int iAbs = Math.abs(this.mProvider.getRecordInteger(SysProviderOpt.SYS_HOME_SCREEN_ROTATION_KEY, 0));
        try {
            if (iAbs == 90 || iAbs == 270) {
                int i4 = Integer.parseInt(recordValue2);
                try {
                    i2 = Integer.parseInt(recordValue);
                    i = i4;
                } catch (Exception e) {
                    e = e;
                    i = i4;
                    e.printStackTrace();
                    i2 = EventUtils.CARTYPE_TUCSON_HI;
                }
            } else {
                i = Integer.parseInt(recordValue);
                try {
                    i2 = Integer.parseInt(recordValue2);
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    i2 = EventUtils.CARTYPE_TUCSON_HI;
                }
            }
        } catch (Exception e3) {
            e = e3;
            i = 1080;
        }
        if (i > i2) {
            try {
                i3 = Integer.parseInt(SystemProperties.get("persist.sys.navigation_bar_height_landscape", "0"));
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            Log.i(TAG, "setSysDensityDpi: width = " + i + ", height = " + i2 + ", naviBarHeight = " + i3);
            if (i2 >= 1080 || (i >= 1900 && i2 >= 990)) {
                this.mDensityDpi = 320;
            } else if (i2 >= 860) {
                this.mDensityDpi = EventUtils.HANDLER_CHECK_CARPLAY;
            } else if (i2 >= 720) {
                this.mDensityDpi = 240;
            } else {
                this.mDensityDpi = 160;
            }
        } else if (i >= 1200 && i2 <= 1300) {
            this.mDensityDpi = 240;
        } else if (i >= 1080) {
            this.mDensityDpi = 320;
        } else if (i >= 720) {
            this.mDensityDpi = 240;
        } else {
            this.mDensityDpi = 160;
        }
        Log.i(TAG, "setSysDensityDpi: mDensityDpi = " + this.mDensityDpi);
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                Runtime.getRuntime().exec("wm density " + this.mDensityDpi);
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }
}
