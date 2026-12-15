package com.szchoiceway.eventcenter.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class LoadConfigDialog {
    private static final int MAX_COUNT = 10;
    private Callback mCallBack;
    private Context mContext;
    private EventApp mEvtApp;
    private String mPath;
    private TextView mTextView;
    private AlertDialog mTipsDialog;
    private boolean isDialogShow = false;
    private int mCount = 10;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.Dialog.LoadConfigDialog.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1000) {
                return;
            }
            LoadConfigDialog.access$110(LoadConfigDialog.this);
            if (LoadConfigDialog.this.mCount == 0) {
                if (LoadConfigDialog.this.mCallBack != null) {
                    LoadConfigDialog.this.mCallBack.onOkClicked();
                    LoadConfigDialog.this.hideDialog();
                }
            } else {
                sendEmptyMessageDelayed(1000, 1000L);
            }
            LoadConfigDialog.this.mTextView.setText(LoadConfigDialog.this.mCount + "s");
        }
    };

    public interface Callback {
        void onOkClicked();
    }

    static /* synthetic */ int access$110(LoadConfigDialog loadConfigDialog) {
        int i = loadConfigDialog.mCount;
        loadConfigDialog.mCount = i - 1;
        return i;
    }

    public LoadConfigDialog(Context context) {
        this.mContext = context;
        this.mEvtApp = (EventApp) context.getApplicationContext();
    }

    public void showDialog() {
        if (this.isDialogShow) {
            return;
        }
        if (this.mTipsDialog == null) {
            MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(R.string.lbl_import_configuration_tips);
            this.mTipsDialog = builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadConfigDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    LoadConfigDialog.this.hideDialog();
                }
            }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadConfigDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (LoadConfigDialog.this.mCallBack != null) {
                        LoadConfigDialog.this.mCallBack.onOkClicked();
                    }
                    LoadConfigDialog.this.hideDialog();
                }
            }).create();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            TextView textView = new TextView(this.mContext);
            this.mTextView = textView;
            textView.setTextSize(40.0f);
            this.mTextView.setLayoutParams(layoutParams);
            this.mTipsDialog.setView(this.mTextView);
            this.mTextView.setGravity(17);
            this.mTextView.setText(this.mCount + "s");
            this.mTipsDialog.setCancelable(false);
            this.mTipsDialog.setCanceledOnTouchOutside(false);
            this.mTipsDialog.setIcon(R.drawable.radar_tanhao);
            this.mTipsDialog.getWindow().setType(2038);
        }
        this.mTipsDialog.show();
        this.isDialogShow = true;
        this.mHandler.sendEmptyMessageDelayed(1000, 1000L);
    }

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mHandler.removeMessages(1000);
            this.mCount = 10;
            this.mTipsDialog.dismiss();
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public String getPath() {
        return this.mPath;
    }
}
