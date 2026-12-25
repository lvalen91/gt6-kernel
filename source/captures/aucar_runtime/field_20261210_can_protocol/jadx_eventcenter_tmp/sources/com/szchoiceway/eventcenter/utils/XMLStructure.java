package com.szchoiceway.eventcenter.utils;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class XMLStructure {
    public static String mHead = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n";
    public static String rootText1 = "<customer name = \"customerName\">\n";
    public static String rootText2 = "</customer>";
    private ArrayList<String> mNodeArray = new ArrayList<>();
    private HashMap<String, String> mNodeMap = new HashMap<>();

    public void clearSectionList() {
        this.mNodeArray.clear();
        this.mNodeMap.clear();
    }

    public String getXMLContent() {
        String str = ("" + mHead) + rootText1;
        for (Map.Entry<String, String> entry : this.mNodeMap.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                value = value.replace("\"", "&quot;");
            }
            Log.i("XMLStructure", "getXMLContent value: " + value);
            str = str + '\t' + ("<item name = \"" + entry.getKey() + "\" value = \"" + value + "\"></item>") + '\n';
        }
        return str + rootText2;
    }

    public void insertNode(String str, String str2) {
        if (str2 != null) {
            str2 = str2.replace("\"", "&quot;");
        }
        String str3 = "<item name = \"" + str + "\" value = \"" + str2 + "\"></item>";
        HashMap<String, String> map = this.mNodeMap;
        if (map != null) {
            map.put(str, str2);
        }
    }
}
