package com.szchoiceway.camera;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class CameraUtils {
    public static final int CCAM_MIPI_DEV_ALL = -1;
    public static final int CCAM_MIPI_DEV_LT6911 = 2;
    public static final int CCAM_MIPI_DEV_MAX = 3;
    public static final int CCAM_MIPI_DEV_PR2000 = 1;
    public static final int CCAM_MIPI_DEV_XS9922B = 0;

    public static native void adjustColors(int i, int i2, float f, float f2, float f3, float f4);

    public static native void closeCamera();

    public static native void deleteSurface(int i);

    public static native int getFrameCount(int i);

    public static native int openCamera(int i);

    public static native void setCameraLeftRightMirror(boolean z);

    public static native void setDataCallBack(CameraCallBack cameraCallBack);

    public static native void setSensorOutputFmt(int i);

    public static native void setSurface(Surface surface, int i);

    static {
        System.loadLibrary("camera_utils");
    }
}
