package com.szchoiceway.eventcenter.manager;

import android.content.Context;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.IniFile;
import com.szchoiceway.eventcenter.utils.ThreadUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class IMEIBackupFileManage {
    private static char[] CHECKS = "0987654321".toCharArray();
    public static final String FILE_PATH = "/mnt/privdata1/zxwIMEIFile";
    private static final String TAG = "IMEIBackupFileManage";
    private EventService mContext;
    private IniFile mConfigfile = null;
    private boolean mEtImeiSuccess = false;
    private final Runnable mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.IMEIBackupFileManage$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.showSuccess();
        }
    };
    protected Toast mTip = null;

    public IMEIBackupFileManage(EventService eventService) {
        this.mContext = eventService;
        Log.i(TAG, "IMEIBackupFileManage mContext: " + this.mContext);
        initIMEIBackup();
    }

    public void onDestroy() {
        Log.i(TAG, "onDestroy: ");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #1 {Exception -> 0x0044, blocks: (B:3:0x0002, B:5:0x000f, B:6:0x0012, B:9:0x001d, B:10:0x0020, B:14:0x0038, B:16:0x003c, B:13:0x0035), top: B:24:0x0002, inners: #0, #2 }] */
    public void initIMEIBackup() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.createNewFile();
                try {
                    Runtime.getRuntime().exec("chmod 777 /mnt/privdata1/zxwIMEIFile");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    Runtime.getRuntime().exec("chmod 777 /dev/smd8 \n");
                    SystemProperties.set("sys.apk_path", "chmod 777 /dev/smd8 \n");
                    SystemProperties.set("ctl.start", "install_apk");
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                if (this.mConfigfile == null) {
                    this.mConfigfile = new IniFile(file);
                }
            } else {
                Runtime.getRuntime().exec("chmod 777 /dev/smd8 \n");
                SystemProperties.set("sys.apk_path", "chmod 777 /dev/smd8 \n");
                SystemProperties.set("ctl.start", "install_apk");
                if (this.mConfigfile == null) {
                    this.mConfigfile = new IniFile(file);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        Log.i(TAG, "initIMEIBackup: ");
    }

    public void saveBackup(String str, String str2) {
        Log.i(TAG, "saveBackup start Imei0: " + str + ", Imei1: " + str2);
        try {
            if (this.mConfigfile == null) {
                this.mConfigfile = new IniFile(FILE_PATH);
            }
            String str3 = this.mConfigfile.get("zxw_IMEI", "imei_slot0");
            String str4 = this.mConfigfile.get("zxw_IMEI", "imei_slot1");
            Log.i(TAG, "saveBackup keyImei0: " + str3 + ", keyImei1: " + str4);
            if (str3.equals(str) && str4.equals(str2)) {
                return;
            }
            boolean z = false;
            boolean z2 = true;
            if (str.length() >= 15) {
                this.mConfigfile.set("zxw_IMEI", "imei_slot0", str);
                z = true;
            }
            if (str2.length() >= 15) {
                this.mConfigfile.set("zxw_IMEI", "imei_slot1", str2);
            } else {
                z2 = z;
            }
            Log.i(TAG, "saveBackup bRet: " + z2);
            if (z2) {
                this.mConfigfile.save();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.d(TAG, "saveBackup success!");
    }

    public void readBackup() {
        Log.i(TAG, "readBackup: ");
        checkState();
        try {
            if (this.mConfigfile == null) {
                this.mConfigfile = new IniFile(FILE_PATH);
            }
            String str = this.mConfigfile.get("zxw_IMEI", "imei_slot0");
            String str2 = this.mConfigfile.get("zxw_IMEI", "imei_slot1");
            Log.i(TAG, "readBackup getImei0: " + str);
            Log.i(TAG, "readBackup getImei1: " + str2);
            if (!TextUtils.isEmpty(str)) {
                SystemProperties.set("persist.imei.slot0", str);
                Log.i(TAG, "setIMEI: set persist.imei.slot0  imei = " + str);
                setIMEI0(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                SystemProperties.set("persist.imei.slot1", str2);
                Log.i(TAG, "setIMEI: set persist.imei.slot1  imei = " + str2);
                setIMEI1(str2);
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                String str3 = SystemProperties.get("ro.serialno", "3d1ae5c1");
                Log.i(TAG, "readBackup getCPUid: " + str3);
                String strOnCreateNewIMEI = onCreateNewIMEI(str3);
                SystemProperties.set("persist.imei.slot0", strOnCreateNewIMEI);
                SystemProperties.set("persist.imei.slot1", strOnCreateNewIMEI);
                setNewIMEI(strOnCreateNewIMEI);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setIMEI0(String str) throws Throwable {
        if (imeiEnable(str)) {
            String strRegularImei = regularImei(str);
            if (TextUtils.isEmpty(strRegularImei)) {
                return;
            }
            String str2 = "at+nvrw=1,550,0,\"" + strRegularImei + "\"\r\n";
            Log.i(TAG, "setIMEI0Restore: imei1 command = " + str2);
            echoCommand(str2);
        }
    }

    public void setIMEI1(String str) throws Throwable {
        if (imeiEnable(str)) {
            String strRegularImei = regularImei(str);
            if (TextUtils.isEmpty(strRegularImei)) {
                return;
            }
            String str2 = "at+nvrw=1,550,1,\"" + strRegularImei + "\"\r\n";
            Log.i(TAG, "setIMEI1Restore: imei1 command = " + str2);
            echoCommand(str2);
        }
    }

    private void setNewIMEI(String str) throws Throwable {
        Log.i(TAG, "setNewIMEI Imei: " + str);
        setIMEI0(str);
        setIMEI1(str);
    }

    public String onCreateNewIMEI(String str) {
        String strHexToString;
        if (TextUtils.isEmpty(str) || str.length() < 8) {
            strHexToString = "00000000";
        } else {
            try {
                strHexToString = HexToString(str.substring(0, 8));
            } catch (Exception e) {
                e.printStackTrace();
                strHexToString = "00000000";
            }
        }
        try {
            int iNextInt = new Random().nextInt(9000) + 1000;
            Log.i(TAG, "number = " + iNextInt);
            StringBuilder sb = new StringBuilder();
            sb.append("86");
            sb.append(iNextInt);
            sb.append(strHexToString);
            String string = sb.toString();
            Log.i(TAG, "onCreateNewIMEI strNumber8: " + string);
            int iIsValidLuhn = isValidLuhn(string);
            Log.i(TAG, "onCreateNewIMEI iChecksum: " + iIsValidLuhn);
            sb.append(iIsValidLuhn);
            Log.i(TAG, "onCreateNewIMEI 123 stringBuilder.toString(): " + sb.toString());
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String HexToString(String str) {
        Log.i(TAG, "HexToString hex: " + str);
        String upperCase = str.toUpperCase();
        int length = upperCase.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char cCharAt = upperCase.charAt(i);
            sb.append((cCharAt < '0' || cCharAt > '9') ? (cCharAt - '7') % 10 : cCharAt - '0');
            Log.i(TAG, "HexToString stringBuilder.toString(): " + sb.toString());
        }
        return sb.toString();
    }

    public int isValidLuhn(String str) {
        if (str == null) {
            return 0;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length - 1;
        int i = 0;
        int i2 = 1;
        while (length >= 0) {
            if (charArray[length] < '0' || charArray[length] > '9') {
                return 0;
            }
            int i3 = (charArray[length] - '0') << (i2 & 1);
            i += (i3 % 10) + (i3 / 10);
            length--;
            i2++;
        }
        int i4 = CHECKS[i % 10] - '0';
        Log.i(TAG, "isValidLuhn iChecksum: " + i4);
        return i4;
    }

    public boolean imeiEnable(String str) {
        return !TextUtils.isEmpty(str) && str.length() == 15 && ("8".equals(str.substring(0, 1)) || "9".equals(str.substring(0, 1)) || "3".equals(str.substring(0, 1)));
    }

    public String regularImei(String str) {
        String str2;
        try {
            StringBuilder sb = new StringBuilder();
            String strSubstring = str.substring(0, 1);
            if ("8".equals(strSubstring)) {
                str2 = "088A";
            } else if ("9".equals(strSubstring)) {
                str2 = "089A";
            } else {
                if (!"3".equals(strSubstring)) {
                    return "";
                }
                str2 = "083A";
            }
            sb.append(str2);
            int i = 1;
            while (i < str.length()) {
                int i2 = i + 2;
                String strSubstring2 = str.substring(i, i2);
                if (strSubstring2 != null && strSubstring2.length() == 2) {
                    int i3 = Integer.parseInt(strSubstring2);
                    String strValueOf = String.valueOf(((i3 % 10) * 10) + (i3 / 10));
                    if (strValueOf.length() == 1) {
                        strValueOf = "0" + strValueOf;
                    }
                    Log.i(TAG, "regularImei: valueOf = " + strValueOf);
                    sb.append(strValueOf);
                }
                i = i2;
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void echoCommand(String str) throws Throwable {
        showTipString(this.mContext, "Start setting IMEI");
        this.mEtImeiSuccess = false;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream("/dev/smd8");
                    try {
                        fileOutputStream2.write(str.getBytes());
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        fileOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        ThreadUtil.get().removeCallbacks(this.mRunnable);
                        ThreadUtil.runInUiThread(this.mRunnable, 4000L);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
            ThreadUtil.get().removeCallbacks(this.mRunnable);
            ThreadUtil.runInUiThread(this.mRunnable, 4000L);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void showSuccess() {
        Log.i(TAG, "showSuccess mEtImeiSuccess: = " + this.mEtImeiSuccess);
        if (this.mEtImeiSuccess) {
            this.mEtImeiSuccess = false;
            showTipString(this.mContext, "设置IMEI成功，重启生效");
        } else {
            showTipString(this.mContext, "Failed to set IMEI");
        }
    }

    public void checkState() {
        ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.IMEIBackupFileManage.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                SystemClock.sleep(3000L);
                FileInputStream fileInputStream = null;
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream("/dev/smd8");
                        try {
                            byte[] bArr = new byte[512];
                            while (true) {
                                int i = fileInputStream2.read(bArr);
                                Log.i(IMEIBackupFileManage.TAG, "checkState: read = " + i);
                                String str = new String(bArr, 0, i);
                                Log.i(IMEIBackupFileManage.TAG, "checkState: value = " + str);
                                if (!TextUtils.isEmpty(str) && str.contains("OK")) {
                                    IMEIBackupFileManage.this.mEtImeiSuccess = true;
                                }
                                SystemClock.sleep(1000L);
                            }
                        } catch (Exception e) {
                            e = e;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    public void showTipString(Context context, String str) {
        try {
            Toast toast = this.mTip;
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(context, str, 0);
            this.mTip = toastMakeText;
            toastMakeText.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
