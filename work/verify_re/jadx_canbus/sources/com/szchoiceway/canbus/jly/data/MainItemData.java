package com.szchoiceway.canbus.jly.data;

/* JADX INFO: loaded from: classes.dex */
public class MainItemData {
    public byte[] bytesToSendCan;
    public int id;
    public int maxValue;
    public OnClick onClick;
    public String strDes;
    public String strValue;
    public String[] strValueArr;
    public String title;
    public int type;
    public int value;

    public interface OnClick {
        void onclick(int value);
    }

    public MainItemData(String title, int value, int type, String[] strValueArr, OnClick onClick) {
        this.title = "";
        this.value = 0;
        this.title = title;
        this.type = type;
        this.value = value;
        this.strValueArr = strValueArr;
        this.onClick = onClick;
    }

    public MainItemData(int id, String title, int value, int maxValue, String strValue, String[] strValueArr, String strDes, int type) {
        this.title = "";
        this.value = 0;
        this.title = title;
        this.value = value;
        this.maxValue = maxValue;
        this.strValue = strValue;
        this.strValueArr = strValueArr;
        this.strDes = strDes;
        this.type = type;
        this.id = id;
    }

    public MainItemData(int id, byte[] bytesToSendCan, String title, int value, int maxValue, String strValue, String[] strValueArr, String strDes, int type) {
        this.title = "";
        this.value = 0;
        this.bytesToSendCan = bytesToSendCan;
        this.title = title;
        this.value = value;
        this.maxValue = maxValue;
        this.strValue = strValue;
        this.strValueArr = strValueArr;
        this.strDes = strDes;
        this.type = type;
        this.id = id;
    }
}
