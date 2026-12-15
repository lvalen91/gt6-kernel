package com.szchoiceway.canbus.jly.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PhoneBook implements Parcelable {
    public static final Parcelable.Creator<PhoneBook> CREATOR = new Parcelable.Creator<PhoneBook>() { // from class: com.szchoiceway.canbus.jly.entity.PhoneBook.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneBook createFromParcel(Parcel in) {
            return new PhoneBook(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneBook[] newArray(int size) {
            return new PhoneBook[size];
        }
    };
    public String mPhoneName;
    public String mPhoneNum;
    public String mSearchTable;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PhoneBook() {
    }

    protected PhoneBook(Parcel in) {
        this.mPhoneName = in.readString();
        this.mPhoneNum = in.readString();
        this.mSearchTable = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mPhoneName);
        dest.writeString(this.mPhoneNum);
        dest.writeString(this.mSearchTable);
    }
}
