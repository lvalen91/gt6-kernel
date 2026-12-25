package com.szchoiceway.eventcenter.manager;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.EvtModel;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class Xyq360CameraManage {
    private static final String TAG = "Xyq360CameraManage";
    private static final int WHAT_DELAY_TURN_LIGHT_INFO_EVT = 1;
    private static Xyq360CameraManage instance;
    private EventService mContext;
    protected boolean register = false;
    protected RegisterModule mModel = new RegisterModule();
    public boolean bTurnLightOn = false;
    private boolean bLeftSignal = false;
    private boolean bRightSignal = false;
    private boolean bDoubleSignal = false;
    protected Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.eventcenter.manager.Xyq360CameraManage.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (message.what != 1) {
                    return;
                }
                Log.i(Xyq360CameraManage.TAG, "WHAT_DELAY_TURN_LIGHT_INFO_EVT");
                Xyq360CameraManage.this.setTurnSignal(false, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public class RegisterModule extends BroadcastReceiver {
        public RegisterModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.ivicar.avm.action.APP_STATE")) {
                Log.i(Xyq360CameraManage.TAG, "onReceive Status: " + intent.getIntExtra(EvtModel.EXTRA_DABPLAYER_STATE, 0));
            }
        }
    }

    public Xyq360CameraManage(EventService eventService) {
        this.mContext = eventService;
        registerReceiver();
    }

    public static Xyq360CameraManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (Xyq360CameraManage.class) {
                if (instance == null) {
                    instance = new Xyq360CameraManage(eventService);
                }
            }
        }
        return instance;
    }

    public void endBackcar() {
        try {
            Log.i(TAG, "endBackcar()");
            this.mContext.sendBroadcast(new Intent("com.szchoiceway.action.EXIT_REVERSE_IMAGE"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void notifyDoorData(byte b) {
        int[] iArr = new int[6];
        iArr[0] = (b & EventUtils.CMD_FREQ_SEL) > 0 ? 1 : 0;
        iArr[1] = (b & 64) > 0 ? 1 : 0;
        iArr[2] = (b & 32) > 0 ? 1 : 0;
        iArr[3] = (b & 16) > 0 ? 1 : 0;
        iArr[4] = (b & 8) > 0 ? 1 : 0;
        iArr[5] = (b & 4) > 0 ? 1 : 0;
        Intent intent = new Intent("action_door_test");
        intent.putExtra("lf", iArr[0]);
        intent.putExtra("rf", iArr[1]);
        intent.putExtra("lr", iArr[2]);
        intent.putExtra("rr", iArr[3]);
        this.mContext.sendBroadcast(intent);
    }

    public void notifyWheelData(int i) {
        boolean z = (i & 128) > 0;
        int i2 = i & 127;
        Log.i(TAG, "notifyWheelData: angle = " + i2);
        int i3 = i2 * 10;
        Log.i(TAG, "notifyWheelData: angle*10 = " + i3);
        if (z) {
            i3 = -i3;
        }
        Log.i(TAG, "notifyWheelData: send angle = " + i3);
        Intent intent = new Intent("action_steering_wheel_test");
        intent.putExtra("angle", i3);
        this.mContext.sendBroadcast(intent);
    }

    public void onDestroy() {
        unregisterReceiver();
    }

    public void registerReceiver() {
        if (this.mContext == null) {
            return;
        }
        if (this.register) {
            unregisterReceiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ivicar.avm.action.APP_STATE");
        this.mContext.registerReceiver(this.mModel, intentFilter);
        this.register = true;
    }

    public void setTurnSignal(int i) {
        boolean z;
        Log.i(TAG, "setTurnSignal data: " + i);
        boolean z2 = (i & 128) > 0;
        boolean z3 = z2;
        if ((i & 64) > 0) {
            z = true;
            z2 = true;
        } else {
            z = false;
        }
        if (z2) {
            if (!this.bTurnLightOn) {
                this.bTurnLightOn = true;
            }
            this.mHandler.removeMessages(1);
            setTurnSignal(z, z3);
            return;
        }
        if (this.bTurnLightOn) {
            this.bTurnLightOn = false;
            this.mHandler.removeMessages(1);
            this.mHandler.sendEmptyMessageDelayed(1, 2300L);
        }
    }

    public void setTurnSignal(boolean z, boolean z2) {
        try {
            Log.i(TAG, "setTurnSignal left = " + z + ", right = " + z2);
            if (z && z2) {
                this.bDoubleSignal = true;
                Intent intent = new Intent("com.szchoiceway.action.DOUBLE_FLASH");
                intent.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 1);
                this.mContext.sendBroadcast(intent);
                return;
            }
            if (this.bDoubleSignal) {
                this.bDoubleSignal = false;
                Intent intent2 = new Intent("com.szchoiceway.action.DOUBLE_FLASH");
                intent2.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 0);
                this.mContext.sendBroadcast(intent2);
            }
            if (z) {
                this.bLeftSignal = true;
                Intent intent3 = new Intent("com.szchoiceway.action.TURN_LEFT");
                intent3.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 1);
                this.mContext.sendBroadcast(intent3);
            } else {
                this.bLeftSignal = false;
            }
            if (z2) {
                this.bRightSignal = true;
                Intent intent4 = new Intent("com.szchoiceway.action.TURN_RIGHT");
                intent4.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 1);
                this.mContext.sendBroadcast(intent4);
            } else {
                this.bRightSignal = false;
            }
            if (this.bLeftSignal || this.bRightSignal) {
                return;
            }
            Intent intent5 = new Intent("com.szchoiceway.action.TURN_LEFT");
            intent5.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 0);
            this.mContext.sendBroadcast(intent5);
            Intent intent6 = new Intent("com.szchoiceway.action.TURN_RIGHT");
            intent6.putExtra(EvtModel.EXTRA_DABPLAYER_STATE, 0);
            this.mContext.sendBroadcast(intent6);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void start360CameraActivity(Context context) {
        if (this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_MULTIPLE_CAMERAS_KEY, 0) == 0) {
            return;
        }
        EventUtils.startActivityIfNotRuning(context, "com.ivicar.avm", "com.szchoiceway.AvmActivity");
    }

    public void start360CameraService() {
        if (this.mContext.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_MULTIPLE_CAMERAS_KEY, 0) == 0) {
            return;
        }
        try {
            Log.i(TAG, "startService 360Camera");
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.ivicar.avm", "com.szchoiceway.AvmService"));
            this.mContext.startService(intent);
        } catch (Exception unused) {
        }
    }

    public void startBackcar() {
        try {
            Log.i(TAG, "startBackcar()");
            this.mContext.sendBroadcast(new Intent("com.szchoiceway.action.ENTER_REVERSE_IMAGE"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = this.mContext) != null) {
            eventService.unregisterReceiver(this.mModel);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }
}
