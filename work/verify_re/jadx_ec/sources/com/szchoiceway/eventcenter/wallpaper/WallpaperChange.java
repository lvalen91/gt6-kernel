package com.szchoiceway.eventcenter.wallpaper;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Log;
import com.szchoiceway.canbus.TestActivity;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.ShareUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class WallpaperChange {
    private static String TAG = "WallpaperChange";
    private EventApp mApp;
    private EventService mContext;
    private boolean mNightMode;
    private WallpaperManager mWallpaperManager;
    private WallpaperInfo mWallpaperlnfo = null;
    private String strDefault = "no_pkg";
    private String mLiveWallpaperPkg = "no_pkg";
    private boolean isSetWallpaper = false;
    private boolean bLampChangeWallpaper = false;
    private int iHomePage = -1;
    boolean bWallpaperChanged = true;

    public WallpaperChange(EventService eventService) {
        this.mApp = null;
        this.mWallpaperManager = null;
        Log.i(TAG, "WallpaperChange: ");
        this.mContext = eventService;
        this.mApp = (EventApp) eventService.getApplicationContext();
        this.mNightMode = (this.mContext.getResources().getConfiguration().uiMode & 48) == 32;
        if (this.mWallpaperManager == null) {
            this.mWallpaperManager = WallpaperManager.getInstance(this.mContext.getApplicationContext());
        }
    }

    public void setWallpaper(String str) {
        if (this.isSetWallpaper) {
            return;
        }
        boolean recordBoolean = this.mContext.getSysProviderOpt().getRecordBoolean(SysProviderOpt.SYS_RESTORE_BACKGROUD_KEY, true);
        Log.e("WallpaperManager", "bRestoreBackgroud=" + recordBoolean);
        if (recordBoolean) {
            new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.wallpaper.WallpaperChange.1
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap defaultPage1Bitmp;
                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(WallpaperChange.this.mContext.getApplicationContext());
                    int recordInteger = WallpaperChange.this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 0);
                    Log.e("WallpaperManager", "setPage=" + recordInteger);
                    if (recordInteger == 1) {
                        WallpaperChange wallpaperChange = WallpaperChange.this;
                        defaultPage1Bitmp = wallpaperChange.getDefaultPage2Bitmp(wallpaperChange.mNightMode);
                    } else {
                        WallpaperChange wallpaperChange2 = WallpaperChange.this;
                        defaultPage1Bitmp = wallpaperChange2.getDefaultPage1Bitmp(wallpaperChange2.mNightMode);
                    }
                    if (WallpaperChange.this.mApp.isHorizontal()) {
                        WallpaperChange wallpaperChange3 = WallpaperChange.this;
                        defaultPage1Bitmp = wallpaperChange3.getDefaultPage2Bitmp(wallpaperChange3.mNightMode);
                    }
                    if (defaultPage1Bitmp == null) {
                        try {
                            WallpaperChange wallpaperChange4 = WallpaperChange.this;
                            defaultPage1Bitmp = wallpaperChange4.getDefaultPage1Bitmp(wallpaperChange4.mNightMode);
                        } catch (Exception unused) {
                        }
                    }
                    WallpaperChange.this.setChangeWallpaper(defaultPage1Bitmp);
                    Log.i(WallpaperChange.TAG, "setWallpaper bitmap = " + defaultPage1Bitmp);
                    WallpaperChange.this.mContext.getSysProviderOpt().updateRecord(SysProviderOpt.SYS_RESTORE_BACKGROUD_KEY, "0");
                    if (defaultPage1Bitmp == null) {
                        try {
                            if (recordInteger == 1) {
                                wallpaperManager.setResource(R.drawable.bk);
                            } else {
                                wallpaperManager.setResource(R.drawable.beijing_4);
                            }
                        } catch (IOException unused2) {
                        }
                    }
                }
            }).start();
            this.isSetWallpaper = true;
        }
    }

    public Bitmap getDefaultPage2Bitmp(boolean z) {
        return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.bk);
    }

    public Bitmap getDefaultPage1Bitmp(boolean z) {
        if (this.mContext.getCustomerType() == 61) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.wyd_beijing_6);
        }
        if (this.mContext.getCustomerType() == 5) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ksp_beijing);
        }
        if (this.mContext.getCustomerType() == 58) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.jly_beijing);
        }
        if (this.mContext.getCustomerType() == 53) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.siyi_beijing);
        }
        if (this.mContext.getCustomerType() == 52) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.kld_beijing);
        }
        if (this.mContext.getCustomerType() == 63) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.zst_beijing);
        }
        if (this.mContext.getCustomerType() == 13 && this.mApp.isHorizontal()) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.chwy_beijing);
        }
        if (this.mContext.getCustomerType() == 54) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.bk);
        }
        Log.e(TAG, "getDefaultPage1Bitmp: enter else " + this.mContext.getCustomerType());
        return BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.beijing_4);
    }

    public void setWallpaperHomeStyleChange(final int i) {
        if (this.mApp.isHorizontal()) {
            return;
        }
        if (this.mContext.getCustomerType() != 53 || this.mContext.getUINumber() == 72) {
            new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.wallpaper.WallpaperChange.2
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap defaultPage1Bitmp;
                    WallpaperChange wallpaperChange = WallpaperChange.this;
                    wallpaperChange.mNightMode = (wallpaperChange.mContext.getResources().getConfiguration().uiMode & 48) == 32;
                    WallpaperChange.this.bWallpaperChanged = false;
                    if (i == 1) {
                        WallpaperChange wallpaperChange2 = WallpaperChange.this;
                        defaultPage1Bitmp = wallpaperChange2.getDefaultPage2Bitmp(wallpaperChange2.mNightMode);
                    } else {
                        WallpaperChange wallpaperChange3 = WallpaperChange.this;
                        defaultPage1Bitmp = wallpaperChange3.getDefaultPage1Bitmp(wallpaperChange3.mNightMode);
                    }
                    if (defaultPage1Bitmp == null) {
                        try {
                            WallpaperChange wallpaperChange4 = WallpaperChange.this;
                            defaultPage1Bitmp = wallpaperChange4.getDefaultPage1Bitmp(wallpaperChange4.mNightMode);
                        } catch (Exception unused) {
                        }
                    }
                    WallpaperChange.this.setChangeWallpaper(defaultPage1Bitmp);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeWallpaper(final Bitmap bitmap) {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.wallpaper.WallpaperChange.3
            @Override // java.lang.Runnable
            public void run() {
                Log.i(WallpaperChange.TAG, "setChangeWallpaper setWallpaper bitmap = " + bitmap);
                if (bitmap == null) {
                    return;
                }
                try {
                    WallpaperManager.getInstance(WallpaperChange.this.mContext.getApplicationContext()).setBitmap(bitmap);
                    Log.i(WallpaperChange.TAG, "setChangeWallpaper Wallpaper set");
                } catch (IOException unused) {
                    Log.i(WallpaperChange.TAG, "setChangeWallpaper wallpaper Error.");
                }
            }
        }).start();
    }

    public void onWallpaperChanged() {
        Log.i(TAG, "onWallpaperChanged: ");
        getLiveWallpaperInfo();
    }

    /* JADX INFO: renamed from: com.szchoiceway.eventcenter.wallpaper.WallpaperChange$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WallpaperChange wallpaperChange = WallpaperChange.this;
            wallpaperChange.mNightMode = (wallpaperChange.mContext.getResources().getConfiguration().uiMode & 48) == 32;
            Log.i(WallpaperChange.TAG, "onWallpaperChanged mNightMode = " + WallpaperChange.this.mNightMode);
            if (WallpaperChange.this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 0) == 1) {
                if (TestActivity.testActivity != null) {
                    TestActivity.testActivity.finish();
                }
                WallpaperChange.this.bWallpaperChanged = true;
            } else {
                if (!WallpaperChange.this.bWallpaperChanged) {
                    WallpaperChange.this.bWallpaperChanged = true;
                    return;
                }
                Bitmap bitmap = WallpaperManager.getInstance(WallpaperChange.this.mContext.getApplicationContext()).getBitmap();
                Log.i(WallpaperChange.TAG, "onWallpaperChanged setWallpaper bitmap = " + bitmap);
                EventUtils.bmpToByteArray(bitmap, Bitmap.CompressFormat.JPEG);
                String str = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_day.jpg";
                if (WallpaperChange.this.mNightMode) {
                    String str2 = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_night.jpg";
                }
                WallpaperChange.this.saveBitmap(bitmap);
            }
        }
    }

    public Bitmap loadPage1Bitmp(boolean z) {
        String str = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_day.jpg";
        if (z) {
            str = Environment.getExternalStorageDirectory() + "/zxw/zxw_user_bk_night.jpg";
        }
        if (!new File(str).exists() || str == null) {
            return null;
        }
        return BitmapFactory.decodeFile(str);
    }

    public void saveBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        String str = this.mNightMode ? "zxw_user_bk_night.jpg" : "zxw_user_bk_day.jpg";
        try {
            String str2 = Environment.getExternalStorageDirectory() + "/zxw/";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2, str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            Log.e("saveBitMap", "saveBitmap: 图片保存到" + Environment.getExternalStorageDirectory() + "/zxw/" + str);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void getLiveWallpaperInfo() {
        Bitmap defaultPage1Bitmp;
        int recordInteger = this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_HOME_PAGE_DISPLAY, 0);
        if (EventApp.getOrientation() == 0 || recordInteger == 1) {
            return;
        }
        try {
            if (this.mWallpaperManager == null) {
                this.mWallpaperManager = WallpaperManager.getInstance(this.mContext.getApplicationContext());
            }
            WallpaperManager wallpaperManager = this.mWallpaperManager;
            if (wallpaperManager != null) {
                this.mWallpaperlnfo = wallpaperManager.getWallpaperInfo();
            }
            String string = ShareUtil.getString(ShareUtil.IS_LIVE_WALLPAPER_PKG_KEY, "");
            Log.i(TAG, "getLiveWallpaperInfo mWallpaperlnfo: " + this.mWallpaperlnfo);
            if (this.mWallpaperlnfo != null) {
                Log.i(TAG, "getLiveWallpaperInfo pkgName: " + this.mWallpaperlnfo.getPackageName() + ", ServiceName() = " + this.mWallpaperlnfo.getServiceName());
                ShareUtil.putString(ShareUtil.IS_LIVE_WALLPAPER_PKG_KEY, this.mWallpaperlnfo.getPackageName());
                ShareUtil.putString(ShareUtil.IS_LIVE_WALLPAPER_CLASS_KEY, this.mWallpaperlnfo.getServiceName());
                return;
            }
            if (string != null && string.length() > 0) {
                Log.e(TAG, "getLiveWallpaperInfo setPage = " + recordInteger);
                if (recordInteger == 1) {
                    defaultPage1Bitmp = getDefaultPage2Bitmp(this.mNightMode);
                } else {
                    defaultPage1Bitmp = getDefaultPage1Bitmp(this.mNightMode);
                }
                setChangeWallpaper(defaultPage1Bitmp);
            }
            this.mLiveWallpaperPkg = this.strDefault;
            ShareUtil.putString(ShareUtil.IS_LIVE_WALLPAPER_PKG_KEY, "");
            ShareUtil.putString(ShareUtil.IS_LIVE_WALLPAPER_CLASS_KEY, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setLiveWallpaperComponent() {
        Log.i(TAG, "setLiveWallpaperComponent: ");
        try {
            if (this.mWallpaperManager != null) {
                String string = ShareUtil.getString(ShareUtil.IS_LIVE_WALLPAPER_PKG_KEY, "");
                String string2 = ShareUtil.getString(ShareUtil.IS_LIVE_WALLPAPER_CLASS_KEY, "");
                Log.i(TAG, "setLiveWallpaperComponent pkgName: " + string + ", className = " + string2);
                this.mLiveWallpaperPkg = this.strDefault;
                if (string == null || string.length() <= 0 || string2 == null || string2.length() <= 0) {
                    return;
                }
                this.mLiveWallpaperPkg = string;
                this.mWallpaperManager.setWallpaperComponent(new ComponentName(string, string2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCurLiveWallpaperPkg() {
        return this.mLiveWallpaperPkg;
    }
}
