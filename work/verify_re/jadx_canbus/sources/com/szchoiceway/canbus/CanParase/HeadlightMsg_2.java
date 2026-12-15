package com.szchoiceway.canbus.CanParase;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class HeadlightMsg_2 implements View.OnClickListener {
    private static final int EVENT_CHECK_HLMsg_VALID = 507;
    private static final String TAG = "HeadlightMsg_2";
    private static CanApp mApp;
    private Context mContext;
    private boolean mInBackcarMode = false;
    private WindowManager wm = null;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private WindowManager.LayoutParams wmHLMsgParams = new WindowManager.LayoutParams();
    private View mHLMsgView = null;
    private boolean mIsHLMsgShow = false;
    private boolean mbFirstPowerOn = true;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.HeadlightMsg_2.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    };

    private void RefreshMsgCtrl() {
    }

    public HeadlightMsg_2(Context context) {
        this.mContext = null;
        this.mContext = context;
        mApp = (CanApp) context.getApplicationContext();
        initHLMsgWnd();
        this.mhandler.sendEmptyMessageDelayed(EVENT_CHECK_HLMsg_VALID, 1000L);
    }

    public void startBackcar() {
        if (this.mInBackcarMode) {
            return;
        }
        Log.i(TAG, "startBackcar");
    }

    public boolean isBackcarMode() {
        return this.mInBackcarMode;
    }

    public void endBackcar() {
        if (this.mInBackcarMode) {
            this.mInBackcarMode = false;
            Log.i(TAG, "endBackcar");
        }
    }

    private void initHLMsgWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mHLMsgView = View.inflate(this.mContext, R.layout.headlight_msg_2, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 51;
        this.wmHLMsgParams.x = 14;
        this.wmHLMsgParams.width = 740;
        this.wmHLMsgParams.y = EventUtils.CARTYPE_GOLF7_HI;
        this.wmHLMsgParams.height = 364;
        InitHLMsgView();
    }

    private void InitHLMsgView() {
        int[] iArr = {R.id.BtnNo, R.id.BtnYes};
        if (this.mHLMsgView != null) {
            for (int i = 0; i < 2; i++) {
                View viewFindViewById = this.mHLMsgView.findViewById(iArr[i]);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this);
                }
            }
        }
    }

    private void showHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.addView(view, this.wmHLMsgParams);
        this.mIsHLMsgShow = true;
    }

    private void hideHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (!this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.removeView(view);
        this.mIsHLMsgShow = false;
    }

    public boolean isHLMsgShowMode() {
        return this.mIsHLMsgShow;
    }

    private boolean checkHLMsgDataIsValid(byte[] data) {
        if (this.mInBackcarMode) {
            return true;
        }
        if ((data[0] & 1) == 0) {
            return false;
        }
        for (int i = 1; i < data.length; i++) {
            if ((data[i] & 255) < 80) {
                return true;
            }
        }
        return false;
    }

    public void setNotiyData(byte[] data) {
        Log.i(TAG, "setNotiyData: " + EventUtils.bytesToHexString(data));
        CanApp canApp = mApp;
        if (canApp != null && canApp.getEvtService() != null) {
            try {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    hideHLMsgWnd();
                    return;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        boolean z = false;
        View view = this.mHLMsgView;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.TvParking);
            TextView textView2 = (TextView) this.mHLMsgView.findViewById(R.id.TvParking);
            ImageView imageView = (ImageView) this.mHLMsgView.findViewById(R.id.ImIcon);
            if (textView == null || textView2 == null || imageView == null) {
                return;
            }
            boolean z2 = true;
            if ((data[2] & 83) > 0 && data[4] == -107) {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_back));
                imageView.setImageResource(R.drawable.lk_jiantouxia);
                z = true;
            }
            if ((data[2] & 84) > 0 && data[4] == -106) {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                imageView.setImageResource(R.drawable.lk_jiantoushang);
                z = true;
            }
            if ((data[2] & 85) > 0 && data[4] == -105) {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                imageView.setImageResource(R.drawable.lk_jiantoushang);
                z = true;
            }
            if ((data[2] & 90) > 0 && data[4] == -100) {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces) + this.mContext.getString(R.string.lbl_forward));
                imageView.setImageResource(R.drawable.lk_jiantoushang);
                z = true;
            }
            if ((data[2] & 91) > 0 && data[4] == -99) {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces) + this.mContext.getString(R.string.lbl_forward));
                imageView.setImageResource(R.drawable.lk_jiantoushang);
                z = true;
            }
            if ((data[2] & 92) <= 0 || data[4] != -98) {
                z2 = z;
            } else {
                textView.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                textView2.setText(this.mContext.getString(R.string.lbl_stop_immediately));
                imageView.setImageResource(R.drawable.lk_stop);
            }
            if (!z2 || this.mIsHLMsgShow) {
                return;
            }
            showHLMsgWnd();
        }
    }

    public void setHLMsgData(byte[] data) {
        if (this.mHLMsgView == null || data == null || data.length < 2) {
            return;
        }
        Log.d(TAG, "setHLMsgData = " + EventUtils.bytesToHexString(data));
        CanApp canApp = mApp;
        if (canApp != null && canApp.getEvtService() != null) {
            try {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    hideHLMsgWnd();
                    return;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if ((data[1] & 8) <= 0 && this.mbFirstPowerOn) {
            this.mbFirstPowerOn = false;
            if (this.mIsHLMsgShow) {
                return;
            }
            showHLMsgWnd();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.BtnNo) {
            hideHLMsgWnd();
        } else {
            if (id != R.id.BtnYes) {
                return;
            }
            hideHLMsgWnd();
        }
    }
}
