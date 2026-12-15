package com.szchoiceway.camera;

import android.hardware.Camera;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CameraManager {
    private static final String TAG = "CameraManager";
    private Camera camera;
    private int iBackCamType;
    private SurfaceHolder surfaceHolder;
    private SurfaceView surfaceView;
    int mWidth = 0;
    int mHeight = 0;

    public CameraManager(SurfaceView surfaceView, int BackCamType) {
        this.iBackCamType = 1;
        this.iBackCamType = BackCamType;
        SurfaceHolder holder = surfaceView.getHolder();
        this.surfaceHolder = holder;
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.szchoiceway.camera.CameraManager.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder2) {
                Log.i("camera", "surface destroyed.");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder2) {
                Log.i("camera", "surface surfaceCreated");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder2, int format, int width, int height) {
                Log.i("camera", "surface changed.");
            }
        });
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

    public boolean openCamera(int signal) {
        synchronized (this) {
            try {
                try {
                    if (this.iBackCamType == 0) {
                        this.camera = Camera.open(1);
                    } else {
                        this.camera = Camera.open(0);
                    }
                    List<Camera.Size> supportedPreviewSizes = this.camera.getParameters().getSupportedPreviewSizes();
                    for (int i = 0; i < supportedPreviewSizes.size(); i++) {
                        int i2 = supportedPreviewSizes.get(i).width;
                        int i3 = supportedPreviewSizes.get(i).height;
                        if (i2 > this.mWidth) {
                            this.mWidth = i2;
                        }
                        if (i3 > this.mHeight) {
                            this.mHeight = i3;
                        }
                    }
                    if (this.iBackCamType == 0) {
                        this.mWidth = 800;
                        this.mHeight = 480;
                    } else if (signal == 1 || signal == 2) {
                        this.mWidth = 720;
                        this.mHeight = 480;
                    } else {
                        this.mWidth = EventUtils.CARTYPE_RONGWEIW5_HI;
                        this.mHeight = 720;
                    }
                    Log.i(TAG, "openCamera: " + this.mWidth + "  |  " + this.mHeight);
                    Camera.Parameters parameters = this.camera.getParameters();
                    parameters.setPreviewSize(this.mWidth, this.mHeight);
                    parameters.setPictureFormat(256);
                    parameters.setPictureSize(this.mWidth, this.mHeight);
                    this.camera.setParameters(parameters);
                    try {
                        this.camera.stopPreview();
                        this.camera.startPreview();
                        this.camera.setPreviewDisplay(this.surfaceHolder);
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
}
