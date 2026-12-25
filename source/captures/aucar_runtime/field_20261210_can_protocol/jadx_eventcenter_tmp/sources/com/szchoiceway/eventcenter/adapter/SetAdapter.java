package com.szchoiceway.eventcenter.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.szchoiceway.eventcenter.base.ItemBeanBase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SetAdapter extends BaseAdapter {
    private static final String TAG = "SetAdapter";
    private List<ItemBeanBase> list = new ArrayList();
    private Context mContext;
    private View mDetailedView;
    public FunctionListener mFunctionListener;
    private ViewGroup mParentView;

    public interface FunctionListener {
        String getStrValueByTag(int i);

        int getValueByTag(int i);

        void onBtnClick(int i, String str, int i2, String str2);
    }

    public SetAdapter(Context context) {
        this.mContext = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ItemBeanBase> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        List<ItemBeanBase> list = this.list;
        if (list == null || i >= list.size()) {
            return null;
        }
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ItemBeanBase.ItemViewHolderBase viewHolder;
        List<ItemBeanBase> list = this.list;
        if (list != null && i >= 0 && i < list.size()) {
            if (this.mParentView == null) {
                this.mParentView = (ViewGroup) viewGroup.getParent();
            }
            ItemBeanBase itemBeanBase = this.list.get(i);
            if (view != null) {
            }
            if (view != null) {
                viewHolder = itemBeanBase.getViewHolder(view);
                if (viewHolder == null) {
                    view = itemBeanBase.initViewHolder(this.mContext, viewGroup);
                    viewHolder = itemBeanBase.getViewHolder(view);
                }
            } else {
                view = itemBeanBase.initViewHolder(this.mContext, viewGroup);
                viewHolder = itemBeanBase.getViewHolder(view);
            }
            if (itemBeanBase != null && view != null) {
                if (itemBeanBase.isEnable()) {
                    view.setAlpha(1.0f);
                } else {
                    view.setAlpha(0.4f);
                }
            }
            itemBeanBase.setConsoleDataCallback(new ItemBeanBase.DataCallback() { // from class: com.szchoiceway.eventcenter.adapter.SetAdapter.1
                @Override // com.szchoiceway.eventcenter.base.ItemBeanBase.DataCallback
                public String getStrValue(int i2) {
                    return SetAdapter.this.mFunctionListener != null ? SetAdapter.this.mFunctionListener.getStrValueByTag(i2) : "";
                }

                @Override // com.szchoiceway.eventcenter.base.ItemBeanBase.DataCallback
                public int getValue(int i2) {
                    if (SetAdapter.this.mFunctionListener != null) {
                        return SetAdapter.this.mFunctionListener.getValueByTag(i2);
                    }
                    return 0;
                }

                @Override // com.szchoiceway.eventcenter.base.ItemBeanBase.DataCallback
                public void onBtnClick(int i2, String str, int i3, String str2) {
                    if (SetAdapter.this.mFunctionListener != null) {
                        SetAdapter.this.mFunctionListener.onBtnClick(i2, str, i3, str2);
                    }
                }
            });
            itemBeanBase.registerEvent(viewHolder);
            itemBeanBase.updateDisplay(this.mContext, viewHolder);
        }
        return view;
    }

    public void setFunctionListener(FunctionListener functionListener) {
        this.mFunctionListener = functionListener;
    }

    public void setList(List<ItemBeanBase> list) {
        List<ItemBeanBase> list2 = this.list;
        if (list2 != null) {
            list2.clear();
        }
        this.list.addAll(list);
    }
}
