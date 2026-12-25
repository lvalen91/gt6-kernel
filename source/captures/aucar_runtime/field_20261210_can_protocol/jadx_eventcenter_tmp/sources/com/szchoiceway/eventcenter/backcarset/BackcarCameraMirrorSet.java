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
public class BackcarCameraMirrorSet extends ItemBase implements View.OnClickListener {
    private static final String TAG = "BackcarCameraMirrorSet";
    Context mContext;
    View mItemView;
    SysProviderOpt mProvider;

    private void init() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_CAMERA_MIRRORING, 0);
        int[] iArr = {R.id.chkCameraMirrorOff, R.id.chkCameraMirrorOn};
        for (int i = 0; i < 2; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 2) {
                    if (recordInteger == i) {
                        checkBox.setChecked(true);
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            }
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset.ItemBase
    public View getSetView(Context context) {
        this.mContext = context;
        this.mItemView = LayoutInflater.from(context).inflate(R.layout.backcar_camera_mirror_item, (ViewGroup) null);
        this.mProvider = ((EventService) this.mContext).getSysProviderOpt();
        init();
        return this.mItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.chkCameraMirrorOff /* 1879638203 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_CAMERA_MIRRORING, "0");
                break;
            case R.id.chkCameraMirrorOn /* 1879638204 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_CAMERA_MIRRORING, "1");
                break;
        }
        refresh();
    }

    public void refresh() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_CAMERA_MIRRORING, 0);
        int[] iArr = {R.id.chkCameraMirrorOff, R.id.chkCameraMirrorOn};
        for (int i = 0; i < 2; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null && recordInteger < 2) {
                if (recordInteger == i) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
            }
        }
    }
}
