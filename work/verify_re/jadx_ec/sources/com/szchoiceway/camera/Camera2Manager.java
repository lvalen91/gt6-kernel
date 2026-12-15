package com.szchoiceway.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Camera2Manager {
    private static final String TAG = "Camera2Manager";
    private CameraCaptureSession mCameraCaptureSession;
    private CameraCaptureSession.CaptureCallback mCameraCaptureSessionCaptureCallback;
    private CameraCaptureSession.StateCallback mCameraCaptureSessionStateCallback;
    private CameraDevice mCameraDevice;
    private CameraDevice.StateCallback mCameraDeviceStateCallback;
    private android.hardware.camera2.CameraManager mCameraManager;
    private TextureView mCameraPreview;
    private CaptureRequest.Builder mCaptureRequest;
    private Handler mChildHandler;
    private Context mContext;
    private String mCurrentCameraId;
    private Size mCurrentSelectSize;
    private Surface mSurface;

    public Camera2Manager(Context context, TextureView textureView) {
        this.mContext = context;
        this.mCameraPreview = textureView;
    }

    public void initCamera() {
        initChildThread();
        initCameraManager();
        initSelectCamera();
        initHandlerMatchingSize();
        initCameraDeviceStateCallbackListener();
        initCameraCaptureSessionStateCallbackListener();
        initCameraCaptureSessionCaptureCallbackListener();
    }

    private void initChildThread() {
        HandlerThread handlerThread = new HandlerThread("BackcarCamera");
        handlerThread.start();
        this.mChildHandler = new Handler(handlerThread.getLooper());
    }

    private void initCameraManager() {
        this.mCameraManager = (android.hardware.camera2.CameraManager) this.mContext.getSystemService("camera");
    }

    private void initSelectCamera() {
        try {
            for (String str : this.mCameraManager.getCameraIdList()) {
                if (((Integer) this.mCameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    this.mCurrentCameraId = str;
                    break;
                }
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "initSelectCamera: " + this.mCurrentCameraId);
    }

    private void initHandlerMatchingSize() {
        try {
            Size[] outputSizes = ((StreamConfigurationMap) this.mCameraManager.getCameraCharacteristics(this.mCurrentCameraId).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(256);
            DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
            Log.e(TAG, "当前屏幕密度宽度=" + displayMetrics.widthPixels + "高度=" + displayMetrics.heightPixels);
            for (Size size : outputSizes) {
                if (this.mCurrentSelectSize != null) {
                    if (size.getWidth() > this.mCurrentSelectSize.getWidth()) {
                        this.mCurrentSelectSize = size;
                    }
                } else {
                    this.mCurrentSelectSize = size;
                }
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
        Log.e(TAG, "当前预览宽度=" + this.mCurrentSelectSize.getWidth() + "高度=" + this.mCurrentSelectSize.getHeight());
    }

    private void initCameraDeviceStateCallbackListener() {
        this.mCameraDeviceStateCallback = new CameraDevice.StateCallback() { // from class: com.szchoiceway.camera.Camera2Manager.1
            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice cameraDevice, int i) {
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice cameraDevice) {
                Log.i(Camera2Manager.TAG, "onOpened: ");
                Camera2Manager.this.mCameraDevice = cameraDevice;
                try {
                    SurfaceTexture surfaceTexture = Camera2Manager.this.mCameraPreview.getSurfaceTexture();
                    surfaceTexture.setDefaultBufferSize(Camera2Manager.this.mCurrentSelectSize.getWidth(), Camera2Manager.this.mCurrentSelectSize.getHeight());
                    Camera2Manager.this.mSurface = new Surface(surfaceTexture);
                    Camera2Manager camera2Manager = Camera2Manager.this;
                    camera2Manager.mCaptureRequest = camera2Manager.mCameraDevice.createCaptureRequest(1);
                    Camera2Manager.this.mCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    Camera2Manager.this.mCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 2);
                    Camera2Manager.this.mCaptureRequest.addTarget(Camera2Manager.this.mSurface);
                    Camera2Manager.this.mCameraDevice.createCaptureSession(Arrays.asList(Camera2Manager.this.mSurface), Camera2Manager.this.mCameraCaptureSessionStateCallback, Camera2Manager.this.mChildHandler);
                } catch (CameraAccessException e) {
                    e.printStackTrace();
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice cameraDevice) {
                Log.i(Camera2Manager.TAG, "onDisconnected: ");
            }
        };
    }

    private void initCameraCaptureSessionStateCallbackListener() {
        this.mCameraCaptureSessionStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.szchoiceway.camera.Camera2Manager.2
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                Camera2Manager.this.mCameraCaptureSession = cameraCaptureSession;
                Camera2Manager.this.startPreview();
            }
        };
    }

    private void initCameraCaptureSessionCaptureCallbackListener() {
        this.mCameraCaptureSessionCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: com.szchoiceway.camera.Camera2Manager.3
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                Log.i(Camera2Manager.TAG, "onCaptureFailed: ");
            }
        };
    }

    public void openCamera() {
        try {
            String str = this.mCurrentCameraId;
            if (str != null) {
                this.mCameraManager.openCamera(str, this.mCameraDeviceStateCallback, this.mChildHandler);
            }
            Log.i(TAG, "openCamera: ");
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    public void startPreview() {
        try {
            Log.i(TAG, "startPreview: ");
            this.mCameraCaptureSession.setRepeatingRequest(this.mCaptureRequest.build(), this.mCameraCaptureSessionCaptureCallback, this.mChildHandler);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    public void stopPreview() {
        try {
            CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    public void releaseCamera() {
        if (this.mCameraCaptureSession != null) {
            stopPreview();
            try {
                this.mCameraCaptureSession.abortCaptures();
            } catch (CameraAccessException e) {
                e.printStackTrace();
            }
            this.mCameraCaptureSession.close();
            this.mCameraCaptureSession = null;
        }
        CaptureRequest.Builder builder = this.mCaptureRequest;
        if (builder != null) {
            builder.removeTarget(this.mSurface);
            this.mCaptureRequest = null;
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        TextureView textureView = this.mCameraPreview;
        if (textureView != null && textureView.getSurfaceTexture() != null) {
            this.mCameraPreview.getSurfaceTextureListener().onSurfaceTextureDestroyed(this.mCameraPreview.getSurfaceTexture());
        }
        this.mCameraDeviceStateCallback = null;
        this.mCameraCaptureSessionStateCallback = null;
        this.mCameraCaptureSessionCaptureCallback = null;
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
        this.mCameraManager = null;
        Handler handler = this.mChildHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mChildHandler = null;
        }
    }

    public void mirrorLeftRight(boolean z) {
        TextureView textureView = this.mCameraPreview;
        if (textureView != null) {
            textureView.setScaleX(z ? -1.0f : 1.0f);
        }
    }

    public void mirrorUpDown(boolean z) {
        TextureView textureView = this.mCameraPreview;
        if (textureView != null) {
            textureView.setScaleY(z ? -1.0f : 1.0f);
        }
    }
}
