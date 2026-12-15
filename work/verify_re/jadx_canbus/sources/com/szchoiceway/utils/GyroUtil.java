package com.szchoiceway.utils;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class GyroUtil {
    private static final String TAG = "GyroUtil";
    private Context mContext;
    private IEventService mEventService;
    GyroCallback mGyroCallback;
    private int mOldX;
    private int mOldXValue;
    private int mOldY;
    private int mOldYValue;
    private SysProviderOpt mProvider;
    private Timer mTimer;
    TimerTask task;

    public interface GyroCallback {
        void refreshGyroUI(int x, int xValue, int y, int yValue);
    }

    public void init(Context context, IEventService eventService) {
        this.mContext = context;
        this.mEventService = eventService;
        this.mProvider = SysProviderOpt.createInstantProvider(context);
    }

    public void startGetData() {
        Log.i(TAG, "startGetData: " + (this.mContext == null) + " | " + (this.mEventService == null));
        final int recordInteger = this.mProvider.getRecordInteger("Sys_Gyro_Space_Settings", 0);
        final int recordInteger2 = this.mProvider.getRecordInteger("Sys_Gyro_Scope_Settings", 0);
        final int recordInteger3 = this.mProvider.getRecordInteger("Sys_Gyro_Spin_Settings", 0);
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        if (timer2 != null) {
            TimerTask timerTask = new TimerTask() { // from class: com.szchoiceway.utils.GyroUtil.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    int[] rotateCarPrevX;
                    int[] rotateCarPrevY;
                    if (GyroUtil.this.mEventService != null) {
                        try {
                            if (recordInteger == 1) {
                                rotateCarPrevX = GyroUtil.this.mEventService.getRotateCarPrevY();
                                rotateCarPrevY = GyroUtil.this.mEventService.getRotateCarPrevX();
                            } else {
                                rotateCarPrevX = GyroUtil.this.mEventService.getRotateCarPrevX();
                                rotateCarPrevY = GyroUtil.this.mEventService.getRotateCarPrevY();
                            }
                            if (recordInteger2 == 1) {
                                for (int i = 0; i < rotateCarPrevX.length; i++) {
                                    rotateCarPrevX[i] = -rotateCarPrevX[i];
                                }
                            }
                            if (recordInteger3 == 1) {
                                for (int i2 = 0; i2 < rotateCarPrevY.length; i2++) {
                                    rotateCarPrevY[i2] = -rotateCarPrevY[i2];
                                }
                            }
                            if (rotateCarPrevX == null || rotateCarPrevX.length <= 1 || rotateCarPrevY == null || rotateCarPrevY.length <= 1) {
                                return;
                            }
                            if (GyroUtil.this.mOldX == rotateCarPrevX[0] && GyroUtil.this.mOldXValue == rotateCarPrevX[1] && GyroUtil.this.mOldY == rotateCarPrevY[0] && GyroUtil.this.mOldYValue == rotateCarPrevY[1]) {
                                return;
                            }
                            GyroUtil.this.mOldX = rotateCarPrevX[0];
                            GyroUtil.this.mOldXValue = rotateCarPrevX[1];
                            GyroUtil.this.mOldY = rotateCarPrevY[0];
                            GyroUtil.this.mOldYValue = rotateCarPrevY[1];
                            Log.i(GyroUtil.TAG, "GyroData: " + GyroUtil.this.mOldX + " | " + GyroUtil.this.mOldXValue + " | " + GyroUtil.this.mOldY + " | " + GyroUtil.this.mOldYValue + " |threadId= " + Thread.currentThread().getId());
                            GyroUtil.this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.utils.GyroUtil.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (GyroUtil.this.mGyroCallback != null) {
                                        GyroUtil.this.mGyroCallback.refreshGyroUI(GyroUtil.this.mOldX, GyroUtil.this.mOldXValue, GyroUtil.this.mOldY, GyroUtil.this.mOldYValue);
                                    }
                                }
                            }, 5000, 10L);
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            GyroUtil.this.mEventService = null;
                            GyroUtil.this.stopGetData();
                        }
                    }
                }
            };
            this.task = timerTask;
            this.mTimer.schedule(timerTask, 0L, 100L);
        }
    }

    public void stopGetData() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
    }

    public void resetGyro() {
        IEventService iEventService = this.mEventService;
        if (iEventService != null) {
            try {
                iEventService.setGyroReset();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void startRotationAnimation(View v, int prev, int nValue) {
        Log.i("TAG", "startRotationAnimation: " + prev + " |  " + nValue);
        if (v == null) {
            return;
        }
        if (v.getTag() != null) {
            ((ObjectAnimator) v.getTag()).cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "rotation", v.getRotation(), nValue);
        v.setTag(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.start();
    }

    public void setGyroCallback(GyroCallback gyroCallback) {
        this.mGyroCallback = gyroCallback;
    }
}
