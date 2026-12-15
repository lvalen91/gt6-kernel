package com.szchoiceway.eventcenter;

import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class IniFile {
    public static final String TAG = "IniFile";
    private String mPath;
    private List<Section> mSectionList;

    private static class Section {
        HashMap<String, String> mKeyMap;
        String mSectionName;

        private Section() {
            this.mKeyMap = new HashMap<>(10);
        }
    }

    public IniFile(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        init(file.getPath());
    }

    public IniFile(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        init(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.szchoiceway.eventcenter.IniFile$1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    private void init(String str) throws Throwable {
        this.mSectionList = new ArrayList();
        this.mPath = str;
        File file = new File(this.mPath);
        if (!file.exists()) {
            return;
        }
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[1048576];
                        int i = fileInputStream.read(bArr, 0, 1048576);
                        fileInputStream.close();
                        int i2 = -1;
                        if (i != -1) {
                            String strTrim = new String(bArr, StandardCharsets.UTF_8).trim();
                            Log.i(TAG, "IniFile: content = " + strTrim);
                            String[] strArrSplit = strTrim.split("\n");
                            if (strArrSplit.length > 0) {
                                for (String str2 : strArrSplit) {
                                    if (str2.startsWith("[") && str2.endsWith("]")) {
                                        Section section = new Section();
                                        section.mSectionName = str2;
                                        this.mSectionList.add(section);
                                        i2++;
                                    } else if (i2 >= 0 && this.mSectionList.size() > 0) {
                                        String[] strArrSplit2 = str2.split("=");
                                        if (strArrSplit2.length == 2) {
                                            this.mSectionList.get(i2).mKeyMap.put(strArrSplit2[0], strArrSplit2[1]);
                                        }
                                    }
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        r0 = fileInputStream;
                        e.printStackTrace();
                        if (r0 != 0) {
                            r0.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        r0 = fileInputStream;
                        if (r0 != 0) {
                            try {
                                r0.close();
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
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void clearSectionList() {
        List<Section> list = this.mSectionList;
        if (list != null) {
            list.clear();
        }
    }

    private boolean checkSectionExist(String str) {
        String str2 = "[" + str + "]";
        Iterator<Section> it = this.mSectionList.iterator();
        while (it.hasNext()) {
            if (it.next().mSectionName.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private HashMap<String, String> getSectionMap(String str) {
        String str2 = "[" + str + "]";
        for (Section section : this.mSectionList) {
            if (section.mSectionName.equals(str2)) {
                return section.mKeyMap;
            }
        }
        return null;
    }

    public void set(String str, String str2, String str3) {
        if (checkSectionExist(str)) {
            HashMap<String, String> sectionMap = getSectionMap(str);
            if (sectionMap != null) {
                sectionMap.put(str2, str3);
                return;
            }
            return;
        }
        Section section = new Section();
        section.mSectionName = "[" + str + "]";
        section.mKeyMap.put(str2, str3);
        this.mSectionList.add(section);
    }

    public String get(String str, String str2, String str3) {
        return (!checkSectionExist(str) || getSectionMap(str).get(str2) == null) ? str3 : getSectionMap(str).get(str2);
    }

    public String get(String str, String str2) {
        return get(str, str2, "");
    }

    public void save() throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    if (new File(this.mPath).exists()) {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.mPath, "rw");
                        try {
                            randomAccessFile2.seek(0L);
                            StringBuilder sb = new StringBuilder();
                            for (Section section : this.mSectionList) {
                                sb.append(section.mSectionName).append("\n");
                                for (Map.Entry<String, String> entry : section.mKeyMap.entrySet()) {
                                    Log.i(TAG, "save entry.getKey(): " + entry.getKey() + ", entry.getValue(): " + entry.getValue());
                                    if (!"\u0000".contains(entry.getKey()) && !"\u0000".equals(entry.getValue()) && !entry.getKey().contains("\u0000") && !entry.getValue().equals("\u0000")) {
                                        sb.append(entry.getKey() + "=" + entry.getValue()).append("\n");
                                    }
                                }
                            }
                            String string = sb.toString();
                            Log.i(TAG, "save: content = " + string);
                            randomAccessFile2.write(string.getBytes(StandardCharsets.UTF_8));
                            randomAccessFile2.write(0);
                            randomAccessFile2.close();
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

    /* JADX WARN: Code duplicated, block: B:38:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void clearConfig() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (new File(this.mPath).exists()) {
                    randomAccessFile = new RandomAccessFile(this.mPath, "rw");
                    try {
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(new byte[1048576], 0, 1048576);
                            randomAccessFile.close();
                            randomAccessFile2 = randomAccessFile;
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            clearSectionList();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Exception e5) {
            randomAccessFile = null;
            e = e5;
        } catch (Throwable th3) {
            randomAccessFile = null;
            th = th3;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th;
        }
        clearSectionList();
    }
}
