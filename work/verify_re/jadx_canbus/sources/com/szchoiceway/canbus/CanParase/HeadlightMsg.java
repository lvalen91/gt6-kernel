package com.szchoiceway.canbus.CanParase;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class HeadlightMsg implements View.OnClickListener {
    private static final int EVENT_CHECK_HLMsg_VALID = 507;
    private static final int EVENT_HIDE_MSG = 6280;
    private static final String TAG = "HeadlightMsg";
    private static CanApp mApp;
    private static byte[] mNotiyData = new byte[4];
    private static byte[] mNotiyDataold = new byte[4];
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
    private byte mModeData = 0;
    private byte mModeDataOld = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.HeadlightMsg.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != HeadlightMsg.EVENT_HIDE_MSG) {
                return;
            }
            HeadlightMsg.this.hideHLMsgWnd();
        }
    };

    private void RefreshMsgCtrl() {
    }

    public HeadlightMsg(Context context) {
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
        this.mHLMsgView = View.inflate(this.mContext, R.layout.headlight_msg, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 51;
        this.wmHLMsgParams.x = 104;
        this.wmHLMsgParams.width = 543;
        this.wmHLMsgParams.y = EventUtils.CARTYPE_LEXUS_GX;
        this.wmHLMsgParams.height = EventUtils.CARTYPE_VINFAST;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void hideHLMsgWnd() {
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

    public void setXPNotiyData(int data) {
        View view = this.mHLMsgView;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.TvNotyMsg);
            boolean z = false;
            if (textView != null) {
                switch (data) {
                    case 1:
                        textView.setText(this.mContext.getString(R.string.lbl_menu1));
                        break;
                    case 2:
                        textView.setText(this.mContext.getString(R.string.lbl_menu2));
                        break;
                    case 3:
                        textView.setText(this.mContext.getString(R.string.lbl_menu3));
                        break;
                    case 4:
                        textView.setText(this.mContext.getString(R.string.lbl_menu4));
                        break;
                    case 5:
                        textView.setText(this.mContext.getString(R.string.lbl_menu5));
                        break;
                    case 6:
                        textView.setText(this.mContext.getString(R.string.lbl_menu6));
                        break;
                    case 7:
                        textView.setText(this.mContext.getString(R.string.lbl_menu7));
                        break;
                    case 8:
                        textView.setText(this.mContext.getString(R.string.lbl_menu8));
                        break;
                }
                z = true;
            } else {
                z = true;
            }
            Log.i(TAG, "setXPNotiyData: " + data + " | " + z);
            if (z) {
                showHLMsgWnd();
            }
        }
    }

    public void setNotiyInfiQ50Data(byte[] data) {
        CanApp canApp;
        Log.i(TAG, "setNotiyInfiQ50Data: " + EventUtils.bytesToHexString(data));
        if (data == null || data.length < 7 || this.mModeDataOld == data[7]) {
            return;
        }
        this.mModeDataOld = data[7];
        if (this.mContext != null && (canApp = mApp) != null && canApp.getEvtService() != null) {
            try {
                if (mApp.getEvtService().IsBackCarConneted()) {
                    hideHLMsgWnd();
                    return;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        View view = this.mHLMsgView;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.TvNotyMsg);
            View viewFindViewById = this.mHLMsgView.findViewById(R.id.BtnYes);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = this.mHLMsgView.findViewById(R.id.BtnNo);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (textView != null) {
                int i = data[7] & 3;
                boolean z = true;
                if (i == 0) {
                    textView.setText(this.mContext.getString(R.string.lbl_normal_modecar));
                } else if (i == 1) {
                    textView.setText(this.mContext.getString(R.string.lbl_sport));
                } else if (i != 2) {
                    z = false;
                } else {
                    textView.setText(this.mContext.getString(R.string.lbl_snowfield));
                }
                if (z) {
                    if (this.mIsHLMsgShow) {
                        return;
                    }
                    showHLMsgWnd();
                    this.mhandler.removeMessages(EVENT_HIDE_MSG);
                    this.mhandler.sendEmptyMessageDelayed(EVENT_HIDE_MSG, 2000L);
                    return;
                }
                hideHLMsgWnd();
            }
        }
    }

    public void setNotiyData(byte[] data) {
        TextView textView;
        Log.i(TAG, "setNotiyData: " + EventUtils.bytesToHexString(data));
        boolean z = false;
        ArrayCopyUtil.arraycopy(data, 0, mNotiyDataold, 0, 4);
        if (Arrays.equals(mNotiyData, mNotiyDataold)) {
            return;
        }
        ArrayCopyUtil.arraycopy(mNotiyDataold, 0, mNotiyData, 0, 4);
        boolean z2 = true;
        int length = data.length - 1;
        byte[] bArr = new byte[length];
        ArrayCopyUtil.arraycopy(data, 0, bArr, 0, data.length - 1);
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
        View view = this.mHLMsgView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.TvNotyMsg)) == null) {
            return;
        }
        if ((bArr[2] & 128) > 0) {
            textView.setText(this.mContext.getString(R.string.lbl_record_tpms));
            z = true;
        }
        if ((bArr[2] & 64) > 0) {
            textView.setText(this.mContext.getString(R.string.lbl_switch_p));
            z = true;
        }
        if ((bArr[2] & 32) > 0) {
            textView.setText(this.mContext.getString(R.string.lbl_hold_breake));
            z = true;
        }
        if (length > 3) {
            if ((bArr[3] & 1) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_parking_lift_off));
                z = true;
            }
            if ((2 & bArr[3]) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_parking_lift_on));
                z = true;
            }
            if ((bArr[3] & 4) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_engine_start_function_on));
                z = true;
            }
            if ((bArr[3] & 8) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_engine_start_function_off));
                z = true;
            }
            if ((bArr[3] & 16) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_insufficient_fuel));
                z = true;
            }
            if ((bArr[3] & 32) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_the_front_seat_belt_is_not_tied));
                z = true;
            }
            if ((bArr[3] & 64) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_the_key_has_been_pull_out));
                z = true;
            }
            if ((bArr[3] & 128) > 0) {
                textView.setText(this.mContext.getString(R.string.lbl_did_not_check_out_the_key));
                z = true;
            }
        }
        if (length <= 4 || (bArr[4] & 1) <= 0) {
            z2 = z;
        } else {
            textView.setText(this.mContext.getString(R.string.lbl_not_have_key));
        }
        if (z2) {
            if (this.mIsHLMsgShow) {
                return;
            }
            showHLMsgWnd();
            return;
        }
        hideHLMsgWnd();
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
