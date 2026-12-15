package com.szchoiceway.eventcenter.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.PointerIconCompat;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class LoadTipsDialog {
    private static final int MAX_COUNT = 5;
    private Callback mCallBack;
    private Context mContext;
    private EventApp mEvtApp;
    private TextView mTextView;
    private AlertDialog mTips2Dialog;
    private AlertDialog mTipsDialog;
    private boolean isDialogShow = false;
    private int mCount = 5;
    private boolean isDialog2Show = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.Dialog.LoadTipsDialog.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1000) {
                if (i != 1001) {
                    return;
                }
                LoadTipsDialog.this.hideTipsDialog();
                return;
            }
            LoadTipsDialog.access$010(LoadTipsDialog.this);
            if (LoadTipsDialog.this.mCount == 0) {
                if (LoadTipsDialog.this.mCallBack != null) {
                    LoadTipsDialog.this.mCallBack.onOkClicked();
                    LoadTipsDialog.this.hideDialog();
                }
            } else {
                sendEmptyMessageDelayed(1000, 1000L);
            }
            LoadTipsDialog.this.mTextView.setText(LoadTipsDialog.this.mCount + "s");
        }
    };

    public interface Callback {
        void onOkClicked();
    }

    static /* synthetic */ int access$010(LoadTipsDialog loadTipsDialog) {
        int i = loadTipsDialog.mCount;
        loadTipsDialog.mCount = i - 1;
        return i;
    }

    public LoadTipsDialog(Context context) {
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
            builder.setTitle(R.string.lbl_system_init_not_power_off);
            this.mTipsDialog = builder.create();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            TextView textView = new TextView(this.mContext);
            this.mTextView = textView;
            textView.setTextSize(24.0f);
            this.mTextView.setLayoutParams(layoutParams);
            this.mTextView.setGravity(17);
            this.mTextView.setText(this.mCount + "s");
            this.mTipsDialog.setView(this.mTextView);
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
            this.mCount = 5;
            this.mHandler.removeMessages(1000);
            this.mHandler.removeCallbacks(null);
            this.mTipsDialog.dismiss();
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }

    public void showTipsDialog() {
        if (this.isDialog2Show) {
            return;
        }
        if (this.mTips2Dialog == null) {
            MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(R.string.lbl_tip);
            this.mTips2Dialog = builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadTipsDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    LoadTipsDialog.this.hideTipsDialog();
                }
            }).create();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            TextView textView = new TextView(this.mContext);
            this.mTextView = textView;
            textView.setTextSize(20.0f);
            this.mTextView.setLayoutParams(layoutParams);
            this.mTextView.setGravity(17);
            this.mTextView.setText(R.string.lbl_car_connect_to_device);
            this.mTips2Dialog.setView(this.mTextView);
            this.mTips2Dialog.setCancelable(false);
            this.mTips2Dialog.setCanceledOnTouchOutside(false);
            this.mTips2Dialog.setIcon(R.drawable.radar_tanhao);
            this.mTips2Dialog.getWindow().setType(2038);
        }
        this.mTips2Dialog.show();
        this.isDialog2Show = true;
        this.mHandler.sendEmptyMessageDelayed(PointerIconCompat.TYPE_CONTEXT_MENU, 10000L);
    }

    public void hideTipsDialog() {
        if (this.isDialog2Show) {
            this.mHandler.removeMessages(PointerIconCompat.TYPE_CONTEXT_MENU);
            this.mTips2Dialog.dismiss();
            this.isDialog2Show = false;
        }
    }
}
