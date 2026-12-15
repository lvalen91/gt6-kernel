package com.szchoiceway.canbus.jly.entity;

/* JADX INFO: loaded from: classes.dex */
public class CallRec {
    public int _id;
    public String date;
    public boolean deleteFlag;
    public String name;
    public String num;
    public String time;
    public int type;

    public CallRec() {
        this.name = "";
        this.num = "";
        this.date = "";
        this.time = "";
        this.type = 0;
        this.deleteFlag = false;
    }

    public CallRec(String name, String num, String date, String time) {
        this.name = "";
        this.num = "";
        this.date = "";
        this.time = "";
        this.type = 0;
        this.deleteFlag = false;
        this.name = name;
        this.num = num;
        this.date = date;
        this.time = time;
    }

    public String toString() {
        return "name = " + this.name + " num = " + this.num + "date = " + this.date + "time = " + this.time + " type = " + this.type + " id =" + this._id;
    }
}
