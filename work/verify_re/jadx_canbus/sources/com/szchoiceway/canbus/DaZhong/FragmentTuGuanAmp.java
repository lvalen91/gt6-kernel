package com.szchoiceway.canbus.DaZhong;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuGuanAmp extends FragmentCanBase implements View.OnClickListener {
    private static final int MSG_AMPLIFIER_INFO = 0;
    public static final String TAG = "FragmentTuGuanAmp";
    private static final int[] sResID = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField, R.id.btnChangePrevMid, R.id.btnChangeNextMid, R.id.btnChangePrevMegabass, R.id.btnChangeNextMegaBass, R.id.btnChangePrevDTS, R.id.btnChangeNextDTS};
    private TextView mTvBass;
    private TextView mTvBoseCenterpoint;
    private TextView mTvCarSpeedLink;
    private TextView mTvDTS;
    private TextView mTvDriversSoundField;
    private TextView mTvMegaBass;
    private TextView mTvMid;
    private TextView mTvSoundFieldFR;
    private TextView mTvSoundFieldLR;
    private TextView mTvSurroundVolume;
    private TextView mTvTreble;
    private TextView mTvVolume;
    private View mView = null;
    private boolean mInitVar = false;
    private int mVolume = 20;
    private int mBass = 0;
    private int mTreble = 0;
    private int mFRBalance = 0;
    private int mLRBalance = 0;
    private boolean mBoseCenterpoint = false;
    private int mSurroundVolume = 0;
    private int mLinkSpeed = 0;
    private boolean mIsDriversField = false;
    private consoleModule mModule = new consoleModule();
    View mViewSurroundVolume = null;
    private int mMid = 0;
    private int mMegaBass = 0;
    private int mDts = 0;
    private int mCarType = 0;
    private boolean mAmpEnable = true;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuGuanAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            parseAmpInfo(msg);
            FragmentTuGuanAmp.this.refreshAmpTextView();
        }

        private void parseAmpInfo(Message msg) {
            byte[] bArr = (byte[]) msg.obj;
            if (bArr.length <= 0) {
                return;
            }
            if (bArr[3] <= 1) {
                FragmentTuGuanAmp.this.mAmpEnable = false;
            } else {
                FragmentTuGuanAmp.this.mAmpEnable = true;
            }
            if (FragmentTuGuanAmp.this.mAirSupplierID == 14) {
                FragmentTuGuanAmp.this.mAmpEnable = true;
            }
            FragmentTuGuanAmp.this.mVolume = bArr[4];
            FragmentTuGuanAmp.this.mBass = bArr[7];
            FragmentTuGuanAmp.this.mTreble = bArr[8];
            FragmentTuGuanAmp.this.mMid = bArr[9];
            FragmentTuGuanAmp.this.mFRBalance = bArr[6];
            FragmentTuGuanAmp.this.mLRBalance = bArr[5];
            FragmentTuGuanAmp.this.mLinkSpeed = bArr[10];
            if (FragmentTuGuanAmp.this.mCustomerType == 13) {
                FragmentTuGuanAmp.this.SaveCanSndSet();
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        SendCmdLstToCanbus(new byte[]{-112, 2, 65, 0});
        if (this.mCustomerType != 13) {
            SendCmdLstToCanbus(new byte[]{-112, 1, 39});
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuGuanAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentTuGuanAmp.TAG, "Thread run");
                    FragmentTuGuanAmp.this.registerReceiver();
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mCustomerType == 13) {
            LoadCanSndSet();
        }
        refreshAmpTextView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_xima_amp, (ViewGroup) null, false);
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
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.rMega);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.rDts);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        TextView textView = (TextView) view.findViewById(R.id.tvVolume);
        this.mTvVolume = textView;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tvBass);
        this.mTvBass = textView2;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass - 9)));
        }
        TextView textView3 = (TextView) view.findViewById(R.id.tvTreble);
        this.mTvTreble = textView3;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble - 9)));
        }
        TextView textView4 = (TextView) view.findViewById(R.id.tvSoundFieldFR);
        this.mTvSoundFieldFR = textView4;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance - 9)));
        }
        TextView textView5 = (TextView) view.findViewById(R.id.tvSoundFieldLR);
        this.mTvSoundFieldLR = textView5;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance - 9)));
        }
        TextView textView6 = (TextView) view.findViewById(R.id.tvSpeedLink);
        this.mTvCarSpeedLink = textView6;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView7 = (TextView) view.findViewById(R.id.tvMid);
        this.mTvMid = textView7;
        if (textView7 != null) {
            textView7.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMid - 6)));
        }
        TextView textView8 = (TextView) view.findViewById(R.id.tvMegaBass);
        this.mTvMegaBass = textView8;
        if (textView8 != null) {
            textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMegaBass - 6)));
        }
        TextView textView9 = (TextView) view.findViewById(R.id.tvDTS);
        this.mTvDTS = textView9;
        if (textView9 != null) {
            if (this.mDts == 1) {
                textView9.setText(getText(R.string.lb_on));
            } else {
                textView9.setText(getText(R.string.lb_off));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAmpTextView() {
        if (getActivity() == null || this.mView == null) {
            return;
        }
        TextView textView = this.mTvVolume;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = this.mTvBass;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass - 9)));
        }
        TextView textView3 = this.mTvTreble;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble - 9)));
        }
        TextView textView4 = this.mTvSoundFieldFR;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance - 9)));
        }
        TextView textView5 = this.mTvSoundFieldLR;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance - 9)));
        }
        TextView textView6 = this.mTvCarSpeedLink;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.tvMid);
        this.mTvMid = textView7;
        if (textView7 != null) {
            textView7.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMid - 9)));
        }
        TextView textView8 = (TextView) this.mView.findViewById(R.id.tvMegaBass);
        this.mTvMegaBass = textView8;
        if (textView8 != null) {
            textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMegaBass - 9)));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        Log.i(TAG, "onClick: " + this.mAmpEnable);
        byte[] bArr = {-96, 2, 1, 0};
        switch (id) {
            case R.id.btnChangeNextBass /* -1609954944 */:
                bArr[2] = 3;
                int i = this.mBass;
                if (i + 1 >= 18) {
                    bArr[3] = 18;
                } else {
                    bArr[3] = (byte) (i + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextMid /* -1609954939 */:
                bArr[2] = 5;
                int i2 = this.mMid;
                if (i2 + 1 >= 18) {
                    bArr[3] = 18;
                } else {
                    bArr[3] = (byte) (i2 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                bArr[2] = 2;
                int i3 = this.mFRBalance;
                if (i3 + 1 >= 18) {
                    bArr[3] = 18;
                } else {
                    bArr[3] = (byte) (i3 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                bArr[2] = 1;
                int i4 = this.mLRBalance;
                if (i4 + 1 >= 18) {
                    bArr[3] = 18;
                } else {
                    bArr[3] = (byte) (i4 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                bArr[2] = 6;
                int i5 = this.mLinkSpeed;
                if (i5 + 1 >= 7) {
                    bArr[3] = 7;
                } else {
                    bArr[3] = (byte) (i5 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextTreble /* -1609954930 */:
                bArr[2] = 4;
                int i6 = this.mTreble;
                if (i6 + 1 >= 18) {
                    bArr[3] = 18;
                } else {
                    bArr[3] = (byte) (i6 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextVolume /* -1609954929 */:
                bArr[2] = 0;
                int i7 = this.mVolume;
                if (i7 + 1 >= 30) {
                    bArr[3] = 30;
                } else {
                    bArr[3] = (byte) (i7 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevBass /* -1609954889 */:
                bArr[2] = 3;
                int i8 = this.mBass;
                if (i8 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i8 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevMid /* -1609954884 */:
                bArr[2] = 5;
                int i9 = this.mMid;
                if (i9 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i9 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                bArr[2] = 2;
                int i10 = this.mFRBalance;
                if (i10 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i10 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                bArr[2] = 1;
                int i11 = this.mLRBalance;
                if (i11 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i11 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                bArr[2] = 6;
                int i12 = this.mLinkSpeed;
                if (i12 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i12 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevTreble /* -1609954875 */:
                bArr[2] = 4;
                int i13 = this.mTreble;
                if (i13 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i13 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangePrevVolume /* -1609954874 */:
                bArr[2] = 0;
                int i14 = this.mVolume;
                if (i14 - 1 <= 0) {
                    bArr[3] = 0;
                } else {
                    bArr[3] = (byte) (i14 - 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAR_AMPLIFIER_EVT);
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentTuGuanAmp.TAG, "****action**** = " + action);
            if (action.equals(EventUtils.CAR_AMPLIFIER_EVT)) {
                Log.i(FragmentTuGuanAmp.TAG, "****CAR_AMPLIFIER_EVT_TRA****");
                FragmentTuGuanAmp.this.mHandler.sendMessage(FragmentTuGuanAmp.this.mHandler.obtainMessage(0, intent.getByteArrayExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA)));
            }
        }
    }

    void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + this.mVolume);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + this.mLRBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + this.mFRBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + this.mBass);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + this.mMid);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + this.mTreble);
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + this.mLinkSpeed);
        }
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.mVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            this.mLRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            this.mFRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            this.mBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            this.mMid = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            this.mTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            this.mLinkSpeed = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
        }
    }
}
