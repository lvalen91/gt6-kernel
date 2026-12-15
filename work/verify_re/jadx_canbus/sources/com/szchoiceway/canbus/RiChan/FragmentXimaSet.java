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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXimaSet extends FragmentCanBase implements View.OnClickListener {
    private static final int MSG_AMPLIFIER_INFO = 0;
    public static final String TAG = "FragmentXimaSet";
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
    View mViewSurroundVolume = null;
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
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXimaSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentXimaSet.this.parseAmpInfo(msg);
            FragmentXimaSet.this.refreshAmpTextView();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        unregisterReceiver();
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
        SendCmdLstToCanbus(new byte[]{-112, 2, 65, 0});
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_xima_amp, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField};
        for (int i = 0; i < 18; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.tvVolume);
        this.mTvVolume = textView;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvBass);
        this.mTvBass = textView2;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass)));
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvTreble);
        this.mTvTreble = textView3;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble)));
        }
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvSoundFieldFR);
        this.mTvSoundFieldFR = textView4;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance)));
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvSoundFieldLR);
        this.mTvSoundFieldLR = textView5;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance)));
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.tvSpeedLink);
        this.mTvCarSpeedLink = textView6;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.tvBoseCenterpoint);
        this.mTvBoseCenterpoint = textView7;
        if (textView7 != null) {
            textView7.setText(getText(R.string.lb_off));
        }
        TextView textView8 = (TextView) this.mView.findViewById(R.id.tvSurroundVolume);
        this.mTvSurroundVolume = textView8;
        if (textView8 != null) {
            textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mSurroundVolume)));
        }
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvDriversSoundField);
        this.mTvDriversSoundField = textView9;
        if (textView9 != null) {
            textView9.setText(getText(R.string.lb_off));
        }
        View viewFindViewById2 = this.mView.findViewById(R.id.viewSurroundVolume);
        this.mViewSurroundVolume = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        int[] iArr2 = {R.id.reVolMid, R.id.rMega, R.id.rDts};
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById3 = this.mView.findViewById(iArr2[i2]);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr = {-124, 2, 1, 0};
        int id = view.getId();
        if (id == R.id.btnChangeNextDriversSoundField) {
            bArr[2] = 15;
            bArr[3] = 1;
            SendCmdLstToCanbus(bArr);
            return;
        }
        if (id != R.id.btnChangePrevDriversSoundField) {
            switch (id) {
                case R.id.btnChangeNextBass /* -1609954944 */:
                    bArr[2] = 4;
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                    bArr[2] = 16;
                    bArr[3] = 1;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                            bArr[2] = 13;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                            bArr[2] = 12;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                            bArr[2] = 14;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                            bArr[2] = 17;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextTreble /* -1609954930 */:
                            bArr[2] = 5;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.btnChangeNextVolume /* -1609954929 */:
                            bArr[2] = 7;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        default:
                            switch (id) {
                                case R.id.btnChangePrevBass /* -1609954889 */:
                                    bArr[2] = 4;
                                    bArr[3] = 0;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                                    bArr[2] = 16;
                                    bArr[3] = 0;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                                            bArr[2] = 13;
                                            bArr[3] = 0;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                                            bArr[2] = 12;
                                            bArr[3] = 0;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                                            bArr[2] = 14;
                                            bArr[3] = 0;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                                            bArr[2] = 17;
                                            bArr[3] = 0;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevTreble /* -1609954875 */:
                                            bArr[2] = 5;
                                            bArr[3] = 0;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        case R.id.btnChangePrevVolume /* -1609954874 */:
                                            bArr[2] = 7;
                                            bArr[3] = 0;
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
        bArr[2] = 15;
        bArr[3] = 0;
        SendCmdLstToCanbus(bArr);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAR_AMPLIFIER_EVT);
        getActivity().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getActivity().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentXimaSet.TAG, "****action**** = " + action);
            if (action.equals(EventUtils.CAR_AMPLIFIER_EVT)) {
                Log.i(FragmentXimaSet.TAG, "****CAR_AMPLIFIER_EVT_TRA****");
                FragmentXimaSet.this.mhandler.sendMessage(FragmentXimaSet.this.mhandler.obtainMessage(0, intent.getByteArrayExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA)));
            }
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (this.mAirSupplierID == 5) {
                bArr = new byte[length + 1];
                bArr[0] = 48;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
            } else {
                bArr = new byte[length + 2];
                bArr[0] = 13;
                bArr[1] = 8;
                ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAmpInfo(Message msg) {
        byte[] bArr = (byte[]) msg.obj;
        if (bArr.length < 8) {
            return;
        }
        this.mVolume = bArr[3];
        this.mTreble = (bArr[4] & 240) >> 4;
        this.mBass = bArr[4] & 15;
        this.mFRBalance = (bArr[5] & 240) >> 4;
        this.mLRBalance = bArr[5] & 15;
        this.mLinkSpeed = bArr[6] & 7;
        this.mIsDriversField = (bArr[6] & 8) > 0;
        this.mBoseCenterpoint = (bArr[7] & 16) > 0;
        this.mSurroundVolume = bArr[7] & 15;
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
                this.mViewSurroundVolume.setVisibility(8);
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
}
