package com.szchoiceway.canbus.RiChan;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuleAmp extends FragmentCanBase implements View.OnClickListener {
    private static final int MSG_AMPLIFIER_INFO = 0;
    public static final String TAG = "FragmentTuleAmp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static final int[] sResID = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField};
    private TextView mTvBass;
    private TextView mTvBoseCenterpoint;
    private TextView mTvCarSpeedLink;
    private TextView mTvDriversSoundField;
    private TextView mTvSoundFieldFR;
    private TextView mTvSoundFieldLR;
    private TextView mTvSurroundVolume;
    private TextView mTvTreble;
    private TextView mTvVolume;
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mVolume = 20;
    private int mBass = 0;
    private int mMiddle = 0;
    private int mTreble = 0;
    private int mFRBalance = 0;
    private int mLRBalance = 0;
    private boolean mBoseCenterpoint = false;
    private int mSurroundVolume = 0;
    private int mLinkSpeed = 0;
    private boolean mIsDriversField = false;
    private consoleModule mModule = new consoleModule();
    View mViewSurroundVolume = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleAmp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            parseAmpInfo(msg);
            FragmentTuleAmp.this.refreshAmpTextView();
        }

        private void parseAmpInfo(Message msg) {
            byte[] bArr = (byte[]) msg.obj;
            if (bArr.length < 12) {
                return;
            }
            FragmentTuleAmp.this.mVolume = bArr[3];
            FragmentTuleAmp.this.mBass = bArr[4];
            FragmentTuleAmp.this.mTreble = bArr[5];
            FragmentTuleAmp.this.mLRBalance = bArr[6];
            FragmentTuleAmp.this.mFRBalance = bArr[7];
            FragmentTuleAmp.this.mLinkSpeed = bArr[8];
            FragmentTuleAmp.this.mBoseCenterpoint = (bArr[9] & 255) == 1;
            FragmentTuleAmp.this.mSurroundVolume = bArr[10];
            FragmentTuleAmp.this.mIsDriversField = (bArr[11] & 255) == 1;
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        byte[] bArr = {-112, 2, -109, 0};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        SendCmdLstToCanbus(bArr);
        refreshAmpTextView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_amp, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        for (int i : sResID) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.tvVolume);
        this.mTvVolume = textView;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tvBass);
        this.mTvBass = textView2;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass)));
        }
        TextView textView3 = (TextView) view.findViewById(R.id.tvTreble);
        this.mTvTreble = textView3;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble)));
        }
        TextView textView4 = (TextView) view.findViewById(R.id.tvSoundFieldFR);
        this.mTvSoundFieldFR = textView4;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance)));
        }
        TextView textView5 = (TextView) view.findViewById(R.id.tvSoundFieldLR);
        this.mTvSoundFieldLR = textView5;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance)));
        }
        TextView textView6 = (TextView) view.findViewById(R.id.tvSpeedLink);
        this.mTvCarSpeedLink = textView6;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView7 = (TextView) view.findViewById(R.id.tvBoseCenterpoint);
        this.mTvBoseCenterpoint = textView7;
        if (textView7 != null) {
            textView7.setText(getText(R.string.lb_off));
        }
        TextView textView8 = (TextView) view.findViewById(R.id.tvSurroundVolume);
        this.mTvSurroundVolume = textView8;
        if (textView8 != null) {
            textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mSurroundVolume)));
        }
        TextView textView9 = (TextView) view.findViewById(R.id.tvDriversSoundField);
        this.mTvDriversSoundField = textView9;
        if (textView9 != null) {
            textView9.setText(getText(R.string.lb_off));
        }
        View viewFindViewById2 = view.findViewById(R.id.viewSurroundVolume);
        this.mViewSurroundVolume = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAmpTextView() {
        TextView textView = this.mTvVolume;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = this.mTvBass;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass)));
        }
        TextView textView3 = this.mTvTreble;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble)));
        }
        TextView textView4 = this.mTvSoundFieldFR;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance)));
        }
        TextView textView5 = this.mTvSoundFieldLR;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance)));
        }
        TextView textView6 = this.mTvCarSpeedLink;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView7 = this.mTvBoseCenterpoint;
        if (textView7 != null) {
            if (this.mBoseCenterpoint) {
                textView7.setText(getText(R.string.lb_on));
                this.mViewSurroundVolume.setVisibility(0);
            } else {
                textView7.setText(getText(R.string.lb_off));
                this.mViewSurroundVolume.setVisibility(0);
            }
        }
        TextView textView8 = this.mTvSurroundVolume;
        if (textView8 != null) {
            textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mSurroundVolume)));
        }
        TextView textView9 = this.mTvDriversSoundField;
        if (textView9 != null) {
            if (this.mIsDriversField) {
                textView9.setText(getText(R.string.lb_on));
            } else {
                textView9.setText(getText(R.string.lb_off));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 1, 0};
        if (this.mAirSupplierID == 15) {
            bArr[0] = EventUtils.MCU_KEY_SPLIT_SCREEN;
        }
        int id = v.getId();
        if (id == R.id.btnChangeNextDriversSoundField) {
            bArr[2] = 41;
            bArr[3] = 1;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.btnChangePrevDriversSoundField) {
            switch (id) {
                case R.id.btnChangeNextBass /* -1609954944 */:
                    bArr[2] = 34;
                    bArr[3] = 33;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                    bArr[2] = 39;
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                            bArr[2] = 37;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                            bArr[2] = 36;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                            bArr[2] = 38;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                            bArr[2] = 40;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextTreble /* -1609954930 */:
                            bArr[2] = 35;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextVolume /* -1609954929 */:
                            bArr[2] = 33;
                            bArr[3] = 33;
                            SendCmdLstToCanbus(bArr);
                            break;
                        default:
                            switch (id) {
                                case R.id.btnChangePrevBass /* -1609954889 */:
                                    bArr[2] = 34;
                                    bArr[3] = 49;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                                    bArr[2] = 39;
                                    bArr[3] = 0;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                                            bArr[2] = 37;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                                            bArr[2] = 36;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                                            bArr[2] = 38;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                                            bArr[2] = 40;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevTreble /* -1609954875 */:
                                            bArr[2] = 35;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevVolume /* -1609954874 */:
                                            bArr[2] = 33;
                                            bArr[3] = 49;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        bArr[2] = 41;
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAR_AMPLIFIER_EVT);
        this.mApp.registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentTuleAmp.TAG, "****action**** = " + action);
            if (action.equals(EventUtils.CAR_AMPLIFIER_EVT)) {
                Log.i(FragmentTuleAmp.TAG, "****CAR_AMPLIFIER_EVT_TRA****");
                FragmentTuleAmp.this.mHandler.sendMessage(FragmentTuleAmp.this.mHandler.obtainMessage(0, intent.getByteArrayExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA)));
            }
        }
    }
}
