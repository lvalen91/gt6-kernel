package com.szchoiceway.canbus.jly.data;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public interface OnDataProduce<T, V> {
    void onFinish(ConcurrentHashMap<T, V> showItems);

    void onItemAdd(V V);

    void onItemRefresh(ConcurrentHashMap<T, V> showItems);
}
