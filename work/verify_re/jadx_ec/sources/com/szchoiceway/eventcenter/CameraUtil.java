package com.szchoiceway.eventcenter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CameraUtil {
    private static final String TAG = "CameraUtil";
    private Context mContext;

    public CameraUtil(Context context) {
        this.mContext = context;
    }

    public void sendPowerMessage(boolean z) {
        send360Broadcast("Power", !z ? "off" : "on");
    }

    public void sendGearMessage(int i) {
        String str = "";
        if (i == 0) {
            str = "P";
        } else if (i <= 6) {
            str = i + "";
        } else if (i == 7) {
            str = "R";
        } else if (i == 8) {
            str = "D";
        } else if (i == 9) {
            str = "M";
        } else if (i == 10) {
            str = "S";
        } else if (i == 11) {
            str = "N";
        }
        String str2 = "{\"type\": \"AT\",\"mode\": \"" + str + "\"}";
        Log.d("CameraUtil sendGearMessage aaaaaa", str2);
        send360Broadcast("gear_box", str2);
    }

    public void sendLightMessage(boolean z, boolean z2, boolean z3) {
        String str = "{\"turn_left\": \"" + (z2 ? "on" : "off") + "\",\"turn_right\": \"" + (z3 ? "on" : "off") + "\",\"side\": \"" + (z ? "on" : "off") + "\"}";
        Log.d("CameraUtil sendLightMessage aaaaaa", str);
        send360Broadcast("light", str);
    }

    public void sendSpeedMessage(int i, int i2) {
        String str;
        if (i == 1) {
            i2 = (int) (((double) i2) * 0.62d);
        }
        if (i == 0) {
            str = "{\"kph\": " + i2 + "}";
        } else {
            str = "{\"mps\": " + i2 + "}";
        }
        Log.d("CameraUtil sendSpeedMessage aaaaaa", str);
        send360Broadcast("speed", str);
    }

    public void sendRadarMessage(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String str = "{\"front_count\": 4,\"back_count\": 4,\"left_count\": 0,\"right_count\": 0,\"front\": [" + i + "," + i2 + "," + i3 + "," + i4 + "],\"back\": [" + i5 + "," + i6 + "," + i7 + "," + i8 + "]}";
        Log.d("CameraUtil sendRadarMessage aaaaaa", str);
        send360Broadcast("radar", str);
    }

    public void sendWheelMessage(int i, boolean z) {
        String str;
        if (z) {
            str = "{\"angle\": " + i + "}";
        } else {
            str = "{\"angle\": " + (-i) + "}";
        }
        Log.d("CameraUtil sendWheelMessage aaaaaa", str);
        send360Broadcast("steering_wheel", str);
    }

    public void sendDoorMessage(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        String str = "{\"front_left\": " + (z ? 100 : 0) + ",\"front_right\": " + (z2 ? 100 : 0) + ",\"back_left\": " + (z3 ? 100 : 0) + ",\"back_right\": " + (z4 ? 100 : 0) + ",\"hood\": " + (z5 ? 100 : 0) + ",\"luggage\": " + (z6 ? 100 : 0) + "}";
        Log.d("CameraUtil sendDoorMessage aaaaaa", str);
        send360Broadcast("door", str);
    }

    public void sendPMessage(boolean z) {
        String str = z ? "on" : "off";
        Log.d("CameraUtil sendPMessage aaaaaa", str);
        send360Broadcast("p_key", str);
    }

    private void send360Broadcast(String str, String str2) {
        Intent intent = new Intent("com.atelectronic.atavm3d.toapp.carinfo");
        intent.putExtra(str, str2);
        this.mContext.sendBroadcast(intent);
    }

    public void send360SpeechBroadcast(String str) {
        Intent intent = new Intent("com.atelectronic.atavm3d.toapp.arctrl");
        intent.putExtra("speechCtrl", str);
        this.mContext.sendBroadcast(intent);
    }
}
