package com.szchoiceway.eventcenter.manager;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class CarMonitorManage {
    private static final int EVT_UPDATE_3D_DATA = 0;
    private static final String TAG = "CarMonitorManage";
    public static float mBaseX;
    public static float mBaseY;
    public static float mBaseZ;
    public static float mXdegree;
    public static float mYdegree;
    public static float mZdegree;
    private EventService mContext;
    public int[] mGyroXData = new int[2];
    public int[] mGyroYData = new int[2];
    private final Handler mHandler;
    private float mPrevX;
    private float mPrevY;
    private SysProviderOpt mProvider;
    private float mXAvarageValue;
    private int mXValueCount;
    private float mYAvarageValue;
    private int mYValueCount;

    static /* synthetic */ int access$408(CarMonitorManage carMonitorManage) {
        int i = carMonitorManage.mYValueCount;
        carMonitorManage.mYValueCount = i + 1;
        return i;
    }

    static /* synthetic */ float access$516(CarMonitorManage carMonitorManage, float f) {
        float f2 = carMonitorManage.mYAvarageValue + f;
        carMonitorManage.mYAvarageValue = f2;
        return f2;
    }

    static /* synthetic */ float access$540(CarMonitorManage carMonitorManage, float f) {
        float f2 = carMonitorManage.mYAvarageValue / f;
        carMonitorManage.mYAvarageValue = f2;
        return f2;
    }

    static /* synthetic */ int access$708(CarMonitorManage carMonitorManage) {
        int i = carMonitorManage.mXValueCount;
        carMonitorManage.mXValueCount = i + 1;
        return i;
    }

    static /* synthetic */ float access$816(CarMonitorManage carMonitorManage, float f) {
        float f2 = carMonitorManage.mXAvarageValue + f;
        carMonitorManage.mXAvarageValue = f2;
        return f2;
    }

    static /* synthetic */ float access$840(CarMonitorManage carMonitorManage, float f) {
        float f2 = carMonitorManage.mXAvarageValue / f;
        carMonitorManage.mXAvarageValue = f2;
        return f2;
    }

    public CarMonitorManage(EventService eventService) {
        this.mXValueCount = 0;
        this.mXAvarageValue = 0.0f;
        this.mYValueCount = 0;
        this.mYAvarageValue = 0.0f;
        this.mPrevX = 0.0f;
        this.mPrevY = 0.0f;
        Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.eventcenter.manager.CarMonitorManage.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 0) {
                    return;
                }
                int recordInteger = CarMonitorManage.this.mProvider.getRecordInteger(SysProviderOpt.SYS_GYRO_DERECTION_SETTINGS, 0);
                if (recordInteger == 1) {
                    CarMonitorManage.this.getVertical3DData();
                } else if (recordInteger == 2) {
                    CarMonitorManage.this.getLongitudinalAxis3DData();
                } else {
                    CarMonitorManage.this.get3DData();
                }
                removeMessages(0);
                float f = CarMonitorManage.mYdegree;
                float fAbs = CarMonitorManage.mXdegree - Math.abs(CarMonitorManage.mBaseX);
                float fAbs2 = f - Math.abs(CarMonitorManage.mBaseY);
                synchronized (this) {
                    CarMonitorManage.access$408(CarMonitorManage.this);
                    CarMonitorManage.access$516(CarMonitorManage.this, fAbs2);
                    if (CarMonitorManage.this.mYValueCount == 5) {
                        CarMonitorManage.access$540(CarMonitorManage.this, 5.0f);
                        CarMonitorManage.this.mYValueCount = 0;
                        if (Math.abs(CarMonitorManage.this.mYAvarageValue - CarMonitorManage.this.mPrevY) > 2.0f) {
                            CarMonitorManage carMonitorManage = CarMonitorManage.this;
                            carMonitorManage.rotateCarPrevY(carMonitorManage.mPrevY, CarMonitorManage.this.mYAvarageValue);
                            CarMonitorManage carMonitorManage2 = CarMonitorManage.this;
                            carMonitorManage2.mPrevY = carMonitorManage2.mYAvarageValue;
                        }
                    }
                    CarMonitorManage.access$708(CarMonitorManage.this);
                    CarMonitorManage.access$816(CarMonitorManage.this, fAbs);
                    if (CarMonitorManage.this.mXValueCount == 5) {
                        CarMonitorManage.access$840(CarMonitorManage.this, 5.0f);
                        CarMonitorManage.this.mXValueCount = 0;
                        if (Math.abs(CarMonitorManage.this.mXAvarageValue - CarMonitorManage.this.mPrevX) > 2.0f) {
                            CarMonitorManage carMonitorManage3 = CarMonitorManage.this;
                            carMonitorManage3.rotateCarPrevX(carMonitorManage3.mPrevX, CarMonitorManage.this.mXAvarageValue);
                            CarMonitorManage carMonitorManage4 = CarMonitorManage.this;
                            carMonitorManage4.mPrevX = carMonitorManage4.mXAvarageValue;
                        }
                    }
                }
                sendEmptyMessageDelayed(0, 100L);
            }
        };
        this.mHandler = handler;
        this.mContext = eventService;
        SysProviderOpt sysProviderOpt = eventService.getSysProviderOpt();
        this.mProvider = sysProviderOpt;
        mBaseX = sysProviderOpt.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_X, 0.0f);
        mBaseY = this.mProvider.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_Y, 0.0f);
        mBaseZ = this.mProvider.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_Z, 0.0f);
        this.mXValueCount = 0;
        this.mXAvarageValue = 0.0f;
        this.mYValueCount = 0;
        this.mYAvarageValue = 0.0f;
        this.mPrevX = 0.0f;
        this.mPrevY = 0.0f;
        handler.sendEmptyMessage(0);
    }

    public void onDestroy() {
        removeCallHandler();
    }

    protected void rotateCarPrevY(float f, float f2) {
        int[] iArr = this.mGyroYData;
        iArr[0] = (int) f;
        iArr[1] = (int) f2;
    }

    protected void rotateCarPrevX(float f, float f2) {
        int[] iArr = this.mGyroXData;
        iArr[0] = (int) f;
        iArr[1] = (int) f2;
    }

    public int[] getRotateCarPrevX() {
        return this.mGyroXData;
    }

    public int[] getRotateCarPrevY() {
        return this.mGyroYData;
    }

    public void refreshBaseData() {
        mBaseX = this.mProvider.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_X, 0.0f);
        mBaseY = this.mProvider.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_Y, 0.0f);
        mBaseZ = this.mProvider.getRecordFloat(SysProviderOpt.SYS_3D_DATA_RE_Z, 0.0f);
    }

    public void reset() {
        float f = mXdegree;
        mBaseX = f;
        mBaseY = mYdegree;
        mBaseZ = mZdegree;
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            sysProviderOpt.updateRecord(SysProviderOpt.SYS_3D_DATA_RE_X, String.valueOf(f));
            this.mProvider.updateRecord(SysProviderOpt.SYS_3D_DATA_RE_Y, String.valueOf(mBaseY));
            this.mProvider.updateRecord(SysProviderOpt.SYS_3D_DATA_RE_Z, String.valueOf(mBaseZ));
        }
    }

    public void removeCallHandler() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(null);
            this.mHandler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVertical3DData() {
        byte[] bArr;
        try {
            bArr = this.mContext.mGYROData;
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr == null || bArr.length < 8) {
            return;
        }
        float f = bArr[1] + (bArr[2] * 256);
        float f2 = bArr[3] + (bArr[4] * 256);
        float f3 = bArr[5] + (bArr[6] * 256);
        float fSqrt = (float) Math.sqrt((f * f) + (f3 * f3) + (f2 * f2));
        mXdegree = ((float) (Math.acos(f / fSqrt) / 3.141592653589793d)) * 180.0f;
        mYdegree = ((float) (Math.acos(f3 / fSqrt) / 3.141592653589793d)) * 180.0f;
        mZdegree = ((float) (Math.acos(f2 / fSqrt) / 3.141592653589793d)) * 180.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLongitudinalAxis3DData() {
        byte[] bArr;
        try {
            bArr = this.mContext.mGYROData;
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr == null || bArr.length < 8) {
            return;
        }
        float f = bArr[1] + (bArr[2] * 256);
        float f2 = bArr[3] + (bArr[4] * 256);
        float f3 = bArr[5] + (bArr[6] * 256);
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        mXdegree = ((float) (Math.acos(f3 / fSqrt) / 3.141592653589793d)) * 180.0f;
        mYdegree = ((float) (Math.acos(f2 / fSqrt) / 3.141592653589793d)) * 180.0f;
        mZdegree = ((float) (Math.acos(f / fSqrt) / 3.141592653589793d)) * 180.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void get3DData() {
        byte[] bArr;
        try {
            bArr = this.mContext.mGYROData;
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr == null || bArr.length < 8) {
            return;
        }
        float f = bArr[1] + (bArr[2] * 256);
        float f2 = bArr[3] + (bArr[4] * 256);
        float f3 = bArr[5] + (bArr[6] * 256);
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
        mXdegree = ((float) (Math.acos(f / fSqrt) / 3.141592653589793d)) * 180.0f;
        mYdegree = ((float) (Math.acos(f2 / fSqrt) / 3.141592653589793d)) * 180.0f;
        mZdegree = ((float) (Math.acos(f3 / fSqrt) / 3.141592653589793d)) * 180.0f;
    }
}
