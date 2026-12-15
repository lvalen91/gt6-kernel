package com.szchoiceway.eventcenter.base;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.configs.ItemConfigBase;
import com.szchoiceway.view.DayNightTextView;
import com.szchoiceway.view.DayNightView;

/* JADX INFO: loaded from: classes.dex */
public class ItemBean10 extends ItemBeanBase implements View.OnClickListener, View.OnLongClickListener {
    String name = "";
    String key = "";
    int value = 0;
    String what = "";
    int deviceId = 0;

    public static class ItemBean10Viewholder extends ItemBeanBase.ItemViewHolderBase {
        public DayNightTextView tvConnectState;
        public DayNightTextView tvName;
        public DayNightView vItemClick;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public String getWhat() {
        return this.what;
    }

    public void setWhat(String str) {
        this.what = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(int i) {
        this.deviceId = i;
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public void updateDisplay(Context context, ItemBeanBase.ItemViewHolderBase itemViewHolderBase) {
        ItemBean10Viewholder itemBean10Viewholder;
        DayNightTextView dayNightTextView;
        if (context == null || itemViewHolderBase == null || (dayNightTextView = (itemBean10Viewholder = (ItemBean10Viewholder) itemViewHolderBase).tvName) == null) {
            return;
        }
        dayNightTextView.setText(this.name);
        if (this.mDataCallback != null) {
            boolean z = 1 == this.mDataCallback.getValue(this.deviceId);
            dayNightTextView.setSelect(z);
            DayNightTextView dayNightTextView2 = itemBean10Viewholder.tvConnectState;
            if (dayNightTextView2 != null) {
                dayNightTextView2.setVisibility(z ? 8 : 0);
                if (z) {
                    dayNightTextView2.setText(this.mDataCallback.getStrValue(1));
                }
            }
        }
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public void registerEvent(ItemBeanBase.ItemViewHolderBase itemViewHolderBase) {
        DayNightView dayNightView;
        if (itemViewHolderBase == null || (dayNightView = ((ItemBean10Viewholder) itemViewHolderBase).vItemClick) == null) {
            return;
        }
        dayNightView.setOnClickListener(this);
        if (ItemConfigBase.WHAT_CONNECT_BLUETOOTH_PAIRED.equals(this.what)) {
            dayNightView.setOnLongClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Log.i("TAG", "onClickupdateDisplay: " + view.getId());
        if (this.mDataCallback != null) {
            this.mDataCallback.onBtnClick(0, this.key, this.value, this.what);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (this.mDataCallback == null) {
            return true;
        }
        this.mDataCallback.onBtnClick(0, this.key, this.value, ItemConfigBase.WHAT_UNPAIR_BLUETOOTH);
        return true;
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public View initViewHolder(Context context, ViewGroup viewGroup) {
        ItemBean10Viewholder itemBean10Viewholder = new ItemBean10Viewholder();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ch_land_fragment_list_item_10, viewGroup, false);
        itemBean10Viewholder.tvName = (DayNightTextView) viewInflate.findViewById(R.id.tvName);
        itemBean10Viewholder.tvConnectState = (DayNightTextView) viewInflate.findViewById(R.id.tvConnectState);
        itemBean10Viewholder.vItemClick = (DayNightView) viewInflate.findViewById(R.id.vItemClick);
        viewInflate.setTag(R.id.Tag_ITEM_BEAN_10, itemBean10Viewholder);
        return viewInflate;
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public ItemBeanBase.ItemViewHolderBase getViewHolder(View view) {
        return (ItemBean10Viewholder) view.getTag(R.id.Tag_ITEM_BEAN_10);
    }
}
