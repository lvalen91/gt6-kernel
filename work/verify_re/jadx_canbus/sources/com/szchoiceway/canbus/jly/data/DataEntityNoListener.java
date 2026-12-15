package com.szchoiceway.canbus.jly.data;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataEntityNoListener implements Serializable {
    public int Offset;
    public int canCmd;
    public int canSubCmd;
    public int id;
    public int maxValue;
    public String strValue;
    public String title;
    public int type;
    public String unit;
    public int value;
    public List<String> valueArr;

    public DataEntityNoListener() {
        this.id = 0;
        this.title = "";
        this.value = 0;
        this.maxValue = 0;
        this.unit = "";
        this.Offset = 0;
        this.canCmd = 0;
        this.canSubCmd = 0;
        this.type = 0;
    }

    public DataEntityNoListener(int id, int Offset, String title, int value, int maxValue, List<String> valueArr, int type, String unit, int canCmd, int canSubCmd, String strValue) {
        this.id = 0;
        this.title = "";
        this.value = 0;
        this.maxValue = 0;
        this.unit = "";
        this.Offset = 0;
        this.canCmd = 0;
        this.canSubCmd = 0;
        this.type = 0;
        this.id = id;
        this.title = title;
        this.value = value;
        this.maxValue = maxValue;
        this.valueArr = valueArr;
        this.type = type;
        this.unit = unit;
        this.Offset = Offset;
        this.canCmd = canCmd;
        this.canSubCmd = canSubCmd;
        this.strValue = strValue;
    }
}
