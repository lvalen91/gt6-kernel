package com.szchoiceway.canbus.FordCanbus;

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
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.ScaleView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXichiFordSeat extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXichiFordSeat";
    private View mView = null;
    private boolean mInitVar = false;
    private SeatReceiver mModule = new SeatReceiver();
    private RelativeLayout mLytSeatAdjust = null;
    private RelativeLayout mLytSeatMassage = null;
    private ScaleView mSvSeatUpLvl = null;
    private ScaleView mSvSeatMidLvl = null;
    private ScaleView mSvSeatDownLvl = null;
    private ScaleView mSvSeatSideLvl = null;
    private ScaleView mSvSeatBottomLvl = null;
    private View mVwDriverUpAdjust = null;
    private View mVwDriverMidAdjust = null;
    private View mVwDriverDownAdjust = null;
    private View mVwDriverSideAdjust = null;
    private View mVwDriverBottomAdjust = null;
    private View mVwCustomerUpAdjust = null;
    private View mVwCustomerMidAdjust = null;
    private View mVwCustomerDownAdjust = null;
    private View mVwCustomerSideAdjust = null;
    private View mVwCustomerBottomAdjust = null;
    private View mVwFocusItem0 = null;
    private View mVwFocusItem1 = null;
    private View mVwFocusItem2 = null;
    private View mVwFocusItem3 = null;
    private View mVwFocusItem4 = null;
    private CheckBox mChkSeatUpMassageClosed = null;
    private CheckBox mChkSeatUpMassageLow = null;
    private CheckBox mChkSeatUpMassageHight = null;
    private CheckBox mChkSeatDownMassageClosed = null;
    private CheckBox mChkSeatDownMassageLow = null;
    private CheckBox mChkSeatDownMassageHight = null;
    private View mVwDriverUpMassage = null;
    private View mVwDriverDownMassage = null;
    private View mVwCustomerUpMassage = null;
    private View mVwCustomerDownMassage = null;
    private CheckBox mChkDriverSeat = null;
    private CheckBox mChkCustomerSeat = null;
    private CheckBox mChkSeatAdjust = null;
    private CheckBox mChkSeatMassage = null;
    private byte[] mDriverData = new byte[9];
    private int mCurSeatState = 0;
    private int mCurAdjustState = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FordCanbus.FragmentXichiFordSeat.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentXichiFordSeat.this.refreshDriverSeat();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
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
        sendQToCan((byte) 64);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_carair_seat, (ViewGroup) null, false);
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
        int[] iArr = {R.id.chkDriverSeat, R.id.chkCustomerSeat, R.id.btnSeatUpLeft, R.id.btnSeatUpRight, R.id.btnSeatMidLeft, R.id.btnSeatMidRight, R.id.btnSeatDownLeft, R.id.btnSeatDownRight, R.id.chkSeatAdjust, R.id.chkMassageAdjust, R.id.chkSeatUpMassageClosed, R.id.chkSeatUpMassageLow, R.id.chkSeatUpMassageHight, R.id.chkSeatDownMassageClosed, R.id.chkSeatDownMassageLow, R.id.chkSeatDownMassageHight, R.id.btnTpms, R.id.btnLamp};
        for (int i = 0; i < 18; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mLytSeatAdjust = (RelativeLayout) view.findViewById(R.id.lytSeatAdjust);
        this.mLytSeatMassage = (RelativeLayout) view.findViewById(R.id.lytSeatMassage);
        this.mSvSeatUpLvl = (ScaleView) view.findViewById(R.id.svSeatUpLvl);
        this.mSvSeatMidLvl = (ScaleView) view.findViewById(R.id.svSeatMidLvl);
        this.mSvSeatDownLvl = (ScaleView) view.findViewById(R.id.svSeatDownLvl);
        this.mVwDriverUpAdjust = view.findViewById(R.id.vwDriverUpAdjust);
        this.mVwDriverMidAdjust = view.findViewById(R.id.vwDriverMidAdjust);
        this.mVwDriverDownAdjust = view.findViewById(R.id.vwDriverDownAdjust);
        this.mVwCustomerUpAdjust = view.findViewById(R.id.vwCustomerUpAdjust);
        this.mVwCustomerMidAdjust = view.findViewById(R.id.vwCustomerMidAdjust);
        this.mVwCustomerDownAdjust = view.findViewById(R.id.vwCustomerDownAdjust);
        this.mChkSeatUpMassageClosed = (CheckBox) view.findViewById(R.id.chkSeatUpMassageClosed);
        this.mChkSeatUpMassageLow = (CheckBox) view.findViewById(R.id.chkSeatUpMassageLow);
        this.mChkSeatUpMassageHight = (CheckBox) view.findViewById(R.id.chkSeatUpMassageHight);
        this.mChkSeatDownMassageClosed = (CheckBox) view.findViewById(R.id.chkSeatDownMassageClosed);
        this.mChkSeatDownMassageLow = (CheckBox) view.findViewById(R.id.chkSeatDownMassageLow);
        this.mChkSeatDownMassageHight = (CheckBox) view.findViewById(R.id.chkSeatDownMassageHight);
        this.mVwDriverUpMassage = view.findViewById(R.id.vwDriverUpMassage);
        this.mVwDriverDownMassage = view.findViewById(R.id.vwDriverDownMassage);
        this.mVwCustomerUpMassage = view.findViewById(R.id.vwCustomerUpMassage);
        this.mVwCustomerDownMassage = view.findViewById(R.id.vwCustomerDownMassage);
        this.mChkDriverSeat = (CheckBox) view.findViewById(R.id.chkDriverSeat);
        this.mChkCustomerSeat = (CheckBox) view.findViewById(R.id.chkCustomerSeat);
        this.mChkSeatAdjust = (CheckBox) view.findViewById(R.id.chkSeatAdjust);
        this.mChkSeatMassage = (CheckBox) view.findViewById(R.id.chkMassageAdjust);
        this.mVwFocusItem0 = view.findViewById(R.id.vwFocusItem0);
        this.mVwFocusItem1 = view.findViewById(R.id.vwFocusItem1);
        this.mVwFocusItem2 = view.findViewById(R.id.vwFocusItem2);
        this.mCurSeatState = this.mApp.getSeatState();
        this.mCurAdjustState = 0;
        refreshDriverSeat();
    }

    public void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDriverSeat() {
        CheckBox checkBox;
        CheckBox checkBox2;
        View view;
        View view2;
        CheckBox checkBox3;
        CheckBox checkBox4;
        View view3;
        View view4 = this.mVwDriverUpAdjust;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.mVwDriverMidAdjust;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.mVwDriverDownAdjust;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        View view7 = this.mVwDriverSideAdjust;
        if (view7 != null) {
            view7.setVisibility(8);
        }
        View view8 = this.mVwDriverBottomAdjust;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = this.mVwCustomerUpAdjust;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        View view10 = this.mVwCustomerMidAdjust;
        if (view10 != null) {
            view10.setVisibility(8);
        }
        View view11 = this.mVwCustomerDownAdjust;
        if (view11 != null) {
            view11.setVisibility(8);
        }
        View view12 = this.mVwCustomerSideAdjust;
        if (view12 != null) {
            view12.setVisibility(8);
        }
        View view13 = this.mVwCustomerBottomAdjust;
        if (view13 != null) {
            view13.setVisibility(8);
        }
        View view14 = this.mVwDriverUpMassage;
        if (view14 != null) {
            view14.setVisibility(8);
        }
        View view15 = this.mVwDriverDownMassage;
        if (view15 != null) {
            view15.setVisibility(8);
        }
        View view16 = this.mVwCustomerUpMassage;
        if (view16 != null) {
            view16.setVisibility(8);
        }
        View view17 = this.mVwCustomerDownMassage;
        if (view17 != null) {
            view17.setVisibility(8);
        }
        View view18 = this.mVwFocusItem0;
        if (view18 != null) {
            view18.setVisibility(8);
        }
        View view19 = this.mVwFocusItem1;
        if (view19 != null) {
            view19.setVisibility(8);
        }
        View view20 = this.mVwFocusItem2;
        if (view20 != null) {
            view20.setVisibility(8);
        }
        View view21 = this.mVwFocusItem3;
        if (view21 != null) {
            view21.setVisibility(8);
        }
        View view22 = this.mVwFocusItem4;
        if (view22 != null) {
            view22.setVisibility(8);
        }
        if (this.mCurSeatState == 0) {
            CheckBox checkBox5 = this.mChkDriverSeat;
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
            CheckBox checkBox6 = this.mChkCustomerSeat;
            if (checkBox6 != null) {
                checkBox6.setChecked(false);
            }
            if (this.mCurAdjustState == 0) {
                CheckBox checkBox7 = this.mChkSeatAdjust;
                if (checkBox7 != null) {
                    checkBox7.setChecked(true);
                }
                CheckBox checkBox8 = this.mChkSeatMassage;
                if (checkBox8 != null) {
                    checkBox8.setChecked(false);
                }
                RelativeLayout relativeLayout = this.mLytSeatAdjust;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                RelativeLayout relativeLayout2 = this.mLytSeatMassage;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
                int i = (this.mDriverData[0] >> 6) & 3;
                if (i == 1) {
                    View view23 = this.mVwDriverUpAdjust;
                    if (view23 != null) {
                        view23.setVisibility(0);
                    }
                } else if (i == 2) {
                    View view24 = this.mVwDriverMidAdjust;
                    if (view24 != null) {
                        view24.setVisibility(0);
                    }
                    View view25 = this.mVwFocusItem1;
                    if (view25 != null) {
                        view25.setVisibility(0);
                    }
                } else if (i == 3) {
                    View view26 = this.mVwDriverDownAdjust;
                    if (view26 != null) {
                        view26.setVisibility(0);
                    }
                    View view27 = this.mVwFocusItem2;
                    if (view27 != null) {
                        view27.setVisibility(0);
                    }
                }
                ScaleView scaleView = this.mSvSeatUpLvl;
                if (scaleView != null) {
                    scaleView.setScaleCurValue((this.mDriverData[1] & 255) + 1);
                }
                ScaleView scaleView2 = this.mSvSeatMidLvl;
                if (scaleView2 != null) {
                    scaleView2.setScaleCurValue((this.mDriverData[2] & 255) + 1);
                }
                ScaleView scaleView3 = this.mSvSeatDownLvl;
                if (scaleView3 != null) {
                    scaleView3.setScaleCurValue((this.mDriverData[3] & 255) + 1);
                    return;
                }
                return;
            }
            CheckBox checkBox9 = this.mChkSeatAdjust;
            if (checkBox9 != null) {
                checkBox9.setChecked(false);
            }
            CheckBox checkBox10 = this.mChkSeatMassage;
            if (checkBox10 != null) {
                checkBox10.setChecked(true);
            }
            RelativeLayout relativeLayout3 = this.mLytSeatAdjust;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.mLytSeatMassage;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            int i2 = (this.mDriverData[7] >> 6) & 3;
            if (i2 == 1) {
                View view28 = this.mVwDriverUpMassage;
                if (view28 != null) {
                    view28.setVisibility(0);
                }
            } else if (i2 == 2 && (view3 = this.mVwDriverDownMassage) != null) {
                view3.setVisibility(0);
            }
            CheckBox checkBox11 = this.mChkSeatUpMassageClosed;
            if (checkBox11 != null) {
                checkBox11.setChecked(false);
            }
            CheckBox checkBox12 = this.mChkSeatUpMassageLow;
            if (checkBox12 != null) {
                checkBox12.setChecked(false);
            }
            CheckBox checkBox13 = this.mChkSeatUpMassageHight;
            if (checkBox13 != null) {
                checkBox13.setChecked(false);
            }
            int i3 = (this.mDriverData[7] >> 2) & 3;
            if (i3 == 0) {
                CheckBox checkBox14 = this.mChkSeatUpMassageClosed;
                if (checkBox14 != null) {
                    checkBox14.setChecked(true);
                }
            } else if (i3 == 1) {
                CheckBox checkBox15 = this.mChkSeatUpMassageLow;
                if (checkBox15 != null) {
                    checkBox15.setChecked(true);
                }
            } else if (i3 == 2 && (checkBox4 = this.mChkSeatUpMassageHight) != null) {
                checkBox4.setChecked(true);
            }
            CheckBox checkBox16 = this.mChkSeatDownMassageClosed;
            if (checkBox16 != null) {
                checkBox16.setChecked(false);
            }
            CheckBox checkBox17 = this.mChkSeatDownMassageLow;
            if (checkBox17 != null) {
                checkBox17.setChecked(false);
            }
            CheckBox checkBox18 = this.mChkSeatDownMassageHight;
            if (checkBox18 != null) {
                checkBox18.setChecked(false);
            }
            int i4 = this.mDriverData[7] & 3;
            if (i4 == 0) {
                CheckBox checkBox19 = this.mChkSeatDownMassageClosed;
                if (checkBox19 != null) {
                    checkBox19.setChecked(true);
                    return;
                }
                return;
            }
            if (i4 != 1) {
                if (i4 == 2 && (checkBox3 = this.mChkSeatDownMassageHight) != null) {
                    checkBox3.setChecked(true);
                    return;
                }
                return;
            }
            CheckBox checkBox20 = this.mChkSeatDownMassageLow;
            if (checkBox20 != null) {
                checkBox20.setChecked(true);
                return;
            }
            return;
        }
        CheckBox checkBox21 = this.mChkDriverSeat;
        if (checkBox21 != null) {
            checkBox21.setChecked(false);
        }
        CheckBox checkBox22 = this.mChkCustomerSeat;
        if (checkBox22 != null) {
            checkBox22.setChecked(true);
        }
        if (this.mCurAdjustState == 0) {
            CheckBox checkBox23 = this.mChkSeatAdjust;
            if (checkBox23 != null) {
                checkBox23.setChecked(true);
            }
            CheckBox checkBox24 = this.mChkSeatMassage;
            if (checkBox24 != null) {
                checkBox24.setChecked(false);
            }
            RelativeLayout relativeLayout5 = this.mLytSeatAdjust;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(0);
            }
            RelativeLayout relativeLayout6 = this.mLytSeatMassage;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
            int i5 = (this.mDriverData[0] >> 4) & 3;
            if (i5 == 1) {
                View view29 = this.mVwCustomerUpAdjust;
                if (view29 != null) {
                    view29.setVisibility(0);
                }
            } else if (i5 == 2) {
                View view30 = this.mVwCustomerMidAdjust;
                if (view30 != null) {
                    view30.setVisibility(0);
                }
            } else if (i5 == 3 && (view2 = this.mVwCustomerDownAdjust) != null) {
                view2.setVisibility(0);
            }
            ScaleView scaleView4 = this.mSvSeatUpLvl;
            if (scaleView4 != null) {
                scaleView4.setScaleCurValue((this.mDriverData[4] & 255) + 1);
            }
            ScaleView scaleView5 = this.mSvSeatMidLvl;
            if (scaleView5 != null) {
                scaleView5.setScaleCurValue((this.mDriverData[5] & 255) + 1);
            }
            ScaleView scaleView6 = this.mSvSeatDownLvl;
            if (scaleView6 != null) {
                scaleView6.setScaleCurValue((this.mDriverData[6] & 255) + 1);
                return;
            }
            return;
        }
        CheckBox checkBox25 = this.mChkSeatAdjust;
        if (checkBox25 != null) {
            checkBox25.setChecked(false);
        }
        CheckBox checkBox26 = this.mChkSeatMassage;
        if (checkBox26 != null) {
            checkBox26.setChecked(true);
        }
        RelativeLayout relativeLayout7 = this.mLytSeatAdjust;
        if (relativeLayout7 != null) {
            relativeLayout7.setVisibility(8);
        }
        RelativeLayout relativeLayout8 = this.mLytSeatMassage;
        if (relativeLayout8 != null) {
            relativeLayout8.setVisibility(0);
        }
        int i6 = (this.mDriverData[8] >> 6) & 3;
        if (i6 == 1) {
            View view31 = this.mVwCustomerUpMassage;
            if (view31 != null) {
                view31.setVisibility(0);
            }
        } else if (i6 == 2 && (view = this.mVwCustomerDownMassage) != null) {
            view.setVisibility(0);
        }
        CheckBox checkBox27 = this.mChkSeatUpMassageClosed;
        if (checkBox27 != null) {
            checkBox27.setChecked(false);
        }
        CheckBox checkBox28 = this.mChkSeatUpMassageLow;
        if (checkBox28 != null) {
            checkBox28.setChecked(false);
        }
        CheckBox checkBox29 = this.mChkSeatUpMassageHight;
        if (checkBox29 != null) {
            checkBox29.setChecked(false);
        }
        int i7 = (this.mDriverData[8] >> 2) & 3;
        if (i7 == 0) {
            CheckBox checkBox30 = this.mChkSeatUpMassageClosed;
            if (checkBox30 != null) {
                checkBox30.setChecked(true);
            }
        } else if (i7 == 1) {
            CheckBox checkBox31 = this.mChkSeatUpMassageLow;
            if (checkBox31 != null) {
                checkBox31.setChecked(true);
            }
        } else if (i7 == 2 && (checkBox2 = this.mChkSeatUpMassageHight) != null) {
            checkBox2.setChecked(true);
        }
        CheckBox checkBox32 = this.mChkSeatDownMassageClosed;
        if (checkBox32 != null) {
            checkBox32.setChecked(false);
        }
        CheckBox checkBox33 = this.mChkSeatDownMassageLow;
        if (checkBox33 != null) {
            checkBox33.setChecked(false);
        }
        CheckBox checkBox34 = this.mChkSeatDownMassageHight;
        if (checkBox34 != null) {
            checkBox34.setChecked(false);
        }
        int i8 = this.mDriverData[8] & 3;
        if (i8 == 0) {
            CheckBox checkBox35 = this.mChkSeatDownMassageClosed;
            if (checkBox35 != null) {
                checkBox35.setChecked(true);
                return;
            }
            return;
        }
        if (i8 != 1) {
            if (i8 == 2 && (checkBox = this.mChkSeatDownMassageHight) != null) {
                checkBox.setChecked(true);
                return;
            }
            return;
        }
        CheckBox checkBox36 = this.mChkSeatDownMassageLow;
        if (checkBox36 != null) {
            checkBox36.setChecked(true);
        }
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class SeatReceiver extends BroadcastReceiver {
        SeatReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT")) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("CAN_SEAT_DATA");
                Log.i(FragmentXichiFordSeat.TAG, "onReceive:CAN_SEAT_DATA_EVT " + EventUtils.bytesToHexString(byteArrayExtra));
                if (byteArrayExtra == null || byteArrayExtra.length <= 11) {
                    return;
                }
                ArrayCopyUtil.arraycopy(byteArrayExtra, 3, FragmentXichiFordSeat.this.mDriverData, 0, FragmentXichiFordSeat.this.mDriverData.length);
                Log.i(FragmentXichiFordSeat.TAG, "onReceive:CAN_SEAT_DATA_EVT " + EventUtils.bytesToHexString(FragmentXichiFordSeat.this.mDriverData));
                FragmentXichiFordSeat.this.mhandler.sendEmptyMessage(0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (v.getId()) {
            case R.id.btnSeatDownLeft /* -1609954457 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(3, 1);
                } else {
                    sendSeatKey(6, 1);
                }
                break;
            case R.id.btnSeatDownRight /* -1609954456 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(3, 2);
                } else {
                    sendSeatKey(6, 2);
                }
                break;
            case R.id.btnSeatMidLeft /* -1609954455 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(2, 1);
                } else {
                    sendSeatKey(5, 1);
                }
                break;
            case R.id.btnSeatMidRight /* -1609954454 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(2, 2);
                } else {
                    sendSeatKey(5, 2);
                }
                break;
            case R.id.btnSeatUpLeft /* -1609954451 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(1, 1);
                } else {
                    sendSeatKey(4, 1);
                }
                break;
            case R.id.btnSeatUpRight /* -1609954450 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(1, 2);
                } else {
                    sendSeatKey(4, 2);
                }
                break;
            case R.id.chkCustomerSeat /* -1609954244 */:
                this.mCurSeatState = 1;
                this.mApp.setSeatState(this.mCurSeatState);
                refreshDriverSeat();
                break;
            case R.id.chkDriverSeat /* -1609954240 */:
                this.mCurSeatState = 0;
                this.mApp.setSeatState(this.mCurSeatState);
                refreshDriverSeat();
                break;
            case R.id.chkMassageAdjust /* -1609954199 */:
                this.mCurAdjustState = 1;
                refreshDriverSeat();
                break;
            case R.id.chkSeatAdjust /* -1609954161 */:
                this.mCurAdjustState = 0;
                refreshDriverSeat();
                break;
            case R.id.chkSeatDownMassageClosed /* -1609954160 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(8, 0);
                } else {
                    sendSeatKey(10, 0);
                }
                break;
            case R.id.chkSeatDownMassageHight /* -1609954159 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(8, 2);
                } else {
                    sendSeatKey(10, 2);
                }
                break;
            case R.id.chkSeatDownMassageLow /* -1609954158 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(8, 1);
                } else {
                    sendSeatKey(10, 1);
                }
                break;
            case R.id.chkSeatUpMassageClosed /* -1609954156 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(7, 0);
                } else {
                    sendSeatKey(9, 0);
                }
                break;
            case R.id.chkSeatUpMassageHight /* -1609954155 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(7, 2);
                } else {
                    sendSeatKey(9, 2);
                }
                break;
            case R.id.chkSeatUpMassageLow /* -1609954154 */:
                if (this.mCurSeatState == 0) {
                    sendSeatKey(7, 1);
                } else {
                    sendSeatKey(9, 1);
                }
                break;
        }
    }

    public void sendSeatKey(int key, int value) {
        SendCmdLstToCanbus(new byte[]{-64, 2, (byte) key, (byte) value});
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-15, 1, 1};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
