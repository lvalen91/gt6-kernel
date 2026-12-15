package com.szchoiceway.canbus.jly.views;

import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.DataEntity;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public interface IPowerAmpPresenter {
    void customBalanceChange(int bal, int fad);

    void onBindCanbus(IJLYService ijryService);

    void onCustomChangeSeek0(int progress);

    void onCustomChangeSeek1(int progress);

    void onCustomChangeSeek2(int progress);

    void onCustomClickHuanYao(boolean isCheck);

    void onCustomClickMiaoBiao();

    void onCustomClickReset();

    void onCustomClickVol();

    void onCustomClickYinxiao();

    void setData(ConcurrentHashMap<Integer, DataEntity> showItems);
}
