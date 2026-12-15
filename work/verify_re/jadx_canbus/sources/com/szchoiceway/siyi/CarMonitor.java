package com.szchoiceway.siyi;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarMonitor {
    private static final int EVT_UPDATE_3D_DATA = 0;
    private static final String TAG = "CarMonitor";
    private static float mBaseX;
    private static float mBaseY;
    private static float mBaseZ;
    private static int mGyroScopeParam;
    private Animation mAnimation;
    private Context mContext;
    private SysProviderOpt mProvider;
    private int mXValueCount = 0;
    private float mXAvarageValue = 0.0f;
    private int mYValueCount = 0;
    private float mYAvarageValue = 0.0f;
    private float mPrevX = 0.0f;
    private float mPrevY = 0.0f;
    private DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
    private int mCustomerType = 0;
    private float mXdegree = 0.0f;
    private float mYdegree = 0.0f;
    private float mZdegree = 0.0f;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.CarMonitor.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            int recordInteger = CarMonitor.this.mProvider.getRecordInteger(SysProviderOpt.SYS_GYRO_DERECTION_SETTINGS, 0);
            int recordInteger2 = CarMonitor.this.mProvider.getRecordInteger("Sys_Gyro_Spin_Settings", 0);
            int unused = CarMonitor.mGyroScopeParam = CarMonitor.this.mProvider.getRecordInteger("Sys_Gyro_Scope_Settings", 0);
            if (CarMonitor.this.mCustomerType == 13 || CarMonitor.this.mCustomerType == 53 || recordInteger != 1) {
                CarMonitor.this.get3DData();
            } else {
                CarMonitor.this.getVertical3DData();
            }
            removeMessages(0);
            float f = CarMonitor.this.mYdegree;
            float fAbs = CarMonitor.this.mXdegree - Math.abs(CarMonitor.mBaseX);
            float fAbs2 = f - Math.abs(CarMonitor.mBaseY);
            synchronized (this) {
                CarMonitor.access$908(CarMonitor.this);
                CarMonitor.this.mYAvarageValue += fAbs2;
                if (CarMonitor.this.mYValueCount == 5) {
                    CarMonitor.this.mYAvarageValue /= 5.0f;
                    CarMonitor.this.mYValueCount = 0;
                    if (Math.abs(CarMonitor.this.mYAvarageValue - CarMonitor.this.mPrevY) > 2.0f) {
                        if (CarMonitor.this.mCustomerType == 13 || CarMonitor.this.mCustomerType == 53) {
                            CarMonitor.this.mAnimation = new RotateAnimation(CarMonitor.this.mPrevY, CarMonitor.this.mYAvarageValue, 1, 0.5f, 1, 0.5f);
                            CarMonitor carMonitor = CarMonitor.this;
                            carMonitor.setCarYDegree(-carMonitor.mYAvarageValue);
                        } else if (recordInteger2 == 1) {
                            CarMonitor.this.mAnimation = new RotateAnimation(-CarMonitor.this.mPrevY, -CarMonitor.this.mYAvarageValue, 1, 0.5f, 1, 0.5f);
                            CarMonitor carMonitor2 = CarMonitor.this;
                            carMonitor2.setCarYDegree(-carMonitor2.mYAvarageValue);
                        } else {
                            CarMonitor.this.mAnimation = new RotateAnimation(CarMonitor.this.mPrevY, CarMonitor.this.mYAvarageValue, 1, 0.5f, 1, 0.5f);
                            CarMonitor carMonitor3 = CarMonitor.this;
                            carMonitor3.setCarYDegree(carMonitor3.mYAvarageValue);
                        }
                        CarMonitor.this.mAnimation.setDuration(1000L);
                        CarMonitor.this.mAnimation.setInterpolator(CarMonitor.this.decelerateInterpolator);
                        CarMonitor.this.mAnimation.setFillAfter(true);
                        CarMonitor carMonitor4 = CarMonitor.this;
                        carMonitor4.rotateCarByY(carMonitor4.mAnimation);
                        CarMonitor carMonitor5 = CarMonitor.this;
                        carMonitor5.mPrevY = carMonitor5.mYAvarageValue;
                    }
                }
                CarMonitor.access$1408(CarMonitor.this);
                CarMonitor.this.mXAvarageValue += fAbs;
                if (CarMonitor.this.mXValueCount == 5) {
                    CarMonitor.this.mXAvarageValue /= 5.0f;
                    CarMonitor.this.mXValueCount = 0;
                    if (Math.abs(CarMonitor.this.mXAvarageValue - CarMonitor.this.mPrevX) > 2.0f) {
                        if (CarMonitor.this.mCustomerType != 13 && CarMonitor.this.mCustomerType != 53) {
                            if (CarMonitor.this.mCustomerType == 10) {
                                if (CarMonitor.mGyroScopeParam == 1) {
                                    CarMonitor.this.mAnimation = new RotateAnimation(CarMonitor.this.mPrevX, CarMonitor.this.mXAvarageValue, 1, 0.5f, 1, 0.5f);
                                    CarMonitor carMonitor6 = CarMonitor.this;
                                    carMonitor6.setCarXDegree(carMonitor6.mXAvarageValue);
                                } else {
                                    CarMonitor.this.mAnimation = new RotateAnimation(-CarMonitor.this.mPrevX, -CarMonitor.this.mXAvarageValue, 1, 0.5f, 1, 0.5f);
                                    CarMonitor carMonitor7 = CarMonitor.this;
                                    carMonitor7.setCarXDegree(-carMonitor7.mXAvarageValue);
                                }
                            } else if (CarMonitor.mGyroScopeParam == 1) {
                                CarMonitor.this.mAnimation = new RotateAnimation(-CarMonitor.this.mPrevX, -CarMonitor.this.mXAvarageValue, 1, 0.5f, 1, 0.5f);
                                CarMonitor carMonitor8 = CarMonitor.this;
                                carMonitor8.setCarXDegree(-carMonitor8.mXAvarageValue);
                            } else {
                                CarMonitor.this.mAnimation = new RotateAnimation(CarMonitor.this.mPrevX, CarMonitor.this.mXAvarageValue, 1, 0.5f, 1, 0.5f);
                                CarMonitor carMonitor9 = CarMonitor.this;
                                carMonitor9.setCarXDegree(carMonitor9.mXAvarageValue);
                            }
                        } else {
                            CarMonitor.this.mAnimation = new RotateAnimation(-CarMonitor.this.mPrevX, -CarMonitor.this.mXAvarageValue, 1, 0.5f, 1, 0.5f);
                            CarMonitor carMonitor10 = CarMonitor.this;
                            carMonitor10.setCarXDegree(-carMonitor10.mXAvarageValue);
                        }
                        CarMonitor.this.mAnimation.setDuration(1000L);
                        CarMonitor.this.mAnimation.setInterpolator(CarMonitor.this.decelerateInterpolator);
                        CarMonitor.this.mAnimation.setFillAfter(true);
                        CarMonitor carMonitor11 = CarMonitor.this;
                        carMonitor11.rotateCarByX(carMonitor11.mAnimation);
                        CarMonitor carMonitor12 = CarMonitor.this;
                        carMonitor12.mPrevX = carMonitor12.mXAvarageValue;
                    }
                }
            }
            sendEmptyMessageDelayed(0, 100L);
        }
    };

    public abstract void rotateCarByX(Animation anim);

    public abstract void rotateCarByY(Animation anim);

    public abstract void setCarXDegree(float degree);

    public abstract void setCarYDegree(float degree);

    static /* synthetic */ int access$1408(CarMonitor carMonitor) {
        int i = carMonitor.mXValueCount;
        carMonitor.mXValueCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$908(CarMonitor carMonitor) {
        int i = carMonitor.mYValueCount;
        carMonitor.mYValueCount = i + 1;
        return i;
    }

    public void initData(Context context) {
        this.mContext = context;
        SysProviderOpt provider = ((CanApp) context.getApplicationContext()).getProvider();
        this.mProvider = provider;
        mBaseX = provider.getRecordFloat("Sys_3D_Data_Re_X", 0.0f);
        mBaseY = this.mProvider.getRecordFloat("Sys_3D_Data_Re_Y", 0.0f);
        mBaseZ = this.mProvider.getRecordFloat("Sys_3D_Data_Re_Z", 0.0f);
        this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", 0);
        this.mXValueCount = 0;
        this.mXAvarageValue = 0.0f;
        this.mYValueCount = 0;
        this.mYAvarageValue = 0.0f;
        this.mPrevX = 0.0f;
        this.mPrevY = 0.0f;
        this.mHandler.sendEmptyMessage(0);
    }

    public void refreshBaseData() {
        mBaseX = this.mProvider.getRecordFloat("Sys_3D_Data_Re_X", 0.0f);
        mBaseY = this.mProvider.getRecordFloat("Sys_3D_Data_Re_Y", 0.0f);
        mBaseZ = this.mProvider.getRecordFloat("Sys_3D_Data_Re_Z", 0.0f);
    }

    public void reset() {
        float f = this.mXdegree;
        mBaseX = f;
        mBaseY = this.mYdegree;
        mBaseZ = this.mZdegree;
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            sysProviderOpt.updateRecord("Sys_3D_Data_Re_X", String.valueOf(f));
            this.mProvider.updateRecord("Sys_3D_Data_Re_Y", String.valueOf(mBaseY));
            this.mProvider.updateRecord("Sys_3D_Data_Re_Z", String.valueOf(mBaseZ));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVertical3DData() {
        byte[] gyroData;
        try {
            gyroData = ((CanApp) this.mContext.getApplicationContext()).getEvtService().getGyroData();
        } catch (Exception unused) {
            gyroData = null;
        }
        if (gyroData == null || gyroData.length < 8) {
            return;
        }
        float f = gyroData[1] + (gyroData[2] * 256);
        float f2 = gyroData[3] + (gyroData[4] * 256);
        float f3 = gyroData[5] + (gyroData[6] * 256);
        float fSqrt = (float) Math.sqrt((f * f) + (f3 * f3) + (f2 * f2));
        this.mXdegree = ((float) (Math.acos(f / fSqrt) / 3.141592653589793d)) * 180.0f;
        this.mYdegree = ((float) (Math.acos(f3 / fSqrt) / 3.141592653589793d)) * 180.0f;
        this.mZdegree = ((float) (Math.acos(f2 / fSqrt) / 3.141592653589793d)) * 180.0f;
        Log.e(TAG, "====ddddd===mXdegree============" + this.mXdegree);
        Log.e(TAG, "======ddddd==mYdegree===========" + this.mYdegree);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void get3DData() {
        byte[] gyroData;
        try {
            gyroData = ((CanApp) this.mContext.getApplicationContext()).getEvtService().getGyroData();
        } catch (Exception unused) {
            gyroData = null;
        }
        if (gyroData == null || gyroData.length < 8) {
            return;
        }
        float f = gyroData[1] + (gyroData[2] * 256);
        float f2 = gyroData[3] + (gyroData[4] * 256);
        float f3 = gyroData[5] + (gyroData[6] * 256);
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
        this.mXdegree = ((float) (Math.acos(f / fSqrt) / 3.141592653589793d)) * 180.0f;
        this.mYdegree = ((float) (Math.acos(f2 / fSqrt) / 3.141592653589793d)) * 180.0f;
        this.mZdegree = ((float) (Math.acos(f3 / fSqrt) / 3.141592653589793d)) * 180.0f;
    }

    public void toggleView() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, mBaseX - this.mXdegree, 1, 0.5f, 1, 0.5f);
        this.mAnimation = rotateAnimation;
        rotateAnimation.setDuration(100L);
        this.mAnimation.setInterpolator(this.decelerateInterpolator);
        this.mAnimation.setFillAfter(true);
        rotateCarByX(this.mAnimation);
        RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, mBaseY - this.mYdegree, 1, 0.5f, 1, 0.5f);
        this.mAnimation = rotateAnimation2;
        rotateAnimation2.setDuration(100L);
        this.mAnimation.setInterpolator(this.decelerateInterpolator);
        this.mAnimation.setFillAfter(true);
        rotateCarByY(this.mAnimation);
    }
}
