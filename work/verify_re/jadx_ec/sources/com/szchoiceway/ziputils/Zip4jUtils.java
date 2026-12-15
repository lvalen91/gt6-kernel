package com.szchoiceway.ziputils;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.nio.charset.Charset;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class Zip4jUtils {
    private static final String TAG = "Zip4jUtils";
    private int result = 0;
    private ZipFile zipFile;
    private ZipParameters zipParameters;

    public Zip4jUtils(Context context) {
    }

    public int compressZip4j(String str, String str2, String str3) {
        this.result = 0;
        File file = new File(str);
        File file2 = new File(str2);
        try {
            ZipFile zipFile = new ZipFile(file2);
            this.zipFile = zipFile;
            zipFile.setCharset(Charset.forName("GBK"));
            ZipParameters zipParameters = new ZipParameters();
            this.zipParameters = zipParameters;
            zipParameters.setCompressionMethod(CompressionMethod.DEFLATE);
            this.zipParameters.setCompressionLevel(CompressionLevel.NORMAL);
            if (str3 != null && str3 != "") {
                this.zipParameters.setEncryptFiles(true);
                this.zipParameters.setEncryptionMethod(EncryptionMethod.ZIP_STANDARD);
                this.zipFile.setPassword(str3.toCharArray());
            }
            if (file2.isDirectory()) {
                String str4 = str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + checkString(file.getName()) + ".zip";
                Log.i(TAG, "保存压缩文件的路径(zipFilePath)：" + str4);
                compressZip4j(str, str4, str3);
            }
            if (file.isDirectory()) {
                this.zipFile.addFolder(file, this.zipParameters);
            } else {
                this.zipFile.addFile(file, this.zipParameters);
            }
            Log.i(TAG, "compressZip4j: 压缩成功");
            return this.result;
        } catch (ZipException e) {
            Log.e(TAG, "compressZip4j: 异常：" + e);
            this.result = -1;
            return -1;
        }
    }

    private String checkString(String str) {
        if (str.indexOf(".") <= 0) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 4);
        Log.i(TAG, "checkString: 校验过的sourceFileName是：" + strSubstring);
        return strSubstring;
    }

    public int uncompressZip4j(String str, String str2, String str3) {
        this.result = 0;
        File file = new File(str);
        File file2 = new File(str2);
        try {
            ZipFile zipFile = new ZipFile(file);
            this.zipFile = zipFile;
            zipFile.setCharset(Charset.forName("GBK"));
            if (!this.zipFile.isValidZipFile()) {
                throw new ZipException("压缩文件不合法,可能被损坏.");
            }
            if (file2.isDirectory() && !file2.exists()) {
                file2.mkdir();
            }
            if (this.zipFile.isEncrypted()) {
                this.zipFile.setPassword(str3.toCharArray());
            }
            this.zipFile.extractAll(str2);
            Log.i(TAG, "uncompressZip4j: 解压成功");
            return this.result;
        } catch (ZipException e) {
            Log.e(TAG, "uncompressZip4j: 异常：" + e);
            this.result = -1;
            return -1;
        }
    }

    public static boolean DeleteFolder(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return deleteFile(str);
        }
        return deleteDirectory(str);
    }

    public static boolean deleteFile(String str) {
        File file = new File(str);
        if (file.isFile() && file.exists()) {
            return file.delete();
        }
        return false;
    }

    public static boolean deleteDirectory(String str) {
        if (!str.endsWith(File.separator)) {
            str = str + File.separator;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteDirectory = true;
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isFile()) {
                zDeleteDirectory = deleteFile(fileArrListFiles[i].getAbsolutePath());
                if (!zDeleteDirectory) {
                    break;
                }
            } else {
                zDeleteDirectory = deleteDirectory(fileArrListFiles[i].getAbsolutePath());
                if (!zDeleteDirectory) {
                    break;
                }
            }
        }
        if (zDeleteDirectory) {
            return file.delete();
        }
        return false;
    }
}
