package com.szchoiceway.eventcenter.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class CopyUtils {
    public static String mSuffixLst = ".apk.APK";

    /* JADX WARN: Code duplicated, block: B:45:0x0085 A[Catch: IOException -> 0x00a7, TRY_ENTER, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x008a A[Catch: IOException -> 0x00a7, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x008f A[Catch: IOException -> 0x00a7, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[Catch: IOException -> 0x00a7, TRY_LEAVE, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3 A[Catch: IOException -> 0x00a7, TRY_ENTER, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab A[Catch: IOException -> 0x00a7, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0 A[Catch: IOException -> 0x00a7, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5 A[Catch: IOException -> 0x00a7, TRY_LEAVE, TryCatch #7 {IOException -> 0x00a7, blocks: (B:13:0x0035, B:45:0x0085, B:47:0x008a, B:49:0x008f, B:51:0x0094, B:58:0x00a3, B:62:0x00ab, B:64:0x00b0, B:66:0x00b5), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c8 A[Catch: IOException -> 0x00c4, TryCatch #12 {IOException -> 0x00c4, blocks: (B:72:0x00c0, B:76:0x00c8, B:78:0x00cd, B:80:0x00d2), top: B:85:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd A[Catch: IOException -> 0x00c4, TryCatch #12 {IOException -> 0x00c4, blocks: (B:72:0x00c0, B:76:0x00c8, B:78:0x00cd, B:80:0x00d2), top: B:85:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2 A[Catch: IOException -> 0x00c4, TRY_LEAVE, TryCatch #12 {IOException -> 0x00c4, blocks: (B:72:0x00c0, B:76:0x00c8, B:78:0x00cd, B:80:0x00d2), top: B:85:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static void copyFile(File file, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream2;
        IOException e;
        FileNotFoundException e2;
        ?? file2 = new File(str);
        file2.setReadable(true, false);
        try {
            try {
                try {
                    fileInputStream = new FileInputStream((File) file);
                    try {
                        file = new FileOutputStream((File) file2);
                        try {
                            file2 = new BufferedInputStream(fileInputStream);
                            try {
                                bufferedOutputStream2 = new BufferedOutputStream(file);
                                try {
                                    byte[] bArr = new byte[5242880];
                                    for (int i = file2.read(bArr); i != -1; i = file2.read(bArr)) {
                                        bufferedOutputStream2.write(bArr, 0, i);
                                    }
                                    bufferedOutputStream2.flush();
                                    fileInputStream.close();
                                    file.close();
                                    file2.close();
                                    bufferedOutputStream2.close();
                                } catch (FileNotFoundException e3) {
                                    e2 = e3;
                                    e2.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                    if (file2 != 0) {
                                        file2.close();
                                    }
                                    if (bufferedOutputStream2 != null) {
                                        bufferedOutputStream2.close();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                    if (file2 != 0) {
                                        file2.close();
                                    }
                                    if (bufferedOutputStream2 != null) {
                                        bufferedOutputStream2.close();
                                    }
                                }
                            } catch (FileNotFoundException e5) {
                                bufferedOutputStream2 = null;
                                e2 = e5;
                            } catch (IOException e6) {
                                bufferedOutputStream2 = null;
                                e = e6;
                            } catch (Throwable th) {
                                bufferedOutputStream = null;
                                th = th;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                        if (file != 0) {
                                            file.close();
                                        }
                                        if (file2 != 0) {
                                            file2.close();
                                        }
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                        throw th;
                                    }
                                } else {
                                    if (file != 0) {
                                        file.close();
                                    }
                                    if (file2 != 0) {
                                        file2.close();
                                    }
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                }
                                throw th;
                            }
                        } catch (FileNotFoundException e8) {
                            bufferedOutputStream2 = null;
                            e2 = e8;
                            file2 = 0;
                        } catch (IOException e9) {
                            bufferedOutputStream2 = null;
                            e = e9;
                            file2 = 0;
                        } catch (Throwable th2) {
                            bufferedOutputStream = null;
                            th = th2;
                            file2 = 0;
                        }
                    } catch (FileNotFoundException e10) {
                        e = e10;
                        file2 = 0;
                        bufferedOutputStream2 = null;
                        e2 = e;
                        file = bufferedOutputStream2;
                        e2.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (file != 0) {
                            file.close();
                        }
                        if (file2 != 0) {
                            file2.close();
                        }
                        if (bufferedOutputStream2 != null) {
                            bufferedOutputStream2.close();
                        }
                    } catch (IOException e11) {
                        e = e11;
                        file2 = 0;
                        bufferedOutputStream2 = null;
                        e = e;
                        file = bufferedOutputStream2;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (file != 0) {
                            file.close();
                        }
                        if (file2 != 0) {
                            file2.close();
                        }
                        if (bufferedOutputStream2 != null) {
                            bufferedOutputStream2.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        file2 = 0;
                        bufferedOutputStream = null;
                        th = th;
                        file = bufferedOutputStream;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            if (file != 0) {
                                file.close();
                            }
                            if (file2 != 0) {
                                file2.close();
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                        } else {
                            if (file != 0) {
                                file.close();
                            }
                            if (file2 != 0) {
                                file2.close();
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            } catch (FileNotFoundException e13) {
                e = e13;
                file2 = 0;
                fileInputStream = null;
                bufferedOutputStream2 = null;
            } catch (IOException e14) {
                e = e14;
                file2 = 0;
                fileInputStream = null;
                bufferedOutputStream2 = null;
            } catch (Throwable th4) {
                th = th4;
                file2 = 0;
                fileInputStream = null;
                bufferedOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static void copyAPKFolder(String str, String str2) throws Throwable {
        File file;
        try {
            File file2 = new File(str2);
            if (!file2.exists()) {
                file2.mkdir();
            }
            String[] list = new File(str).list();
            for (int i = 0; i < list.length; i++) {
                if (str.endsWith(File.separator)) {
                    file = new File(str + list[i]);
                } else {
                    file = new File(str + File.separator + list[i]);
                }
                if (file.isFile()) {
                    if (GetFiles(file.getName().toString())) {
                        copyFile(file, str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + "zxw_apk_" + i + ".apk");
                    } else {
                        copyFile(file, str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + file.getName().toString());
                    }
                }
                if (file.isDirectory()) {
                    copyAPKFolder(str + InternalZipConstants.ZIP_FILE_SEPARATOR + list[i], str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + list[i]);
                }
            }
        } catch (Exception e) {
            System.out.println("复制整个文件夹内容操作出错");
            e.printStackTrace();
        }
    }

    public static boolean GetFiles(String str) {
        String lowerCase = str.trim().toLowerCase();
        int iLastIndexOf = lowerCase.lastIndexOf(".");
        if (iLastIndexOf <= 0) {
            return false;
        }
        String str2 = lowerCase.substring(iLastIndexOf, lowerCase.length()) + ".";
        if (str2.length() > 6) {
            return false;
        }
        try {
            return mSuffixLst.indexOf(str2) >= 0;
        } catch (Exception unused) {
            return false;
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
