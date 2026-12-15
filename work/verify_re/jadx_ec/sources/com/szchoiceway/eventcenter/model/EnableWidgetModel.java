package com.szchoiceway.eventcenter.model;

import android.content.Context;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class EnableWidgetModel {
    public static final String TAG = "EnableWidgetModel";
    private static EnableWidgetModel instance;
    private Context mContext;
    protected int mCustomerType = 0;
    public int mUINumber;

    public static EnableWidgetModel getInstance() {
        if (instance == null) {
            synchronized (EnableWidgetModel.class) {
                if (instance == null) {
                    instance = new EnableWidgetModel();
                }
            }
        }
        return instance;
    }

    public void init(Context context, int i, int i2) {
        this.mContext = context;
        this.mCustomerType = i;
        this.mUINumber = i2;
        initdisableWidget();
    }

    private void initdisableWidget() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.model.EnableWidgetModel.1
            @Override // java.lang.Runnable
            public void run() {
                if (EnableWidgetModel.this.mCustomerType == 4 || EnableWidgetModel.this.mCustomerType == 61) {
                    EnableWidgetModel.this.onEnableYimiWidget(false);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 66) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(false);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 54) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(false);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 58) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(false);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 53) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(false);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 63) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(false);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 2) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(false);
                    EnableWidgetModel.this.onEnableKspWidget(true);
                    return;
                }
                if (EnableWidgetModel.this.mCustomerType == 5) {
                    EnableWidgetModel.this.onEnableYimiWidget(true);
                    EnableWidgetModel.this.onEnableJyWidget(true);
                    EnableWidgetModel.this.onEnableZMWidget(true);
                    EnableWidgetModel.this.onEnableJlyWidget(true);
                    EnableWidgetModel.this.onEnableSiyiWidget(true);
                    EnableWidgetModel.this.onEnableZstWidget(true);
                    EnableWidgetModel.this.onEnableCkWidget(true);
                    EnableWidgetModel.this.onEnableKspWidget(false);
                    return;
                }
                EnableWidgetModel.this.onEnableYimiWidget(true);
                EnableWidgetModel.this.onEnableJyWidget(true);
                EnableWidgetModel.this.onEnableZMWidget(true);
                EnableWidgetModel.this.onEnableJlyWidget(true);
                EnableWidgetModel.this.onEnableSiyiWidget(true);
                EnableWidgetModel.this.onEnableZstWidget(true);
                EnableWidgetModel.this.onEnableCkWidget(true);
                EnableWidgetModel.this.onEnableKspWidget(true);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableYimiWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_yimi_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableJyWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_jy_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableZMWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_zm_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableJlyWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_jly_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableSiyiWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_siyi_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableZstWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_zst_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableCkWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_ck_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnableKspWidget(boolean z) {
        try {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.Widget_ksp_pkg_cls_key);
            if (stringArray == null || stringArray.length <= 0) {
                return;
            }
            for (String str : stringArray) {
                String[] strArrSplit = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                EventUtils.displayIcon(z, strArrSplit[0], strArrSplit[1], this.mContext);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
