package com.szchoiceway.canbus.carair;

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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordCarAirTpms extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentFordCarAirTpms";
    private View mView = null;
    private TPMSReceiver mModule = new TPMSReceiver();
    private TextView mtvLeftFrontInfor = null;
    private TextView mtvLeftRearInfor = null;
    private TextView mtvRightFrontInfor = null;
    private TextView mtvRightRearInfor = null;
    private TextView mTvLeftFrontPressure = null;
    private TextView mTvLeftRearPressure = null;
    private TextView mTvRightFrontPressure = null;
    private TextView mTvRightRearPressure = null;
    private Button mBtnLeftFrontPressure = null;
    private Button mBtnLeftRearPressure = null;
    private Button mBtnRightFrontPressure = null;
    private Button mBtnRightRearPressure = null;
    private ImageView mvwLeftFrontState = null;
    private ImageView mvwRightFrontState = null;
    private ImageView mvwLeftRearState = null;
    private ImageView mvwRightRearState = null;
    private TextView mTvPressureUnit = null;
    private TextView mTvMaxPressure = null;
    private TextView mTvMinPressure = null;
    private byte[] mTPMSData = new byte[8];
    private int mCurMode = 0;
    private RelativeLayout mlytTPMSInfor = null;
    private RelativeLayout mlytTPMSPair = null;
    private RelativeLayout mlytTPMSSet = null;
    private int[] mPairIdxLst = new int[4];
    private int mCurPairIdx = -1;
    private int mSetMinPressure = 0;
    private int mSetMaxPressure = 0;
    private int mSetUnit = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.carair.FragmentFordCarAirTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentFordCarAirTpms.this.refreshTPMSData();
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
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_carair_tpms, (ViewGroup) null, false);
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
        this.mtvLeftFrontInfor = (TextView) view.findViewById(R.id.tvLeftFrontInfor);
        this.mtvLeftRearInfor = (TextView) view.findViewById(R.id.tvLeftRearInfor);
        this.mtvRightFrontInfor = (TextView) view.findViewById(R.id.tvRightFrontInfor);
        this.mtvRightRearInfor = (TextView) view.findViewById(R.id.tvRightRearInfor);
        this.mTvLeftFrontPressure = (TextView) view.findViewById(R.id.tvLeftFrontPressure);
        this.mTvLeftRearPressure = (TextView) view.findViewById(R.id.tvLeftRearPressure);
        this.mTvRightFrontPressure = (TextView) view.findViewById(R.id.tvRightFrontPressure);
        this.mTvRightRearPressure = (TextView) view.findViewById(R.id.tvRightRearPressure);
        this.mBtnLeftFrontPressure = (Button) view.findViewById(R.id.btnLeftFrontPressure);
        this.mBtnLeftRearPressure = (Button) view.findViewById(R.id.btnLeftRearPressure);
        this.mBtnRightFrontPressure = (Button) view.findViewById(R.id.btnRightFrontPressure);
        this.mBtnRightRearPressure = (Button) view.findViewById(R.id.btnRightRearPressure);
        this.mTvPressureUnit = (TextView) view.findViewById(R.id.TvPressureUnit);
        this.mTvMaxPressure = (TextView) view.findViewById(R.id.TvMaxPressure);
        this.mTvMinPressure = (TextView) view.findViewById(R.id.TvMinPressure);
        this.mvwLeftFrontState = (ImageView) view.findViewById(R.id.vwLeftFrontState);
        this.mvwRightFrontState = (ImageView) view.findViewById(R.id.vwRightFrontState);
        this.mvwLeftRearState = (ImageView) view.findViewById(R.id.vwLeftRearState);
        this.mvwRightRearState = (ImageView) view.findViewById(R.id.vwRightRearState);
        this.mlytTPMSInfor = (RelativeLayout) view.findViewById(R.id.lytTPMSInfor);
        this.mlytTPMSPair = (RelativeLayout) view.findViewById(R.id.lytTPMSPair);
        this.mlytTPMSSet = (RelativeLayout) view.findViewById(R.id.lytTPMSSet);
        int[] iArr = {R.id.btnTpmsInfo, R.id.btnTpmsPair, R.id.btnTpmsSet, R.id.btnLeftFrontPressure, R.id.btnLeftRearPressure, R.id.btnRightFrontPressure, R.id.btnRightRearPressure, R.id.BtnPresUnitLeft, R.id.BtnPresUnitRight, R.id.BtnMaxPresSub, R.id.BtnMaxPresAdd, R.id.BtnMinPresSub, R.id.BtnMinPresAdd};
        for (int i = 0; i < 13; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        loadPairList();
        this.mSetMinPressure = EventUtils.CARTYPE_K5_HI;
        this.mSetMaxPressure = 380;
        this.mSetUnit = 0;
        this.mSetMinPressure = this.mProvider.getRecordInteger(SysProviderOpt.TPMS_SET_MIN_PRE, this.mSetMinPressure);
        this.mSetMaxPressure = this.mProvider.getRecordInteger(SysProviderOpt.TPMS_SET_MAX_PRE, this.mSetMaxPressure);
        this.mSetUnit = this.mProvider.getRecordInteger(SysProviderOpt.TPMS_SET_PRE_UNIT, this.mSetUnit);
        byte[] tPMSData = this.mApp.getTPMSData();
        byte[] bArr = this.mTPMSData;
        ArrayCopyUtil.arraycopy(tPMSData, 0, bArr, 0, Math.min(tPMSData.length, bArr.length));
        refreshTPMSData();
    }

    private void loadPairList() {
        String recordValue = this.mProvider.getRecordValue(SysProviderOpt.TPMS_PAIR_LIST);
        if (recordValue == null || recordValue.length() == 0) {
            recordValue = "0,1,2,3";
        }
        int[] iArr = this.mPairIdxLst;
        iArr[0] = 0;
        iArr[1] = 1;
        iArr[2] = 2;
        iArr[3] = 3;
        String[] strArrSplit = recordValue.split(",");
        boolean[] zArr = {false, false, false, false};
        if (strArrSplit.length == 4) {
            for (int i = 0; i < 4; i++) {
                this.mPairIdxLst[i] = Integer.valueOf(strArrSplit[i]).intValue();
                zArr[this.mPairIdxLst[i]] = true;
            }
        }
        if (!zArr[0] || !zArr[1] || !zArr[2] || !zArr[3]) {
            int[] iArr2 = this.mPairIdxLst;
            iArr2[0] = 0;
            iArr2[1] = 1;
            iArr2[2] = 2;
            iArr2[3] = 3;
            savaPairList();
        }
        if (this.mCarType == 7 || this.mCarType == 8) {
            savaPairList();
        }
    }

    private void savaPairList() {
        String str = this.mPairIdxLst[0] + "," + this.mPairIdxLst[1] + "," + this.mPairIdxLst[2] + "," + this.mPairIdxLst[3];
        if (this.mCarType == 7 || this.mCarType == 8) {
            str = "0,1,2,3";
        }
        Log.i(TAG, "savaPairList strPair = " + str);
        this.mProvider.updateRecord(SysProviderOpt.TPMS_PAIR_LIST, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTPMSData() {
        Button button;
        boolean z;
        RelativeLayout relativeLayout;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        RelativeLayout relativeLayout2 = this.mlytTPMSInfor;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.mlytTPMSPair;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.mlytTPMSSet;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        int i = this.mCurMode;
        boolean z2 = true;
        if (i == 0) {
            RelativeLayout relativeLayout5 = this.mlytTPMSInfor;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(0);
            }
        } else if (i == 1) {
            RelativeLayout relativeLayout6 = this.mlytTPMSPair;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(0);
            }
        } else if (i == 2 && (relativeLayout = this.mlytTPMSSet) != null) {
            relativeLayout.setVisibility(0);
        }
        byte[] bArr = this.mTPMSData;
        if (bArr == null || bArr.length < 8) {
            return;
        }
        int[] iArr = {0, 0, 0, 0};
        iArr[0] = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        iArr[1] = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        iArr[2] = ((bArr[4] & 255) << 8) | (bArr[5] & 255);
        iArr[3] = (bArr[7] & 255) | ((bArr[6] & 255) << 8);
        int i2 = this.mCurMode;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    TextView textView = this.mTvPressureUnit;
                    if (textView != null) {
                        int i3 = this.mSetUnit;
                        if (i3 == 0) {
                            textView.setText("kpa");
                        } else if (i3 == 1) {
                            textView.setText("bar");
                        } else if (i3 == 2) {
                            textView.setText("PSI");
                        } else {
                            textView.setText("kpa");
                        }
                    }
                    TextView textView2 = this.mTvMaxPressure;
                    if (textView2 != null) {
                        textView2.setText(getUnit(this.mSetMaxPressure));
                    }
                    TextView textView3 = this.mTvMinPressure;
                    if (textView3 != null) {
                        textView3.setText(getUnit(this.mSetMinPressure));
                        return;
                    }
                    return;
                }
                return;
            }
            Button button2 = this.mBtnLeftFrontPressure;
            if (button2 != null) {
                button2.setText(getString(R.string.lbl_front_left));
            }
            Button button3 = this.mBtnLeftRearPressure;
            if (button3 != null) {
                button3.setText(getString(R.string.lbl_rear_left));
            }
            Button button4 = this.mBtnRightFrontPressure;
            if (button4 != null) {
                button4.setText(getString(R.string.lbl_front_right));
            }
            Button button5 = this.mBtnRightRearPressure;
            if (button5 != null) {
                button5.setText(getString(R.string.lbl_rear_right));
            }
            int i4 = this.mCurPairIdx;
            if (i4 == 0) {
                Button button6 = this.mBtnLeftFrontPressure;
                if (button6 != null) {
                    button6.setText(getUnit(iArr[this.mPairIdxLst[0]]));
                    return;
                }
                return;
            }
            if (i4 == 1) {
                Button button7 = this.mBtnLeftRearPressure;
                if (button7 != null) {
                    button7.setText(getUnit(iArr[this.mPairIdxLst[1]]));
                    return;
                }
                return;
            }
            if (i4 != 2) {
                if (i4 == 3 && (button = this.mBtnRightRearPressure) != null) {
                    button.setText(getUnit(iArr[this.mPairIdxLst[3]]));
                    return;
                }
                return;
            }
            Button button8 = this.mBtnRightFrontPressure;
            if (button8 != null) {
                button8.setText(getUnit(iArr[this.mPairIdxLst[2]]));
                return;
            }
            return;
        }
        TextView textView4 = this.mTvLeftFrontPressure;
        if (textView4 != null) {
            if (iArr[0] == 0) {
                textView4.setText(getEmtpyUnit());
            } else {
                textView4.setText(getUnit(iArr[this.mPairIdxLst[0]]));
            }
        }
        TextView textView5 = this.mtvLeftFrontInfor;
        if (textView5 != null) {
            int[] iArr2 = this.mPairIdxLst;
            if (iArr[iArr2[0]] <= 0) {
                textView5.setText("");
                ImageView imageView = this.mvwLeftFrontState;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.zuoqian_tire_n);
                }
            } else {
                if (iArr[iArr2[0]] > this.mSetMaxPressure) {
                    textView5.setText(getString(R.string.lbl_pressure_hi));
                    ImageView imageView2 = this.mvwLeftFrontState;
                    if (imageView2 != null) {
                        imageView2.setBackgroundResource(R.drawable.zuoqian_tire_d);
                    }
                } else if (iArr[iArr2[0]] < this.mSetMinPressure) {
                    textView5.setText(getString(R.string.lbl_pressure_lo));
                    ImageView imageView3 = this.mvwLeftFrontState;
                    if (imageView3 != null) {
                        imageView3.setBackgroundResource(R.drawable.zuoqian_tire_d);
                    }
                } else {
                    textView5.setText(getString(R.string.lbl_pressure_ok));
                    ImageView imageView4 = this.mvwLeftFrontState;
                    if (imageView4 != null) {
                        imageView4.setBackgroundResource(R.drawable.zuoqian_tire_n);
                    }
                }
                z = true;
            }
            z = false;
        } else {
            z = false;
        }
        TextView textView6 = this.mTvLeftRearPressure;
        if (textView6 != null) {
            int[] iArr3 = this.mPairIdxLst;
            if (iArr[iArr3[1]] == 0) {
                textView6.setText(getEmtpyUnit());
            } else {
                textView6.setText(getUnit(iArr[iArr3[1]]));
            }
        }
        TextView textView7 = this.mtvLeftRearInfor;
        if (textView7 != null) {
            int[] iArr4 = this.mPairIdxLst;
            if (iArr[iArr4[1]] <= 0) {
                textView7.setText("");
                ImageView imageView5 = this.mvwLeftRearState;
                if (imageView5 != null) {
                    imageView5.setBackgroundResource(R.drawable.zuohou_tire_n);
                }
            } else {
                if (iArr[iArr4[1]] > this.mSetMaxPressure) {
                    textView7.setText(getString(R.string.lbl_pressure_hi));
                    ImageView imageView6 = this.mvwLeftRearState;
                    if (imageView6 != null) {
                        imageView6.setBackgroundResource(R.drawable.zuohou_tire_d);
                    }
                } else if (iArr[iArr4[1]] < this.mSetMinPressure) {
                    textView7.setText(getString(R.string.lbl_pressure_lo));
                    ImageView imageView7 = this.mvwLeftRearState;
                    if (imageView7 != null) {
                        imageView7.setBackgroundResource(R.drawable.zuohou_tire_d);
                    }
                } else {
                    textView7.setText(getString(R.string.lbl_pressure_ok));
                    ImageView imageView8 = this.mvwLeftRearState;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.zuohou_tire_n);
                    }
                }
                z = true;
            }
        }
        TextView textView8 = this.mTvRightFrontPressure;
        if (textView8 != null) {
            int[] iArr5 = this.mPairIdxLst;
            if (iArr[iArr5[2]] == 0) {
                textView8.setText(getEmtpyUnit());
            } else {
                textView8.setText(getUnit(iArr[iArr5[2]]));
            }
        }
        TextView textView9 = this.mtvRightFrontInfor;
        if (textView9 != null) {
            int[] iArr6 = this.mPairIdxLst;
            if (iArr[iArr6[2]] <= 0) {
                textView9.setText("");
                ImageView imageView9 = this.mvwRightFrontState;
                if (imageView9 != null) {
                    imageView9.setBackgroundResource(R.drawable.youqian_tire_n);
                }
            } else {
                if (iArr[iArr6[2]] > this.mSetMaxPressure) {
                    textView9.setText(getString(R.string.lbl_pressure_hi));
                    ImageView imageView10 = this.mvwRightFrontState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youqian_tire_d);
                    }
                } else if (iArr[iArr6[2]] < this.mSetMinPressure) {
                    textView9.setText(getString(R.string.lbl_pressure_lo));
                    ImageView imageView11 = this.mvwRightFrontState;
                    if (imageView11 != null) {
                        imageView11.setBackgroundResource(R.drawable.youqian_tire_d);
                    }
                } else {
                    textView9.setText(getString(R.string.lbl_pressure_ok));
                    ImageView imageView12 = this.mvwRightFrontState;
                    if (imageView12 != null) {
                        imageView12.setBackgroundResource(R.drawable.youqian_tire_n);
                    }
                }
                z = true;
            }
        }
        TextView textView10 = this.mTvRightRearPressure;
        if (textView10 != null) {
            int[] iArr7 = this.mPairIdxLst;
            if (iArr[iArr7[3]] == 0) {
                textView10.setText(getEmtpyUnit());
            } else {
                textView10.setText(getUnit(iArr[iArr7[3]]));
            }
        }
        TextView textView11 = this.mtvRightRearInfor;
        if (textView11 != null) {
            int[] iArr8 = this.mPairIdxLst;
            if (iArr[iArr8[3]] <= 0) {
                textView11.setText("");
                ImageView imageView13 = this.mvwRightRearState;
                if (imageView13 != null) {
                    imageView13.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            } else if (iArr[iArr8[3]] > this.mSetMaxPressure) {
                textView11.setText(getString(R.string.lbl_pressure_hi));
                ImageView imageView14 = this.mvwRightRearState;
                if (imageView14 != null) {
                    imageView14.setBackgroundResource(R.drawable.youhou_tire_d);
                }
            } else if (iArr[iArr8[3]] < this.mSetMinPressure) {
                textView11.setText(getString(R.string.lbl_pressure_lo));
                ImageView imageView15 = this.mvwRightRearState;
                if (imageView15 != null) {
                    imageView15.setBackgroundResource(R.drawable.youhou_tire_d);
                }
            } else {
                textView11.setText(getString(R.string.lbl_pressure_ok));
                ImageView imageView16 = this.mvwRightRearState;
                if (imageView16 != null) {
                    imageView16.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            z2 = z;
        } else {
            z2 = z;
        }
        ImageView imageView17 = (ImageView) this.mView.findViewById(R.id.vwWarningIcon);
        if (imageView17 != null) {
            imageView17.setVisibility(z2 ? 0 : 8);
        }
    }

    private String getUnit(int pressure) {
        if (pressure == 0) {
            return getEmtpyUnit();
        }
        int i = this.mSetUnit;
        if (i == 0) {
            return pressure + " kpa";
        }
        if (i != 1) {
            return i != 2 ? pressure + " kpa" : ((int) (pressure * 0.1450377f)) + " PSI";
        }
        return String.format(Locale.CHINA, "%.2f bar", Double.valueOf(pressure / 100.0f));
    }

    private String getEmtpyUnit() {
        int i = this.mSetUnit;
        if (i != 1) {
            return i != 2 ? "--- kpa" : "--- PSI";
        }
        return "--- bar";
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_TPMS_DATA_EVT);
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class TPMSReceiver extends BroadcastReceiver {
        TPMSReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            if (!intent.getAction().equals(EventUtils.CAN_TPMS_DATA_EVT) || (byteArrayExtra = intent.getByteArrayExtra(EventUtils.CAN_TPMS_DATA)) == null || byteArrayExtra.length < 10) {
                return;
            }
            ArrayCopyUtil.arraycopy(byteArrayExtra, 2, FragmentFordCarAirTpms.this.mTPMSData, 0, FragmentFordCarAirTpms.this.mTPMSData.length);
            FragmentFordCarAirTpms.this.mhandler.sendEmptyMessage(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnMaxPresAdd /* -1609957323 */:
                int i = this.mSetMaxPressure + 10;
                this.mSetMaxPressure = i;
                if (i > 480) {
                    this.mSetMaxPressure = 480;
                }
                int i2 = this.mSetMaxPressure;
                int i3 = this.mSetMinPressure;
                if (i2 < i3) {
                    this.mSetMaxPressure = i3 + 10;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_MAX_PRE, "" + this.mSetMaxPressure);
                refreshTPMSData();
                break;
            case R.id.BtnMaxPresSub /* -1609957322 */:
                int i4 = this.mSetMaxPressure - 10;
                this.mSetMaxPressure = i4;
                if (i4 < 120) {
                    this.mSetMaxPressure = 120;
                }
                int i5 = this.mSetMaxPressure;
                int i6 = this.mSetMinPressure;
                if (i5 < i6) {
                    this.mSetMaxPressure = i6 + 10;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_MAX_PRE, "" + this.mSetMaxPressure);
                refreshTPMSData();
                break;
            case R.id.BtnMinPresAdd /* -1609957321 */:
                int i7 = this.mSetMinPressure + 10;
                this.mSetMinPressure = i7;
                if (i7 > 470) {
                    this.mSetMinPressure = 470;
                }
                int i8 = this.mSetMinPressure;
                int i9 = this.mSetMaxPressure;
                if (i8 >= i9) {
                    this.mSetMinPressure = i9 - 10;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_MIN_PRE, "" + this.mSetMinPressure);
                refreshTPMSData();
                break;
            case R.id.BtnMinPresSub /* -1609957320 */:
                int i10 = this.mSetMinPressure - 10;
                this.mSetMinPressure = i10;
                if (i10 < 120) {
                    this.mSetMinPressure = 120;
                }
                int i11 = this.mSetMinPressure;
                int i12 = this.mSetMaxPressure;
                if (i11 >= i12) {
                    this.mSetMinPressure = i12 - 10;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_MIN_PRE, "" + this.mSetMinPressure);
                refreshTPMSData();
                break;
            case R.id.BtnPresUnitLeft /* -1609956844 */:
                int i13 = this.mSetUnit;
                if (i13 > 0) {
                    this.mSetUnit = i13 - 1;
                } else {
                    this.mSetUnit = 2;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_PRE_UNIT, "" + this.mSetUnit);
                refreshTPMSData();
                break;
            case R.id.BtnPresUnitRight /* -1609956843 */:
                int i14 = this.mSetUnit;
                if (i14 < 2) {
                    this.mSetUnit = i14 + 1;
                } else {
                    this.mSetUnit = 0;
                }
                this.mProvider.updateRecord(SysProviderOpt.TPMS_SET_PRE_UNIT, "" + this.mSetUnit);
                refreshTPMSData();
                break;
            case R.id.btnLeftFrontPressure /* -1609954738 */:
                int i15 = this.mCurPairIdx;
                if (i15 == 0) {
                    this.mCurPairIdx = -1;
                } else if (i15 >= 0) {
                    int[] iArr = this.mPairIdxLst;
                    int i16 = iArr[i15];
                    iArr[i15] = iArr[0];
                    iArr[0] = i16;
                    this.mCurPairIdx = -1;
                    savaPairList();
                } else {
                    this.mCurPairIdx = 0;
                }
                refreshTPMSData();
                break;
            case R.id.btnLeftRearPressure /* -1609954737 */:
                int i17 = this.mCurPairIdx;
                if (i17 == 1) {
                    this.mCurPairIdx = -1;
                } else if (i17 >= 0) {
                    int[] iArr2 = this.mPairIdxLst;
                    int i18 = iArr2[i17];
                    iArr2[i17] = iArr2[1];
                    iArr2[1] = i18;
                    this.mCurPairIdx = -1;
                    savaPairList();
                } else {
                    this.mCurPairIdx = 1;
                }
                refreshTPMSData();
                break;
            case R.id.btnRightFrontPressure /* -1609954478 */:
                int i19 = this.mCurPairIdx;
                if (i19 == 2) {
                    this.mCurPairIdx = -1;
                } else if (i19 >= 0) {
                    int[] iArr3 = this.mPairIdxLst;
                    int i20 = iArr3[i19];
                    iArr3[i19] = iArr3[2];
                    iArr3[2] = i20;
                    this.mCurPairIdx = -1;
                    savaPairList();
                } else {
                    this.mCurPairIdx = 2;
                }
                refreshTPMSData();
                break;
            case R.id.btnRightRearPressure /* -1609954476 */:
                int i21 = this.mCurPairIdx;
                if (i21 == 3) {
                    this.mCurPairIdx = -1;
                } else if (i21 >= 0) {
                    int[] iArr4 = this.mPairIdxLst;
                    int i22 = iArr4[i21];
                    iArr4[i21] = iArr4[3];
                    iArr4[3] = i22;
                    this.mCurPairIdx = -1;
                    savaPairList();
                } else {
                    this.mCurPairIdx = 3;
                }
                refreshTPMSData();
                break;
            case R.id.btnTpmsInfo /* -1609954400 */:
                if (this.mCurMode != 0) {
                    this.mCurMode = 0;
                    this.mCurPairIdx = -1;
                    refreshTPMSData();
                }
                break;
            case R.id.btnTpmsPair /* -1609954399 */:
                this.mCurMode = 1;
                this.mCurPairIdx = -1;
                refreshTPMSData();
                break;
            case R.id.btnTpmsSet /* -1609954398 */:
                this.mCurMode = 2;
                this.mCurPairIdx = -1;
                refreshTPMSData();
                break;
        }
    }
}
