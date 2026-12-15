package com.szchoiceway.eventcenter;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class USBMultiCamera {
    private static final String ACTION_USB_PERMISSION = "com.android.usb.USB_PERMISSION";
    public static final byte CAN_VERSION_CMD = 48;
    public static final byte CAN_XP_COMMON_360_INFO_CMD = 96;
    public static final int HANDLER_QUIT = 256;
    private static final String TAG = "USBMultiCamera";
    private HashMap<String, UsbDevice> deviceMap;
    private EventService mContext;
    private PendingIntent mPermissionIntent;
    private ReceiveThread receiveThread;
    private UsbManager manager = null;
    private UsbDevice mUsbDevice = null;
    private UsbInterface mInterface = null;
    private UsbDeviceConnection mDeviceConnection = null;
    private UsbEndpoint usbEpOut = null;
    private UsbEndpoint usbEpIn = null;
    private int vendorID = 1155;
    private int productID = 22352;
    ByteBuffer bufArray = ByteBuffer.wrap(new byte[512]);
    protected Handler mProcessHandler = null;
    protected boolean mbExitRecThread = false;
    private final BroadcastReceiver mUsbPermission = new BroadcastReceiver() { // from class: com.szchoiceway.eventcenter.USBMultiCamera.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (USBMultiCamera.ACTION_USB_PERMISSION.equals(intent.getAction())) {
                synchronized (this) {
                    USBMultiCamera.this.mContext.unregisterReceiver(USBMultiCamera.this.mUsbPermission);
                    UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                    if (intent.getBooleanExtra("permission", false) && USBMultiCamera.this.mUsbDevice.equals(usbDevice)) {
                        Log.d("get usb permission", "success");
                    } else {
                        Toast.makeText(context, "get usb permission failed", 0).show();
                    }
                }
            }
        }
    };

    public USBMultiCamera(EventService eventService) {
        this.mContext = eventService;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        this.mContext.registerReceiver(new UsbStateListener(), intentFilter);
        startProcessCmdThread();
        initUSB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initUSB() {
        HashMap<String, UsbDevice> map = this.deviceMap;
        if (map != null && !map.isEmpty()) {
            this.deviceMap = new HashMap<>();
        }
        UsbManager usbManager = (UsbManager) this.mContext.getSystemService("usb");
        this.manager = usbManager;
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        this.deviceMap = deviceList;
        for (UsbDevice usbDevice : deviceList.values()) {
            if (this.vendorID == usbDevice.getVendorId() && this.productID == usbDevice.getProductId()) {
                this.mUsbDevice = usbDevice;
                break;
            }
            this.mUsbDevice = null;
        }
        UsbDevice usbDevice2 = this.mUsbDevice;
        if (usbDevice2 == null) {
            Log.d(TAG, "getDevice failed");
            return;
        }
        UsbInterface usbInterface = usbDevice2.getInterface(0);
        this.mInterface = usbInterface;
        if (usbInterface == null) {
            Log.d(TAG, "getInterface failed");
            return;
        }
        int endpointCount = usbInterface.getEndpointCount();
        for (int i = 0; i < endpointCount; i++) {
            this.mInterface.getEndpoint(i);
        }
        if (endpointCount > 1 && this.mInterface.getEndpoint(1).getDirection() == 0) {
            this.usbEpOut = this.mInterface.getEndpoint(1);
        }
        if (endpointCount > 1 && 128 == this.mInterface.getEndpoint(0).getDirection()) {
            this.usbEpIn = this.mInterface.getEndpoint(0);
        }
        UsbDevice usbDevice3 = this.mUsbDevice;
        if (usbDevice3 != null && !this.manager.hasPermission(usbDevice3)) {
            Log.e("Connect", this.mUsbDevice.getVendorId() + "no permission");
            Log.d("init", "get permission");
            this.mPermissionIntent = PendingIntent.getBroadcast(this.mContext, 0, new Intent(ACTION_USB_PERMISSION), 0);
            IntentFilter intentFilter = new IntentFilter(ACTION_USB_PERMISSION);
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            this.mContext.registerReceiver(this.mUsbPermission, intentFilter);
            this.manager.requestPermission(this.mUsbDevice, this.mPermissionIntent);
        }
        connect();
    }

    private void connect() {
        this.receiveThread = new ReceiveThread();
        if (this.mInterface == null) {
            return;
        }
        UsbDeviceConnection usbDeviceConnectionOpenDevice = this.manager.openDevice(this.mUsbDevice);
        this.mDeviceConnection = usbDeviceConnectionOpenDevice;
        if (usbDeviceConnectionOpenDevice == null) {
            Log.e("Connect", "Error");
            return;
        }
        if (usbDeviceConnectionOpenDevice.claimInterface(this.mInterface, true)) {
            Log.d("Connect", this.vendorID + "success");
            this.receiveThread.start();
            sendCmdLst(new byte[]{EventUtils.CMD_MODE_POWERON, 1, 1});
            sendCmdLst(new byte[]{-112, 1, 48});
            sendCmdLst(new byte[]{-112, 1, 96});
            return;
        }
        Log.e("Connect", "Error");
        this.mDeviceConnection.close();
    }

    public void sendCmdLst(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 2];
        byte b = 0;
        bArr2[0] = 46;
        int i = 0;
        while (i < bArr.length) {
            int i2 = i + 1;
            bArr2[i2] = bArr[i];
            i = i2;
        }
        for (int i3 = 1; i3 < bArr.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[bArr.length + 1] = (byte) (b ^ EventUtils.CAR_AIR_KEY_NONE);
        sendUsbData(bArr2);
    }

    private void sendUsbData(byte[] bArr) {
        UsbEndpoint usbEndpoint;
        UsbEndpoint usbEndpoint2;
        byte[] bArr2 = new byte[64];
        Arrays.fill(bArr2, (byte) -1);
        int i = 0;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        UsbDeviceConnection usbDeviceConnection = this.mDeviceConnection;
        int iBulkTransfer = (usbDeviceConnection == null || (usbEndpoint2 = this.usbEpOut) == null) ? -1 : usbDeviceConnection.bulkTransfer(usbEndpoint2, bArr2, 64, 100);
        if (iBulkTransfer < 0) {
            do {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                UsbDeviceConnection usbDeviceConnection2 = this.mDeviceConnection;
                if (usbDeviceConnection2 != null && (usbEndpoint = this.usbEpOut) != null) {
                    iBulkTransfer = usbDeviceConnection2.bulkTransfer(usbEndpoint, bArr2, 64, 100);
                }
                if (iBulkTransfer < 0) {
                    i++;
                    Log.w("sendMsg", "send retry " + i);
                    if (iBulkTransfer != -1) {
                        break;
                    }
                } else {
                    break;
                }
            } while (i < 3);
        }
        if (iBulkTransfer < 0) {
            Log.d("send failed", "res:" + iBulkTransfer + "  " + bytesToHexString(bArr2));
        } else {
            Log.d("send success", "res:" + iBulkTransfer + "  " + bytesToHexString(bArr2));
        }
        Log.d("res", iBulkTransfer + "");
    }

    private class ReceiveThread extends Thread {
        private ReceiveThread() {
        }

        /* JADX INFO: Infinite loop detected, blocks: 22, insns: 0 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (true) {
                try {
                    byte[] bArr = new byte[64];
                    if (USBMultiCamera.this.mDeviceConnection != null && USBMultiCamera.this.usbEpIn != null && USBMultiCamera.this.mDeviceConnection.bulkTransfer(USBMultiCamera.this.usbEpIn, bArr, 64, 100) > 0) {
                        Log.d("receiveData", USBMultiCamera.this.bytesToHexString(bArr));
                        parseRxData(bArr);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public void parseRxData(byte[] bArr) {
            USBMultiCamera.this.bufArray.put(bArr, 0, bArr.length);
            USBMultiCamera.this.bufArray.flip();
            int i = -1;
            int iPosition = 0;
            char c = 0;
            int iPosition2 = 0;
            while (USBMultiCamera.this.bufArray.hasRemaining()) {
                byte b = USBMultiCamera.this.bufArray.get();
                if (c == 0 && b == 46) {
                    iPosition2 = USBMultiCamera.this.bufArray.position();
                } else if (c == 1 && b == 46) {
                    iPosition2 = USBMultiCamera.this.bufArray.position();
                } else if (c == 1 && b != 46) {
                    c = 2;
                } else if (c == 2) {
                    i = b & EventUtils.CAR_AIR_KEY_NONE;
                    c = 3;
                } else if (i >= 0 && c == 3 && USBMultiCamera.this.bufArray.position() == iPosition2 + i + 3) {
                    iPosition = USBMultiCamera.this.bufArray.position();
                    int iLimit = USBMultiCamera.this.bufArray.limit();
                    USBMultiCamera.this.bufArray.position(iPosition2 - 1);
                    USBMultiCamera.this.bufArray.limit(iPosition);
                    int iRemaining = USBMultiCamera.this.bufArray.remaining();
                    byte[] bArr2 = new byte[iRemaining];
                    USBMultiCamera.this.bufArray.get(bArr2, 0, iRemaining);
                    USBMultiCamera.this.parseCmdEvt(bArr2);
                    USBMultiCamera.this.bufArray.position(iPosition);
                    USBMultiCamera.this.bufArray.limit(iLimit);
                    i = -1;
                    c = 0;
                    iPosition2 = iPosition;
                }
                c = 1;
            }
            USBMultiCamera.this.bufArray.position(iPosition);
            USBMultiCamera.this.bufArray.compact();
            USBMultiCamera.this.mbExitRecThread = true;
            if (USBMultiCamera.this.bufArray.remaining() < 256) {
                USBMultiCamera.this.bufArray.clear();
            }
        }
    }

    public void parseCmdEvt(byte[] bArr) {
        Log.i(TAG, "parseCmdEvt  ==== " + bytesToHexString(bArr));
        if (checkSum(bArr)) {
            Log.i(TAG, "check sum =trueaaa:: " + bytesToHexString(bArr));
            try {
                Handler handler = this.mProcessHandler;
                if (handler != null) {
                    this.mProcessHandler.sendMessage(handler.obtainMessage(bArr[1], bArr));
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Log.i(TAG, "check sum =error:: " + bytesToHexString(bArr));
    }

    public boolean checkSum(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            byte b = 0;
            for (int i = 1; i < bArr.length - 1; i++) {
                b = (byte) (b + bArr[i]);
            }
            if (((byte) (b ^ EventUtils.CAR_AIR_KEY_NONE)) == bArr[bArr.length - 1]) {
                return true;
            }
        }
        return false;
    }

    public void stopProcessCmdThread() {
        Handler handler = this.mProcessHandler;
        if (handler != null) {
            handler.sendEmptyMessage(256);
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.USBMultiCamera.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    USBMultiCamera.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.eventcenter.USBMultiCamera.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what == 256) {
                                Looper.myLooper().quit();
                                USBMultiCamera.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) message.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            Log.i(USBMultiCamera.TAG, "handleMessage: " + EventUtils.bytesToHexString(bArr));
                            USBMultiCamera.this.SendAck();
                            try {
                                Log.d("bybuf", USBMultiCamera.this.bytesToHexString(bArr));
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(USBMultiCamera.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bArr) {
                            byte b = bArr[1];
                            if (b == 48) {
                                OnHandleCanVersionCmd(bArr);
                            } else {
                                if (b != 96) {
                                    return;
                                }
                                OnHandleCan360InfoCmd(bArr);
                            }
                        }

                        public void OnHandleCan360InfoCmd(byte[] bArr) {
                            Log.i(USBMultiCamera.TAG, "OnHandleCan360InfoCmd: " + USBMultiCamera.this.bytesToHexString(bArr));
                            Intent intent = new Intent(EventUtils.ZXW_ACTION_XP_F150_360_EVT);
                            intent.putExtra(EventUtils.ZXW_ACTION_XP_F150_360_EVT_DATA, bArr);
                            USBMultiCamera.this.mContext.sendBroadcast(intent);
                        }

                        public void OnHandleCanVersionCmd(byte[] bArr) {
                            Log.i(USBMultiCamera.TAG, "OnHandleCanVersionCmd: " + USBMultiCamera.this.bytesToHexString(bArr));
                            String str = new String(bArr, 3, bArr.length - 4);
                            Log.i(USBMultiCamera.TAG, "strCanVer: " + str);
                            USBMultiCamera.this.mContext.mStrUSBMultiCameraVer = str;
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SendAck() {
        sendUsbData(new byte[]{-1});
    }

    private class UsbStateListener extends BroadcastReceiver {
        private UsbStateListener() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                USBMultiCamera.this.initUSB();
            } else if (action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                USBMultiCamera.this.initUSB();
            }
        }
    }

    public String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & EventUtils.CAR_AIR_KEY_NONE);
            sb.append("0x");
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString + " ");
        }
        return sb.toString();
    }
}
