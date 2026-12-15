package com.szchoiceway.canbus.jly.views;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes.dex */
public interface PageIndicator extends ViewPager.OnPageChangeListener {
    void notifyDataSetChanged();

    void setCurrentItem(int item);

    void setOnPageChangeListener(ViewPager.OnPageChangeListener listener);

    void setViewPager(ViewPager view);

    void setViewPager(ViewPager view, int initialPosition);
}
