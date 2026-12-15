package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import com.szchoiceway.canbus.jly.data.MainItemData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IMainView {
    Context getContext();

    void listDataChange0(List<MainItemData> entities);

    void listDataChange1(List<MainItemData> entities);

    void listDataChange2(List<MainItemData> entities);
}
