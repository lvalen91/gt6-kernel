package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class HdmiOutBar {
    private static String TAG = "HdmiOutBar";
    public static Handler handler;
    private int iHeight;
    private int iMoveStart;
    private int iUINumber;
    private int iWidth;
    private EventApp mApp;
    private Context mContext;
    private OnClickListener mListener;
    protected EventService mService;
    private View mView;
    private WindowManager mWindowManager;
    private ImageView mbtn_hdmiout_window;
    private WindowManager.LayoutParams wmParams;
    private boolean isShow = false;
    private int iMoveEnd = 0;
    private int iMoveTop = 0;
    private int iMoveBottom = 0;

    public interface OnClickListener {
        void onClick(View view);
    }

    public HdmiOutBar(Context context) {
        View view;
        this.mApp = null;
        this.iUINumber = 0;
        this.iWidth = 1080;
        this.iHeight = EventUtils.CARTYPE_TUCSON_HI;
        this.iMoveStart = 0;
        this.mContext = context;
        this.mApp = (EventApp) context.getApplicationContext();
        if (context instanceof EventService) {
            this.mService = (EventService) context;
        }
        this.iUINumber = this.mService.getSysProviderOpt().getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, this.iUINumber);
        MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
        if (this.isShow) {
            return;
        }
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.wmParams = layoutParams;
        layoutParams.type = 2038;
        this.wmParams.flags = 8;
        this.wmParams.gravity = 8388627;
        this.wmParams.format = 1;
        this.iWidth = context.getResources().getDisplayMetrics().widthPixels;
        this.iHeight = context.getResources().getDisplayMetrics().heightPixels;
        Log.i(TAG, "init: iWidth = " + this.iWidth + ", iHeight = " + this.iHeight);
        this.wmParams.x = -context.getResources().getDisplayMetrics().widthPixels;
        EventApp eventApp = this.mApp;
        if (eventApp != null && eventApp.isHorizontal() && this.iUINumber == 108) {
            this.iMoveStart = 162;
            this.wmParams.x = 162;
        }
        this.wmParams.y = 0;
        this.wmParams.width = -2;
        this.wmParams.height = -2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_hdmi_out_bar_window, (ViewGroup) null);
        this.mView = viewInflate;
        this.mbtn_hdmiout_window = (ImageView) viewInflate.findViewById(R.id.btn_hdmiout_window);
        this.mView.setVisibility(8);
        WindowManager windowManager = this.mWindowManager;
        if (windowManager != null && (view = this.mView) != null) {
            windowManager.addView(view, this.wmParams);
        }
        this.mView.setOnTouchListener(new View.OnTouchListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.HdmiOutBar.1
            float downX = 0.0f;
            float downY = 0.0f;
            int oddOffsetX = 0;
            int oddOffsetY = 0;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.downX = motionEvent.getX();
                    this.downY = motionEvent.getY();
                    this.oddOffsetX = HdmiOutBar.this.wmParams.x;
                    this.oddOffsetY = HdmiOutBar.this.wmParams.y;
                } else if (action == 1) {
                    int i = HdmiOutBar.this.wmParams.x;
                    int i2 = HdmiOutBar.this.wmParams.y;
                    if (Math.abs(i - this.oddOffsetX) <= 20 && Math.abs(i2 - this.oddOffsetY) <= 20 && HdmiOutBar.this.mListener != null) {
                        HdmiOutBar.this.mListener.onClick(HdmiOutBar.this.mView);
                    }
                } else if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    WindowManager.LayoutParams layoutParams2 = HdmiOutBar.this.wmParams;
                    layoutParams2.x = (int) (layoutParams2.x + ((x - this.downX) / 3.0f));
                    WindowManager.LayoutParams layoutParams3 = HdmiOutBar.this.wmParams;
                    layoutParams3.y = (int) (layoutParams3.y + ((y - this.downY) / 3.0f));
                    if (HdmiOutBar.this.wmParams.x < HdmiOutBar.this.iMoveStart) {
                        HdmiOutBar.this.wmParams.x = HdmiOutBar.this.iMoveStart;
                    }
                    if (HdmiOutBar.this.mApp.isHorizontal() && HdmiOutBar.this.iUINumber == 108 && HdmiOutBar.this.wmParams.x > HdmiOutBar.this.iWidth - (HdmiOutBar.this.iMoveStart + 100)) {
                        HdmiOutBar.this.wmParams.x = HdmiOutBar.this.iWidth - (HdmiOutBar.this.iMoveStart + 100);
                    }
                    if (HdmiOutBar.this.iMoveBottom > 0 && HdmiOutBar.this.wmParams.y > (HdmiOutBar.this.iHeight / 2) - (HdmiOutBar.this.iMoveBottom + 100)) {
                        HdmiOutBar.this.wmParams.y = (HdmiOutBar.this.iHeight / 2) - (HdmiOutBar.this.iMoveBottom + 100);
                    }
                    if (HdmiOutBar.this.mView != null) {
                        HdmiOutBar.this.mWindowManager.updateViewLayout(HdmiOutBar.this.mView, HdmiOutBar.this.wmParams);
                    }
                }
                return true;
            }
        });
    }

    public synchronized void showFloatView() {
        if (handler == null) {
            handler = new Handler();
        }
        Log.d(TAG, "showFloatView: isShow = " + this.isShow);
        if (!this.isShow && this.mView != null) {
            handler.post(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.HdmiOutBar.2
                @Override // java.lang.Runnable
                public void run() {
                    HdmiOutBar.this.mView.setVisibility(0);
                }
            });
            this.isShow = true;
        }
    }

    public synchronized void hideFloatView() {
        Log.i(TAG, "hideFloatView: isShow = " + this.isShow);
        if (this.mWindowManager != null && this.isShow && this.mView != null) {
            handler.post(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.HdmiOutBar.3
                @Override // java.lang.Runnable
                public void run() {
                    HdmiOutBar.this.mView.setVisibility(8);
                }
            });
            this.isShow = false;
        }
    }

    public synchronized void updateFloatView(boolean z) {
        Log.d(TAG, "updateFloatView: bShowTool = " + z);
        View view = this.mView;
        if (view != null && this.mWindowManager != null) {
            if (view != null) {
                if (z) {
                    this.iMoveStart = 162;
                    int i = this.wmParams.x;
                    int i2 = this.iMoveStart;
                    if (i < i2) {
                        this.wmParams.x = i2;
                    }
                    int i3 = this.wmParams.x;
                    int i4 = this.iWidth;
                    int i5 = this.iMoveStart;
                    if (i3 > i4 - (i5 + 100)) {
                        this.wmParams.x = i4 - (i5 + 100);
                    }
                } else {
                    this.iMoveStart = 0;
                }
                this.mWindowManager.updateViewLayout(this.mView, this.wmParams);
            }
        }
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.mListener = onClickListener;
    }

    public synchronized void setBtnImageView(final boolean z) {
        if (this.mView != null) {
            handler.post(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.HdmiOutBar.4
                @Override // java.lang.Runnable
                public void run() {
                    if (HdmiOutBar.this.mbtn_hdmiout_window != null) {
                        if (z) {
                            HdmiOutBar.this.mbtn_hdmiout_window.setImageResource(R.drawable.hdmi_out_lan);
                        } else {
                            HdmiOutBar.this.mbtn_hdmiout_window.setImageResource(R.drawable.hdmi_out_bai);
                        }
                    }
                }
            });
        }
    }
}
