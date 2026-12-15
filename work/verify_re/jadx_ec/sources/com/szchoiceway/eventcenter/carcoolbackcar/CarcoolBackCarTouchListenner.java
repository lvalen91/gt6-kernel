package com.szchoiceway.eventcenter.carcoolbackcar;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class CarcoolBackCarTouchListenner implements View.OnTouchListener {
    private static final String TAG = "CarcoolBackCarTouchListenner";
    private EventService context;
    private SysProviderOpt mProvider;

    public CarcoolBackCarTouchListenner(EventService eventService) {
        this.context = eventService;
        this.mProvider = SysProviderOpt.createInstantProvider(eventService);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != R.id.vwBack) {
            return false;
        }
        int x = ((int) motionEvent.getX()) - 1;
        int y = (int) motionEvent.getY();
        int width = view.getWidth();
        int height = view.getHeight();
        int i = (int) (this.mProvider.getRecordInteger(SysProviderOpt.SYS_HAMAN_SETTING, 0) == 1 ? ((((double) x) * 1.0d) / ((double) width)) * 800.0d : (((((double) x) * 1.0d) / ((double) width)) * 960.0d) + 160.0d + 30.0d);
        int i2 = (int) (((((double) y) * 1.0d) / ((double) height)) * 480.0d);
        Log.e("onTouch5588", i + "==============" + i2);
        int action = motionEvent.getAction();
        if (action == 0) {
            sendCarCoolCanBusPos(i, i2, (byte) 1);
        } else if (action == 1) {
            sendCarCoolCanBusPos(i, i2, (byte) 0);
        } else if (action == 2) {
            sendCarCoolCanBusPos(i, i2, (byte) 2);
        }
        return true;
    }

    private void sendCarCoolCanBusPos(int i, int i2, byte b) {
        byte[] bArr = new byte[10];
        bArr[0] = -1;
        bArr[1] = EventUtils.MCU_KEY_RETURN;
        bArr[2] = -120;
        bArr[3] = 5;
        bArr[4] = b;
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
        bArr[7] = (byte) ((i2 >> 8) & 255);
        bArr[8] = (byte) (i2 & 255);
        bArr[9] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8]);
        Log.e("sendCarCoolCanBusPos", EventUtils.bytesToHexString(bArr));
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData:" + EventUtils.bytesToHexString(bArr));
        byte[] bArr2 = new byte[bArr.length + 2];
        bArr2[0] = 13;
        bArr2[1] = 8;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        EventService eventService = this.context;
        if (eventService != null) {
            eventService.sendCanbusData(bArr2);
        }
    }
}
