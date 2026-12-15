package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus.jly.adapter.ViewPagerAdapter;
import com.szchoiceway.canbus.jly.data.MainItemData;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import com.szchoiceway.view.DayNightTabLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MainView extends BaseViewImpl implements ViewPager.OnPageChangeListener, View.OnClickListener, IMainView {
    private IMainPresenter iMainPresenter;
    private Adapter item0ViewPageItemAdapter0;
    private Adapter item0ViewPageItemAdapter1;
    private Adapter item0ViewPageItemAdapter2;
    private TextView item0ViewPageItemTitle0;
    private Adapter item1ViewPageItemAdapter0;
    private Adapter item1ViewPageItemAdapter1;
    private Adapter item1ViewPageItemAdapter2;
    private Adapter itemAdapter0;
    private Adapter itemAdapter1;
    private Adapter itemAdapter2;
    private DayNightTabLayout mTopTabLayout;
    private ViewPager viewPager_main;

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    public MainView(Context context) {
        super(context);
    }

    public MainView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MainView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public MainView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl, com.szchoiceway.canbus.jly.views.BaseView
    public void init() {
        super.init();
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl
    protected OnCanServiceInit bindCanService() {
        return (OnCanServiceInit) this.iMainPresenter;
    }

    private void setupMVP() {
        this.iMainPresenter = new MainPresenter(this);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl, com.szchoiceway.canbus.jly.views.BaseView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.iMainPresenter.start();
        Log.e(TAG, "=====onAttachedToWindow========");
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl, com.szchoiceway.canbus.jly.views.BaseView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.iMainPresenter.stop();
        Log.e(TAG, "=====onDetachedFromWindow========");
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView(R.layout.jly_can_man_view);
        setupMVP();
        initView(view);
        this.iMainPresenter.getInitData();
        return view;
    }

    private void initView(View view) {
        DayNightTabLayout dayNightTabLayout = (DayNightTabLayout) view.findViewById(R.id.rg_bottom);
        this.mTopTabLayout = dayNightTabLayout;
        dayNightTabLayout.setTabRippleColorResource(R.color.transparent);
        this.mTopTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.szchoiceway.canbus.jly.views.MainView.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                Log.i(BaseView.TAG, "onTabSelected:onItemSelected ");
                MainView.this.onItemSelected(tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                MainView.this.onItemSelected(tab);
            }
        });
        this.viewPager_main = (ViewPager) view.findViewById(R.id.viewPager_main);
        this.viewPager_main.setAdapter(new ViewPagerAdapter(getViewPageViews(), this.mContext));
        this.viewPager_main.setOnPageChangeListener(this);
        this.viewPager_main.setCurrentItem(0);
    }

    private List<View> getViewPageViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getViewPageItem0());
        arrayList.add(getViewPageItem1());
        arrayList.add(getViewPageItem2());
        arrayList.add(getViewPageItem3());
        return arrayList;
    }

    private View getViewPageItem3() {
        return View.inflate(this.mContext, R.layout.jly_power_amp_view, null);
    }

    private View getViewPageItem2() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_main_viewpage_item2, null);
        initItem2(viewInflate);
        return viewInflate;
    }

    private void initItem2(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.itemAdapter2 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private View getViewPageItem1() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_main_viewpage_item0, null);
        initItem1(viewInflate);
        return viewInflate;
    }

    private void initItem1(View inflate) {
        ViewPager viewPager = (ViewPager) inflate.findViewById(R.id.viewPager);
        viewPager.setAdapter(new ViewPagerAdapter(getItem1ViewPageViews(), this.mContext));
        ((CirclePageIndicator) inflate.findViewById(R.id.circle_indicator)).setViewPager(viewPager);
    }

    private List<View> getItem1ViewPageViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getItem1ViewPageItem0());
        arrayList.add(getItem1ViewPageItem1());
        arrayList.add(getItem1ViewPageItem2());
        return arrayList;
    }

    private View getItem1ViewPageItem2() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItem1ViewPageItem2(viewInflate);
        return viewInflate;
    }

    private void initItem1ViewPageItem2(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_title)).setText(R.string.jly_other_set);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item1ViewPageItemAdapter2 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private View getItem1ViewPageItem1() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItem1ViewPageItem1(viewInflate);
        return viewInflate;
    }

    private void initItem1ViewPageItem1(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_title)).setText(R.string.jly_Car_door_settings);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item1ViewPageItemAdapter1 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private View getItem1ViewPageItem0() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItem1ViewPageItem0(viewInflate);
        return viewInflate;
    }

    private void initItem1ViewPageItem0(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_title)).setText(R.string.jly_Air_settings);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item1ViewPageItemAdapter0 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private View getViewPageItem0() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_main_viewpage_item0, null);
        initItem0(viewInflate);
        return viewInflate;
    }

    private void initItem0(View inflate) {
        ViewPager viewPager = (ViewPager) inflate.findViewById(R.id.viewPager);
        viewPager.setAdapter(new ViewPagerAdapter(getItem0ViewPageViews(), this.mContext));
        ((CirclePageIndicator) inflate.findViewById(R.id.circle_indicator)).setViewPager(viewPager);
    }

    private List<View> getItem0ViewPageViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getItem0ViewPageItem0());
        arrayList.add(getItem0ViewPageItem1());
        arrayList.add(getItem0ViewPageItem2());
        return arrayList;
    }

    private View getItem0ViewPageItem2() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItemViewPageItem2(viewInflate);
        return viewInflate;
    }

    private View getItem0ViewPageItem1() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItemViewPageItem1(viewInflate);
        return viewInflate;
    }

    private View getItem0ViewPageItem0() {
        View viewInflate = View.inflate(this.mContext, R.layout.jly_item0_main_viewpage_item0, null);
        initItemViewPageItem0(viewInflate);
        return viewInflate;
    }

    private void initItemViewPageItem2(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_title)).setText(R.string.jly_other);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item0ViewPageItemAdapter2 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private void initItemViewPageItem1(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_title)).setText(R.string.jly_Journey_destination);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item0ViewPageItemAdapter1 = adapter;
        recyclerView.setAdapter(adapter);
    }

    private void initItemViewPageItem0(View inflate) {
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        this.item0ViewPageItemTitle0 = (TextView) inflate.findViewById(R.id.tv_title);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Adapter adapter = new Adapter(this.iMainPresenter);
        this.item0ViewPageItemAdapter0 = adapter;
        recyclerView.setAdapter(adapter);
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainView
    public void listDataChange0(final List<MainItemData> entities) {
        if (entities == null) {
            return;
        }
        getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.MainView.2
            @Override // java.lang.Runnable
            public void run() {
                notifyItem0ViewPageItem0();
                notifyItem0ViewPageItem1();
                notifyItem0ViewPageItem2();
            }

            private void notifyItem0ViewPageItem2() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(6));
                arrayList.add(entities.get(7));
                arrayList.add(entities.get(9));
                if (MainView.this.item0ViewPageItemAdapter2 != null) {
                    MainView.this.item0ViewPageItemAdapter2.setData(arrayList);
                }
            }

            private void notifyItem0ViewPageItem1() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(1));
                arrayList.add(entities.get(3));
                arrayList.add(entities.get(5));
                arrayList.add(entities.get(8));
                arrayList.add(entities.get(10));
                arrayList.add(entities.get(12));
                if (MainView.this.item0ViewPageItemAdapter1 != null) {
                    MainView.this.item0ViewPageItemAdapter1.setData(arrayList);
                }
            }

            private void notifyItem0ViewPageItem0() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(0));
                arrayList.add(entities.get(2));
                arrayList.add(entities.get(4));
                arrayList.add(entities.get(11));
                if (MainView.this.item0ViewPageItemTitle0 != null) {
                    MainView.this.item0ViewPageItemTitle0.setText(((MainItemData) entities.get(0)).strDes);
                }
                if (MainView.this.item0ViewPageItemAdapter0 != null) {
                    MainView.this.item0ViewPageItemAdapter0.setData(arrayList);
                }
            }
        });
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainView
    public void listDataChange1(final List<MainItemData> entities) {
        if (entities == null) {
            return;
        }
        getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.MainView.3
            private void notifyItem1ViewPageItem0() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(0));
                arrayList.add(entities.get(1));
                arrayList.add(entities.get(2));
                if (MainView.this.item1ViewPageItemAdapter0 != null) {
                    MainView.this.item1ViewPageItemAdapter0.setData(arrayList);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                notifyItem1ViewPageItem0();
                notifyItem1ViewPageItem1();
                notifyItem1ViewPageItem2();
            }

            private void notifyItem1ViewPageItem2() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(5));
                arrayList.add(entities.get(6));
                arrayList.add(entities.get(8));
                arrayList.add(entities.get(9));
                if (MainView.this.item1ViewPageItemAdapter2 != null) {
                    MainView.this.item1ViewPageItemAdapter2.setData(arrayList);
                }
            }

            private void notifyItem1ViewPageItem1() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(entities.get(3));
                arrayList.add(entities.get(4));
                arrayList.add(entities.get(7));
                if (MainView.this.item1ViewPageItemAdapter1 != null) {
                    MainView.this.item1ViewPageItemAdapter1.setData(arrayList);
                }
            }
        });
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainView
    public void listDataChange2(final List<MainItemData> entities) {
        if (entities == null) {
            return;
        }
        getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.MainView.4
            @Override // java.lang.Runnable
            public void run() {
                MainView.this.itemAdapter2.setData(entities);
                final SysProviderOpt sysProviderOpt = new SysProviderOpt(MainView.this.mContext);
                entities.add(new MainItemData(MainView.this.getContext().getString(R.string.lbl_jly_360page_direction), sysProviderOpt.getRecordBoolean("360_interface_direction", true) ? 1 : 0, 4, new String[]{MainView.this.getContext().getString(R.string.lbl_jly_direction_fan), MainView.this.getContext().getString(R.string.lbl_jly_direction_zheng)}, new MainItemData.OnClick() { // from class: com.szchoiceway.canbus.jly.views.MainView.4.1
                    @Override // com.szchoiceway.canbus.jly.data.MainItemData.OnClick
                    public void onclick(int value) {
                        Log.e(BaseView.TAG, "==onclickExtra======");
                        sysProviderOpt.updateRecord("360_interface_direction", value + "");
                    }
                }));
            }
        });
    }

    private static final class Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        IMainPresenter iMainPresenter;
        private List<MainItemData> list = new ArrayList();

        public Adapter(IMainPresenter iMainPresenter) {
            Log.e(BaseView.TAG, "=======iMainPresenter=======" + (iMainPresenter == null));
            this.iMainPresenter = iMainPresenter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            if (viewType == 5) {
                return new AdapterHolderNone(this.iMainPresenter, View.inflate(parent.getContext(), R.layout.jly_main_view_page_item0_recycle_item, null));
            }
            if (viewType == 4) {
                return new AdapterHolderButton(this.iMainPresenter, View.inflate(parent.getContext(), R.layout.jly_main_view_page_item1_recycle_item, null));
            }
            if (viewType == 2) {
                return new AdapterHolderSeekBar(this.iMainPresenter, View.inflate(parent.getContext(), R.layout.jly_main_view_page_item1_recycle_item, null));
            }
            return new AdapterHolderNone(this.iMainPresenter, View.inflate(parent.getContext(), R.layout.jly_main_view_page_item0_recycle_item, null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            if (getItemViewType(position) == 5) {
                ((AdapterHolderNone) holder).refreshData(this.list.get(position));
            } else if (getItemViewType(position) == 4) {
                ((AdapterHolderButton) holder).refreshData(this.list.get(position));
            } else if (getItemViewType(position) == 2) {
                ((AdapterHolderSeekBar) holder).refreshData(this.list.get(position));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.list.get(position).type;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.list.size();
        }

        public void setData(List<MainItemData> list) {
            this.list = list;
            notifyDataSetChanged();
        }

        public static final class AdapterHolderNone extends RecyclerView.ViewHolder {
            private final TextView tv_show_dec;
            private final TextView tv_show_inform;
            private final TextView tv_show_title;

            public AdapterHolderNone(IMainPresenter iMainPresenter, View itemView) {
                super(itemView);
                this.tv_show_title = (TextView) itemView.findViewById(R.id.tv_show_title);
                this.tv_show_inform = (TextView) itemView.findViewById(R.id.tv_show_inform);
                this.tv_show_dec = (TextView) itemView.findViewById(R.id.tv_show_dec);
            }

            public void refreshData(MainItemData dataEntity) {
                try {
                    this.tv_show_title.setText(dataEntity.title);
                    this.tv_show_inform.setText(dataEntity.strValue);
                    if (dataEntity.strDes != null) {
                        this.tv_show_dec.setText(dataEntity.strDes);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public static final class AdapterHolderButton extends RecyclerView.ViewHolder implements View.OnClickListener {
            private IMainPresenter iMainPresenter;
            private MainItemData mainItemData;
            private final TextView tv_show_dec;
            private final TextView tv_show_inform;
            private final TextView tv_show_title;

            public AdapterHolderButton(IMainPresenter iMainPresenter, View itemView) {
                super(itemView);
                this.iMainPresenter = iMainPresenter;
                itemView.setOnClickListener(this);
                this.tv_show_title = (TextView) itemView.findViewById(R.id.tv_show_title);
                this.tv_show_inform = (TextView) itemView.findViewById(R.id.tv_show_inform);
                this.tv_show_dec = (TextView) itemView.findViewById(R.id.tv_show_dec);
            }

            public void refreshData(MainItemData dataEntity) {
                try {
                    this.mainItemData = dataEntity;
                    this.tv_show_title.setText(dataEntity.title);
                    if (dataEntity.strValueArr != null) {
                        this.tv_show_inform.setText(dataEntity.strValueArr[dataEntity.value]);
                    }
                    this.tv_show_dec.setText(dataEntity.strDes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (this.mainItemData.onClick != null) {
                    MainItemData.OnClick onClick = this.mainItemData.onClick;
                    MainItemData mainItemData = this.mainItemData;
                    int i = mainItemData.value != 1 ? 1 : 0;
                    mainItemData.value = i;
                    onClick.onclick(i);
                    try {
                        refreshData(this.mainItemData);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (this.mainItemData.strValueArr != null && this.mainItemData.strValueArr.length == 2) {
                    if (this.mainItemData.value == 1) {
                        this.mainItemData.value = 0;
                    } else {
                        this.mainItemData.value = 1;
                    }
                    refreshData(this.mainItemData);
                } else if (this.mainItemData.strValueArr != null && this.mainItemData.strValueArr.length == 3) {
                    this.mainItemData.value++;
                    if (this.mainItemData.value >= this.mainItemData.strValueArr.length) {
                        this.mainItemData.value = 0;
                    }
                    refreshData(this.mainItemData);
                }
                this.iMainPresenter.sendCmdToCanbus(this.mainItemData);
            }
        }

        public static final class AdapterHolderSeekBar extends RecyclerView.ViewHolder implements View.OnClickListener {
            private IMainPresenter iMainPresenter;
            private MainItemData mainItemData;
            private final TextView tv_show_dec;
            private final TextView tv_show_inform;
            private final TextView tv_show_title;

            public AdapterHolderSeekBar(IMainPresenter iMainPresenter, View itemView) {
                super(itemView);
                this.iMainPresenter = iMainPresenter;
                itemView.setOnClickListener(this);
                this.tv_show_title = (TextView) itemView.findViewById(R.id.tv_show_title);
                this.tv_show_inform = (TextView) itemView.findViewById(R.id.tv_show_inform);
                this.tv_show_dec = (TextView) itemView.findViewById(R.id.tv_show_dec);
            }

            public void refreshData(MainItemData dataEntity) {
                try {
                    this.mainItemData = dataEntity;
                    this.tv_show_title.setText(dataEntity.title);
                    if (dataEntity.strValueArr != null) {
                        this.tv_show_inform.setText(dataEntity.strValueArr[dataEntity.value]);
                    } else {
                        this.tv_show_inform.setText(dataEntity.value + "%");
                    }
                    this.tv_show_dec.setText(dataEntity.strDes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Log.e(BaseView.TAG, "====onClick=======");
                new SeekBarPopupWinWrap(this.itemView.getContext(), new SeekBarPopupWinWrap.OnDismissListener() { // from class: com.szchoiceway.canbus.jly.views.MainView.Adapter.AdapterHolderSeekBar.1
                    @Override // com.szchoiceway.canbus.jly.views.SeekBarPopupWinWrap.OnDismissListener
                    public void onDismissReal(MainItemData mainItemData) {
                        AdapterHolderSeekBar.this.refreshData(mainItemData);
                        AdapterHolderSeekBar.this.iMainPresenter.sendCmdToCanbus(mainItemData);
                    }
                }).showPopupWin(this.mainItemData);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        DayNightTabLayout dayNightTabLayout = this.mTopTabLayout;
        if (dayNightTabLayout != null) {
            dayNightTabLayout.getTabAt(position).select();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemSelected(TabLayout.Tab tab) {
        ViewGroup viewGroup = (ViewGroup) tab.getCustomView();
        String str = viewGroup != null ? (String) viewGroup.getChildAt(0).getTag() : "";
        Log.i(TAG, "onItemSelected: " + str);
        str.hashCode();
        switch (str) {
            case "amp":
                if (!new SysProviderOpt(this.mContext).getRecordBoolean(SysProviderOpt.SYS_ORIGINAL_WITH_AMP, true)) {
                    Toast.makeText(this.mContext, R.string.lbl_no_device, 1).show();
                    break;
                } else {
                    this.viewPager_main.setCurrentItem(3, true);
                    break;
                }
                break;
            case "car":
                this.viewPager_main.setCurrentItem(1, true);
                break;
            case "set":
                this.viewPager_main.setCurrentItem(2, true);
                break;
            case "trip":
                this.viewPager_main.setCurrentItem(0, true);
                break;
        }
    }
}
