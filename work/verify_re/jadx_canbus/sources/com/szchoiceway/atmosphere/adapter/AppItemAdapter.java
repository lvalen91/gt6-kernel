package com.szchoiceway.atmosphere.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class AppItemAdapter extends BaseAdapter {
    private int checkPosition;
    private Context context;
    private String[] data;
    private AdapterView.OnItemClickListener onItemClickListener;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public AppItemAdapter(Context context, int pageId) {
        this.context = context;
        this.data = context.getResources().getStringArray(pageId);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.length;
    }

    @Override // android.widget.Adapter
    public String getItem(int position) {
        return this.data[position];
    }

    @Override // android.widget.Adapter
    public View getView(final int position, final View convertView, final ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.context).inflate(R.layout.adapter_app_item, parent, false);
        }
        RadioButton radioButton = (RadioButton) convertView.findViewById(R.id.rdbLangTCN);
        radioButton.setText(getItem(position));
        if (this.checkPosition == position) {
            radioButton.setChecked(true);
        } else {
            radioButton.setChecked(false);
        }
        radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.szchoiceway.atmosphere.adapter.AppItemAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    AppItemAdapter.this.setCheckPosition(position);
                    AppItemAdapter.this.notifyDataSetChanged();
                    if (AppItemAdapter.this.onItemClickListener != null) {
                        AdapterView.OnItemClickListener onItemClickListener = AppItemAdapter.this.onItemClickListener;
                        AdapterView<?> adapterView = (AdapterView) parent;
                        View view = convertView;
                        int i = position;
                        onItemClickListener.onItemClick(adapterView, view, i, i);
                    }
                }
            }
        });
        return convertView;
    }

    public void setCheckPosition(int position) {
        this.checkPosition = position;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
