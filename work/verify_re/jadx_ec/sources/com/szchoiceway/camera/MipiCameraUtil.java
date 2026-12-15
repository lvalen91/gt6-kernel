package com.szchoiceway.camera;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;

/* JADX INFO: loaded from: classes.dex */
public class MipiCameraUtil {
    private static final int HANDLER_CLOSE_CAMERA = 101;
    private static final int HANDLER_OPEN_CAMERA = 100;
    private static final String TAG = "MipiCameraUtil";
    private static final Object mCameraNativeObject = new Object();
    private static MipiCameraUtil mUtil;
    private EventService mContext;
    private Handler mHandler;
    private onOpenCameraStatusChangedListener mStatusListener;
    private int mBackCamType = 1;
    private boolean mShowBackcar = false;
    private Surface mSurfaceNew = null;
    private Surface mSurfaceOld = null;
    private int mSurfaceIndexOld = 0;
    private int mCameraChannelOld = 0;
    private boolean mIsOpenNativeCamera = false;
    private int mCameraStatus = -1;

    public interface onOpenCameraStatusChangedListener {
        void onOpenCameraStatusChanged(int i);
    }

    public MipiCameraUtil() {
        new Thread(new Runnable() { // from class: com.szchoiceway.camera.MipiCameraUtil$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m7lambda$new$1$comszchoicewaycameraMipiCameraUtil();
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$new$1$com-szchoiceway-camera-MipiCameraUtil, reason: not valid java name */
    public /* synthetic */ void m7lambda$new$1$comszchoicewaycameraMipiCameraUtil() {
        Looper.prepare();
        this.mHandler = new Handler(new Handler.Callback() { // from class: com.szchoiceway.camera.MipiCameraUtil$$ExternalSyntheticLambda0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f$0.m6lambda$new$0$comszchoicewaycameraMipiCameraUtil(message);
            }
        });
        Looper.loop();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-szchoiceway-camera-MipiCameraUtil, reason: not valid java name */
    public /* synthetic */ boolean m6lambda$new$0$comszchoicewaycameraMipiCameraUtil(Message message) {
        int i = message.what;
        if (i == 100) {
            Log.d(TAG, "**********HANDLER_OPEN_CAMERA******************************************************");
            Bundle data = message.getData();
            open((Surface) data.getParcelable("surface"), data.getInt("surfaceIndex", 0), data.getInt("cameraId", 0), data.getInt("cameraChannel", 0));
        } else if (i == 101) {
            Log.d(TAG, "##########HANDLER_CLOSE_CAMERA####################################################");
            Bundle data2 = message.getData();
            close(data2.getInt("surfaceIndex", 0), data2.getInt("cameraChannel", 0));
        }
        return false;
    }

    public void init(EventService eventService, int i) {
        this.mContext = eventService;
        this.mBackCamType = i;
    }

    public static MipiCameraUtil getInstance() {
        if (mUtil == null) {
            mUtil = new MipiCameraUtil();
        }
        return mUtil;
    }

    public void openCamera(Surface surface, int i, int i2, int i3) {
        this.mHandler.removeMessages(100);
        this.mHandler.removeMessages(101);
        Log.d(TAG, "openCamera");
        Bundle bundle = new Bundle();
        bundle.putParcelable("surface", surface);
        bundle.putInt("surfaceIndex", i);
        bundle.putInt("cameraId", i2);
        bundle.putInt("cameraChannel", i3);
        Message message = new Message();
        message.what = 100;
        message.setData(bundle);
        this.mHandler.sendMessage(message);
    }

    public void closeCamera(int i, int i2) {
        this.mHandler.removeMessages(101);
        Bundle bundle = new Bundle();
        bundle.putInt("surfaceIndex", i);
        bundle.putInt("cameraChannel", i2);
        Message message = new Message();
        message.what = 101;
        message.setData(bundle);
        this.mHandler.sendMessage(message);
    }

    public void open(Surface surface, int i, int i2, int i3) {
        EventService eventService;
        synchronized (mCameraNativeObject) {
            Log.i(TAG, "openCamera surface: " + surface + ", surfaceIndex: " + i + ", cameraId: " + i2 + ", CameraChannel: " + i3);
            if (surface == null) {
                return;
            }
            Log.i(TAG, "openCamera mShowBackcar: " + this.mShowBackcar + ", mBackCamType: " + this.mBackCamType);
            boolean z = this.mShowBackcar;
            if ((z || i3 != 0) && (!z || i3 == 0)) {
                Log.i(TAG, "openCamera mIsOpenNativeCamera: " + this.mIsOpenNativeCamera);
                if (this.mIsOpenNativeCamera) {
                    Log.i(TAG, "openCamera closeCamera mSurfaceIndexOld: " + this.mSurfaceIndexOld + ", CameraChannel: " + i3);
                    close(this.mSurfaceIndexOld, this.mCameraChannelOld);
                }
                this.mCameraStatus = -1;
                this.mIsOpenNativeCamera = true;
                if (EventApp.mLT8918Status && (eventService = this.mContext) != null && eventService.getBackcarEvt() != null && (i3 == 6 || ((i3 == 0 && this.mBackCamType == 0) || (i3 == 2 && this.mBackCamType == 0)))) {
                    this.mContext.getBackcarEvt().setLT8918State();
                }
                if (EventApp.mLT8918Status && (i3 == 6 || ((i3 == 0 && this.mBackCamType == 0) || (i3 == 2 && this.mBackCamType == 0)))) {
                    CameraUtils.setSensorOutputFmt(1);
                }
                CameraUtils.setSurface(surface, i);
                this.mCameraStatus = CameraUtils.openCamera(i2);
                this.mSurfaceOld = surface;
                this.mSurfaceIndexOld = i;
                this.mCameraChannelOld = i3;
                Log.i(TAG, "openCamera mCameraStatus: " + this.mCameraStatus);
                onOpenCameraStatusChangedListener onopencamerastatuschangedlistener = this.mStatusListener;
                if (onopencamerastatuschangedlistener != null && i3 == 0) {
                    onopencamerastatuschangedlistener.onOpenCameraStatusChanged(this.mCameraStatus);
                }
            }
        }
    }

    public void close(int i, int i2) {
        synchronized (mCameraNativeObject) {
            Log.i(TAG, "closeCamera surfaceIndex: " + i + ", mSurfaceIndexOld: " + this.mSurfaceIndexOld + ", CameraChannel: " + i2 + ", mCameraChannelOld: " + this.mCameraChannelOld);
            if (this.mSurfaceIndexOld == i && this.mCameraChannelOld == i2) {
                Log.i(TAG, "start closeCamera");
                CameraUtils.closeCamera();
                Log.i(TAG, "end closeCamera");
                CameraUtils.deleteSurface(i);
                this.mIsOpenNativeCamera = false;
                this.mCameraStatus = -1;
            }
        }
    }

    public int getFrameCount(int i) {
        int frameCount = CameraUtils.getFrameCount(i);
        Log.i(TAG, "getFrameCount index: " + i + ", count: " + frameCount);
        return frameCount;
    }

    public int getOpenCameraStatusChanged(int i) {
        Log.i(TAG, "getOpenCameraStatusChanged mCameraStatus: " + this.mCameraStatus + ", CameraChannel: " + i);
        if (this.mCameraChannelOld == i) {
            return this.mCameraStatus;
        }
        return -1;
    }

    public void onShowBackcar(boolean z) {
        Log.i(TAG, "onShowBackcar show: " + z);
        this.mShowBackcar = z;
    }

    public void openCameraStatusListener(onOpenCameraStatusChangedListener onopencamerastatuschangedlistener) {
        this.mStatusListener = onopencamerastatuschangedlistener;
    }
}
