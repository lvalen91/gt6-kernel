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
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class HeadlightMsg_3 implements View.OnClickListener {
    private static final int EVENT_CHECK_HLMsg_VALID = 507;
    private static final String TAG = "HeadlightMsg_3";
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
    TextView Tv1 = null;
    TextView Tv2 = null;
    TextView Tv3 = null;
    TextView Tv4 = null;
    ImageView ImChe = null;
    ImageView ImQizi = null;
    ImageView ImHuise1 = null;
    ImageView ImHuise2 = null;
    ImageView ImHuise3 = null;
    ImageView ImHuise4 = null;
    ImageView ImHuise5 = null;
    ImageView ImHuise6 = null;
    ImageView ImGou1 = null;
    ImageView ImGou2 = null;
    ImageView ImGou3 = null;
    ImageView ImGou4 = null;
    ImageView ImShangLv = null;
    ImageView ImXiaLv = null;
    ImageView ImZuoLv = null;
    ImageView ImYouLv = null;
    ImageView ImZuoLeiDa = null;
    ImageView ImYouLeiDa = null;
    private byte[] mCarParkingData = new byte[5];
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.HeadlightMsg_3.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    };

    private void RefreshMsgCtrl() {
    }

    public HeadlightMsg_3(Context context) {
        this.mContext = null;
        this.mContext = context;
        mApp = (CanApp) context.getApplicationContext();
        initHLMsgWnd();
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
        this.mHLMsgView = View.inflate(this.mContext, R.layout.headlight_msg_3, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 51;
        this.wmHLMsgParams.x = 14;
        this.wmHLMsgParams.width = 740;
        this.wmHLMsgParams.y = 518;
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
        this.Tv1 = (TextView) this.mHLMsgView.findViewById(R.id.Tv1);
        this.Tv2 = (TextView) this.mHLMsgView.findViewById(R.id.Tv2);
        this.Tv3 = (TextView) this.mHLMsgView.findViewById(R.id.Tv3);
        this.Tv4 = (TextView) this.mHLMsgView.findViewById(R.id.Tv4);
        this.ImChe = (ImageView) this.mHLMsgView.findViewById(R.id.ImChe);
        this.ImQizi = (ImageView) this.mHLMsgView.findViewById(R.id.ImQizi);
        this.ImHuise1 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise1);
        this.ImHuise2 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise2);
        this.ImHuise3 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise3);
        this.ImHuise4 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise4);
        this.ImHuise5 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise5);
        this.ImHuise6 = (ImageView) this.mHLMsgView.findViewById(R.id.ImHuise6);
        this.ImGou1 = (ImageView) this.mHLMsgView.findViewById(R.id.ImGou1);
        this.ImGou2 = (ImageView) this.mHLMsgView.findViewById(R.id.ImGou2);
        this.ImGou3 = (ImageView) this.mHLMsgView.findViewById(R.id.ImGou3);
        this.ImGou4 = (ImageView) this.mHLMsgView.findViewById(R.id.ImGou4);
        this.ImShangLv = (ImageView) this.mHLMsgView.findViewById(R.id.ImShangLv);
        this.ImXiaLv = (ImageView) this.mHLMsgView.findViewById(R.id.ImXiaLv);
        this.ImZuoLv = (ImageView) this.mHLMsgView.findViewById(R.id.ImZuoLv);
        this.ImYouLv = (ImageView) this.mHLMsgView.findViewById(R.id.ImYouLv);
        this.ImZuoLeiDa = (ImageView) this.mHLMsgView.findViewById(R.id.ImZuoLeiDa);
        this.ImYouLeiDa = (ImageView) this.mHLMsgView.findViewById(R.id.ImYouLeiDa);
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
        OnRefreshParingInfor(data);
    }

    public void setHLMsgData(byte[] data) {
        if (this.mHLMsgView == null || data == null || data.length < 2) {
            return;
        }
        Log.d(TAG, "setHLMsgData = " + EventUtils.bytesToHexString(data));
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

    public void upgradeCarParkingInfor(byte[] bydata) {
        if (bydata == null || bydata.length <= 0) {
            return;
        }
        byte[] bArr = this.mCarParkingData;
        ArrayCopyUtil.arraycopy(bydata, 0, bArr, 0, bydata.length > bArr.length ? bArr.length : bydata.length);
        this.mhandler.sendEmptyMessageDelayed(EVENT_CHECK_HLMsg_VALID, 1000L);
    }

    public void OnRefreshParingInfor(byte[] data) {
        boolean z;
        boolean z2;
        if (this.mHLMsgView != null) {
            this.ImQizi.setVisibility(8);
            this.ImHuise1.setVisibility(8);
            this.ImHuise2.setVisibility(8);
            this.ImHuise3.setVisibility(8);
            this.ImHuise4.setVisibility(8);
            this.ImHuise5.setVisibility(8);
            this.ImHuise6.setVisibility(8);
            this.ImGou1.setVisibility(8);
            this.ImGou2.setVisibility(8);
            this.ImGou3.setVisibility(8);
            this.ImGou4.setVisibility(8);
            this.ImShangLv.setVisibility(8);
            this.ImXiaLv.setVisibility(8);
            this.ImZuoLv.setVisibility(8);
            this.ImYouLv.setVisibility(8);
            this.ImZuoLeiDa.setVisibility(8);
            this.ImYouLeiDa.setVisibility(8);
            Log.d(TAG, "setNotiyData:Int " + ((int) data[0]) + " " + ((int) data[1]) + " " + ((int) data[2]) + " " + ((int) data[3]) + " " + ((int) data[4]));
            if (this.Tv1 != null) {
                if ((data[2] & 0) == 0 && data[4] == 66) {
                    Log.d(TAG, "setNotiyData: 2 Int " + ((int) data[0]) + " " + ((int) data[1]) + " " + ((int) data[2]) + " " + ((int) data[3]) + " " + ((int) data[4]));
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_no_show));
                    this.Tv2.setText("");
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    Log.d(TAG, "setNotiyData: 3 Int " + ((int) data[0]) + " " + ((int) data[1]) + " " + ((int) data[2]) + " " + ((int) data[3]) + " " + ((int) data[4]));
                }
                if ((data[2] & 1) <= 0 || data[4] != 67) {
                    z = false;
                } else {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_search_parking).substring(0, 3));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_search_parking).substring(3));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 2) > 0 && data[4] == 68) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_please_slow_down));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 3) > 0 && data[4] == 69) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_canceled_by_the_driver).substring(0, 5));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_canceled_by_the_driver).substring(5));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 4) > 0 && data[4] == 70) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_fault_please_refer_to_the_user_manual).substring(0, 2));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_fault_please_refer_to_the_user_manual).substring(2));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 5) > 0 && data[4] == 71) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_canceled_by_the_driver).substring(0, 5));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_canceled_by_the_driver).substring(5));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 6) > 0 && data[4] == 72) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_release_the_steering_wheel).substring(0, 7));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_release_the_steering_wheel).substring(7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_restored_parking));
                    z = true;
                }
                if ((data[2] & 7) > 0 && data[4] == 73) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_please_refer_to_the_user_manual).substring(0, 3));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_please_refer_to_the_user_manual).substring(3, 6));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_please_refer_to_the_user_manual).substring(6));
                    z = true;
                }
                if ((data[2] & 8) > 0 && data[4] == 74) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_has_ended));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 9) > 0 && data[4] == 75) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_control_the_steering_wheel));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 10) > 0 && data[4] == 76) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_disabled));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 11) > 0 && data[4] == 77) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_active_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_please_note_that));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_please_continue_to_reverse_out));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 12) > 0 && data[4] == 78) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_stop_and_move_forward).substring(0, 2));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_stop_and_move_forward).substring(2));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 13) > 0 && data[4] == 79) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(0, 4));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(4));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 14) > 0 && data[4] == 80) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_for_everse_parking).substring(0, 2));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_for_everse_parking).substring(2));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 15) > 0 && data[4] == 81) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_back).substring(0, 4));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_back).substring(4));
                    this.Tv4.setText("");
                    this.ImXiaLv.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 16) > 0 && data[4] == 82) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_stop_and_move_forward).substring(0, 2));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_stop_and_move_forward).substring(2));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 17) > 0 && data[4] == 83) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(0, 4));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(4));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 18) > 0 && data[4] == 84) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_for_everse_parking).substring(0, 2));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_for_everse_parking).substring(2));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 19) > 0 && data[4] == 85) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(0, 4));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_stop).substring(4));
                    this.Tv4.setText("");
                    z = true;
                }
                if ((data[2] & 20) > 0 && data[4] == 86) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_use_the_steering_light_to_select_the_side_to_park).substring(0, 5));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_use_the_steering_light_to_select_the_side_to_park).substring(5));
                    this.Tv4.setText("");
                    this.ImZuoLv.setVisibility(0);
                    this.ImYouLv.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 21) > 0 && data[4] == 87) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_right));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    z = true;
                }
                if ((data[2] & 22) > 0 && data[4] == 88) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_left));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    z = true;
                }
                if ((data[2] & 23) > 0 && data[4] == 89) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_right));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_please_turn_the_steering_wheel_to_the_front).substring(0, 6));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_please_turn_the_steering_wheel_to_the_front).substring(6));
                    z = true;
                }
                if ((data[2] & 24) > 0 && data[4] == 90) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_left));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_please_turn_the_steering_wheel_to_the_front).substring(0, 6));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_please_turn_the_steering_wheel_to_the_front).substring(6));
                    z = true;
                }
                if ((data[2] & 25) > 0 && data[4] == 91) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 26) > 0 && data[4] == 92) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 27) > 0 && data[4] == 93) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 28) > 0 && data[4] == 94) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 29) > 0 && data[4] == 95) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 30) > 0 && data[4] == 96) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 31) > 0 && data[4] == 97) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 32) > 0 && data[4] == 98) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 33) > 0 && data[4] == 99) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 34) > 0 && data[4] == 100) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 35) > 0 && data[4] == 101) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 36) > 0 && data[4] == 102) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 37) > 0 && data[4] == 103) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 38) > 0 && data[4] == 104) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 39) > 0 && data[4] == 105) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 40) > 0 && data[4] == 106) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 41) > 0 && data[4] == 107) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 42) > 0 && data[4] == 108) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 43) > 0 && data[4] == 109) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 44) > 0 && data[4] == 110) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 45) > 0 && data[4] == 111) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 46) > 0 && data[4] == 112) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 47) > 0 && data[4] == 113) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 48) > 0 && data[4] == 114) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 49) > 0 && data[4] == 115) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 50) > 0 && data[4] == 116) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 51) > 0 && data[4] == 117) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 52) > 0 && data[4] == 118) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 53) > 0 && data[4] == 119) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 54) > 0 && data[4] == 120) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward_to_the_starting_point_of_parking));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 55) > 0 && data[4] == 121) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 56) > 0 && data[4] == 122) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 57) > 0 && data[4] == 123) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 58) > 0 && data[4] == 124) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 59) > 0 && data[4] == 125) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 60) > 0 && data[4] == 126) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 61) > 0 && data[4] == 127) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 62) > 0 && data[4] == -128) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 63) > 0 && data[4] == -127) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 64) > 0 && data[4] == -126) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 65) > 0 && data[4] == -125) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 66) > 0 && data[4] == -124) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 67) > 0 && data[4] == -123) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 68) > 0 && data[4] == -122) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 69) > 0 && data[4] == -121) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 70) > 0 && data[4] == -120) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 71) > 0 && data[4] == -119) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 72) > 0 && data[4] == -118) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 73) > 0 && data[4] == -117) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 74) > 0 && data[4] == -116) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 75) > 0 && data[4] == -115) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 76) > 0 && data[4] == -114) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 77) > 0 && data[4] == -113) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 78) > 0 && data[4] == -112) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 79) > 0 && data[4] == -111) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 80) > 0 && data[4] == -110) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 81) > 0 && data[4] == -109) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImGou4.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 82) > 0 && data[4] == -108) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_finding_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(0, 7));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_hands_off_the_wheel_hang_into_reverse).substring(7));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImGou2.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 83) > 0 && data[4] == -107) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_back).substring(0, 4));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_slow_speed_forward_ready_to_back).substring(4));
                    this.Tv4.setText("");
                    this.ImXiaLv.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 84) > 0 && data[4] == -106) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 85) > 0 && data[4] == -105) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 86) > 0 && data[4] == -104) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start).substring(0, 2));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_parking_start).substring(2));
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImGou3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 87) > 0 && data[4] == -103) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_parking_start).substring(0, 2));
                    this.Tv4.setText(this.mContext.getString(R.string.lbl_parking_start).substring(2));
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImGou1.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 88) > 0 && data[4] == -102) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_right));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    this.ImYouLv.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 89) > 0 && data[4] == -101) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_park_assist));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_left));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    this.ImZuoLv.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 90) > 0 && data[4] == -100) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImYouLeiDa.setVisibility(0);
                    this.ImHuise4.setVisibility(0);
                    this.ImHuise5.setVisibility(0);
                    this.ImHuise6.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 91) > 0 && data[4] == -99) {
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_searching_for_parking_spaces));
                    this.Tv3.setText(this.mContext.getString(R.string.lbl_forward));
                    this.Tv4.setText("");
                    this.ImShangLv.setVisibility(0);
                    this.ImZuoLeiDa.setVisibility(0);
                    this.ImHuise1.setVisibility(0);
                    this.ImHuise2.setVisibility(0);
                    this.ImHuise3.setVisibility(0);
                    z = true;
                }
                if ((data[2] & 92) <= 0 || data[4] != -98) {
                    z2 = z;
                } else {
                    this.ImQizi.setVisibility(8);
                    this.ImHuise1.setVisibility(8);
                    this.ImHuise2.setVisibility(8);
                    this.ImHuise3.setVisibility(8);
                    this.ImHuise4.setVisibility(8);
                    this.ImHuise5.setVisibility(8);
                    this.ImHuise6.setVisibility(8);
                    this.ImGou1.setVisibility(8);
                    this.ImGou2.setVisibility(8);
                    this.ImGou3.setVisibility(8);
                    this.ImGou4.setVisibility(8);
                    this.ImShangLv.setVisibility(8);
                    this.ImXiaLv.setVisibility(8);
                    this.ImZuoLv.setVisibility(8);
                    this.ImYouLv.setVisibility(8);
                    this.ImZuoLeiDa.setVisibility(8);
                    this.ImYouLeiDa.setVisibility(8);
                    this.Tv1.setText(this.mContext.getString(R.string.lbl_parallel_parking));
                    this.Tv2.setText(this.mContext.getString(R.string.lbl_stop_immediately));
                    this.Tv3.setText("");
                    this.Tv4.setText("");
                    this.ImQizi.setVisibility(0);
                    this.ImQizi.setImageResource(R.drawable.lk_stop);
                    z2 = true;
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
        }
    }
}
