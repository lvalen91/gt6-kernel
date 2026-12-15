package com.szchoiceway.radarview;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.RadarViewDownNew;
import com.szchoiceway.view.RadarViewUpNew;

/* JADX INFO: loaded from: classes.dex */
public class RadarPopWindow implements View.OnClickListener {
    private static final int MSG_HIDE = 9528;
    private static final int MSG_REFRESH_INFOR = 9527;
    private static final String TAG = "RadarPopWindow";
    private CanApp mApp;
    private Context mContext;
    private RadarViewUpNew mFrontRadar;
    private RadarViewDownNew mRearRadar;
    private boolean mShowRadarPopWindow;
    private View mFloatView = null;
    private WindowManager.LayoutParams wmParams = new WindowManager.LayoutParams();
    private WindowManager wm = null;
    private boolean mIsAddView = false;
    private boolean mFloatWndIsShow = false;
    private int mStatusBarHeight = 60;
    private CarRadarModule mModule = new CarRadarModule();
    private Handler mhander = new Handler() { // from class: com.szchoiceway.radarview.RadarPopWindow.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != RadarPopWindow.MSG_REFRESH_INFOR) {
                if (i != RadarPopWindow.MSG_HIDE) {
                    return;
                }
                RadarPopWindow.this.hideTipWnd();
                return;
            }
            byte[] bArr = (byte[]) msg.obj;
            if (bArr == null || bArr.length < 9) {
                RadarPopWindow.this.hideTipWnd();
                return;
            }
            boolean zNeedRefreshUI = RadarPopWindow.this.needRefreshUI(bArr);
            Log.i(RadarPopWindow.TAG, "handleMessage needRefresh: " + zNeedRefreshUI);
            if (zNeedRefreshUI) {
                int i2 = bArr[1] & 255;
                int i3 = bArr[2] & 255;
                int i4 = bArr[3] & 255;
                int i5 = bArr[4] & 255;
                int i6 = bArr[5] & 255;
                int i7 = bArr[6] & 255;
                int i8 = bArr[7] & 255;
                int i9 = bArr[8] & 255;
                if (RadarPopWindow.this.mFrontRadar != null) {
                    RadarPopWindow.this.mFrontRadar.setRadar(i2, i3, i4, i5);
                }
                if (RadarPopWindow.this.mRearRadar != null) {
                    RadarPopWindow.this.mRearRadar.setRadar(i6, i7, i8, i9);
                }
                if (i2 != 160 || i3 != 160 || i4 != 160 || i5 != 160 || i6 != 160 || i7 != 160 || i8 != 160 || i9 != 160) {
                    RadarPopWindow.this.showTipWnd();
                } else {
                    RadarPopWindow.this.hideTipWnd();
                }
            }
        }
    };
    private byte[] mLastdata = new byte[0];
    private boolean bRegister = false;

    public RadarPopWindow(Context context) {
        this.mShowRadarPopWindow = false;
        this.mContext = context;
        CanApp canApp = (CanApp) context.getApplicationContext();
        this.mApp = canApp;
        this.mShowRadarPopWindow = canApp.getProvider().getRecordBoolean(SysProviderOpt.SYS_SET_SHOW_RADAR_STATE, false);
        String str = TAG;
        Log.i(str, "RadarPopWindow mShowRadarPopWindow: " + this.mShowRadarPopWindow);
        if (this.mShowRadarPopWindow) {
            createFloatTipWnd();
            registerReceiver();
        }
        Log.i(str, "*****RadarPopWindow()*****");
    }

    public void onDestroy() {
        unregisterReceiver();
        Log.i(TAG, "onDestroy");
    }

    private void createFloatTipWnd() {
        MultipleUtils.setCustomDensity(null, this.mApp);
        this.mStatusBarHeight = this.mApp.getStatusBarHeight();
        View viewInflate = View.inflate(this.mContext, R.layout.pop_radar_infor_jiaoche, null);
        this.mFloatView = viewInflate;
        if (viewInflate != null) {
            this.mFrontRadar = (RadarViewUpNew) viewInflate.findViewById(R.id.frontRadar);
            this.mRearRadar = (RadarViewDownNew) this.mFloatView.findViewById(R.id.rearRadar);
            View viewFindViewById = this.mFloatView.findViewById(R.id.layoutTipInfo);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
            View viewFindViewById2 = this.mFloatView.findViewById(R.id.vwCar);
            if (this.mApp.getLogoType() == 162 || this.mApp.getLogoType() == 161 || this.mApp.getLogoType() == 250 || this.mApp.getLogoType() == 220 || this.mApp.getLogoType() == 349 || this.mApp.getLogoType() == 353 || this.mApp.getLogoType() == 210 || this.mApp.getLogoType() == 211 || this.mApp.getLogoType() == 212 || this.mApp.getLogoType() == 213 || this.mApp.getLogoType() == 137 || this.mApp.getLogoType() == 138 || this.mApp.getLogoType() == 136 || this.mApp.getLogoType() == 277) {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setBackgroundResource(R.drawable.siyi_pika);
                }
            } else if (this.mApp.getLogoType() == 282) {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setBackgroundResource(R.drawable.siyi_mumaren);
                }
            } else if ((this.mApp.getLogoType() == 45 || this.mApp.getLogoType() == 46) && viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.siyi_paoche);
            }
            if (this.wm == null) {
                this.wm = (WindowManager) this.mContext.getSystemService("window");
            }
            this.wmParams.type = 2038;
            this.wmParams.format = 1;
            this.wmParams.flags = EventUtils.CARTYPE_LC70_LC76;
            this.wmParams.gravity = 53;
            this.wmParams.y = this.mStatusBarHeight + 10;
            Context context = this.mContext;
            if (context != null) {
                this.wmParams.width = context.getResources().getDimensionPixelSize(R.dimen.float_car_info_width);
                this.wmParams.height = this.mContext.getResources().getDimensionPixelSize(R.dimen.float_car_info_height);
            }
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        MultipleUtils.setCustomDensity(null, this.mApp);
        reLayout(this.mFloatView, R.id.layoutTipInfo, newConfig);
    }

    private void reLayout(View view, int id, Configuration config) {
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(id);
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                viewGroup.getChildAt(i).dispatchConfigurationChanged(config);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTipWnd() {
        WindowManager windowManager;
        if (this.mIsAddView) {
            return;
        }
        if (!this.mFloatWndIsShow) {
            View view = this.mFloatView;
            if (view == null || (windowManager = this.wm) == null) {
                return;
            }
            windowManager.addView(view, this.wmParams);
            this.mFloatWndIsShow = true;
            return;
        }
        updateTipWnd();
    }

    private void updateTipWnd() {
        View view;
        WindowManager windowManager;
        if (!this.mFloatWndIsShow || (view = this.mFloatView) == null || (windowManager = this.wm) == null) {
            return;
        }
        windowManager.updateViewLayout(view, this.wmParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideTipWnd() {
        if (this.mFloatWndIsShow) {
            View view = this.mFloatView;
            if (view != null && this.wm != null && view.getParent() != null) {
                this.wm.removeView(this.mFloatView);
            }
            this.mFloatWndIsShow = false;
        }
    }

    public boolean needRefreshUI(byte[] data) {
        boolean z = false;
        if (data == null) {
            return false;
        }
        int length = data.length;
        byte[] bArr = new byte[length];
        ArrayCopyUtil.arraycopy(data, 0, bArr, 0, length);
        if (this.mLastdata.length != length) {
            z = true;
            break;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != this.mLastdata[i]) {
                z = true;
                break;
            }
        }
        this.mLastdata = bArr;
        return z;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() != R.id.layoutTipInfo) {
            return;
        }
        hidePop();
    }

    public void setRadarDate(byte[] data) {
        Handler handler = this.mhander;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = MSG_REFRESH_INFOR;
            messageObtainMessage.obj = data;
            this.mhander.sendMessage(messageObtainMessage);
        }
    }

    public void hidePop() {
        Handler handler = this.mhander;
        if (handler != null) {
            handler.sendEmptyMessage(MSG_HIDE);
        }
    }

    void registerReceiver() {
        if (this.bRegister) {
            return;
        }
        this.bRegister = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_CAR_CAN_RADAR_INFO);
        this.mContext.registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        if (this.bRegister) {
            this.bRegister = false;
            this.mContext.unregisterReceiver(this.mModule);
        }
    }

    private class CarRadarModule extends BroadcastReceiver {
        private CarRadarModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_CAR_CAN_RADAR_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA");
                Log.i(RadarPopWindow.TAG, "radar : " + EventUtils.bytesToHexString(byteArrayExtra));
                RadarPopWindow.this.setRadarDate(byteArrayExtra);
            }
        }
    }
}
