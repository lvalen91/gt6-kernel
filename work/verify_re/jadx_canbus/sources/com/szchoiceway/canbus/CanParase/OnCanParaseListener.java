package com.szchoiceway.canbus.CanParase;

/* JADX INFO: loaded from: classes.dex */
public interface OnCanParaseListener {
    void enableBackcarMode(boolean enable);

    byte[] getAirData(int dataType, byte[] byData);

    void initCanInfor();

    boolean isInRightAuxMode();

    void recCanData(byte[] bydata);

    void refreshCanInfor();

    void uninCanInfor();
}
