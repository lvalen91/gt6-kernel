package com.szchoiceway.canbus.SanLing;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MyAdapter extends BaseAdapter {
    private static PowerEntity powerEntity = new PowerEntity();
    Context context;
    private boolean isInit;
    private OnItemClick onItemClick;
    String[] titles = {"FAD :", "BAL :", "EQUALIZER :", "BASS :", "TRE :", "MTD :", "PUNCH :", "VOL :", "SURROUND TYPE :", "LISTENING POSITION :", "Premidia HD :", "SCV :", "Dolby Volume :", "AMP STATE :"};
    private List<String> strings = new ArrayList();
    int index = -1;

    public interface OnItemClick {
        void onItemClic(int position, boolean isPre);
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    public MyAdapter(Context context) {
        this.isInit = true;
        this.context = context;
        updateData();
        this.isInit = false;
    }

    public void update(PowerEntity powerEntity2) {
        powerEntity = powerEntity2;
        this.index = -1;
        updateData();
        notifyDataSetChanged();
    }

    public void updateData() {
        adddata(powerEntity.currentFAD + "");
        adddata(powerEntity.currentBAL + "");
        int i = powerEntity.equalizer;
        if (i == 0) {
            adddata("ROCK");
        } else if (i == 1) {
            adddata("POP");
        } else if (i == 2) {
            adddata("HIPHOP");
        } else if (i == 3) {
            adddata("JAZZ");
        } else if (i == 4) {
            adddata("NORMAL");
        }
        adddata(powerEntity.currentBASS + "");
        adddata(powerEntity.currentTRE + "");
        adddata(powerEntity.currentMTD + "");
        adddata(powerEntity.currentPUNCH + "");
        adddata(powerEntity.vol + "");
        if (powerEntity.currentSurrondType == 0) {
            adddata("OFF");
        } else if (powerEntity.currentSurrondType == 1) {
            adddata("DTS neural");
        } else {
            adddata("PRIMIDIA WIDE");
        }
        if (powerEntity.currentListenPosition == 0) {
            adddata("ALL");
        } else if (powerEntity.currentListenPosition == 1) {
            adddata("FRONT");
        } else {
            adddata("DRIVER");
        }
        if (powerEntity.currentPrimidiaHD == 0) {
            adddata("OFF");
        } else if (powerEntity.currentPrimidiaHD == 1) {
            adddata("low");
        } else {
            adddata("high");
        }
        if (powerEntity.currentSCV == 0) {
            adddata("off");
        } else if (powerEntity.currentSCV == 1) {
            adddata("low");
        } else if (powerEntity.currentSCV == 2) {
            adddata("mid");
        } else {
            adddata("high");
        }
        if (powerEntity.currentDolbyVolume == 0) {
            adddata("off");
        } else if (powerEntity.currentDolbyVolume == 1) {
            adddata("low");
        } else if (powerEntity.currentDolbyVolume == 2) {
            adddata("mid");
        } else {
            adddata("high");
        }
        if (powerEntity.powerState == 1) {
            adddata("ON");
        } else {
            adddata("OFF");
        }
    }

    private void adddata(String rock) {
        int i = this.index + 1;
        this.index = i;
        if (this.isInit) {
            this.strings.add(i, rock);
        } else {
            this.strings.set(i, rock);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.titles.length;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = View.inflate(this.context, R.layout.lv_item_layout, null);
            viewHolder = new ViewHolder();
            viewHolder.title = (TextView) convertView.findViewById(R.id.title);
            viewHolder.content = (TextView) convertView.findViewById(R.id.content);
            viewHolder.BtnPrev0 = (ImageButton) convertView.findViewById(R.id.BtnPrev0);
            viewHolder.BtnNext0 = (ImageButton) convertView.findViewById(R.id.BtnNext0);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.title.setText(this.titles[position]);
        if (this.strings.size() != 0) {
            viewHolder.content.setText(this.strings.get(position));
        }
        viewHolder.BtnPrev0.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.SanLing.MyAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyAdapter.this.onItemClick(position, true);
            }
        });
        viewHolder.BtnNext0.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.SanLing.MyAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyAdapter.this.onItemClick(position, false);
            }
        });
        return convertView;
    }

    public void setItemClick(OnItemClick onItemClick) {
        this.onItemClick = onItemClick;
    }

    public void onItemClick(int position, boolean isPre) {
        this.onItemClick.onItemClic(position, isPre);
    }

    class ViewHolder {
        public ImageButton BtnNext0;
        public ImageButton BtnPrev0;
        TextView content;
        TextView title;

        ViewHolder() {
        }
    }
}
