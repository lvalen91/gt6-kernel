package com.szchoiceway.canbus.Bentian;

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
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentHondaSiyuAmp extends FragmentCanBase implements View.OnClickListener {
    private static final int MSG_AMPLIFIER_INFO = 0;
    public static final String TAG = "FragmentHondaSiyuAmp";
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
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuAmp.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            parseAmpInfo(msg);
            FragmentHondaSiyuAmp.this.refreshAmpTextView();
        }

        private void parseAmpInfo(Message msg) {
            byte[] bArr = (byte[]) msg.obj;
            Log.i(FragmentHondaSiyuAmp.TAG, "parseAmpInfo: " + EventUtils.bytesToHexString(bArr));
            if (bArr.length < 8) {
                return;
            }
            if (FragmentHondaSiyuAmp.this.mAirSupplierID == 1) {
                FragmentHondaSiyuAmp.this.mVolume = bArr[3];
                Log.i(FragmentHondaSiyuAmp.TAG, "parseAmpInfo: mVolume = " + FragmentHondaSiyuAmp.this.mVolume);
                FragmentHondaSiyuAmp.this.mBass = bArr[8];
                FragmentHondaSiyuAmp.this.mTreble = bArr[6];
                FragmentHondaSiyuAmp.this.mMid = bArr[7];
                FragmentHondaSiyuAmp.this.mMegaBass = bArr[9];
                FragmentHondaSiyuAmp.this.mFRBalance = bArr[4];
                FragmentHondaSiyuAmp.this.mLRBalance = bArr[5];
                FragmentHondaSiyuAmp.this.mLinkSpeed = bArr[10];
                FragmentHondaSiyuAmp.this.mDts = bArr[11];
                if (FragmentHondaSiyuAmp.this.mProvider != null) {
                    FragmentHondaSiyuAmp.this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + FragmentHondaSiyuAmp.this.mVolume);
                    return;
                }
                return;
            }
            FragmentHondaSiyuAmp.this.mVolume = bArr[7];
            FragmentHondaSiyuAmp.this.mBass = (bArr[3] & 240) >> 4;
            FragmentHondaSiyuAmp.this.mTreble = bArr[3] & 15;
            FragmentHondaSiyuAmp.this.mMid = (bArr[4] & 240) >> 4;
            FragmentHondaSiyuAmp.this.mMegaBass = bArr[4] & 15;
            FragmentHondaSiyuAmp.this.mFRBalance = bArr[5] & 31;
            FragmentHondaSiyuAmp.this.mLRBalance = bArr[6] & 31;
            FragmentHondaSiyuAmp.this.mLinkSpeed = (bArr[5] & 192) >> 6;
            FragmentHondaSiyuAmp.this.mIsDriversField = (bArr[5] & 32) > 0;
            FragmentHondaSiyuAmp.this.mDts = (bArr[5] & 32) >> 5;
            FragmentHondaSiyuAmp.this.mBoseCenterpoint = (bArr[7] & 16) > 0;
            FragmentHondaSiyuAmp.this.mSurroundVolume = bArr[7] & 15;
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
        SendCmdLstToCanbus(new byte[]{-112, 2, 49, 0});
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaSiyuAmp.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentHondaSiyuAmp.TAG, "Thread run");
                    FragmentHondaSiyuAmp.this.registerReceiver();
                    FragmentHondaSiyuAmp.this.SendCmdLstToCanbus(new byte[]{-112, 2, 49, 0});
                }
            }).start();
            this.mInitVar = false;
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
        TextView textView = (TextView) view.findViewById(R.id.tvVolume);
        this.mTvVolume = textView;
        if (textView != null) {
            textView.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mVolume)));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tvBass);
        this.mTvBass = textView2;
        if (textView2 != null) {
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass - 6)));
        }
        TextView textView3 = (TextView) view.findViewById(R.id.tvTreble);
        this.mTvTreble = textView3;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble - 6)));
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
            int i2 = this.mLinkSpeed;
            if (i2 == 0) {
                textView6.setText(getText(R.string.lb_off));
            } else if (i2 == 1) {
                textView6.setText(getText(R.string.lbl_lo));
            } else if (i2 == 2) {
                textView6.setText(getText(R.string.lbl_mi));
            } else if (i2 == 3) {
                textView6.setText(getText(R.string.lbl_hi));
            }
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
        TextView textView10 = (TextView) view.findViewById(R.id.tvMid);
        this.mTvMid = textView10;
        if (textView10 != null) {
            textView10.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMid - 6)));
        }
        TextView textView11 = (TextView) view.findViewById(R.id.tvMegaBass);
        this.mTvMegaBass = textView11;
        if (textView11 != null) {
            textView11.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMegaBass - 6)));
        }
        TextView textView12 = (TextView) view.findViewById(R.id.tvDTS);
        this.mTvDTS = textView12;
        if (textView12 != null) {
            if (this.mDts == 1) {
                textView12.setText(getText(R.string.lb_on));
            } else {
                textView12.setText(getText(R.string.lb_off));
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
            textView2.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mBass - 6)));
        }
        TextView textView3 = this.mTvTreble;
        if (textView3 != null) {
            textView3.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mTreble - 6)));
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
            int i = this.mLinkSpeed;
            if (i == 0) {
                textView6.setText(getText(R.string.lb_off));
            } else if (i == 1) {
                textView6.setText(getText(R.string.lbl_lo));
            } else if (i == 2) {
                textView6.setText(getText(R.string.lbl_mi));
            } else if (i == 3) {
                textView6.setText(getText(R.string.lbl_hi));
            }
            TextView textView7 = (TextView) this.mView.findViewById(R.id.tvMid);
            this.mTvMid = textView7;
            if (textView7 != null) {
                textView7.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMid - 6)));
            }
            TextView textView8 = (TextView) this.mView.findViewById(R.id.tvMegaBass);
            this.mTvMegaBass = textView8;
            if (textView8 != null) {
                textView8.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mMegaBass - 6)));
            }
            TextView textView9 = (TextView) this.mView.findViewById(R.id.tvDTS);
            this.mTvDTS = textView9;
            if (textView9 != null) {
                if (this.mDts == 1) {
                    textView9.setText(getText(R.string.lb_on));
                } else {
                    textView9.setText(getText(R.string.lb_off));
                }
            }
        }
        TextView textView10 = this.mTvBoseCenterpoint;
        if (textView10 != null) {
            if (this.mBoseCenterpoint) {
                textView10.setText(getText(R.string.lb_on));
                if (this.mCarType == 337) {
                    this.mViewSurroundVolume.setVisibility(8);
                } else {
                    this.mViewSurroundVolume.setVisibility(0);
                }
            } else {
                textView10.setText(getText(R.string.lb_off));
                this.mViewSurroundVolume.setVisibility(8);
            }
        }
        TextView textView11 = this.mTvSurroundVolume;
        if (textView11 != null) {
            textView11.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(this.mSurroundVolume)));
        }
        TextView textView12 = this.mTvDriversSoundField;
        if (textView12 != null) {
            if (this.mIsDriversField) {
                textView12.setText(getText(R.string.lb_on));
            } else {
                textView12.setText(getText(R.string.lb_off));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr = {-124, 2, 1, 0};
        int id = v.getId();
        switch (id) {
            case R.id.btnChangeNextBass /* -1609954944 */:
                if (this.mAirSupplierID == 1) {
                    bArr[2] = 5;
                } else {
                    bArr[2] = 4;
                }
                int i = this.mBass;
                if (i + 1 >= 12) {
                    bArr[3] = 12;
                } else {
                    bArr[3] = (byte) (i + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextBoseCenterpoint /* -1609954943 */:
                bArr[2] = 16;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextDTS /* -1609954942 */:
                if (this.mAirSupplierID == 1) {
                    bArr[2] = 8;
                } else {
                    bArr[2] = 13;
                }
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextDriversSoundField /* -1609954941 */:
                bArr[2] = 15;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextMegaBass /* -1609954940 */:
                if (this.mAirSupplierID == 1) {
                    bArr[2] = 6;
                } else {
                    bArr[2] = 12;
                }
                int i2 = this.mMegaBass;
                if (i2 + 1 >= 12) {
                    bArr[3] = 12;
                } else {
                    bArr[3] = (byte) (i2 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.btnChangeNextMid /* -1609954939 */:
                if (this.mAirSupplierID == 1) {
                    bArr[2] = 4;
                } else {
                    bArr[2] = 6;
                }
                int i3 = this.mMid;
                if (i3 + 1 >= 12) {
                    bArr[3] = 12;
                } else {
                    bArr[3] = (byte) (i3 + 1);
                }
                SendCmdLstToCanbus(bArr);
                break;
            default:
                switch (id) {
                    case R.id.btnChangeNextSoundFieldFR /* -1609954934 */:
                        bArr[2] = 1;
                        int i4 = this.mFRBalance;
                        if (i4 + 1 >= 18) {
                            bArr[3] = 18;
                        } else {
                            bArr[3] = (byte) (i4 + 1);
                        }
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextSoundFieldLR /* -1609954933 */:
                        bArr[2] = 2;
                        int i5 = this.mLRBalance;
                        if (i5 + 1 >= 18) {
                            bArr[3] = 18;
                        } else {
                            bArr[3] = (byte) (i5 + 1);
                        }
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextSpeedLink /* -1609954932 */:
                        if (this.mAirSupplierID == 1) {
                            bArr[2] = 7;
                        } else {
                            bArr[2] = 14;
                        }
                        int i6 = this.mLinkSpeed;
                        if (i6 + 1 >= 3) {
                            bArr[3] = 3;
                        } else {
                            bArr[3] = (byte) (i6 + 1);
                        }
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextSurroundVolume /* -1609954931 */:
                        bArr[2] = 13;
                        bArr[3] = 1;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextTreble /* -1609954930 */:
                        if (this.mAirSupplierID == 1) {
                            bArr[2] = 3;
                        } else {
                            bArr[2] = 5;
                        }
                        int i7 = this.mTreble;
                        if (i7 + 1 >= 12) {
                            bArr[3] = 12;
                        } else {
                            bArr[3] = (byte) (i7 + 1);
                        }
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.btnChangeNextVolume /* -1609954929 */:
                        if (this.mAirSupplierID == 1) {
                            bArr[2] = 9;
                            int i8 = this.mVolume;
                            if (i8 + 1 >= 40) {
                                bArr[3] = 40;
                            } else {
                                bArr[3] = (byte) (i8 + 1);
                            }
                            SendCmdLstToCanbus(bArr);
                        } else {
                            bArr[2] = 7;
                            int i9 = this.mVolume;
                            if (i9 + 1 >= 40) {
                                bArr[3] = 40;
                            } else {
                                bArr[3] = (byte) (i9 + 1);
                            }
                            SendCmdLstToCanbus(bArr);
                        }
                        break;
                    default:
                        switch (id) {
                            case R.id.btnChangePrevBass /* -1609954889 */:
                                if (this.mAirSupplierID == 1) {
                                    bArr[2] = 5;
                                } else {
                                    bArr[2] = 4;
                                }
                                int i10 = this.mBass;
                                if (i10 - 1 <= 0) {
                                    bArr[3] = 0;
                                } else {
                                    bArr[3] = (byte) (i10 - 1);
                                }
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.btnChangePrevBoseCenterpoint /* -1609954888 */:
                                bArr[2] = 16;
                                bArr[3] = 0;
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.btnChangePrevDTS /* -1609954887 */:
                                if (this.mAirSupplierID == 1) {
                                    bArr[2] = 8;
                                } else {
                                    bArr[2] = 13;
                                }
                                bArr[3] = 0;
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.btnChangePrevDriversSoundField /* -1609954886 */:
                                bArr[2] = 15;
                                bArr[3] = 0;
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.btnChangePrevMegabass /* -1609954885 */:
                                if (this.mAirSupplierID == 1) {
                                    bArr[2] = 6;
                                } else {
                                    bArr[2] = 12;
                                }
                                int i11 = this.mMegaBass;
                                if (i11 - 1 <= 0) {
                                    bArr[3] = 0;
                                } else {
                                    bArr[3] = (byte) (i11 - 1);
                                }
                                SendCmdLstToCanbus(bArr);
                                break;
                            case R.id.btnChangePrevMid /* -1609954884 */:
                                if (this.mAirSupplierID == 1) {
                                    bArr[2] = 4;
                                } else {
                                    bArr[2] = 6;
                                }
                                int i12 = this.mMid;
                                if (i12 - 1 <= 0) {
                                    bArr[3] = 0;
                                } else {
                                    bArr[3] = (byte) (i12 - 1);
                                }
                                SendCmdLstToCanbus(bArr);
                                break;
                            default:
                                switch (id) {
                                    case R.id.btnChangePrevSoundFieldFR /* -1609954879 */:
                                        bArr[2] = 1;
                                        int i13 = this.mFRBalance;
                                        if (i13 - 1 <= 0) {
                                            bArr[3] = 0;
                                        } else {
                                            bArr[3] = (byte) (i13 - 1);
                                        }
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangePrevSoundFieldLR /* -1609954878 */:
                                        bArr[2] = 2;
                                        int i14 = this.mLRBalance;
                                        if (i14 - 1 <= 0) {
                                            bArr[3] = 0;
                                        } else {
                                            bArr[3] = (byte) (i14 - 1);
                                        }
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangePrevSpeedLink /* -1609954877 */:
                                        if (this.mAirSupplierID == 1) {
                                            bArr[2] = 7;
                                        } else {
                                            bArr[2] = 14;
                                        }
                                        int i15 = this.mLinkSpeed;
                                        if (i15 - 1 <= 0) {
                                            bArr[3] = 0;
                                        } else {
                                            bArr[3] = (byte) (i15 - 1);
                                        }
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangePrevSurroundVolume /* -1609954876 */:
                                        bArr[2] = 13;
                                        bArr[3] = 0;
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangePrevTreble /* -1609954875 */:
                                        if (this.mAirSupplierID == 1) {
                                            bArr[2] = 3;
                                        } else {
                                            bArr[2] = 5;
                                        }
                                        int i16 = this.mTreble;
                                        if (i16 - 1 <= 0) {
                                            bArr[3] = 0;
                                        } else {
                                            bArr[3] = (byte) (i16 - 1);
                                        }
                                        SendCmdLstToCanbus(bArr);
                                        break;
                                    case R.id.btnChangePrevVolume /* -1609954874 */:
                                        if (this.mAirSupplierID == 1) {
                                            bArr[2] = 9;
                                            int i17 = this.mVolume;
                                            if (i17 - 1 <= 0) {
                                                bArr[3] = 0;
                                            } else {
                                                bArr[3] = (byte) (i17 - 1);
                                            }
                                            SendCmdLstToCanbus(bArr);
                                        } else {
                                            bArr[2] = 7;
                                            int i18 = this.mVolume;
                                            if (i18 - 1 <= 0) {
                                                bArr[3] = 0;
                                            } else {
                                                bArr[3] = (byte) (i18 - 1);
                                            }
                                            SendCmdLstToCanbus(bArr);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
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
            Log.i(FragmentHondaSiyuAmp.TAG, "****action**** = " + action);
            if (action.equals(EventUtils.CAR_AMPLIFIER_EVT)) {
                Log.i(FragmentHondaSiyuAmp.TAG, "****CAR_AMPLIFIER_EVT_TRA****");
                FragmentHondaSiyuAmp.this.mHandler.sendMessage(FragmentHondaSiyuAmp.this.mHandler.obtainMessage(0, intent.getByteArrayExtra(EventUtils.CAR_AMPLIFIER_EVT_TRA)));
            }
        }
    }
}
