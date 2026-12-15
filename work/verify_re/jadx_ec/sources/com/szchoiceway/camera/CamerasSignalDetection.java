package com.szchoiceway.camera;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CamerasSignalDetection {
    public static String BCH_PATH_pr2000k = "/sys/devices/platform/soc/5c0c000.qcom,cci/5c0c000.qcom,cci:qcom,camera@0/camera_cbsh";
    public static String BCH_PATH_pr2000k_A13 = "/sys/devices/platform/soc/5c0c000.qcom,cci/5c0c000.qcom,cci:qcom,camera@1/camera_cbsh";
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
    private static String PATH_LT9211 = "/sys/lt9211/lt9211";
    public static String PATH_PR2000 = "/sys/pr2000/pr2000";
    public static final String RN6752_PATH = "/sys/devices/platform/vehicle/rn6752_mode";
    public static final int SIGNAL_AHD_1080P_25HZ = 4;
    public static final int SIGNAL_AHD_1080P_30HZ = 6;
    public static final int SIGNAL_AHD_720P_25HZ = 3;
    public static final int SIGNAL_AHD_720P_30HZ = 7;
    public static final int SIGNAL_AHD_720P_60HZ = 5;
    public static final int SIGNAL_CVBS_NTSC_25HZ = 1;
    public static final int SIGNAL_CVBS_PAL_25HZ = 2;
    public static final int SIGNAL_CVBS_PAL_60 = 8;
    public static final int SIGNAL_NOSIGNAL = 0;
    private static final String TAG = "CamerasSignalDetection";
    private static final String mFileDir = "/sys/video_state/";
    private static String mFileName;
    private static String[] videoSignal = {"0,0,0,0", "720,480,60,2", "720,576,50,2", "1280,720,25,4", "1920,1080,25,4", "1280,720,60,4", "1920,1080,30,4", "1280,720,30,4", "720,480,60,4", "1280,720,50,4", "1280,720,15,4", "1280,720,20,4", "1920,1080,15,4", "1920,1080,20,4"};
    private boolean IsLT9211Camera;
    private boolean IsXS9922BCamera;
    private int iBackCamType;
    private int iMiniFrameNum;
    private int mCustomerType;
    private OnCameraStatusChangedListener mStatusListener;
    private int mStatus = 0;
    private String mCameraChannel = CAMERA_CHANNEL_BACKCAR;
    boolean isCheckEnabled = false;
    boolean bStartOpenCamera = false;
    boolean bStartCloseCamera = false;
    private int mFrameCount = 0;
    private int mPR2000CameraChannel = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.camera.CamerasSignalDetection.1
        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            int xS9922BSignalState;
            int i = message.what;
            if (i == 0) {
                String unused = CamerasSignalDetection.mFileName = CamerasSignalDetection.this.getFileName();
                if (CamerasSignalDetection.mFileName == null) {
                    sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                return;
            }
            if (i == 1 && CamerasSignalDetection.this.isCheckEnabled && !CamerasSignalDetection.this.bStartOpenCamera && !CamerasSignalDetection.this.bStartCloseCamera) {
                if (CamerasSignalDetection.this.IsXS9922BCamera || Build.VERSION.SDK_INT > 33) {
                    if (CamerasSignalDetection.this.IsLT9211Camera) {
                        if (!CamerasSignalDetection.this.IsXS9922BCamera) {
                            if (CamerasSignalDetection.this.iBackCamType == 0) {
                                xS9922BSignalState = CamerasSignalDetection.this.getLT9211SignalState();
                            } else {
                                CamerasSignalDetection camerasSignalDetection = CamerasSignalDetection.this;
                                xS9922BSignalState = camerasSignalDetection.getXS9922BSignalState(camerasSignalDetection.mPR2000CameraChannel);
                            }
                        } else {
                            xS9922BSignalState = CamerasSignalDetection.this.getXS9922BSignalState(1);
                        }
                    } else if (CamerasSignalDetection.this.IsXS9922BCamera) {
                        xS9922BSignalState = CamerasSignalDetection.this.getXS9922BSignalState(1);
                    } else {
                        CamerasSignalDetection camerasSignalDetection2 = CamerasSignalDetection.this;
                        xS9922BSignalState = camerasSignalDetection2.getXS9922BSignalState(camerasSignalDetection2.mPR2000CameraChannel);
                    }
                } else if (CamerasSignalDetection.this.IsLT9211Camera) {
                    xS9922BSignalState = (CamerasSignalDetection.this.iBackCamType == 0 || !(CamerasSignalDetection.this.mCustomerType == 4 || CamerasSignalDetection.this.mCustomerType == 61)) ? CamerasSignalDetection.this.getLT9211SignalState() : CamerasSignalDetection.this.getSignalState();
                } else {
                    xS9922BSignalState = CamerasSignalDetection.this.getSignalState();
                }
                if (CamerasSignalDetection.this.mStatus != xS9922BSignalState) {
                    CamerasSignalDetection.this.mStatus = xS9922BSignalState;
                    Log.d(CamerasSignalDetection.TAG, "mStatus: " + CamerasSignalDetection.this.mStatus);
                }
                CamerasSignalDetection.this.mStatusListener.OnCameraStatusChanged(CamerasSignalDetection.this.mStatus);
                if (CamerasSignalDetection.this.IsXS9922BCamera || CamerasSignalDetection.this.IsLT9211Camera || Build.VERSION.SDK_INT > 33) {
                    if (!CamerasSignalDetection.this.IsLT9211Camera || CamerasSignalDetection.this.iBackCamType == 0 || (CamerasSignalDetection.this.mCustomerType != 4 && CamerasSignalDetection.this.mCustomerType != 61)) {
                        CamerasSignalDetection.this.mHandler.sendEmptyMessageDelayed(1, 1000L);
                        return;
                    } else {
                        CamerasSignalDetection.this.mHandler.sendEmptyMessageDelayed(1, 100L);
                        return;
                    }
                }
                CamerasSignalDetection.this.mHandler.sendEmptyMessageDelayed(1, 100L);
            }
        }
    };
    private String[] pr2000CameraResolution = {"0,0,0,0", "720,480,60Hz,2lane", "720,576,50Hz,2lane", "1280,720,25Hz,4lane", "1920,1080,25Hz,4lane", "1280,720,60Hz,4lane", "1920,1080,30Hz,4lane", "1280,720,30Hz,4lane", "720,480,60Hz,4lane", "1280,720,50Hz,4lane", "1280,720,15Hz,4lane", "1280,720,20Hz,4lane", "1920,1080,15Hz,4lane", "1920,1080,20Hz,4lane"};

    public interface OnCameraStatusChangedListener {
        void OnCameraStatusChanged(int i);
    }

    public CamerasSignalDetection(OnCameraStatusChangedListener onCameraStatusChangedListener, boolean z, int i, int i2, boolean z2) {
        this.IsXS9922BCamera = false;
        this.IsLT9211Camera = false;
        this.iMiniFrameNum = 0;
        this.iBackCamType = 1;
        this.mCustomerType = 0;
        this.mStatusListener = onCameraStatusChangedListener;
        this.IsXS9922BCamera = z;
        this.iBackCamType = i;
        this.mCustomerType = i2;
        this.IsLT9211Camera = z2;
        if (Build.VERSION.SDK_INT > 33) {
            this.iMiniFrameNum = 10;
        }
    }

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

    /* JADX WARN: Code duplicated, block: B:50:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public int getSignalState() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        IOException e2;
        FileNotFoundException e3;
        File file = new File(PATH_PR2000);
        int i = 0;
        if (file.exists()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            String line = new BufferedReader(new InputStreamReader(fileInputStream)).readLine();
                            if (line != null) {
                                i = Integer.parseInt(line);
                            }
                            fileInputStream.close();
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            e3.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        } catch (IOException e5) {
                            e2 = e5;
                            e2.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        } catch (Exception e6) {
                            e = e6;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (0 != 0) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e8) {
                    fileInputStream = null;
                    e3 = e8;
                } catch (IOException e9) {
                    fileInputStream = null;
                    e2 = e9;
                } catch (Exception e10) {
                    fileInputStream = null;
                    e = e10;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        fileInputStream2.close();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return i;
    }

    /* JADX INFO: Removed unreachable split cross block B:48:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.FileOutputStream] */
    public void setSignalState(String str) throws Throwable {
        Log.i(TAG, "setSignalState = " + str);
        File file = new File(PATH_PR2000);
        if (file.exists()) {
            ?? r0 = 0;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            r0 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            String strValueOf = String.valueOf(str);
                            String str2 = "write status = " + strValueOf;
                            Log.d(TAG, str2);
                            fileOutputStream4.write(strValueOf.getBytes());
                            fileOutputStream4.close();
                            r0 = str2;
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                r0 = fileOutputStream;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream2;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                r0 = fileOutputStream2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream3 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream3;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.close();
                                r0 = fileOutputStream3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r0 = fileOutputStream4;
                            if (r0 != 0) {
                                try {
                                    r0.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    public void startDetection() {
        this.isCheckEnabled = true;
        this.mStatus = 0;
        this.mFrameCount = this.iMiniFrameNum;
        this.mHandler.sendEmptyMessage(1);
        Log.d(TAG, "startDetection");
    }

    public void stopDetection() {
        this.isCheckEnabled = false;
        this.mStatus = 0;
        this.mFrameCount = this.iMiniFrameNum;
        this.mHandler.removeMessages(1);
    }

    public void pauseDetectionForWhile(int i) {
        this.mHandler.removeMessages(1);
        this.mStatus = 0;
        this.mStatusListener.OnCameraStatusChanged(0);
        this.mHandler.sendEmptyMessageDelayed(1, i);
    }

    public boolean setCameraChannel(String str) {
        if (mFileName == null) {
            return false;
        }
        try {
            new FileOutputStream(new File(mFileDir, mFileName)).write(str.getBytes());
            this.mCameraChannel = str;
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void SetCon_bri_hue(long j) {
        try {
            File file = new File(BCH_PATH_pr2000k);
            if (Build.VERSION.SDK_INT >= 31) {
                SystemProperties.set("sys.pr2000.writable", "1");
                file = new File(BCH_PATH_pr2000k_A13);
            }
            if (file.exists()) {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                String str = "" + j + "\u0000";
                Log.i(TAG, "SetCon_bri_hue str " + str);
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
            }
        } catch (IOException e) {
            Log.e(TAG, "SetCon_bri_hue error " + e.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static long getBrightnessContrassHue() {
        try {
            File file = new File(BCH_PATH_pr2000k);
            if (!file.exists()) {
                return 0L;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[100];
            int i = fileInputStream.read(bArr);
            fileInputStream.close();
            int i2 = i - 1;
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            return Long.parseLong(new String(bArr2).replace("0x", ""), 16);
        } catch (IOException e) {
            e.printStackTrace();
            return 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:48:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static void setLT8918State(String str) throws Throwable {
        Log.i(TAG, "setLT8918State = " + str);
        File file = new File("/sys/lt8918/lt8918");
        if (file.exists()) {
            ?? r2 = 0;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            r2 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            String strValueOf = String.valueOf(str);
                            String str2 = "write status = ";
                            Log.d(TAG, "write status = " + strValueOf);
                            fileOutputStream4.write(strValueOf.getBytes());
                            fileOutputStream4.close();
                            r2 = str2;
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                r2 = fileOutputStream;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream2;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                r2 = fileOutputStream2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream3 = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream3;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.close();
                                r2 = fileOutputStream3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r2 = fileOutputStream4;
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    public static int getLT8918State() throws Throwable {
        File file = new File("/sys/lt8918/lt8918");
        if (file.exists()) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            String line = new BufferedReader(new InputStreamReader(fileInputStream2)).readLine();
                            Log.d(TAG, "read 8918 ret = " + line);
                            int i = Integer.parseInt(line);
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
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e6) {
                    e = e6;
                } catch (IOException e7) {
                    e = e7;
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
        return 0;
    }

    public boolean isSignalOK() {
        int frameCount = CameraUtils.getFrameCount(this.IsXS9922BCamera ? 1 : 0);
        Log.i(TAG, "ais getFrameCount count: " + frameCount);
        if (frameCount > this.mFrameCount) {
            this.mFrameCount = frameCount;
            return true;
        }
        this.mFrameCount = this.iMiniFrameNum;
        return false;
    }

    public void initCameraFrameCount() {
        this.mFrameCount = this.iMiniFrameNum;
    }

    public void setOpenCameraStart() {
        this.bStartOpenCamera = true;
        Log.i(TAG, "setOpenCameraStart bStartOpenCamera = " + this.bStartOpenCamera);
        Log.i(TAG, "setOpenCameraStart isCheckEnabled = " + this.isCheckEnabled);
        if (this.isCheckEnabled) {
            this.mHandler.removeMessages(1);
        }
    }

    public void setOpenCameraEnd() {
        this.bStartOpenCamera = false;
        Log.i(TAG, "setOpenCameraEnd bStartOpenCamera = " + this.bStartOpenCamera);
        Log.i(TAG, "setOpenCameraEnd isCheckEnabled = " + this.isCheckEnabled);
        if (this.isCheckEnabled) {
            this.mHandler.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public void setCloseCameraStart() {
        this.bStartCloseCamera = true;
        Log.i(TAG, "setCloseCameraEnd bStartCloseCamera = " + this.bStartCloseCamera);
        Log.i(TAG, "setCloseCameraEnd isCheckEnabled = " + this.isCheckEnabled);
        if (this.isCheckEnabled) {
            this.mHandler.removeMessages(1);
        }
    }

    public void setCloseCameraEnd() {
        this.bStartCloseCamera = false;
        Log.i(TAG, "setCloseCameraEnd bStartCloseCamera = " + this.bStartCloseCamera);
        Log.i(TAG, "setCloseCameraEnd isCheckEnabled = " + this.isCheckEnabled);
        if (this.isCheckEnabled) {
            this.mHandler.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public static int getLT8918SignalState() throws Throwable {
        File file = new File("sys/lt8918/lt8918_signal");
        if (file.exists()) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            String line = new BufferedReader(new InputStreamReader(fileInputStream2)).readLine();
                            Log.d(TAG, "read LT8918 signal = " + line);
                            int i = Integer.parseInt(line);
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
                            return 1;
                        } catch (IOException e3) {
                            e = e3;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return 1;
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return 1;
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
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e6) {
                    e = e6;
                } catch (IOException e7) {
                    e = e7;
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
        return 1;
    }

    public int getXS9922BSignalState(int i) {
        try {
            Log.d(TAG, "getXS9922BSignalState 111 channel: " + i);
            String str = SystemProperties.get("persist.camera.sensorcfg.signal");
            Log.d(TAG, "getXS9922BSignalState StrValue = " + str + ", channel: " + i);
            String[] strArrSplit = str.split(",");
            String str2 = (strArrSplit == null || strArrSplit.length <= 3) ? "" : strArrSplit[i];
            if (str2 == null) {
                return 0;
            }
            if ("".equals(str2)) {
                return 1;
            }
            return Integer.parseInt(str2.substring(str2.lastIndexOf(95) + 1));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public int getLT9211SignalState() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        IOException e2;
        FileNotFoundException e3;
        File file = new File(PATH_LT9211);
        int i = 0;
        if (file.exists()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            String line = new BufferedReader(new InputStreamReader(fileInputStream)).readLine();
                            if (line != null) {
                                i = Integer.parseInt(line);
                            }
                            fileInputStream.close();
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            e3.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        } catch (IOException e5) {
                            e2 = e5;
                            e2.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        } catch (Exception e6) {
                            e = e6;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return i;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (0 != 0) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e8) {
                    fileInputStream = null;
                    e3 = e8;
                } catch (IOException e9) {
                    fileInputStream = null;
                    e2 = e9;
                } catch (Exception e10) {
                    fileInputStream = null;
                    e = e10;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        fileInputStream2.close();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return i;
    }

    /* JADX INFO: Removed unreachable split cross block B:48:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.FileOutputStream] */
    public void setLT9211SignalState(String str) throws Throwable {
        Log.i(TAG, "setLT9211SignalState = " + str);
        File file = new File(PATH_LT9211);
        if (file.exists()) {
            ?? r0 = 0;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            r0 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            String strValueOf = String.valueOf(str);
                            String str2 = "write LT9211 status = " + strValueOf;
                            Log.d(TAG, str2);
                            fileOutputStream4.write(strValueOf.getBytes());
                            fileOutputStream4.close();
                            r0 = str2;
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                r0 = fileOutputStream;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream2;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                r0 = fileOutputStream2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream3 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream3;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.close();
                                r0 = fileOutputStream3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r0 = fileOutputStream4;
                            if (r0 != 0) {
                                try {
                                    r0.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.FileInputStream] */
    public static boolean getLT9211SupportState() throws Throwable {
        File file = new File("/sys/lt9211/lt9211_status");
        boolean z = false;
        if (file.exists()) {
            ?? r1 = 0;
            r1 = 0;
            r1 = 0;
            r1 = 0;
            r1 = 0;
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            String line = new BufferedReader(new InputStreamReader(fileInputStream)).readLine();
                            String str = TAG;
                            Log.d(TAG, "read LT9211 Support status ret = " + line);
                            z = Integer.parseInt(line) > 0;
                            fileInputStream.close();
                            r1 = str;
                        } catch (FileNotFoundException e) {
                            e = e;
                            r1 = fileInputStream;
                            e.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            return z;
                        } catch (IOException e2) {
                            e = e2;
                            r1 = fileInputStream;
                            e.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            return z;
                        } catch (Exception e3) {
                            e = e3;
                            r1 = fileInputStream;
                            e.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            r1 = fileInputStream;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                } catch (FileNotFoundException e6) {
                    e = e6;
                } catch (IOException e7) {
                    e = e7;
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z;
    }

    public static void setXS9922BCameraType(int i, int i2) {
        String str = "TYP1_CID0_VCH" + i + "_RES" + i2;
        Log.i(TAG, "setXS9922BCameraType TypeValue: " + str);
        SystemProperties.set("persist.camera.sensorcfg.resolution", str);
    }

    public void setPR2000CameraChannel_A14(int i) {
        Log.i(TAG, "setPR2000CameraChannel_A14 channel: " + i);
        this.mPR2000CameraChannel = i;
        SystemProperties.set("persist.camera.sensorcfg.original.channel", i + "");
    }

    public void setPR2000CameraSignalState_A14(int i) {
        String[] strArr = this.pr2000CameraResolution;
        String str = i < strArr.length ? strArr[i] : "0,0,0,0";
        Log.i(TAG, "setPR2000CameraSignalState_A14 cameraSignal: " + i + ", resolutionType: " + str);
        SystemProperties.set("persist.camera.sensorcfg.original.resolution", str);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    public static void setBootReverseCameraState_A14(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        String[] strArrSplit;
        String str = String.format(Locale.CHINA, "%04X", Integer.valueOf(i));
        String str2 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i2));
        String str3 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i3));
        String[] strArr = videoSignal;
        if (i3 >= strArr.length || (strArrSplit = strArr[i3].split(",")) == null) {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        } else {
            try {
                if (strArrSplit.length >= 4) {
                    i6 = Integer.parseInt(strArrSplit[0]);
                    try {
                        i7 = Integer.parseInt(strArrSplit[1]);
                        try {
                            i8 = Integer.parseInt(strArrSplit[2]);
                            try {
                                i5 = Integer.parseInt(strArrSplit[3]);
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                i5 = 0;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            i8 = 0;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        i7 = 0;
                        i8 = i7;
                        e.printStackTrace();
                        i5 = 0;
                        String str4 = String.format(Locale.CHINA, "%04X", Integer.valueOf(i6));
                        String str5 = String.format(Locale.CHINA, "%04X", Integer.valueOf(i7));
                        String str6 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i8));
                        String str7 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i5));
                        String str8 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i4));
                        Log.i(TAG, "setBootReverseCameraState_A14 strFlags: " + str + ", strCamara: " + str2 + ", strSignal: " + str3 + ", strWidth: " + str4 + ", strHeight: " + str5 + ", strFrequency: " + str6 + ", strLanes: " + str7 + ", strFrontTime: " + str8);
                        String str9 = str + str2 + str3 + str4 + str5 + str6 + str7 + str8;
                        Log.i(TAG, "setBootReverseCameraState_A14 strType: " + str9);
                        SystemProperties.set("persist.boot.reverse", str9);
                    }
                } else {
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                }
            } catch (Exception e4) {
                e = e4;
                i6 = 0;
                i7 = 0;
            }
        }
        String str10 = String.format(Locale.CHINA, "%04X", Integer.valueOf(i6));
        String str11 = String.format(Locale.CHINA, "%04X", Integer.valueOf(i7));
        String str12 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i8));
        String str13 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i5));
        String str14 = String.format(Locale.CHINA, "%02X", Integer.valueOf(i4));
        Log.i(TAG, "setBootReverseCameraState_A14 strFlags: " + str + ", strCamara: " + str2 + ", strSignal: " + str3 + ", strWidth: " + str10 + ", strHeight: " + str11 + ", strFrequency: " + str12 + ", strLanes: " + str13 + ", strFrontTime: " + str14);
        String str15 = str + str2 + str3 + str10 + str11 + str12 + str13 + str14;
        Log.i(TAG, "setBootReverseCameraState_A14 strType: " + str15);
        SystemProperties.set("persist.boot.reverse", str15);
    }

    public static String toHexString(int i) {
        return String.format("%04X", Integer.valueOf(i));
    }

    /* JADX INFO: Removed unreachable split cross block B:48:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void setSysfanStatus(String str) throws Throwable {
        Log.i(TAG, "setSysfanStatus = " + str);
        File file = new File("sys/fan_status/fan_status");
        if (file.exists()) {
            ?? r2 = 0;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            r2 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            String strValueOf = String.valueOf(str);
                            String str2 = "write Sysfan status = ";
                            Log.d(TAG, "write Sysfan status = " + strValueOf);
                            fileOutputStream4.write(strValueOf.getBytes());
                            fileOutputStream4.close();
                            r2 = str2;
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                r2 = fileOutputStream;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream2;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                r2 = fileOutputStream2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream3 = fileOutputStream4;
                            e.printStackTrace();
                            r2 = fileOutputStream3;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.close();
                                r2 = fileOutputStream3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r2 = fileOutputStream4;
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }
}
