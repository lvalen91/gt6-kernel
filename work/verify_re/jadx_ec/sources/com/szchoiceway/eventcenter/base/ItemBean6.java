package com.szchoiceway.eventcenter.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class ItemBean6 extends ItemBeanBase implements View.OnClickListener {
    int titleStrId = 0;

    public static class ItemBean6Viewholder extends ItemBeanBase.ItemViewHolderBase {
        public DayNightTextView tvName;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public void registerEvent(ItemBeanBase.ItemViewHolderBase itemViewHolderBase) {
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public void updateDisplay(Context context, ItemBeanBase.ItemViewHolderBase itemViewHolderBase) {
        DayNightTextView dayNightTextView;
        if (context == null || itemViewHolderBase == null || (dayNightTextView = ((ItemBean6Viewholder) itemViewHolderBase).tvName) == null) {
            return;
        }
        dayNightTextView.setText(this.titleStrId);
    }

    public int getTitleStrId() {
        return this.titleStrId;
    }

    public void setTitleStrId(int i) {
        this.titleStrId = i;
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public View initViewHolder(Context context, ViewGroup viewGroup) {
        ItemBean6Viewholder itemBean6Viewholder = new ItemBean6Viewholder();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ch_land_fragment_list_item_6, viewGroup, false);
        itemBean6Viewholder.tvName = (DayNightTextView) viewInflate.findViewById(R.id.tvName);
        viewInflate.setTag(R.id.Tag_ITEM_BEAN_6, itemBean6Viewholder);
        return viewInflate;
    }

    @Override // com.szchoiceway.eventcenter.base.ItemBeanBase
    public ItemBeanBase.ItemViewHolderBase getViewHolder(View view) {
        return (ItemBean6Viewholder) view.getTag(R.id.Tag_ITEM_BEAN_6);
    }
}
