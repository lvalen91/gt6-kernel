package com.szchoiceway.eventcenter;

import android.content.Context;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;
import android.util.Log;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.crypto.PBKDF2.BinTools;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class TouchPaneCfg {
    private static String TAG = "TouchPaneCfg";
    private String TOUCH_PANE_CFG_FILE_PATH = "/storage/usb_storage/TouchPaneParam.cfg";
    private String TOUCH_PANE_OLD_CFG_FILE_PATH = "/storage/usb_storage/TouchPaneParam.cfg.bak";

    private void loadPath() {
    }

    public static String searchDir(Context context, String str) {
        List<VolumeInfo> volumes = ((StorageManager) context.getSystemService(StorageManager.class)).getVolumes();
        Collections.sort(volumes, VolumeInfo.getDescriptionComparator());
        for (VolumeInfo volumeInfo : volumes) {
            if (volumeInfo.getType() == 0 && volumeInfo.isMountedReadable()) {
                File file = new File(volumeInfo.getPath() + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                if (file.exists()) {
                    return file.getPath();
                }
            }
        }
        return null;
    }

    public void loadTouchCfgFile(Context context) {
        Log.i(TAG, "loadTouchCfgFile start");
        this.TOUCH_PANE_CFG_FILE_PATH = searchDir(context, "TouchPaneParam.cfg");
        Log.i(TAG, "loadTouchCfgFile TOUCH_PANE_CFG_FILE_PATH: " + this.TOUCH_PANE_CFG_FILE_PATH);
        if (this.TOUCH_PANE_CFG_FILE_PATH == null) {
            return;
        }
        File file = new File(this.TOUCH_PANE_CFG_FILE_PATH);
        if (!file.exists() || !file.isFile() || !file.canRead()) {
            return;
        }
        readTouchPaneCfg(context);
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                writeTouchPaneCfg(context, bufferedReader.readLine());
                bufferedReader.close();
                fileInputStream2.close();
            } catch (IOException e) {
                e = e;
                fileInputStream = fileInputStream2;
                e.printStackTrace();
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    public void writeTouchPaneCfg(Context context, String str) {
        String strReplace = str.replace("0x", "").replace(",", "");
        Log.i(TAG, "writeTouchPaneCfg strCfgData len = " + (strReplace.length() / 2));
        if (strReplace.length() / 2 != 186) {
            Toast.makeText(context, "无效的TouchPaneParam.cfg文件！！", 1).show();
            return;
        }
        byte[] bArrHexStringToBytes = hexStringToBytes(strReplace);
        if (bArrHexStringToBytes == null) {
            return;
        }
        bArrHexStringToBytes[0] = 0;
        byte b = 0;
        for (int i = 0; i < bArrHexStringToBytes.length - 2; i++) {
            b = (byte) (b + bArrHexStringToBytes[i]);
        }
        bArrHexStringToBytes[bArrHexStringToBytes.length - 2] = (byte) (((b ^ EventUtils.CAR_AIR_KEY_NONE) + 1) & 255);
        bArrHexStringToBytes[bArrHexStringToBytes.length - 1] = 1;
        Log.i(TAG, "writeScreenTouchCfg: " + bytesToHexStringEx(bArrHexStringToBytes, ","));
        File file = new File("/proc/gt9xx_config");
        FileOutputStream fileOutputStream = null;
        if (file.exists() && file.canWrite()) {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArrHexStringToBytes);
                    Log.i(TAG, "writeTouchPaneCfg write touch param success.");
                    Toast.makeText(context, "写触摸屏参数成功", 1).show();
                    fileOutputStream2.close();
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    Log.i(TAG, "writeTouchPaneCfg write touch param fail.");
                    Toast.makeText(context, "写触摸屏参数失败", 1).show();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
        } else {
            Log.i(TAG, "writeTouchPaneCfg path [/proc/gt9xx_config] error.");
            Toast.makeText(context, "没找到路径[/proc/gt9xx_config]，请先更新OS！！", 4000).show();
        }
    }

    public void readTouchPaneCfg(Context context) {
        String line;
        BufferedReader bufferedReader;
        File file = new File("/proc/gt9xx_config");
        if (file.exists() && file.isFile() && file.canRead()) {
            BufferedWriter bufferedWriter = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    line = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                        Log.i(TAG, "readTouchPaneCfg oldCfgData = " + line);
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        Log.i(TAG, "readTouchPaneCfg read touch pane cfg error ");
                    }
                } catch (IOException e3) {
                    e = e3;
                    line = "";
                }
            } catch (IOException e4) {
                e = e4;
                line = "";
                bufferedReader = null;
            }
            if (line != null && line.length() > 0) {
                this.TOUCH_PANE_OLD_CFG_FILE_PATH = searchDir(context, "") + "/TouchPaneParam.cfg.bak";
                Log.i(TAG, "readTouchPaneCfg TOUCH_PANE_OLD_CFG_FILE_PATH: " + this.TOUCH_PANE_OLD_CFG_FILE_PATH);
                File file2 = new File(this.TOUCH_PANE_OLD_CFG_FILE_PATH);
                if (!file2.exists()) {
                    try {
                        file2.createNewFile();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file2));
                    try {
                        bufferedWriter2.write(line);
                        bufferedWriter2.append((CharSequence) "\n");
                        bufferedWriter2.close();
                        Log.i(TAG, "readTouchPaneCfg sava old cfg success.");
                    } catch (IOException e6) {
                        e = e6;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        Log.i(TAG, "readTouchPaneCfg sava old cfg fail.");
                    }
                } catch (IOException e8) {
                    e = e8;
                }
            } else {
                Log.i(TAG, "readTouchPaneCfg oldCfgData == 0");
            }
        } else {
            Log.i("readTouchPaneCfg", "path [/proc/gt9xx_config] error.");
            Toast.makeText(context, "没找到路径[/proc/gt9xx_config]，请先更新OS！！", 4000).show();
        }
    }

    private byte charToByte(char c) {
        return (byte) BinTools.hex.indexOf(c);
    }

    private byte[] hexStringToBytes(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (charToByte(charArray[i2 + 1]) | (charToByte(charArray[i2]) << 4));
        }
        return bArr;
    }

    private String bytesToHexStringEx(byte[] bArr, String str) {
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
            sb.append(hexString + str);
        }
        return sb.toString();
    }
}
