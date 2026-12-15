package com.szchoiceway.eventcenter.backcarset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class BackcarSpeedItem extends ItemBase implements View.OnClickListener {
    Context mContext;
    View mItemView;
    SysProviderOpt mProvider;

    @Override // com.szchoiceway.eventcenter.backcarset.ItemBase
    public View getSetView(Context context) {
        this.mContext = context;
        this.mItemView = LayoutInflater.from(context).inflate(R.layout.enter_backcar_speed_threshold, (ViewGroup) null);
        this.mProvider = ((EventService) this.mContext).getSysProviderOpt();
        init();
        return this.mItemView;
    }

    private void init() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        int[] iArr = {R.id.chkSpeedClose, R.id.chkSpeed30, R.id.chkSpeed50, R.id.chkSpeed80};
        for (int i = 0; i < 4; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 4) {
                    if (recordInteger == i) {
                        checkBox.setChecked(true);
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.chkSpeed30 /* 1879638212 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "1");
                break;
            case R.id.chkSpeed50 /* 1879638213 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "2");
                break;
            case R.id.chkSpeed80 /* 1879638214 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "3");
                break;
            case R.id.chkSpeedClose /* 1879638215 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, "0");
                break;
        }
        refresh();
    }

    public void refresh() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_SPEED_THRESHOLD, 0);
        int[] iArr = {R.id.chkSpeedClose, R.id.chkSpeed30, R.id.chkSpeed50, R.id.chkSpeed80};
        for (int i = 0; i < 4; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null && recordInteger < 4) {
                if (recordInteger == i) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
            }
        }
    }
}
