package com.szchoiceway.canbus.jly.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class PopupRecyclerViewPopupWinAdapter extends BaseAdapter<Integer, String> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    public int getItemType(String s) {
        return 0;
    }

    public PopupRecyclerViewPopupWinAdapter(Context context) {
        super(context);
    }

    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    View getView(int viewType) {
        return View.inflate(this.mContext, R.layout.jly_car_set_view_popuwin_item, null);
    }

    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    protected BaseAdapter.ViewHolder getHolder(View v, int viewType) {
        return new Holder(v, this);
    }

    private static final class Holder extends BaseAdapter.ViewHolder<String> {
        private final TextView tv_show_title;

        Holder(View itemView, BaseAdapter baseAdapter) {
            super(itemView, baseAdapter);
            this.tv_show_title = (TextView) itemView.findViewById(R.id.tv_show_title);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(String showItem) {
            TextView textView = this.tv_show_title;
            if (textView != null) {
                textView.setText(showItem);
            }
        }
    }
}
