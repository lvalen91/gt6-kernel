package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import com.szchoiceway.canbus.jly.data.MainItemData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IMainModel {
    List<MainItemData> getInitData0(Context context);

    List<MainItemData> getInitData1(Context context);

    List<MainItemData> getInitData2(Context context);

    List<MainItemData> getResfresh(byte[] bytes);

    List<MainItemData> getResfresh1(byte[] bytes);

    List<MainItemData> getResfresh2(byte[] bytes);

    List<MainItemData> getResfreshExtra(byte[] bytes);
}
