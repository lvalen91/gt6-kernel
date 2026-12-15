package com.szchoiceway.eventcenter.manager;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.szchoiceway.eventcenter.BackupFile;
import com.szchoiceway.eventcenter.CarFactoryUtils;
import com.szchoiceway.eventcenter.Dialog.LoadA14ScreenCfgDialog;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.ziputils.Zip4jUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class LcdManage {
    private static final String PASSWORD = "zxw168169";
    private static final String TAG = "LcdManage";
    public static final String TIMING_CONFIG = "\\[timing_Config]";
    private static LcdManage mInstance;
    private EventService mContext;
    private SysProviderOpt mProvider;
    String srcPath = "/product/app/zxw_lcd.zip";
    String targetPath = "/mnt/privdata1/zxw_lcd.zip";
    String config2Path = CarFactoryUtils.LOGO_PATH;
    String config3Path = "/dev/block/by-name/privdata3";
    String lcdPath = "/mnt/privdata1/zxw_lcd.ini";
    private String mLcdZipName = "zxw_lcd.zip";
    private BackupFile mBackupFile = null;
    private boolean mLandScape = false;
    LoadA14ScreenCfgDialog loadA14ScreenCfgDialog = null;

    public static LcdManage getInstance(EventService eventService) {
        if (mInstance == null) {
            synchronized (LcdManage.class) {
                if (mInstance == null) {
                    mInstance = new LcdManage(eventService);
                }
            }
        }
        return mInstance;
    }

    private LcdManage(EventService eventService) {
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        Log.i(TAG, "------------------");
    }

    public void init(BackupFile backupFile) {
        this.mBackupFile = backupFile;
        File file = new File(this.srcPath);
        File file2 = new File(this.targetPath);
        File file3 = new File(this.lcdPath);
        Log.i(TAG, "init: product/app/zxw_lcd exists = " + file.exists() + ", /mnt/privdata1/zxw_lcd exists = " + file2.exists() + ", zxw_lcd.ini exist = " + file3.exists());
        if (!file2.exists() && file.exists()) {
            Log.i(TAG, "init: ---cope and save-----");
            save(file, file2, false, true);
        } else if (file3.exists()) {
            Log.i(TAG, "init: ---reader config and update---------");
            updateParam(readerConfig(this.lcdPath));
        } else if (file2.exists()) {
            Log.i(TAG, "init: ---unzip privdata1 zxw_lcd.zip--------");
            unzip(false, true);
        }
    }

    public void update(File file, boolean z, boolean z2) throws Throwable {
        File file2 = new File(this.targetPath);
        Log.i(TAG, "update: path = " + file.getPath());
        save(file, file2, z, z2);
        EventUtils.showTipString(this.mContext, "Lcd " + this.mContext.getString(R.string.lbl_Import_complete), EventUtils.CARTYPE_CRV2012_HI);
    }

    void save(File file, File file2, boolean z, boolean z2) throws Throwable {
        copeFile(file, file2);
        unzip(z, z2);
    }

    void unzip(boolean z, boolean z2) throws Throwable {
        try {
            int iUncompressZip4j = new Zip4jUtils(this.mContext).uncompressZip4j(this.targetPath, "/mnt/privdata1", PASSWORD);
            Log.i(TAG, "unzip: result = " + iUncompressZip4j);
            if (iUncompressZip4j != -1) {
                String str = readerConfig(this.lcdPath);
                clearConfig(this.config3Path);
                saveConfig(this.config3Path, str);
                String strTrim = str.split("\\[timing_Config]")[0].trim();
                clearConfig(this.config2Path);
                saveConfig(this.config2Path, strTrim);
                updateParam(str, z, z2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void updateParam(String str) throws Throwable {
        updateParam(str, false, false);
    }

    void updateParam(String str, boolean z, boolean z2) throws Throwable {
        String str2;
        String str3;
        int i;
        BackupFile backupFile;
        BackupFile backupFile2;
        BackupFile backupFile3;
        BackupFile backupFile4;
        BackupFile backupFile5;
        BackupFile backupFile6;
        BackupFile backupFile7;
        BackupFile backupFile8;
        BackupFile backupFile9;
        BackupFile backupFile10;
        BackupFile backupFile11;
        BackupFile backupFile12;
        BackupFile backupFile13;
        BackupFile backupFile14;
        Log.i(TAG, "updateParam bUsb: " + z + ", bAutoUpdate: " + z2);
        String str4 = get(str, "isLandScreen", "0");
        Log.i(TAG, "getScreenConfig: strLandScreen = " + str4);
        String str5 = get(str, "ScreenChip", "");
        String str6 = get(str, "PanelType", "");
        String str7 = get(str, "FrameRate", "");
        String str8 = get(str, "PanelInfo", "");
        String str9 = get(str, "PanelName", "");
        String str10 = get(str, "ScreenBitDepth", "1");
        String str11 = get(str, "Rotation", "1");
        String str12 = get(str, "ScreenOrigin", "");
        String str13 = get(str, "ScreenWidth", "1280");
        String str14 = get(str, "ScreenHeight", "720");
        String str15 = get(str, "TouchType", "");
        get(str, "TouchWidth", "");
        get(str, "TouchHeight", "");
        get(str, "TouchSwap", "");
        String str16 = get(str, "TouchCalibrate", "");
        String str17 = get(str, "McuVcom", "");
        String str18 = get(str, "McuAvdd", "");
        String str19 = get(str, "McuBackLightFineLow", "");
        String str20 = get(str, "McuBackLightFineHight", "");
        String str21 = get(str, "DisplayAreaWidth", "");
        String str22 = get(str, "DisplayAreaHeight", "");
        String str23 = get(str, "ScreenSize", "");
        Log.i(TAG, "updateParam strDisplayAreaWidth: " + str21 + ", strDisplayAreaHeight: " + str22 + ", strScreenSize: " + str23);
        BackupFile backupFile15 = this.mBackupFile;
        if (backupFile15 != null) {
            backupFile15.startAutoBackupFile();
        }
        if (str4 != null && str4.length() > 0) {
            if (str4.equals("1")) {
                this.mLandScape = true;
            } else {
                this.mLandScape = false;
            }
        }
        boolean recordBoolean = this.mProvider.getRecordBoolean(SysProviderOpt.SYS_LANDSCAPE_KEY, false);
        if (str4 != null && str4.length() > 0 && (backupFile14 = this.mBackupFile) != null) {
            backupFile14.setBackupFile(SysProviderOpt.SYS_LANDSCAPE_KEY, str4);
        }
        if (str5 != null && str5.length() > 0 && (backupFile13 = this.mBackupFile) != null) {
            backupFile13.setBackupFile(SysProviderOpt.SYS_SCREEN_CHIP_KEY, str5);
        }
        if (str6 != null && str6.length() > 0 && (backupFile12 = this.mBackupFile) != null) {
            backupFile12.setBackupFile(SysProviderOpt.SYS_SCREEN_PANELTYPE_KEY, str6);
        }
        if (str7 != null && str7.length() > 0 && (backupFile11 = this.mBackupFile) != null) {
            backupFile11.setBackupFile(SysProviderOpt.SYS_SCREEN_FRAME_RATE, str7);
        }
        if (str8 == null || str8.length() <= 0) {
            str8 = "";
        }
        BackupFile backupFile16 = this.mBackupFile;
        if (backupFile16 != null) {
            backupFile16.setBackupFile(SysProviderOpt.SYS_SCREEN_CHIP_NAME_KEY, str8);
        }
        if (str9 == null || str9.length() <= 0) {
            str9 = "";
        }
        BackupFile backupFile17 = this.mBackupFile;
        if (backupFile17 != null) {
            backupFile17.setBackupFile(SysProviderOpt.SYS_SCREEN_PANELTYPE_NAME_KEY, str9);
        }
        if (str10 != null && str10.length() > 0) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_BIT_DEPTH_KEY, str10);
        }
        if (str11 != null && str11.length() > 0) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_HOME_SCREEN_ROTATION_KEY, str11);
        }
        if (str12 != null && str12.length() > 0) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_SCREENORIGIN_KEY, str12);
        }
        Log.i(TAG, "updateParam: update os resolution , resolution = " + (str13 + "x" + str14));
        String recordValue = this.mProvider.getRecordValue(SysProviderOpt.SYS_SCREEN_WIDTH_KEY);
        String recordValue2 = this.mProvider.getRecordValue(SysProviderOpt.SYS_SCREEN_HEIGHT_KEY);
        if (str13 != null && str13.length() > 0 && (backupFile10 = this.mBackupFile) != null) {
            backupFile10.setBackupFile(SysProviderOpt.SYS_SCREEN_WIDTH_KEY, str13);
        }
        if (str14 != null && str14.length() > 0 && (backupFile9 = this.mBackupFile) != null) {
            backupFile9.setBackupFile(SysProviderOpt.SYS_SCREEN_HEIGHT_KEY, str14);
        }
        if (this.mLandScape != recordBoolean || !recordValue.equals(str13) || !recordValue2.equals(str14)) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_RESTORE_BACKGROUD_KEY, "1");
        }
        if (str15 != null && str15.length() > 0 && (backupFile8 = this.mBackupFile) != null) {
            backupFile8.setBackupFile(SysProviderOpt.SYS_TOUCHTYPE_KEY, str15);
        }
        Log.i(TAG, "updateParam: touchCalibrate = " + str16);
        if (str16 != null && str16.length() > 0) {
            Log.i(TAG, "updateParam mBackupFile: " + this.mBackupFile);
            BackupFile backupFile18 = this.mBackupFile;
            if (backupFile18 != null) {
                backupFile18.setBackupFile(SysProviderOpt.SYS_TOUCH_ORGIN_KEY, str16);
            }
        }
        if (str17 == null || str17.length() <= 0 || (backupFile7 = this.mBackupFile) == null) {
            str2 = str17;
        } else {
            str2 = str17;
            backupFile7.setBackupFile("Set_Mcu_Vcom_Key", str2);
        }
        if (str18 == null || str18.length() <= 0 || (backupFile6 = this.mBackupFile) == null) {
            str3 = str18;
        } else {
            str3 = str18;
            backupFile6.setBackupFile("Set_Mcu_Avdd_Key", str3);
        }
        if (str19 != null && str19.length() > 0 && (backupFile5 = this.mBackupFile) != null) {
            backupFile5.setBackupFile(SysProviderOpt.SET_BACK_LIGHT_FINE_LOW_KEY, str19);
        }
        if (str20 != null && str20.length() > 0 && (backupFile4 = this.mBackupFile) != null) {
            backupFile4.setBackupFile(SysProviderOpt.SET_BACK_LIGHT_FINE_HI_KEY, str20);
        }
        if (str21 != null && str21.length() > 0 && (backupFile3 = this.mBackupFile) != null) {
            backupFile3.setBackupFile(SysProviderOpt.SYS_DISPLAY_AREA_WIDTH_KEY, str21);
        }
        if (str22 != null && str22.length() > 0 && (backupFile2 = this.mBackupFile) != null) {
            backupFile2.setBackupFile(SysProviderOpt.SYS_DISPLAY_AREA_HEIGHT_KEY, str22);
        }
        if (str23 != null && str23.length() > 0 && (backupFile = this.mBackupFile) != null) {
            backupFile.setBackupFile(SysProviderOpt.SYS_DISPLAY_SCREEN_SIZE_KEY, str23);
        }
        BackupFile backupFile19 = this.mBackupFile;
        if (backupFile19 != null) {
            backupFile19.saveFile();
        }
        if (z) {
            this.mProvider.saveOSCfg();
            if (this.mContext.getSystemUtils() != null) {
                int i2 = EventUtils.CARTYPE_RONGWEIW5_HI;
                int i3 = 720;
                try {
                    if (!this.mLandScape) {
                        i2 = Integer.parseInt(str14);
                        i = Integer.parseInt(str13);
                    } else {
                        i2 = Integer.parseInt(str13);
                        i = Integer.parseInt(str14);
                    }
                    i3 = i;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.mContext.getSystemUtils().initNaviAndStatusBarHeight(i2, i3);
            }
            if ((str2 != null && str2.length() > 0) || (str3 != null && str3.length() > 0)) {
                this.mContext.sendVcomAndAvddToMCU();
                SystemClock.sleep(5000L);
            }
            if (z2) {
                return;
            }
            this.mContext.rebootService();
        }
    }

    void saveConfig(String str, String str2) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    if (new File(str).exists() && !TextUtils.isEmpty(str2)) {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
                        try {
                            randomAccessFile2.seek(0L);
                            Log.i(TAG, "saveConfig: path = " + str + ", content = " + str2);
                            randomAccessFile2.write(str2.getBytes(StandardCharsets.UTF_8));
                            randomAccessFile2.write(0);
                            randomAccessFile2.close();
                            Runtime.getRuntime().exec("sync");
                            randomAccessFile = randomAccessFile2;
                        } catch (IOException e) {
                            e = e;
                            randomAccessFile = randomAccessFile2;
                            e.printStackTrace();
                            if (randomAccessFile == null) {
                                return;
                            } else {
                                randomAccessFile.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    void clearConfig(String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    if (new File(str).exists()) {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
                        try {
                            randomAccessFile2.seek(0L);
                            randomAccessFile2.write(new byte[8192], 0, 8192);
                            randomAccessFile2.close();
                            randomAccessFile = randomAccessFile2;
                        } catch (Exception e) {
                            e = e;
                            randomAccessFile = randomAccessFile2;
                            e.printStackTrace();
                            if (randomAccessFile == null) {
                                return;
                            } else {
                                randomAccessFile.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    String readerConfig(String str) throws Throwable {
        String string = "";
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    if (new File(str).exists()) {
                        StringBuilder sb = new StringBuilder();
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                System.out.println(line);
                                sb.append(line).append("\n");
                            } catch (IOException e) {
                                e = e;
                                bufferedReader = bufferedReader2;
                                e.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return string;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        bufferedReader2.close();
                        string = sb.toString();
                        bufferedReader = bufferedReader2;
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (IOException e4) {
                e = e4;
            }
            return string;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0065 A[Catch: IOException -> 0x0061, TRY_LEAVE, TryCatch #3 {IOException -> 0x0061, blocks: (B:41:0x005d, B:45:0x0065), top: B:49:0x005d }] */
    void copeFile(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[3145728];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        fileOutputStream2.write(bArr, 0, i);
                                    }
                                }
                                fileOutputStream2.flush();
                                fileOutputStream2.close();
                                fileInputStream.close();
                                fileOutputStream = fileOutputStream2;
                            } catch (Exception e) {
                                e = e;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                        throw th;
                                    }
                                } else if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } else {
                        fileInputStream = null;
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    String get(String str, String str2, String str3) {
        try {
            String str4 = str2 + "=";
            if (str.contains(str4)) {
                return str.split(str4)[1].split("\\n")[0];
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str3;
    }

    public void onAttachedPath(final String str, BackupFile backupFile) {
        this.mBackupFile = backupFile;
        if (this.loadA14ScreenCfgDialog == null) {
            LoadA14ScreenCfgDialog loadA14ScreenCfgDialog = new LoadA14ScreenCfgDialog(this.mContext);
            this.loadA14ScreenCfgDialog = loadA14ScreenCfgDialog;
            loadA14ScreenCfgDialog.getScreenConfig(str);
            this.loadA14ScreenCfgDialog.setCallBack(new LoadA14ScreenCfgDialog.Callback() { // from class: com.szchoiceway.eventcenter.manager.LcdManage.1
                @Override // com.szchoiceway.eventcenter.Dialog.LoadA14ScreenCfgDialog.Callback
                public void onOkClicked() throws Throwable {
                    File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + LcdManage.this.mLcdZipName);
                    Log.i(LcdManage.TAG, "onOkClicked file.exists(): " + file.exists());
                    if (file.exists()) {
                        LcdManage.this.update(file, true, false);
                    }
                }
            });
            this.loadA14ScreenCfgDialog.hideDialog();
            this.loadA14ScreenCfgDialog.setPath(str);
            this.loadA14ScreenCfgDialog.showDialog();
        }
    }

    public void onRemovePath(String str) {
        if (this.loadA14ScreenCfgDialog != null) {
            Log.d(TAG, "loadScreenCfgDialog 1 " + this.loadA14ScreenCfgDialog.getPath());
            Log.d(TAG, "loadScreenCfgDialog 2 " + str);
            if (str == null || !str.equals(this.loadA14ScreenCfgDialog.getPath())) {
                return;
            }
            this.loadA14ScreenCfgDialog.hideDialog();
            this.loadA14ScreenCfgDialog = null;
        }
    }
}
