package com.szchoiceway.eventcenter.utils;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothUtil {
    private static String TAG = "BluetoothUtil";
    static UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    public static boolean openOrCloseBluetooth(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter.isEnabled()) {
            return bluetoothAdapter.disable();
        }
        return bluetoothAdapter.enable();
    }

    public static boolean isBluetoothOpen(BluetoothAdapter bluetoothAdapter) {
        return bluetoothAdapter.isEnabled();
    }

    public static String getBluetoothName(BluetoothAdapter bluetoothAdapter) {
        return bluetoothAdapter.getName();
    }

    public static boolean setBluetoothName(BluetoothAdapter bluetoothAdapter, String str) {
        return bluetoothAdapter.setName(str);
    }

    public static void startScan(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter.isDiscovering()) {
            return;
        }
        bluetoothAdapter.startDiscovery();
    }

    public static void stopScan(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter.isDiscovering()) {
            bluetoothAdapter.cancelDiscovery();
        }
    }

    public static Set<BluetoothDevice> getPairedDevices(BluetoothAdapter bluetoothAdapter) {
        return bluetoothAdapter.getBondedDevices();
    }

    public static void connectBluetooth(Context context, BluetoothAdapter bluetoothAdapter, String str) {
        try {
            if (bluetoothAdapter.isDiscovering()) {
                bluetoothAdapter.cancelDiscovery();
                Thread.sleep(100L);
            }
            BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
            int bondState = remoteDevice.getBondState();
            Log.i(TAG, "connectBluetooth bondState: " + bondState);
            if (bondState == 10) {
                remoteDevice.createBond();
            } else {
                if (bondState != 12) {
                    return;
                }
                try {
                    remoteDevice.getClass().getMethod("connect", new Class[0]).invoke(remoteDevice, new Object[0]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean isDeviceConnected(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            return bluetoothAdapter.getRemoteDevice(str).isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void disconnectBluetooth(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
            remoteDevice.getClass().getMethod("disconnect", new Class[0]).invoke(remoteDevice, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void unPairBluetooth(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            bluetoothAdapter.getRemoteDevice(str).removeBond();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setPin(BluetoothAdapter bluetoothAdapter, String str, String str2) {
        try {
            BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
            Log.i(TAG, "setPin returnValue: " + ((Boolean) remoteDevice.getClass().getMethod("setPin", byte[].class).invoke(remoteDevice, str2.getBytes())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void createBond(BluetoothAdapter bluetoothAdapter, String str) {
        try {
            BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
            Log.i(TAG, "createBond returnValue: " + ((Boolean) remoteDevice.getClass().getMethod("createBond", new Class[0]).invoke(remoteDevice, new Object[0])));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
