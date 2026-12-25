package com.szchoiceway.eventcenter;

import android.app.AlertDialog;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ChwyWarning {
    private boolean isDialogShow = false;
    private Context mContext;
    private AlertDialog mTipsDialog;

    public ChwyWarning(Context context) {
        this.mContext = context;
    }

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mTipsDialog.dismiss();
            this.isDialogShow = false;
        }
    }

    public void showDialog(String str) {
        if (this.isDialogShow) {
            return;
        }
        if (this.mTipsDialog == null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(this.mContext.getString(R.string.lbl_boot_up_warning));
            builder.setMessage(this.mContext.getString(R.string.lbl_invalid_authorization) + str);
            AlertDialog alertDialogCreate = builder.create();
            this.mTipsDialog = alertDialogCreate;
            alertDialogCreate.getWindow().getAttributes().flags = 24;
            this.mTipsDialog.setCancelable(false);
            this.mTipsDialog.setCanceledOnTouchOutside(false);
            this.mTipsDialog.setIcon(R.drawable.radar_tanhao);
            this.mTipsDialog.getWindow().setType(2038);
        }
        this.mTipsDialog.show();
        this.isDialogShow = true;
    }
}
