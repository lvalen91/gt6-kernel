package com.szchoiceway.camera;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class CamerasSignalDetection {
    public static String CAMERA_CHANNEL_ATSL_AIRCONSOLE = "6";
    public static String CAMERA_CHANNEL_AUX = "6";
    public static String CAMERA_CHANNEL_BACKCAR = "0";
    public static String CAMERA_CHANNEL_CMMB = "2";
    public static String CAMERA_CHANNEL_DVD = "2";
    public static String CAMERA_CHANNEL_DVD_8836 = "1";
    public static String CAMERA_CHANNEL_DVR = "5";
    public static String CAMERA_CHANNEL_FRONT_SIGHT = "4";
    public static String CAMERA_CHANNEL_MP5 = "7";
    public static String CAMERA_CHANNEL_RIGHT_SIGHT = "3";
    public static String CAMERA_CHANNEL_TV = "2";
    private static final int MSG_CHECK_FILE = 0;
    private static final int MSG_CHECK_SIGNAL = 1;
    public static final String PATH_6753_8836_SWITCH = "/sys/touch_type/back_switch";
    public static final int SIGNAL_AHD_1080P_25HZ = 4;
    public static final int SIGNAL_AHD_720P_25HZ = 3;
    public static final int SIGNAL_NOSIGNAL = 0;
    public static final int SIGNAL_NTSC_25HZ = 1;
    public static final int SIGNAL_PAL_25HZ = 2;
    private static final String TAG = "CamerasSignalDetection";
    private static final String mFileDir = "/sys/video_state/";
    private static String mFileName;
    private OnCameraStatusChangedListener mStatusListener;
    private int mStatus = 0;
    private int mStatus_tmp = 0;
    private String mCameraChannel = CAMERA_CHANNEL_BACKCAR;
    boolean isCheckEnabled = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.camera.CamerasSignalDetection.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Throwable {
            int i = msg.what;
            if (i == 0) {
                String unused = CamerasSignalDetection.mFileName = CamerasSignalDetection.this.getFileName();
                if (CamerasSignalDetection.mFileName == null) {
                    sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                return;
            }
            if (i == 1 && CamerasSignalDetection.this.isCheckEnabled) {
                int cameraStatus = CamerasSignalDetection.this.getCameraStatus();
                if (CamerasSignalDetection.this.mStatus != cameraStatus) {
                    CamerasSignalDetection.this.mStatus = cameraStatus;
                    Log.d(CamerasSignalDetection.TAG, "mStatus: " + CamerasSignalDetection.this.mStatus);
                }
                CamerasSignalDetection.this.mStatusListener.OnCameraStatusChanged(CamerasSignalDetection.this.mStatus);
                CamerasSignalDetection.this.mHandler.sendEmptyMessageDelayed(1, 500L);
            }
        }
    };

    public interface OnCameraStatusChangedListener {
        void OnCameraStatusChanged(int status);
    }

    public CamerasSignalDetection(OnCameraStatusChangedListener listener) {
        this.mStatusListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFileName() {
        File[] fileArrListFiles = new File(mFileDir).listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                if (!file.isDirectory()) {
                    return file.getName();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCameraStatus() throws Throwable {
        File file = new File("/sys/devices/platform/soc/5c0c000.qcom,cci/5c0c000.qcom,cci:qcom,camera@0/pr2000");
        if (file.exists()) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            int i = Integer.parseInt(new BufferedReader(new InputStreamReader(fileInputStream2)).readLine());
                            try {
                                fileInputStream2.close();
                                return i;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return i;
                            }
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return 0;
                        } catch (IOException e3) {
                            e = e3;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return 0;
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return 0;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                } catch (FileNotFoundException e7) {
                    e = e7;
                } catch (IOException e8) {
                    e = e8;
                } catch (Exception e9) {
                    e = e9;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return 0;
    }

    public void startDetection() {
        this.isCheckEnabled = true;
        this.mStatus = 0;
        this.mHandler.sendEmptyMessage(1);
    }

    public void stopDetection() {
        this.isCheckEnabled = false;
        this.mStatus = 0;
        this.mHandler.removeMessages(1);
    }

    public void pauseDetectionForWhile(int ms) {
        this.mHandler.removeMessages(1);
        this.mStatus = 0;
        this.mStatusListener.OnCameraStatusChanged(0);
        this.mHandler.sendEmptyMessageDelayed(1, ms);
    }

    public boolean setCameraChannel(String channel) {
        if (mFileName == null) {
            return false;
        }
        try {
            new FileOutputStream(new File(mFileDir, mFileName)).write(channel.getBytes());
            this.mCameraChannel = channel;
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
