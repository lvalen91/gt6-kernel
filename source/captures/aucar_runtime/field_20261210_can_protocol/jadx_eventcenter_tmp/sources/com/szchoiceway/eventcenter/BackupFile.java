package com.szchoiceway.eventcenter;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemProperties;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.szchoiceway.eventcenter.model.InitXmlFile;
import com.szchoiceway.eventcenter.utils.CopyUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BackupFile {
    public static final String DIR_PATH = "/mnt/privdata1/.zxwfactory";
    public static final String FILE_PATH = "/mnt/privdata1/.zxwfactory/factorySet.xml";
    private static final String TAG = "BackupFile";
    private Context mContext;
    private int mHeight;
    private SysProviderOpt mProvider;
    private int mWidth;
    private String PrivdataPath = "/mnt/privdata1";
    private String mVehicleType = "0";
    private String mCanCarType = "0";
    private String mAirSupplierID = "0";
    private String mLogoType = "0";
    private String mCarInforId = "0";
    private String mMultipleCamera = "0";
    private String m360CameraResolution = "0";
    private String mUINumber = "0";
    private String mUIStyle = "0";
    private String mLuhuScreenSet = "0";
    private String mATSUiSet = "0";
    private InitXmlFile mConfigfile = null;
    private String[] mSysProviderOpt = {SysProviderOpt.SYS_CUSTOMER_TYPE_KEY, SysProviderOpt.SYS_CUSTOMER_NAME_KEY, SysProviderOpt.SYS_UI_NUMBER_KEY, SysProviderOpt.SYS_UI_STYLE_KEY, SysProviderOpt.SYS_LANDSCAPE_KEY, SysProviderOpt.SYS_SCREEN_FRAME_RATE, SysProviderOpt.SYS_SCREEN_PANELTYPE_NAME_KEY, SysProviderOpt.SYS_SCREEN_CHIP_NAME_KEY, SysProviderOpt.SYS_SCREEN_CHIP_KEY, SysProviderOpt.SYS_SCREEN_WIDTH_KEY, SysProviderOpt.SYS_SCREEN_HEIGHT_KEY, SysProviderOpt.SYS_SCREEN_PANELTYPE_KEY, SysProviderOpt.SYS_TOUCHTYPE_KEY, SysProviderOpt.SYS_BIT_DEPTH_KEY, SysProviderOpt.SYS_CAR_TYPE_KEY, SysProviderOpt.SYS_LOGO_TYPE_KEY, SysProviderOpt.SYS_CARINFOR_ID, SysProviderOpt.SYS_CAMRY_AIR_SUPPLIER_KEY, SysProviderOpt.SYS_MULTIPLE_CAMERAS_KEY, SysProviderOpt.SET_360CAMERA_RESOLUTION_KEY, SysProviderOpt.SYS_6806_8836_SCREEN_SET, SysProviderOpt.SYS_ASTL_UI_SETTING};

    public BackupFile(Context context, SysProviderOpt sysProviderOpt) {
        this.mContext = context;
        this.mProvider = sysProviderOpt;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels;
        Log.i(TAG, "BackupFile: mWidth = " + this.mWidth + ", mHeight = " + this.mHeight);
        Log.i(TAG, "BackupFile sysProviderOpt: " + sysProviderOpt);
    }

    private boolean getCmdResult() {
        return SystemProperties.get("sys.apk_path").equals("true");
    }

    private String readLine(BufferedReader bufferedReader, int i) {
        try {
            StringBuilder sb = new StringBuilder("");
            while (true) {
                int i2 = bufferedReader.read();
                if (i2 == 10 || i <= 0) {
                    break;
                }
                sb.append((char) i2);
                i--;
            }
            if (i <= 0) {
                return null;
            }
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void runCmd(String str) {
        Log.i(TAG, "runCmd: cmd = " + str);
        SystemProperties.set("sys.apk_path", str);
        SystemProperties.set("ctl.start", "install_apk");
    }

    public void clearFile() {
        byte[] bArr = new byte[92274688];
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(FILE_PATH));
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.close();
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            } catch (FileNotFoundException e3) {
                e3.printStackTrace();
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    public void copyAnimation(String str) {
        Log.d(TAG, "path " + str);
        if (str == null) {
            return;
        }
        String str2 = str + "/bootanimation.zip";
        if (new File(str2).exists()) {
            runCmd("cp " + str2 + " /mnt/privdata1/bootanimation.zip\n");
            boolean cmdResult = false;
            boolean cmdResult2 = false;
            while (!cmdResult2) {
                cmdResult2 = getCmdResult();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Log.d(TAG, "copy " + cmdResult2);
            }
            runCmd("chmod a+r  /mnt/privdata1/bootanimation.zip\n");
            while (!cmdResult) {
                cmdResult = getCmdResult();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                Log.d(TAG, "chmod " + cmdResult);
            }
        }
    }

    public void copyAnimationTs(String str) {
        Log.d(TAG, "path " + str);
        if (str == null) {
            return;
        }
        String str2 = str + "/zxwbootanimation.ts";
        if (new File(str2).exists()) {
            runCmd("cp " + str2 + " /data/local/zxwbootanimation.ts\n");
            boolean cmdResult = false;
            boolean cmdResult2 = false;
            while (!cmdResult2) {
                cmdResult2 = getCmdResult();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Log.d(TAG, "copy " + cmdResult2);
            }
            runCmd("chmod a+r  /data/local/zxwbootanimation.ts\n");
            while (!cmdResult) {
                cmdResult = getCmdResult();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                Log.d(TAG, "chmod " + cmdResult);
            }
        }
    }

    public boolean readBackup() {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(new File(FILE_PATH)));
                try {
                    bufferedReader2.mark(200);
                    char[] cArr = new char[200];
                    bufferedReader2.read(cArr, 0, 200);
                    if (!new String(cArr).contains("\n")) {
                        return false;
                    }
                    bufferedReader2.reset();
                    String line = readLine(bufferedReader2, 1024);
                    if (line != null && line.contains("Head")) {
                        int i = Integer.parseInt(line.split(":")[1]);
                        int i2 = 0;
                        while (i2 < i) {
                            String line2 = readLine(bufferedReader2, 1024);
                            Log.d(TAG, "str =======> " + line2);
                            if (line2 == null || line2.equals("End")) {
                                break;
                                break;
                            }
                            String[] strArrSplit = line2.split("[|]");
                            if (strArrSplit.length >= 2) {
                                if (!strArrSplit[0].equals("Sys_custom_factory_password")) {
                                    this.mProvider.updateRecord(strArrSplit[0], strArrSplit[1]);
                                }
                                i2++;
                            }
                        }
                        bufferedReader2.close();
                        clearFile();
                        Log.d(TAG, "readBackup success!");
                        return true;
                    }
                    return false;
                } catch (IOException e) {
                    e = e;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return false;
                } catch (Exception e3) {
                    e = e3;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    return false;
                }
            } catch (FileNotFoundException e5) {
                e5.printStackTrace();
                return false;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Exception e7) {
            e = e7;
        }
    }

    public void saveAirProtocolFile(String str) {
        String str2 = str + "/AirProtocol.xml";
        if (str2 == null) {
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            CopyUtils.copyFile(file, "/data/local/AirProtocol.xml");
        }
    }

    public void saveBackup() {
        clearFile();
        File file = new File(FILE_PATH);
        ArrayList<String> arrayListQueryRecordItemName = this.mProvider.queryRecordItemName();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(("Head:" + arrayListQueryRecordItemName.size() + "\n").getBytes());
                    for (String str : arrayListQueryRecordItemName) {
                        fileOutputStream2.write((str + "|" + this.mProvider.getRecordValue(str) + "\n").getBytes());
                    }
                    fileOutputStream2.write("End\n".getBytes());
                    fileOutputStream2.close();
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (FileNotFoundException e3) {
                e3.printStackTrace();
            }
        } catch (IOException e4) {
            e = e4;
        }
        Log.d(TAG, "saveBackup success!");
    }

    public void saveBackupFile() {
        new Thread(new Runnable() { // from class: com.szchoiceway.eventcenter.BackupFile.1
            @Override // java.lang.Runnable
            public void run() {
                BackupFile.this.startBackupFile();
            }
        }).start();
    }

    public void saveCarTypeFile(String str) {
        String str2 = str + "/carType.xml";
        if (str2 == null) {
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            CopyUtils.copyFile(file, "/data/local/carType.xml");
        }
    }

    public void saveFile() {
        synchronized (this) {
            Log.i(TAG, "saveFile: ");
            InitXmlFile initXmlFile = this.mConfigfile;
            if (initXmlFile != null) {
                initXmlFile.save();
            }
        }
    }

    public void saveLogoFile(String str, boolean z) {
        String str2 = z ? str + "/bootlogo.bmp" : str + "/.bootlogo.bmp";
        if (str2 == null) {
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            if (z) {
                CopyUtils.copyFile(file, this.PrivdataPath + "/.bootlogo.bmp");
            }
            Bitmap carBootLogoBitmap = CarFactoryUtils.getCarBootLogoBitmap(str2);
            if (carBootLogoBitmap != null) {
                String str3 = SystemProperties.get("ro.sf.hwrotation");
                if (str3 != null && str3.length() != 0) {
                    carBootLogoBitmap = EventApp.getOrientation() == 1 ? CarFactoryUtils.rotateImage(carBootLogoBitmap, 270.0f) : CarFactoryUtils.rotateImage(carBootLogoBitmap, 90.0f);
                }
                CarFactoryUtils.saveLogoFile(carBootLogoBitmap);
            }
        }
    }

    public void setBackupFile(String str, String str2) {
        synchronized (this) {
            Log.i(TAG, "setBackupFile sysProviderOpt: " + str + ", value: " + str2);
            InitXmlFile initXmlFile = this.mConfigfile;
            if (initXmlFile != null) {
                initXmlFile.set(str, str2);
            }
            this.mProvider.updateRecord(str, str2);
        }
    }

    public void startBackupFile() {
        synchronized (this) {
            try {
                File file = new File(DIR_PATH);
                File file2 = new File(FILE_PATH);
                try {
                    Log.i(TAG, "startBackupFile dir.exists(): " + file.exists());
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    Log.i(TAG, "startBackupFile file.exists(): " + file2.exists());
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                } catch (IOException e) {
                    Log.i(TAG, "startBackupFile e: " + e);
                    e.printStackTrace();
                }
                Log.i(TAG, "startBackupFile file: " + file2);
                this.mConfigfile = new InitXmlFile(file2);
                Log.d(TAG, "startBackupFile start!");
                boolean z = false;
                for (String str : this.mSysProviderOpt) {
                    String recordValue = this.mProvider.getRecordValue(str);
                    String str2 = this.mConfigfile.get(str);
                    Log.i(TAG, "startBackupFile strName: " + str + ", sysProvid: " + recordValue + ", factoryKey: " + str2);
                    boolean zEquals = str2.equals(recordValue);
                    if (!zEquals) {
                        z = true;
                    }
                    boolean z2 = !zEquals;
                    Log.i(TAG, "startBackupFile ret: " + z2);
                    if (z2) {
                        this.mConfigfile.set(str, recordValue);
                    }
                }
                if (z) {
                    saveFile();
                }
                Log.d(TAG, "startBackupFile success!");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            Log.d(TAG, "startBackupFile end!");
        }
    }
}
