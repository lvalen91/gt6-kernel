package com.szchoiceway.eventcenter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class IniFile {
    private File mFile;
    private List<Section> mSectionList = new ArrayList(1);

    private class Section {
        private HashMap<String, String> mKeyMap;
        private String mSectionName;

        private Section() {
            this.mKeyMap = new HashMap<>(10);
        }
    }

    public IniFile(File file) {
        String line;
        this.mFile = file;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.mFile));
            int i = -1;
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.startsWith("[") && line.endsWith("]")) {
                    Section section = new Section();
                    section.mSectionName = line;
                    this.mSectionList.add(section);
                    i++;
                } else if (line != null) {
                    String[] strArrSplit = line.split("=");
                    if (strArrSplit.length == 2) {
                        this.mSectionList.get(i).mKeyMap.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            } while (line != null);
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private boolean checkSectionExist(String sectionName) {
        String str = "[" + sectionName + "]";
        Iterator<Section> it = this.mSectionList.iterator();
        while (it.hasNext()) {
            if (it.next().mSectionName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private HashMap<String, String> getSectionMap(String sectionName) {
        String str = "[" + sectionName + "]";
        for (Section section : this.mSectionList) {
            if (section.mSectionName.equals(str)) {
                return section.mKeyMap;
            }
        }
        return null;
    }

    public void set(String section, String key, String value) {
        if (checkSectionExist(section)) {
            getSectionMap(section).put(key, value);
            return;
        }
        Section section2 = new Section();
        section2.mSectionName = "[" + section + "]";
        section2.mKeyMap.put(key, value);
        this.mSectionList.add(section2);
    }

    public String get(String section, String key) {
        if (checkSectionExist(section)) {
            return getSectionMap(section).get(key);
        }
        return null;
    }

    public void save() {
        Objects.requireNonNull(this.mFile, "mFile not initialized.");
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.mFile));
            for (Section section : this.mSectionList) {
                bufferedWriter.write(section.mSectionName);
                bufferedWriter.newLine();
                for (Map.Entry entry : section.mKeyMap.entrySet()) {
                    bufferedWriter.write(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                    bufferedWriter.newLine();
                }
            }
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
