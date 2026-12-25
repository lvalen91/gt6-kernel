package com.szchoiceway.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class CameraManager {
    private static final String TAG = "CameraManager";
    private Camera camera;
    private int iBackCamType;
    private int mCanType;
    private Context mContext;
    private int mCustomerType;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private SurfaceView mTextureView;
    private int mUINumber;
    private SurfaceHolder surfaceHolder;
    private SurfaceView surfaceView;
    int mWidth = 0;
    int mHeight = 0;

    public CameraManager(Context context, SurfaceView surfaceView, int i, int i2, int i3, int i4) {
        this.iBackCamType = 1;
        this.mCustomerType = 0;
        this.mUINumber = 0;
        this.mCanType = 0;
        this.mContext = context;
        this.iBackCamType = i;
        this.mCustomerType = i2;
        this.mUINumber = i3;
        this.mCanType = i4;
        if (i == 0 && i2 == 13) {
            this.iBackCamType = 1;
        }
        Log.i(TAG, "CameraManager: mTextureView = " + surfaceView);
        this.mTextureView = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        this.surfaceHolder = holder;
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.szchoiceway.camera.CameraManager.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
                Log.i("camera", "surface changed.");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                Log.i("camera", "surface surfaceCreated");
                if (EventApp.bOpenPr2000New) {
                    CameraUtils.setSurface(surfaceHolder.getSurface(), 0);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                Log.i("camera", "surface destroyed.");
                if (EventApp.bOpenPr2000New) {
                    CameraUtils.deleteSurface(0);
                }
            }
        });
    }

    private int checkCamera() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        Log.e(TAG, "cameraCount: " + numberOfCameras);
        int i = -1;
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == 0) {
                i = i2;
            }
        }
        return i;
    }

    public static String getDate() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = calendar.get(12);
        String str = "" + i + (i2 + 1) + i3 + calendar.get(10) + i4 + calendar.get(13);
        Log.d(TAG, "date:" + str);
        return str;
    }

    public void closeCamera() {
        synchronized (this) {
            Camera camera = this.camera;
            if (camera != null) {
                camera.setPreviewCallback(null);
                this.camera.stopPreview();
                this.camera.release();
                this.camera = null;
                Log.d(TAG, "closeCamera");
            }
        }
    }

    public void mirrorLeftRight(boolean z) {
        CameraUtils.setCameraLeftRightMirror(z);
    }

    public void mirrorUpDown(boolean z) {
        SurfaceView surfaceView = this.mTextureView;
        if (surfaceView != null) {
            surfaceView.setScaleY(z ? -1.0f : 1.0f);
        }
    }

    public boolean openCamera(int i) {
        int i2;
        synchronized (this) {
            try {
                try {
                    if (this.iBackCamType == 0 || (i2 = this.mUINumber) == 44 || i2 == 138) {
                        this.camera = Camera.open(1);
                    } else {
                        this.camera = Camera.open(0);
                    }
                    if (this.iBackCamType == 0) {
                        this.mWidth = 800;
                        this.mHeight = 480;
                    } else if (i == 1) {
                        this.mWidth = 720;
                        this.mHeight = 480;
                    } else if (i == 2) {
                        this.mWidth = 720;
                        this.mHeight = 576;
                    } else {
                        this.mWidth = EventUtils.CARTYPE_RONGWEIW5_HI;
                        this.mHeight = 720;
                    }
                    Log.i(TAG, "openCamera: " + this.mWidth + "  |  " + this.mHeight);
                    Camera.Parameters parameters = this.camera.getParameters();
                    int i3 = this.mUINumber;
                    if (i3 != 44 && i3 != 138) {
                        parameters.setPreviewSize(this.mWidth, this.mHeight);
                    }
                    parameters.setPictureFormat(256);
                    if (this.iBackCamType != 0 && i == 2) {
                        this.mWidth = 720;
                        this.mHeight = 480;
                    }
                    int i4 = this.mUINumber;
                    if (i4 != 44 && i4 != 138) {
                        parameters.setPictureSize(this.mWidth, this.mHeight);
                    }
                    this.camera.setParameters(parameters);
                    if (this.mCanType == 341 && this.iBackCamType == 0) {
                        this.camera.setDisplayOrientation(270);
                    }
                    try {
                        this.camera.stopPreview();
                        this.camera.startPreview();
                        if (this.mSurface == null && this.mSurfaceTexture != null) {
                            this.mSurface = new Surface(this.mSurfaceTexture);
                        }
                        Surface surface = this.mSurface;
                        if (surface != null) {
                            this.camera.setPreviewSurface(surface);
                        }
                    } catch (IOException e) {
                        Log.e("camera", "preview failed.");
                        e.printStackTrace();
                    }
                    Log.d(TAG, "openCamera");
                } catch (Exception e2) {
                    Log.e("camera", "open camera error!");
                    e2.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.surfaceHolder = surfaceHolder;
    }
}
