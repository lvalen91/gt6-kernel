package com.szchoiceway.canbus.jly.views;

import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.MainItemData;

/* JADX INFO: loaded from: classes.dex */
public interface IMainPresenter {
    IJLYService getCanService();

    void getInitData();

    void sendCmdToCanbus(MainItemData mainItemData);

    void sendResetCmd();

    void start();

    void stop();
}
