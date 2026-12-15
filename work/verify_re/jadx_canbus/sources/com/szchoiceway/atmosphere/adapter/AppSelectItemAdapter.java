package com.szchoiceway.atmosphere.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppSelectItemAdapter extends BaseAdapter {
    private Context context;
    private String[] data;
    private AdapterView.OnItemClickListener onItemClickListener;
    private Map<Integer, Boolean> selectedMap;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public AppSelectItemAdapter(Context context, int pageId) {
        this.context = context;
        this.data = context.getResources().getStringArray(pageId);
        HashMap map = new HashMap();
        this.selectedMap = map;
        map.put(0, false);
        this.selectedMap.put(1, true);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.length;
    }

    @Override // android.widget.Adapter
    public String getItem(int position) {
        return this.data[position];
    }

    public void setSelect(int position, boolean isSelected) {
        this.selectedMap.put(Integer.valueOf(position), Boolean.valueOf(isSelected));
    }

    @Override // android.widget.Adapter
    public View getView(final int position, final View convertView, final ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.context).inflate(R.layout.adapter_app_item, parent, false);
        }
        RadioButton radioButton = (RadioButton) convertView.findViewById(R.id.rdbLangTCN);
        radioButton.setText(getItem(position));
        Boolean bool = this.selectedMap.get(Integer.valueOf(position));
        if (bool != null && bool.booleanValue()) {
            radioButton.setChecked(true);
        } else {
            radioButton.setChecked(false);
        }
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.atmosphere.adapter.AppSelectItemAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Boolean bool2 = (Boolean) AppSelectItemAdapter.this.selectedMap.get(Integer.valueOf(position));
                if (bool2 != null) {
                    AppSelectItemAdapter.this.selectedMap.put(Integer.valueOf(position), Boolean.valueOf(!bool2.booleanValue()));
                } else {
                    AppSelectItemAdapter.this.selectedMap.put(Integer.valueOf(position), true);
                }
                AppSelectItemAdapter.this.notifyDataSetChanged();
                if (AppSelectItemAdapter.this.onItemClickListener != null) {
                    AdapterView.OnItemClickListener onItemClickListener = AppSelectItemAdapter.this.onItemClickListener;
                    AdapterView<?> adapterView = (AdapterView) parent;
                    View view2 = convertView;
                    int i = position;
                    onItemClickListener.onItemClick(adapterView, view2, i, i);
                }
            }
        });
        return convertView;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    public Map<Integer, Boolean> getSelectMap() {
        return this.selectedMap;
    }
}
