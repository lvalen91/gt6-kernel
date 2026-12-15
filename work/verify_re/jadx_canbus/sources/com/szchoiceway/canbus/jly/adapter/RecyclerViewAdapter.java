package com.szchoiceway.canbus.jly.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.views.LinearGradientFontSpan;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerViewAdapter extends BaseAdapter<Integer, DataEntity> {
    private static final String TAG = "PowerPmpAdapter";

    public RecyclerViewAdapter(Context context) {
        super(context);
    }

    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    View getView(int viewType) {
        if (viewType == 2) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_seek_bar, null);
        }
        if (viewType == 3) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_check_box, null);
        }
        if (viewType == 7) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_spinner, null);
        }
        if (viewType == 5) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_not_click, null);
        }
        if (viewType == 6) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_not_click, null);
        }
        if (viewType == 4) {
            return View.inflate(this.mContext, R.layout.jly_car_set_view_item_button, null);
        }
        return View.inflate(this.mContext, R.layout.jly_car_set_view_item_not_click, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    public ViewHolder getHolder(View v, int viewType) {
        if (viewType == 7) {
            return new SpinnerHolder(v);
        }
        if (viewType == 3) {
            return new CheckBoxHolder(v);
        }
        if (viewType == 2) {
            return new SeekBarHolder(v);
        }
        if (viewType == 5) {
            return new NoneEvtHolder(v);
        }
        if (viewType == 4) {
            return new ButtonHolder(v);
        }
        return new ViewHolder(v);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    public int sortCompare(DataEntity o1, DataEntity o2) {
        return o1.id - o2.id;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter
    public int getItemType(DataEntity dataEntity) {
        return dataEntity.type;
    }

    private static final class ButtonHolder extends ViewHolder {
        ButtonHolder(final View itemView) {
            super(itemView);
            if (itemView != null) {
                View viewFindViewById = itemView.findViewById(R.id.btnRight);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ButtonHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (ButtonHolder.this.getItemData().onButtonClick != null) {
                            ButtonHolder.this.getItemData().onButtonClick.onClick(ButtonHolder.this.getItemData().id, itemView);
                        }
                    }
                };
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(onClickListener);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ViewHolder, com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            super.setItemData(showItem);
        }
    }

    private static final class SpinnerHolder extends ViewHolder {
        private SpinnerAdapter adapter;
        private boolean isCustomSelect;
        private final Spinner spinner;

        SpinnerHolder(View itemView) {
            super(itemView);
            this.isCustomSelect = true;
            Spinner spinner = (Spinner) itemView.findViewById(R.id.spinner);
            this.spinner = spinner;
            if (spinner != null) {
                spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.SpinnerHolder.1
                    @Override // android.widget.AdapterView.OnItemSelectedListener
                    public void onNothingSelected(AdapterView<?> parent) {
                    }

                    @Override // android.widget.AdapterView.OnItemSelectedListener
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        if (SpinnerHolder.this.isCustomSelect) {
                            if (SpinnerHolder.this.getItemData().onSpinnerItemClick != null) {
                                SpinnerHolder.this.getItemData().onSpinnerItemClick.onClick(position);
                                SpinnerHolder.this.getItemData().value = position;
                            }
                            if (SpinnerHolder.this.adapter != null) {
                                SpinnerHolder.this.adapter.setSelection(position);
                            }
                        }
                        SpinnerHolder.this.isCustomSelect = true;
                    }
                });
            }
        }

        private static final class SpinnerAdapter extends ArrayAdapter<String> {
            private int mSelection;

            public SpinnerAdapter(Context context, int resource, List<String> objects) {
                super(context, resource, objects);
                this.mSelection = 0;
            }

            private SpannableString setGradient(String value, int mode) {
                if (TextUtils.isEmpty(value)) {
                    return new SpannableString("");
                }
                SpannableString spannableString = new SpannableString(value);
                spannableString.setSpan(new LinearGradientFontSpan(mode), 0, value.length(), 33);
                return spannableString;
            }

            @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_spinner_dropdown_item, parent, false);
                }
                TextView textView = (TextView) convertView.findViewById(android.R.id.text1);
                if (position == this.mSelection) {
                    textView.setText(setGradient(getItem(position), 2));
                    textView.setTextSize(20.0f);
                } else {
                    textView.setText(setGradient(getItem(position), 0));
                    textView.setTextSize(20.0f);
                }
                return convertView;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSelection(int position) {
                this.mSelection = position;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_spinner_item, parent, false);
                }
                TextView textView = (TextView) convertView.findViewById(android.R.id.text1);
                textView.setText(setGradient(getItem(position), 2));
                textView.setTextSize(20.0f);
                return convertView;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ViewHolder, com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            super.setItemData(showItem);
            try {
                this.isCustomSelect = false;
                if (this.spinner == null || showItem.valueArr == null) {
                    return;
                }
                SpinnerAdapter spinnerAdapter = new SpinnerAdapter(this.itemView.getContext(), android.R.layout.simple_spinner_item, showItem.valueArr);
                this.adapter = spinnerAdapter;
                spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                this.spinner.setPopupBackgroundResource(R.drawable.jly_spinner_dropdown_bg);
                this.spinner.setAdapter((android.widget.SpinnerAdapter) this.adapter);
                if (showItem.value < showItem.valueArr.size()) {
                    this.spinner.setSelection(showItem.value);
                    this.adapter.setSelection(showItem.value);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static final class NoneEvtHolder extends ViewHolder {
        NoneEvtHolder(View itemView) {
            super(itemView);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ViewHolder, com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            super.setItemData(showItem);
            try {
                if (this.tv_show_inform == null || getItemData().valueArr == null || getItemData().valueArr.size() <= 0) {
                    return;
                }
                this.tv_show_inform.setText(setGradient(getItemData().valueArr.get(getItemData().value)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static final class SeekBarHolder extends ViewHolder {
        private final SeekBar sb_show_inform;

        SeekBarHolder(View itemView) {
            super(itemView);
            SeekBar seekBar = (SeekBar) itemView.findViewById(R.id.sb_show_inform);
            this.sb_show_inform = seekBar;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.SeekBarHolder.1
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
                        if (fromUser) {
                            if (SeekBarHolder.this.tv_show_inform != null) {
                                SeekBarHolder.this.tv_show_inform.setText(SeekBarHolder.this.setGradient((SeekBarHolder.this.getItemData().Offset + progress) + SeekBarHolder.this.getItemData().unit));
                            }
                            if (SeekBarHolder.this.getItemData().onSeekBarChange != null) {
                                SeekBarHolder.this.getItemData().onSeekBarChange.change(progress);
                                SeekBarHolder.this.getItemData().value = progress;
                            }
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ViewHolder, com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            super.setItemData(showItem);
            SeekBar seekBar = this.sb_show_inform;
            if (seekBar != null) {
                seekBar.setMax(getItemData().maxValue);
                this.sb_show_inform.setProgress(getItemData().value);
            }
        }
    }

    private static final class CheckBoxHolder extends ViewHolder {
        private final CheckBox cb_show_state;

        CheckBoxHolder(View itemView) {
            super(itemView);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.CheckBoxHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (v instanceof CheckBox) {
                        CheckBox checkBox = (CheckBox) v;
                        checkBox.setChecked(!checkBox.isChecked());
                    }
                    if (CheckBoxHolder.this.getItemData().onCheckBoxClick != null) {
                        int i = CheckBoxHolder.this.getItemData().value != 0 ? 0 : 1;
                        CheckBoxHolder.this.getItemData().onCheckBoxClick.onClick(i);
                        CheckBoxHolder.this.getItemData().value = i;
                        CheckBoxHolder checkBoxHolder = CheckBoxHolder.this;
                        checkBoxHolder.setItemData(checkBoxHolder.getItemData());
                        Log.e(RecyclerViewAdapter.TAG, "==onCheckedChanged=====");
                    }
                }
            };
            CheckBox checkBox = (CheckBox) itemView.findViewById(R.id.cb_show_state);
            this.cb_show_state = checkBox;
            if (checkBox != null) {
                checkBox.setOnClickListener(onClickListener);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter.ViewHolder, com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            super.setItemData(showItem);
            if (this.tv_show_inform != null && showItem.valueArr != null && showItem.value < showItem.valueArr.size()) {
                this.tv_show_inform.setText(setGradient(showItem.valueArr.get(showItem.value)));
            }
            CheckBox checkBox = this.cb_show_state;
            if (checkBox != null) {
                checkBox.setChecked(showItem.value == 1);
            }
        }
    }

    private static class ViewHolder extends BaseAdapter.ViewHolder<DataEntity> {
        TextView tv_show_inform;
        TextView tv_show_title;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.szchoiceway.canbus.jly.adapter.BaseAdapter.ViewHolder
        public void setItemData(DataEntity showItem) {
            TextView textView = this.tv_show_title;
            if (textView != null) {
                textView.setText(setGradient(showItem.title));
            }
            int i = showItem.value + showItem.Offset;
            if (this.tv_show_inform != null) {
                if (!TextUtils.isEmpty(showItem.strValue)) {
                    this.tv_show_inform.setText(setGradient(showItem.strValue + showItem.unit));
                } else {
                    this.tv_show_inform.setText(setGradient(i + showItem.unit));
                }
            }
        }

        SpannableString setGradient(String value) {
            if (TextUtils.isEmpty(value)) {
                return new SpannableString("");
            }
            SpannableString spannableString = new SpannableString(value);
            spannableString.setSpan(new LinearGradientFontSpan(0), 0, value.length(), 33);
            return spannableString;
        }

        ViewHolder(View itemView) {
            super(itemView);
            this.tv_show_title = (TextView) itemView.findViewById(R.id.tv_show_title);
            this.tv_show_inform = (TextView) itemView.findViewById(R.id.tv_show_inform);
        }
    }
}
