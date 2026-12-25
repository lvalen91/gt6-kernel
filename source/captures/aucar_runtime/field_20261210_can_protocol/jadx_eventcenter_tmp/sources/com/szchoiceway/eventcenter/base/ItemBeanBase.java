package com.szchoiceway.eventcenter.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ItemBeanBase {
    boolean isEnable = true;
    DataCallback mDataCallback;

    public interface DataCallback {
        String getStrValue(int i);

        int getValue(int i);

        void onBtnClick(int i, String str, int i2, String str2);
    }

    public static class ItemViewHolderBase {
    }

    public ItemViewHolderBase getViewHolder(View view) {
        return null;
    }

    public View initViewHolder(Context context, ViewGroup viewGroup) {
        return null;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void registerEvent(ItemViewHolderBase itemViewHolderBase) {
    }

    public void setConsoleDataCallback(DataCallback dataCallback) {
        this.mDataCallback = dataCallback;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public void updateDisplay(Context context, ItemViewHolderBase itemViewHolderBase) {
    }
}
