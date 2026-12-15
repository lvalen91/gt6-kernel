package com.szchoiceway.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BackCarTopView extends FrameLayout implements View.OnClickListener {
    public static final int EVT_REFRESH_LIGHT = 1;
    public static final int EVT_REFRESH_TIME = 0;
    private static final String TAG = "BackCarTopView";
    private View mBackCarTopView;
    protected MainHandler mHandler;
    protected SysInforModule mModel;
    private boolean mNightMode;
    private TextView mTvCurTimer;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public BackCarTopView(Context context) {
        this(context, null);
    }

    public BackCarTopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackCarTopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTvCurTimer = null;
        this.mModel = new SysInforModule();
        this.mHandler = new MainHandler(this);
        init();
    }

    public void init() {
        View view = this.mBackCarTopView;
        if (view != null && view.getParent() != null) {
            removeAllViews();
        }
        this.mBackCarTopView = View.inflate(this.mContext, R.layout.layout_backcar_top_status_bar, this);
        initView();
    }

    public void initView() {
        View view = this.mBackCarTopView;
        if (view == null) {
            return;
        }
        this.mTvCurTimer = (TextView) view.findViewById(R.id.TvCurTimer);
        int[] iArr = {R.id.btnBLLevel};
        for (int i = 0; i < 1; i++) {
            View viewFindViewById = this.mBackCarTopView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.d(TAG, "onAttachedToWindow");
        super.onAttachedToWindow();
        registerReceiver();
        this.mHandler.sendEmptyMessageDelayed(0, 0L);
        this.mHandler.sendEmptyMessageDelayed(1, 0L);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterReceiver();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction(EventUtils.ACTION_REFRESH_BACKLIGHT);
        this.mContext.registerReceiver(this.mModel, intentFilter);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mModel);
    }

    public class SysInforModule extends BroadcastReceiver {
        public SysInforModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.intent.action.DATE_CHANGED")) {
                Log.i(BackCarTopView.TAG, "onReceive Intent.ACTION_DATE_CHANGED");
                BackCarTopView.this.mHandler.sendEmptyMessageDelayed(0, 0L);
                return;
            }
            if (action.equals("android.intent.action.TIME_TICK")) {
                Log.i(BackCarTopView.TAG, "onReceive Intent.ACTION_TIME_TICK");
                BackCarTopView.this.mHandler.sendEmptyMessageDelayed(0, 0L);
            } else if (action.equals("android.intent.action.TIME_SET")) {
                Log.i(BackCarTopView.TAG, "onReceive Intent.ACTION_TIME_CHANGED");
                BackCarTopView.this.mHandler.sendEmptyMessageDelayed(0, 0L);
            } else if (action.equals(EventUtils.ACTION_REFRESH_BACKLIGHT)) {
                BackCarTopView.this.mHandler.sendEmptyMessageDelayed(1, 0L);
            }
        }
    }

    protected static class MainHandler extends Handler {
        BackCarTopView mBaseView;
        WeakReference<BackCarTopView> mWeakReference;

        public MainHandler(BackCarTopView backCarTopView) {
            WeakReference<BackCarTopView> weakReference = new WeakReference<>(backCarTopView);
            this.mWeakReference = weakReference;
            this.mBaseView = weakReference.get();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            this.mBaseView.handleMessage(message);
        }
    }

    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            updateTime();
        } else {
            if (i != 1) {
                return;
            }
            initBlackLightLevel();
        }
    }

    protected void updateTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.get(1);
        int i = calendar.get(2) + 1;
        int i2 = calendar.get(5);
        calendar.get(7);
        calendar.get(11);
        calendar.get(12);
        String string = Settings.System.getString(this.mContext.getContentResolver(), "date_format");
        if (string != null && !string.equals("yyyy/mm/dd") && string.equals("dd/mm/yyyy")) {
            String.format(Locale.CHINA, "%02d/%02d", Integer.valueOf(i2), Integer.valueOf(i));
        } else {
            String.format(Locale.CHINA, "%02d/%02d", Integer.valueOf(i), Integer.valueOf(i2));
        }
        TextView textView = this.mTvCurTimer;
        if (textView != null) {
            textView.setText(getTime());
        }
    }

    public String getTime() {
        int i;
        Calendar calendar = Calendar.getInstance();
        if (DateFormat.is24HourFormat(this.mContext)) {
            i = calendar.get(11);
        } else {
            i = calendar.get(10);
            if (i == 0) {
                i = 12;
            }
        }
        String str = String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i), Integer.valueOf(calendar.get(12)));
        if (DateFormat.is24HourFormat(this.mContext)) {
            return str;
        }
        if (calendar.get(9) == 0) {
            return str + " " + this.mContext.getString(R.string.lbl_am);
        }
        return str + " " + this.mContext.getString(R.string.lbl_pm);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btnBLLevel) {
            return;
        }
        Intent intent = new Intent(EventUtils.SIDEBAR_FUNCTION_ACTION);
        intent.putExtra(EventUtils.SIDEBAR_FUNCTION_EXTRA, EventUtils.FUNCTON_BRIGHTNESS);
        this.mContext.sendBroadcast(intent);
    }

    private void initBlackLightLevel() {
        if (this.mBackCarTopView == null) {
            return;
        }
        int i = SystemProperties.getInt("Sys.zxw.BLLevel.key", 3);
        ImageButton imageButton = (ImageButton) this.mBackCarTopView.findViewById(R.id.btnBLLevel);
        if (imageButton != null) {
            imageButton.setImageLevel(i);
        }
    }
}
