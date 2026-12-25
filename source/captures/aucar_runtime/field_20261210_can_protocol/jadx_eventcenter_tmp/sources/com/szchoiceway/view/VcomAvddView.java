package com.szchoiceway.view;

import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class VcomAvddView extends Fragment implements View.OnClickListener {
    private static final String TAG = "VcomAvddView";
    private static VcomAvddView instance;
    private EventService mContext;
    private SysProviderOpt mProvider;
    private WindowManager wm = null;
    private WindowManager.LayoutParams wmVcomAvddParams = new WindowManager.LayoutParams();
    private View mVcomAvddView = null;
    private boolean mIsVcomAvddMode = false;
    private int mWidth = 0;
    private int mHeight = 0;
    private TextView mVcomtext = null;
    private TextView mAvddtext = null;
    private int iVcom = 70;
    private int iAvdd = 70;

    public VcomAvddView(EventService eventService) {
        this.mContext = null;
        this.mContext = eventService;
        this.mProvider = eventService.getSysProviderOpt();
        initVcomAvddWnd();
    }

    public static VcomAvddView getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (VcomAvddView.class) {
                if (instance == null) {
                    instance = new VcomAvddView(eventService);
                }
            }
        }
        return instance;
    }

    private void initView() {
        if (this.mVcomAvddView == null) {
            return;
        }
        int[] iArr = {R.id.btnVcomSub, R.id.btnVcomAdd, R.id.btnAvddSub, R.id.btnAvddAdd, R.id.btnHideVolWnd, R.id.btnDefault};
        for (int i = 0; i < 6; i++) {
            View viewFindViewById = this.mVcomAvddView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mVcomtext = (TextView) this.mVcomAvddView.findViewById(R.id.tvVcom);
        this.mAvddtext = (TextView) this.mVcomAvddView.findViewById(R.id.tvAvdd);
        this.iVcom = this.mProvider.getRecordInteger(SysProviderOpt.SET_MCU_VCOM_KEY, 82);
        this.iAvdd = this.mProvider.getRecordInteger(SysProviderOpt.SET_MCU_AVDD_KEY, 62);
        onRefreshView();
    }

    private void onRefreshView() {
        String str = String.format(Locale.CHINA, "%.2f v", Double.valueOf(9.4d - (((double) (this.iVcom - 30)) * 0.1d)));
        String str2 = String.format(Locale.CHINA, "%.2f v", Double.valueOf(13.7d - (((double) this.iAvdd) * 0.06d)));
        TextView textView = this.mVcomtext;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.mAvddtext;
        if (textView2 != null) {
            textView2.setText(str2);
        }
    }

    private void setAvddData(boolean z) {
        if (z) {
            int i = this.iAvdd + 1;
            this.iAvdd = i;
            if (i > 87) {
                this.iAvdd = 87;
            }
        } else {
            int i2 = this.iAvdd - 1;
            this.iAvdd = i2;
            if (i2 < 3) {
                this.iAvdd = 3;
            }
        }
        this.mProvider.updateRecord(SysProviderOpt.SET_MCU_AVDD_KEY, this.iAvdd + "");
        onRefreshView();
        this.mContext.sendVcomAndAvddToMCU();
    }

    private void setVcomData(boolean z) {
        if (z) {
            int i = this.iVcom + 1;
            this.iVcom = i;
            if (i > 99) {
                this.iVcom = 99;
            }
        } else {
            int i2 = this.iVcom - 1;
            this.iVcom = i2;
            if (i2 < 59) {
                this.iVcom = 59;
            }
        }
        this.mProvider.updateRecord(SysProviderOpt.SET_MCU_VCOM_KEY, this.iVcom + "");
        onRefreshView();
        this.mContext.sendVcomAndAvddToMCU();
    }

    public void hideVcomAvddWnd() {
        View view;
        if (!this.mIsVcomAvddMode || this.wm == null || (view = this.mVcomAvddView) == null) {
            return;
        }
        if (view.getParent() != null) {
            this.wm.removeView(this.mVcomAvddView);
        }
        this.mIsVcomAvddMode = false;
    }

    public void initVcomAndAvdd() {
        int sysSettingInt = this.mContext.getSysSettingInt(SysProviderOpt.SET_MCU_VCOM_KEY, 82);
        int sysSettingInt2 = this.mContext.getSysSettingInt(SysProviderOpt.SET_MCU_AVDD_KEY, 62);
        Log.i(TAG, "initVcomAndAvdd iVcomOld: " + sysSettingInt + ", iAvddOld = " + sysSettingInt2);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_MCU_VCOM_KEY, 82);
        int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SET_MCU_AVDD_KEY, 62);
        if (sysSettingInt2 == recordInteger2 ? sysSettingInt != recordInteger : true) {
            this.mContext.sendVcomAndAvddToMCU();
            this.mContext.putSysSettingInt(SysProviderOpt.SET_MCU_VCOM_KEY, recordInteger);
            this.mContext.putSysSettingInt(SysProviderOpt.SET_MCU_AVDD_KEY, recordInteger2);
        }
    }

    public void initVcomAvddWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels;
        this.wmVcomAvddParams.type = 2038;
        this.wmVcomAvddParams.flags = 1288;
        this.wmVcomAvddParams.format = 1;
        this.wmVcomAvddParams.gravity = 17;
        this.wmVcomAvddParams.width = -2;
        this.wmVcomAvddParams.height = -2;
        this.mVcomAvddView = View.inflate(this.mContext, R.layout.layout_vcom_avdd, null);
        initView();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnAvddAdd /* 1879638127 */:
                setAvddData(true);
                break;
            case R.id.btnAvddSub /* 1879638128 */:
                setAvddData(false);
                break;
            case R.id.btnDefault /* 1879638140 */:
                this.iVcom = 82;
                this.iAvdd = 62;
                this.mProvider.updateRecord(SysProviderOpt.SET_MCU_VCOM_KEY, this.iVcom + "");
                this.mProvider.updateRecord(SysProviderOpt.SET_MCU_AVDD_KEY, this.iAvdd + "");
                onRefreshView();
                this.mContext.sendVcomAndAvddToMCU();
                break;
            case R.id.btnHideVolWnd /* 1879638146 */:
                hideVcomAvddWnd();
                break;
            case R.id.btnVcomAdd /* 1879638170 */:
                setVcomData(true);
                break;
            case R.id.btnVcomSub /* 1879638171 */:
                setVcomData(false);
                break;
        }
    }

    public void showVcomAvddWnd() {
        View view;
        if (this.mIsVcomAvddMode || this.wm == null || (view = this.mVcomAvddView) == null) {
            return;
        }
        if (view.getParent() == null) {
            this.wm.addView(this.mVcomAvddView, this.wmVcomAvddParams);
        }
        this.mIsVcomAvddMode = true;
    }
}
