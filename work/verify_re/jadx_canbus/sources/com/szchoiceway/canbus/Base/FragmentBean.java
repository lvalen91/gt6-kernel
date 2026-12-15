package com.szchoiceway.canbus.Base;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBean {
    LinkedHashMap<Integer, String> childFragmet = null;
    String mainFragment;

    public String getMainFragment() {
        return this.mainFragment;
    }

    public void setMainFragment(String mainFragment) {
        this.mainFragment = mainFragment;
    }

    public LinkedHashMap<Integer, String> getChildFragmet() {
        return this.childFragmet;
    }

    public void setChildFragmet(LinkedHashMap<Integer, String> childFragmet) {
        this.childFragmet = childFragmet;
    }
}
