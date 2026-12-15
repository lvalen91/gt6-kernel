package com.szchoiceway.canbus.BENZ;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverEnergyMain extends FragmentCanBase implements ViewPager.OnPageChangeListener {
    private List<Fragment> fragmentList;
    private FragmentStatePagerAdapter mAdapter;
    private View view;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_landrover_engrgy_main, container, false);
        this.view = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ViewPager viewPager = (ViewPager) view.findViewById(R.id.viewpager);
        ArrayList arrayList = new ArrayList();
        this.fragmentList = arrayList;
        arrayList.add(new FragmentLandRoverEnergy());
        this.fragmentList.add(new FragmentLandRoverQiTaEnergy());
        Adapter adapter = new Adapter(getChildFragmentManager());
        this.mAdapter = adapter;
        if (viewPager != null) {
            viewPager.setAdapter(adapter);
            viewPager.addOnPageChangeListener(this);
            viewPager.setCurrentItem(0);
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) view.findViewById(R.id.page0);
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) view.findViewById(R.id.page1);
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(true);
        }
        if (dayNightImageBtnDrawable2 != null) {
            dayNightImageBtnDrawable2.onBtnSelect(false);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.view == null || getActivity() == null) {
            return;
        }
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.view.findViewById(R.id.page0);
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.view.findViewById(R.id.page1);
        if (position == 0) {
            if (dayNightImageBtnDrawable != null) {
                dayNightImageBtnDrawable.onBtnSelect(true);
            }
            if (dayNightImageBtnDrawable2 != null) {
                dayNightImageBtnDrawable2.onBtnSelect(false);
                return;
            }
            return;
        }
        if (dayNightImageBtnDrawable != null) {
            dayNightImageBtnDrawable.onBtnSelect(false);
        }
        if (dayNightImageBtnDrawable2 != null) {
            dayNightImageBtnDrawable2.onBtnSelect(true);
        }
    }

    private final class Adapter extends FragmentStatePagerAdapter {
        public Adapter(FragmentManager fm) {
            super(fm);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return (Fragment) FragmentLandRoverEnergyMain.this.fragmentList.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return FragmentLandRoverEnergyMain.this.fragmentList.size();
        }
    }
}
