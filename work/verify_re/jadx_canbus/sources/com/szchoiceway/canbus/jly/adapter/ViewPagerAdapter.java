package com.szchoiceway.canbus.jly.adapter;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPagerAdapter extends PagerAdapter {
    private static final String TAG = "ViewPagerAdapter";
    private Context context;
    private List<View> views;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    public ViewPagerAdapter(List<View> views, Context context) {
        this.views = views;
        this.context = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.views.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(View container, int position) {
        Log.i(TAG, "position = " + position);
        try {
            position %= this.views.size();
            if (position < 0) {
                position = this.views.size() + position;
            }
            ViewParent parent = this.views.get(position).getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.views.get(position));
            }
            ((ViewPager) container).addView(this.views.get(position), 0);
        } catch (Exception unused) {
        }
        return this.views.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object) {
        return super.getItemPosition(object);
    }
}
