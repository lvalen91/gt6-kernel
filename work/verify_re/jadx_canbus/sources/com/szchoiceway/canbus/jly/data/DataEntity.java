package com.szchoiceway.canbus.jly.data;

import com.szchoiceway.canbus.jly.adapter.OnButtonClick;
import com.szchoiceway.canbus.jly.adapter.OnCheckBoxClick;
import com.szchoiceway.canbus.jly.adapter.OnSeekBarChange;
import com.szchoiceway.canbus.jly.adapter.OnSpinnerItemClick;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataEntity extends DataEntityNoListener {
    public OnButtonClick onButtonClick;
    public OnCheckBoxClick onCheckBoxClick;
    public OnSeekBarChange onSeekBarChange;
    public OnSpinnerItemClick onSpinnerItemClick;

    DataEntity(int id, int Offset, String title, int value, int maxValue, List<String> valueArr, int type, String unit, int canCmd, int canSubCmd, String valueStr) {
        super(id, Offset, title, value, maxValue, valueArr, type, unit, canCmd, canSubCmd, valueStr);
    }
}
