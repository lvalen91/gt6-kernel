package com.szchoiceway.view;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.RelativeLayout;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BaseUIView extends RelativeLayout {
    private static final String TAG = "BaseUIView";
    public boolean b360Enable;
    public boolean bSimple360Switch;
    public int mAirSupplierID;
    public int mBackCarAnfle;
    public int mCarType;
    public int mCarYear;
    public int mCustomerType;
    public int mLogoType;
    public SysProviderOpt mProvider;
    int mScreenHeight;
    int mScreenWidth;
    int mX;
    int mY;

    public void send360TouchPos(int x, int y, int state) {
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public BaseUIView(Context context) {
        this(context, null, 0, 0);
    }

    public BaseUIView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public BaseUIView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
        init();
    }

    public BaseUIView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mCarType = 0;
        this.mAirSupplierID = 0;
        this.mCustomerType = 0;
        this.mLogoType = 0;
        this.mCarYear = 0;
        this.mX = 0;
        this.mY = 0;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mBackCarAnfle = 0;
        this.bSimple360Switch = false;
        this.b360Enable = false;
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void init() {
        SysProviderOpt sysProviderOpt = new SysProviderOpt(this.mContext);
        this.mProvider = sysProviderOpt;
        this.mCustomerType = sysProviderOpt.getRecordInteger("Sys_CustomerType", this.mCustomerType);
        this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
        this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        this.mCarYear = this.mProvider.getRecordInteger("Sys_CarInfor_ID", this.mCarYear);
        this.bSimple360Switch = this.mProvider.getRecordBoolean("Sys_Simple_360_Switch_Set", false);
        this.b360Enable = this.mProvider.getRecordBoolean("Sys_360_Set", false);
    }

    public void sendTouchPosBroadcast(int x, int y, int Width, int Height, int downUpState) {
        Log.i(TAG, "sendTouchPosBroadcast: x = " + x + ", y = " + y + ", downUpState = " + downUpState);
        Intent intent = new Intent(EventUtils.ACTION_BACKCAR_TOUCHPOS_EVENT);
        intent.putExtra("xx", x);
        intent.putExtra("yy", y);
        intent.putExtra("Width", Width);
        intent.putExtra("Height", Height);
        intent.putExtra("State", downUpState);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendIRToMCU(int x, int y) {
        byte[] bArr = {65, -86, 85, (byte) x, (byte) y};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void send360Data(byte[] data) {
        byte[] bArr = new byte[data.length + 3];
        bArr[0] = 48;
        bArr[1] = 46;
        byte b = 0;
        for (int i = 0; i < data.length; i++) {
            bArr[i + 2] = data[i];
            b = (byte) (b + data[i]);
        }
        bArr[data.length + 2] = (byte) (b ^ 255);
        Log.d(TAG, "send360Data " + EventUtils.bytesToHexString(bArr));
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendCACmdLstToCanbus(int key, int keyStatus) {
        Log.i(TAG, "sendCACmdLstToCanbus: " + key + " " + keyStatus);
        SendCmdLstToCanbus(new byte[]{-54, 2, (byte) (key & 255), (byte) (keyStatus & 255)});
    }

    public void send9BCmdLstToCanbusKey(int key) {
        Log.i(TAG, "send9BCmdLstToCanbusKey: " + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -101;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        byte[] bArr2 = new byte[7];
        bArr2[0] = 48;
        ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, 6);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr2);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendCmdLstToCanbusKey(int key) {
        Log.i(TAG, "sendCmdLstToCanbusKey: " + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -102;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        int i;
        if (czData == null || czData.length == 0) {
            return;
        }
        byte b = 0;
        if (this.mAirSupplierID == 0 && ((i = this.mLogoType) == 35 || i == 33 || i == 36 || i == 37)) {
            byte[] bArr = new byte[czData.length + 3];
            bArr[0] = -1;
            bArr[1] = 85;
            for (int i2 = 0; i2 < czData.length; i2++) {
                bArr[i2 + 2] = czData[i2];
            }
            for (int i3 = 2; i3 < czData.length + 2; i3++) {
                b = (byte) (b + bArr[i3]);
            }
            bArr[czData.length + 2] = b;
            sendCanbusData(bArr);
            return;
        }
        byte[] bArr2 = new byte[czData.length + 2];
        bArr2[0] = 46;
        int i4 = 0;
        while (i4 < czData.length) {
            int i5 = i4 + 1;
            bArr2[i5] = czData[i4];
            i4 = i5;
        }
        for (int i6 = 1; i6 < czData.length + 1; i6++) {
            b = (byte) (b + bArr2[i6]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        sendCanbusData(bArr2);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData:" + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendCarKey(int key) {
        Log.i(TAG, "sendCarKey:" + key);
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = 85;
        bArr[2] = -113;
        bArr[3] = 1;
        bArr[4] = (byte) (key & 255);
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }

    public boolean isFord() {
        int i = this.mCarType;
        return i == 162 || i == 161 || i == 3 || i == 4 || i == 11 || i == 12 || i == 14 || i == 45 || i == 46;
    }
}
