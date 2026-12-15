package com.szchoiceway.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.tabs.TabLayout;
import com.szchoiceway.canbus.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class DayNightTabLayout extends TabLayout {
    private static final String SCROLLABLE_TAB_MAX_WIDTH = "requestedTabMaxWidth";
    private static final String SCROLLABLE_TAB_MIN_WIDTH = "scrollableTabMinWidth";
    private int mDividerDrawableDayId;
    private int mDividerDrawableNightId;
    private float mDividerDrawablePadding;
    private int mDividerShowMode;
    boolean mInNightMode;
    private int mIndicatorColorDay;
    private int mIndicatorColorNight;
    private int mOnePageMaxItem;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return super.generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public DayNightTabLayout(Context context) {
        super(context);
        this.mOnePageMaxItem = 6;
        this.mIndicatorColorDay = -16776961;
        this.mIndicatorColorNight = -1;
        this.mDividerDrawableDayId = 0;
        this.mDividerDrawableNightId = 0;
        this.mDividerDrawablePadding = 0.0f;
        this.mDividerShowMode = 0;
        this.mInNightMode = false;
    }

    public DayNightTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mOnePageMaxItem = 6;
        this.mIndicatorColorDay = -16776961;
        this.mIndicatorColorNight = -1;
        this.mDividerDrawableDayId = 0;
        this.mDividerDrawableNightId = 0;
        this.mDividerDrawablePadding = 0.0f;
        this.mDividerShowMode = 0;
        this.mInNightMode = false;
        init(context, attrs);
    }

    public DayNightTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mOnePageMaxItem = 6;
        this.mIndicatorColorDay = -16776961;
        this.mIndicatorColorNight = -1;
        this.mDividerDrawableDayId = 0;
        this.mDividerDrawableNightId = 0;
        this.mDividerDrawablePadding = 0.0f;
        this.mDividerShowMode = 0;
        this.mInNightMode = false;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DayNightTabLayout);
        this.mOnePageMaxItem = typedArrayObtainStyledAttributes.getInt(6, this.mOnePageMaxItem);
        this.mIndicatorColorDay = typedArrayObtainStyledAttributes.getColor(4, this.mIndicatorColorDay);
        this.mIndicatorColorNight = typedArrayObtainStyledAttributes.getColor(5, this.mIndicatorColorNight);
        this.mDividerDrawableDayId = typedArrayObtainStyledAttributes.getResourceId(0, this.mDividerDrawableDayId);
        this.mDividerDrawableNightId = typedArrayObtainStyledAttributes.getResourceId(1, this.mDividerDrawableNightId);
        this.mDividerDrawablePadding = typedArrayObtainStyledAttributes.getDimension(2, this.mDividerDrawablePadding);
        this.mDividerShowMode = typedArrayObtainStyledAttributes.getInt(3, this.mDividerShowMode);
        initTabMinWidth();
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mInNightMode = z;
        setSelectedTabIndicatorColor(z ? this.mIndicatorColorNight : this.mIndicatorColorDay);
        setDivider();
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setmOnePageMaxItem(int max) {
        this.mOnePageMaxItem = max;
        initTabMinWidth();
    }

    private void initTabMinWidth() {
        int i = getResources().getDisplayMetrics().widthPixels;
        int i2 = i / this.mOnePageMaxItem;
        Log.i("TAG", "initTabMinWidth: " + i + " |  " + this.mOnePageMaxItem);
        try {
            Field declaredField = TabLayout.class.getDeclaredField(SCROLLABLE_TAB_MIN_WIDTH);
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(i2));
            Field declaredField2 = TabLayout.class.getDeclaredField(SCROLLABLE_TAB_MAX_WIDTH);
            declaredField2.setAccessible(true);
            declaredField2.set(this, Integer.valueOf(i2));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    private void setDivider() {
        LinearLayout linearLayout = (LinearLayout) getChildAt(0);
        linearLayout.setShowDividers(this.mDividerShowMode);
        linearLayout.setDividerPadding((int) this.mDividerDrawablePadding);
        if (this.mDividerDrawableNightId == 0 || this.mDividerDrawableDayId == 0) {
            return;
        }
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(getContext(), this.mInNightMode ? this.mDividerDrawableNightId : this.mDividerDrawableDayId));
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mInNightMode) {
            this.mInNightMode = z;
            setSelectedTabIndicatorColor(z ? this.mIndicatorColorNight : this.mIndicatorColorDay);
            setDivider();
        }
    }
}
