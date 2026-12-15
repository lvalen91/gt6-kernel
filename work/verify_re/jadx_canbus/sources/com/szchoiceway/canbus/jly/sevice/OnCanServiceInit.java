package com.szchoiceway.canbus.jly.sevice;

import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.DataEntity;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public interface OnCanServiceInit {
    String geSaveFileName();

    String getReceiveCallBackTag();

    ConcurrentHashMap<Integer, DataEntity> getSaveData();

    void onConnectCanBus(IJLYService ijryService);

    void onGetCacheFinish(String jsopStr);

    void onReceiveData(byte[] bytes);

    void onReceiveUpdateData(byte[] bytes);
}
