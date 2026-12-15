package com.szchoiceway.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MediaInfoView extends RelativeLayout implements View.OnClickListener {
    public static final int EVT_START_MODE_ACTIVITY = 3;
    public static final int MSG_MODE_INFOR = 2;
    private static final String TAG = "MediaInfoView";
    private static final int VALIDPLAYSTATE_FALSE = 2232;
    private static final int VALIDPLAYSTATE_TRUE = 2234;
    private static CanApp mApp;
    private boolean bResume;
    private boolean isRegistered;
    private DayNightImageButton mBtnLoopMode;
    private ImageButton mBtnPlayPause;
    private DayNightImageButton mBtnRandomMode;
    private Handler mHandler;
    private View mMediaInfoView;
    private ModeViewIcon mModeIcon;
    private ModeViewIcon mModeIconSmall;
    private BroadcastReceiver mModule;
    private SeekBar mSeekBar;
    private TextView mtvValidModeInfor;
    private TextView mtvValidModeName;
    private TextView mtvValidModeOtherInfor;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public MediaInfoView(Context context) {
        this(context, null, 0, 0);
    }

    public MediaInfoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public MediaInfoView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public MediaInfoView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mtvValidModeName = null;
        this.mtvValidModeInfor = null;
        this.mtvValidModeOtherInfor = null;
        this.mBtnPlayPause = null;
        this.mModeIcon = null;
        this.mModeIconSmall = null;
        this.mBtnRandomMode = null;
        this.mBtnLoopMode = null;
        this.isRegistered = false;
        this.bResume = false;
        this.mModule = new BroadcastReceiver() { // from class: com.szchoiceway.view.MediaInfoView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals(EventUtils.VALID_MODE_INFOR_CHANGE)) {
                    MediaInfoView.this.mHandler.sendEmptyMessage(2);
                }
            }
        };
        this.mHandler = new Handler() { // from class: com.szchoiceway.view.MediaInfoView.2
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i = msg.what;
                if (i == 2) {
                    if (MediaInfoView.this.bResume) {
                        MediaInfoView.this.updateValidModeInfor();
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    if (i == MediaInfoView.VALIDPLAYSTATE_FALSE) {
                        MediaInfoView.this.mBtnPlayPause.setImageLevel(0);
                        return;
                    } else {
                        if (i != MediaInfoView.VALIDPLAYSTATE_TRUE) {
                            return;
                        }
                        MediaInfoView.this.mBtnPlayPause.setImageLevel(1);
                        return;
                    }
                }
                int i2 = msg.arg1;
                if (i2 != EventUtils.eSrcMode.SRC_NONE.getIntValue()) {
                    try {
                        if (MediaInfoView.mApp.getEvtService() != null) {
                            MediaInfoView.mApp.getEvtService().postRunModeActivity(i2);
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.d(TAG, "onAttachedToWindow");
        super.onAttachedToWindow();
        this.bResume = true;
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d(TAG, "onDetachedFromWindow");
        this.bResume = false;
    }

    public void startMediaInfo(CanApp app) {
        mApp = app;
        init();
        registerReceiver();
    }

    public void stopMediaInfo() {
        this.mHandler.removeCallbacksAndMessages(null);
        if (this.isRegistered) {
            this.isRegistered = false;
            if (this.mModule != null) {
                this.mContext.unregisterReceiver(this.mModule);
            }
        }
    }

    protected void init() {
        View view = this.mMediaInfoView;
        if (view != null && view.getParent() != null) {
            removeAllViews();
        }
        this.mMediaInfoView = View.inflate(this.mContext, R.layout.layout_item_media_info, this);
        initView();
    }

    private void initView() {
        if (this.mMediaInfoView == null) {
            return;
        }
        int[] iArr = {R.id.btnPlayPrev, R.id.btnPlayPause, R.id.btnPlayNext, R.id.btnRandomMode, R.id.btnLoopMode};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = this.mMediaInfoView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mtvValidModeName = (TextView) this.mMediaInfoView.findViewById(R.id.tvValidModeName);
        this.mtvValidModeInfor = (TextView) this.mMediaInfoView.findViewById(R.id.tvValidModeInfor);
        this.mtvValidModeOtherInfor = (TextView) this.mMediaInfoView.findViewById(R.id.tvValidModeOtherInfor);
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null) {
            seekBar.setEnabled(false);
        }
        this.mModeIcon = (ModeViewIcon) this.mMediaInfoView.findViewById(R.id.imgModeIcon);
        this.mModeIconSmall = (ModeViewIcon) this.mMediaInfoView.findViewById(R.id.imgModeIconSmall);
        this.mBtnPlayPause = (ImageButton) this.mMediaInfoView.findViewById(R.id.btnPlayPause);
        this.mBtnRandomMode = (DayNightImageButton) this.mMediaInfoView.findViewById(R.id.btnRandomMode);
        this.mBtnLoopMode = (DayNightImageButton) this.mMediaInfoView.findViewById(R.id.btnLoopMode);
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        EventUtils.eSrcMode esrcmode = EventUtils.eSrcMode.SRC_NONE;
        int id = v.getId();
        if (id == R.id.btnLoopMode) {
            sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 29);
            return;
        }
        if (id != R.id.btnRandomMode) {
            switch (id) {
                case R.id.btnPlayNext /* -1609954629 */:
                    sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 2);
                    break;
                case R.id.btnPlayPause /* -1609954628 */:
                    sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 6);
                    break;
                case R.id.btnPlayPrev /* -1609954627 */:
                    sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 3);
                    break;
            }
            return;
        }
        sendBroadcastCanDataExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", 30);
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.VALID_MODE_INFOR_CHANGE);
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        this.mContext.registerReceiver(this.mModule, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateValidModeInfor() {
        String string;
        if (this.mMediaInfoView == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            Log.d(TAG, "ValidMode = " + mApp.getEvtService().getValidMode());
            int validMode = mApp.getEvtService().getValidMode();
            String validModeTitleInfor = mApp.getEvtService().getValidModeTitleInfor();
            String validModeOtherInfor = mApp.getEvtService().getValidModeOtherInfor();
            int validLoopMode = mApp.getEvtService().getValidLoopMode();
            int validTotTime = mApp.getEvtService().getValidTotTime();
            int validCurTime = mApp.getEvtService().getValidCurTime();
            SeekBar seekBar = this.mSeekBar;
            if (seekBar != null) {
                seekBar.setMax(validTotTime);
            }
            SeekBar seekBar2 = this.mSeekBar;
            if (seekBar2 != null) {
                seekBar2.setProgress(validCurTime);
            }
            String string2 = "";
            if (EventUtils.eSrcMode.SRC_RADIO.getIntValue() == validMode) {
                string2 = this.mContext.getString(R.string.lbl_radio);
            } else if (EventUtils.eSrcMode.SRC_MOVIE.getIntValue() == validMode) {
                string2 = this.mContext.getString(R.string.lbl_video);
            } else if (EventUtils.eSrcMode.SRC_MUSIC.getIntValue() == validMode) {
                string2 = this.mContext.getString(R.string.lbl_music);
            } else if (EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue() == validMode) {
                String string3 = this.mContext.getString(R.string.btmain_btmusic);
                if (validModeTitleInfor == null || validModeTitleInfor.length() == 0) {
                    validModeTitleInfor = string3;
                }
                string2 = string3;
                validModeOtherInfor = "";
            } else {
                if (EventUtils.eSrcMode.SRC_BT.getIntValue() == validMode) {
                    string = this.mContext.getString(R.string.lbl_bt);
                } else if (EventUtils.eSrcMode.SRC_AUX.getIntValue() == validMode) {
                    string = this.mContext.getString(R.string.lbl_aux);
                } else {
                    validModeTitleInfor = this.mContext.getString(R.string.lbl_unknown);
                    validModeOtherInfor = this.mContext.getString(R.string.lbl_unknown);
                }
                validModeOtherInfor = "";
                string2 = string;
                validModeTitleInfor = validModeOtherInfor;
            }
            ModeViewIcon modeViewIcon = this.mModeIcon;
            if (modeViewIcon != null) {
                modeViewIcon.refreshView(validMode);
            }
            ModeViewIcon modeViewIcon2 = this.mModeIconSmall;
            if (modeViewIcon2 != null) {
                modeViewIcon2.refreshView(validMode);
            }
            TextView textView = this.mtvValidModeName;
            if (textView != null) {
                textView.setText(string2);
            }
            TextView textView2 = this.mtvValidModeInfor;
            if (textView2 != null) {
                textView2.setText(validModeTitleInfor);
            }
            TextView textView3 = this.mtvValidModeOtherInfor;
            if (textView3 != null) {
                textView3.setText(validModeOtherInfor);
            }
            if (this.mBtnPlayPause != null) {
                if (!mApp.getEvtService().getValidPlayState()) {
                    this.mHandler.sendEmptyMessageDelayed(VALIDPLAYSTATE_FALSE, 300L);
                } else {
                    this.mHandler.removeMessages(VALIDPLAYSTATE_FALSE);
                    this.mHandler.sendEmptyMessage(VALIDPLAYSTATE_TRUE);
                }
                Log.e(TAG, mApp.getEvtService().getValidPlayState() + "---getValidPlayState");
            }
            DayNightImageButton dayNightImageButton = this.mBtnLoopMode;
            boolean z = true;
            if (dayNightImageButton != null) {
                int i = validLoopMode == 2 ? 0 : validLoopMode;
                if (validLoopMode == 3) {
                    i = 2;
                }
                if (validLoopMode < 0) {
                    i = 0;
                }
                dayNightImageButton.setImageLevel(i);
                this.mBtnLoopMode.onBtnSelect(validLoopMode != 2);
            }
            DayNightImageButton dayNightImageButton2 = this.mBtnRandomMode;
            if (dayNightImageButton2 != null) {
                if (validLoopMode != 2) {
                    z = false;
                }
                dayNightImageButton2.onBtnSelect(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendBroadcastCanDataExtra(Context context, String action, String extra, int iExtraData) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra(extra, iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
