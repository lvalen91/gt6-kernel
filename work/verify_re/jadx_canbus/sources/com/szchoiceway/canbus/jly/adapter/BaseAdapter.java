package com.szchoiceway.canbus.jly.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAdapter<T, V> extends RecyclerView.Adapter<ViewHolder> {
    protected Context mContext;
    private OnRecyclerViewItemClick onRecyclerViewItemClick;
    private List<V> showItems = new LinkedList();

    protected abstract ViewHolder getHolder(View v, int viewType);

    protected abstract int getItemType(V v);

    abstract View getView(int viewType);

    protected int sortCompare(V o1, V o2) {
        return 0;
    }

    public BaseAdapter(Context context) {
        this.mContext = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.setData(this.showItems.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return getHolder(getView(viewType), viewType);
    }

    public void setOnRecyclerViewItemClick(OnRecyclerViewItemClick onRecyclerViewItemClick) {
        this.onRecyclerViewItemClick = onRecyclerViewItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getItemType(this.showItems.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.showItems.size();
    }

    public void setData(ConcurrentHashMap<T, V> showItems) {
        LinkedList linkedList = new LinkedList(showItems.values());
        this.showItems = linkedList;
        Collections.sort(linkedList, new Comparator<V>() { // from class: com.szchoiceway.canbus.jly.adapter.BaseAdapter.1
            @Override // java.util.Comparator
            public int compare(V o1, V o2) {
                return BaseAdapter.this.sortCompare(o1, o2);
            }
        });
        notifyDataSetChanged();
    }

    public void setData(List<V> vs) {
        this.showItems = vs;
        Collections.sort(vs, new Comparator<V>() { // from class: com.szchoiceway.canbus.jly.adapter.BaseAdapter.2
            @Override // java.util.Comparator
            public int compare(V o1, V o2) {
                return BaseAdapter.this.sortCompare(o1, o2);
            }
        });
        notifyDataSetChanged();
    }

    static abstract class ViewHolder<V> extends RecyclerView.ViewHolder {
        V v;
        private WeakReference<BaseAdapter> weakReference;

        protected abstract void setItemData(V showItem);

        /* JADX INFO: Access modifiers changed from: private */
        public BaseAdapter getBaseAdapter() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get();
            }
            return null;
        }

        public ViewHolder(View itemView) {
            super(itemView);
        }

        public ViewHolder(View itemView, BaseAdapter baseAdapter) {
            super(itemView);
            this.weakReference = new WeakReference<>(baseAdapter);
            if (getBaseAdapter() == null || getBaseAdapter().onRecyclerViewItemClick == null) {
                return;
            }
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ViewHolder.this.getBaseAdapter().onRecyclerViewItemClick.onItemClick(ViewHolder.this.getAdapterPosition());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(V showItem) {
            this.v = showItem;
            setItemData(showItem);
        }

        protected V getItemData() {
            return this.v;
        }
    }
}
