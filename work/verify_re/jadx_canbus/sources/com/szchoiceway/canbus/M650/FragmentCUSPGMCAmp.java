package com.szchoiceway.canbus.M650;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCUSPGMCAmp extends FragmentCanBase implements View.OnClickListener, View.OnTouchListener {
    private static final int EVENT_SEND_KEEPDOWN = 508;
    public static final String TAG = "FragmentCUSPGMCAmp";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private static final int[] sResID = {R.id.btnChangePrevVolume, R.id.btnChangeNextVolume, R.id.btnChangePrevBass, R.id.btnChangeNextBass, R.id.btnChangePrevTreble, R.id.btnChangeNextTreble, R.id.btnChangePrevSoundFieldFR, R.id.btnChangeNextSoundFieldFR, R.id.btnChangePrevSoundFieldLR, R.id.btnChangeNextSoundFieldLR, R.id.btnChangePrevSpeedLink, R.id.btnChangeNextSpeedLink, R.id.btnChangePrevBoseCenterpoint, R.id.btnChangeNextBoseCenterpoint, R.id.btnChangePrevSurroundVolume, R.id.btnChangeNextSurroundVolume, R.id.btnChangePrevDriversSoundField, R.id.btnChangeNextDriversSoundField, R.id.btnChangePrevMid, R.id.btnChangeNextMid, R.id.btnChangePrevRearSoundField, R.id.btnChangeNextRearSoundField, R.id.btnChangePrevNormalSoundField, R.id.btnChangeNextNormalSoundField, R.id.btnChangePrevRearSeatAudio, R.id.btnChangeNextRearSeatAudio};
    private TextView mTvBass;
    private TextView mTvBoseCenterpoint;
    private TextView mTvCarSpeedLink;
    private TextView mTvDriversSoundField;
    private TextView mTvMid;
    private TextView mTvNormalSoundField;
    private TextView mTvRearSeatAudio;
    private TextView mTvRearSoundField;
    private TextView mTvSoundFieldFR;
    private TextView mTvSoundFieldLR;
    private TextView mTvSurroundVolume;
    private TextView mTvTreble;
    private TextView mTvVolume;
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private int mVolume = 20;
    private int mBass = 0;
    private int mMiddle = 0;
    private int mTreble = 0;
    private int mFRBalance = 0;
    private int mLRBalance = 0;
    private boolean mBoseCenterpoint = false;
    private boolean mSurroundVolume = false;
    private int mLinkSpeed = 0;
    private boolean mIsDriversField = false;
    private boolean bRearSoundField = false;
    private boolean bNormalSoundField = false;
    private boolean bRearSeatAudio = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.M650.FragmentCUSPGMCAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 508) {
                if (i != 4096) {
                    return;
                }
                FragmentCUSPGMCAmp.this.GetstBasicInfoInfo();
                FragmentCUSPGMCAmp.this.refreshAmpTextView();
                return;
            }
            removeMessages(508);
            Message messageObtainMessage = obtainMessage();
            FragmentCUSPGMCAmp.this.sendGmcOldCarKey(msg.arg1, (byte) 2);
            messageObtainMessage.what = 508;
            messageObtainMessage.arg1 = msg.arg1;
            messageObtainMessage.arg2 = msg.arg2;
            sendMessageDelayed(messageObtainMessage, 200L);
        }

        private void parseAmpInfo(Message msg) {
            byte[] bArr = (byte[]) msg.obj;
            if (bArr.length < 12) {
                return;
            }
            FragmentCUSPGMCAmp.this.mVolume = bArr[3];
            FragmentCUSPGMCAmp.this.mBass = bArr[4];
            FragmentCUSPGMCAmp.this.mTreble = bArr[5];
            FragmentCUSPGMCAmp.this.mLRBalance = bArr[6];
            FragmentCUSPGMCAmp.this.mFRBalance = bArr[7];
            FragmentCUSPGMCAmp.this.mLinkSpeed = bArr[8];
            FragmentCUSPGMCAmp.this.mBoseCenterpoint = (bArr[9] & 255) == 1;
            FragmentCUSPGMCAmp.this.mIsDriversField = (bArr[11] & 255) == 1;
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.M650.FragmentCUSPGMCAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentCUSPGMCAmp.TAG, "Thread run");
                    FragmentCUSPGMCAmp.this.registerReceiver();
                    FragmentCUSPGMCAmp.this.SendCmdLstToCanbus(new byte[]{-109, 2, 36, 0});
                    FragmentCUSPGMCAmp.this.mHandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_m650_gmc_amp, (ViewGroup) null, false);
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
        LoadCanSndSet();
        View viewFindViewById2 = view.findViewById(R.id.ImgBtnBrakePedalUp);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnTouchListener(this);
        }
        View viewFindViewById3 = view.findViewById(R.id.ImgBtnBrakePedalDown);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnTouchListener(this);
        }
        View viewFindViewById4 = view.findViewById(R.id.chkRadarSwitch);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(this);
        }
        View viewFindViewById5 = view.findViewById(R.id.chkAntiLock);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(this);
        }
        View viewFindViewById6 = view.findViewById(R.id.chkQingxiye);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(this);
        }
        if (this.mAirSupplierID == 11 && viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(0);
        }
        View viewFindViewById7 = view.findViewById(R.id.chkCleaningLiquidLow);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(this);
        }
        if (this.mAirSupplierID == 11 && viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(0);
        }
        View viewFindViewById8 = view.findViewById(R.id.ImgBtnJingzhiHuadong);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(this);
        }
        if (this.mAirSupplierID == 11 && viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(0);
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
        TextView textView3 = (TextView) view.findViewById(R.id.tvMid);
        this.mTvMid = textView3;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMiddle)));
        }
        TextView textView4 = (TextView) view.findViewById(R.id.tvTreble);
        this.mTvTreble = textView4;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble)));
        }
        TextView textView5 = (TextView) view.findViewById(R.id.tvSoundFieldFR);
        this.mTvSoundFieldFR = textView5;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance)));
        }
        TextView textView6 = (TextView) view.findViewById(R.id.tvSoundFieldLR);
        this.mTvSoundFieldLR = textView6;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance)));
        }
        TextView textView7 = (TextView) view.findViewById(R.id.tvSpeedLink);
        this.mTvCarSpeedLink = textView7;
        if (textView7 != null) {
            textView7.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView8 = (TextView) view.findViewById(R.id.tvBoseCenterpoint);
        this.mTvBoseCenterpoint = textView8;
        if (textView8 != null) {
            textView8.setText(getText(R.string.lb_off));
        }
        TextView textView9 = (TextView) view.findViewById(R.id.tvSurroundVolume);
        this.mTvSurroundVolume = textView9;
        if (textView9 != null) {
            if (this.mSurroundVolume) {
                textView9.setText(getText(R.string.lb_on));
            } else {
                textView9.setText(getText(R.string.lb_off));
            }
        }
        TextView textView10 = (TextView) view.findViewById(R.id.tvDriversSoundField);
        this.mTvDriversSoundField = textView10;
        if (textView10 != null) {
            if (this.mIsDriversField) {
                textView10.setText(getText(R.string.lb_on));
            } else {
                textView10.setText(getText(R.string.lb_off));
            }
        }
        TextView textView11 = (TextView) view.findViewById(R.id.tvRearSoundField);
        this.mTvRearSoundField = textView11;
        if (textView11 != null) {
            if (this.bRearSoundField) {
                textView11.setText(getText(R.string.lb_on));
            } else {
                textView11.setText(getText(R.string.lb_off));
            }
        }
        TextView textView12 = (TextView) view.findViewById(R.id.tvNormalSoundField);
        this.mTvNormalSoundField = textView12;
        if (textView12 != null) {
            if (this.bNormalSoundField) {
                textView12.setText(getText(R.string.lb_on));
            } else {
                textView12.setText(getText(R.string.lb_off));
            }
        }
        TextView textView13 = (TextView) view.findViewById(R.id.tvRearSeatAudio);
        this.mTvRearSeatAudio = textView13;
        if (textView13 != null) {
            if (this.bRearSeatAudio) {
                textView13.setText(getText(R.string.lb_on));
            } else {
                textView13.setText(getText(R.string.lb_off));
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
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass)));
        }
        TextView textView3 = this.mTvMid;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMiddle)));
        }
        TextView textView4 = this.mTvTreble;
        if (textView4 != null) {
            textView4.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble)));
        }
        TextView textView5 = this.mTvSoundFieldFR;
        if (textView5 != null) {
            textView5.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mFRBalance)));
        }
        TextView textView6 = this.mTvSoundFieldLR;
        if (textView6 != null) {
            textView6.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLRBalance)));
        }
        TextView textView7 = this.mTvCarSpeedLink;
        if (textView7 != null) {
            textView7.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mLinkSpeed)));
        }
        TextView textView8 = this.mTvBoseCenterpoint;
        if (textView8 != null) {
            if (this.mBoseCenterpoint) {
                textView8.setText(getText(R.string.lb_on));
            } else {
                textView8.setText(getText(R.string.lb_off));
            }
        }
        TextView textView9 = this.mTvSurroundVolume;
        if (textView9 != null) {
            if (this.mSurroundVolume) {
                textView9.setText(getText(R.string.lb_on));
            } else {
                textView9.setText(getText(R.string.lb_off));
            }
        }
        TextView textView10 = this.mTvDriversSoundField;
        if (textView10 != null) {
            if (this.mIsDriversField) {
                textView10.setText(getText(R.string.lb_on));
            } else {
                textView10.setText(getText(R.string.lb_off));
            }
        }
        TextView textView11 = this.mTvRearSoundField;
        if (textView11 != null) {
            if (this.bRearSoundField) {
                textView11.setText(getText(R.string.lb_on));
            } else {
                textView11.setText(getText(R.string.lb_off));
            }
        }
        TextView textView12 = this.mTvNormalSoundField;
        if (textView12 != null) {
            if (this.bNormalSoundField) {
                textView12.setText(getText(R.string.lb_on));
            } else {
                textView12.setText(getText(R.string.lb_off));
            }
        }
        TextView textView13 = this.mTvRearSeatAudio;
        if (textView13 != null) {
            if (this.bRearSeatAudio) {
                textView13.setText(getText(R.string.lb_on));
            } else {
                textView13.setText(getText(R.string.lb_off));
            }
        }
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkRadarSwitch);
        if (m_stBasicInfo.bRadarSwitch) {
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
        } else if (checkBox != null) {
            checkBox.setChecked(false);
        }
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkQingxiye);
        if (m_stBasicInfo.bQingxieye) {
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
        } else if (checkBox2 != null) {
            checkBox2.setChecked(false);
        }
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chkCleaningLiquidLow);
        if (m_stBasicInfo.bCleaningLiquidLow) {
            if (checkBox3 != null) {
                checkBox3.setChecked(true);
            }
        } else if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.ImgBtnJingzhiHuadong);
        if (m_stBasicInfo.bJingzhihuadong) {
            if (checkBox4 != null) {
                checkBox4.setChecked(true);
            }
        } else if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
    }

    public void sendGmcOldCarKey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-124, 2, (byte) (key & 255), keyState});
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int i;
        switch (v.getId()) {
            case R.id.ImgBtnBrakePedalDown /* -1609956227 */:
                i = 36;
                break;
            case R.id.ImgBtnBrakePedalUp /* -1609956226 */:
                i = 35;
                break;
            default:
                i = 0;
                break;
        }
        if (event.getAction() == 0) {
            this.mHandler.removeMessages(508);
            if (i > 0) {
                sendGmcOldCarKey(i, (byte) 1);
                Message messageObtainMessage = this.mHandler.obtainMessage();
                messageObtainMessage.what = 508;
                messageObtainMessage.arg1 = i;
                messageObtainMessage.arg2 = 1;
                this.mHandler.sendMessageDelayed(messageObtainMessage, 400L);
            }
        } else if (event.getAction() == 1) {
            this.mHandler.removeMessages(508);
            if (i > 0) {
                sendGmcOldCarKey(i, (byte) 0);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01df  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cf  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        byte[] bArr = {EventUtils.MCU_KEY_SPLIT_SCREEN, 2, 1, 0};
        int id = view.getId();
        switch (id) {
            case R.id.ImgBtnBrakePedalDown /* -1609956227 */:
                byte[] bArr2 = {-124, 2, 36, 1};
                SendCmdLstToCanbus(bArr2);
                bArr2[3] = 0;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.ImgBtnBrakePedalUp /* -1609956226 */:
                byte[] bArr3 = {-124, 2, 35, 1};
                SendCmdLstToCanbus(bArr3);
                bArr3[3] = 0;
                SendCmdLstToCanbus(bArr3);
                break;
            default:
                switch (id) {
                    case R.id.ImgBtnJingzhiHuadong /* -1609956215 */:
                        if (view instanceof CheckBox) {
                            CheckBox checkBox = (CheckBox) view;
                            checkBox.setChecked(!checkBox.isChecked());
                        }
                        byte[] bArr4 = {-124, 2, 41, 1};
                        SendCmdLstToCanbus(bArr4);
                        bArr4[3] = 0;
                        SendCmdLstToCanbus(bArr4);
                        break;
                    case R.id.btnChangeNextDriversSoundField /* -1609954941 */:
                    case R.id.btnChangePrevDriversSoundField /* -1609954886 */:
                        boolean z4 = !this.mIsDriversField;
                        this.mIsDriversField = z4;
                        if (z4) {
                            this.mSurroundVolume = false;
                            this.bRearSoundField = false;
                            this.bNormalSoundField = false;
                        } else {
                            this.mIsDriversField = true;
                        }
                        bArr[2] = 41;
                        bArr[3] = this.mIsDriversField ? (byte) 1 : (byte) 0;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextMid /* -1609954939 */:
                        int i = this.mMiddle + 1;
                        this.mMiddle = i;
                        if (i > 255) {
                            this.mMiddle = 255;
                        }
                        if (this.mAirSupplierID == 11 && this.mMiddle > 24) {
                            this.mMiddle = 24;
                        }
                        bArr[2] = 42;
                        bArr[3] = (byte) this.mMiddle;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangePrevMid /* -1609954884 */:
                        int i2 = this.mMiddle - 1;
                        this.mMiddle = i2;
                        if (i2 < 0) {
                            this.mMiddle = 0;
                        }
                        bArr[2] = 42;
                        bArr[3] = (byte) this.mMiddle;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.chkAntiLock /* -1609954272 */:
                        if (view instanceof CheckBox) {
                            CheckBox checkBox2 = (CheckBox) view;
                            checkBox2.setChecked(!checkBox2.isChecked());
                        }
                        byte[] bArr5 = {-124, 2, 38, 1};
                        SendCmdLstToCanbus(bArr5);
                        SystemClock.sleep(10L);
                        bArr5[3] = 0;
                        SendCmdLstToCanbus(bArr5);
                        break;
                    case R.id.chkCleaningLiquidLow /* -1609954247 */:
                        if (view instanceof CheckBox) {
                            CheckBox checkBox3 = (CheckBox) view;
                            checkBox3.setChecked(!checkBox3.isChecked());
                        }
                        byte[] bArr6 = {-124, 2, 40, 1};
                        SendCmdLstToCanbus(bArr6);
                        SystemClock.sleep(10L);
                        bArr6[3] = 0;
                        SendCmdLstToCanbus(bArr6);
                        break;
                    default:
                        switch (id) {
                            case R.id.btnChangeNextBass /* -1609954944 */:
                                int i3 = this.mBass + 1;
                                this.mBass = i3;
                                if (i3 > 255) {
                                    this.mBass = 255;
                                }
                                if (this.mAirSupplierID == 11 && this.mBass > 24) {
                                    this.mBass = 24;
                                }
                                bArr[2] = 34;
                                bArr[3] = (byte) this.mBass;
                                SendCmdLstToCanbus(bArr);
                                break;
                            default:
                                switch (id) {
                                    case R.id.btnChangeNextNormalSoundField /* -1609954937 */:
                                        z = !this.bNormalSoundField;
                                        this.bNormalSoundField = z;
                                        if (z) {
                                            this.mSurroundVolume = false;
                                            this.mIsDriversField = false;
                                            this.bRearSoundField = false;
                                        } else {
                                            this.bNormalSoundField = true;
                                        }
                                        bArr[2] = 44;
                                        bArr[3] = this.bNormalSoundField ? (byte) 1 : (byte) 0;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextRearSeatAudio /* -1609954936 */:
                                        boolean z5 = !this.bRearSeatAudio;
                                        this.bRearSeatAudio = z5;
                                        bArr[2] = 45;
                                        bArr[3] = z5 ? (byte) 1 : (byte) 0;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextRearSoundField /* -1609954935 */:
                                        z2 = !this.bRearSoundField;
                                        this.bRearSoundField = z2;
                                        if (z2) {
                                            this.mSurroundVolume = false;
                                            this.mIsDriversField = false;
                                            this.bNormalSoundField = false;
                                        } else {
                                            this.bRearSoundField = true;
                                        }
                                        bArr[2] = 43;
                                        bArr[3] = this.bRearSoundField ? (byte) 1 : (byte) 0;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                                        int i4 = this.mFRBalance + 1;
                                        this.mFRBalance = i4;
                                        if (i4 > 255) {
                                            this.mFRBalance = 255;
                                        }
                                        if (this.mAirSupplierID == 11 && this.mFRBalance > 24) {
                                            this.mFRBalance = 24;
                                        }
                                        bArr[2] = 37;
                                        bArr[3] = (byte) this.mFRBalance;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                                        int i5 = this.mLRBalance + 1;
                                        this.mLRBalance = i5;
                                        if (i5 > 255) {
                                            this.mLRBalance = 255;
                                        }
                                        if (this.mAirSupplierID == 11 && this.mLRBalance > 24) {
                                            this.mLRBalance = 24;
                                        }
                                        bArr[2] = 36;
                                        bArr[3] = (byte) this.mLRBalance;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                                        int i6 = this.mLinkSpeed + 1;
                                        this.mLinkSpeed = i6;
                                        if (i6 > 255) {
                                            this.mLinkSpeed = 255;
                                        }
                                        if (this.mAirSupplierID == 11 && this.mLinkSpeed > 24) {
                                            this.mLinkSpeed = 24;
                                        }
                                        bArr[2] = 38;
                                        bArr[3] = (byte) this.mLinkSpeed;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                                        z3 = !this.mSurroundVolume;
                                        this.mSurroundVolume = z3;
                                        if (z3) {
                                            this.mIsDriversField = false;
                                            this.bRearSoundField = false;
                                            this.bNormalSoundField = false;
                                        } else {
                                            this.mSurroundVolume = true;
                                        }
                                        bArr[2] = 40;
                                        bArr[3] = this.mSurroundVolume ? (byte) 1 : (byte) 0;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextTreble /* -1609954930 */:
                                        int i7 = this.mTreble + 1;
                                        this.mTreble = i7;
                                        if (i7 > 255) {
                                            this.mTreble = 255;
                                        }
                                        if (this.mAirSupplierID == 11 && this.mTreble > 24) {
                                            this.mTreble = 24;
                                        }
                                        bArr[2] = 35;
                                        bArr[3] = (byte) this.mTreble;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangeNextVolume /* -1609954929 */:
                                        this.mVolume++;
                                        if (this.mAirSupplierID == 11) {
                                            if (this.mVolume > 44) {
                                                this.mVolume = 44;
                                            }
                                        } else if (this.mVolume > 255) {
                                            this.mVolume = 255;
                                        }
                                        bArr[2] = 33;
                                        bArr[3] = (byte) this.mVolume;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnChangePrevBass /* -1609954889 */:
                                                int i8 = this.mBass - 1;
                                                this.mBass = i8;
                                                if (i8 < 0) {
                                                    this.mBass = 0;
                                                }
                                                bArr[2] = 34;
                                                bArr[3] = (byte) this.mBass;
                                                SendCmdLstToCanbus(bArr);
                                                break;
                                            case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.btnChangePrevNormalSoundField /* -1609954882 */:
                                                        z = !this.bNormalSoundField;
                                                        this.bNormalSoundField = z;
                                                        if (z) {
                                                            this.mSurroundVolume = false;
                                                            this.mIsDriversField = false;
                                                            this.bRearSoundField = false;
                                                        } else {
                                                            this.bNormalSoundField = true;
                                                        }
                                                        bArr[2] = 44;
                                                        bArr[3] = this.bNormalSoundField ? (byte) 1 : (byte) 0;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevRearSeatAudio /* -1609954881 */:
                                                        boolean z6 = !this.bRearSeatAudio;
                                                        this.bRearSeatAudio = z6;
                                                        bArr[2] = 45;
                                                        bArr[3] = z6 ? (byte) 1 : (byte) 0;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevRearSoundField /* -1609954880 */:
                                                        z2 = !this.bRearSoundField;
                                                        this.bRearSoundField = z2;
                                                        if (z2) {
                                                            this.mSurroundVolume = false;
                                                            this.mIsDriversField = false;
                                                            this.bNormalSoundField = false;
                                                        } else {
                                                            this.bRearSoundField = true;
                                                        }
                                                        bArr[2] = 43;
                                                        bArr[3] = this.bRearSoundField ? (byte) 1 : (byte) 0;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                                                        int i9 = this.mFRBalance - 1;
                                                        this.mFRBalance = i9;
                                                        if (i9 < 0) {
                                                            this.mFRBalance = 0;
                                                        }
                                                        bArr[2] = 37;
                                                        bArr[3] = (byte) this.mFRBalance;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                                                        int i10 = this.mLRBalance - 1;
                                                        this.mLRBalance = i10;
                                                        if (i10 < 0) {
                                                            this.mLRBalance = 0;
                                                        }
                                                        bArr[2] = 36;
                                                        bArr[3] = (byte) this.mLRBalance;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                                                        int i11 = this.mLinkSpeed - 1;
                                                        this.mLinkSpeed = i11;
                                                        if (i11 < 0) {
                                                            this.mLinkSpeed = 0;
                                                        }
                                                        bArr[2] = 38;
                                                        bArr[3] = (byte) this.mLinkSpeed;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                                                        z3 = !this.mSurroundVolume;
                                                        this.mSurroundVolume = z3;
                                                        if (z3) {
                                                            this.mIsDriversField = false;
                                                            this.bRearSoundField = false;
                                                            this.bNormalSoundField = false;
                                                        } else {
                                                            this.mSurroundVolume = true;
                                                        }
                                                        bArr[2] = 40;
                                                        bArr[3] = this.mSurroundVolume ? (byte) 1 : (byte) 0;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevTreble /* -1609954875 */:
                                                        int i12 = this.mTreble - 1;
                                                        this.mTreble = i12;
                                                        if (i12 < 0) {
                                                            this.mTreble = 0;
                                                        }
                                                        bArr[2] = 35;
                                                        bArr[3] = (byte) this.mTreble;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    case R.id.btnChangePrevVolume /* -1609954874 */:
                                                        int i13 = this.mVolume - 1;
                                                        this.mVolume = i13;
                                                        if (i13 < 0) {
                                                            this.mVolume = 0;
                                                        }
                                                        bArr[2] = 33;
                                                        bArr[3] = (byte) this.mVolume;
                                                        SendCmdLstToCanbus(bArr);
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.chkQingxiye /* -1609954191 */:
                                                                if (view instanceof CheckBox) {
                                                                    CheckBox checkBox4 = (CheckBox) view;
                                                                    checkBox4.setChecked(!checkBox4.isChecked());
                                                                }
                                                                byte[] bArr7 = {-124, 2, 39, 1};
                                                                SendCmdLstToCanbus(bArr7);
                                                                SystemClock.sleep(10L);
                                                                bArr7[3] = 0;
                                                                SendCmdLstToCanbus(bArr7);
                                                                break;
                                                            case R.id.chkRadarSwitch /* -1609954190 */:
                                                                if (view instanceof CheckBox) {
                                                                    CheckBox checkBox5 = (CheckBox) view;
                                                                    checkBox5.setChecked(!checkBox5.isChecked());
                                                                }
                                                                byte[] bArr8 = {-124, 2, 37, 1};
                                                                SendCmdLstToCanbus(bArr8);
                                                                SystemClock.sleep(10L);
                                                                bArr8[3] = 0;
                                                                SendCmdLstToCanbus(bArr8);
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                                boolean z7 = !this.mBoseCenterpoint;
                                this.mBoseCenterpoint = z7;
                                bArr[2] = 39;
                                bArr[3] = z7 ? (byte) 1 : (byte) 0;
                                SendCmdLstToCanbus(bArr);
                                break;
                        }
                        break;
                }
                break;
        }
        SaveCanSndSet();
        refreshAmpTextView();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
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
            Log.i(FragmentCUSPGMCAmp.TAG, "****action**** = " + action);
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentCUSPGMCAmp.this.mHandler.sendMessage(FragmentCUSPGMCAmp.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = M650CUSPCan.GetstBasicInfo();
    }

    public void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + this.mVolume);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + this.mLRBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + this.mFRBalance);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + this.mBass);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + this.mMiddle);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + this.mTreble);
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + this.mLinkSpeed);
            this.mProvider.updateRecord(SysProviderOpt.SET_SURROUND_SOUND_CAN, "" + (this.mSurroundVolume ? 1 : 0));
            this.mProvider.updateRecord(SysProviderOpt.SET_BOSE_CENTERPOINT_CAN, "" + (this.mBoseCenterpoint ? 1 : 0));
            this.mProvider.updateRecord(SysProviderOpt.SET_DRIVERS_FIELD_CAN, "" + (this.mIsDriversField ? 1 : 0));
            this.mProvider.updateRecord(SysProviderOpt.SET_REAR_SOUND_FIELD_CAN, "" + (this.bRearSoundField ? 1 : 0));
            this.mProvider.updateRecord(SysProviderOpt.SET_NORMAL_SOUND_FIELD_CAN, "" + (this.bNormalSoundField ? 1 : 0));
            this.mProvider.updateRecord(SysProviderOpt.SET_REAR_SEAT_AUDIO_CAN, "" + (this.bRearSeatAudio ? 1 : 0));
        }
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.mVolume = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            this.mLRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            this.mFRBalance = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            this.mBass = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            this.mMiddle = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            this.mTreble = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            this.mLinkSpeed = this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            this.mSurroundVolume = this.mProvider.getRecordBoolean(SysProviderOpt.SET_SURROUND_SOUND_CAN, false);
            this.mBoseCenterpoint = this.mProvider.getRecordBoolean(SysProviderOpt.SET_BOSE_CENTERPOINT_CAN, false);
            this.mIsDriversField = this.mProvider.getRecordBoolean(SysProviderOpt.SET_DRIVERS_FIELD_CAN, false);
            this.bRearSoundField = this.mProvider.getRecordBoolean(SysProviderOpt.SET_REAR_SOUND_FIELD_CAN, false);
            this.bNormalSoundField = this.mProvider.getRecordBoolean(SysProviderOpt.SET_NORMAL_SOUND_FIELD_CAN, false);
            this.bRearSeatAudio = this.mProvider.getRecordBoolean(SysProviderOpt.SET_REAR_SEAT_AUDIO_CAN, false);
        }
    }
}
