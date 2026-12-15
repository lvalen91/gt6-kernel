package com.szchoiceway.eventcenter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.szchoiceway.eventcenter.manager.Xyq360CameraManage;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Camera360Receiver extends BroadcastReceiver {
    public static final String CAN_CAR_TIRP_INFO = "com.szchoiceway.canbus.CanUtils.CAN_CAR_TIRP_INFO";
    public static final String HANDLER_ACC_POWER_OFF_EVT = "com.szchoiceway.eventcenter.EventUtils.HANDLER_ACC_POWER_OFF_EVT";
    private static final int IS_LEFT_ON = 1894;
    private static final int IS_RIGHT_ON = 1911;
    private static final int IS_SMALL_OFF = 1877;
    private static final int IS_SMALL_ON = 1860;
    public static final String LANDROVER_CAN_CAR_DATA_INFO_EVT = "com.choiceway.eventcenter.CanUtils.CAN_CAR_STATE_INFO_LANDROVER_EVT";
    private CameraUtil cameraUtil;
    private EventService mContext;
    private boolean bMcuTurnRight = false;
    private int runSpeedOld = -1;
    private int[] iRaddar = new int[9];
    boolean mLeftWDelcy = false;
    boolean mRightWDelcy = false;
    private int moveDegreeOld = 0;
    protected Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.szchoiceway.eventcenter.Camera360Receiver.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (message.what != 0) {
                    return;
                }
                Log.d("Camera360Receiver", "360初始化完成");
                if (Camera360Receiver.this.mContext.IsBackCarConneted()) {
                    Camera360Receiver.this.cameraUtil.sendGearMessage(7);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z;
        if (this.cameraUtil == null) {
            this.cameraUtil = new CameraUtil(context);
        }
        String action = intent.getAction();
        if (EventUtils.ZXW_CAN_WHEEL_TRACK_EVT.equals(action)) {
            int intExtra = (byte) intent.getIntExtra(EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA, 0);
            boolean z2 = (intExtra & 128) > 0;
            int i = intExtra & 127;
            if (this.moveDegreeOld != i) {
                this.moveDegreeOld = i;
                this.cameraUtil.sendWheelMessage(Math.abs(i * 20), !z2);
                return;
            }
            return;
        }
        if (EventUtils.MCU_CAR_CAN_INFO.equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAR_CAN_DATA);
            if (byteArrayExtra == null || byteArrayExtra.length != 3) {
                return;
            }
            int i2 = byteArrayExtra[0] & EventUtils.CAR_AIR_KEY_NONE;
            byte b = byteArrayExtra[1];
            byte b2 = byteArrayExtra[2];
            if (this.runSpeedOld != i2) {
                this.runSpeedOld = i2;
                CameraUtil cameraUtil = this.cameraUtil;
                if (cameraUtil != null) {
                    cameraUtil.sendSpeedMessage(!this.mContext.bCarSpeedUnitkmh ? 1 : 0, i2);
                    return;
                }
                return;
            }
            return;
        }
        if (EventUtils.ACTION_ACC_SLEEP_STATUS_EVT.equals(action)) {
            int intExtra2 = intent.getIntExtra("ACC_Status", 0);
            Log.i("Camera360Receiver", "iAccSleepStatus = " + intExtra2);
            z = intExtra2 == 1;
            CameraUtil cameraUtil2 = this.cameraUtil;
            if (cameraUtil2 != null) {
                cameraUtil2.sendPowerMessage(z);
                return;
            }
            return;
        }
        if (LANDROVER_CAN_CAR_DATA_INFO_EVT.equals(action)) {
            int intExtra3 = intent.getIntExtra("iGear", 0);
            if (intExtra3 == 7 || intExtra3 == 8) {
                return;
            }
            Log.i("Camera360Receiver", "onReceive iGear: " + intExtra3);
            CameraUtil cameraUtil3 = this.cameraUtil;
            if (cameraUtil3 != null) {
                cameraUtil3.sendGearMessage(intExtra3);
                return;
            }
            return;
        }
        if ("com.atelectronic.atavm3d.tosys".equals(action)) {
            Log.i("Camera360Receiver", "onReceive carInfo: " + (intent.getExtra("carinfo") != null ? intent.getExtra("carinfo").toString() : ""));
            if ("readyok".equals(intent.getExtra("app_status") != null ? intent.getExtra("app_status").toString() : "")) {
                Log.d("Camera360Receiver", "360初始化完成");
                this.mHandler.removeMessages(0);
                this.mHandler.sendEmptyMessageDelayed(0, 1500L);
                return;
            }
            return;
        }
        if (EventUtils.MCU_CAR_CAN_RADAR_INFO.equals(action)) {
            byte[] byteArrayExtra2 = intent.getByteArrayExtra(EventUtils.CAR_CAN_DATA);
            if (byteArrayExtra2 != null) {
                int length = byteArrayExtra2.length;
                int[] iArr = new int[length];
                for (int i3 = 0; i3 < byteArrayExtra2.length; i3++) {
                    iArr[i3] = (int) (((double) (byteArrayExtra2[i3] & EventUtils.CAR_AIR_KEY_NONE)) * 1.59375d);
                    if (iArr[i3] == 255) {
                        iArr[i3] = 0;
                    }
                }
                if (length <= 8 || this.cameraUtil == null || Arrays.equals(iArr, this.iRaddar)) {
                    return;
                }
                System.arraycopy(iArr, 0, this.iRaddar, 0, 9);
                this.cameraUtil.sendRadarMessage(iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7], iArr[8]);
                return;
            }
            return;
        }
        if (action.equals(EventUtils.CAR_RIGHT_SIGH_EVT)) {
            int intExtra4 = intent.getIntExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
            if (this.bMcuTurnRight) {
                return;
            }
            boolean z3 = (intExtra4 & 128) > 0;
            z = (intExtra4 & 64) > 0;
            Xyq360CameraManage.getInstance(this.mContext).setTurnSignal(intExtra4);
            CameraUtil cameraUtil4 = this.cameraUtil;
            if (cameraUtil4 != null) {
                if (z3 == this.mRightWDelcy && z == this.mLeftWDelcy) {
                    return;
                }
                this.mLeftWDelcy = z;
                this.mRightWDelcy = z3;
                cameraUtil4.sendLightMessage(false, z, z3);
                return;
            }
            return;
        }
        if (action.equals(EventUtils.MCU_CAR_RIGHT_SIGH_EVT)) {
            int intExtra5 = intent.getIntExtra(EventUtils.CAR_RIGHT_SIGH_EVT_TRA, 0);
            Log.e("Camera360Receiver", "MCU_CAR_RIGHT_SIGH_EVT:" + intExtra5 + "");
            this.bMcuTurnRight = true;
            boolean z4 = (intExtra5 & 128) > 0;
            z = (intExtra5 & 64) > 0;
            CameraUtil cameraUtil5 = this.cameraUtil;
            if (cameraUtil5 != null) {
                if (z4 == this.mRightWDelcy && z == this.mLeftWDelcy) {
                    return;
                }
                this.mLeftWDelcy = z;
                this.mRightWDelcy = z4;
                cameraUtil5.sendLightMessage(false, z, z4);
                Xyq360CameraManage.getInstance(this.mContext).setTurnSignal(this.mLeftWDelcy, this.mRightWDelcy);
            }
        }
    }

    public void registerReceiver(EventService eventService) {
        this.mContext = eventService;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ZXW_CAN_WHEEL_TRACK_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_RADAR_INFO);
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_INFO);
        intentFilter.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
        intentFilter.addAction("com.atelectronic.atavm3d.tosys");
        intentFilter.addAction(EventUtils.CAR_RIGHT_SIGH_EVT);
        intentFilter.addAction(EventUtils.MCU_CAR_RIGHT_SIGH_EVT);
        eventService.registerReceiver(this, intentFilter);
    }

    public void unregisterReceiver(Context context) {
        context.unregisterReceiver(this);
    }

    public int getCanCarSpeed() {
        return this.runSpeedOld;
    }
}
