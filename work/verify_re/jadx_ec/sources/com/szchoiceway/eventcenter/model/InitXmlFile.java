package com.szchoiceway.eventcenter.model;

import android.text.TextUtils;
import android.util.Log;
import com.szchoiceway.eventcenter.utils.XMLStructure;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class InitXmlFile {
    public static final String TAG = "InitXmlFile";
    private HashMap<String, String> mKeyMap = new HashMap<>();
    private String mPath;
    private XMLStructure mXmlStructure;

    public InitXmlFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        init(file.getPath());
    }

    public InitXmlFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        init(str);
    }

    private void init(String str) {
        this.mXmlStructure = new XMLStructure();
        try {
            this.mPath = str;
            File file = new File(this.mPath);
            Log.i(TAG, "init file.exists(): " + file.exists());
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                loadXmlFile(this.mPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createXML(XMLStructure xMLStructure) {
        synchronized (this) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.mPath));
                fileOutputStream.write(xMLStructure.getXMLContent().getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void loadXmlFile(String str) {
        DocumentBuilder documentBuilderNewDocumentBuilder;
        FileInputStream fileInputStream = null;
        try {
            documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
            documentBuilderNewDocumentBuilder = null;
        }
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fileInputStream != null && documentBuilderNewDocumentBuilder != null) {
            try {
                NodeList elementsByTagName = documentBuilderNewDocumentBuilder.parse(fileInputStream).getElementsByTagName("customer");
                if (elementsByTagName.getLength() > 0) {
                    NodeList elementsByTagName2 = ((Element) elementsByTagName.item(0)).getElementsByTagName("item");
                    for (int i = 0; i < elementsByTagName2.getLength(); i++) {
                        Element element = (Element) elementsByTagName2.item(i);
                        String attribute = element.getAttribute("name");
                        String attribute2 = element.getAttribute("value");
                        HashMap<String, String> map = this.mKeyMap;
                        if (map != null) {
                            map.put(attribute, attribute2);
                        }
                        XMLStructure xMLStructure = this.mXmlStructure;
                        if (xMLStructure != null) {
                            xMLStructure.insertNode(attribute, attribute2);
                        }
                    }
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (SAXException e4) {
                e4.printStackTrace();
            }
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public void set(String str, String str2) {
        HashMap<String, String> map = this.mKeyMap;
        if (map != null) {
            map.put(str, str2);
        }
        XMLStructure xMLStructure = this.mXmlStructure;
        if (xMLStructure != null) {
            xMLStructure.insertNode(str, str2);
        }
    }

    public String get(String str, String str2) {
        String str3;
        HashMap<String, String> map = this.mKeyMap;
        return (map == null || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    public String get(String str) {
        return get(str, "");
    }

    public void save() {
        XMLStructure xMLStructure = this.mXmlStructure;
        if (xMLStructure != null) {
            createXML(xMLStructure);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void clearXmlFile() throws Throwable {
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

    private void clearSectionList() {
        HashMap<String, String> map = this.mKeyMap;
        if (map != null) {
            map.clear();
        }
        XMLStructure xMLStructure = this.mXmlStructure;
        if (xMLStructure != null) {
            xMLStructure.clearSectionList();
        }
    }
}
